package jp.houlab.mochidsuki.skinItemTagManager;

import jp.houlab.mochidsuki.skinItemTagManager.data.SkinType;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.Plugin;

import java.util.List;

public class Config {
    private FileConfiguration configuration;
    private Plugin plugin;

    public Config(Plugin plugin) {
        this.plugin = plugin;
        plugin.saveDefaultConfig();
        this.configuration = plugin.getConfig();

        setupDefaultConfig();
    }

    private void setupDefaultConfig() {
        boolean shouldSave = false;

        for (SkinType skinType : SkinType.values()) {
            String path = skinType.name().toLowerCase();
            if (!configuration.contains(path)) {
                configuration.createSection(path);
                shouldSave = true;
            }
        }

        if (!configuration.contains("messages.skin_granted")) {
            configuration.set("messages.skin_granted", "&a{skinType}スキン「{skinId}」を取得しました！");
            shouldSave = true;
        }

        if (!configuration.contains("messages.skin_selected")) {
            configuration.set("messages.skin_selected", "&a{skinType}スキン「{skinId}」を選択しました");
            shouldSave = true;
        }

        if (!configuration.contains("messages.skin_deselected")) {
            configuration.set("messages.skin_deselected", "&a{skinType}スキンの選択を解除しました");
            shouldSave = true;
        }

        if (!configuration.contains("gui.locker_title")) {
            configuration.set("gui.locker_title", "ロッカー");
            shouldSave = true;
        }

        if (shouldSave) {
            plugin.saveConfig();
        }
    }

    public void loadConfig() {
        plugin.reloadConfig();
        this.configuration = plugin.getConfig();
    }

    public String getMessage(String path) {
        return configuration.getString("messages." + path, "メッセージが見つかりません: " + path);
    }

    public String getGuiTitle(String path) {
        return configuration.getString("gui." + path, "タイトルが見つかりません: " + path);
    }

    public List<String> getSkinList(SkinType skinType) {
        return configuration.getStringList(skinType.name().toLowerCase());
    }

    public FileConfiguration getConfiguration() {
        return configuration;
    }
}
