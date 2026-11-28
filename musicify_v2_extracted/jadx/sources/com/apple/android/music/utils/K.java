package com.apple.android.music.utils;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class K {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ K[] $VALUES;
    public static final a Companion;
    public static final K FOLDABLE;
    public static final K PHONE;
    public static final int SMALLEST_WIDTH_TABLET = 600;
    public static final K TABLET;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        K k10 = new K("PHONE", 0);
        PHONE = k10;
        K k11 = new K("TABLET", 1);
        TABLET = k11;
        K k12 = new K("FOLDABLE", 2);
        FOLDABLE = k12;
        K[] kArr = {k10, k11, k12};
        $VALUES = kArr;
        $ENTRIES = C4609h0.e(kArr);
        Companion = new a();
    }

    public K() {
        throw null;
    }

    public static K valueOf(String str) {
        return (K) Enum.valueOf(K.class, str);
    }

    public static K[] values() {
        return (K[]) $VALUES.clone();
    }
}
