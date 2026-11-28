package com.apple.android.music.mediaapi.network.adapters;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 \u00192\u00020\u0001:\u0002\u0019\u001aB\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0003J\u001e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0003J\u0016\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0003J\u0006\u0010\u0016\u001a\u00020\rJ\u0006\u0010\u0017\u001a\u00020\u0011J\u0006\u0010\u0018\u001a\u00020\u0003R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;", "Ljava/io/Serializable;", "name", "", "targetContent", "Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;", "<init>", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;)V", "offered", "", "Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;", "selected", "addOfferedSuggestion", "", "item", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "impressed", "", "previewed", "source", "addSuggestionPreviewed", "addSelectedSuggestion", "clearSuggestionsData", "isSuggestionsDataEmpty", "getRequestBodyWithImpressions", "Companion", "SuggestedSongsSourceName", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistSuggestionData implements java.io.Serializable {
    public static final com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private final java.lang.String name;
    private final java.util.Map<java.lang.String, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions>> offered;
    private final java.util.Map<java.lang.String, com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions> selected;
    private final com.apple.android.music.mediaapi.network.adapters.TargetContent targetContent;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;", "", "id", "", "title", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "SUGGESTED", "FAVORITED", "REPLAY", "RECENTLY_PLAYED", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum SuggestedSongsSourceName extends java.lang.Enum<com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName[] $VALUES = null;
        public static final com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName FAVORITED = null;
        public static final com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName RECENTLY_PLAYED = null;
        public static final com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName REPLAY = null;
        public static final com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName SUGGESTED = null;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final int f45366id;
        private final java.lang.String title;

        private static final /* synthetic */ com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName[] $values() {
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName r0 = com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.SUGGESTED
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName r1 = com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.FAVORITED
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName r2 = com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.REPLAY
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName r3 = com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.RECENTLY_PLAYED
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName[] r0 = new com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName r0 = new com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName
                java.lang.String r1 = "SUGGESTED"
                r2 = 0
                r3 = 1
                java.lang.String r4 = "suggested"
                r0.<init>(r1, r2, r3, r4)
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.SUGGESTED = r0
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName r0 = new com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName
                java.lang.String r1 = "FAVORITED"
                r2 = 2
                java.lang.String r4 = "recently-favorited"
                r0.<init>(r1, r3, r2, r4)
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.FAVORITED = r0
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName r0 = new com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName
                java.lang.String r1 = "replay"
                java.lang.String r3 = "REPLAY"
                r4 = 4
                r0.<init>(r3, r2, r4, r1)
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.REPLAY = r0
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName r0 = new com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName
                java.lang.String r1 = "RECENTLY_PLAYED"
                r2 = 3
                r3 = 5
                java.lang.String r4 = "recently-played"
                r0.<init>(r1, r2, r3, r4)
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.RECENTLY_PLAYED = r0
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName[] r0 = $values()
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.$ENTRIES = r0
                return
        }

        private SuggestedSongsSourceName(java.lang.String r1, int r2, int r3, java.lang.String r4) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.f45366id = r3
                r0.title = r4
                return
        }

        public static p169hi.a<com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName> getEntries() {
                hi.a r0 = com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.$ENTRIES
                return r0
        }

        public static com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName> r0 = com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName r1 = (com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName) r1
                return r1
        }

        public static com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName[] values() {
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName[] r0 = com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$SuggestedSongsSourceName[] r0 = (com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.SuggestedSongsSourceName[]) r0
                return r0
        }

        public final int getId() {
                r0 = this;
                int r0 = r0.f45366id
                return r0
        }

        public final java.lang.String getTitle() {
                r0 = this;
                java.lang.String r0 = r0.title
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$Companion r0 = new com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.Companion = r0
            java.lang.String r0 = "PlaylistSuggestionData"
            com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData.TAG = r0
            return
    }

    public PlaylistSuggestionData(java.lang.String r2, com.apple.android.music.mediaapi.network.adapters.TargetContent r3) {
            r1 = this;
            java.lang.String r0 = "targetContent"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.name = r2
            r1.targetContent = r3
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r1.offered = r2
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r1.selected = r2
            return
    }

    public final void addOfferedSuggestion(com.apple.android.music.mediaapi.models.MediaEntity r5, boolean r6, boolean r7, java.lang.String r8) {
            r4 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r8, r0)
            r5.getId()
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r5.getAttributes()
            if (r0 == 0) goto L16
            r0.getName()
        L16:
            int r0 = r5.getContentType()
            r1 = 1
            java.lang.String r2 = ""
            if (r0 == r1) goto L3b
            r1 = 2
            if (r0 == r1) goto L2b
            java.lang.String r0 = r5.getId()
            if (r0 != 0) goto L29
            goto L4a
        L29:
            r2 = r0
            goto L4a
        L2b:
            r0 = r5
            com.apple.android.music.mediaapi.models.MusicVideo r0 = (com.apple.android.music.mediaapi.models.MusicVideo) r0
            java.lang.String r0 = r0.getUniversalCloudLibraryId()
            if (r0 != 0) goto L29
            java.lang.String r0 = r5.getId()
            if (r0 != 0) goto L29
            goto L4a
        L3b:
            r0 = r5
            com.apple.android.music.mediaapi.models.Song r0 = (com.apple.android.music.mediaapi.models.Song) r0
            java.lang.String r0 = r0.getUniversalCloudLibraryId()
            if (r0 != 0) goto L29
            java.lang.String r0 = r5.getId()
            if (r0 != 0) goto L29
        L4a:
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions>> r0 = r4.offered
            java.lang.Object r0 = r0.get(r8)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L59
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
        L59:
            boolean r1 = r0.containsKey(r2)
            if (r1 != 0) goto L78
            com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions r1 = new com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions
            java.lang.String r5 = r5.getType()
            com.apple.android.music.mediaapi.network.adapters.Meta r3 = new com.apple.android.music.mediaapi.network.adapters.Meta
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            r3.<init>(r6, r7, r8)
            r1.<init>(r2, r5, r3)
            r0.put(r2, r1)
        L78:
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions>> r4 = r4.offered
            r4.put(r8, r0)
            return
    }

    public final void addSelectedSuggestion(com.apple.android.music.mediaapi.models.MediaEntity r5, java.lang.String r6) {
            r4 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r6, r0)
            int r0 = r5.getContentType()
            r1 = 1
            java.lang.String r2 = ""
            if (r0 == r1) goto L2f
            r1 = 2
            if (r0 == r1) goto L1f
            java.lang.String r0 = r5.getId()
            if (r0 != 0) goto L1d
            goto L3e
        L1d:
            r2 = r0
            goto L3e
        L1f:
            r0 = r5
            com.apple.android.music.mediaapi.models.MusicVideo r0 = (com.apple.android.music.mediaapi.models.MusicVideo) r0
            java.lang.String r0 = r0.getUniversalCloudLibraryId()
            if (r0 != 0) goto L1d
            java.lang.String r0 = r5.getId()
            if (r0 != 0) goto L1d
            goto L3e
        L2f:
            r0 = r5
            com.apple.android.music.mediaapi.models.Song r0 = (com.apple.android.music.mediaapi.models.Song) r0
            java.lang.String r0 = r0.getUniversalCloudLibraryId()
            if (r0 != 0) goto L1d
            java.lang.String r0 = r5.getId()
            if (r0 != 0) goto L1d
        L3e:
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions> r0 = r4.selected
            boolean r0 = r0.containsKey(r2)
            if (r0 != 0) goto L5c
            com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions r0 = new com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions
            java.lang.String r5 = r5.getType()
            com.apple.android.music.mediaapi.network.adapters.Meta r1 = new com.apple.android.music.mediaapi.network.adapters.Meta
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r1.<init>(r3, r3, r6)
            r0.<init>(r2, r5, r1)
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions> r4 = r4.selected
            r4.put(r2, r0)
            return
        L5c:
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions> r4 = r4.selected
            r4.remove(r2)
            return
    }

    public final void addSuggestionPreviewed(com.apple.android.music.mediaapi.models.MediaEntity r4, boolean r5, java.lang.String r6) {
            r3 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r6, r0)
            r4.getId()
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r4.getAttributes()
            if (r0 == 0) goto L16
            r0.getName()
        L16:
            int r0 = r4.getContentType()
            r1 = 1
            java.lang.String r2 = ""
            if (r0 == r1) goto L3d
            r1 = 2
            if (r0 == r1) goto L2b
            java.lang.String r4 = r4.getId()
            if (r4 != 0) goto L29
            goto L4c
        L29:
            r2 = r4
            goto L4c
        L2b:
            r0 = r4
            com.apple.android.music.mediaapi.models.MusicVideo r0 = (com.apple.android.music.mediaapi.models.MusicVideo) r0
            java.lang.String r0 = r0.getUniversalCloudLibraryId()
            if (r0 != 0) goto L3b
            java.lang.String r4 = r4.getId()
            if (r4 != 0) goto L29
            goto L4c
        L3b:
            r2 = r0
            goto L4c
        L3d:
            r0 = r4
            com.apple.android.music.mediaapi.models.Song r0 = (com.apple.android.music.mediaapi.models.Song) r0
            java.lang.String r0 = r0.getUniversalCloudLibraryId()
            if (r0 != 0) goto L3b
            java.lang.String r4 = r4.getId()
            if (r4 != 0) goto L29
        L4c:
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions>> r4 = r3.offered
            java.lang.Object r4 = r4.get(r6)
            java.util.Map r4 = (java.util.Map) r4
            if (r4 != 0) goto L5b
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
        L5b:
            boolean r0 = r4.containsKey(r2)
            if (r0 == 0) goto L76
            java.lang.Object r0 = r4.get(r2)
            com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions r0 = (com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions) r0
            if (r0 == 0) goto L76
            com.apple.android.music.mediaapi.network.adapters.Meta r0 = r0.getMeta()
            if (r0 == 0) goto L76
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r0.setPreviewed(r5)
        L76:
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions>> r3 = r3.offered
            r3.put(r6, r4)
            return
    }

    public final void clearSuggestionsData() {
            r1 = this;
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions>> r0 = r1.offered
            r0.clear()
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions> r1 = r1.selected
            r1.clear()
            return
    }

    public final java.lang.String getRequestBodyWithImpressions() {
            r14 = this;
            gk.z r0 = new gk.z
            r0.<init>()
            com.apple.android.music.mediaapi.network.adapters.TargetContent r1 = r14.targetContent
            java.lang.String r1 = r1.getId()
            java.lang.String r2 = "type"
            java.lang.String r3 = "id"
            if (r1 == 0) goto L43
            int r1 = r1.length()
            if (r1 != 0) goto L18
            goto L43
        L18:
            gk.z r1 = new gk.z
            r1.<init>()
            com.apple.android.music.mediaapi.network.adapters.TargetContent r4 = r14.targetContent
            java.lang.String r4 = r4.getId()
            gk.B r4 = gk.m.c(r4)
            r1.b(r4, r3)
            com.apple.android.music.mediaapi.network.adapters.TargetContent r4 = r14.targetContent
            java.lang.String r4 = r4.getType()
            gk.B r4 = gk.m.c(r4)
            r1.b(r4, r2)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            gk.y r1 = r1.a()
            java.lang.String r4 = "targetContent"
            r0.b(r1, r4)
            goto L52
        L43:
            java.lang.String r1 = r14.name
            if (r1 != 0) goto L49
            java.lang.String r1 = " "
        L49:
            java.lang.String r4 = "playlistName"
            gk.B r1 = gk.m.c(r1)
            r0.b(r1, r4)
        L52:
            gk.z r1 = new gk.z
            r1.<init>()
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions>> r4 = r14.offered
            java.util.Set r4 = r4.keySet()
            java.util.Iterator r4 = r4.iterator()
        L61:
            boolean r5 = r4.hasNext()
            java.lang.String r6 = "meta"
            if (r5 == 0) goto Lf4
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            gk.e r7 = new gk.e
            r7.<init>()
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions>> r8 = r14.offered
            java.lang.Object r8 = r8.get(r5)
            java.util.Map r8 = (java.util.Map) r8
            if (r8 == 0) goto Le9
            java.util.Collection r8 = r8.values()
            if (r8 == 0) goto Le9
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L8a:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto Le9
            java.lang.Object r9 = r8.next()
            com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions r9 = (com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions) r9
            gk.z r10 = new gk.z
            r10.<init>()
            java.lang.String r11 = r9.getId()
            gk.B r11 = gk.m.c(r11)
            r10.b(r11, r3)
            java.lang.String r11 = r9.getType()
            gk.B r11 = gk.m.c(r11)
            r10.b(r11, r2)
            gk.z r11 = new gk.z
            r11.<init>()
            com.apple.android.music.mediaapi.network.adapters.Meta r12 = r9.getMeta()
            java.lang.Boolean r12 = r12.getImpressed()
            gk.B r12 = gk.m.a(r12)
            java.lang.String r13 = "impressed"
            r11.b(r12, r13)
            com.apple.android.music.mediaapi.network.adapters.Meta r9 = r9.getMeta()
            java.lang.Boolean r9 = r9.getPreviewed()
            gk.B r9 = gk.m.a(r9)
            java.lang.String r12 = "previewed"
            r11.b(r9, r12)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            gk.y r9 = r11.a()
            r10.b(r9, r6)
            gk.y r9 = r10.a()
            r7.a(r9)
            goto L8a
        Le9:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            gk.d r6 = r7.b()
            r1.b(r6, r5)
            goto L61
        Lf4:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            gk.y r1 = r1.a()
            java.lang.String r4 = "offered"
            r0.b(r1, r4)
            gk.e r1 = new gk.e
            r1.<init>()
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions> r14 = r14.selected
            java.util.Collection r14 = r14.values()
            java.util.Iterator r14 = r14.iterator()
        L10e:
            boolean r4 = r14.hasNext()
            if (r4 == 0) goto L15c
            java.lang.Object r4 = r14.next()
            com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions r4 = (com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions) r4
            gk.z r5 = new gk.z
            r5.<init>()
            java.lang.String r7 = r4.getId()
            gk.B r7 = gk.m.c(r7)
            r5.b(r7, r3)
            java.lang.String r7 = r4.getType()
            gk.B r7 = gk.m.c(r7)
            r5.b(r7, r2)
            gk.z r7 = new gk.z
            r7.<init>()
            com.apple.android.music.mediaapi.network.adapters.Meta r4 = r4.getMeta()
            java.lang.String r4 = r4.getSource()
            gk.B r4 = gk.m.c(r4)
            java.lang.String r8 = "source"
            r7.b(r4, r8)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            gk.y r4 = r7.a()
            r5.b(r4, r6)
            gk.y r4 = r5.a()
            r1.a(r4)
            goto L10e
        L15c:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            gk.d r14 = r1.b()
            java.lang.String r1 = "selected"
            r0.b(r14, r1)
            gk.y r14 = r0.a()
            java.lang.String r14 = r14.toString()
            return r14
    }

    public final boolean isSuggestionsDataEmpty() {
            r1 = this;
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions>> r0 = r1.offered
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L12
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.network.adapters.SuggestionImpressions> r1 = r1.selected
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }
}
