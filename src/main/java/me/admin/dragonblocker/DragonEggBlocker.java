package me.admin.dragonblocker;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public class DragonEggBlocker extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("DragonEggBlocker успешно запущен!");
    }

    @EventHandler
    public void onEnderChestClick(InventoryClickEvent event) {
        // Проверяем, что открыт именно ЭНДЕР-СУНДУК
        if (event.getInventory().getType() != InventoryType.ENDER_CHEST) {
            return;
        }

        // Если игрок кликает в верхний инвентарь (сам сундук)
        if (event.getClickedInventory() != null && event.getClickedInventory().getType() == InventoryType.ENDER_CHEST) {
            
            ItemStack item = event.getCurrentItem();
            
            // Если слот пустой, ничего не делаем
            if (item == null || item.getType() == Material.AIR) {
                return;
            }

            // Если это Яйцо Дракона и игрок пытается его взять (клик по сундуку)
            // Блокируем ТОЛЬКО если он пытается положить (Shift-клик из инвентаря)
            if (item.getType() == Material.DRAGON_EGG && event.isShiftClick()) {
                event.setCancelled(true);
                if (event.getWhoClicked() instanceof Player) {
                    event.getWhoClicked().sendMessage("§cЯйцо Дракона нельзя хранить в Эндер-сундуке!");
                }
            }
        }
    }
}
