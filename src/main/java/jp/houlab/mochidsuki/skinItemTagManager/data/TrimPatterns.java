package jp.houlab.mochidsuki.skinItemTagManager.data;

/**
 * Minecraft 1.20の装飾パターン定義
 */
public enum TrimPatterns {
    COAST("coast", "海岸"),
    DUNE("dune", "砂丘"),
    EYE("eye", "目"),
    HOST("host", "宿主"),
    RAISER("raiser", "レイザー"),
    RIB("rib", "肋骨"),
    SENTRY("sentry", "歩哨"),
    SHAPER("shaper", "シェイパー"),
    SILENCE("silence", "静寂"),
    SNOUT("snout", "鼻先"),
    SPIRE("spire", "尖塔"),
    TIDE("tide", "潮流"),
    VEX("vex", "ヴェックス"),
    WARD("ward", "守護"),
    WAYFINDER("wayfinder", "道しるべ"),
    WILD("wild", "野生");

    private final String key;
    private final String displayName;

    TrimPatterns(String key, String displayName) {
        this.key = key;
        this.displayName = displayName;
    }

    public String getKey() {
        return key;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static TrimPatterns fromKey(String key) {
        for (TrimPatterns pattern : values()) {
            if (pattern.key.equals(key)) {
                return pattern;
            }
        }
        return null;
    }
}