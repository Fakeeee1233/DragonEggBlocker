package me.admin.dragonblocker;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

public class DragonEggBlocker extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("DragonEggBlocker успешно запущен!");
    }

    // Запрещаем перетаскивание (drag) мышкой
    @EventHandler
    public void onDrag(InventoryDragEvent event) {
        if (event.getInventory().getType() != InventoryType.ENDER_CHEST) return;
        
        for (ItemStack item : event.getNewItems().values()) {
            if (item != null && item.getType() == Material.DRAGON_EGG) {
                event.setCancelled(true);
                if (event.getWhoClicked() instanceof Player) {
                    event.getWhoClicked().sendMessage("§cЯйцо Дракона нельзя хранить в Эндер-сундуке!");
                }
                return;
            }
        }
    }

    @EventHandler
    public void onEnderChestClick(InventoryClickEvent event) {
        // Работаем только если открыт эндер-сундук
        if (event.getInventory().getType() != InventoryType.ENDER_CHEST) return;

        ItemStack cursor = event.getCursor(); // Что держит игрок на курсоре
        ItemStack current = event.getCurrentItem(); // На что он кликнул

        // 1. Если игрок пытается положить Яйцо (оно у него на курсоре) в любой слот эндер-сундука
        if (cursor != null && cursor.getType() == Material.DRAGON_EGG && event.getClickedInventory() != null) {
            if (event.getClickedInventory().getType() == InventoryType.ENDER_CHEST) {
                event.setCancelled(true);
                event.getWhoClicked().sendMessage("§cЯйцо Дракона нельзя хранить в Эндер-сундуке!");
                return;
            }
        }

        // 2. Если игрок делает Shift+Клик по Яйцу в своем инвентаре (чтобы перекинуть в сундук)
        if (event.isShiftClick() && current != null && current.getType() == Material.DRAGON_EGG) {
            if (event.getClickedInventory() != null && event.getClickedInventory().getType() == InventoryType.PLAYER) {
                event.setCancelled(true);
                event.getWhoClicked().sendMessage("§cЯйцо Дракона нельзя хранить в Эндер-сундуке!");
                return;
            }
        }

        // 3. Если игрок пытается забрать стак/использовать хотбар (цифры), когда на курсоре яйцо
        if (cursor != null && cursor.getType() == Material.DRAGON_EGG) {
            // Разрешаем только если он кликает по самому яйцу, чтобы его достать
            if (current == null || current.getType() != Material.DRAGON_EGG) {
                event.setCancelled(true);
            }
        }
    }
}
