package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0004789:J\u0010\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\f\u0010\rJ0\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000eH¦@¢\u0006\u0004\b\u0011\u0010\u0012J>\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00142\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000eH¦@¢\u0006\u0004\b\u0017\u0010\u0018J=\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000eH'¢\u0006\u0004\b\u001a\u0010\u001bJC\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00142\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000eH'¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010%\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"H&¢\u0006\u0004\b%\u0010&J+\u0010+\u001a\u00020*2\u0006\u0010!\u001a\u00020 2\u0006\u0010'\u001a\u00020\b2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(H&¢\u0006\u0004\b+\u0010,J?\u00105\u001a\u0002042\u0006\u0010.\u001a\u00020-2\u0006\u0010!\u001a\u00020 2\b\b\u0002\u00100\u001a\u00020/2\n\b\u0002\u00102\u001a\u0004\u0018\u0001012\b\b\u0002\u00103\u001a\u00020/H&¢\u0006\u0004\b5\u00106¨\u0006;"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;", "", "", "reset", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "queryCmd", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "queryEntity", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Landroidx/lifecycle/H;", "LQj/g;", "queryEntityWithFlow", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;", "", "", "extendedParams", "getGroupResponse", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "type", "", "ids", "queryParams", "getEntitiesWithIds", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "getEntity", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroidx/lifecycle/H;", "getEntities", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)Landroidx/lifecycle/H;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "searchSessionType", "LNj/G;", "scope", "LN6/g;", "mediaLibraryQueryParams", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "createMediaApiSearchSession", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;LNj/G;LN6/g;)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "mediaApiResponseForSearch", "", "onlyDownloads", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "createMediaApiPlaylistSearchSession", "(LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/lang/Boolean;)Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;", "playlistEditSessionType", "", "playlistId", "Lcom/apple/android/medialibrary/results/l;", "svQueryResults", "parentPid", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;", "createMediaApiPlaylistEditSession", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;LNj/G;JLcom/apple/android/medialibrary/results/l;J)Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSession;", "CATALOGUE_TYPE", "SearchSessionType", "PlaylistEditSessionType", "GroupType", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MediaApiRepository {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;", "", "<init>", "(Ljava/lang/String;I)V", "HINTS", "STORE", "SOCIAL", "STATIONS", "LOADMOREWITH", "STOREANDSOCIAL", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p044bk.h
    public static final enum CATALOGUE_TYPE extends java.lang.Enum<com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE[] $VALUES = null;
        private static final p020ai.k<p044bk.c<java.lang.Object>> $cachedSerializer$delegate = null;
        public static final com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.Companion Companion = null;
        public static final com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE HINTS = null;
        public static final com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE LOADMOREWITH = null;
        public static final com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE SOCIAL = null;
        public static final com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE STATIONS = null;
        public static final com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE STORE = null;
        public static final com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE STOREANDSOCIAL = null;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$CATALOGUE_TYPE;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            private final /* synthetic */ p044bk.c get$cachedSerializer() {
                    r0 = this;
                    ai.k r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.access$get$cachedSerializer$delegate$cp()
                    java.lang.Object r0 = r0.getValue()
                    bk.c r0 = (p044bk.c) r0
                    return r0
            }

            public final p044bk.c<com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE> serializer() {
                    r0 = this;
                    bk.c r0 = r0.get$cachedSerializer()
                    return r0
            }
        }

        private static final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE[] $values() {
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.HINTS
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r1 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.STORE
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r2 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.SOCIAL
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r3 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.STATIONS
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r4 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.LOADMOREWITH
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r5 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.STOREANDSOCIAL
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE[] r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE[]{r0, r1, r2, r3, r4, r5}
                return r0
        }

        static {
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE
                java.lang.String r1 = "HINTS"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.HINTS = r0
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE
                java.lang.String r1 = "STORE"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.STORE = r0
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE
                java.lang.String r1 = "SOCIAL"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.SOCIAL = r0
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE
                java.lang.String r1 = "STATIONS"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.STATIONS = r0
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE
                java.lang.String r1 = "LOADMOREWITH"
                r2 = 4
                r0.<init>(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.LOADMOREWITH = r0
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE
                java.lang.String r1 = "STOREANDSOCIAL"
                r2 = 5
                r0.<init>(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.STOREANDSOCIAL = r0
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE[] r0 = $values()
                com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.$ENTRIES = r0
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE$Companion r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.Companion = r0
                ai.m r0 = p020ai.m.PUBLICATION
                Sa.i r1 = new Sa.i
                r2 = 3
                r1.<init>(r2)
                ai.k r0 = p020ai.l.a(r0, r1)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.$cachedSerializer$delegate = r0
                return
        }

        private CATALOGUE_TYPE(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        private static final /* synthetic */ p044bk.c _init_$_anonymous_() {
                java.lang.String r0 = "com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE"
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE[] r1 = values()
                fk.y r0 = L0.a.k(r0, r1)
                return r0
        }

        public static /* synthetic */ p044bk.c a() {
                bk.c r0 = _init_$_anonymous_()
                return r0
        }

        public static final /* synthetic */ p020ai.k access$get$cachedSerializer$delegate$cp() {
                ai.k<bk.c<java.lang.Object>> r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.$cachedSerializer$delegate
                return r0
        }

        public static p169hi.a<com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE> getEntries() {
                hi.a r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.$ENTRIES
                return r0
        }

        public static com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE> r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE r1 = (com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE) r1
                return r1
        }

        public static com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE[] values() {
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE[] r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.mediaapi.repository.MediaApiRepository$CATALOGUE_TYPE[] r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepository.CATALOGUE_TYPE[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession createMediaApiPlaylistEditSession$default(com.apple.android.music.mediaapi.repository.MediaApiRepository r2, com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType r3, Nj.G r4, long r5, com.apple.android.medialibrary.results.l r7, long r8, int r10, java.lang.Object r11) {
                if (r11 != 0) goto L18
                r11 = r10 & 4
                r0 = 0
                if (r11 == 0) goto L9
                r5 = r0
            L9:
                r11 = r10 & 8
                if (r11 == 0) goto Le
                r7 = 0
            Le:
                r10 = r10 & 16
                if (r10 == 0) goto L13
                r8 = r0
            L13:
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession r2 = r2.createMediaApiPlaylistEditSession(r3, r4, r5, r7, r8)
                return r2
            L18:
                java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
                java.lang.String r3 = "Super calls with default arguments not supported in this target, function: createMediaApiPlaylistEditSession"
                r2.<init>(r3)
                throw r2
        }

        public static /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession createMediaApiPlaylistSearchSession$default(com.apple.android.music.mediaapi.repository.MediaApiRepository r0, Nj.G r1, com.apple.android.music.mediaapi.repository.MediaApiResponse r2, java.lang.Boolean r3, int r4, java.lang.Object r5) {
                if (r5 != 0) goto Ld
                r4 = r4 & 4
                if (r4 == 0) goto L8
                java.lang.Boolean r3 = java.lang.Boolean.FALSE
            L8:
                com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession r0 = r0.createMediaApiPlaylistSearchSession(r1, r2, r3)
                return r0
            Ld:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: createMediaApiPlaylistSearchSession"
                r0.<init>(r1)
                throw r0
        }

        public static /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiSearchSession createMediaApiSearchSession$default(com.apple.android.music.mediaapi.repository.MediaApiRepository r0, com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType r1, Nj.G r2, N6.g r3, int r4, java.lang.Object r5) {
                if (r5 != 0) goto Lc
                r4 = r4 & 4
                if (r4 == 0) goto L7
                r3 = 0
            L7:
                com.apple.android.music.mediaapi.repository.MediaApiSearchSession r0 = r0.createMediaApiSearchSession(r1, r2, r3)
                return r0
            Lc:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: createMediaApiSearchSession"
                r0.<init>(r1)
                throw r0
        }

        public static /* synthetic */ androidx.lifecycle.H getEntities$default(com.apple.android.music.mediaapi.repository.MediaApiRepository r0, java.lang.String r1, java.util.List r2, java.util.Map r3, int r4, java.lang.Object r5) {
                if (r5 != 0) goto Ld
                r4 = r4 & 4
                if (r4 == 0) goto L8
                bi.y r3 = p042bi.y.f36259a
            L8:
                androidx.lifecycle.H r0 = r0.getEntities(r1, r2, r3)
                return r0
            Ld:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: getEntities"
                r0.<init>(r1)
                throw r0
        }

        public static /* synthetic */ java.lang.Object getEntitiesWithIds$default(com.apple.android.music.mediaapi.repository.MediaApiRepository r0, java.lang.String r1, java.util.List r2, java.util.Map r3, kotlin.coroutines.Continuation r4, int r5, java.lang.Object r6) {
                if (r6 != 0) goto Ld
                r5 = r5 & 4
                if (r5 == 0) goto L8
                bi.y r3 = p042bi.y.f36259a
            L8:
                java.lang.Object r0 = r0.getEntitiesWithIds(r1, r2, r3, r4)
                return r0
            Ld:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: getEntitiesWithIds"
                r0.<init>(r1)
                throw r0
        }

        public static /* synthetic */ androidx.lifecycle.H getEntity$default(com.apple.android.music.mediaapi.repository.MediaApiRepository r0, java.lang.String r1, java.lang.String r2, java.util.Map r3, int r4, java.lang.Object r5) {
                if (r5 != 0) goto Ld
                r4 = r4 & 4
                if (r4 == 0) goto L8
                bi.y r3 = p042bi.y.f36259a
            L8:
                androidx.lifecycle.H r0 = r0.getEntity(r1, r2, r3)
                return r0
            Ld:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: getEntity"
                r0.<init>(r1)
                throw r0
        }

        public static /* synthetic */ java.lang.Object getGroupResponse$default(com.apple.android.music.mediaapi.repository.MediaApiRepository r0, com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1, java.util.Map r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
                if (r5 != 0) goto Ld
                r4 = r4 & 2
                if (r4 == 0) goto L8
                bi.y r2 = p042bi.y.f36259a
            L8:
                java.lang.Object r0 = r0.getGroupResponse(r1, r2, r3)
                return r0
            Ld:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: getGroupResponse"
                r0.<init>(r1)
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;", "", "<init>", "(Ljava/lang/String;I)V", "EDITORIAL_GROUPING", "EDITORIAL_GROUPING_BY_ID", "APPLE_CURATOR_ID", "ROOM_ID", "FROM_PATH", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum GroupType extends java.lang.Enum<com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType[] $VALUES = null;
        public static final com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType APPLE_CURATOR_ID = null;
        public static final com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType EDITORIAL_GROUPING = null;
        public static final com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType EDITORIAL_GROUPING_BY_ID = null;
        public static final com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType FROM_PATH = null;
        public static final com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType ROOM_ID = null;

        private static final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType[] $values() {
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.EDITORIAL_GROUPING
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r1 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.EDITORIAL_GROUPING_BY_ID
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r2 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.APPLE_CURATOR_ID
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r3 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.ROOM_ID
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r4 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.FROM_PATH
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType[] r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType[]{r0, r1, r2, r3, r4}
                return r0
        }

        static {
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType
                java.lang.String r1 = "EDITORIAL_GROUPING"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.EDITORIAL_GROUPING = r0
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType
                java.lang.String r1 = "EDITORIAL_GROUPING_BY_ID"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.EDITORIAL_GROUPING_BY_ID = r0
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType
                java.lang.String r1 = "APPLE_CURATOR_ID"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.APPLE_CURATOR_ID = r0
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType
                java.lang.String r1 = "ROOM_ID"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.ROOM_ID = r0
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType
                java.lang.String r1 = "FROM_PATH"
                r2 = 4
                r0.<init>(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.FROM_PATH = r0
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType[] r0 = $values()
                com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.$ENTRIES = r0
                return
        }

        private GroupType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType> getEntries() {
                hi.a r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.$ENTRIES
                return r0
        }

        public static com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType> r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r1 = (com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType) r1
                return r1
        }

        public static com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType[] values() {
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType[] r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType[] r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$PlaylistEditSessionType;", "", "e", "<init>", "(Ljava/lang/String;ILjava/lang/Enum;)V", "getE", "()Ljava/lang/Enum;", "NEW", "EXISTING", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum PlaylistEditSessionType extends java.lang.Enum<com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType[] $VALUES = null;
        public static final com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType EXISTING = null;
        public static final com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType NEW = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final java.lang.Enum<?> f45370e;

        private static final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType[] $values() {
                com.apple.android.music.mediaapi.repository.MediaApiRepository$PlaylistEditSessionType r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType.NEW
                com.apple.android.music.mediaapi.repository.MediaApiRepository$PlaylistEditSessionType r1 = com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType.EXISTING
                com.apple.android.music.mediaapi.repository.MediaApiRepository$PlaylistEditSessionType[] r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType[]{r0, r1}
                return r0
        }

        static {
                com.apple.android.music.mediaapi.repository.MediaApiRepository$PlaylistEditSessionType r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepository$PlaylistEditSessionType
                r2 = 0
                r3 = 0
                java.lang.String r1 = "NEW"
                r4 = 1
                r5 = 0
                r0.<init>(r1, r2, r3, r4, r5)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType.NEW = r0
                com.apple.android.music.mediaapi.repository.MediaApiRepository$PlaylistEditSessionType r1 = new com.apple.android.music.mediaapi.repository.MediaApiRepository$PlaylistEditSessionType
                r3 = 1
                r4 = 0
                java.lang.String r2 = "EXISTING"
                r5 = 1
                r6 = 0
                r1.<init>(r2, r3, r4, r5, r6)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType.EXISTING = r1
                com.apple.android.music.mediaapi.repository.MediaApiRepository$PlaylistEditSessionType[] r0 = $values()
                com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType.$ENTRIES = r0
                return
        }

        private PlaylistEditSessionType(java.lang.String r1, int r2, java.lang.Enum r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.f45370e = r3
                return
        }

        public /* synthetic */ PlaylistEditSessionType(java.lang.String r1, int r2, java.lang.Enum r3, int r4, kotlin.jvm.internal.C5263g r5) {
                r0 = this;
                r4 = r4 & 1
                if (r4 == 0) goto L5
                r3 = 0
            L5:
                r0.<init>(r1, r2, r3)
                return
        }

        public static p169hi.a<com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType> getEntries() {
                hi.a r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType.$ENTRIES
                return r0
        }

        public static com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.mediaapi.repository.MediaApiRepository$PlaylistEditSessionType> r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.mediaapi.repository.MediaApiRepository$PlaylistEditSessionType r1 = (com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType) r1
                return r1
        }

        public static com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType[] values() {
                com.apple.android.music.mediaapi.repository.MediaApiRepository$PlaylistEditSessionType[] r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.mediaapi.repository.MediaApiRepository$PlaylistEditSessionType[] r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType[]) r0
                return r0
        }

        public final java.lang.Enum<?> getE() {
                r0 = this;
                java.lang.Enum<?> r0 = r0.f45370e
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "", "e", "<init>", "(Ljava/lang/String;ILjava/lang/Enum;)V", "getE", "()Ljava/lang/Enum;", "LIBRARY", "CATALOGUE", "RECENTLY", "LANDING", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum SearchSessionType extends java.lang.Enum<com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType[] $VALUES = null;
        public static final com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType CATALOGUE = null;
        public static final com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType LANDING = null;
        public static final com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType LIBRARY = null;
        public static final com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType RECENTLY = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final java.lang.Enum<?> f45371e;

        private static final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType[] $values() {
                com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.LIBRARY
                com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r1 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.CATALOGUE
                com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r2 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.RECENTLY
                com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r3 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.LANDING
                com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType[] r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r0 = new com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType
                r2 = 0
                r3 = 0
                java.lang.String r1 = "LIBRARY"
                r4 = 1
                r5 = 0
                r0.<init>(r1, r2, r3, r4, r5)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.LIBRARY = r0
                com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r1 = new com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType
                r3 = 1
                r4 = 0
                java.lang.String r2 = "CATALOGUE"
                r5 = 1
                r6 = 0
                r1.<init>(r2, r3, r4, r5, r6)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.CATALOGUE = r1
                com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r2 = new com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType
                r4 = 2
                r5 = 0
                java.lang.String r3 = "RECENTLY"
                r6 = 1
                r7 = 0
                r2.<init>(r3, r4, r5, r6, r7)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.RECENTLY = r2
                com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r3 = new com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType
                r5 = 3
                r6 = 0
                java.lang.String r4 = "LANDING"
                r7 = 1
                r8 = 0
                r3.<init>(r4, r5, r6, r7, r8)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.LANDING = r3
                com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType[] r0 = $values()
                com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.$ENTRIES = r0
                return
        }

        private SearchSessionType(java.lang.String r1, int r2, java.lang.Enum r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.f45371e = r3
                return
        }

        public /* synthetic */ SearchSessionType(java.lang.String r1, int r2, java.lang.Enum r3, int r4, kotlin.jvm.internal.C5263g r5) {
                r0 = this;
                r4 = r4 & 1
                if (r4 == 0) goto L5
                r3 = 0
            L5:
                r0.<init>(r1, r2, r3)
                return
        }

        public static p169hi.a<com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType> getEntries() {
                hi.a r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.$ENTRIES
                return r0
        }

        public static com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType> r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r1 = (com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType) r1
                return r1
        }

        public static com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType[] values() {
                com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType[] r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType[] r0 = (com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType[]) r0
                return r0
        }

        public final java.lang.Enum<?> getE() {
                r0 = this;
                java.lang.Enum<?> r0 = r0.f45371e
                return r0
        }
    }

    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSession createMediaApiPlaylistEditSession(com.apple.android.music.mediaapi.repository.MediaApiRepository.PlaylistEditSessionType r1, Nj.G r2, long r3, com.apple.android.medialibrary.results.l r5, long r6);

    com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession createMediaApiPlaylistSearchSession(Nj.G r1, com.apple.android.music.mediaapi.repository.MediaApiResponse r2, java.lang.Boolean r3);

    com.apple.android.music.mediaapi.repository.MediaApiSearchSession createMediaApiSearchSession(com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType r1, Nj.G r2, N6.g r3);

    @p020ai.InterfaceC2824d
    androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> getEntities(java.lang.String r1, java.util.List<java.lang.String> r2, java.util.Map<java.lang.String, java.lang.String> r3);

    java.lang.Object getEntitiesWithIds(java.lang.String r1, java.util.List<java.lang.String> r2, java.util.Map<java.lang.String, java.lang.String> r3, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r4);

    @p020ai.InterfaceC2824d
    androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> getEntity(java.lang.String r1, java.lang.String r2, java.util.Map<java.lang.String, java.lang.String> r3);

    java.lang.Object getGroupResponse(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1, java.util.Map<java.lang.String, java.lang.String> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r3);

    androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> queryEntity(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1);

    Qj.InterfaceC1832g<com.apple.android.music.mediaapi.repository.MediaApiResponse> queryEntityWithFlow(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1);

    java.lang.Object reset(kotlin.coroutines.Continuation<? super kotlin.Unit> r1);
}
