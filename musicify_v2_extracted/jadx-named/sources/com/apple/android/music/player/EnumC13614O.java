package com.apple.android.music.player;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.player.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC13614O {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC13614O[] $VALUES;
    public static final EnumC13614O LYRICS;
    public static final EnumC13614O PRONUNCIATION;
    public static final EnumC13614O TRANSLITERATION;

    static {
        EnumC13614O enumC13614O = new EnumC13614O("LYRICS", 0);
        LYRICS = enumC13614O;
        EnumC13614O enumC13614O2 = new EnumC13614O("TRANSLITERATION", 1);
        TRANSLITERATION = enumC13614O2;
        EnumC13614O enumC13614O3 = new EnumC13614O("PRONUNCIATION", 2);
        PRONUNCIATION = enumC13614O3;
        EnumC13614O[] enumC13614OArr = {enumC13614O, enumC13614O2, enumC13614O3};
        $VALUES = enumC13614OArr;
        $ENTRIES = C17167h0.m21477e(enumC13614OArr);
    }

    public EnumC13614O() {
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC18961a<EnumC13614O> m17257a() {
        return $ENTRIES;
    }

    public static EnumC13614O valueOf(String str) {
        return (EnumC13614O) Enum.valueOf(EnumC13614O.class, str);
    }

    public static EnumC13614O[] values() {
        return (EnumC13614O[]) $VALUES.clone();
    }
}
