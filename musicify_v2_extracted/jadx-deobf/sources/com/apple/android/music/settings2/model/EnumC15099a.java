package com.apple.android.music.settings2.model;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.settings2.model.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC15099a {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC15099a[] $VALUES;
    public static final EnumC15099a CELLULAR;
    public static final a Companion;
    public static final EnumC15099a DOWNLOAD;
    public static final String KEY_AUDIO_TYPE = "audio_type";
    public static final EnumC15099a WIFI;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        EnumC15099a enumC15099a = new EnumC15099a("CELLULAR", 0);
        CELLULAR = enumC15099a;
        EnumC15099a enumC15099a2 = new EnumC15099a("WIFI", 1);
        WIFI = enumC15099a2;
        EnumC15099a enumC15099a3 = new EnumC15099a("DOWNLOAD", 2);
        DOWNLOAD = enumC15099a3;
        EnumC15099a[] enumC15099aArr = {enumC15099a, enumC15099a2, enumC15099a3};
        $VALUES = enumC15099aArr;
        $ENTRIES = C17167h0.m21477e(enumC15099aArr);
        Companion = new a();
    }

    public EnumC15099a() {
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC18961a<EnumC15099a> m19118a() {
        return $ENTRIES;
    }

    public static EnumC15099a valueOf(String str) {
        return (EnumC15099a) Enum.valueOf(EnumC15099a.class, str);
    }

    public static EnumC15099a[] values() {
        return (EnumC15099a[]) $VALUES.clone();
    }
}
