package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum O extends java.lang.Enum<com.apple.android.music.player.O> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.player.O[] $VALUES = null;
    public static final com.apple.android.music.player.O LYRICS = null;
    public static final com.apple.android.music.player.O PRONUNCIATION = null;
    public static final com.apple.android.music.player.O TRANSLITERATION = null;

    static {
            com.apple.android.music.player.O r0 = new com.apple.android.music.player.O
            java.lang.String r1 = "LYRICS"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.player.O.LYRICS = r0
            com.apple.android.music.player.O r1 = new com.apple.android.music.player.O
            java.lang.String r2 = "TRANSLITERATION"
            r3 = 1
            r1.<init>(r2, r3)
            com.apple.android.music.player.O.TRANSLITERATION = r1
            com.apple.android.music.player.O r2 = new com.apple.android.music.player.O
            java.lang.String r3 = "PRONUNCIATION"
            r4 = 2
            r2.<init>(r3, r4)
            com.apple.android.music.player.O.PRONUNCIATION = r2
            com.apple.android.music.player.O[] r0 = new com.apple.android.music.player.O[]{r0, r1, r2}
            com.apple.android.music.player.O.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.player.O.$ENTRIES = r0
            return
    }

    public O() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p169hi.a<com.apple.android.music.player.O> a() {
            hi.a r0 = com.apple.android.music.player.O.$ENTRIES
            return r0
    }

    public static com.apple.android.music.player.O valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.player.O> r0 = com.apple.android.music.player.O.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.player.O r1 = (com.apple.android.music.player.O) r1
            return r1
    }

    public static com.apple.android.music.player.O[] values() {
            com.apple.android.music.player.O[] r0 = com.apple.android.music.player.O.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.player.O[] r0 = (com.apple.android.music.player.O[]) r0
            return r0
    }
}
