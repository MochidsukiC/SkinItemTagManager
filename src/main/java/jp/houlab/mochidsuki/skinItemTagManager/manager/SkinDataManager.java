package jp.houlab.mochidsuki.skinItemTagManager.manager;

import jp.houlab.mochidsuki.skinItemTagManager.SkinItemTagManagerMain;
import jp.houlab.mochidsuki.skinItemTagManager.data.PlayerSkinData;
import jp.houlab.mochidsuki.skinItemTagManager.data.SkinType;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class SkinDataManager {

    private final SkinItemTagManagerMain plugin;
    private final Map<UUID, PlayerSkinData> playerDataMap;
    private final File dataFolder;

    public SkinDataManager(SkinItemTagManagerMain plugin) {
        this.plugin = plugin;
        this.playerDataMap = new HashMap<>();
        this.dataFolder = new File(plugin.getDataFolder(), "playerdata");

        if (!dataFolder.exists()) {
            dataFolder.mkdirs();
        }

        loadAllData();
    }

    public PlayerSkinData getPlayerData(Player player) {
        return getPlayerData(player.getUniqueId());
    }

    public PlayerSkinData getPlayerData(UUID playerUUID) {
        return playerDataMap.computeIfAbsent(playerUUID, uuid -> {
            PlayerSkinData data = loadPlayerData(uuid);
            if (data == null) {
                data = new PlayerSkinData(uuid);
            }
            return data;
        });
    }

    public void addSkinToPlayer(UUID playerUUID, SkinType skinType, String skinId) {
        // 防具装飾の場合、基本的な形式チェック (pattern_material)
        if (skinType.isArmorTrim() && !isValidArmorTrimFormat(skinId)) {
            plugin.getLogger().warning("無効な防具装飾スキン形式: " + skinId + " (正しい形式: pattern_material)");
            return;
        }

        PlayerSkinData data = getPlayerData(playerUUID);
        data.addOwnedSkin(skinType, skinId);
        savePlayerData(playerUUID);
    }

    private boolean isValidArmorTrimFormat(String skinId) {
        if (skinId == null || skinId.isEmpty()) return false;
        String[] parts = skinId.split("_");
        return parts.length == 2 && !parts[0].isEmpty() && !parts[1].isEmpty();
    }

    public void removeSkinFromPlayer(UUID playerUUID, SkinType skinType, String skinId) {
        PlayerSkinData data = getPlayerData(playerUUID);
        data.removeOwnedSkin(skinType, skinId);
        savePlayerData(playerUUID);
    }

    public void setSelectedSkin(UUID playerUUID, SkinType skinType, String skinId) {
        PlayerSkinData data = getPlayerData(playerUUID);
        if (skinId == null || data.hasOwnedSkin(skinType, skinId)) {
            data.setSelectedSkin(skinType, skinId);
            savePlayerData(playerUUID);
        }
    }

    public String getSelectedSkin(UUID playerUUID, SkinType skinType) {
        PlayerSkinData data = getPlayerData(playerUUID);
        return data.getSelectedSkin(skinType);
    }

    public List<String> getOwnedSkins(UUID playerUUID, SkinType skinType) {
        PlayerSkinData data = getPlayerData(playerUUID);
        return data.getOwnedSkins(skinType);
    }

    public boolean hasOwnedSkin(UUID playerUUID, SkinType skinType, String skinId) {
        PlayerSkinData data = getPlayerData(playerUUID);
        return data.hasOwnedSkin(skinType, skinId);
    }

    private void loadAllData() {
        if (!dataFolder.exists()) {
            return;
        }

        File[] files = dataFolder.listFiles((dir, name) -> name.endsWith(".yml"));
        if (files == null) {
            return;
        }

        for (File file : files) {
            String fileName = file.getName();
            String uuidString = fileName.substring(0, fileName.length() - 4);
            try {
                UUID playerUUID = UUID.fromString(uuidString);
                PlayerSkinData data = loadPlayerData(playerUUID);
                if (data != null) {
                    playerDataMap.put(playerUUID, data);
                }
            } catch (IllegalArgumentException e) {
                plugin.getLogger().warning("無効なUUIDファイル: " + fileName);
            }
        }

        plugin.getLogger().info("プレイヤーデータを読み込みました: " + playerDataMap.size() + "件");
    }

    private PlayerSkinData loadPlayerData(UUID playerUUID) {
        File file = new File(dataFolder, playerUUID.toString() + ".yml");
        if (!file.exists()) {
            return null;
        }

        try {
            FileConfiguration config = YamlConfiguration.loadConfiguration(file);
            return PlayerSkinData.fromConfig(playerUUID, config);
        } catch (Exception e) {
            plugin.getLogger().severe("プレイヤーデータの読み込みに失敗: " + playerUUID);
            e.printStackTrace();
            return null;
        }
    }

    private void savePlayerData(UUID playerUUID) {
        PlayerSkinData data = playerDataMap.get(playerUUID);
        if (data == null) {
            return;
        }

        File file = new File(dataFolder, playerUUID.toString() + ".yml");
        try {
            FileConfiguration config = new YamlConfiguration();
            data.saveToConfig(config);
            config.save(file);
        } catch (IOException e) {
            plugin.getLogger().severe("プレイヤーデータの保存に失敗: " + playerUUID);
            e.printStackTrace();
        }
    }

    public void saveAllData() {
        for (UUID playerUUID : playerDataMap.keySet()) {
            savePlayerData(playerUUID);
        }
        plugin.getLogger().info("全プレイヤーデータを保存しました");
    }
}