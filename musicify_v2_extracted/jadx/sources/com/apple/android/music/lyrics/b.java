package com.apple.android.music.lyrics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    private static final /* synthetic */ b[] $VALUES;
    public static final b ERROR;
    public static final b LOADING;
    public static final b SUCCESS;

    static {
        b bVar = new b("LOADING", 0);
        LOADING = bVar;
        b bVar2 = new b("ERROR", 1);
        ERROR = bVar2;
        b bVar3 = new b("SUCCESS", 2);
        SUCCESS = bVar3;
        $VALUES = new b[]{bVar, bVar2, bVar3};
    }

    public b() {
        throw null;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
