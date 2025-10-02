package jp.houlab.mochidsuki.skinItemTagManager.locker;

import jp.houlab.mochidsuki.skinItemTagManager.SkinItemTagManagerMain;
import jp.houlab.mochidsuki.skinItemTagManager.data.SkinType;
import jp.houlab.mochidsuki.skinItemTagManager.manager.SkinDataManager;
import jp.houlab.mochidsuki.skinItemTagManager.util.SkinDisplayHelper;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class ChestPlateSkinLocker implements InventoryHolder {

    private final Player player;
    private final Inventory inventory;
    private final SkinDataManager skinDataManager;

    public ChestPlateSkinLocker(Player player, Plugin plugin) {
        this.player = player;
        this.skinDataManager = SkinItemTagManagerMain.getInstance().getSkinDataManager();
        this.inventory = plugin.getServer().createInventory(this, 54, "チェストプレートスキンロッカー");

        setupInventory();
    }

    private void setupInventory() {
        List<String> ownedSkins = skinDataManager.getOwnedSkins(player.getUniqueId(), SkinType.CHEST_PLATE);
        String selectedSkin = skinDataManager.getSelectedSkin(player.getUniqueId(), SkinType.CHEST_PLATE);

        inventory.clear();

        for (int i = 0; i < Math.min(ownedSkins.size(), 45); i++) {
            String skinId = ownedSkins.get(i);
            ItemStack item = createSkinItem(skinId, skinId.equals(selectedSkin));
            inventory.setItem(i, item);
        }

        addControlButtons();
    }

    private ItemStack createSkinItem(String skinId, boolean isSelected) {
        ItemStack item = new ItemStack(Material.LEATHER_CHESTPLATE);
        ItemMeta meta = item.getItemMeta();

        String displayName = SkinDisplayHelper.getDisplayName(SkinType.CHEST_PLATE, skinId);

        if (isSelected) {
            meta.displayName(Component.text("§a[選択中] " + displayName));
        } else {
            meta.displayName(Component.text("§7" + displayName));
        }

        List<Component> lore = new ArrayList<>();
        lore.add(Component.text(SkinDisplayHelper.getDetailInfo(SkinType.CHEST_PLATE, skinId)));
        if (isSelected) {
            lore.add(Component.text("§a現在選択されています"));
        } else {
            lore.add(Component.text("§eクリックで選択"));
        }
        meta.lore(lore);

        item.setItemMeta(meta);
        return item;
    }

    private void addControlButtons() {
        ItemStack backButton = new ItemStack(Material.BARRIER);
        ItemMeta backMeta = backButton.getItemMeta();
        backMeta.displayName(Component.text("§c戻る"));
        backButton.setItemMeta(backMeta);
        inventory.setItem(53, backButton);

        ItemStack clearButton = new ItemStack(Material.GRAY_DYE);
        ItemMeta clearMeta = clearButton.getItemMeta();
        clearMeta.displayName(Component.text("§7選択解除"));
        clearButton.setItemMeta(clearMeta);
        inventory.setItem(52, clearButton);
    }

    public void refresh() {
        setupInventory();
    }

    @Override
    public @NotNull Inventory getInventory() {
        return inventory;
    }

    public Player getPlayer() {
        return player;
    }
}