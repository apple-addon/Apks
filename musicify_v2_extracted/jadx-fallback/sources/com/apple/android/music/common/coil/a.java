package com.apple.android.music.common.coil;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum a extends java.lang.Enum<com.apple.android.music.common.coil.a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.common.coil.a[] $VALUES = null;
    public static final com.apple.android.music.common.coil.a JPG = null;
    public static final com.apple.android.music.common.coil.a PNG = null;
    private final java.lang.String text;

    static {
            com.apple.android.music.common.coil.a r0 = new com.apple.android.music.common.coil.a
            java.lang.String r1 = "jpg"
            java.lang.String r2 = "JPG"
            r3 = 0
            r0.<init>(r2, r3, r1)
            com.apple.android.music.common.coil.a.JPG = r0
            com.apple.android.music.common.coil.a r1 = new com.apple.android.music.common.coil.a
            java.lang.String r2 = "png"
            java.lang.String r3 = "PNG"
            r4 = 1
            r1.<init>(r3, r4, r2)
            com.apple.android.music.common.coil.a.PNG = r1
            com.apple.android.music.common.coil.a[] r0 = new com.apple.android.music.common.coil.a[]{r0, r1}
            com.apple.android.music.common.coil.a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.common.coil.a.$ENTRIES = r0
            return
    }

    public a(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.text = r3
            return
    }

    public static com.apple.android.music.common.coil.a valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.common.coil.a> r0 = com.apple.android.music.common.coil.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.common.coil.a r1 = (com.apple.android.music.common.coil.a) r1
            return r1
    }

    public static com.apple.android.music.common.coil.a[] values() {
            com.apple.android.music.common.coil.a[] r0 = com.apple.android.music.common.coil.a.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.common.coil.a[] r0 = (com.apple.android.music.common.coil.a[]) r0
            return r0
    }

    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.text
            return r0
    }
}
