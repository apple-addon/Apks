package com.bumptech.glide;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.bumptech.glide.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC16271g {
    private static final /* synthetic */ EnumC16271g[] $VALUES;
    public static final EnumC16271g HIGH;
    public static final EnumC16271g IMMEDIATE;
    public static final EnumC16271g LOW;
    public static final EnumC16271g NORMAL;

    static {
        EnumC16271g enumC16271g = new EnumC16271g("IMMEDIATE", 0);
        IMMEDIATE = enumC16271g;
        EnumC16271g enumC16271g2 = new EnumC16271g("HIGH", 1);
        HIGH = enumC16271g2;
        EnumC16271g enumC16271g3 = new EnumC16271g("NORMAL", 2);
        NORMAL = enumC16271g3;
        EnumC16271g enumC16271g4 = new EnumC16271g("LOW", 3);
        LOW = enumC16271g4;
        $VALUES = new EnumC16271g[]{enumC16271g, enumC16271g2, enumC16271g3, enumC16271g4};
    }

    public EnumC16271g() {
        throw null;
    }

    public static EnumC16271g valueOf(String str) {
        return (EnumC16271g) Enum.valueOf(EnumC16271g.class, str);
    }

    public static EnumC16271g[] values() {
        return (EnumC16271g[]) $VALUES.clone();
    }
}
