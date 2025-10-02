package jp.houlab.mochidsuki.skinItemTagManager.manager;

import jp.houlab.mochidsuki.skinItemTagManager.data.ArmorTrimSkin;
import jp.houlab.mochidsuki.skinItemTagManager.data.SkinType;
import jp.houlab.mochidsuki.skinItemTagManager.data.TrimMaterials;
import jp.houlab.mochidsuki.skinItemTagManager.data.TrimPatterns;

import java.util.ArrayList;
import java.util.List;

/**
 * 防具装飾スキンの管理クラス
 */
public class ArmorTrimManager {

    /**
     * 利用可能な全ての装飾スキンを取得
     */
    public static List<ArmorTrimSkin> getAllAvailableTrims() {
        List<ArmorTrimSkin> trims = new ArrayList<>();

        for (TrimPatterns pattern : TrimPatterns.values()) {
            for (TrimMaterials material : TrimMaterials.values()) {
                ArmorTrimSkin trim = new ArmorTrimSkin(
                    pattern.getKey(),
                    material.getKey(),
                    pattern.getDisplayName() + "・" + material.getDisplayName()
                );
                if (trim.isValid()) {
                    trims.add(trim);
                }
            }
        }

        return trims;
    }

    /**
     * 特定の装飾パターンで利用可能な素材一覧を取得
     */
    public static List<ArmorTrimSkin> getAvailableMaterials(String patternKey) {
        List<ArmorTrimSkin> trims = new ArrayList<>();

        TrimPatterns pattern = TrimPatterns.fromKey(patternKey);
        if (pattern == null) return trims;

        for (TrimMaterials material : TrimMaterials.values()) {
            ArmorTrimSkin trim = new ArmorTrimSkin(
                pattern.getKey(),
                material.getKey(),
                pattern.getDisplayName() + "・" + material.getDisplayName()
            );
            if (trim.isValid()) {
                trims.add(trim);
            }
        }

        return trims;
    }

    /**
     * 特定の素材で利用可能な装飾パターン一覧を取得
     */
    public static List<ArmorTrimSkin> getAvailablePatterns(String materialKey) {
        List<ArmorTrimSkin> trims = new ArrayList<>();

        TrimMaterials material = TrimMaterials.fromKey(materialKey);
        if (material == null) return trims;

        for (TrimPatterns pattern : TrimPatterns.values()) {
            ArmorTrimSkin trim = new ArmorTrimSkin(
                pattern.getKey(),
                material.getKey(),
                pattern.getDisplayName() + "・" + material.getDisplayName()
            );
            if (trim.isValid()) {
                trims.add(trim);
            }
        }

        return trims;
    }

    /**
     * スキンIDが有効な装飾かチェック
     */
    public static boolean isValidTrimSkin(String skinId) {
        try {
            ArmorTrimSkin trim = ArmorTrimSkin.fromSkinId(skinId);
            return trim.isValid();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * スキンタイプに適用可能な装飾かチェック
     */
    public static boolean isApplicableToSkinType(ArmorTrimSkin trim, SkinType skinType) {
        // JET_PACK（エリトラ）は装飾適用不可
        return skinType != SkinType.JET_PACK;
    }

    /**
     * 装飾スキンの表示名を生成
     */
    public static String getDisplayName(ArmorTrimSkin trim) {
        TrimPatterns pattern = TrimPatterns.fromKey(trim.getPatternKey());
        TrimMaterials material = TrimMaterials.fromKey(trim.getMaterialKey());

        if (pattern != null && material != null) {
            return material.getColorCode() + pattern.getDisplayName() + "・" + material.getDisplayName();
        }

        return trim.getSkinId();
    }
}