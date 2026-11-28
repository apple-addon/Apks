package com.apple.android.music.utils;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.utils.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC15595x {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC15595x[] $VALUES;
    public static final EnumC15595x CIP_CHECK_IN_PROGRESS;
    public static final EnumC15595x CIP_ELIGIBLE;
    public static final EnumC15595x HAS_CIP_LINKED_INDICATOR;
    public static final EnumC15595x NOT_CIP_ELIGIBLE;

    static {
        EnumC15595x enumC15595x = new EnumC15595x("CIP_ELIGIBLE", 0);
        CIP_ELIGIBLE = enumC15595x;
        EnumC15595x enumC15595x2 = new EnumC15595x("NOT_CIP_ELIGIBLE", 1);
        NOT_CIP_ELIGIBLE = enumC15595x2;
        EnumC15595x enumC15595x3 = new EnumC15595x("CIP_CHECK_IN_PROGRESS", 2);
        CIP_CHECK_IN_PROGRESS = enumC15595x3;
        EnumC15595x enumC15595x4 = new EnumC15595x("HAS_CIP_LINKED_INDICATOR", 3);
        HAS_CIP_LINKED_INDICATOR = enumC15595x4;
        EnumC15595x[] enumC15595xArr = {enumC15595x, enumC15595x2, enumC15595x3, enumC15595x4};
        $VALUES = enumC15595xArr;
        $ENTRIES = C17167h0.m21477e(enumC15595xArr);
    }

    public EnumC15595x() {
        throw null;
    }

    public static EnumC15595x valueOf(String str) {
        return (EnumC15595x) Enum.valueOf(EnumC15595x.class, str);
    }

    public static EnumC15595x[] values() {
        return (EnumC15595x[]) $VALUES.clone();
    }
}
