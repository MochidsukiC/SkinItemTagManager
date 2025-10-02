package jp.houlab.mochidsuki.skinItemTagManager;

import jp.houlab.mochidsuki.skinItemTagManager.command.SkinCommand;
import jp.houlab.mochidsuki.skinItemTagManager.listener.InventoryClickListener;
import jp.houlab.mochidsuki.skinItemTagManager.manager.SkinDataManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class SkinItemTagManagerMain extends JavaPlugin {

    private static SkinItemTagManagerMain instance;
    private Config config;
    private SkinDataManager skinDataManager;

    @Override
    public void onEnable() {
        instance = this;

        getLogger().info("SkinItemTagManager が有効化されました");

        this.config = new Config(this);
        this.skinDataManager = new SkinDataManager(this);

        getServer().getPluginManager().registerEvents(new InventoryClickListener(skinDataManager, this), this);

        getCommand("skin").setExecutor(new SkinCommand(this));

        getLogger().info("スキンデータ管理システムを初期化しました");
        getLogger().info("コマンドとイベントリスナーを登録しました");
    }

    @Override
    public void onDisable() {
        if (skinDataManager != null) {
            skinDataManager.saveAllData();
        }

        getLogger().info("SkinItemTagManager が無効化されました");
    }

    public static SkinItemTagManagerMain getInstance() {
        return instance;
    }

    public Config getPluginConfig() {
        return config;
    }

    public SkinDataManager getSkinDataManager() {
        return skinDataManager;
    }
}
