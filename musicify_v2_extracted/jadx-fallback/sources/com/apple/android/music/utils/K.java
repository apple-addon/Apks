package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum K extends java.lang.Enum<com.apple.android.music.utils.K> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.utils.K[] $VALUES = null;
    public static final com.apple.android.music.utils.K.a Companion = null;
    public static final com.apple.android.music.utils.K FOLDABLE = null;
    public static final com.apple.android.music.utils.K PHONE = null;
    public static final int SMALLEST_WIDTH_TABLET = 600;
    public static final com.apple.android.music.utils.K TABLET = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.utils.K r0 = new com.apple.android.music.utils.K
            java.lang.String r1 = "PHONE"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.utils.K.PHONE = r0
            com.apple.android.music.utils.K r1 = new com.apple.android.music.utils.K
            java.lang.String r2 = "TABLET"
            r3 = 1
            r1.<init>(r2, r3)
            com.apple.android.music.utils.K.TABLET = r1
            com.apple.android.music.utils.K r2 = new com.apple.android.music.utils.K
            java.lang.String r3 = "FOLDABLE"
            r4 = 2
            r2.<init>(r3, r4)
            com.apple.android.music.utils.K.FOLDABLE = r2
            com.apple.android.music.utils.K[] r0 = new com.apple.android.music.utils.K[]{r0, r1, r2}
            com.apple.android.music.utils.K.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.utils.K.$ENTRIES = r0
            com.apple.android.music.utils.K$a r0 = new com.apple.android.music.utils.K$a
            r0.<init>()
            com.apple.android.music.utils.K.Companion = r0
            return
    }

    public K() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static com.apple.android.music.utils.K valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.utils.K> r0 = com.apple.android.music.utils.K.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.utils.K r1 = (com.apple.android.music.utils.K) r1
            return r1
    }

    public static com.apple.android.music.utils.K[] values() {
            com.apple.android.music.utils.K[] r0 = com.apple.android.music.utils.K.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.utils.K[] r0 = (com.apple.android.music.utils.K[]) r0
            return r0
    }
}
