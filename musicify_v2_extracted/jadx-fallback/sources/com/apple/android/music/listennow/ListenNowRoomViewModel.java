package com.apple.android.music.listennow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 !2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\tR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R)\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b0\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\n0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/apple/android/music/listennow/ListenNowRoomViewModel;", "Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "onCleared", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "getLiveResult", "()Landroidx/lifecycle/H;", "load", "notifyRecommendationRelationshipsUpdated", "", "requestForceRefresh", "Ljava/lang/Boolean;", "getRequestForceRefresh", "()Ljava/lang/Boolean;", "setRequestForceRefresh", "(Ljava/lang/Boolean;)V", "Landroidx/lifecycle/MediatorLiveData;", "mSeeAllRecommendationResult$delegate", "Lai/k;", "getMSeeAllRecommendationResult", "()Landroidx/lifecycle/MediatorLiveData;", "mSeeAllRecommendationResult", "", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "mSeeAllRecommendationsSources", "Ljava/util/Set;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListenNowRoomViewModel extends com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel<com.apple.android.music.mediaapi.models.Recommendation> {
    public static final int $stable = 8;
    public static final com.apple.android.music.listennow.ListenNowRoomViewModel.a Companion = null;
    private static final java.lang.String TAG = "ListenNowRoomViewModel";
    private final p020ai.k mSeeAllRecommendationResult$delegate;
    private final java.util.Set<androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse>> mSeeAllRecommendationsSources;
    private java.lang.Boolean requestForceRefresh;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.listennow.ListenNowRoomViewModel$a r0 = new com.apple.android.music.listennow.ListenNowRoomViewModel$a
            r0.<init>()
            com.apple.android.music.listennow.ListenNowRoomViewModel.Companion = r0
            return
    }

    public ListenNowRoomViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            F7.a r2 = new F7.a
            r0 = 2
            r2.<init>(r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.mSeeAllRecommendationResult$delegate = r2
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            r1.mSeeAllRecommendationsSources = r2
            return
    }

    public static /* synthetic */ androidx.lifecycle.MediatorLiveData b() {
            androidx.lifecycle.MediatorLiveData r0 = mSeeAllRecommendationResult_delegate$lambda$0()
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(com.apple.android.music.listennow.ListenNowRoomViewModel r0, androidx.lifecycle.H r1, com.apple.android.music.mediaapi.repository.MediaApiResponse r2) {
            kotlin.Unit r0 = load$lambda$6(r0, r1, r2)
            return r0
    }

    private final androidx.lifecycle.MediatorLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.Recommendation>> getMSeeAllRecommendationResult() {
            r0 = this;
            ai.k r0 = r0.mSeeAllRecommendationResult$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MediatorLiveData r0 = (androidx.lifecycle.MediatorLiveData) r0
            return r0
    }

    private static final kotlin.Unit load$lambda$6(com.apple.android.music.listennow.ListenNowRoomViewModel r6, androidx.lifecycle.H r7, com.apple.android.music.mediaapi.repository.MediaApiResponse r8) {
            r0 = 0
            if (r8 == 0) goto L10
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r8.getData()
            if (r1 == 0) goto L10
            java.lang.Object r1 = p042bi.n.S(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            goto L11
        L10:
            r1 = r0
        L11:
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.models.Recommendation
            if (r2 == 0) goto L18
            com.apple.android.music.mediaapi.models.Recommendation r1 = (com.apple.android.music.mediaapi.models.Recommendation) r1
            goto L19
        L18:
            r1 = r0
        L19:
            if (r1 == 0) goto L2b
            androidx.lifecycle.MediatorLiveData r2 = r6.getMSeeAllRecommendationResult()
            com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r4 = com.apple.android.music.common.U0.SUCCESS
            r3.<init>(r4, r1, r0)
            r2.postValue(r3)
            goto Lc0
        L2b:
            java.lang.Exception r1 = new java.lang.Exception
            if (r8 == 0) goto L34
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r8.getData()
            goto L35
        L34:
            r2 = r0
        L35:
            if (r8 == 0) goto L44
            com.apple.android.music.mediaapi.models.Error[] r3 = r8.getErrors()
            if (r3 == 0) goto L44
            java.lang.Object r3 = p042bi.n.S(r3)
            com.apple.android.music.mediaapi.models.Error r3 = (com.apple.android.music.mediaapi.models.Error) r3
            goto L45
        L44:
            r3 = r0
        L45:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Unable to find a single Recommendation in the response: "
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = "   Error: "
            r4.append(r2)
            r4.append(r3)
            java.lang.String r2 = r4.toString()
            r1.<init>(r2)
            r1.getMessage()
            if (r8 == 0) goto La9
            com.apple.android.music.mediaapi.models.Error[] r2 = r8.getErrors()
            if (r2 == 0) goto La9
            java.lang.Object r2 = p042bi.n.S(r2)
            com.apple.android.music.mediaapi.models.Error r2 = (com.apple.android.music.mediaapi.models.Error) r2
            if (r2 == 0) goto La9
            java.lang.Integer r2 = r2.getStatus()
            if (r2 != 0) goto L78
            goto L80
        L78:
            int r3 = r2.intValue()
            r4 = 500(0x1f4, float:7.0E-43)
            if (r3 == r4) goto L9a
        L80:
            if (r2 != 0) goto L83
            goto L8b
        L83:
            int r3 = r2.intValue()
            r4 = 408(0x198, float:5.72E-43)
            if (r3 == r4) goto L9a
        L8b:
            if (r2 != 0) goto L8e
            goto L97
        L8e:
            int r2 = r2.intValue()
            r3 = 504(0x1f8, float:7.06E-43)
            if (r2 != r3) goto L97
            goto L9a
        L97:
            com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.FAIL
            goto L9c
        L9a:
            com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.FAIL_RETRY_SUGGESTED
        L9c:
            androidx.lifecycle.MediatorLiveData r3 = r6.getMSeeAllRecommendationResult()
            com.apple.android.music.common.T0 r4 = new com.apple.android.music.common.T0
            r4.<init>(r2, r0, r1)
            r3.postValue(r4)
            goto Lc0
        La9:
            androidx.lifecycle.MediatorLiveData r2 = r6.getMSeeAllRecommendationResult()
            com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
            boolean r4 = r6.canLoadContent()
            if (r4 == 0) goto Lb8
            com.apple.android.music.common.U0 r4 = com.apple.android.music.common.U0.FAIL
            goto Lba
        Lb8:
            com.apple.android.music.common.U0 r4 = com.apple.android.music.common.U0.NETWORK_FAIL
        Lba:
            r3.<init>(r4, r0, r1)
            r2.postValue(r3)
        Lc0:
            if (r8 == 0) goto Ld5
            boolean r8 = r8.isCommandCompleted()
            r0 = 1
            if (r8 != r0) goto Ld5
            androidx.lifecycle.MediatorLiveData r8 = r6.getMSeeAllRecommendationResult()
            r8.removeSource(r7)
            java.util.Set<androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse>> r6 = r6.mSeeAllRecommendationsSources
            r6.remove(r7)
        Ld5:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    private static final androidx.lifecycle.MediatorLiveData mSeeAllRecommendationResult_delegate$lambda$0() {
            androidx.lifecycle.MediatorLiveData r0 = new androidx.lifecycle.MediatorLiveData
            r0.<init>()
            return r0
    }

    @Override // com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.Recommendation>> getLiveResult() {
            r0 = this;
            androidx.lifecycle.MediatorLiveData r0 = r0.getMSeeAllRecommendationResult()
            return r0
    }

    public final java.lang.Boolean getRequestForceRefresh() {
            r0 = this;
            java.lang.Boolean r0 = r0.requestForceRefresh
            return r0
    }

    @Override // com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.Recommendation>> load() {
            r32 = this;
            r0 = r32
            r1 = 2
            java.lang.String r2 = r0.getRecommendationId()
            if (r2 == 0) goto L1ab
            com.apple.android.music.mediaapi.models.Recommendation r2 = new com.apple.android.music.mediaapi.models.Recommendation
            java.lang.String r3 = r0.getRecommendationId()
            java.lang.String r4 = "see-all"
            r2.<init>(r3, r4)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r3 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r3.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = r3.forEntity(r2)
            r3 = 1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            java.util.Set r4 = G.b.m(r4)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = r2.withSources(r4)
            r4 = 8
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.util.Set r4 = G.b.m(r4)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r2 = r2.withMergeStrategy(r4)
            ai.t r4 = com.apple.android.music.listennow.RecommendationHelper.f45194c
            com.apple.android.music.listennow.RecommendationHelper r4 = com.apple.android.music.listennow.RecommendationHelper.b.a()
            r4.getClass()
            ja.r r4 = p202ja.r.f60901a
            Xj.c r4 = Nj.Y.f13596a
            Xj.b r4 = Xj.b.f26480b
            ja.u r5 = new ja.u
            r6 = 0
            r5.<init>(r1, r6)
            java.lang.Object r4 = Nj.C1699g.d(r4, r5)
            j8.B r4 = (p200j8.B) r4
            java.lang.String r4 = p200j8.J.f(r4)
            lb.b r5 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r5 = r5.d()
            java.lang.String r5 = r5.storeFrontLanguageOrDefault()
            java.util.Calendar r6 = java.util.Calendar.getInstance()
            java.util.TimeZone r6 = r6.getTimeZone()
            int r6 = r6.getRawOffset()
            long r6 = (long) r6
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.HOURS
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r6 = r8.convert(r6, r9)
            r8 = 0
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 < 0) goto L85
            java.lang.String r8 = "+"
            java.lang.String r6 = C3.J.b(r6, r8)
            goto L89
        L85:
            java.lang.String r6 = java.lang.String.valueOf(r6)
        L89:
            java.lang.String r7 = "MusicCoverShelf"
            java.lang.String r8 = "MusicCircleCoverGrid"
            java.lang.String r9 = "MusicCoverGrid"
            java.lang.String[] r10 = new java.lang.String[]{r9, r7, r8}
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "name"
            java.lang.String r9 = "listen-now"
            r7.<init>(r8, r9)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r9 = "l"
            r8.<init>(r9, r5)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r9 = "platform"
            java.lang.String r11 = "android"
            r5.<init>(r9, r11)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r11 = "timezone"
            r9.<init>(r11, r6)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r11 = "relate[editorial-items]"
            java.lang.String r12 = "contents"
            r6.<init>(r11, r12)
            kotlin.Pair r11 = new kotlin.Pair
            java.lang.String r13 = "include[personal-recommendation]"
            r11.<init>(r13, r12)
            kotlin.Pair r12 = new kotlin.Pair
            java.lang.String r13 = "with"
            java.lang.String r14 = "library,friendsMix,social"
            r12.<init>(r13, r14)
            kotlin.Pair r13 = new kotlin.Pair
            java.lang.String r14 = "extend"
            java.lang.String r15 = "editorialCard,editorialVideo"
            r13.<init>(r14, r15)
            kotlin.Pair r14 = new kotlin.Pair
            java.lang.String r15 = "omit[resource]"
            java.lang.String r1 = "autos"
            r14.<init>(r15, r1)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r15 = "sparse"
            java.lang.String r3 = "library-playlists,library-albums"
            r1.<init>(r15, r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r15 = "relate[albums]"
            r17 = r12
            java.lang.String r12 = "artists"
            r3.<init>(r15, r12)
            kotlin.Pair r15 = new kotlin.Pair
            r20 = r1
            java.lang.String r1 = "relate[playlists]"
            r21 = r3
            java.lang.String r3 = "curator"
            r15.<init>(r1, r3)
            r18 = r13
            r13 = 0
            r19 = r14
            r14 = 0
            r16 = r11
            java.lang.String r11 = ","
            r1 = r12
            r12 = 0
            r22 = r15
            r15 = 62
            java.lang.String r3 = p042bi.n.b0(r10, r11, r12, r13, r14, r15)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r11 = "displayFilter[kind]"
            r10.<init>(r11, r3)
            java.lang.String r3 = "venues"
            java.lang.String[] r1 = new java.lang.String[]{r1, r3}
            java.util.List r1 = p042bi.o.t(r1)
            r26 = r1
            java.lang.Iterable r26 = (java.lang.Iterable) r26
            r29 = 0
            r30 = 0
            java.lang.String r27 = ","
            r28 = 0
            r31 = 62
            java.lang.String r1 = p042bi.v.j0(r26, r27, r28, r29, r30, r31)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r11 = "include[concerts]"
            r3.<init>(r11, r1)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r11 = "extend[concerts]"
            java.lang.String r12 = "tickets,eventDataProviders"
            r1.<init>(r11, r12)
            r25 = r1
            r24 = r3
            r13 = r5
            r15 = r6
            r11 = r7
            r12 = r8
            r14 = r9
            r23 = r10
            kotlin.Pair[] r1 = new kotlin.Pair[]{r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25}
            java.util.HashMap r1 = p042bi.H.r(r1)
            if (r4 == 0) goto L160
            java.lang.String r3 = "geoHashLocation"
            r1.put(r3, r4)
        L160:
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r2.withUrlQueryParams(r1)
            r2 = 1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r1.withSeeAll(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r1.shouldEmitExpiredResponse(r2)
            r2 = 0
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r1.ignoreCache(r2)
            java.lang.Boolean r2 = r0.requestForceRefresh
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = r1.forceRefresh(r2)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = r1.build()
            r0.getRecommendationId()
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r2 = r2.getInstance()
            androidx.lifecycle.H r1 = r2.queryEntity(r1)
            java.util.Set<androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse>> r2 = r0.mSeeAllRecommendationsSources
            r2.add(r1)
            androidx.lifecycle.MediatorLiveData r2 = r0.getMSeeAllRecommendationResult()
            I.y0 r3 = new I.y0
            r4 = 2
            r3.<init>(r0, r4, r1)
            com.apple.android.music.listennow.ListenNowRoomViewModel$sam$androidx_lifecycle_Observer$0 r4 = new com.apple.android.music.listennow.ListenNowRoomViewModel$sam$androidx_lifecycle_Observer$0
            r4.<init>(r3)
            r2.addSource(r1, r4)
            androidx.lifecycle.MediatorLiveData r0 = r0.getMSeeAllRecommendationResult()
            return r0
        L1ab:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "recommendationId MUST be set to a non-null value first before attempting to load the result!"
            r0.<init>(r1)
            throw r0
    }

    public final void notifyRecommendationRelationshipsUpdated() {
            r1 = this;
            androidx.lifecycle.MediatorLiveData r0 = r1.getMSeeAllRecommendationResult()
            androidx.lifecycle.MediatorLiveData r1 = r1.getMSeeAllRecommendationResult()
            java.lang.Object r1 = r1.getValue()
            r0.postValue(r1)
            return
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r3 = this;
            super.onCleared()
            java.util.Set<androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse>> r0 = r3.mSeeAllRecommendationsSources
            java.util.Iterator r0 = r0.iterator()
        L9:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L20
            androidx.lifecycle.MediatorLiveData r1 = r3.getMSeeAllRecommendationResult()
            java.lang.Object r2 = r0.next()
            androidx.lifecycle.H r2 = (androidx.lifecycle.H) r2
            r1.removeSource(r2)
            r0.remove()
            goto L9
        L20:
            return
    }

    public final void setRequestForceRefresh(java.lang.Boolean r1) {
            r0 = this;
            r0.requestForceRefresh = r1
            return
    }
}
