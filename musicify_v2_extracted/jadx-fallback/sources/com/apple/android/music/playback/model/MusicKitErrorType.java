package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/playback/model/MusicKitErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "CONNECTION_ERROR", "UNAUTHORIZED", "INVALID_MUT", "INVALID_SUBSCRIPTION", "SERVER_ERROR", "PARSE_ERROR", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum MusicKitErrorType extends java.lang.Enum<com.apple.android.music.playback.model.MusicKitErrorType> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.playback.model.MusicKitErrorType[] $VALUES = null;
    public static final com.apple.android.music.playback.model.MusicKitErrorType CONNECTION_ERROR = null;
    public static final com.apple.android.music.playback.model.MusicKitErrorType INVALID_MUT = null;
    public static final com.apple.android.music.playback.model.MusicKitErrorType INVALID_SUBSCRIPTION = null;
    public static final com.apple.android.music.playback.model.MusicKitErrorType PARSE_ERROR = null;
    public static final com.apple.android.music.playback.model.MusicKitErrorType SERVER_ERROR = null;
    public static final com.apple.android.music.playback.model.MusicKitErrorType UNAUTHORIZED = null;
    public static final com.apple.android.music.playback.model.MusicKitErrorType UNKNOWN = null;

    private static final /* synthetic */ com.apple.android.music.playback.model.MusicKitErrorType[] $values() {
            com.apple.android.music.playback.model.MusicKitErrorType r0 = com.apple.android.music.playback.model.MusicKitErrorType.UNKNOWN
            com.apple.android.music.playback.model.MusicKitErrorType r1 = com.apple.android.music.playback.model.MusicKitErrorType.CONNECTION_ERROR
            com.apple.android.music.playback.model.MusicKitErrorType r2 = com.apple.android.music.playback.model.MusicKitErrorType.UNAUTHORIZED
            com.apple.android.music.playback.model.MusicKitErrorType r3 = com.apple.android.music.playback.model.MusicKitErrorType.INVALID_MUT
            com.apple.android.music.playback.model.MusicKitErrorType r4 = com.apple.android.music.playback.model.MusicKitErrorType.INVALID_SUBSCRIPTION
            com.apple.android.music.playback.model.MusicKitErrorType r5 = com.apple.android.music.playback.model.MusicKitErrorType.SERVER_ERROR
            com.apple.android.music.playback.model.MusicKitErrorType r6 = com.apple.android.music.playback.model.MusicKitErrorType.PARSE_ERROR
            com.apple.android.music.playback.model.MusicKitErrorType[] r0 = new com.apple.android.music.playback.model.MusicKitErrorType[]{r0, r1, r2, r3, r4, r5, r6}
            return r0
    }

    static {
            com.apple.android.music.playback.model.MusicKitErrorType r0 = new com.apple.android.music.playback.model.MusicKitErrorType
            java.lang.String r1 = "UNKNOWN"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.playback.model.MusicKitErrorType.UNKNOWN = r0
            com.apple.android.music.playback.model.MusicKitErrorType r0 = new com.apple.android.music.playback.model.MusicKitErrorType
            java.lang.String r1 = "CONNECTION_ERROR"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.android.music.playback.model.MusicKitErrorType.CONNECTION_ERROR = r0
            com.apple.android.music.playback.model.MusicKitErrorType r0 = new com.apple.android.music.playback.model.MusicKitErrorType
            java.lang.String r1 = "UNAUTHORIZED"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.android.music.playback.model.MusicKitErrorType.UNAUTHORIZED = r0
            com.apple.android.music.playback.model.MusicKitErrorType r0 = new com.apple.android.music.playback.model.MusicKitErrorType
            java.lang.String r1 = "INVALID_MUT"
            r2 = 3
            r0.<init>(r1, r2)
            com.apple.android.music.playback.model.MusicKitErrorType.INVALID_MUT = r0
            com.apple.android.music.playback.model.MusicKitErrorType r0 = new com.apple.android.music.playback.model.MusicKitErrorType
            java.lang.String r1 = "INVALID_SUBSCRIPTION"
            r2 = 4
            r0.<init>(r1, r2)
            com.apple.android.music.playback.model.MusicKitErrorType.INVALID_SUBSCRIPTION = r0
            com.apple.android.music.playback.model.MusicKitErrorType r0 = new com.apple.android.music.playback.model.MusicKitErrorType
            java.lang.String r1 = "SERVER_ERROR"
            r2 = 5
            r0.<init>(r1, r2)
            com.apple.android.music.playback.model.MusicKitErrorType.SERVER_ERROR = r0
            com.apple.android.music.playback.model.MusicKitErrorType r0 = new com.apple.android.music.playback.model.MusicKitErrorType
            java.lang.String r1 = "PARSE_ERROR"
            r2 = 6
            r0.<init>(r1, r2)
            com.apple.android.music.playback.model.MusicKitErrorType.PARSE_ERROR = r0
            com.apple.android.music.playback.model.MusicKitErrorType[] r0 = $values()
            com.apple.android.music.playback.model.MusicKitErrorType.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.playback.model.MusicKitErrorType.$ENTRIES = r0
            return
    }

    private MusicKitErrorType(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.android.music.playback.model.MusicKitErrorType> getEntries() {
            hi.a r0 = com.apple.android.music.playback.model.MusicKitErrorType.$ENTRIES
            return r0
    }

    public static com.apple.android.music.playback.model.MusicKitErrorType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.playback.model.MusicKitErrorType> r0 = com.apple.android.music.playback.model.MusicKitErrorType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.playback.model.MusicKitErrorType r1 = (com.apple.android.music.playback.model.MusicKitErrorType) r1
            return r1
    }

    public static com.apple.android.music.playback.model.MusicKitErrorType[] values() {
            com.apple.android.music.playback.model.MusicKitErrorType[] r0 = com.apple.android.music.playback.model.MusicKitErrorType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.playback.model.MusicKitErrorType[] r0 = (com.apple.android.music.playback.model.MusicKitErrorType[]) r0
            return r0
    }
}
