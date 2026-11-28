package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/MilestoneType;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "SONG", "ARTIST", "LISTEN_TIME", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum MilestoneType extends java.lang.Enum<com.apple.android.music.mediaapi.models.MilestoneType> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.mediaapi.models.MilestoneType[] $VALUES = null;
    public static final com.apple.android.music.mediaapi.models.MilestoneType ARTIST = null;
    public static final com.apple.android.music.mediaapi.models.MilestoneType LISTEN_TIME = null;
    public static final com.apple.android.music.mediaapi.models.MilestoneType SONG = null;
    private final java.lang.String key;

    private static final /* synthetic */ com.apple.android.music.mediaapi.models.MilestoneType[] $values() {
            com.apple.android.music.mediaapi.models.MilestoneType r0 = com.apple.android.music.mediaapi.models.MilestoneType.SONG
            com.apple.android.music.mediaapi.models.MilestoneType r1 = com.apple.android.music.mediaapi.models.MilestoneType.ARTIST
            com.apple.android.music.mediaapi.models.MilestoneType r2 = com.apple.android.music.mediaapi.models.MilestoneType.LISTEN_TIME
            com.apple.android.music.mediaapi.models.MilestoneType[] r0 = new com.apple.android.music.mediaapi.models.MilestoneType[]{r0, r1, r2}
            return r0
    }

    static {
            com.apple.android.music.mediaapi.models.MilestoneType r0 = new com.apple.android.music.mediaapi.models.MilestoneType
            java.lang.String r1 = "song"
            java.lang.String r2 = "SONG"
            r3 = 0
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.MilestoneType.SONG = r0
            com.apple.android.music.mediaapi.models.MilestoneType r0 = new com.apple.android.music.mediaapi.models.MilestoneType
            java.lang.String r1 = "artist"
            java.lang.String r2 = "ARTIST"
            r3 = 1
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.MilestoneType.ARTIST = r0
            com.apple.android.music.mediaapi.models.MilestoneType r0 = new com.apple.android.music.mediaapi.models.MilestoneType
            java.lang.String r1 = "listen-time"
            java.lang.String r2 = "LISTEN_TIME"
            r3 = 2
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.MilestoneType.LISTEN_TIME = r0
            com.apple.android.music.mediaapi.models.MilestoneType[] r0 = $values()
            com.apple.android.music.mediaapi.models.MilestoneType.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.mediaapi.models.MilestoneType.$ENTRIES = r0
            return
    }

    private MilestoneType(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.key = r3
            return
    }

    public static p169hi.a<com.apple.android.music.mediaapi.models.MilestoneType> getEntries() {
            hi.a r0 = com.apple.android.music.mediaapi.models.MilestoneType.$ENTRIES
            return r0
    }

    public static com.apple.android.music.mediaapi.models.MilestoneType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.mediaapi.models.MilestoneType> r0 = com.apple.android.music.mediaapi.models.MilestoneType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.mediaapi.models.MilestoneType r1 = (com.apple.android.music.mediaapi.models.MilestoneType) r1
            return r1
    }

    public static com.apple.android.music.mediaapi.models.MilestoneType[] values() {
            com.apple.android.music.mediaapi.models.MilestoneType[] r0 = com.apple.android.music.mediaapi.models.MilestoneType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.mediaapi.models.MilestoneType[] r0 = (com.apple.android.music.mediaapi.models.MilestoneType[]) r0
            return r0
    }

    public final java.lang.String getKey() {
            r0 = this;
            java.lang.String r0 = r0.key
            return r0
    }
}
