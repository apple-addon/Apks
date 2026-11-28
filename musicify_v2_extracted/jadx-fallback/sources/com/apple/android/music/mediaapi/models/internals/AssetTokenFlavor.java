package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;", "", "title", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "PROVISIONAL_UPLOAD_VIDEO", "SD480P_VIDEO", "HD720P_VIDEO", "SD_VIDEO", "SD_VIDEO_WITH_PLUS_AUDIO", "HD1080P_VIDEO", "HQ", "LW", "SLW", "LWHQ", "HLS", "UNKNOWN", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum AssetTokenFlavor extends java.lang.Enum<com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor[] $VALUES = null;
    public static final com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor HD1080P_VIDEO = null;
    public static final com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor HD720P_VIDEO = null;
    public static final com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor HLS = null;
    public static final com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor HQ = null;
    public static final com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor LW = null;
    public static final com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor LWHQ = null;
    public static final com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor PROVISIONAL_UPLOAD_VIDEO = null;
    public static final com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor SD480P_VIDEO = null;
    public static final com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor SD_VIDEO = null;
    public static final com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor SD_VIDEO_WITH_PLUS_AUDIO = null;
    public static final com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor SLW = null;
    public static final com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor UNKNOWN = null;
    private final java.lang.String title;

    private static final /* synthetic */ com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor[] $values() {
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r0 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.PROVISIONAL_UPLOAD_VIDEO
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SD480P_VIDEO
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r2 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HD720P_VIDEO
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r3 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SD_VIDEO
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r4 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SD_VIDEO_WITH_PLUS_AUDIO
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r5 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HD1080P_VIDEO
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r6 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HQ
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r7 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.LW
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r8 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SLW
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r9 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.LWHQ
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r10 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HLS
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r11 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.UNKNOWN
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor[] r0 = new com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11}
            return r0
    }

    static {
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r0 = new com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor
            java.lang.String r1 = "provisionalUploadVideo"
            java.lang.String r2 = "PROVISIONAL_UPLOAD_VIDEO"
            r3 = 0
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.PROVISIONAL_UPLOAD_VIDEO = r0
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r0 = new com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor
            java.lang.String r1 = "sd480pVideo"
            java.lang.String r2 = "SD480P_VIDEO"
            r3 = 1
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SD480P_VIDEO = r0
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r0 = new com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor
            java.lang.String r1 = "720pHdVideo"
            java.lang.String r2 = "HD720P_VIDEO"
            r3 = 2
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HD720P_VIDEO = r0
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r0 = new com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor
            java.lang.String r1 = "sdVideo"
            java.lang.String r2 = "SD_VIDEO"
            r3 = 3
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SD_VIDEO = r0
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r0 = new com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor
            java.lang.String r1 = "sdVideoWithPlusAudio"
            java.lang.String r2 = "SD_VIDEO_WITH_PLUS_AUDIO"
            r3 = 4
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SD_VIDEO_WITH_PLUS_AUDIO = r0
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r0 = new com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor
            java.lang.String r1 = "1080pHdVideo"
            java.lang.String r2 = "HD1080P_VIDEO"
            r3 = 5
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HD1080P_VIDEO = r0
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r0 = new com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor
            java.lang.String r1 = "plus"
            java.lang.String r2 = "HQ"
            r3 = 6
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HQ = r0
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r0 = new com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor
            java.lang.String r1 = "lightweight"
            java.lang.String r2 = "LW"
            r3 = 7
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.LW = r0
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r0 = new com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor
            java.lang.String r1 = "superLight"
            java.lang.String r2 = "SLW"
            r3 = 8
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SLW = r0
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r0 = new com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor
            java.lang.String r1 = "lightweightPlus"
            java.lang.String r2 = "LWHQ"
            r3 = 9
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.LWHQ = r0
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r0 = new com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor
            java.lang.String r1 = "enhancedHls"
            java.lang.String r2 = "HLS"
            r3 = 10
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HLS = r0
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r0 = new com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor
            java.lang.String r1 = "unknown"
            java.lang.String r2 = "UNKNOWN"
            r3 = 11
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.UNKNOWN = r0
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor[] r0 = $values()
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.$ENTRIES = r0
            return
    }

    private AssetTokenFlavor(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.title = r3
            return
    }

    public static p169hi.a<com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor> getEntries() {
            hi.a r0 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.$ENTRIES
            return r0
    }

    public static com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor> r0 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = (com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor) r1
            return r1
    }

    public static com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor[] values() {
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor[] r0 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor[] r0 = (com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor[]) r0
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }
}
