package com.apple.android.music.viewmodel;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ h[] $VALUES;
    public static final h AUTO;
    public static final h DARK;
    public static final h LIGHT;

    static {
        h hVar = new h("AUTO", 0);
        AUTO = hVar;
        h hVar2 = new h("LIGHT", 1);
        LIGHT = hVar2;
        h hVar3 = new h("DARK", 2);
        DARK = hVar3;
        h[] hVarArr = {hVar, hVar2, hVar3};
        $VALUES = hVarArr;
        $ENTRIES = C4609h0.e(hVarArr);
    }

    public h() {
        throw null;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) $VALUES.clone();
    }
}
