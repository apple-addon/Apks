package com.apple.android.music.viewmodel;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final e ACCOUNT_CHANGE;
    public static final e AGE_VERIFICATION_EXPIRATION_DATE;
    public static final e APP_BACKGROUND;
    public static final e APP_FOREGROUND;
    public static final e COMMERCE_ACTION_ENDED;
    public static final e COMMERCE_ACTION_STARTED;
    public static final e MODAL_DISMISSED;
    public static final e NETWORK_AVAILABILITY_CHANGE;
    public static final e SOCIAL_ONBOARDED_CHANGED;
    public static final e SOCIAL_PROFILE_BLOCK_STATUS_CHANGED;
    public static final e SOCIAL_PROFILE_FOLLOWER_REMOVED;
    public static final e SONOS_AUTH_RESULT;
    public static final e STORE_FRONT_UPDATE;
    public static final e SUBSCRIPTION_STATUS_CHANGED;

    static {
        e eVar = new e("ACCOUNT_CHANGE", 0);
        ACCOUNT_CHANGE = eVar;
        e eVar2 = new e("MODAL_DISMISSED", 1);
        MODAL_DISMISSED = eVar2;
        e eVar3 = new e("COMMERCE_ACTION_STARTED", 2);
        COMMERCE_ACTION_STARTED = eVar3;
        e eVar4 = new e("COMMERCE_ACTION_ENDED", 3);
        COMMERCE_ACTION_ENDED = eVar4;
        e eVar5 = new e("AGE_VERIFICATION_EXPIRATION_DATE", 4);
        AGE_VERIFICATION_EXPIRATION_DATE = eVar5;
        e eVar6 = new e("SUBSCRIPTION_STATUS_CHANGED", 5);
        SUBSCRIPTION_STATUS_CHANGED = eVar6;
        e eVar7 = new e("APP_FOREGROUND", 6);
        APP_FOREGROUND = eVar7;
        e eVar8 = new e("APP_BACKGROUND", 7);
        APP_BACKGROUND = eVar8;
        e eVar9 = new e("NETWORK_AVAILABILITY_CHANGE", 8);
        NETWORK_AVAILABILITY_CHANGE = eVar9;
        e eVar10 = new e("STORE_FRONT_UPDATE", 9);
        STORE_FRONT_UPDATE = eVar10;
        e eVar11 = new e("SOCIAL_ONBOARDED_CHANGED", 10);
        SOCIAL_ONBOARDED_CHANGED = eVar11;
        e eVar12 = new e("SOCIAL_PROFILE_BLOCK_STATUS_CHANGED", 11);
        SOCIAL_PROFILE_BLOCK_STATUS_CHANGED = eVar12;
        e eVar13 = new e("SOCIAL_PROFILE_FOLLOWER_REMOVED", 12);
        SOCIAL_PROFILE_FOLLOWER_REMOVED = eVar13;
        e eVar14 = new e("SONOS_AUTH_RESULT", 13);
        SONOS_AUTH_RESULT = eVar14;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, eVar9, eVar10, eVar11, eVar12, eVar13, eVar14};
        $VALUES = eVarArr;
        $ENTRIES = C4609h0.e(eVarArr);
    }

    public e() {
        throw null;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
