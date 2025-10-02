package jp.houlab.mochidsuki.skinItemTagManager.data;

import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.inventory.meta.trim.TrimMaterial;
import org.bukkit.inventory.meta.trim.TrimPattern;

/**
 * 防具装飾スキンを表すクラス
 * 装飾パターンと素材の組み合わせを管理
 */
public class ArmorTrimSkin {

    private final String patternKey;
    private final String materialKey;
    private final String displayName;

    public ArmorTrimSkin(String patternKey, String materialKey, String displayName) {
        this.patternKey = patternKey;
        this.materialKey = materialKey;
        this.displayName = displayName;
    }

    public ArmorTrimSkin(String patternKey, String materialKey) {
        this.patternKey = patternKey;
        this.materialKey = materialKey;
        this.displayName = patternKey + "_" + materialKey;
    }

    public String getPatternKey() {
        return patternKey;
    }

    public String getMaterialKey() {
        return materialKey;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * スキンIDを生成（パターン_素材の形式）
     */
    public String getSkinId() {
        return patternKey + "_" + materialKey;
    }

    /**
     * Bukkit TrimPatternを取得
     */
    public TrimPattern getTrimPattern() {
        NamespacedKey key = NamespacedKey.minecraft(patternKey);
        return Registry.TRIM_PATTERN.get(key);
    }

    /**
     * Bukkit TrimMaterialを取得
     */
    public TrimMaterial getTrimMaterial() {
        NamespacedKey key = NamespacedKey.minecraft(materialKey);
        return Registry.TRIM_MATERIAL.get(key);
    }

    /**
     * スキンIDから ArmorTrimSkin を生成
     */
    public static ArmorTrimSkin fromSkinId(String skinId) {
        String[] parts = skinId.split("_", 2);
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid skin ID format: " + skinId);
        }
        return new ArmorTrimSkin(parts[0], parts[1]);
    }

    /**
     * 有効な装飾かチェック
     */
    public boolean isValid() {
        return getTrimPattern() != null && getTrimMaterial() != null;
    }

    @Override
    public String toString() {
        return getSkinId();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ArmorTrimSkin that = (ArmorTrimSkin) obj;
        return patternKey.equals(that.patternKey) && materialKey.equals(that.materialKey);
    }

    @Override
    public int hashCode() {
        return getSkinId().hashCode();
    }
}