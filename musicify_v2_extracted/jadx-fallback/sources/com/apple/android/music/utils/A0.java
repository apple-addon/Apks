package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum A0 extends java.lang.Enum<com.apple.android.music.utils.A0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.utils.A0[] $VALUES = null;
    public static final com.apple.android.music.utils.A0 CAMERA = null;
    public static final com.apple.android.music.utils.A0 CANCEL = null;
    public static final com.apple.android.music.utils.A0.a Companion = null;
    public static final com.apple.android.music.utils.A0 FILE = null;
    public static final com.apple.android.music.utils.A0 NAME = null;
    public static final com.apple.android.music.utils.A0 REMOVE = null;
    private final int value;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.utils.A0 r0 = new com.apple.android.music.utils.A0
            r1 = 2132019464(0x7f140908, float:1.9677264E38)
            java.lang.String r2 = "CAMERA"
            r3 = 0
            r0.<init>(r2, r3, r1)
            com.apple.android.music.utils.A0.CAMERA = r0
            com.apple.android.music.utils.A0 r1 = new com.apple.android.music.utils.A0
            r2 = 2132019466(0x7f14090a, float:1.9677268E38)
            java.lang.String r3 = "FILE"
            r4 = 1
            r1.<init>(r3, r4, r2)
            com.apple.android.music.utils.A0.FILE = r1
            com.apple.android.music.utils.A0 r2 = new com.apple.android.music.utils.A0
            r3 = 2132019468(0x7f14090c, float:1.9677272E38)
            java.lang.String r4 = "REMOVE"
            r5 = 2
            r2.<init>(r4, r5, r3)
            com.apple.android.music.utils.A0.REMOVE = r2
            com.apple.android.music.utils.A0 r3 = new com.apple.android.music.utils.A0
            r4 = 2132019467(0x7f14090b, float:1.967727E38)
            java.lang.String r5 = "NAME"
            r6 = 3
            r3.<init>(r5, r6, r4)
            com.apple.android.music.utils.A0.NAME = r3
            com.apple.android.music.utils.A0 r4 = new com.apple.android.music.utils.A0
            r5 = 2132019465(0x7f140909, float:1.9677266E38)
            java.lang.String r6 = "CANCEL"
            r7 = 4
            r4.<init>(r6, r7, r5)
            com.apple.android.music.utils.A0.CANCEL = r4
            com.apple.android.music.utils.A0[] r0 = new com.apple.android.music.utils.A0[]{r0, r1, r2, r3, r4}
            com.apple.android.music.utils.A0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.utils.A0.$ENTRIES = r0
            com.apple.android.music.utils.A0$a r0 = new com.apple.android.music.utils.A0$a
            r0.<init>()
            com.apple.android.music.utils.A0.Companion = r0
            return
    }

    public A0(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static com.apple.android.music.utils.A0 valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.utils.A0> r0 = com.apple.android.music.utils.A0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.utils.A0 r1 = (com.apple.android.music.utils.A0) r1
            return r1
    }

    public static com.apple.android.music.utils.A0[] values() {
            com.apple.android.music.utils.A0[] r0 = com.apple.android.music.utils.A0.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.utils.A0[] r0 = (com.apple.android.music.utils.A0[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.value
            return r0
    }
}
