package jp.houlab.mochidsuki.skinItemTagManager.data;

import org.bukkit.Material;

public enum SkinType {
    // 防具装飾用（ArmorTrimで管理）
    HEAD("ヘルメット", Material.LEATHER_HELMET, SkinCategory.ARMOR_TRIM),
    CHEST_PLATE("チェストプレート", Material.LEATHER_CHESTPLATE, SkinCategory.ARMOR_TRIM),
    LEGGINGS("レギンス", Material.LEATHER_LEGGINGS, SkinCategory.ARMOR_TRIM),
    BOOTS("ブーツ", Material.LEATHER_BOOTS, SkinCategory.ARMOR_TRIM),

    // パーティクル用（単純なStringで管理）
    JET_PACK("降下パーティクル", Material.ELYTRA, SkinCategory.PARTICLE);

    private final String displayName;
    private final Material material;
    private final SkinCategory category;

    SkinType(String displayName, Material material, SkinCategory category) {
        this.displayName = displayName;
        this.material = material;
        this.category = category;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Material getMaterial() {
        return material;
    }

    public SkinCategory getCategory() {
        return category;
    }

    /**
     * 防具装飾タイプかどうか
     */
    public boolean isArmorTrim() {
        return category == SkinCategory.ARMOR_TRIM;
    }

    /**
     * パーティクルタイプかどうか
     */
    public boolean isParticle() {
        return category == SkinCategory.PARTICLE;
    }

    /**
     * 防具装飾用のSkinTypeのみを取得
     */
    public static SkinType[] getArmorTrimTypes() {
        return new SkinType[]{HEAD, CHEST_PLATE, LEGGINGS, BOOTS};
    }

    /**
     * パーティクル用のSkinTypeのみを取得
     */
    public static SkinType[] getParticleTypes() {
        return new SkinType[]{JET_PACK};
    }

    public static SkinType fromMaterial(Material material) {
        for (SkinType skinType : values()) {
            if (skinType.material == material) {
                return skinType;
            }
        }
        return null;
    }

    /**
     * スキンカテゴリの定義
     */
    public enum SkinCategory {
        ARMOR_TRIM("防具装飾"),
        PARTICLE("パーティクル");

        private final String displayName;

        SkinCategory(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }
    }
}