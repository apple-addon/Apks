package com.apple.android.music.player;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ O[] $VALUES;
    public static final O LYRICS;
    public static final O PRONUNCIATION;
    public static final O TRANSLITERATION;

    static {
        O o10 = new O("LYRICS", 0);
        LYRICS = o10;
        O o11 = new O("TRANSLITERATION", 1);
        TRANSLITERATION = o11;
        O o12 = new O("PRONUNCIATION", 2);
        PRONUNCIATION = o12;
        O[] oArr = {o10, o11, o12};
        $VALUES = oArr;
        $ENTRIES = C4609h0.e(oArr);
    }

    public O() {
        throw null;
    }

    public static p169hi.a<O> a() {
        return $ENTRIES;
    }

    public static O valueOf(String str) {
        return (O) Enum.valueOf(O.class, str);
    }

    public static O[] values() {
        return (O[]) $VALUES.clone();
    }
}
