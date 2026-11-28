package com.apple.android.music.navigation.deeplink;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC13393a {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC13393a[] $VALUES;
    public static final EnumC13393a CIP;
    public static final EnumC13393a EditAddress;
    public static final EnumC13393a FamilyInvite;
    public static final EnumC13393a Redeem;
    public static final EnumC13393a SonosAuth;
    public static final EnumC13393a StudentSubscriptionOffers;
    public static final EnumC13393a Subscribe;

    static {
        EnumC13393a enumC13393a = new EnumC13393a("Subscribe", 0);
        Subscribe = enumC13393a;
        EnumC13393a enumC13393a2 = new EnumC13393a("StudentSubscriptionOffers", 1);
        StudentSubscriptionOffers = enumC13393a2;
        EnumC13393a enumC13393a3 = new EnumC13393a("Redeem", 2);
        Redeem = enumC13393a3;
        EnumC13393a enumC13393a4 = new EnumC13393a("CIP", 3);
        CIP = enumC13393a4;
        EnumC13393a enumC13393a5 = new EnumC13393a("FamilyInvite", 4);
        FamilyInvite = enumC13393a5;
        EnumC13393a enumC13393a6 = new EnumC13393a("SonosAuth", 5);
        SonosAuth = enumC13393a6;
        EnumC13393a enumC13393a7 = new EnumC13393a("EditAddress", 6);
        EditAddress = enumC13393a7;
        EnumC13393a[] enumC13393aArr = {enumC13393a, enumC13393a2, enumC13393a3, enumC13393a4, enumC13393a5, enumC13393a6, enumC13393a7};
        $VALUES = enumC13393aArr;
        $ENTRIES = C17167h0.m21477e(enumC13393aArr);
    }

    public EnumC13393a() {
        throw null;
    }

    public static EnumC13393a valueOf(String str) {
        return (EnumC13393a) Enum.valueOf(EnumC13393a.class, str);
    }

    public static EnumC13393a[] values() {
        return (EnumC13393a[]) $VALUES.clone();
    }
}
