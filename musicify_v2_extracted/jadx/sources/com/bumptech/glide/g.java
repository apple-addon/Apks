package com.bumptech.glide;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    private static final /* synthetic */ g[] $VALUES;
    public static final g HIGH;
    public static final g IMMEDIATE;
    public static final g LOW;
    public static final g NORMAL;

    static {
        g gVar = new g("IMMEDIATE", 0);
        IMMEDIATE = gVar;
        g gVar2 = new g("HIGH", 1);
        HIGH = gVar2;
        g gVar3 = new g("NORMAL", 2);
        NORMAL = gVar3;
        g gVar4 = new g("LOW", 3);
        LOW = gVar4;
        $VALUES = new g[]{gVar, gVar2, gVar3, gVar4};
    }

    public g() {
        throw null;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }
}
