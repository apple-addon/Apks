package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gk.r f51059a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final gk.r f51060b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final gk.r f51061c = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p044bk.c<java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.utils.B0.a f51062a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final p088dk.f f51063b = null;

        static {
                com.apple.android.music.utils.B0$a r0 = new com.apple.android.music.utils.B0$a
                r0.<init>()
                com.apple.android.music.utils.B0.a.f51062a = r0
                dk.i$a r0 = dk.i.a.f56974a
                r1 = 0
                dk.e[] r1 = new p088dk.e[r1]
                Vb.N r2 = new Vb.N
                r3 = 4
                r2.<init>(r3)
                java.lang.String r3 = "Any"
                dk.f r0 = p088dk.h.c(r3, r0, r1, r2)
                com.apple.android.music.utils.B0.a.f51063b = r0
                return
        }

        @Override // p044bk.b
        public final java.lang.Object deserialize(ek.c r1) {
                r0 = this;
                java.lang.String r0 = "decoder"
                kotlin.jvm.internal.l.g(r1, r0)
                boolean r0 = r1 instanceof gk.k
                if (r0 == 0) goto Lc
                gk.k r1 = (gk.k) r1
                goto Ld
            Lc:
                r1 = 0
            Ld:
                if (r1 == 0) goto L14
                gk.l r0 = r1.A()
                return r0
            L14:
                bk.i r0 = new bk.i
                java.lang.String r1 = "Expected JsonDecoder"
                r0.<init>(r1)
                throw r0
        }

        @Override // p044bk.j, p044bk.b
        public final p088dk.e getDescriptor() {
                r0 = this;
                dk.f r0 = com.apple.android.music.utils.B0.a.f51063b
                return r0
        }

        @Override // p044bk.j
        public final void serialize(ek.d r3, java.lang.Object r4) {
                r2 = this;
                java.lang.String r2 = "encoder"
                kotlin.jvm.internal.l.g(r3, r2)
                java.lang.String r2 = "value"
                kotlin.jvm.internal.l.g(r4, r2)
                boolean r2 = r4 instanceof java.util.Map
                if (r2 == 0) goto L55
                gk.z r2 = new gk.z
                r2.<init>()
                java.util.Map r4 = (java.util.Map) r4
                java.util.Set r4 = r4.entrySet()
                java.lang.Iterable r4 = (java.lang.Iterable) r4
                java.util.Iterator r4 = r4.iterator()
            L1f:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L47
                java.lang.Object r0 = r4.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r1 = r0.getKey()
                java.lang.Object r0 = r0.getValue()
                java.lang.String r1 = java.lang.String.valueOf(r1)
                if (r0 == 0) goto L41
                gk.l r0 = com.apple.android.music.utils.B0.e(r0)
                r2.b(r0, r1)
                goto L1f
            L41:
                gk.w r0 = gk.w.INSTANCE
                r2.b(r0, r1)
                goto L1f
            L47:
                gk.y r2 = r2.a()
                gk.y$a r4 = gk.y.Companion
                bk.c r4 = r4.serializer()
                r3.P(r4, r2)
                return
            L55:
                boolean r2 = r4 instanceof java.util.List
                if (r2 == 0) goto L8c
                gk.e r2 = new gk.e
                r2.<init>()
                java.lang.Iterable r4 = (java.lang.Iterable) r4
                java.util.Iterator r4 = r4.iterator()
            L64:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L7e
                java.lang.Object r0 = r4.next()
                if (r0 == 0) goto L78
                gk.l r0 = com.apple.android.music.utils.B0.e(r0)
                r2.a(r0)
                goto L64
            L78:
                gk.w r0 = gk.w.INSTANCE
                r2.a(r0)
                goto L64
            L7e:
                gk.d r2 = r2.b()
                gk.d$a r4 = gk.C5006d.Companion
                bk.c r4 = r4.serializer()
                r3.P(r4, r2)
                return
            L8c:
                boolean r2 = r4 instanceof java.lang.String
                if (r2 == 0) goto L96
                java.lang.String r4 = (java.lang.String) r4
                r3.D0(r4)
                return
            L96:
                boolean r2 = r4 instanceof java.lang.Number
                if (r2 == 0) goto La2
                java.lang.String r2 = r4.toString()
                r3.D0(r2)
                return
            La2:
                boolean r2 = r4 instanceof java.lang.Boolean
                if (r2 == 0) goto Lb0
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r2 = r4.booleanValue()
                r3.h0(r2)
                return
            Lb0:
                boolean r2 = r4 instanceof com.apple.android.music.mediaapi.models.internals.Artwork
                if (r2 == 0) goto Lba
                com.apple.android.music.mediaapi.models.internals.ArtworkSerializer r2 = com.apple.android.music.mediaapi.models.internals.ArtworkSerializer.INSTANCE
                r3.P(r2, r4)
                return
            Lba:
                boolean r2 = r4 instanceof com.apple.android.music.mediaapi.models.internals.Gradient
                if (r2 == 0) goto Lc8
                com.apple.android.music.mediaapi.models.internals.Gradient$Companion r2 = com.apple.android.music.mediaapi.models.internals.Gradient.Companion
                bk.c r2 = r2.serializer()
                r3.P(r2, r4)
                return
            Lc8:
                de.f r2 = r3.a()     // Catch: p044bk.i -> Le6
                java.lang.Class r0 = r4.getClass()     // Catch: p044bk.i -> Le6
                kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a     // Catch: p044bk.i -> Le6
                vi.d r0 = r1.b(r0)     // Catch: p044bk.i -> Le6
                bi.x r1 = p042bi.x.f36258a     // Catch: p044bk.i -> Le6
                bk.c r2 = r2.Q0(r0, r1)     // Catch: p044bk.i -> Le6
                if (r2 == 0) goto Ldf
                goto Le0
            Ldf:
                r2 = 0
            Le0:
                if (r2 == 0) goto Le8
                r3.P(r2, r4)     // Catch: p044bk.i -> Le6
                return
            Le6:
                r2 = move-exception
                goto Lf5
            Le8:
                gk.r r2 = com.apple.android.music.utils.B0.f51059a     // Catch: p044bk.i -> Le6
                r4.toString()     // Catch: p044bk.i -> Le6
                java.lang.String r2 = r4.toString()     // Catch: p044bk.i -> Le6
                r3.D0(r2)     // Catch: p044bk.i -> Le6
                return
            Lf5:
                bk.i r3 = new bk.i
                java.lang.String r0 = "AnySerializer: fell through to encodeString for "
                java.lang.String r4 = G4.A.b(r4, r0)
                r3.<init>(r4, r2)
                throw r3
        }
    }

    static {
            Ck.J r0 = new Ck.J
            r1 = 7
            r0.<init>(r1)
            gk.r r0 = gk.s.a(r0)
            com.apple.android.music.utils.B0.f51059a = r0
            Sb.A2 r0 = new Sb.A2
            r1 = 6
            r0.<init>(r1)
            gk.r r0 = gk.s.a(r0)
            com.apple.android.music.utils.B0.f51060b = r0
            E7.b r0 = new E7.b
            r1 = 4
            r0.<init>(r1)
            gk.r r0 = gk.s.a(r0)
            com.apple.android.music.utils.B0.f51061c = r0
            return
    }

    public static final java.lang.String a(com.apple.android.music.model.CollectionItemView r7) {
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r7, r0)
            gk.z r0 = new gk.z
            r0.<init>()
            java.lang.String r1 = r7.getCaption()
            if (r1 == 0) goto L15
            java.lang.String r2 = "caption"
            E1.M.q(r0, r2, r1)
        L15:
            int r1 = r7.getContentType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r2 = "contentType"
            r0.b(r1, r2)
            java.lang.String r1 = r7.getId()
            if (r1 == 0) goto L31
            java.lang.String r2 = "id"
            E1.M.q(r0, r2, r1)
        L31:
            float r1 = r7.getImageAspectRatio()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r2 = "imageAspectRatio"
            r0.b(r1, r2)
            java.lang.String r1 = r7.getImageUrl()
            if (r1 == 0) goto L4d
            java.lang.String r2 = "imageUrl"
            E1.M.q(r0, r2, r1)
        L4d:
            java.lang.String r1 = r7.getImageUrlCacheKey()
            if (r1 == 0) goto L58
            java.lang.String r2 = "imageUrlCacheKey"
            E1.M.q(r0, r2, r1)
        L58:
            java.lang.String r1 = r7.getSecondaryImageUrl()
            if (r1 == 0) goto L63
            java.lang.String r2 = "secondaryImageUrl"
            E1.M.q(r0, r2, r1)
        L63:
            java.lang.String[] r1 = r7.getImageUrls()
            r2 = 0
            if (r1 == 0) goto L8a
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r1.length
            r3.<init>(r4)
            int r4 = r1.length
            r5 = r2
        L72:
            if (r5 >= r4) goto L80
            r6 = r1[r5]
            gk.B r6 = gk.m.c(r6)
            r3.add(r6)
            int r5 = r5 + 1
            goto L72
        L80:
            gk.d r1 = new gk.d
            r1.<init>(r3)
            java.lang.String r3 = "imageUrls"
            r0.b(r1, r3)
        L8a:
            int r1 = r7.getPosition()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r3 = "position"
            r0.b(r1, r3)
            int r1 = r7.getPositionInPlaylist()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r3 = "positionInPlaylist"
            r0.b(r1, r3)
            long r3 = r7.getPlaylistItemPersistentId()
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r3 = "playlistItemPersistentId"
            r0.b(r1, r3)
            java.lang.String r1 = r7.getShortUrl()
            if (r1 == 0) goto Lc8
            java.lang.String r3 = "shortUrl"
            E1.M.q(r0, r3, r1)
        Lc8:
            java.lang.String r1 = r7.getTitle()
            if (r1 == 0) goto Ld3
            java.lang.String r3 = "title"
            E1.M.q(r0, r3, r1)
        Ld3:
            java.lang.String r1 = r7.getSubTitle()
            if (r1 == 0) goto Lde
            java.lang.String r3 = "subTitle"
            E1.M.q(r0, r3, r1)
        Lde:
            java.lang.String r1 = r7.getSecondarySubTitle()
            if (r1 == 0) goto Le9
            java.lang.String r3 = "secondarySubTitle"
            E1.M.q(r0, r3, r1)
        Le9:
            java.lang.String r1 = r7.getStationProviderName()
            if (r1 == 0) goto Lf4
            java.lang.String r3 = "stationProviderName"
            E1.M.q(r0, r3, r1)
        Lf4:
            java.lang.String r1 = r7.getDescription()
            if (r1 == 0) goto Lff
            java.lang.String r3 = "description"
            E1.M.q(r0, r3, r1)
        Lff:
            java.lang.String r1 = r7.getUrl()
            if (r1 == 0) goto L10a
            java.lang.String r3 = "url"
            E1.M.q(r0, r3, r1)
        L10a:
            boolean r1 = r7.isDownloaded()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "downloaded"
            E1.M.p(r0, r3, r1)
            java.lang.String r1 = r7.getLabel()
            if (r1 == 0) goto L122
            java.lang.String r3 = "label"
            E1.M.q(r0, r3, r1)
        L122:
            boolean r1 = r7.isExplicit()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "explicit"
            E1.M.p(r0, r3, r1)
            boolean r1 = r7.isPlayableContent()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "playableContent"
            E1.M.p(r0, r3, r1)
            boolean r1 = r7.isInLibrary()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "inLibrary"
            E1.M.p(r0, r3, r1)
            int r1 = r7.getLibraryContainerState()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r3 = "libraryContainerState"
            r0.b(r1, r3)
            long r3 = r7.getPersistentId()
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r3 = "persistentId"
            r0.b(r1, r3)
            long r3 = r7.getCollectionPersistentId()
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r3 = "collectionPersistentId"
            r0.b(r1, r3)
            int r1 = r7.getLikeState()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r3 = "likeState"
            r0.b(r1, r3)
            float r1 = r7.getProgress()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r3 = "progress"
            r0.b(r1, r3)
            java.lang.String r1 = r7.getRoomUrl()
            if (r1 == 0) goto L1a9
            java.lang.String r3 = "roomUrl"
            E1.M.q(r0, r3, r1)
        L1a9:
            java.lang.String r1 = r7.getShortDescription()
            if (r1 == 0) goto L1b4
            java.lang.String r3 = "shortDescription"
            E1.M.q(r0, r3, r1)
        L1b4:
            boolean r1 = r7.isFollowing()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "following"
            E1.M.p(r0, r3, r1)
            boolean r1 = r7.isLoading()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "loading"
            E1.M.p(r0, r3, r1)
            boolean r1 = r7.isAvailable()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "available"
            E1.M.p(r0, r3, r1)
            boolean r1 = r7.isFolder()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "folder"
            E1.M.p(r0, r3, r1)
            long r3 = r7.getParentPersistentId()
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r3 = "parentPersistentId"
            r0.b(r1, r3)
            boolean r1 = r7.isLinkExternal()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "linkExternal"
            E1.M.p(r0, r3, r1)
            boolean r1 = r7.isSmart()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "smart"
            E1.M.p(r0, r3, r1)
            java.lang.String r1 = r7.getRecommendationId()
            if (r1 == 0) goto L21e
            java.lang.String r3 = "recommendationId"
            E1.M.q(r0, r3, r1)
        L21e:
            boolean r1 = r7.isCompact()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "compact"
            E1.M.p(r0, r3, r1)
            boolean r1 = r7.isSmartGenius()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "smartGenius"
            E1.M.p(r0, r3, r1)
            boolean r1 = r7.isDividerVisible()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "dividerVisible"
            E1.M.p(r0, r3, r1)
            boolean r1 = r7.isPopular()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "popular"
            E1.M.p(r0, r3, r1)
            float r1 = r7.getPopularity()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r3 = "popularity"
            r0.b(r1, r3)
            java.lang.String r1 = r7.getWorkName()
            if (r1 == 0) goto L26e
            java.lang.String r3 = "workName"
            E1.M.q(r0, r3, r1)
        L26e:
            java.lang.String r1 = r7.getMovementName()
            if (r1 == 0) goto L279
            java.lang.String r3 = "movementName"
            E1.M.q(r0, r3, r1)
        L279:
            java.lang.String r1 = r7.getPieceId()
            if (r1 == 0) goto L284
            java.lang.String r3 = "pieceId"
            E1.M.q(r0, r3, r1)
        L284:
            int r1 = r7.getShowWorkAsDisplayName()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r3 = "showWorkAsDisplayName"
            r0.b(r1, r3)
            boolean r1 = r7.isImpressionEnabled()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "impressionEnabled"
            E1.M.p(r0, r3, r1)
            int r1 = r7.getKind()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r3 = "kind"
            r0.b(r1, r3)
            java.lang.String r1 = r7.getWorkArtistName()
            if (r1 == 0) goto L2be
            java.lang.String r3 = "workArtistName"
            E1.M.q(r0, r3, r1)
        L2be:
            int r1 = r7.getMovementNumber()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r3 = "movementNumber"
            r0.b(r1, r3)
            boolean r1 = r7.isGroupedCollection()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "groupedCollection"
            E1.M.p(r0, r3, r1)
            java.util.Collection r1 = r7.getSocialProfiles()
            if (r1 == 0) goto L315
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r1 = r1.iterator()
        L2ed:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L30b
            java.lang.Object r4 = r1.next()
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            if (r4 == 0) goto L304
            java.lang.String r4 = a(r4)
            gk.B r4 = gk.m.c(r4)
            goto L305
        L304:
            r4 = 0
        L305:
            if (r4 == 0) goto L2ed
            r3.add(r4)
            goto L2ed
        L30b:
            gk.d r1 = new gk.d
            r1.<init>(r3)
            java.lang.String r3 = "socialProfiles"
            r0.b(r1, r3)
        L315:
            int r1 = r7.getBackgroundColor()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r3 = "backgroundColor"
            r0.b(r1, r3)
            java.lang.String r1 = r7.getArtworkBGColor()
            if (r1 == 0) goto L331
            java.lang.String r3 = "artworkBGColor"
            E1.M.q(r0, r3, r1)
        L331:
            java.lang.String[] r1 = r7.getArtworkJoeColors()
            if (r1 == 0) goto L357
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r1.length
            r3.<init>(r4)
            int r4 = r1.length
            r5 = r2
        L33f:
            if (r5 >= r4) goto L34d
            r6 = r1[r5]
            gk.B r6 = gk.m.c(r6)
            r3.add(r6)
            int r5 = r5 + 1
            goto L33f
        L34d:
            gk.d r1 = new gk.d
            r1.<init>(r3)
            java.lang.String r3 = "artworkJoeColors"
            r0.b(r1, r3)
        L357:
            com.apple.android.music.model.CoverArtworkRecipe r1 = r7.getCoverArtworkRecipe()
            if (r1 == 0) goto L375
            gk.r r3 = com.apple.android.music.utils.B0.f51059a
            r3.getClass()
            com.apple.android.music.model.CoverArtworkRecipe$Companion r4 = com.apple.android.music.model.CoverArtworkRecipe.Companion
            bk.c r4 = r4.serializer()
            java.lang.String r1 = r3.d(r4, r1)
            gk.B r1 = gk.m.c(r1)
            java.lang.String r3 = "coverArtworkRecipe"
            r0.b(r1, r3)
        L375:
            com.apple.android.music.model.SocialProfileStatus r1 = r7.getSocialProfileFollowStatus()
            if (r1 == 0) goto L399
            java.lang.String r1 = r1.name()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "\""
            r3.<init>(r4)
            r3.append(r1)
            r3.append(r4)
            java.lang.String r1 = r3.toString()
            gk.B r1 = gk.m.c(r1)
            java.lang.String r3 = "socialProfileFollowStatus"
            r0.b(r1, r3)
        L399:
            boolean r1 = r7.isSharedPlaylist()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "sharedPlaylist"
            E1.M.p(r0, r3, r1)
            boolean r1 = r7.isEditable()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "editable"
            E1.M.p(r0, r3, r1)
            boolean r1 = r7.isHiddenOnSocialProfile()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r3 = "hiddenOnSocialProfile"
            E1.M.p(r0, r3, r1)
            java.lang.String r1 = r7.getReason()
            if (r1 == 0) goto L3cb
            java.lang.String r3 = "reason"
            E1.M.q(r0, r3, r1)
        L3cb:
            long r3 = r7.getFileSize()
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r3 = "fileSize"
            r0.b(r1, r3)
            java.lang.String r1 = r7.getCropCode()
            if (r1 == 0) goto L3e7
            java.lang.String r3 = "cropCode"
            E1.M.q(r0, r3, r1)
        L3e7:
            java.lang.String r1 = r7.getContentTitle1()
            if (r1 == 0) goto L3f2
            java.lang.String r3 = "contentTitle1"
            E1.M.q(r0, r3, r1)
        L3f2:
            java.lang.String r1 = r7.getContentBody1()
            if (r1 == 0) goto L3fd
            java.lang.String r3 = "contentBody1"
            E1.M.q(r0, r3, r1)
        L3fd:
            java.lang.String r1 = r7.getContentTitle2()
            if (r1 == 0) goto L408
            java.lang.String r3 = "contentTitle2"
            E1.M.q(r0, r3, r1)
        L408:
            java.lang.String r1 = r7.getContentBody2()
            if (r1 == 0) goto L413
            java.lang.String r3 = "contentBody2"
            E1.M.q(r0, r3, r1)
        L413:
            java.lang.String r1 = r7.getContentTitle3()
            if (r1 == 0) goto L41e
            java.lang.String r3 = "contentTitle3"
            E1.M.q(r0, r3, r1)
        L41e:
            java.lang.String r1 = r7.getContentBody3()
            if (r1 == 0) goto L429
            java.lang.String r3 = "contentBody3"
            E1.M.q(r0, r3, r1)
        L429:
            java.lang.String r1 = r7.getSectionName()
            if (r1 == 0) goto L434
            java.lang.String r3 = "sectionName"
            E1.M.q(r0, r3, r1)
        L434:
            java.lang.String r1 = r7.getSectionTitle()
            if (r1 == 0) goto L43f
            java.lang.String r3 = "sectionTitle"
            E1.M.q(r0, r3, r1)
        L43f:
            java.lang.String[] r1 = r7.getFormerIds()
            if (r1 == 0) goto L464
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r1.length
            r3.<init>(r4)
            int r4 = r1.length
        L44c:
            if (r2 >= r4) goto L45a
            r5 = r1[r2]
            gk.B r5 = gk.m.c(r5)
            r3.add(r5)
            int r2 = r2 + 1
            goto L44c
        L45a:
            gk.d r1 = new gk.d
            r1.<init>(r3)
            java.lang.String r2 = "formerIds"
            r0.b(r1, r2)
        L464:
            boolean r1 = r7.isPreOrder()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "preOrder"
            E1.M.p(r0, r2, r1)
            java.lang.String r1 = r7.getCollectionId()
            if (r1 == 0) goto L47c
            java.lang.String r2 = "collectionId"
            E1.M.q(r0, r2, r1)
        L47c:
            java.lang.String r1 = r7.getArtworkToken()
            if (r1 == 0) goto L487
            java.lang.String r2 = "artworkToken"
            E1.M.q(r0, r2, r1)
        L487:
            boolean r1 = r7.isPlaying()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "playing"
            E1.M.p(r0, r2, r1)
            boolean r1 = r7.getHasExtraBackgroundColor()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "hasExtraBackgroundColor"
            E1.M.p(r0, r2, r1)
            java.lang.String r1 = r7.getNameRaw()
            if (r1 == 0) goto L4ac
            java.lang.String r2 = "nameRaw"
            E1.M.q(r0, r2, r1)
        L4ac:
            int r1 = r7.getSearchWeight()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r2 = "searchWeight"
            r0.b(r1, r2)
            int r1 = r7.getAudioTraits()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r2 = "audioTraits"
            r0.b(r1, r2)
            boolean r1 = r7.getIsMediaKindVideo()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "mediaKindVideo"
            E1.M.p(r0, r2, r1)
            boolean r1 = r7.getIsMasteredForItunes()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "masteredForItunes"
            E1.M.p(r0, r2, r1)
            long r1 = r7.getReportingAdamId()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r2 = "reportingAdamId"
            r0.b(r1, r2)
            int r1 = r7.getCachedAudioTraits()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r2 = "cachedAudioTraits"
            r0.b(r1, r2)
            int r1 = r7.getDownloadedAudioTrait()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r2 = "downloadedAudioTrait"
            r0.b(r1, r2)
            boolean r1 = r7.isArtistUploadedContent()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "artistUploadedContent"
            E1.M.p(r0, r2, r1)
            boolean r1 = r7.isFromCollaborativeContainer()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "fromCollaborativeContainer"
            E1.M.p(r0, r2, r1)
            int r1 = r7.containerCollaboratorStatus()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r2 = "containerCollaboratorStatus"
            r0.b(r1, r2)
            long r1 = r7.reactionCount()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            gk.B r1 = gk.m.b(r1)
            java.lang.String r2 = "reactionCount"
            r0.b(r1, r2)
            long r1 = r7.getAssetAdamId()
            java.lang.Long r7 = java.lang.Long.valueOf(r1)
            gk.B r7 = gk.m.b(r7)
            java.lang.String r1 = "assetAdamId"
            r0.b(r7, r1)
            gk.y r7 = r0.a()
            java.lang.String r7 = r7.toString()
            return r7
    }

    public static final com.apple.android.music.model.Contact b(java.lang.String r13) {
            java.lang.String r0 = "profileImage"
            java.lang.String r1 = "name"
            java.lang.String r2 = "isVerified"
            java.lang.String r3 = "isPrivate"
            java.lang.String r4 = "weight"
            java.lang.String r5 = "isOnBoarded"
            java.lang.String r6 = "socialProfileId"
            java.lang.String r7 = "payload"
            java.lang.String r8 = "contactId"
            r9 = 0
            gk.c$a r10 = gk.AbstractC5005c.f58899d     // Catch: java.lang.Exception -> L17d
            gk.l r13 = r10.e(r13)     // Catch: java.lang.Exception -> L17d
            boolean r10 = r13 instanceof gk.y     // Catch: java.lang.Exception -> L17d
            if (r10 != 0) goto L1f
            goto L17d
        L1f:
            com.apple.android.music.model.Contact r10 = new com.apple.android.music.model.Contact     // Catch: java.lang.Exception -> L17d
            r10.<init>()     // Catch: java.lang.Exception -> L17d
            r11 = r13
            gk.y r11 = (gk.y) r11     // Catch: java.lang.Exception -> L17d
            java.lang.Object r11 = r11.get(r8)     // Catch: java.lang.Exception -> L17d
            gk.l r11 = (gk.l) r11     // Catch: java.lang.Exception -> L17d
            if (r11 == 0) goto L42
            gk.B r11 = gk.m.l(r11)     // Catch: java.lang.Exception -> L17d
            boolean r12 = r11 instanceof gk.w     // Catch: java.lang.Exception -> L17d
            if (r12 == 0) goto L39
            r11 = r9
            goto L3d
        L39:
            java.lang.String r11 = r11.d()     // Catch: java.lang.Exception -> L17d
        L3d:
            if (r11 == 0) goto L42
            c(r10, r8, r11)     // Catch: java.lang.Exception -> L17d
        L42:
            r8 = r13
            gk.y r8 = (gk.y) r8     // Catch: java.lang.Exception -> L17d
            java.lang.Object r8 = r8.get(r7)     // Catch: java.lang.Exception -> L17d
            gk.l r8 = (gk.l) r8     // Catch: java.lang.Exception -> L17d
            if (r8 == 0) goto L60
            gk.B r8 = gk.m.l(r8)     // Catch: java.lang.Exception -> L17d
            boolean r11 = r8 instanceof gk.w     // Catch: java.lang.Exception -> L17d
            if (r11 == 0) goto L57
            r8 = r9
            goto L5b
        L57:
            java.lang.String r8 = r8.d()     // Catch: java.lang.Exception -> L17d
        L5b:
            if (r8 == 0) goto L60
            c(r10, r7, r8)     // Catch: java.lang.Exception -> L17d
        L60:
            r7 = r13
            gk.y r7 = (gk.y) r7     // Catch: java.lang.Exception -> L17d
            java.lang.Object r7 = r7.get(r6)     // Catch: java.lang.Exception -> L17d
            gk.l r7 = (gk.l) r7     // Catch: java.lang.Exception -> L17d
            if (r7 == 0) goto L7e
            gk.B r7 = gk.m.l(r7)     // Catch: java.lang.Exception -> L17d
            boolean r8 = r7 instanceof gk.w     // Catch: java.lang.Exception -> L17d
            if (r8 == 0) goto L75
            r7 = r9
            goto L79
        L75:
            java.lang.String r7 = r7.d()     // Catch: java.lang.Exception -> L17d
        L79:
            if (r7 == 0) goto L7e
            c(r10, r6, r7)     // Catch: java.lang.Exception -> L17d
        L7e:
            r6 = r13
            gk.y r6 = (gk.y) r6     // Catch: java.lang.Exception -> L17d
            java.lang.Object r6 = r6.get(r5)     // Catch: java.lang.Exception -> L17d
            gk.l r6 = (gk.l) r6     // Catch: java.lang.Exception -> L17d
            if (r6 == 0) goto L96
            gk.B r6 = gk.m.l(r6)     // Catch: java.lang.Exception -> L17d
            java.lang.Boolean r6 = gk.m.f(r6)     // Catch: java.lang.Exception -> L17d
            if (r6 == 0) goto L96
            c(r10, r5, r6)     // Catch: java.lang.Exception -> L17d
        L96:
            r5 = r13
            gk.y r5 = (gk.y) r5     // Catch: java.lang.Exception -> L17d
            java.lang.Object r5 = r5.get(r4)     // Catch: java.lang.Exception -> L17d
            gk.l r5 = (gk.l) r5     // Catch: java.lang.Exception -> L17d
            if (r5 == 0) goto Lba
            gk.B r5 = gk.m.l(r5)     // Catch: java.lang.Exception -> L17d
            java.lang.String r5 = r5.d()     // Catch: java.lang.Exception -> L17d
            java.lang.Float r5 = Gj.v.p(r5)     // Catch: java.lang.Exception -> L17d
            if (r5 == 0) goto Lba
            float r5 = r5.floatValue()     // Catch: java.lang.Exception -> L17d
            java.lang.Float r5 = java.lang.Float.valueOf(r5)     // Catch: java.lang.Exception -> L17d
            c(r10, r4, r5)     // Catch: java.lang.Exception -> L17d
        Lba:
            r4 = r13
            gk.y r4 = (gk.y) r4     // Catch: java.lang.Exception -> L17d
            java.lang.Object r4 = r4.get(r3)     // Catch: java.lang.Exception -> L17d
            gk.l r4 = (gk.l) r4     // Catch: java.lang.Exception -> L17d
            if (r4 == 0) goto Ld2
            gk.B r4 = gk.m.l(r4)     // Catch: java.lang.Exception -> L17d
            java.lang.Boolean r4 = gk.m.f(r4)     // Catch: java.lang.Exception -> L17d
            if (r4 == 0) goto Ld2
            c(r10, r3, r4)     // Catch: java.lang.Exception -> L17d
        Ld2:
            r3 = r13
            gk.y r3 = (gk.y) r3     // Catch: java.lang.Exception -> L17d
            java.lang.Object r3 = r3.get(r2)     // Catch: java.lang.Exception -> L17d
            gk.l r3 = (gk.l) r3     // Catch: java.lang.Exception -> L17d
            if (r3 == 0) goto Lea
            gk.B r3 = gk.m.l(r3)     // Catch: java.lang.Exception -> L17d
            java.lang.Boolean r3 = gk.m.f(r3)     // Catch: java.lang.Exception -> L17d
            if (r3 == 0) goto Lea
            c(r10, r2, r3)     // Catch: java.lang.Exception -> L17d
        Lea:
            r2 = r13
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L17d
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Exception -> L17d
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L17d
            if (r2 == 0) goto L108
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L17d
            boolean r3 = r2 instanceof gk.w     // Catch: java.lang.Exception -> L17d
            if (r3 == 0) goto Lff
            r2 = r9
            goto L103
        Lff:
            java.lang.String r2 = r2.d()     // Catch: java.lang.Exception -> L17d
        L103:
            if (r2 == 0) goto L108
            c(r10, r1, r2)     // Catch: java.lang.Exception -> L17d
        L108:
            r1 = r13
            gk.y r1 = (gk.y) r1     // Catch: java.lang.Exception -> L17d
            java.lang.String r2 = "reason"
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Exception -> L17d
            gk.l r1 = (gk.l) r1     // Catch: java.lang.Exception -> L17d
            if (r1 == 0) goto L14f
            boolean r2 = r1 instanceof gk.y     // Catch: java.lang.Exception -> L17d
            if (r2 == 0) goto L14f
            gk.y r1 = (gk.y) r1     // Catch: java.lang.Exception -> L17d
            java.util.Map<java.lang.String, gk.l> r1 = r1.f58943a     // Catch: java.lang.Exception -> L17d
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Exception -> L17d
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> L17d
        L125:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Exception -> L17d
            if (r2 == 0) goto L14f
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Exception -> L17d
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Exception -> L17d
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Exception -> L17d
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L17d
            boolean r3 = r2 instanceof gk.B     // Catch: java.lang.Exception -> L17d
            if (r3 == 0) goto L125
            r3 = r2
            gk.B r3 = (gk.B) r3     // Catch: java.lang.Exception -> L17d
            boolean r3 = r3.f()     // Catch: java.lang.Exception -> L17d
            if (r3 == 0) goto L125
            java.lang.String r1 = "stringForDisplay"
            gk.B r2 = (gk.B) r2     // Catch: java.lang.Exception -> L17d
            java.lang.String r2 = r2.d()     // Catch: java.lang.Exception -> L17d
            c(r10, r1, r2)     // Catch: java.lang.Exception -> L17d
        L14f:
            gk.y r13 = (gk.y) r13     // Catch: java.lang.Exception -> L17d
            java.lang.Object r13 = r13.get(r0)     // Catch: java.lang.Exception -> L17d
            gk.l r13 = (gk.l) r13     // Catch: java.lang.Exception -> L17d
            if (r13 == 0) goto L17c
            boolean r1 = r13 instanceof gk.y     // Catch: java.lang.Exception -> L17d
            if (r1 == 0) goto L17c
            gk.y r13 = (gk.y) r13     // Catch: java.lang.Exception -> L17d
            java.lang.String r1 = "url"
            java.lang.Object r13 = r13.get(r1)     // Catch: java.lang.Exception -> L17d
            gk.l r13 = (gk.l) r13     // Catch: java.lang.Exception -> L17d
            if (r13 == 0) goto L17c
            gk.B r13 = gk.m.l(r13)     // Catch: java.lang.Exception -> L17d
            boolean r1 = r13 instanceof gk.w     // Catch: java.lang.Exception -> L17d
            if (r1 == 0) goto L173
            r13 = r9
            goto L177
        L173:
            java.lang.String r13 = r13.d()     // Catch: java.lang.Exception -> L17d
        L177:
            if (r13 == 0) goto L17c
            c(r10, r0, r13)     // Catch: java.lang.Exception -> L17d
        L17c:
            return r10
        L17d:
            return r9
    }

    public static final void c(com.apple.android.music.model.Contact r1, java.lang.String r2, java.lang.Object r3) {
            java.lang.Class<com.apple.android.music.model.Contact> r0 = com.apple.android.music.model.Contact.class
            java.lang.reflect.Field r2 = r0.getDeclaredField(r2)     // Catch: java.lang.Exception -> Ld
            r0 = 1
            r2.setAccessible(r0)     // Catch: java.lang.Exception -> Ld
            r2.set(r1, r3)     // Catch: java.lang.Exception -> Ld
        Ld:
            return
    }

    public static java.io.Serializable d(gk.l r4) {
            boolean r0 = r4 instanceof gk.w
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            boolean r0 = r4 instanceof gk.B
            if (r0 == 0) goto L6f
            gk.B r4 = (gk.B) r4
            boolean r0 = r4.f()
            if (r0 == 0) goto L17
            java.lang.String r4 = r4.d()
            return r4
        L17:
            java.lang.Boolean r0 = gk.m.f(r4)
            if (r0 == 0) goto L26
            boolean r4 = gk.m.e(r4)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        L26:
            java.lang.Integer r0 = gk.m.i(r4)
            if (r0 == 0) goto L35
            int r4 = gk.m.h(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            return r4
        L35:
            java.lang.Long r0 = gk.m.n(r4)
            if (r0 == 0) goto L44
            long r0 = gk.m.m(r4)
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            return r4
        L44:
            java.lang.String r0 = r4.d()
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r0, r2)
            boolean r2 = Gj.v.n(r0)     // Catch: java.lang.NumberFormatException -> L5b
            if (r2 == 0) goto L5b
            double r2 = java.lang.Double.parseDouble(r0)     // Catch: java.lang.NumberFormatException -> L5b
            java.lang.Double r1 = java.lang.Double.valueOf(r2)     // Catch: java.lang.NumberFormatException -> L5b
        L5b:
            if (r1 == 0) goto L6a
            java.lang.String r4 = r4.d()
            double r0 = java.lang.Double.parseDouble(r4)
            java.lang.Double r4 = java.lang.Double.valueOf(r0)
            return r4
        L6a:
            java.lang.String r4 = r4.toString()
            return r4
        L6f:
            boolean r0 = r4 instanceof gk.C5006d
            if (r0 == 0) goto L99
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r4, r1)
            r0.<init>(r1)
            java.util.Iterator r4 = r4.iterator()
        L84:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L98
            java.lang.Object r1 = r4.next()
            gk.l r1 = (gk.l) r1
            java.io.Serializable r1 = d(r1)
            r0.add(r1)
            goto L84
        L98:
            return r0
        L99:
            boolean r0 = r4 instanceof gk.y
            if (r0 == 0) goto Lcf
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            gk.y r4 = (gk.y) r4
            java.util.Map<java.lang.String, gk.l> r4 = r4.f58943a
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        Lae:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto Lce
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            gk.l r1 = (gk.l) r1
            java.io.Serializable r1 = d(r1)
            r0.put(r2, r1)
            goto Lae
        Lce:
            return r0
        Lcf:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
    }

    public static gk.l e(java.lang.Object r3) {
            boolean r0 = r3 instanceof java.lang.String
            if (r0 == 0) goto Lb
            java.lang.String r3 = (java.lang.String) r3
            gk.B r3 = gk.m.c(r3)
            return r3
        Lb:
            boolean r0 = r3 instanceof java.lang.Number
            if (r0 == 0) goto L16
            java.lang.Number r3 = (java.lang.Number) r3
            gk.B r3 = gk.m.b(r3)
            return r3
        L16:
            boolean r0 = r3 instanceof java.lang.Boolean
            if (r0 == 0) goto L21
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            gk.B r3 = gk.m.a(r3)
            return r3
        L21:
            boolean r0 = r3 instanceof com.apple.android.music.mediaapi.models.internals.Artwork
            gk.r r1 = com.apple.android.music.utils.B0.f51059a
            if (r0 == 0) goto L2e
            com.apple.android.music.mediaapi.models.internals.ArtworkSerializer r0 = com.apple.android.music.mediaapi.models.internals.ArtworkSerializer.INSTANCE
            gk.l r3 = r1.c(r0, r3)
            return r3
        L2e:
            boolean r0 = r3 instanceof com.apple.android.music.mediaapi.models.internals.Gradient
            if (r0 == 0) goto L3d
            com.apple.android.music.mediaapi.models.internals.Gradient$Companion r0 = com.apple.android.music.mediaapi.models.internals.Gradient.Companion
            bk.c r0 = r0.serializer()
            gk.l r3 = r1.c(r0, r3)
            return r3
        L3d:
            boolean r0 = r3 instanceof java.util.Map
            if (r0 == 0) goto L7f
            gk.z r0 = new gk.z
            r0.<init>()
            java.util.Map r3 = (java.util.Map) r3
            java.util.Set r3 = r3.entrySet()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L52:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L7a
            java.lang.Object r1 = r3.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            if (r1 == 0) goto L74
            gk.l r1 = e(r1)
            r0.b(r1, r2)
            goto L52
        L74:
            gk.w r1 = gk.w.INSTANCE
            r0.b(r1, r2)
            goto L52
        L7a:
            gk.y r3 = r0.a()
            return r3
        L7f:
            boolean r0 = r3 instanceof java.util.List
            if (r0 == 0) goto Lad
            gk.e r0 = new gk.e
            r0.<init>()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L8e:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto La8
            java.lang.Object r1 = r3.next()
            if (r1 == 0) goto La2
            gk.l r1 = e(r1)
            r0.a(r1)
            goto L8e
        La2:
            gk.w r1 = gk.w.INSTANCE
            r0.a(r1)
            goto L8e
        La8:
            gk.d r3 = r0.b()
            return r3
        Lad:
            java.lang.String r3 = r3.toString()
            gk.B r3 = gk.m.c(r3)
            return r3
    }

    public static java.lang.Object f(java.lang.Object r4) {
            if (r4 != 0) goto L4
            r4 = 0
            return r4
        L4:
            boolean r0 = r4 instanceof java.util.Map
            r1 = 10
            if (r0 == 0) goto L56
            java.util.Map r4 = (java.util.Map) r4
            java.util.Set r4 = r4.entrySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            int r0 = p042bi.p.A(r4, r1)
            int r0 = p042bi.G.n(r0)
            r1 = 16
            if (r0 >= r1) goto L1f
            r0 = r1
        L1f:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>(r0)
            java.util.Iterator r4 = r4.iterator()
        L28:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L55
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.Object r0 = r0.getValue()
            java.lang.Object r0 = f(r0)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r2, r0)
            java.lang.Object r0 = r3.getFirst()
            java.lang.Object r2 = r3.getSecond()
            r1.put(r0, r2)
            goto L28
        L55:
            return r1
        L56:
            boolean r0 = r4 instanceof java.util.List
            if (r0 == 0) goto L7c
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = p042bi.p.A(r4, r1)
            r0.<init>(r1)
            java.util.Iterator r4 = r4.iterator()
        L69:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L7b
            java.lang.Object r1 = r4.next()
            java.lang.Object r1 = f(r1)
            r0.add(r1)
            goto L69
        L7b:
            return r0
        L7c:
            boolean r0 = r4 instanceof java.lang.Number
            if (r0 != 0) goto L8d
            boolean r0 = r4 instanceof java.lang.Boolean
            if (r0 != 0) goto L8d
            boolean r0 = r4 instanceof java.lang.String
            if (r0 == 0) goto L89
            return r4
        L89:
            java.lang.String r4 = r4.toString()
        L8d:
            return r4
    }

    public static final com.apple.android.music.playback.model.MediaPlayerException g(java.lang.String r4) {
            java.lang.String r0 = "jsonString"
            kotlin.jvm.internal.l.g(r4, r0)
            gk.c$a r0 = gk.AbstractC5005c.f58899d     // Catch: java.lang.Exception -> L92
            gk.l r4 = r0.e(r4)     // Catch: java.lang.Exception -> L92
            gk.y r4 = gk.m.k(r4)     // Catch: java.lang.Exception -> L92
            java.lang.String r0 = "type"
            java.lang.Object r0 = r4.get(r0)     // Catch: java.lang.Exception -> L92
            gk.l r0 = (gk.l) r0     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L28
            gk.B r0 = gk.m.l(r0)     // Catch: java.lang.Exception -> L92
            java.lang.Integer r0 = gk.m.i(r0)     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L28
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> L92
            goto L29
        L28:
            r0 = 0
        L29:
            com.apple.android.music.playback.model.MediaPlayerException r1 = new com.apple.android.music.playback.model.MediaPlayerException     // Catch: java.lang.Exception -> L92
            r2 = 0
            r1.<init>(r0, r2)     // Catch: java.lang.Exception -> L92
            java.lang.String r0 = "canSuppressSequential"
            java.lang.Object r0 = r4.get(r0)     // Catch: java.lang.Exception -> L92
            gk.l r0 = (gk.l) r0     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L4a
            gk.B r0 = gk.m.l(r0)     // Catch: java.lang.Exception -> L92
            java.lang.Boolean r0 = gk.m.f(r0)     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L4a
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> L92
            r1.setCanSuppressSequential(r0)     // Catch: java.lang.Exception -> L92
        L4a:
            java.lang.String r0 = "extraParams"
            java.lang.Object r4 = r4.get(r0)     // Catch: java.lang.Exception -> L92
            gk.l r4 = (gk.l) r4     // Catch: java.lang.Exception -> L92
            boolean r0 = r4 instanceof gk.y     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L91
            gk.y r4 = (gk.y) r4     // Catch: java.lang.Exception -> L92
            java.util.Map<java.lang.String, gk.l> r4 = r4.f58943a     // Catch: java.lang.Exception -> L92
            java.util.Set r4 = r4.entrySet()     // Catch: java.lang.Exception -> L92
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Exception -> L92
        L62:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L91
            java.lang.Object r0 = r4.next()     // Catch: java.lang.Exception -> L92
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Exception -> L92
            java.lang.Object r2 = r0.getKey()     // Catch: java.lang.Exception -> L92
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L92
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L92
            gk.l r0 = (gk.l) r0     // Catch: java.lang.Exception -> L92
            boolean r3 = r0 instanceof gk.B     // Catch: java.lang.Exception -> L92
            if (r3 == 0) goto L62
            r3 = r0
            gk.B r3 = (gk.B) r3     // Catch: java.lang.Exception -> L92
            boolean r3 = r3.f()     // Catch: java.lang.Exception -> L92
            if (r3 == 0) goto L62
            gk.B r0 = (gk.B) r0     // Catch: java.lang.Exception -> L92
            java.lang.String r0 = r0.d()     // Catch: java.lang.Exception -> L92
            r1.setParams(r2, r0)     // Catch: java.lang.Exception -> L92
            goto L62
        L91:
            return r1
        L92:
            com.apple.android.music.playback.model.MediaPlayerException r4 = new com.apple.android.music.playback.model.MediaPlayerException
            r4.<init>()
            return r4
    }

    public static final com.apple.android.music.pushnotifications.PendingDialog h(java.lang.String r2) {
            if (r2 == 0) goto L1b
            int r0 = r2.length()
            if (r0 != 0) goto L9
            goto L1b
        L9:
            gk.r r0 = com.apple.android.music.utils.B0.f51061c     // Catch: java.lang.Exception -> L1b
            r0.getClass()     // Catch: java.lang.Exception -> L1b
            com.apple.android.music.pushnotifications.PendingDialog$Companion r1 = com.apple.android.music.pushnotifications.PendingDialog.Companion     // Catch: java.lang.Exception -> L1b
            bk.c r1 = r1.serializer()     // Catch: java.lang.Exception -> L1b
            java.lang.Object r2 = r0.b(r1, r2)     // Catch: java.lang.Exception -> L1b
            com.apple.android.music.pushnotifications.PendingDialog r2 = (com.apple.android.music.pushnotifications.PendingDialog) r2     // Catch: java.lang.Exception -> L1b
            return r2
        L1b:
            r2 = 0
            return r2
    }

    public static final java.lang.Exception i(java.lang.String r2, java.lang.String r3) {
            java.lang.String r0 = "jsonString"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "className"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            gk.c$a r1 = gk.AbstractC5005c.f58899d     // Catch: java.lang.Exception -> L50
            gk.l r2 = r1.e(r2)     // Catch: java.lang.Exception -> L50
            gk.y r2 = gk.m.k(r2)     // Catch: java.lang.Exception -> L50
            java.lang.String r1 = "message"
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Exception -> L50
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L50
            if (r2 == 0) goto L2d
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L50
            boolean r1 = r2 instanceof gk.w     // Catch: java.lang.Exception -> L50
            if (r1 == 0) goto L28
            goto L2d
        L28:
            java.lang.String r2 = r2.d()     // Catch: java.lang.Exception -> L50
            goto L2e
        L2d:
            r2 = r0
        L2e:
            java.lang.String r1 = "java.io.IOException"
            boolean r1 = r3.equals(r1)     // Catch: java.lang.Exception -> L50
            if (r1 == 0) goto L3c
            java.io.IOException r3 = new java.io.IOException     // Catch: java.lang.Exception -> L50
            r3.<init>(r2)     // Catch: java.lang.Exception -> L50
            return r3
        L3c:
            java.lang.String r1 = "java.lang.IllegalStateException"
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Exception -> L50
            if (r3 == 0) goto L4a
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L50
            r3.<init>(r2)     // Catch: java.lang.Exception -> L50
            return r3
        L4a:
            java.lang.Exception r3 = new java.lang.Exception     // Catch: java.lang.Exception -> L50
            r3.<init>(r2)     // Catch: java.lang.Exception -> L50
            return r3
        L50:
            return r0
    }

    public static final java.lang.Integer j(gk.l r2) {
            boolean r0 = r2 instanceof gk.B
            r1 = 0
            if (r0 == 0) goto L8
            gk.B r2 = (gk.B) r2
            goto L9
        L8:
            r2 = r1
        L9:
            if (r2 == 0) goto L10
            java.lang.Integer r2 = gk.m.i(r2)
            return r2
        L10:
            return r1
    }

    public static final com.apple.android.music.model.SocialProfile k(java.lang.String r5) {
            r0 = 0
            gk.c$a r1 = gk.AbstractC5005c.f58899d     // Catch: java.lang.Exception -> L14f
            gk.l r5 = r1.e(r5)     // Catch: java.lang.Exception -> L14f
            boolean r1 = r5 instanceof gk.y     // Catch: java.lang.Exception -> L14f
            if (r1 != 0) goto Ld
            goto L14f
        Ld:
            com.apple.android.music.model.SocialProfile r1 = new com.apple.android.music.model.SocialProfile     // Catch: java.lang.Exception -> L14f
            r1.<init>()     // Catch: java.lang.Exception -> L14f
            r2 = r5
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L14f
            java.lang.String r3 = "handle"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L14f
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L14f
            if (r2 == 0) goto L32
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L14f
            boolean r3 = r2 instanceof gk.w     // Catch: java.lang.Exception -> L14f
            if (r3 == 0) goto L29
            r2 = r0
            goto L2d
        L29:
            java.lang.String r2 = r2.d()     // Catch: java.lang.Exception -> L14f
        L2d:
            if (r2 == 0) goto L32
            r1.setHandle(r2)     // Catch: java.lang.Exception -> L14f
        L32:
            r2 = r5
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L14f
            java.lang.String r3 = "name"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L14f
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L14f
            if (r2 == 0) goto L52
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L14f
            boolean r3 = r2 instanceof gk.w     // Catch: java.lang.Exception -> L14f
            if (r3 == 0) goto L49
            r2 = r0
            goto L4d
        L49:
            java.lang.String r2 = r2.d()     // Catch: java.lang.Exception -> L14f
        L4d:
            if (r2 == 0) goto L52
            r1.setName(r2)     // Catch: java.lang.Exception -> L14f
        L52:
            r2 = r5
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L14f
            java.lang.String r3 = "socialProfileId"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L14f
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L14f
            if (r2 == 0) goto L71
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L14f
            boolean r3 = r2 instanceof gk.w     // Catch: java.lang.Exception -> L14f
            if (r3 == 0) goto L69
            r2 = r0
            goto L6d
        L69:
            java.lang.String r2 = r2.d()     // Catch: java.lang.Exception -> L14f
        L6d:
            if (r2 == 0) goto L71
            r1.socialProfileId = r2     // Catch: java.lang.Exception -> L14f
        L71:
            r2 = r5
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L14f
            java.lang.String r3 = "isPrivate"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L14f
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L14f
            if (r2 == 0) goto L8e
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L14f
            java.lang.Boolean r2 = gk.m.f(r2)     // Catch: java.lang.Exception -> L14f
            if (r2 == 0) goto L8e
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Exception -> L14f
            r1.isPrivate = r2     // Catch: java.lang.Exception -> L14f
        L8e:
            r2 = r5
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L14f
            java.lang.String r3 = "shortUrl"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L14f
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L14f
            if (r2 == 0) goto Lae
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L14f
            boolean r3 = r2 instanceof gk.w     // Catch: java.lang.Exception -> L14f
            if (r3 == 0) goto La5
            r2 = r0
            goto La9
        La5:
            java.lang.String r2 = r2.d()     // Catch: java.lang.Exception -> L14f
        La9:
            if (r2 == 0) goto Lae
            r1.setShortUrl(r2)     // Catch: java.lang.Exception -> L14f
        Lae:
            r2 = r5
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L14f
            java.lang.String r3 = "networkBadgeUrl"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L14f
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L14f
            if (r2 == 0) goto Lce
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L14f
            boolean r3 = r2 instanceof gk.w     // Catch: java.lang.Exception -> L14f
            if (r3 == 0) goto Lc5
            r2 = r0
            goto Lc9
        Lc5:
            java.lang.String r2 = r2.d()     // Catch: java.lang.Exception -> L14f
        Lc9:
            if (r2 == 0) goto Lce
            r1.setNetworkBadgeUrl(r2)     // Catch: java.lang.Exception -> L14f
        Lce:
            r2 = r5
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L14f
            java.lang.String r3 = "isVerified"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L14f
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L14f
            if (r2 == 0) goto Leb
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L14f
            java.lang.Boolean r2 = gk.m.f(r2)     // Catch: java.lang.Exception -> L14f
            if (r2 == 0) goto Leb
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Exception -> L14f
            r1.isVerified = r2     // Catch: java.lang.Exception -> L14f
        Leb:
            r2 = r5
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L14f
            java.lang.String r3 = "followState"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L14f
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L14f
            if (r2 == 0) goto L111
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L14f
            boolean r3 = r2 instanceof gk.w     // Catch: java.lang.Exception -> L14f
            if (r3 == 0) goto L102
            r2 = r0
            goto L106
        L102:
            java.lang.String r2 = r2.d()     // Catch: java.lang.Exception -> L14f
        L106:
            if (r2 == 0) goto L111
            com.apple.android.music.model.SocialProfileStatus r2 = com.apple.android.music.model.SocialProfileStatus.valueOf(r2)     // Catch: java.lang.Exception -> L111
            r1.setSocialProfileFollowStatus(r2)     // Catch: java.lang.Exception -> L111
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L111
        L111:
            gk.y r5 = (gk.y) r5     // Catch: java.lang.Exception -> L14f
            java.lang.String r2 = "topGenres"
            java.lang.Object r5 = r5.get(r2)     // Catch: java.lang.Exception -> L14f
            gk.l r5 = (gk.l) r5     // Catch: java.lang.Exception -> L14f
            if (r5 == 0) goto L14e
            gk.d r5 = gk.m.j(r5)     // Catch: java.lang.Exception -> L14f
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> L14f
            r2.<init>()     // Catch: java.lang.Exception -> L14f
            java.util.List<gk.l> r5 = r5.f58903a     // Catch: java.lang.Exception -> L14f
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Exception -> L14f
        L12c:
            boolean r3 = r5.hasNext()     // Catch: java.lang.Exception -> L14f
            if (r3 == 0) goto L14c
            java.lang.Object r3 = r5.next()     // Catch: java.lang.Exception -> L14f
            gk.l r3 = (gk.l) r3     // Catch: java.lang.Exception -> L14f
            gk.B r3 = gk.m.l(r3)     // Catch: java.lang.Exception -> L14f
            boolean r4 = r3 instanceof gk.w     // Catch: java.lang.Exception -> L14f
            if (r4 == 0) goto L142
            r3 = r0
            goto L146
        L142:
            java.lang.String r3 = r3.d()     // Catch: java.lang.Exception -> L14f
        L146:
            if (r3 == 0) goto L12c
            r2.add(r3)     // Catch: java.lang.Exception -> L14f
            goto L12c
        L14c:
            r1.genreExplanation = r2     // Catch: java.lang.Exception -> L14f
        L14e:
            return r1
        L14f:
            return r0
    }

    public static final java.lang.String l(java.util.Map<?, ?> r6) {
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L9
            java.lang.String r6 = "{}"
            return r6
        L9:
            java.util.Set r6 = r6.entrySet()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r0 = 10
            int r0 = p042bi.p.A(r6, r0)
            int r0 = p042bi.G.n(r0)
            r1 = 16
            if (r0 >= r1) goto L1e
            r0 = r1
        L1e:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>(r0)
            java.util.Iterator r6 = r6.iterator()
        L27:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L54
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.Object r0 = r0.getValue()
            java.lang.Object r0 = f(r0)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r2, r0)
            java.lang.Object r0 = r3.getFirst()
            java.lang.Object r2 = r3.getSecond()
            r1.put(r0, r2)
            goto L27
        L54:
            gk.r r6 = com.apple.android.music.utils.B0.f51060b
            ik.c r0 = r6.f58901b
            fk.L r2 = new fk.L
            fk.o0 r3 = fk.o0.f58340a
            kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<java.lang.Object> r5 = java.lang.Object.class
            vi.d r4 = r4.b(r5)
            bk.c r0 = Eg.b.d(r0, r4)
            bk.c r0 = p066ck.a.b(r0)
            r2.<init>(r3, r0)
            java.lang.String r6 = r6.d(r2, r1)
            return r6
    }

    public static final com.apple.android.music.model.notifications.CommandPayload m(java.lang.String r4) {
            r0 = 0
            if (r4 == 0) goto L10e
            int r1 = r4.length()
            if (r1 != 0) goto Lb
            goto L10e
        Lb:
            gk.r r1 = com.apple.android.music.utils.B0.f51059a     // Catch: java.lang.Exception -> L10e
            gk.l r4 = r1.e(r4)     // Catch: java.lang.Exception -> L10e
            boolean r1 = r4 instanceof gk.y     // Catch: java.lang.Exception -> L10e
            if (r1 == 0) goto L10e
            com.apple.android.music.model.notifications.CommandPayload r1 = new com.apple.android.music.model.notifications.CommandPayload     // Catch: java.lang.Exception -> L10e
            r1.<init>()     // Catch: java.lang.Exception -> L10e
            r2 = r4
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L10e
            java.lang.String r3 = "messageType"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L10e
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L10e
            if (r2 == 0) goto L3e
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L10e
            boolean r3 = r2 instanceof gk.w     // Catch: java.lang.Exception -> L10e
            if (r3 == 0) goto L31
            r2 = r0
            goto L35
        L31:
            java.lang.String r2 = r2.d()     // Catch: java.lang.Exception -> L10e
        L35:
            if (r2 == 0) goto L3e
            com.apple.android.music.model.notifications.CommandPayload$InAppMessageType r2 = com.apple.android.music.model.notifications.CommandPayload.InAppMessageType.getEnum(r2)     // Catch: java.lang.Exception -> L10e
            r1.setMessageType(r2)     // Catch: java.lang.Exception -> L10e
        L3e:
            r2 = r4
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L10e
            java.lang.String r3 = "priority"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L10e
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L10e
            if (r2 == 0) goto L5c
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L10e
            java.lang.Integer r2 = gk.m.i(r2)     // Catch: java.lang.Exception -> L10e
            if (r2 == 0) goto L5c
            int r2 = r2.intValue()     // Catch: java.lang.Exception -> L10e
            r1.setPriority(r2)     // Catch: java.lang.Exception -> L10e
        L5c:
            r2 = r4
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L10e
            java.lang.String r3 = "notBefore"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L10e
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L10e
            if (r2 == 0) goto L7a
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L10e
            java.lang.Long r2 = gk.m.n(r2)     // Catch: java.lang.Exception -> L10e
            if (r2 == 0) goto L7a
            long r2 = r2.longValue()     // Catch: java.lang.Exception -> L10e
            r1.setNotBefore(r2)     // Catch: java.lang.Exception -> L10e
        L7a:
            r2 = r4
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L10e
            java.lang.String r3 = "notAfter"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L10e
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L10e
            if (r2 == 0) goto L98
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L10e
            java.lang.Long r2 = gk.m.n(r2)     // Catch: java.lang.Exception -> L10e
            if (r2 == 0) goto L98
            long r2 = r2.longValue()     // Catch: java.lang.Exception -> L10e
            r1.setNotAfter(r2)     // Catch: java.lang.Exception -> L10e
        L98:
            r2 = r4
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L10e
            java.lang.String r3 = "maxUsage"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L10e
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L10e
            if (r2 == 0) goto Lb6
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L10e
            java.lang.Integer r2 = gk.m.i(r2)     // Catch: java.lang.Exception -> L10e
            if (r2 == 0) goto Lb6
            int r2 = r2.intValue()     // Catch: java.lang.Exception -> L10e
            r1.setMaxUsage(r2)     // Catch: java.lang.Exception -> L10e
        Lb6:
            r2 = r4
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L10e
            java.lang.String r3 = "currentUsage"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L10e
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L10e
            if (r2 == 0) goto Ld4
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L10e
            java.lang.Integer r2 = gk.m.i(r2)     // Catch: java.lang.Exception -> L10e
            if (r2 == 0) goto Ld4
            int r2 = r2.intValue()     // Catch: java.lang.Exception -> L10e
            r1.setCurrentUsage(r2)     // Catch: java.lang.Exception -> L10e
        Ld4:
            r2 = r4
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L10e
            java.lang.String r3 = "parameters"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L10e
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L10e
            if (r2 == 0) goto Lee
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L10e
            com.apple.android.music.model.notifications.TemplateParameters r2 = r(r2)     // Catch: java.lang.Exception -> L10e
            if (r2 == 0) goto Lee
            r1.setParameters(r2)     // Catch: java.lang.Exception -> L10e
        Lee:
            gk.y r4 = (gk.y) r4     // Catch: java.lang.Exception -> L10e
            java.lang.String r2 = "parameterString"
            java.lang.Object r4 = r4.get(r2)     // Catch: java.lang.Exception -> L10e
            gk.l r4 = (gk.l) r4     // Catch: java.lang.Exception -> L10e
            if (r4 == 0) goto L10d
            gk.B r4 = gk.m.l(r4)     // Catch: java.lang.Exception -> L10e
            boolean r2 = r4 instanceof gk.w     // Catch: java.lang.Exception -> L10e
            if (r2 == 0) goto L104
            r4 = r0
            goto L108
        L104:
            java.lang.String r4 = r4.d()     // Catch: java.lang.Exception -> L10e
        L108:
            if (r4 == 0) goto L10d
            r1.setParameterString(r4)     // Catch: java.lang.Exception -> L10e
        L10d:
            return r1
        L10e:
            return r0
    }

    public static final com.apple.android.music.model.notifications.InappPayload n(java.lang.String r4) {
            r0 = 0
            if (r4 == 0) goto L108
            int r1 = r4.length()
            if (r1 != 0) goto Lb
            goto L108
        Lb:
            gk.r r1 = com.apple.android.music.utils.B0.f51059a     // Catch: java.lang.Exception -> L108
            gk.l r4 = r1.e(r4)     // Catch: java.lang.Exception -> L108
            boolean r1 = r4 instanceof gk.y     // Catch: java.lang.Exception -> L108
            if (r1 == 0) goto L108
            com.apple.android.music.model.notifications.InappPayload r1 = new com.apple.android.music.model.notifications.InappPayload     // Catch: java.lang.Exception -> L108
            r1.<init>()     // Catch: java.lang.Exception -> L108
            r2 = r4
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L108
            java.lang.String r3 = "serialNumber"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L108
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L108
            if (r2 == 0) goto L38
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L108
            java.lang.Long r2 = gk.m.n(r2)     // Catch: java.lang.Exception -> L108
            if (r2 == 0) goto L38
            long r2 = r2.longValue()     // Catch: java.lang.Exception -> L108
            r1.setSerialNumber(r2)     // Catch: java.lang.Exception -> L108
        L38:
            r2 = r4
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L108
            java.lang.String r3 = "commandType"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L108
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L108
            if (r2 == 0) goto L5c
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L108
            boolean r3 = r2 instanceof gk.w     // Catch: java.lang.Exception -> L108
            if (r3 == 0) goto L4f
            r2 = r0
            goto L53
        L4f:
            java.lang.String r2 = r2.d()     // Catch: java.lang.Exception -> L108
        L53:
            if (r2 == 0) goto L5c
            com.apple.android.music.model.notifications.InappNotifcationCommandType r2 = com.apple.android.music.model.notifications.InappNotifcationCommandType.valueOf(r2)     // Catch: java.lang.Exception -> L108
            r1.setCommandType(r2)     // Catch: java.lang.Exception -> L108
        L5c:
            r2 = r4
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L108
            java.lang.String r3 = "bundleId"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L108
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L108
            if (r2 == 0) goto L7c
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L108
            boolean r3 = r2 instanceof gk.w     // Catch: java.lang.Exception -> L108
            if (r3 == 0) goto L73
            r2 = r0
            goto L77
        L73:
            java.lang.String r2 = r2.d()     // Catch: java.lang.Exception -> L108
        L77:
            if (r2 == 0) goto L7c
            r1.setBundleId(r2)     // Catch: java.lang.Exception -> L108
        L7c:
            r2 = r4
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L108
            java.lang.String r3 = "bannerId"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L108
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L108
            if (r2 == 0) goto L9c
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L108
            boolean r3 = r2 instanceof gk.w     // Catch: java.lang.Exception -> L108
            if (r3 == 0) goto L93
            r2 = r0
            goto L97
        L93:
            java.lang.String r2 = r2.d()     // Catch: java.lang.Exception -> L108
        L97:
            if (r2 == 0) goto L9c
            r1.setBannerId(r2)     // Catch: java.lang.Exception -> L108
        L9c:
            r2 = r4
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L108
            java.lang.String r3 = "bannerSetId"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L108
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L108
            if (r2 == 0) goto Lbc
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L108
            boolean r3 = r2 instanceof gk.w     // Catch: java.lang.Exception -> L108
            if (r3 == 0) goto Lb3
            r2 = r0
            goto Lb7
        Lb3:
            java.lang.String r2 = r2.d()     // Catch: java.lang.Exception -> L108
        Lb7:
            if (r2 == 0) goto Lbc
            r1.setBannerSetId(r2)     // Catch: java.lang.Exception -> L108
        Lbc:
            r2 = r4
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L108
            java.lang.String r3 = "bannerTarget"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L108
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L108
            if (r2 == 0) goto Le0
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L108
            boolean r3 = r2 instanceof gk.w     // Catch: java.lang.Exception -> L108
            if (r3 == 0) goto Ld3
            r2 = r0
            goto Ld7
        Ld3:
            java.lang.String r2 = r2.d()     // Catch: java.lang.Exception -> L108
        Ld7:
            if (r2 == 0) goto Le0
            com.apple.android.music.model.notifications.BannerTargetLocation r2 = com.apple.android.music.model.notifications.BannerTargetLocation.getEnum(r2)     // Catch: java.lang.Exception -> L108
            r1.setBannerTarget(r2)     // Catch: java.lang.Exception -> L108
        Le0:
            r2 = r4
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L108
            java.lang.String r3 = "payload"
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L108
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L108
            if (r2 != 0) goto Lf8
            gk.y r4 = (gk.y) r4     // Catch: java.lang.Exception -> L108
            java.lang.String r2 = "commandPayload"
            java.lang.Object r4 = r4.get(r2)     // Catch: java.lang.Exception -> L108
            r2 = r4
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L108
        Lf8:
            if (r2 == 0) goto L107
            java.lang.String r4 = r2.toString()     // Catch: java.lang.Exception -> L108
            com.apple.android.music.model.notifications.CommandPayload r4 = m(r4)     // Catch: java.lang.Exception -> L108
            if (r4 == 0) goto L107
            r1.setCommandPayload(r4)     // Catch: java.lang.Exception -> L108
        L107:
            return r1
        L108:
            return r0
    }

    public static final com.apple.android.music.model.notifications.InappPayloadAps o(java.lang.String r7) {
            java.lang.String r0 = "payload"
            java.lang.String r1 = "payloadVersion"
            java.lang.String r2 = "payloadType"
            r3 = 0
            if (r7 == 0) goto L8f
            int r4 = r7.length()
            if (r4 != 0) goto L11
            goto L8f
        L11:
            gk.r r4 = com.apple.android.music.utils.B0.f51059a     // Catch: java.lang.Exception -> L8f
            gk.l r7 = r4.e(r7)     // Catch: java.lang.Exception -> L8f
            boolean r4 = r7 instanceof gk.y     // Catch: java.lang.Exception -> L8f
            if (r4 == 0) goto L8f
            java.lang.Class<com.apple.android.music.model.notifications.InappPayloadAps> r4 = com.apple.android.music.model.notifications.InappPayloadAps.class
            r5 = 0
            java.lang.Class[] r6 = new java.lang.Class[r5]     // Catch: java.lang.Exception -> L8f
            java.lang.reflect.Constructor r4 = r4.getDeclaredConstructor(r6)     // Catch: java.lang.Exception -> L8f
            r6 = 1
            r4.setAccessible(r6)     // Catch: java.lang.Exception -> L8f
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> L8f
            java.lang.Object r4 = r4.newInstance(r5)     // Catch: java.lang.Exception -> L8f
            com.apple.android.music.model.notifications.InappPayloadAps r4 = (com.apple.android.music.model.notifications.InappPayloadAps) r4     // Catch: java.lang.Exception -> L8f
            r5 = r7
            gk.y r5 = (gk.y) r5     // Catch: java.lang.Exception -> L8f
            java.lang.Object r5 = r5.get(r2)     // Catch: java.lang.Exception -> L8f
            gk.l r5 = (gk.l) r5     // Catch: java.lang.Exception -> L8f
            if (r5 == 0) goto L51
            gk.B r5 = gk.m.l(r5)     // Catch: java.lang.Exception -> L8f
            boolean r6 = r5 instanceof gk.w     // Catch: java.lang.Exception -> L8f
            if (r6 == 0) goto L45
            r5 = r3
            goto L49
        L45:
            java.lang.String r5 = r5.d()     // Catch: java.lang.Exception -> L8f
        L49:
            if (r5 == 0) goto L51
            kotlin.jvm.internal.l.d(r4)     // Catch: java.lang.Exception -> L8f
            u(r4, r2, r5)     // Catch: java.lang.Exception -> L8f
        L51:
            r2 = r7
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L8f
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Exception -> L8f
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L8f
            if (r2 == 0) goto L74
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L8f
            java.lang.Integer r2 = gk.m.i(r2)     // Catch: java.lang.Exception -> L8f
            if (r2 == 0) goto L74
            int r2 = r2.intValue()     // Catch: java.lang.Exception -> L8f
            kotlin.jvm.internal.l.d(r4)     // Catch: java.lang.Exception -> L8f
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L8f
            u(r4, r1, r2)     // Catch: java.lang.Exception -> L8f
        L74:
            gk.y r7 = (gk.y) r7     // Catch: java.lang.Exception -> L8f
            java.lang.Object r7 = r7.get(r0)     // Catch: java.lang.Exception -> L8f
            gk.l r7 = (gk.l) r7     // Catch: java.lang.Exception -> L8f
            if (r7 == 0) goto L8e
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Exception -> L8f
            com.apple.android.music.model.notifications.InappPayload r7 = n(r7)     // Catch: java.lang.Exception -> L8f
            if (r7 == 0) goto L8e
            kotlin.jvm.internal.l.d(r4)     // Catch: java.lang.Exception -> L8f
            u(r4, r0, r7)     // Catch: java.lang.Exception -> L8f
        L8e:
            return r4
        L8f:
            return r3
    }

    public static final com.apple.android.music.utils.StoreLoc p(java.lang.String r2) {
            if (r2 == 0) goto L18
            gk.r r0 = com.apple.android.music.utils.B0.f51059a
            r0.getClass()
            com.apple.android.music.utils.StoreLoc$b r1 = com.apple.android.music.utils.StoreLoc.Companion
            bk.c r1 = r1.serializer()
            bk.c r1 = p066ck.a.b(r1)
            java.lang.Object r2 = r0.b(r1, r2)
            com.apple.android.music.utils.StoreLoc r2 = (com.apple.android.music.utils.StoreLoc) r2
            return r2
        L18:
            r2 = 0
            return r2
    }

    public static final java.util.LinkedHashMap q(java.lang.String r3) {
            if (r3 != 0) goto L3
            goto L3f
        L3:
            gk.c$a r0 = gk.AbstractC5005c.f58899d     // Catch: java.lang.Exception -> L3f
            gk.l r3 = r0.e(r3)     // Catch: java.lang.Exception -> L3f
            boolean r0 = r3 instanceof gk.y     // Catch: java.lang.Exception -> L3f
            if (r0 == 0) goto L3f
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap     // Catch: java.lang.Exception -> L3f
            r0.<init>()     // Catch: java.lang.Exception -> L3f
            gk.y r3 = (gk.y) r3     // Catch: java.lang.Exception -> L3f
            java.util.Map<java.lang.String, gk.l> r3 = r3.f58943a     // Catch: java.lang.Exception -> L3f
            java.util.Set r3 = r3.entrySet()     // Catch: java.lang.Exception -> L3f
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Exception -> L3f
        L1e:
            boolean r1 = r3.hasNext()     // Catch: java.lang.Exception -> L3f
            if (r1 == 0) goto L3e
            java.lang.Object r1 = r3.next()     // Catch: java.lang.Exception -> L3f
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Exception -> L3f
            java.lang.Object r2 = r1.getKey()     // Catch: java.lang.Exception -> L3f
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L3f
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Exception -> L3f
            gk.l r1 = (gk.l) r1     // Catch: java.lang.Exception -> L3f
            java.io.Serializable r1 = d(r1)     // Catch: java.lang.Exception -> L3f
            r0.put(r2, r1)     // Catch: java.lang.Exception -> L3f
            goto L1e
        L3e:
            return r0
        L3f:
            r3 = 0
            return r3
    }

    public static final com.apple.android.music.model.notifications.TemplateParameters r(java.lang.String r9) {
            java.lang.String r0 = "buttonCopy"
            java.lang.String r1 = "legalNoticeCopy"
            java.lang.String r2 = "bodyCopy"
            java.lang.String r3 = "titleCopy"
            java.lang.String r4 = "artworkUrl"
            r5 = 0
            if (r9 == 0) goto L17e
            int r6 = r9.length()
            if (r6 != 0) goto L15
            goto L17e
        L15:
            gk.r r6 = com.apple.android.music.utils.B0.f51059a     // Catch: java.lang.Exception -> L17e
            gk.l r9 = r6.e(r9)     // Catch: java.lang.Exception -> L17e
            boolean r6 = r9 instanceof gk.y     // Catch: java.lang.Exception -> L17e
            if (r6 == 0) goto L17e
            com.apple.android.music.model.notifications.TemplateParameters r6 = new com.apple.android.music.model.notifications.TemplateParameters     // Catch: java.lang.Exception -> L17e
            r6.<init>()     // Catch: java.lang.Exception -> L17e
            r7 = r9
            gk.y r7 = (gk.y) r7     // Catch: java.lang.Exception -> L17e
            java.lang.Object r7 = r7.get(r4)     // Catch: java.lang.Exception -> L17e
            gk.l r7 = (gk.l) r7     // Catch: java.lang.Exception -> L17e
            if (r7 == 0) goto L42
            gk.B r7 = gk.m.l(r7)     // Catch: java.lang.Exception -> L17e
            boolean r8 = r7 instanceof gk.w     // Catch: java.lang.Exception -> L17e
            if (r8 == 0) goto L39
            r7 = r5
            goto L3d
        L39:
            java.lang.String r7 = r7.d()     // Catch: java.lang.Exception -> L17e
        L3d:
            if (r7 == 0) goto L42
            u(r6, r4, r7)     // Catch: java.lang.Exception -> L17e
        L42:
            r4 = r9
            gk.y r4 = (gk.y) r4     // Catch: java.lang.Exception -> L17e
            java.lang.Object r4 = r4.get(r3)     // Catch: java.lang.Exception -> L17e
            gk.l r4 = (gk.l) r4     // Catch: java.lang.Exception -> L17e
            if (r4 == 0) goto L60
            gk.B r4 = gk.m.l(r4)     // Catch: java.lang.Exception -> L17e
            boolean r7 = r4 instanceof gk.w     // Catch: java.lang.Exception -> L17e
            if (r7 == 0) goto L57
            r4 = r5
            goto L5b
        L57:
            java.lang.String r4 = r4.d()     // Catch: java.lang.Exception -> L17e
        L5b:
            if (r4 == 0) goto L60
            u(r6, r3, r4)     // Catch: java.lang.Exception -> L17e
        L60:
            r3 = r9
            gk.y r3 = (gk.y) r3     // Catch: java.lang.Exception -> L17e
            java.lang.Object r3 = r3.get(r2)     // Catch: java.lang.Exception -> L17e
            gk.l r3 = (gk.l) r3     // Catch: java.lang.Exception -> L17e
            if (r3 == 0) goto L7e
            gk.B r3 = gk.m.l(r3)     // Catch: java.lang.Exception -> L17e
            boolean r4 = r3 instanceof gk.w     // Catch: java.lang.Exception -> L17e
            if (r4 == 0) goto L75
            r3 = r5
            goto L79
        L75:
            java.lang.String r3 = r3.d()     // Catch: java.lang.Exception -> L17e
        L79:
            if (r3 == 0) goto L7e
            u(r6, r2, r3)     // Catch: java.lang.Exception -> L17e
        L7e:
            r2 = r9
            gk.y r2 = (gk.y) r2     // Catch: java.lang.Exception -> L17e
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Exception -> L17e
            gk.l r2 = (gk.l) r2     // Catch: java.lang.Exception -> L17e
            if (r2 == 0) goto L9c
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.Exception -> L17e
            boolean r3 = r2 instanceof gk.w     // Catch: java.lang.Exception -> L17e
            if (r3 == 0) goto L93
            r2 = r5
            goto L97
        L93:
            java.lang.String r2 = r2.d()     // Catch: java.lang.Exception -> L17e
        L97:
            if (r2 == 0) goto L9c
            u(r6, r1, r2)     // Catch: java.lang.Exception -> L17e
        L9c:
            r1 = r9
            gk.y r1 = (gk.y) r1     // Catch: java.lang.Exception -> L17e
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Exception -> L17e
            gk.l r1 = (gk.l) r1     // Catch: java.lang.Exception -> L17e
            if (r1 == 0) goto Lba
            gk.B r1 = gk.m.l(r1)     // Catch: java.lang.Exception -> L17e
            boolean r2 = r1 instanceof gk.w     // Catch: java.lang.Exception -> L17e
            if (r2 == 0) goto Lb1
            r1 = r5
            goto Lb5
        Lb1:
            java.lang.String r1 = r1.d()     // Catch: java.lang.Exception -> L17e
        Lb5:
            if (r1 == 0) goto Lba
            u(r6, r0, r1)     // Catch: java.lang.Exception -> L17e
        Lba:
            r0 = r9
            gk.y r0 = (gk.y) r0     // Catch: java.lang.Exception -> L17e
            java.lang.String r1 = "actionType"
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Exception -> L17e
            gk.l r0 = (gk.l) r0     // Catch: java.lang.Exception -> L17e
            if (r0 == 0) goto Lda
            gk.B r0 = gk.m.l(r0)     // Catch: java.lang.Exception -> L17e
            boolean r1 = r0 instanceof gk.w     // Catch: java.lang.Exception -> L17e
            if (r1 == 0) goto Ld1
            r0 = r5
            goto Ld5
        Ld1:
            java.lang.String r0 = r0.d()     // Catch: java.lang.Exception -> L17e
        Ld5:
            if (r0 == 0) goto Lda
            r6.setActionType(r0)     // Catch: java.lang.Exception -> L17e
        Lda:
            r0 = r9
            gk.y r0 = (gk.y) r0     // Catch: java.lang.Exception -> L17e
            java.lang.String r1 = "actionUrl"
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Exception -> L17e
            gk.l r0 = (gk.l) r0     // Catch: java.lang.Exception -> L17e
            if (r0 == 0) goto Lfa
            gk.B r0 = gk.m.l(r0)     // Catch: java.lang.Exception -> L17e
            boolean r1 = r0 instanceof gk.w     // Catch: java.lang.Exception -> L17e
            if (r1 == 0) goto Lf1
            r0 = r5
            goto Lf5
        Lf1:
            java.lang.String r0 = r0.d()     // Catch: java.lang.Exception -> L17e
        Lf5:
            if (r0 == 0) goto Lfa
            r6.setActionUrl(r0)     // Catch: java.lang.Exception -> L17e
        Lfa:
            r0 = r9
            gk.y r0 = (gk.y) r0     // Catch: java.lang.Exception -> L17e
            java.lang.String r1 = "style"
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Exception -> L17e
            gk.l r0 = (gk.l) r0     // Catch: java.lang.Exception -> L17e
            if (r0 == 0) goto L11e
            gk.B r0 = gk.m.l(r0)     // Catch: java.lang.Exception -> L17e
            boolean r1 = r0 instanceof gk.w     // Catch: java.lang.Exception -> L17e
            if (r1 == 0) goto L111
            r0 = r5
            goto L115
        L111:
            java.lang.String r0 = r0.d()     // Catch: java.lang.Exception -> L17e
        L115:
            if (r0 == 0) goto L11e
            com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle r0 = com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle.getEnum(r0)     // Catch: java.lang.Exception -> L17e
            r6.setDisplayStyle(r0)     // Catch: java.lang.Exception -> L17e
        L11e:
            r0 = r9
            gk.y r0 = (gk.y) r0     // Catch: java.lang.Exception -> L17e
            java.lang.String r1 = "type"
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Exception -> L17e
            gk.l r0 = (gk.l) r0     // Catch: java.lang.Exception -> L17e
            if (r0 == 0) goto L13e
            gk.B r0 = gk.m.l(r0)     // Catch: java.lang.Exception -> L17e
            boolean r1 = r0 instanceof gk.w     // Catch: java.lang.Exception -> L17e
            if (r1 == 0) goto L135
            r0 = r5
            goto L139
        L135:
            java.lang.String r0 = r0.d()     // Catch: java.lang.Exception -> L17e
        L139:
            if (r0 == 0) goto L13e
            r6.setType(r0)     // Catch: java.lang.Exception -> L17e
        L13e:
            r0 = r9
            gk.y r0 = (gk.y) r0     // Catch: java.lang.Exception -> L17e
            java.lang.String r1 = "text"
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Exception -> L17e
            gk.l r0 = (gk.l) r0     // Catch: java.lang.Exception -> L17e
            if (r0 == 0) goto L15e
            gk.B r0 = gk.m.l(r0)     // Catch: java.lang.Exception -> L17e
            boolean r1 = r0 instanceof gk.w     // Catch: java.lang.Exception -> L17e
            if (r1 == 0) goto L155
            r0 = r5
            goto L159
        L155:
            java.lang.String r0 = r0.d()     // Catch: java.lang.Exception -> L17e
        L159:
            if (r0 == 0) goto L15e
            r6.setText(r0)     // Catch: java.lang.Exception -> L17e
        L15e:
            gk.y r9 = (gk.y) r9     // Catch: java.lang.Exception -> L17e
            java.lang.String r0 = "compactText"
            java.lang.Object r9 = r9.get(r0)     // Catch: java.lang.Exception -> L17e
            gk.l r9 = (gk.l) r9     // Catch: java.lang.Exception -> L17e
            if (r9 == 0) goto L17d
            gk.B r9 = gk.m.l(r9)     // Catch: java.lang.Exception -> L17e
            boolean r0 = r9 instanceof gk.w     // Catch: java.lang.Exception -> L17e
            if (r0 == 0) goto L174
            r9 = r5
            goto L178
        L174:
            java.lang.String r9 = r9.d()     // Catch: java.lang.Exception -> L17e
        L178:
            if (r9 == 0) goto L17d
            r6.setCompactText(r9)     // Catch: java.lang.Exception -> L17e
        L17d:
            return r6
        L17e:
            return r5
    }

    public static final java.lang.String s(java.lang.Throwable r6) {
            java.lang.String r0 = "exception"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = r6.getMessage()
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "message"
            r1.<init>(r2, r0)
            java.lang.Class r0 = r6.getClass()
            java.lang.String r0 = r0.getName()
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "className"
            r2.<init>(r3, r0)
            java.lang.StackTraceElement[] r6 = r6.getStackTrace()
            java.lang.String r0 = "getStackTrace(...)"
            kotlin.jvm.internal.l.f(r6, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            int r3 = r6.length
            r0.<init>(r3)
            int r3 = r6.length
            r4 = 0
        L30:
            if (r4 >= r3) goto L3e
            r5 = r6[r4]
            java.lang.String r5 = r5.toString()
            r0.add(r5)
            int r4 = r4 + 1
            goto L30
        L3e:
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r3 = "stackTrace"
            r6.<init>(r3, r0)
            kotlin.Pair[] r6 = new kotlin.Pair[]{r1, r2, r6}
            java.util.Map r6 = p042bi.H.s(r6)
            java.lang.String r6 = l(r6)
            return r6
    }

    public static final java.lang.String t(com.apple.android.music.playback.model.MediaPlayerException r13) {
            java.lang.String r0 = r13.getMessage()
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r7 = "message"
            r1.<init>(r7, r0)
            java.lang.Class<com.apple.android.music.playback.model.MediaPlayerException> r0 = com.apple.android.music.playback.model.MediaPlayerException.class
            java.lang.String r0 = r0.getName()
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r8 = "className"
            r2.<init>(r8, r0)
            java.lang.StackTraceElement[] r0 = r13.getStackTrace()
            java.lang.String r9 = "getStackTrace(...)"
            kotlin.jvm.internal.l.f(r0, r9)
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r0.length
            r3.<init>(r4)
            int r4 = r0.length
            r10 = 0
            r5 = r10
        L2a:
            if (r5 >= r4) goto L38
            r6 = r0[r5]
            java.lang.String r6 = r6.toString()
            r3.add(r6)
            int r5 = r5 + 1
            goto L2a
        L38:
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r11 = "stackTrace"
            r0.<init>(r11, r3)
            int r3 = r13.getType()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "type"
            r4.<init>(r5, r3)
            boolean r3 = r13.getCanSuppressSequential()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "canSuppressSequential"
            r5.<init>(r6, r3)
            java.util.Map r3 = r13.getExtraParams()
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r12 = "extraParams"
            r6.<init>(r12, r3)
            r3 = r0
            kotlin.Pair[] r0 = new kotlin.Pair[]{r1, r2, r3, r4, r5, r6}
            java.util.LinkedHashMap r0 = p042bi.H.t(r0)
            java.lang.Throwable r13 = r13.getCause()
            if (r13 == 0) goto Lbb
            java.lang.String r1 = r13.getMessage()
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r7, r1)
            java.lang.Class r1 = r13.getClass()
            java.lang.String r1 = r1.getName()
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r8, r1)
            java.lang.StackTraceElement[] r13 = r13.getStackTrace()
            kotlin.jvm.internal.l.f(r13, r9)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r4 = r13.length
            r1.<init>(r4)
            int r4 = r13.length
        L9b:
            if (r10 >= r4) goto La9
            r5 = r13[r10]
            java.lang.String r5 = r5.toString()
            r1.add(r5)
            int r10 = r10 + 1
            goto L9b
        La9:
            kotlin.Pair r13 = new kotlin.Pair
            r13.<init>(r11, r1)
            kotlin.Pair[] r13 = new kotlin.Pair[]{r2, r3, r13}
            java.util.Map r13 = p042bi.H.s(r13)
            java.lang.String r1 = "cause"
            r0.put(r1, r13)
        Lbb:
            java.lang.String r13 = l(r0)
            return r13
    }

    public static void u(java.lang.Object r1, java.lang.String r2, java.io.Serializable r3) {
            java.lang.Class r0 = r1.getClass()     // Catch: java.lang.Exception -> L1a
        L4:
            if (r0 == 0) goto L10
            java.lang.reflect.Field r2 = r0.getDeclaredField(r2)     // Catch: java.lang.NoSuchFieldException -> Lb java.lang.Exception -> L1a
            goto L11
        Lb:
            java.lang.Class r0 = r0.getSuperclass()     // Catch: java.lang.Exception -> L1a
            goto L4
        L10:
            r2 = 0
        L11:
            if (r2 == 0) goto L1a
            r0 = 1
            r2.setAccessible(r0)     // Catch: java.lang.Exception -> L1a
            r2.set(r1, r3)     // Catch: java.lang.Exception -> L1a
        L1a:
            return
    }

    public static final java.lang.String v(java.lang.Object r4) {
            boolean r0 = r4 instanceof com.apple.android.music.commerce.jsinterface.ITunes.CarrierWrapper
            gk.r r1 = com.apple.android.music.utils.B0.f51059a
            if (r0 == 0) goto L19
            ik.c r0 = r1.f58901b
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.commerce.jsinterface.ITunes$CarrierWrapper> r3 = com.apple.android.music.commerce.jsinterface.ITunes.CarrierWrapper.class
            vi.d r2 = r2.b(r3)
            bk.c r0 = Eg.b.d(r0, r2)
            java.lang.String r4 = r1.d(r0, r4)
            return r4
        L19:
            boolean r0 = r4 instanceof com.apple.android.music.model.AcknowledgementRequest
            if (r0 == 0) goto L2b
            r1.getClass()
            com.apple.android.music.model.AcknowledgementRequest$Companion r0 = com.apple.android.music.model.AcknowledgementRequest.Companion
            bk.c r0 = r0.serializer()
            java.lang.String r4 = r1.d(r0, r4)
            return r4
        L2b:
            boolean r0 = r4 instanceof com.apple.android.music.utils.StoreLoc
            if (r0 == 0) goto L3d
            r1.getClass()
            com.apple.android.music.utils.StoreLoc$b r0 = com.apple.android.music.utils.StoreLoc.Companion
            bk.c r0 = r0.serializer()
            java.lang.String r4 = r1.d(r0, r4)
            return r4
        L3d:
            boolean r0 = r4 instanceof com.apple.android.music.model.CoverArtworkRecipe
            if (r0 == 0) goto L4f
            r1.getClass()
            com.apple.android.music.model.CoverArtworkRecipe$Companion r0 = com.apple.android.music.model.CoverArtworkRecipe.Companion
            bk.c r0 = r0.serializer()
            java.lang.String r4 = r1.d(r0, r4)
            return r4
        L4f:
            boolean r0 = r4 instanceof com.apple.android.music.model.SocialProfileAdditionalSettings
            if (r0 == 0) goto L61
            r1.getClass()
            com.apple.android.music.model.SocialProfileAdditionalSettings$Companion r0 = com.apple.android.music.model.SocialProfileAdditionalSettings.Companion
            bk.c r0 = r0.serializer()
            java.lang.String r4 = r1.d(r0, r4)
            return r4
        L61:
            boolean r0 = r4 instanceof com.apple.android.music.model.AccountDataResponse
            if (r0 == 0) goto L73
            r1.getClass()
            com.apple.android.music.model.AccountDataResponse$Companion r0 = com.apple.android.music.model.AccountDataResponse.Companion
            bk.c r0 = r0.serializer()
            java.lang.String r4 = r1.d(r0, r4)
            return r4
        L73:
            boolean r0 = r4 instanceof com.apple.android.music.storeapi.model.responses.icloud.ChildAccount
            if (r0 == 0) goto L85
            r1.getClass()
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount$Companion r0 = com.apple.android.music.storeapi.model.responses.icloud.ChildAccount.Companion
            bk.c r0 = r0.serializer()
            java.lang.String r4 = r1.d(r0, r4)
            return r4
        L85:
            boolean r0 = r4 instanceof com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest
            if (r0 == 0) goto L97
            r1.getClass()
            com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest$Companion r0 = com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest.Companion
            bk.c r0 = r0.serializer()
            java.lang.String r4 = r1.d(r0, r4)
            return r4
        L97:
            boolean r0 = r4 instanceof com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember
            if (r0 == 0) goto La9
            r1.getClass()
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember$Companion r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember.Companion
            bk.c r0 = r0.serializer()
            java.lang.String r4 = r1.d(r0, r4)
            return r4
        La9:
            boolean r0 = r4 instanceof p437va.c
            if (r0 == 0) goto Lbb
            r1.getClass()
            va.c$b r0 = p437va.c.Companion
            bk.c r0 = r0.serializer()
            java.lang.String r4 = r1.d(r0, r4)
            return r4
        Lbb:
            boolean r0 = r4 instanceof com.apple.android.music.model.notifications.Payload
            gk.r r1 = com.apple.android.music.utils.B0.f51061c
            if (r0 == 0) goto Ld3
            bk.f r0 = new bk.f
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.model.notifications.Payload> r3 = com.apple.android.music.model.notifications.Payload.class
            vi.d r2 = r2.b(r3)
            r0.<init>(r2)
            java.lang.String r4 = r1.d(r0, r4)
            return r4
        Ld3:
            boolean r0 = r4 instanceof com.apple.android.music.pushnotifications.PendingDialog
            if (r0 == 0) goto Le5
            r1.getClass()
            com.apple.android.music.pushnotifications.PendingDialog$Companion r0 = com.apple.android.music.pushnotifications.PendingDialog.Companion
            bk.c r0 = r0.serializer()
            java.lang.String r4 = r1.d(r0, r4)
            return r4
        Le5:
            bk.i r0 = new bk.i
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getSimpleName()
            java.lang.String r1 = "Serializer not found for class '"
            java.lang.String r2 = "'."
            java.lang.String r4 = F9.j.c(r1, r4, r2)
            r0.<init>(r4)
            throw r0
    }
}
