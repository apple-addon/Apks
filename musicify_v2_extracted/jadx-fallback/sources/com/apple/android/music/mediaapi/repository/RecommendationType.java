package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/RecommendationType;", "", "moduleName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getModuleName", "()Ljava/lang/String;", "TOP_PICKS", "MADE_FOR_YOU", "MOODS_FOR_YOU", "NEW_RELEASES", "STATIONS_FOR_YOU", "FRIENDS_ARE_LISTENING_TO", "RECENTLY_PLAYED", "APPWIDGET_RECOMMENDATIONS", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum RecommendationType extends java.lang.Enum<com.apple.android.music.mediaapi.repository.RecommendationType> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.mediaapi.repository.RecommendationType[] $VALUES = null;
    public static final com.apple.android.music.mediaapi.repository.RecommendationType APPWIDGET_RECOMMENDATIONS = null;
    public static final com.apple.android.music.mediaapi.repository.RecommendationType FRIENDS_ARE_LISTENING_TO = null;
    public static final com.apple.android.music.mediaapi.repository.RecommendationType MADE_FOR_YOU = null;
    public static final com.apple.android.music.mediaapi.repository.RecommendationType MOODS_FOR_YOU = null;
    public static final com.apple.android.music.mediaapi.repository.RecommendationType NEW_RELEASES = null;
    public static final com.apple.android.music.mediaapi.repository.RecommendationType RECENTLY_PLAYED = null;
    public static final com.apple.android.music.mediaapi.repository.RecommendationType STATIONS_FOR_YOU = null;
    public static final com.apple.android.music.mediaapi.repository.RecommendationType TOP_PICKS = null;
    private final java.lang.String moduleName;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"com/apple/android/music/mediaapi/repository/RecommendationType.APPWIDGET_RECOMMENDATIONS", "Lcom/apple/android/music/mediaapi/repository/RecommendationType;", "moduleName", "", "getModuleName", "()Ljava/lang/String;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class APPWIDGET_RECOMMENDATIONS extends com.apple.android.music.mediaapi.repository.RecommendationType {
        public APPWIDGET_RECOMMENDATIONS(java.lang.String r3, int r4) {
                r2 = this;
                java.lang.String r0 = ""
                r1 = 0
                r2.<init>(r3, r4, r0, r1)
                return
        }

        private static final java.lang.CharSequence _get_moduleName_$lambda$0(com.apple.android.music.mediaapi.repository.RecommendationType r1) {
                java.lang.String r0 = "it"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r1 = r1.getModuleName()
                return r1
        }

        public static /* synthetic */ java.lang.CharSequence a(com.apple.android.music.mediaapi.repository.RecommendationType r0) {
                java.lang.CharSequence r0 = _get_moduleName_$lambda$0(r0)
                return r0
        }

        @Override // com.apple.android.music.mediaapi.repository.RecommendationType
        public java.lang.String getModuleName() {
                r6 = this;
                com.apple.android.music.mediaapi.repository.RecommendationType r0 = com.apple.android.music.mediaapi.repository.RecommendationType.TOP_PICKS
                com.apple.android.music.mediaapi.repository.RecommendationType r1 = com.apple.android.music.mediaapi.repository.RecommendationType.MADE_FOR_YOU
                com.apple.android.music.mediaapi.repository.RecommendationType r2 = com.apple.android.music.mediaapi.repository.RecommendationType.MOODS_FOR_YOU
                com.apple.android.music.mediaapi.repository.RecommendationType r3 = com.apple.android.music.mediaapi.repository.RecommendationType.NEW_RELEASES
                com.apple.android.music.mediaapi.repository.RecommendationType r4 = com.apple.android.music.mediaapi.repository.RecommendationType.STATIONS_FOR_YOU
                com.apple.android.music.mediaapi.repository.RecommendationType r5 = com.apple.android.music.mediaapi.repository.RecommendationType.FRIENDS_ARE_LISTENING_TO
                com.apple.android.music.mediaapi.repository.RecommendationType[] r6 = new com.apple.android.music.mediaapi.repository.RecommendationType[]{r0, r1, r2, r3, r4, r5}
                java.util.List r6 = p042bi.o.t(r6)
                r0 = r6
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                com.apple.android.music.mediaapi.repository.b r4 = new com.apple.android.music.mediaapi.repository.b
                r4.<init>()
                r2 = 0
                r3 = 0
                java.lang.String r1 = ","
                r5 = 30
                java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
                return r6
        }
    }

    private static final /* synthetic */ com.apple.android.music.mediaapi.repository.RecommendationType[] $values() {
            com.apple.android.music.mediaapi.repository.RecommendationType r0 = com.apple.android.music.mediaapi.repository.RecommendationType.TOP_PICKS
            com.apple.android.music.mediaapi.repository.RecommendationType r1 = com.apple.android.music.mediaapi.repository.RecommendationType.MADE_FOR_YOU
            com.apple.android.music.mediaapi.repository.RecommendationType r2 = com.apple.android.music.mediaapi.repository.RecommendationType.MOODS_FOR_YOU
            com.apple.android.music.mediaapi.repository.RecommendationType r3 = com.apple.android.music.mediaapi.repository.RecommendationType.NEW_RELEASES
            com.apple.android.music.mediaapi.repository.RecommendationType r4 = com.apple.android.music.mediaapi.repository.RecommendationType.STATIONS_FOR_YOU
            com.apple.android.music.mediaapi.repository.RecommendationType r5 = com.apple.android.music.mediaapi.repository.RecommendationType.FRIENDS_ARE_LISTENING_TO
            com.apple.android.music.mediaapi.repository.RecommendationType r6 = com.apple.android.music.mediaapi.repository.RecommendationType.RECENTLY_PLAYED
            com.apple.android.music.mediaapi.repository.RecommendationType r7 = com.apple.android.music.mediaapi.repository.RecommendationType.APPWIDGET_RECOMMENDATIONS
            com.apple.android.music.mediaapi.repository.RecommendationType[] r0 = new com.apple.android.music.mediaapi.repository.RecommendationType[]{r0, r1, r2, r3, r4, r5, r6, r7}
            return r0
    }

    static {
            com.apple.android.music.mediaapi.repository.RecommendationType r0 = new com.apple.android.music.mediaapi.repository.RecommendationType
            java.lang.String r1 = "top-picks"
            java.lang.String r2 = "TOP_PICKS"
            r3 = 0
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.repository.RecommendationType.TOP_PICKS = r0
            com.apple.android.music.mediaapi.repository.RecommendationType r0 = new com.apple.android.music.mediaapi.repository.RecommendationType
            java.lang.String r1 = "made-for-you"
            java.lang.String r2 = "MADE_FOR_YOU"
            r3 = 1
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.repository.RecommendationType.MADE_FOR_YOU = r0
            com.apple.android.music.mediaapi.repository.RecommendationType r0 = new com.apple.android.music.mediaapi.repository.RecommendationType
            java.lang.String r1 = "moods-for-you"
            java.lang.String r2 = "MOODS_FOR_YOU"
            r3 = 2
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.repository.RecommendationType.MOODS_FOR_YOU = r0
            com.apple.android.music.mediaapi.repository.RecommendationType r0 = new com.apple.android.music.mediaapi.repository.RecommendationType
            java.lang.String r1 = "new-releases"
            java.lang.String r2 = "NEW_RELEASES"
            r3 = 3
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.repository.RecommendationType.NEW_RELEASES = r0
            com.apple.android.music.mediaapi.repository.RecommendationType r0 = new com.apple.android.music.mediaapi.repository.RecommendationType
            java.lang.String r1 = "stations-for-you"
            java.lang.String r2 = "STATIONS_FOR_YOU"
            r3 = 4
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.repository.RecommendationType.STATIONS_FOR_YOU = r0
            com.apple.android.music.mediaapi.repository.RecommendationType r0 = new com.apple.android.music.mediaapi.repository.RecommendationType
            java.lang.String r1 = "friends-listening"
            java.lang.String r2 = "FRIENDS_ARE_LISTENING_TO"
            r3 = 5
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.repository.RecommendationType.FRIENDS_ARE_LISTENING_TO = r0
            com.apple.android.music.mediaapi.repository.RecommendationType r0 = new com.apple.android.music.mediaapi.repository.RecommendationType
            java.lang.String r1 = "recently-played"
            java.lang.String r2 = "RECENTLY_PLAYED"
            r3 = 6
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.repository.RecommendationType.RECENTLY_PLAYED = r0
            com.apple.android.music.mediaapi.repository.RecommendationType$APPWIDGET_RECOMMENDATIONS r0 = new com.apple.android.music.mediaapi.repository.RecommendationType$APPWIDGET_RECOMMENDATIONS
            java.lang.String r1 = "APPWIDGET_RECOMMENDATIONS"
            r2 = 7
            r0.<init>(r1, r2)
            com.apple.android.music.mediaapi.repository.RecommendationType.APPWIDGET_RECOMMENDATIONS = r0
            com.apple.android.music.mediaapi.repository.RecommendationType[] r0 = $values()
            com.apple.android.music.mediaapi.repository.RecommendationType.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.mediaapi.repository.RecommendationType.$ENTRIES = r0
            return
    }

    private RecommendationType(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.moduleName = r3
            return
    }

    public /* synthetic */ RecommendationType(java.lang.String r1, int r2, java.lang.String r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    public static p169hi.a<com.apple.android.music.mediaapi.repository.RecommendationType> getEntries() {
            hi.a r0 = com.apple.android.music.mediaapi.repository.RecommendationType.$ENTRIES
            return r0
    }

    public static com.apple.android.music.mediaapi.repository.RecommendationType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.mediaapi.repository.RecommendationType> r0 = com.apple.android.music.mediaapi.repository.RecommendationType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.mediaapi.repository.RecommendationType r1 = (com.apple.android.music.mediaapi.repository.RecommendationType) r1
            return r1
    }

    public static com.apple.android.music.mediaapi.repository.RecommendationType[] values() {
            com.apple.android.music.mediaapi.repository.RecommendationType[] r0 = com.apple.android.music.mediaapi.repository.RecommendationType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.mediaapi.repository.RecommendationType[] r0 = (com.apple.android.music.mediaapi.repository.RecommendationType[]) r0
            return r0
    }

    public java.lang.String getModuleName() {
            r0 = this;
            java.lang.String r0 = r0.moduleName
            return r0
    }
}
