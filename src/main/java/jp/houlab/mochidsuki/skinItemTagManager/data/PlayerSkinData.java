package jp.houlab.mochidsuki.skinItemTagManager.data;

import org.bukkit.configuration.file.FileConfiguration;

import java.util.*;

public class PlayerSkinData {

    private final UUID playerUUID;
    private final Map<SkinType, List<String>> ownedSkins;
    private final Map<SkinType, String> selectedSkins;

    public PlayerSkinData(UUID playerUUID) {
        this.playerUUID = playerUUID;
        this.ownedSkins = new HashMap<>();
        this.selectedSkins = new HashMap<>();

        for (SkinType skinType : SkinType.values()) {
            ownedSkins.put(skinType, new ArrayList<>());
        }
    }

    public UUID getPlayerUUID() {
        return playerUUID;
    }

    public void addOwnedSkin(SkinType skinType, String skinId) {
        List<String> skins = ownedSkins.get(skinType);
        if (!skins.contains(skinId)) {
            skins.add(skinId);
        }
    }

    public void removeOwnedSkin(SkinType skinType, String skinId) {
        List<String> skins = ownedSkins.get(skinType);
        skins.remove(skinId);

        if (skinId.equals(selectedSkins.get(skinType))) {
            selectedSkins.remove(skinType);
        }
    }

    public boolean hasOwnedSkin(SkinType skinType, String skinId) {
        return ownedSkins.get(skinType).contains(skinId);
    }

    public List<String> getOwnedSkins(SkinType skinType) {
        return new ArrayList<>(ownedSkins.get(skinType));
    }

    public void setSelectedSkin(SkinType skinType, String skinId) {
        if (hasOwnedSkin(skinType, skinId) || skinId == null) {
            selectedSkins.put(skinType, skinId);
        }
    }

    public String getSelectedSkin(SkinType skinType) {
        return selectedSkins.get(skinType);
    }

    public void saveToConfig(FileConfiguration config) {
        config.set("uuid", playerUUID.toString());

        for (SkinType skinType : SkinType.values()) {
            String path = "owned_skins." + skinType.name().toLowerCase();
            config.set(path, ownedSkins.get(skinType));

            String selectedSkin = selectedSkins.get(skinType);
            if (selectedSkin != null) {
                String selectedPath = "selected_skins." + skinType.name().toLowerCase();
                config.set(selectedPath, selectedSkin);
            }
        }
    }

    public static PlayerSkinData fromConfig(UUID playerUUID, FileConfiguration config) {
        PlayerSkinData data = new PlayerSkinData(playerUUID);

        for (SkinType skinType : SkinType.values()) {
            String path = "owned_skins." + skinType.name().toLowerCase();
            List<String> ownedSkinsForType = config.getStringList(path);
            if (ownedSkinsForType != null) {
                data.ownedSkins.put(skinType, new ArrayList<>(ownedSkinsForType));
            }

            String selectedPath = "selected_skins." + skinType.name().toLowerCase();
            String selectedSkin = config.getString(selectedPath);
            if (selectedSkin != null) {
                data.selectedSkins.put(skinType, selectedSkin);
            }
        }

        return data;
    }
}