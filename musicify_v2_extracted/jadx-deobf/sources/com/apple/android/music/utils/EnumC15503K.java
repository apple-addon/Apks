package com.apple.android.music.utils;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.utils.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC15503K {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC15503K[] $VALUES;
    public static final a Companion;
    public static final EnumC15503K FOLDABLE;
    public static final EnumC15503K PHONE;
    public static final int SMALLEST_WIDTH_TABLET = 600;
    public static final EnumC15503K TABLET;

    /* JADX INFO: renamed from: com.apple.android.music.utils.K$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        EnumC15503K enumC15503K = new EnumC15503K("PHONE", 0);
        PHONE = enumC15503K;
        EnumC15503K enumC15503K2 = new EnumC15503K("TABLET", 1);
        TABLET = enumC15503K2;
        EnumC15503K enumC15503K3 = new EnumC15503K("FOLDABLE", 2);
        FOLDABLE = enumC15503K3;
        EnumC15503K[] enumC15503KArr = {enumC15503K, enumC15503K2, enumC15503K3};
        $VALUES = enumC15503KArr;
        $ENTRIES = C17167h0.m21477e(enumC15503KArr);
        Companion = new a();
    }

    public EnumC15503K() {
        throw null;
    }

    public static EnumC15503K valueOf(String str) {
        return (EnumC15503K) Enum.valueOf(EnumC15503K.class, str);
    }

    public static EnumC15503K[] values() {
        return (EnumC15503K[]) $VALUES.clone();
    }
}
