package com.apple.android.music.navigation.deeplink;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3832a {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ EnumC3832a[] $VALUES;
    public static final EnumC3832a CIP;
    public static final EnumC3832a EditAddress;
    public static final EnumC3832a FamilyInvite;
    public static final EnumC3832a Redeem;
    public static final EnumC3832a SonosAuth;
    public static final EnumC3832a StudentSubscriptionOffers;
    public static final EnumC3832a Subscribe;

    static {
        EnumC3832a enumC3832a = new EnumC3832a("Subscribe", 0);
        Subscribe = enumC3832a;
        EnumC3832a enumC3832a2 = new EnumC3832a("StudentSubscriptionOffers", 1);
        StudentSubscriptionOffers = enumC3832a2;
        EnumC3832a enumC3832a3 = new EnumC3832a("Redeem", 2);
        Redeem = enumC3832a3;
        EnumC3832a enumC3832a4 = new EnumC3832a("CIP", 3);
        CIP = enumC3832a4;
        EnumC3832a enumC3832a5 = new EnumC3832a("FamilyInvite", 4);
        FamilyInvite = enumC3832a5;
        EnumC3832a enumC3832a6 = new EnumC3832a("SonosAuth", 5);
        SonosAuth = enumC3832a6;
        EnumC3832a enumC3832a7 = new EnumC3832a("EditAddress", 6);
        EditAddress = enumC3832a7;
        EnumC3832a[] enumC3832aArr = {enumC3832a, enumC3832a2, enumC3832a3, enumC3832a4, enumC3832a5, enumC3832a6, enumC3832a7};
        $VALUES = enumC3832aArr;
        $ENTRIES = C4609h0.e(enumC3832aArr);
    }

    public EnumC3832a() {
        throw null;
    }

    public static EnumC3832a valueOf(String str) {
        return (EnumC3832a) Enum.valueOf(EnumC3832a.class, str);
    }

    public static EnumC3832a[] values() {
        return (EnumC3832a[]) $VALUES.clone();
    }
}
