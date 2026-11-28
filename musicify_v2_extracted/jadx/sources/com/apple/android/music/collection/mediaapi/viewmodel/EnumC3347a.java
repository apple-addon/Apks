package com.apple.android.music.collection.mediaapi.viewmodel;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3347a {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC3347a[] $VALUES;
    public static final EnumC3347a ADD;
    public static final EnumC3347a DOWNLOAD;
    public static final EnumC3347a DOWNLOADED;
    public static final EnumC3347a DOWNLOADING;
    public static final EnumC3347a LOADING;

    static {
        EnumC3347a enumC3347a = new EnumC3347a("ADD", 0);
        ADD = enumC3347a;
        EnumC3347a enumC3347a2 = new EnumC3347a("DOWNLOAD", 1);
        DOWNLOAD = enumC3347a2;
        EnumC3347a enumC3347a3 = new EnumC3347a("DOWNLOADED", 2);
        DOWNLOADED = enumC3347a3;
        EnumC3347a enumC3347a4 = new EnumC3347a("DOWNLOADING", 3);
        DOWNLOADING = enumC3347a4;
        EnumC3347a enumC3347a5 = new EnumC3347a("LOADING", 4);
        LOADING = enumC3347a5;
        EnumC3347a[] enumC3347aArr = {enumC3347a, enumC3347a2, enumC3347a3, enumC3347a4, enumC3347a5};
        $VALUES = enumC3347aArr;
        $ENTRIES = C4609h0.e(enumC3347aArr);
    }

    public EnumC3347a() {
        throw null;
    }

    public static EnumC3347a valueOf(String str) {
        return (EnumC3347a) Enum.valueOf(EnumC3347a.class, str);
    }

    public static EnumC3347a[] values() {
        return (EnumC3347a[]) $VALUES.clone();
    }
}
