package com.apple.android.music.lyrics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.lyrics.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC13208b {
    private static final /* synthetic */ EnumC13208b[] $VALUES;
    public static final EnumC13208b ERROR;
    public static final EnumC13208b LOADING;
    public static final EnumC13208b SUCCESS;

    static {
        EnumC13208b enumC13208b = new EnumC13208b("LOADING", 0);
        LOADING = enumC13208b;
        EnumC13208b enumC13208b2 = new EnumC13208b("ERROR", 1);
        ERROR = enumC13208b2;
        EnumC13208b enumC13208b3 = new EnumC13208b("SUCCESS", 2);
        SUCCESS = enumC13208b3;
        $VALUES = new EnumC13208b[]{enumC13208b, enumC13208b2, enumC13208b3};
    }

    public EnumC13208b() {
        throw null;
    }

    public static EnumC13208b valueOf(String str) {
        return (EnumC13208b) Enum.valueOf(EnumC13208b.class, str);
    }

    public static EnumC13208b[] values() {
        return (EnumC13208b[]) $VALUES.clone();
    }
}
