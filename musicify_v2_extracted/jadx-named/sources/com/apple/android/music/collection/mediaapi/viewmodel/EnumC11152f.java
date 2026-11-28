package com.apple.android.music.collection.mediaapi.viewmodel;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC11152f {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC11152f[] $VALUES;
    public static final EnumC11152f APPROVE_COLLAB_REQUEST;
    public static final EnumC11152f INVITATION_UPSELL;
    public static final EnumC11152f JOIN_UPSELL_CLOSEINVITATION;
    public static final EnumC11152f JOIN_UPSELL_OPENINVITATION;

    static {
        EnumC11152f enumC11152f = new EnumC11152f("INVITATION_UPSELL", 0);
        INVITATION_UPSELL = enumC11152f;
        EnumC11152f enumC11152f2 = new EnumC11152f("JOIN_UPSELL_OPENINVITATION", 1);
        JOIN_UPSELL_OPENINVITATION = enumC11152f2;
        EnumC11152f enumC11152f3 = new EnumC11152f("JOIN_UPSELL_CLOSEINVITATION", 2);
        JOIN_UPSELL_CLOSEINVITATION = enumC11152f3;
        EnumC11152f enumC11152f4 = new EnumC11152f("APPROVE_COLLAB_REQUEST", 3);
        APPROVE_COLLAB_REQUEST = enumC11152f4;
        EnumC11152f[] enumC11152fArr = {enumC11152f, enumC11152f2, enumC11152f3, enumC11152f4};
        $VALUES = enumC11152fArr;
        $ENTRIES = C17167h0.m21477e(enumC11152fArr);
    }

    public EnumC11152f() {
        throw null;
    }

    public static EnumC11152f valueOf(String str) {
        return (EnumC11152f) Enum.valueOf(EnumC11152f.class, str);
    }

    public static EnumC11152f[] values() {
        return (EnumC11152f[]) $VALUES.clone();
    }
}
