package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum j extends java.lang.Enum<com.apple.android.music.collection.mediaapi.viewmodel.j> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.j[] $VALUES = null;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.j ERROR = null;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.j GENERATED_TRACKS_LOADED = null;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.j GENERATING = null;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.j IDLE = null;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.j INPUT = null;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.j LOADED = null;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.j PRE_INPUT = null;
    public static final com.apple.android.music.collection.mediaapi.viewmodel.j REFINING = null;

    static {
            com.apple.android.music.collection.mediaapi.viewmodel.j r0 = new com.apple.android.music.collection.mediaapi.viewmodel.j
            java.lang.String r1 = "IDLE"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.collection.mediaapi.viewmodel.j.IDLE = r0
            com.apple.android.music.collection.mediaapi.viewmodel.j r1 = new com.apple.android.music.collection.mediaapi.viewmodel.j
            java.lang.String r2 = "PRE_INPUT"
            r3 = 1
            r1.<init>(r2, r3)
            com.apple.android.music.collection.mediaapi.viewmodel.j.PRE_INPUT = r1
            com.apple.android.music.collection.mediaapi.viewmodel.j r2 = new com.apple.android.music.collection.mediaapi.viewmodel.j
            java.lang.String r3 = "INPUT"
            r4 = 2
            r2.<init>(r3, r4)
            com.apple.android.music.collection.mediaapi.viewmodel.j.INPUT = r2
            com.apple.android.music.collection.mediaapi.viewmodel.j r3 = new com.apple.android.music.collection.mediaapi.viewmodel.j
            java.lang.String r4 = "GENERATING"
            r5 = 3
            r3.<init>(r4, r5)
            com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATING = r3
            com.apple.android.music.collection.mediaapi.viewmodel.j r4 = new com.apple.android.music.collection.mediaapi.viewmodel.j
            java.lang.String r5 = "LOADED"
            r6 = 4
            r4.<init>(r5, r6)
            com.apple.android.music.collection.mediaapi.viewmodel.j.LOADED = r4
            com.apple.android.music.collection.mediaapi.viewmodel.j r5 = new com.apple.android.music.collection.mediaapi.viewmodel.j
            java.lang.String r6 = "GENERATED_TRACKS_LOADED"
            r7 = 5
            r5.<init>(r6, r7)
            com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATED_TRACKS_LOADED = r5
            com.apple.android.music.collection.mediaapi.viewmodel.j r6 = new com.apple.android.music.collection.mediaapi.viewmodel.j
            java.lang.String r7 = "REFINING"
            r8 = 6
            r6.<init>(r7, r8)
            com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING = r6
            com.apple.android.music.collection.mediaapi.viewmodel.j r7 = new com.apple.android.music.collection.mediaapi.viewmodel.j
            java.lang.String r8 = "ERROR"
            r9 = 7
            r7.<init>(r8, r9)
            com.apple.android.music.collection.mediaapi.viewmodel.j.ERROR = r7
            com.apple.android.music.collection.mediaapi.viewmodel.j[] r0 = new com.apple.android.music.collection.mediaapi.viewmodel.j[]{r0, r1, r2, r3, r4, r5, r6, r7}
            com.apple.android.music.collection.mediaapi.viewmodel.j.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.collection.mediaapi.viewmodel.j.$ENTRIES = r0
            return
    }

    public j() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static com.apple.android.music.collection.mediaapi.viewmodel.j valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.j> r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.collection.mediaapi.viewmodel.j r1 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r1
            return r1
    }

    public static com.apple.android.music.collection.mediaapi.viewmodel.j[] values() {
            com.apple.android.music.collection.mediaapi.viewmodel.j[] r0 = com.apple.android.music.collection.mediaapi.viewmodel.j.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.collection.mediaapi.viewmodel.j[] r0 = (com.apple.android.music.collection.mediaapi.viewmodel.j[]) r0
            return r0
    }
}
