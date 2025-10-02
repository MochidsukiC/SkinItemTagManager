package jp.houlab.mochidsuki.skinItemTagManager.data;

/**
 * Minecraft 1.20の装飾素材定義
 */
public enum TrimMaterials {
    AMETHYST("amethyst", "アメジスト", "§d"),
    COPPER("copper", "銅", "§6"),
    DIAMOND("diamond", "ダイヤモンド", "§b"),
    EMERALD("emerald", "エメラルド", "§a"),
    GOLD("gold", "金", "§e"),
    IRON("iron", "鉄", "§f"),
    LAPIS("lapis", "ラピスラズリ", "§1"),
    NETHERITE("netherite", "ネザライト", "§8"),
    QUARTZ("quartz", "クォーツ", "§f"),
    REDSTONE("redstone", "レッドストーン", "§c");

    private final String key;
    private final String displayName;
    private final String colorCode;

    TrimMaterials(String key, String displayName, String colorCode) {
        this.key = key;
        this.displayName = displayName;
        this.colorCode = colorCode;
    }

    public String getKey() {
        return key;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getColorCode() {
        return colorCode;
    }

    public String getColoredDisplayName() {
        return colorCode + displayName;
    }

    public static TrimMaterials fromKey(String key) {
        for (TrimMaterials material : values()) {
            if (material.key.equals(key)) {
                return material;
            }
        }
        return null;
    }
}