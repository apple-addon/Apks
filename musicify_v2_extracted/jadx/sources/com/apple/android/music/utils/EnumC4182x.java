package com.apple.android.music.utils;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.utils.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC4182x {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC4182x[] $VALUES;
    public static final EnumC4182x CIP_CHECK_IN_PROGRESS;
    public static final EnumC4182x CIP_ELIGIBLE;
    public static final EnumC4182x HAS_CIP_LINKED_INDICATOR;
    public static final EnumC4182x NOT_CIP_ELIGIBLE;

    static {
        EnumC4182x enumC4182x = new EnumC4182x("CIP_ELIGIBLE", 0);
        CIP_ELIGIBLE = enumC4182x;
        EnumC4182x enumC4182x2 = new EnumC4182x("NOT_CIP_ELIGIBLE", 1);
        NOT_CIP_ELIGIBLE = enumC4182x2;
        EnumC4182x enumC4182x3 = new EnumC4182x("CIP_CHECK_IN_PROGRESS", 2);
        CIP_CHECK_IN_PROGRESS = enumC4182x3;
        EnumC4182x enumC4182x4 = new EnumC4182x("HAS_CIP_LINKED_INDICATOR", 3);
        HAS_CIP_LINKED_INDICATOR = enumC4182x4;
        EnumC4182x[] enumC4182xArr = {enumC4182x, enumC4182x2, enumC4182x3, enumC4182x4};
        $VALUES = enumC4182xArr;
        $ENTRIES = C4609h0.e(enumC4182xArr);
    }

    public EnumC4182x() {
        throw null;
    }

    public static EnumC4182x valueOf(String str) {
        return (EnumC4182x) Enum.valueOf(EnumC4182x.class, str);
    }

    public static EnumC4182x[] values() {
        return (EnumC4182x[]) $VALUES.clone();
    }
}
