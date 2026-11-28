package com.apple.android.music.navigation.deeplink;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class y {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ y[] $VALUES;
    public static final y APP;
    public static final y APP_ACTIVITY_LEVEL;
    public static final y BROWSER;
    public static final y COMMERCE;
    public static final y NONE;

    static {
        y yVar = new y("APP", 0);
        APP = yVar;
        y yVar2 = new y("APP_ACTIVITY_LEVEL", 1);
        APP_ACTIVITY_LEVEL = yVar2;
        y yVar3 = new y("COMMERCE", 2);
        COMMERCE = yVar3;
        y yVar4 = new y("BROWSER", 3);
        BROWSER = yVar4;
        y yVar5 = new y("NONE", 4);
        NONE = yVar5;
        y[] yVarArr = {yVar, yVar2, yVar3, yVar4, yVar5};
        $VALUES = yVarArr;
        $ENTRIES = C4609h0.e(yVarArr);
    }

    public y() {
        throw null;
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) $VALUES.clone();
    }
}
