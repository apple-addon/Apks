package com.apple.android.music.navigation.deeplink;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC13417y {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC13417y[] $VALUES;
    public static final EnumC13417y APP;
    public static final EnumC13417y APP_ACTIVITY_LEVEL;
    public static final EnumC13417y BROWSER;
    public static final EnumC13417y COMMERCE;
    public static final EnumC13417y NONE;

    static {
        EnumC13417y enumC13417y = new EnumC13417y("APP", 0);
        APP = enumC13417y;
        EnumC13417y enumC13417y2 = new EnumC13417y("APP_ACTIVITY_LEVEL", 1);
        APP_ACTIVITY_LEVEL = enumC13417y2;
        EnumC13417y enumC13417y3 = new EnumC13417y("COMMERCE", 2);
        COMMERCE = enumC13417y3;
        EnumC13417y enumC13417y4 = new EnumC13417y("BROWSER", 3);
        BROWSER = enumC13417y4;
        EnumC13417y enumC13417y5 = new EnumC13417y("NONE", 4);
        NONE = enumC13417y5;
        EnumC13417y[] enumC13417yArr = {enumC13417y, enumC13417y2, enumC13417y3, enumC13417y4, enumC13417y5};
        $VALUES = enumC13417yArr;
        $ENTRIES = C17167h0.m21477e(enumC13417yArr);
    }

    public EnumC13417y() {
        throw null;
    }

    public static EnumC13417y valueOf(String str) {
        return (EnumC13417y) Enum.valueOf(EnumC13417y.class, str);
    }

    public static EnumC13417y[] values() {
        return (EnumC13417y[]) $VALUES.clone();
    }
}
