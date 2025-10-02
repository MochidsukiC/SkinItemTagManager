package jp.houlab.mochidsuki.skinItemTagManager.listener;

import jp.houlab.mochidsuki.skinItemTagManager.SkinItemTagManagerMain;
import jp.houlab.mochidsuki.skinItemTagManager.data.SkinType;
import jp.houlab.mochidsuki.skinItemTagManager.locker.*;
import jp.houlab.mochidsuki.skinItemTagManager.manager.SkinDataManager;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class InventoryClickListener implements Listener {

    private final SkinDataManager skinDataManager;
    private final Plugin plugin;

    public InventoryClickListener(SkinDataManager skinDataManager, Plugin plugin) {
        this.skinDataManager = skinDataManager;
        this.plugin = plugin;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }

        InventoryHolder holder = event.getInventory().getHolder();
        if (holder == null) {
            return;
        }

        event.setCancelled(true);

        ItemStack clickedItem = event.getCurrentItem();
        if (clickedItem == null || clickedItem.getType() == Material.AIR) {
            return;
        }

        if (holder instanceof HomeLocker homeLocker) {
            handleHomeLockerClick(player, event.getSlot(), homeLocker);
        } else if (holder instanceof HelmetSkinLocker helmetLocker) {
            handleSkinLockerClick(player, event.getSlot(), SkinType.HEAD, helmetLocker);
        } else if (holder instanceof ChestPlateSkinLocker chestLocker) {
            handleSkinLockerClick(player, event.getSlot(), SkinType.CHEST_PLATE, chestLocker);
        } else if (holder instanceof LeggingsSkinLocker leggingsLocker) {
            handleSkinLockerClick(player, event.getSlot(), SkinType.LEGGINGS, leggingsLocker);
        } else if (holder instanceof BootsSkinLocker bootsLocker) {
            handleSkinLockerClick(player, event.getSlot(), SkinType.BOOTS, bootsLocker);
        } else if (holder instanceof JetPackSkinLocker jetPackLocker) {
            handleSkinLockerClick(player, event.getSlot(), SkinType.JET_PACK, jetPackLocker);
        }
    }

    private void handleHomeLockerClick(Player player, int slot, HomeLocker homeLocker) {
        switch (slot) {
            case 10 -> homeLocker.openSkinLocker(SkinType.HEAD);
            case 12 -> homeLocker.openSkinLocker(SkinType.CHEST_PLATE);
            case 14 -> homeLocker.openSkinLocker(SkinType.LEGGINGS);
            case 16 -> homeLocker.openSkinLocker(SkinType.BOOTS);
            case 22 -> homeLocker.openSkinLocker(SkinType.JET_PACK);
        }
    }

    private void handleSkinLockerClick(Player player, int slot, SkinType skinType, Object locker) {
        if (slot == 53) {
            player.openInventory(new HomeLocker(player, plugin).getInventory());
            return;
        }

        if (slot == 52) {
            skinDataManager.setSelectedSkin(player.getUniqueId(), skinType, null);
            player.sendMessage(Component.text("§a" + skinType.getDisplayName() + "スキンの選択を解除しました"));
            refreshLocker(locker);
            return;
        }

        if (slot >= 45) {
            return;
        }

        var ownedSkins = skinDataManager.getOwnedSkins(player.getUniqueId(), skinType);
        if (slot < ownedSkins.size()) {
            String skinId = ownedSkins.get(slot);
            skinDataManager.setSelectedSkin(player.getUniqueId(), skinType, skinId);
            player.sendMessage(Component.text("§a" + skinType.getDisplayName() + "スキン「" + skinId + "」を選択しました"));
            refreshLocker(locker);
        }
    }

    private void refreshLocker(Object locker) {
        if (locker instanceof HelmetSkinLocker helmetLocker) {
            helmetLocker.refresh();
        } else if (locker instanceof ChestPlateSkinLocker chestLocker) {
            chestLocker.refresh();
        } else if (locker instanceof LeggingsSkinLocker leggingsLocker) {
            leggingsLocker.refresh();
        } else if (locker instanceof BootsSkinLocker bootsLocker) {
            bootsLocker.refresh();
        } else if (locker instanceof JetPackSkinLocker jetPackLocker) {
            jetPackLocker.refresh();
        }
    }
}