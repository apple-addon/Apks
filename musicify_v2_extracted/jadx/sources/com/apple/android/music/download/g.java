package com.apple.android.music.download;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g {
    private static final /* synthetic */ g[] $VALUES;
    public static final g APPSPACE;
    public static final g SDCARD;

    static {
        g gVar = new g("APPSPACE", 0);
        APPSPACE = gVar;
        g gVar2 = new g("SDCARD", 1);
        SDCARD = gVar2;
        $VALUES = new g[]{gVar, gVar2};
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
