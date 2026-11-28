package com.apple.android.music.viewmodel;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.viewmodel.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC15618e {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC15618e[] $VALUES;
    public static final EnumC15618e ACCOUNT_CHANGE;
    public static final EnumC15618e AGE_VERIFICATION_EXPIRATION_DATE;
    public static final EnumC15618e APP_BACKGROUND;
    public static final EnumC15618e APP_FOREGROUND;
    public static final EnumC15618e COMMERCE_ACTION_ENDED;
    public static final EnumC15618e COMMERCE_ACTION_STARTED;
    public static final EnumC15618e MODAL_DISMISSED;
    public static final EnumC15618e NETWORK_AVAILABILITY_CHANGE;
    public static final EnumC15618e SOCIAL_ONBOARDED_CHANGED;
    public static final EnumC15618e SOCIAL_PROFILE_BLOCK_STATUS_CHANGED;
    public static final EnumC15618e SOCIAL_PROFILE_FOLLOWER_REMOVED;
    public static final EnumC15618e SONOS_AUTH_RESULT;
    public static final EnumC15618e STORE_FRONT_UPDATE;
    public static final EnumC15618e SUBSCRIPTION_STATUS_CHANGED;

    static {
        EnumC15618e enumC15618e = new EnumC15618e("ACCOUNT_CHANGE", 0);
        ACCOUNT_CHANGE = enumC15618e;
        EnumC15618e enumC15618e2 = new EnumC15618e("MODAL_DISMISSED", 1);
        MODAL_DISMISSED = enumC15618e2;
        EnumC15618e enumC15618e3 = new EnumC15618e("COMMERCE_ACTION_STARTED", 2);
        COMMERCE_ACTION_STARTED = enumC15618e3;
        EnumC15618e enumC15618e4 = new EnumC15618e("COMMERCE_ACTION_ENDED", 3);
        COMMERCE_ACTION_ENDED = enumC15618e4;
        EnumC15618e enumC15618e5 = new EnumC15618e("AGE_VERIFICATION_EXPIRATION_DATE", 4);
        AGE_VERIFICATION_EXPIRATION_DATE = enumC15618e5;
        EnumC15618e enumC15618e6 = new EnumC15618e("SUBSCRIPTION_STATUS_CHANGED", 5);
        SUBSCRIPTION_STATUS_CHANGED = enumC15618e6;
        EnumC15618e enumC15618e7 = new EnumC15618e("APP_FOREGROUND", 6);
        APP_FOREGROUND = enumC15618e7;
        EnumC15618e enumC15618e8 = new EnumC15618e("APP_BACKGROUND", 7);
        APP_BACKGROUND = enumC15618e8;
        EnumC15618e enumC15618e9 = new EnumC15618e("NETWORK_AVAILABILITY_CHANGE", 8);
        NETWORK_AVAILABILITY_CHANGE = enumC15618e9;
        EnumC15618e enumC15618e10 = new EnumC15618e("STORE_FRONT_UPDATE", 9);
        STORE_FRONT_UPDATE = enumC15618e10;
        EnumC15618e enumC15618e11 = new EnumC15618e("SOCIAL_ONBOARDED_CHANGED", 10);
        SOCIAL_ONBOARDED_CHANGED = enumC15618e11;
        EnumC15618e enumC15618e12 = new EnumC15618e("SOCIAL_PROFILE_BLOCK_STATUS_CHANGED", 11);
        SOCIAL_PROFILE_BLOCK_STATUS_CHANGED = enumC15618e12;
        EnumC15618e enumC15618e13 = new EnumC15618e("SOCIAL_PROFILE_FOLLOWER_REMOVED", 12);
        SOCIAL_PROFILE_FOLLOWER_REMOVED = enumC15618e13;
        EnumC15618e enumC15618e14 = new EnumC15618e("SONOS_AUTH_RESULT", 13);
        SONOS_AUTH_RESULT = enumC15618e14;
        EnumC15618e[] enumC15618eArr = {enumC15618e, enumC15618e2, enumC15618e3, enumC15618e4, enumC15618e5, enumC15618e6, enumC15618e7, enumC15618e8, enumC15618e9, enumC15618e10, enumC15618e11, enumC15618e12, enumC15618e13, enumC15618e14};
        $VALUES = enumC15618eArr;
        $ENTRIES = C17167h0.m21477e(enumC15618eArr);
    }

    public EnumC15618e() {
        throw null;
    }

    public static EnumC15618e valueOf(String str) {
        return (EnumC15618e) Enum.valueOf(EnumC15618e.class, str);
    }

    public static EnumC15618e[] values() {
        return (EnumC15618e[]) $VALUES.clone();
    }
}
