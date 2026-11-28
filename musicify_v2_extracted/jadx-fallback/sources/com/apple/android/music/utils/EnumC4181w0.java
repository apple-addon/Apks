package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum EnumC4181w0 extends java.lang.Enum<com.apple.android.music.utils.EnumC4181w0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.utils.EnumC4181w0[] $VALUES = null;
    public static final com.apple.android.music.utils.EnumC4181w0 COVER_ONLY = null;
    public static final com.apple.android.music.utils.EnumC4181w0 EXISTING_PLAYLIST = null;
    public static final com.apple.android.music.utils.EnumC4181w0 NEW_PLAYLIST = null;
    public static final com.apple.android.music.utils.EnumC4181w0 NEW_PLAYLIST_WITH_TRACKS = null;

    static {
            com.apple.android.music.utils.w0 r0 = new com.apple.android.music.utils.w0
            java.lang.String r1 = "NEW_PLAYLIST"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.utils.EnumC4181w0.NEW_PLAYLIST = r0
            com.apple.android.music.utils.w0 r1 = new com.apple.android.music.utils.w0
            java.lang.String r2 = "NEW_PLAYLIST_WITH_TRACKS"
            r3 = 1
            r1.<init>(r2, r3)
            com.apple.android.music.utils.EnumC4181w0.NEW_PLAYLIST_WITH_TRACKS = r1
            com.apple.android.music.utils.w0 r2 = new com.apple.android.music.utils.w0
            java.lang.String r3 = "EXISTING_PLAYLIST"
            r4 = 2
            r2.<init>(r3, r4)
            com.apple.android.music.utils.EnumC4181w0.EXISTING_PLAYLIST = r2
            com.apple.android.music.utils.w0 r3 = new com.apple.android.music.utils.w0
            java.lang.String r4 = "COVER_ONLY"
            r5 = 3
            r3.<init>(r4, r5)
            com.apple.android.music.utils.EnumC4181w0.COVER_ONLY = r3
            com.apple.android.music.utils.w0[] r0 = new com.apple.android.music.utils.EnumC4181w0[]{r0, r1, r2, r3}
            com.apple.android.music.utils.EnumC4181w0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.utils.EnumC4181w0.$ENTRIES = r0
            return
    }

    public EnumC4181w0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static com.apple.android.music.utils.EnumC4181w0 valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.utils.w0> r0 = com.apple.android.music.utils.EnumC4181w0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.utils.w0 r1 = (com.apple.android.music.utils.EnumC4181w0) r1
            return r1
    }

    public static com.apple.android.music.utils.EnumC4181w0[] values() {
            com.apple.android.music.utils.w0[] r0 = com.apple.android.music.utils.EnumC4181w0.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.utils.w0[] r0 = (com.apple.android.music.utils.EnumC4181w0[]) r0
            return r0
    }
}
