package com.apple.android.music.mli;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum n extends java.lang.Enum<com.apple.android.music.mli.n> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.mli.n[] $VALUES = null;
    public static final com.apple.android.music.mli.n COMPLETE = null;
    public static final com.apple.android.music.mli.n REQUIRES_REVIEW = null;
    public static final com.apple.android.music.mli.n REVIEWED = null;
    public static final com.apple.android.music.mli.n STARTED = null;
    public static final com.apple.android.music.mli.n TRANSFERRING = null;
    public static final com.apple.android.music.mli.n UNKNOWN = null;
    private final java.lang.String value;

    static {
            com.apple.android.music.mli.n r0 = new com.apple.android.music.mli.n
            java.lang.String r1 = "unknown"
            java.lang.String r2 = "UNKNOWN"
            r3 = 0
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mli.n.UNKNOWN = r0
            com.apple.android.music.mli.n r1 = new com.apple.android.music.mli.n
            java.lang.String r2 = "started"
            java.lang.String r3 = "STARTED"
            r4 = 1
            r1.<init>(r3, r4, r2)
            com.apple.android.music.mli.n.STARTED = r1
            com.apple.android.music.mli.n r2 = new com.apple.android.music.mli.n
            java.lang.String r3 = "transferring"
            java.lang.String r4 = "TRANSFERRING"
            r5 = 2
            r2.<init>(r4, r5, r3)
            com.apple.android.music.mli.n.TRANSFERRING = r2
            com.apple.android.music.mli.n r3 = new com.apple.android.music.mli.n
            java.lang.String r4 = "requiresReview"
            java.lang.String r5 = "REQUIRES_REVIEW"
            r6 = 3
            r3.<init>(r5, r6, r4)
            com.apple.android.music.mli.n.REQUIRES_REVIEW = r3
            com.apple.android.music.mli.n r4 = new com.apple.android.music.mli.n
            java.lang.String r5 = "reviewed"
            java.lang.String r6 = "REVIEWED"
            r7 = 4
            r4.<init>(r6, r7, r5)
            com.apple.android.music.mli.n.REVIEWED = r4
            com.apple.android.music.mli.n r5 = new com.apple.android.music.mli.n
            java.lang.String r6 = "complete"
            java.lang.String r7 = "COMPLETE"
            r8 = 5
            r5.<init>(r7, r8, r6)
            com.apple.android.music.mli.n.COMPLETE = r5
            com.apple.android.music.mli.n[] r0 = new com.apple.android.music.mli.n[]{r0, r1, r2, r3, r4, r5}
            com.apple.android.music.mli.n.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.mli.n.$ENTRIES = r0
            return
    }

    public n(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static com.apple.android.music.mli.n valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.mli.n> r0 = com.apple.android.music.mli.n.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.mli.n r1 = (com.apple.android.music.mli.n) r1
            return r1
    }

    public static com.apple.android.music.mli.n[] values() {
            com.apple.android.music.mli.n[] r0 = com.apple.android.music.mli.n.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.mli.n[] r0 = (com.apple.android.music.mli.n[]) r0
            return r0
    }

    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.value
            return r0
    }
}
