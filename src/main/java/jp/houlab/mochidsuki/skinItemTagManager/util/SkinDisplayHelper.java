package jp.houlab.mochidsuki.skinItemTagManager.util;

import jp.houlab.mochidsuki.skinItemTagManager.data.SkinType;
import jp.houlab.mochidsuki.skinItemTagManager.data.TrimMaterials;
import jp.houlab.mochidsuki.skinItemTagManager.data.TrimPatterns;

/**
 * スキンの表示名生成ヘルパー
 */
public class SkinDisplayHelper {

    /**
     * スキンIDから表示名を生成
     */
    public static String getDisplayName(SkinType skinType, String skinId) {
        if (skinType.isParticle()) {
            return skinId; // パーティクルは単純に文字列をそのまま表示
        }

        if (skinType.isArmorTrim()) {
            return getArmorTrimDisplayName(skinId);
        }

        return skinId;
    }

    /**
     * 防具装飾の表示名を生成
     */
    private static String getArmorTrimDisplayName(String skinId) {
        try {
            String[] parts = skinId.split("_", 2);
            if (parts.length != 2) {
                return skinId; // 形式が正しくない場合はそのまま表示
            }

            String patternKey = parts[0];
            String materialKey = parts[1];

            TrimPatterns pattern = TrimPatterns.fromKey(patternKey);
            TrimMaterials material = TrimMaterials.fromKey(materialKey);

            if (pattern != null && material != null) {
                return material.getColorCode() + pattern.getDisplayName() + "・" + material.getDisplayName();
            } else {
                // 未知のパターンや素材の場合
                return "§7" + patternKey + "・" + materialKey;
            }
        } catch (Exception e) {
            return skinId; // エラーの場合はそのまま表示
        }
    }

    /**
     * スキンの短縮表示名を生成（スロット表示用）
     */
    public static String getShortDisplayName(SkinType skinType, String skinId) {
        if (skinType.isParticle()) {
            return skinId;
        }

        if (skinType.isArmorTrim()) {
            try {
                String[] parts = skinId.split("_", 2);
                if (parts.length == 2) {
                    TrimMaterials material = TrimMaterials.fromKey(parts[1]);
                    if (material != null) {
                        return material.getColoredDisplayName();
                    }
                }
            } catch (Exception ignored) {
            }
        }

        return skinId;
    }

    /**
     * スキンの詳細情報を生成（Lore用）
     */
    public static String getDetailInfo(SkinType skinType, String skinId) {
        if (skinType.isParticle()) {
            return "§7パーティクルID: " + skinId;
        }

        if (skinType.isArmorTrim()) {
            try {
                String[] parts = skinId.split("_", 2);
                if (parts.length == 2) {
                    return "§7装飾: " + parts[0] + " / 素材: " + parts[1];
                }
            } catch (Exception ignored) {
            }
            return "§7装飾ID: " + skinId;
        }

        return "§7スキンID: " + skinId;
    }
}