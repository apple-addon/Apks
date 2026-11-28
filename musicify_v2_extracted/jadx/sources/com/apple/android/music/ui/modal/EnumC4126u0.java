package com.apple.android.music.ui.modal;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.ui.modal.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC4126u0 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC4126u0[] $VALUES;
    public static final EnumC4126u0 COLLAPSED;
    public static final EnumC4126u0 EXPANDED;
    public static final EnumC4126u0 HALF_EXPANDED;

    static {
        EnumC4126u0 enumC4126u0 = new EnumC4126u0("COLLAPSED", 0);
        COLLAPSED = enumC4126u0;
        EnumC4126u0 enumC4126u1 = new EnumC4126u0("HALF_EXPANDED", 1);
        HALF_EXPANDED = enumC4126u1;
        EnumC4126u0 enumC4126u2 = new EnumC4126u0("EXPANDED", 2);
        EXPANDED = enumC4126u2;
        EnumC4126u0[] enumC4126u0Arr = {enumC4126u0, enumC4126u1, enumC4126u2};
        $VALUES = enumC4126u0Arr;
        $ENTRIES = C4609h0.e(enumC4126u0Arr);
    }

    public EnumC4126u0() {
        throw null;
    }

    public static EnumC4126u0 valueOf(String str) {
        return (EnumC4126u0) Enum.valueOf(EnumC4126u0.class, str);
    }

    public static EnumC4126u0[] values() {
        return (EnumC4126u0[]) $VALUES.clone();
    }
}
