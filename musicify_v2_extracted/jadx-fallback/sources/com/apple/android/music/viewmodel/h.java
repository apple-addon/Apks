package com.apple.android.music.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum h extends java.lang.Enum<com.apple.android.music.viewmodel.h> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.viewmodel.h[] $VALUES = null;
    public static final com.apple.android.music.viewmodel.h AUTO = null;
    public static final com.apple.android.music.viewmodel.h DARK = null;
    public static final com.apple.android.music.viewmodel.h LIGHT = null;

    static {
            com.apple.android.music.viewmodel.h r0 = new com.apple.android.music.viewmodel.h
            java.lang.String r1 = "AUTO"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.viewmodel.h.AUTO = r0
            com.apple.android.music.viewmodel.h r1 = new com.apple.android.music.viewmodel.h
            java.lang.String r2 = "LIGHT"
            r3 = 1
            r1.<init>(r2, r3)
            com.apple.android.music.viewmodel.h.LIGHT = r1
            com.apple.android.music.viewmodel.h r2 = new com.apple.android.music.viewmodel.h
            java.lang.String r3 = "DARK"
            r4 = 2
            r2.<init>(r3, r4)
            com.apple.android.music.viewmodel.h.DARK = r2
            com.apple.android.music.viewmodel.h[] r0 = new com.apple.android.music.viewmodel.h[]{r0, r1, r2}
            com.apple.android.music.viewmodel.h.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.viewmodel.h.$ENTRIES = r0
            return
    }

    public h() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static com.apple.android.music.viewmodel.h valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.viewmodel.h> r0 = com.apple.android.music.viewmodel.h.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.viewmodel.h r1 = (com.apple.android.music.viewmodel.h) r1
            return r1
    }

    public static com.apple.android.music.viewmodel.h[] values() {
            com.apple.android.music.viewmodel.h[] r0 = com.apple.android.music.viewmodel.h.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.viewmodel.h[] r0 = (com.apple.android.music.viewmodel.h[]) r0
            return r0
    }
}
