package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/playback/model/PlaybackInitiationMode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "INITIALIZED", "PLAYER", "PLAYER_RESTORATION", "USER_TAP_ITEM", "USER_TAP_PLAY", "USER_TAP_SKIP", "isUserInitiated", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum PlaybackInitiationMode extends java.lang.Enum<com.apple.android.music.playback.model.PlaybackInitiationMode> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.playback.model.PlaybackInitiationMode[] $VALUES = null;
    public static final com.apple.android.music.playback.model.PlaybackInitiationMode INITIALIZED = null;
    public static final com.apple.android.music.playback.model.PlaybackInitiationMode PLAYER = null;
    public static final com.apple.android.music.playback.model.PlaybackInitiationMode PLAYER_RESTORATION = null;
    public static final com.apple.android.music.playback.model.PlaybackInitiationMode USER_TAP_ITEM = null;
    public static final com.apple.android.music.playback.model.PlaybackInitiationMode USER_TAP_PLAY = null;
    public static final com.apple.android.music.playback.model.PlaybackInitiationMode USER_TAP_SKIP = null;
    private final int value;

    private static final /* synthetic */ com.apple.android.music.playback.model.PlaybackInitiationMode[] $values() {
            com.apple.android.music.playback.model.PlaybackInitiationMode r0 = com.apple.android.music.playback.model.PlaybackInitiationMode.INITIALIZED
            com.apple.android.music.playback.model.PlaybackInitiationMode r1 = com.apple.android.music.playback.model.PlaybackInitiationMode.PLAYER
            com.apple.android.music.playback.model.PlaybackInitiationMode r2 = com.apple.android.music.playback.model.PlaybackInitiationMode.PLAYER_RESTORATION
            com.apple.android.music.playback.model.PlaybackInitiationMode r3 = com.apple.android.music.playback.model.PlaybackInitiationMode.USER_TAP_ITEM
            com.apple.android.music.playback.model.PlaybackInitiationMode r4 = com.apple.android.music.playback.model.PlaybackInitiationMode.USER_TAP_PLAY
            com.apple.android.music.playback.model.PlaybackInitiationMode r5 = com.apple.android.music.playback.model.PlaybackInitiationMode.USER_TAP_SKIP
            com.apple.android.music.playback.model.PlaybackInitiationMode[] r0 = new com.apple.android.music.playback.model.PlaybackInitiationMode[]{r0, r1, r2, r3, r4, r5}
            return r0
    }

    static {
            com.apple.android.music.playback.model.PlaybackInitiationMode r0 = new com.apple.android.music.playback.model.PlaybackInitiationMode
            r1 = 100
            java.lang.String r2 = "INITIALIZED"
            r3 = 0
            r0.<init>(r2, r3, r1)
            com.apple.android.music.playback.model.PlaybackInitiationMode.INITIALIZED = r0
            com.apple.android.music.playback.model.PlaybackInitiationMode r0 = new com.apple.android.music.playback.model.PlaybackInitiationMode
            r1 = 200(0xc8, float:2.8E-43)
            java.lang.String r2 = "PLAYER"
            r3 = 1
            r0.<init>(r2, r3, r1)
            com.apple.android.music.playback.model.PlaybackInitiationMode.PLAYER = r0
            com.apple.android.music.playback.model.PlaybackInitiationMode r0 = new com.apple.android.music.playback.model.PlaybackInitiationMode
            r1 = 201(0xc9, float:2.82E-43)
            java.lang.String r2 = "PLAYER_RESTORATION"
            r3 = 2
            r0.<init>(r2, r3, r1)
            com.apple.android.music.playback.model.PlaybackInitiationMode.PLAYER_RESTORATION = r0
            com.apple.android.music.playback.model.PlaybackInitiationMode r0 = new com.apple.android.music.playback.model.PlaybackInitiationMode
            r1 = 300(0x12c, float:4.2E-43)
            java.lang.String r2 = "USER_TAP_ITEM"
            r3 = 3
            r0.<init>(r2, r3, r1)
            com.apple.android.music.playback.model.PlaybackInitiationMode.USER_TAP_ITEM = r0
            com.apple.android.music.playback.model.PlaybackInitiationMode r0 = new com.apple.android.music.playback.model.PlaybackInitiationMode
            r1 = 301(0x12d, float:4.22E-43)
            java.lang.String r2 = "USER_TAP_PLAY"
            r3 = 4
            r0.<init>(r2, r3, r1)
            com.apple.android.music.playback.model.PlaybackInitiationMode.USER_TAP_PLAY = r0
            com.apple.android.music.playback.model.PlaybackInitiationMode r0 = new com.apple.android.music.playback.model.PlaybackInitiationMode
            r1 = 302(0x12e, float:4.23E-43)
            java.lang.String r2 = "USER_TAP_SKIP"
            r3 = 5
            r0.<init>(r2, r3, r1)
            com.apple.android.music.playback.model.PlaybackInitiationMode.USER_TAP_SKIP = r0
            com.apple.android.music.playback.model.PlaybackInitiationMode[] r0 = $values()
            com.apple.android.music.playback.model.PlaybackInitiationMode.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.playback.model.PlaybackInitiationMode.$ENTRIES = r0
            return
    }

    private PlaybackInitiationMode(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static p169hi.a<com.apple.android.music.playback.model.PlaybackInitiationMode> getEntries() {
            hi.a r0 = com.apple.android.music.playback.model.PlaybackInitiationMode.$ENTRIES
            return r0
    }

    public static com.apple.android.music.playback.model.PlaybackInitiationMode valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.playback.model.PlaybackInitiationMode> r0 = com.apple.android.music.playback.model.PlaybackInitiationMode.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.playback.model.PlaybackInitiationMode r1 = (com.apple.android.music.playback.model.PlaybackInitiationMode) r1
            return r1
    }

    public static com.apple.android.music.playback.model.PlaybackInitiationMode[] values() {
            com.apple.android.music.playback.model.PlaybackInitiationMode[] r0 = com.apple.android.music.playback.model.PlaybackInitiationMode.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.playback.model.PlaybackInitiationMode[] r0 = (com.apple.android.music.playback.model.PlaybackInitiationMode[]) r0
            return r0
    }

    public final int getValue() {
            r0 = this;
            int r0 = r0.value
            return r0
    }

    public final boolean isUserInitiated() {
            r3 = this;
            com.apple.android.music.playback.model.PlaybackInitiationMode r0 = com.apple.android.music.playback.model.PlaybackInitiationMode.USER_TAP_ITEM
            com.apple.android.music.playback.model.PlaybackInitiationMode r1 = com.apple.android.music.playback.model.PlaybackInitiationMode.USER_TAP_PLAY
            com.apple.android.music.playback.model.PlaybackInitiationMode r2 = com.apple.android.music.playback.model.PlaybackInitiationMode.USER_TAP_SKIP
            com.apple.android.music.playback.model.PlaybackInitiationMode[] r0 = new com.apple.android.music.playback.model.PlaybackInitiationMode[]{r0, r1, r2}
            java.util.Set r0 = p042bi.n.q0(r0)
            boolean r3 = r0.contains(r3)
            return r3
    }
}
