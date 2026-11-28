package com.apple.android.music.download;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.download.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC12368g {
    private static final /* synthetic */ EnumC12368g[] $VALUES;
    public static final EnumC12368g APPSPACE;
    public static final EnumC12368g SDCARD;

    static {
        EnumC12368g enumC12368g = new EnumC12368g("APPSPACE", 0);
        APPSPACE = enumC12368g;
        EnumC12368g enumC12368g2 = new EnumC12368g("SDCARD", 1);
        SDCARD = enumC12368g2;
        $VALUES = new EnumC12368g[]{enumC12368g, enumC12368g2};
    }

    public EnumC12368g() {
        throw null;
    }

    public static EnumC12368g valueOf(String str) {
        return (EnumC12368g) Enum.valueOf(EnumC12368g.class, str);
    }

    public static EnumC12368g[] values() {
        return (EnumC12368g[]) $VALUES.clone();
    }
}
