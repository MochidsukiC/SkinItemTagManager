package jp.houlab.mochidsuki.skinItemTagManager.api;

import jp.houlab.mochidsuki.skinItemTagManager.SkinItemTagManagerMain;
import jp.houlab.mochidsuki.skinItemTagManager.data.ArmorTrimSkin;
import jp.houlab.mochidsuki.skinItemTagManager.data.SkinType;
import jp.houlab.mochidsuki.skinItemTagManager.manager.SkinDataManager;
import jp.houlab.mochidsuki.skinItemTagManager.util.SkinDisplayHelper;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.UUID;

/**
 * SkinItemTagManagerのAPI
 * 他のプラグイン（BattleInventoryなど）から使用するためのAPIクラス
 */
public class SkinItemTagManagerAPI {

    private static SkinItemTagManagerAPI instance;
    private final SkinDataManager skinDataManager;

    private SkinItemTagManagerAPI() {
        this.skinDataManager = SkinItemTagManagerMain.getInstance().getSkinDataManager();
    }

    /**
     * APIインスタンスを取得
     * @return APIインスタンス
     */
    public static SkinItemTagManagerAPI getInstance() {
        if (instance == null) {
            instance = new SkinItemTagManagerAPI();
        }
        return instance;
    }

    /**
     * プレイヤーが選択しているスキンを取得
     * @param player プレイヤー
     * @param skinType スキンタイプ
     * @return 選択中のスキンID（なければnull）
     */
    public String getSelectedSkin(Player player, SkinType skinType) {
        return skinDataManager.getSelectedSkin(player.getUniqueId(), skinType);
    }

    /**
     * プレイヤーが選択しているスキンを取得
     * @param playerUUID プレイヤーUUID
     * @param skinType スキンタイプ
     * @return 選択中のスキンID（なければnull）
     */
    public String getSelectedSkin(UUID playerUUID, SkinType skinType) {
        return skinDataManager.getSelectedSkin(playerUUID, skinType);
    }

    /**
     * プレイヤーが所有しているスキンリストを取得
     * @param player プレイヤー
     * @param skinType スキンタイプ
     * @return 所有スキンのリスト
     */
    public List<String> getOwnedSkins(Player player, SkinType skinType) {
        return skinDataManager.getOwnedSkins(player.getUniqueId(), skinType);
    }

    /**
     * プレイヤーが所有しているスキンリストを取得
     * @param playerUUID プレイヤーUUID
     * @param skinType スキンタイプ
     * @return 所有スキンのリスト
     */
    public List<String> getOwnedSkins(UUID playerUUID, SkinType skinType) {
        return skinDataManager.getOwnedSkins(playerUUID, skinType);
    }

    /**
     * プレイヤーが特定のスキンを所有しているかチェック
     * @param player プレイヤー
     * @param skinType スキンタイプ
     * @param skinId スキンID
     * @return 所有していればtrue
     */
    public boolean hasOwnedSkin(Player player, SkinType skinType, String skinId) {
        return skinDataManager.hasOwnedSkin(player.getUniqueId(), skinType, skinId);
    }

    /**
     * プレイヤーが特定のスキンを所有しているかチェック
     * @param playerUUID プレイヤーUUID
     * @param skinType スキンタイプ
     * @param skinId スキンID
     * @return 所有していればtrue
     */
    public boolean hasOwnedSkin(UUID playerUUID, SkinType skinType, String skinId) {
        return skinDataManager.hasOwnedSkin(playerUUID, skinType, skinId);
    }

    /**
     * プレイヤーにスキンを付与
     * @param player プレイヤー
     * @param skinType スキンタイプ
     * @param skinId スキンID
     */
    public void addSkinToPlayer(Player player, SkinType skinType, String skinId) {
        skinDataManager.addSkinToPlayer(player.getUniqueId(), skinType, skinId);
    }

    /**
     * プレイヤーにスキンを付与
     * @param playerUUID プレイヤーUUID
     * @param skinType スキンタイプ
     * @param skinId スキンID
     */
    public void addSkinToPlayer(UUID playerUUID, SkinType skinType, String skinId) {
        skinDataManager.addSkinToPlayer(playerUUID, skinType, skinId);
    }

    /**
     * プレイヤーからスキンを削除
     * @param player プレイヤー
     * @param skinType スキンタイプ
     * @param skinId スキンID
     */
    public void removeSkinFromPlayer(Player player, SkinType skinType, String skinId) {
        skinDataManager.removeSkinFromPlayer(player.getUniqueId(), skinType, skinId);
    }

    /**
     * プレイヤーからスキンを削除
     * @param playerUUID プレイヤーUUID
     * @param skinType スキンタイプ
     * @param skinId スキンID
     */
    public void removeSkinFromPlayer(UUID playerUUID, SkinType skinType, String skinId) {
        skinDataManager.removeSkinFromPlayer(playerUUID, skinType, skinId);
    }

    /**
     * プレイヤーのスキン選択を設定
     * @param player プレイヤー
     * @param skinType スキンタイプ
     * @param skinId スキンID（nullで選択解除）
     */
    public void setSelectedSkin(Player player, SkinType skinType, String skinId) {
        skinDataManager.setSelectedSkin(player.getUniqueId(), skinType, skinId);
    }

    /**
     * プレイヤーのスキン選択を設定
     * @param playerUUID プレイヤーUUID
     * @param skinType スキンタイプ
     * @param skinId スキンID（nullで選択解除）
     */
    public void setSelectedSkin(UUID playerUUID, SkinType skinType, String skinId) {
        skinDataManager.setSelectedSkin(playerUUID, skinType, skinId);
    }

    /**
     * 防具装飾スキンを取得（BattleInventoryプラグイン用）
     * @param playerUUID プレイヤーUUID
     * @param skinType スキンタイプ（防具装飾のみ）
     * @return ArmorTrimSkin（なければnull）
     */
    public ArmorTrimSkin getSelectedArmorTrim(UUID playerUUID, SkinType skinType) {
        if (!skinType.isArmorTrim()) {
            return null;
        }

        String skinId = getSelectedSkin(playerUUID, skinType);
        if (skinId == null) {
            return null;
        }

        try {
            return ArmorTrimSkin.fromSkinId(skinId);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 防具装飾スキンを取得（BattleInventoryプラグイン用）
     * @param player プレイヤー
     * @param skinType スキンタイプ（防具装飾のみ）
     * @return ArmorTrimSkin（なければnull）
     */
    public ArmorTrimSkin getSelectedArmorTrim(Player player, SkinType skinType) {
        return getSelectedArmorTrim(player.getUniqueId(), skinType);
    }

    /**
     * スキンの表示名を取得
     * @param skinType スキンタイプ
     * @param skinId スキンID
     * @return 表示名
     */
    public String getSkinDisplayName(SkinType skinType, String skinId) {
        return SkinDisplayHelper.getDisplayName(skinType, skinId);
    }

    /**
     * スキンタイプが防具装飾かチェック
     * @param skinType スキンタイプ
     * @return 防具装飾ならtrue
     */
    public boolean isArmorTrimType(SkinType skinType) {
        return skinType.isArmorTrim();
    }

    /**
     * スキンタイプがパーティクルかチェック
     * @param skinType スキンタイプ
     * @return パーティクルならtrue
     */
    public boolean isParticleType(SkinType skinType) {
        return skinType.isParticle();
    }
}