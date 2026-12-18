package dev.nocrystal;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.CrafterCraftEvent;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.inventory.PrepareItemCraftEvent;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * NoCrystalCraft: кристаллы энда нельзя скрафтить (ни на верстаке, ни в автокрафтере).
 * Уже существующие кристаллы (например, найденные в мире) никуда не пропадают, запрещён только крафт.
 */
public final class NoCrystalCraftPlugin extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        // Убираем сам рецепт: он пропадает и из книги рецептов. После перезапуска сервера рецепт вернётся,
        // а плагин убирает его снова при каждом запуске. Обработчики ниже страхуют на случай, если рецепт останется.
        Bukkit.removeRecipe(NamespacedKey.minecraft("end_crystal"));
        getLogger().info("NoCrystalCraft включён: крафт кристаллов энда запрещён.");
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPrepare(PrepareItemCraftEvent e) {
        if (e.getRecipe() != null && e.getRecipe().getResult().getType() == Material.END_CRYSTAL) {
            e.getInventory().setResult(null);
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onCraft(CraftItemEvent e) {
        if (e.getRecipe().getResult().getType() == Material.END_CRYSTAL) {
            e.setCancelled(true);
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onCrafter(CrafterCraftEvent e) {
        if (e.getResult().getType() == Material.END_CRYSTAL) {
            e.setCancelled(true);
        }
    }
}
