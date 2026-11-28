package com.apple.android.music.settings2.model;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a CELLULAR;
    public static final C0600a Companion;
    public static final a DOWNLOAD;
    public static final String KEY_AUDIO_TYPE = "audio_type";
    public static final a WIFI;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0600a {
    }

    static {
        a aVar = new a("CELLULAR", 0);
        CELLULAR = aVar;
        a aVar2 = new a("WIFI", 1);
        WIFI = aVar2;
        a aVar3 = new a("DOWNLOAD", 2);
        DOWNLOAD = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        $VALUES = aVarArr;
        $ENTRIES = C4609h0.e(aVarArr);
        Companion = new C0600a();
    }

    public a() {
        throw null;
    }

    public static p169hi.a<a> a() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
