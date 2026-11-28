package com.apple.android.music.lyrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum b extends java.lang.Enum<com.apple.android.music.lyrics.b> {
    private static final /* synthetic */ com.apple.android.music.lyrics.b[] $VALUES = null;
    public static final com.apple.android.music.lyrics.b ERROR = null;
    public static final com.apple.android.music.lyrics.b LOADING = null;
    public static final com.apple.android.music.lyrics.b SUCCESS = null;

    static {
            com.apple.android.music.lyrics.b r0 = new com.apple.android.music.lyrics.b
            java.lang.String r1 = "LOADING"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.lyrics.b.LOADING = r0
            com.apple.android.music.lyrics.b r1 = new com.apple.android.music.lyrics.b
            java.lang.String r2 = "ERROR"
            r3 = 1
            r1.<init>(r2, r3)
            com.apple.android.music.lyrics.b.ERROR = r1
            com.apple.android.music.lyrics.b r2 = new com.apple.android.music.lyrics.b
            java.lang.String r3 = "SUCCESS"
            r4 = 2
            r2.<init>(r3, r4)
            com.apple.android.music.lyrics.b.SUCCESS = r2
            com.apple.android.music.lyrics.b[] r0 = new com.apple.android.music.lyrics.b[]{r0, r1, r2}
            com.apple.android.music.lyrics.b.$VALUES = r0
            return
    }

    public b() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static com.apple.android.music.lyrics.b valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.lyrics.b> r0 = com.apple.android.music.lyrics.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.lyrics.b r1 = (com.apple.android.music.lyrics.b) r1
            return r1
    }

    public static com.apple.android.music.lyrics.b[] values() {
            com.apple.android.music.lyrics.b[] r0 = com.apple.android.music.lyrics.b.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.lyrics.b[] r0 = (com.apple.android.music.lyrics.b[]) r0
            return r0
    }
}
