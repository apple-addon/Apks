package com.apple.android.music.collection.mediaapi.viewmodel;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC11147a {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC11147a[] $VALUES;
    public static final EnumC11147a ADD;
    public static final EnumC11147a DOWNLOAD;
    public static final EnumC11147a DOWNLOADED;
    public static final EnumC11147a DOWNLOADING;
    public static final EnumC11147a LOADING;

    static {
        EnumC11147a enumC11147a = new EnumC11147a("ADD", 0);
        ADD = enumC11147a;
        EnumC11147a enumC11147a2 = new EnumC11147a("DOWNLOAD", 1);
        DOWNLOAD = enumC11147a2;
        EnumC11147a enumC11147a3 = new EnumC11147a("DOWNLOADED", 2);
        DOWNLOADED = enumC11147a3;
        EnumC11147a enumC11147a4 = new EnumC11147a("DOWNLOADING", 3);
        DOWNLOADING = enumC11147a4;
        EnumC11147a enumC11147a5 = new EnumC11147a("LOADING", 4);
        LOADING = enumC11147a5;
        EnumC11147a[] enumC11147aArr = {enumC11147a, enumC11147a2, enumC11147a3, enumC11147a4, enumC11147a5};
        $VALUES = enumC11147aArr;
        $ENTRIES = C17167h0.m21477e(enumC11147aArr);
    }

    public EnumC11147a() {
        throw null;
    }

    public static EnumC11147a valueOf(String str) {
        return (EnumC11147a) Enum.valueOf(EnumC11147a.class, str);
    }

    public static EnumC11147a[] values() {
        return (EnumC11147a[]) $VALUES.clone();
    }
}
