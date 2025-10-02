package jp.houlab.mochidsuki.skinItemTagManager.locker;

import jp.houlab.mochidsuki.skinItemTagManager.SkinItemTagManagerMain;
import jp.houlab.mochidsuki.skinItemTagManager.data.SkinType;
import jp.houlab.mochidsuki.skinItemTagManager.manager.SkinDataManager;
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

public class HomeLocker implements InventoryHolder {

    private final Player player;
    private final Inventory inventory;
    private final Plugin plugin;
    private final SkinDataManager skinDataManager;

    public HomeLocker(Player player, Plugin plugin) {
        inventory = plugin.getServer().createInventory(this, 36, Component.text("ロッカー"));
        this.player = player;
        this.plugin = plugin;
        this.skinDataManager = SkinItemTagManagerMain.getInstance().getSkinDataManager();

        setupInventory();
    }

    private void setupInventory() {
        ItemStack head = createSkinCategoryItem(SkinType.HEAD);
        inventory.setItem(10, head);

        ItemStack chest = createSkinCategoryItem(SkinType.CHEST_PLATE);
        inventory.setItem(12, chest);

        ItemStack legs = createSkinCategoryItem(SkinType.LEGGINGS);
        inventory.setItem(14, legs);

        ItemStack boots = createSkinCategoryItem(SkinType.BOOTS);
        inventory.setItem(16, boots);

        ItemStack elytra = createSkinCategoryItem(SkinType.JET_PACK);
        inventory.setItem(22, elytra);
    }

    private ItemStack createSkinCategoryItem(SkinType skinType) {
        ItemStack item = new ItemStack(skinType.getMaterial());
        ItemMeta meta = item.getItemMeta();

        meta.displayName(Component.text("§6" + skinType.getDisplayName() + "スキン"));

        List<Component> lore = new ArrayList<>();
        int ownedCount = skinDataManager.getOwnedSkins(player.getUniqueId(), skinType).size();
        String selectedSkin = skinDataManager.getSelectedSkin(player.getUniqueId(), skinType);
        lore.add(Component.text("§7所有スキン数: §e" + ownedCount));
        if (selectedSkin != null) {
            lore.add(Component.text("§7選択中: §a" + selectedSkin));
        } else {
            lore.add(Component.text("§7選択中: §cなし"));
        }
        lore.add(Component.text(""));
        lore.add(Component.text("§eクリックで開く"));

        meta.lore(lore);
        item.setItemMeta(meta);
        return item;
    }

    public void openSkinLocker(SkinType skinType) {
        switch (skinType) {
            case HEAD -> player.openInventory(new HelmetSkinLocker(player, plugin).getInventory());
            case CHEST_PLATE -> player.openInventory(new ChestPlateSkinLocker(player, plugin).getInventory());
            case LEGGINGS -> player.openInventory(new LeggingsSkinLocker(player, plugin).getInventory());
            case BOOTS -> player.openInventory(new BootsSkinLocker(player, plugin).getInventory());
            case JET_PACK -> player.openInventory(new JetPackSkinLocker(player, plugin).getInventory());
        }
    }

    @Override
    public @NotNull Inventory getInventory() {
        return inventory;
    }

    public Player getPlayer() {
        return player;
    }
}
