package com.apple.android.music.listennow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RecommendationHelper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p020ai.t f45194c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f45195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p020ai.t f45196b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.RecommendationHelper f45197a;

        public a(com.apple.android.music.listennow.RecommendationHelper r1) {
                r0 = this;
                r0.<init>()
                r0.f45197a = r1
                return
        }

        public final void onEventMainThread(com.apple.android.music.events.RecentlyPlayedUpdateEvent r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.listennow.RecommendationHelper r1 = r1.f45197a
                java.lang.String r2 = r1.f45195a
                if (r2 == 0) goto Le
                r1.c(r2)
            Le:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static com.apple.android.music.listennow.RecommendationHelper a() {
                ai.t r0 = com.apple.android.music.listennow.RecommendationHelper.f45194c
                java.lang.Object r0 = r0.getValue()
                com.apple.android.music.listennow.RecommendationHelper r0 = (com.apple.android.music.listennow.RecommendationHelper) r0
                return r0
        }
    }

    static {
            K.h1 r0 = new K.h1
            r1 = 1
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            com.apple.android.music.listennow.RecommendationHelper.f45194c = r0
            return
    }

    public RecommendationHelper() {
            r2 = this;
            r2.<init>()
            O4.C r0 = new O4.C
            r1 = 2
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f45196b = r0
            lh.b r0 = p248lh.b.b()
            com.apple.android.music.listennow.RecommendationHelper$a r1 = new com.apple.android.music.listennow.RecommendationHelper$a
            r1.<init>(r2)
            r2 = 0
            r0.j(r2, r1, r2)
            return
    }

    public final androidx.lifecycle.MediatorLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.Recommendation>> a() {
            r0 = this;
            ai.t r0 = r0.f45196b
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MediatorLiveData r0 = (androidx.lifecycle.MediatorLiveData) r0
            return r0
    }

    public final java.io.Serializable b(p150gi.c r30) {
            r29 = this;
            r0 = r29
            r1 = r30
            boolean r2 = r1 instanceof com.apple.android.music.listennow.X
            if (r2 == 0) goto L17
            r2 = r1
            com.apple.android.music.listennow.X r2 = (com.apple.android.music.listennow.X) r2
            int r3 = r2.f45213d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f45213d = r3
            goto L1c
        L17:
            com.apple.android.music.listennow.X r2 = new com.apple.android.music.listennow.X
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.f45211b
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f45213d
            r5 = 1
            if (r4 == 0) goto L35
            if (r4 != r5) goto L2d
            com.apple.android.music.listennow.RecommendationHelper r0 = r2.f45210a
            p020ai.r.b(r1)
            goto L43
        L2d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L35:
            p020ai.r.b(r1)
            r2.f45210a = r0
            r2.f45213d = r5
            java.lang.Object r1 = p202ja.r.a(r2)
            if (r1 != r3) goto L43
            return r3
        L43:
            j8.B r1 = (p200j8.B) r1
            java.lang.String r1 = p200j8.J.f(r1)
            r0.getClass()
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r0.d()
            java.lang.String r0 = r0.storeFrontLanguageOrDefault()
            java.util.Calendar r2 = java.util.Calendar.getInstance()
            java.util.TimeZone r2 = r2.getTimeZone()
            int r2 = r2.getRawOffset()
            long r2 = (long) r2
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.HOURS
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r2 = r4.convert(r2, r5)
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 < 0) goto L7a
            java.lang.String r4 = "+"
            java.lang.String r2 = C3.J.b(r2, r4)
            goto L7e
        L7a:
            java.lang.String r2 = java.lang.String.valueOf(r2)
        L7e:
            java.lang.String r8 = "MusicCircleCoverShelf"
            java.lang.String r9 = "MusicConcertsEmptyShelf"
            java.lang.String r3 = "MusicNotesHeroShelf"
            java.lang.String r4 = "MusicSuperHeroShelf"
            java.lang.String r5 = "MusicCoverShelf"
            java.lang.String r6 = "MusicUpsellShelf"
            java.lang.String r7 = "MusicSocialCardShelf"
            java.lang.String[] r10 = new java.lang.String[]{r3, r4, r5, r6, r7, r8, r9}
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "name"
            java.lang.String r5 = "listen-now"
            r3.<init>(r4, r5)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "l"
            r4.<init>(r5, r0)
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r5 = "platform"
            java.lang.String r6 = "android"
            r0.<init>(r5, r6)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "timezone"
            r5.<init>(r6, r2)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r6 = "relate[editorial-items]"
            java.lang.String r7 = "contents"
            r2.<init>(r6, r7)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r7 = "with"
            java.lang.String r8 = "library,friendsMix,social,generativePlaylist"
            r6.<init>(r7, r8)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "extend"
            java.lang.String r9 = "editorialCard,editorialVideo,editorialArtwork"
            r7.<init>(r8, r9)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r9 = "extend[playlists]"
            java.lang.String r11 = "artistNames"
            r8.<init>(r9, r11)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r11 = "sparse"
            java.lang.String r12 = "library-playlists,library-albums"
            r9.<init>(r11, r12)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r12 = "omit[resource]"
            java.lang.String r13 = "autos"
            r11.<init>(r12, r13)
            r13 = 0
            r15 = 62
            r20 = r11
            java.lang.String r11 = ","
            r12 = 0
            r14 = 0
            java.lang.String r10 = p042bi.n.b0(r10, r11, r12, r13, r14, r15)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r12 = "displayFilter[kind]"
            r11.<init>(r12, r10)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r12 = "relate[albums]"
            java.lang.String r13 = "artists"
            r10.<init>(r12, r13)
            kotlin.Pair r12 = new kotlin.Pair
            java.lang.String r13 = "relate[playlists]"
            java.lang.String r14 = "curator"
            r12.<init>(r13, r14)
            kotlin.Pair r13 = new kotlin.Pair
            java.lang.String r14 = "displayFilter[card]"
            java.lang.String r15 = "musicSuperHero"
            r13.<init>(r14, r15)
            kotlin.Pair r14 = new kotlin.Pair
            java.lang.String r15 = "include[personal-recommendation]"
            r29 = r0
            java.lang.String r0 = "primary-content"
            r14.<init>(r15, r0)
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r15 = "extend[personal-recommendation]"
            r30 = r2
            java.lang.String r2 = "canonicalKind"
            r0.<init>(r15, r2)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r15 = "include[concerts]"
            r26 = r0
            java.lang.String r0 = "venues,artists"
            r2.<init>(r15, r0)
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r15 = "extend[concerts]"
            r27 = r2
            java.lang.String r2 = "tickets,eventDataProviders"
            r0.<init>(r15, r2)
            r15 = r30
            r28 = r0
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r9
            r22 = r10
            r21 = r11
            r23 = r12
            r24 = r13
            r25 = r14
            r13 = r29
            r11 = r3
            r12 = r4
            r14 = r5
            kotlin.Pair[] r0 = new kotlin.Pair[]{r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28}
            java.util.HashMap r0 = p042bi.H.r(r0)
            if (r1 == 0) goto L16b
            java.lang.String r2 = "geoHashLocation"
            r0.put(r2, r1)
        L16b:
            return r0
    }

    public final void c(java.lang.String r23) {
            r22 = this;
            r0 = r23
            java.lang.String r1 = "recommendationId"
            kotlin.jvm.internal.l.g(r0, r1)
            com.apple.android.music.mediaapi.models.Recommendation r1 = new com.apple.android.music.mediaapi.models.Recommendation
            java.lang.String r2 = "listen-now"
            r1.<init>(r0, r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r0.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r0.forEntity(r1)
            r1 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            java.util.Set r3 = G.b.m(r3)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r0.withSources(r3)
            lb.b r3 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r3 = r3.d()
            java.lang.String r3 = r3.storeFrontLanguageOrDefault()
            java.util.Calendar r4 = java.util.Calendar.getInstance()
            java.util.TimeZone r4 = r4.getTimeZone()
            int r4 = r4.getRawOffset()
            long r4 = (long) r4
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.HOURS
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r4 = r6.convert(r4, r7)
            r6 = 0
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 < 0) goto L52
            java.lang.String r6 = "+"
            java.lang.String r4 = C3.J.b(r4, r6)
            goto L56
        L52:
            java.lang.String r4 = java.lang.String.valueOf(r4)
        L56:
            java.lang.String r5 = "MusicCoverShelf"
            java.lang.String r6 = "MusicSocialCardShelf"
            java.lang.String r7 = "MusicConcertsEmptyShelf"
            java.lang.String[] r8 = new java.lang.String[]{r5, r6, r7}
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "name"
            r5.<init>(r6, r2)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r6 = "l"
            r2.<init>(r6, r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r6 = "platform"
            java.lang.String r7 = "android"
            r3.<init>(r6, r7)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r7 = "timezone"
            r6.<init>(r7, r4)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r7 = "relate[editorial-items]"
            java.lang.String r9 = "contents"
            r4.<init>(r7, r9)
            kotlin.Pair r14 = new kotlin.Pair
            java.lang.String r7 = "with"
            java.lang.String r9 = "library,friendsMix,social"
            r14.<init>(r7, r9)
            kotlin.Pair r15 = new kotlin.Pair
            java.lang.String r7 = "extend"
            java.lang.String r9 = "editorialCard,editorialVideo"
            r15.<init>(r7, r9)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r9 = "sparse"
            java.lang.String r10 = "library-playlists,library-albums"
            r7.<init>(r9, r10)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r10 = "omit[resource]"
            java.lang.String r11 = "autos"
            r9.<init>(r10, r11)
            r11 = 0
            r13 = 62
            r17 = r9
            java.lang.String r9 = ","
            r10 = 0
            r12 = 0
            java.lang.String r8 = p042bi.n.b0(r8, r9, r10, r11, r12, r13)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r10 = "displayFilter[kind]"
            r9.<init>(r10, r8)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r10 = "relate[albums]"
            java.lang.String r11 = "artists"
            r8.<init>(r10, r11)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r11 = "relate[playlists]"
            java.lang.String r12 = "curator"
            r10.<init>(r11, r12)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r12 = "displayFilter[card]"
            java.lang.String r13 = "musicSuperHero"
            r11.<init>(r12, r13)
            r13 = r4
            r12 = r6
            r16 = r7
            r19 = r8
            r18 = r9
            r20 = r10
            r21 = r11
            r10 = r2
            r11 = r3
            r9 = r5
            kotlin.Pair[] r2 = new kotlin.Pair[]{r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21}
            java.util.Map r2 = p042bi.H.s(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r0.withUrlQueryParams(r2)
            r2 = 0
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r0.shouldEmitExpiredResponse(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r0.ignoreCache(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r0.forceRefresh(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r0 = r0.build()
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r1.getInstance()
            androidx.lifecycle.H r0 = r1.queryEntity(r0)
            androidx.lifecycle.MediatorLiveData r1 = r22.a()
            X.G r2 = new X.G
            r3 = 1
            r4 = r22
            r2.<init>(r4, r3, r0)
            com.apple.android.music.listennow.RecommendationHelper$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.listennow.RecommendationHelper$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r1.addSource(r0, r3)
            return
    }
}
