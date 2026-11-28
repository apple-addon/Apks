package com.apple.android.music.p586ui.modal;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.ui.modal.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC15469u0 {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC15469u0[] $VALUES;
    public static final EnumC15469u0 COLLAPSED;
    public static final EnumC15469u0 EXPANDED;
    public static final EnumC15469u0 HALF_EXPANDED;

    static {
        EnumC15469u0 enumC15469u0 = new EnumC15469u0("COLLAPSED", 0);
        COLLAPSED = enumC15469u0;
        EnumC15469u0 enumC15469u1 = new EnumC15469u0("HALF_EXPANDED", 1);
        HALF_EXPANDED = enumC15469u1;
        EnumC15469u0 enumC15469u2 = new EnumC15469u0("EXPANDED", 2);
        EXPANDED = enumC15469u2;
        EnumC15469u0[] enumC15469u0Arr = {enumC15469u0, enumC15469u1, enumC15469u2};
        $VALUES = enumC15469u0Arr;
        $ENTRIES = C17167h0.m21477e(enumC15469u0Arr);
    }

    public EnumC15469u0() {
        throw null;
    }

    public static EnumC15469u0 valueOf(String str) {
        return (EnumC15469u0) Enum.valueOf(EnumC15469u0.class, str);
    }

    public static EnumC15469u0[] values() {
        return (EnumC15469u0[]) $VALUES.clone();
    }
}
