package com.apple.android.music.listennow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0010\u0011\n\u0002\b\f\b\u0007\u0018\u0000 i2\u00020\u0001:\u0001jB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0\t¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0\t¢\u0006\u0004\b\u0010\u0010\u000eJ!\u0010\u0013\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00110\n0\t¢\u0006\u0004\b\u0013\u0010\u000eJ%\u0010\u0017\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00140\n0\t¢\u0006\u0004\b\u0017\u0010\u000eJ\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001f\u0010\u001eJ'\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0\t2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u00020\u00062\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00150$¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0006¢\u0006\u0004\b.\u0010\bJ\u001a\u00100\u001a\u00020\u00062\b\b\u0002\u0010/\u001a\u00020 H\u0082@¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020 H\u0002¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R-\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n0?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010;\u001a\u0004\bA\u0010BR\"\u0010F\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010E0\t0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR'\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010;\u001a\u0004\bI\u0010\u000eR3\u0010O\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00140\n0K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010;\u001a\u0004\bM\u0010NR/\u0010R\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00110\n0K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010;\u001a\u0004\bQ\u0010NR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020T0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010;R\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010;\u001a\u0004\bX\u0010YR7\u0010`\u001a\"\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020]\u0012\u0006\u0012\u0004\u0018\u00010^0\\\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150_0[8\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u001b\u0010h\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\bd\u0010e*\u0004\bf\u0010g¨\u0006k"}, d2 = {"Lcom/apple/android/music/listennow/ListenNowViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "onCleared", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "getRecommendationsLiveResult", "()Landroidx/lifecycle/H;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "getUserSocialProfileLiveResult", "LR7/a;", "Lcom/apple/android/music/common/w0;", "getUpsellBannerLiveResult", "", "", "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;", "getLiveEventInflectionPointsLiveResult", "id", "invalidateLiveEventInflectionPoints", "(Ljava/lang/String;)V", "Lcom/apple/android/music/listennow/ListenNowEpoxyController;", "epoxyCtrl", "onSaveInstanceState", "(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V", "onRestoreInstanceState", "", "forceEvictCache", "loadRecommendations", "(Z)Landroidx/lifecycle/H;", "", "ids", "lookupInflectionPoints", "(Ljava/util/Collection;)V", "Landroidx/lifecycle/C;", "owner", "refreshForUpsellBanner", "(Landroidx/lifecycle/C;)V", "reload", "(Z)V", "notifyRecommendationsUpdated", "forceRefresh", "loadUserSocialProfile", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "canLoadContent", "()Z", "onSocialOnboardingStatusChanged", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LNj/r0;", "socialJob", "LNj/r0;", "Lw9/a;", "mMediaApi$delegate", "Lai/k;", "getMMediaApi", "()Lw9/a;", "mMediaApi", "Landroidx/lifecycle/MediatorLiveData;", "mRecommendationsResult$delegate", "getMRecommendationsResult", "()Landroidx/lifecycle/MediatorLiveData;", "mRecommendationsResult", "", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "mRecommendationsSources", "Ljava/util/Set;", "mUserProfileResult$delegate", "getMUserProfileResult", "mUserProfileResult", "Landroidx/lifecycle/MutableLiveData;", "mInflectionPtsResult$delegate", "getMInflectionPtsResult", "()Landroidx/lifecycle/MutableLiveData;", "mInflectionPtsResult", "mUpsellBannerResult$delegate", "getMUpsellBannerResult", "mUpsellBannerResult", "Lai/k;", "LAh/a;", "mCompDisposableDelegate", "Landroid/os/Bundle;", "mEpoxyBundle$delegate", "getMEpoxyBundle", "()Landroid/os/Bundle;", "mEpoxyBundle", "", "Lkotlin/Pair;", "", "", "", "localMLArtworkURLCache", "Ljava/util/Map;", "getLocalMLArtworkURLCache", "()Ljava/util/Map;", "getMCompDisposable", "()LAh/a;", "getMCompDisposable$delegate", "(Lcom/apple/android/music/listennow/ListenNowViewModel;)Ljava/lang/Object;", "mCompDisposable", "Companion", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListenNowViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.listennow.ListenNowViewModel.b Companion = null;
    private static final java.lang.String TAG = "ListenNowViewModel";
    private final java.util.Map<kotlin.Pair<java.lang.Integer, java.lang.Long>, java.lang.String[]> localMLArtworkURLCache;
    private final p020ai.k<Ah.a> mCompDisposableDelegate;
    private final p020ai.k mEpoxyBundle$delegate;
    private final p020ai.k mInflectionPtsResult$delegate;
    private final p020ai.k mMediaApi$delegate;
    private final p020ai.k mRecommendationsResult$delegate;
    private final java.util.Set<androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse>> mRecommendationsSources;
    private final p020ai.k mUpsellBannerResult$delegate;
    private final p020ai.k mUserProfileResult$delegate;
    private Nj.InterfaceC1721r0 socialJob;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel$1", f = "ListenNowViewModel.kt", l = {113}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowViewModel f45141b;

        /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel$1$2", f = "ListenNowViewModel.kt", l = {114}, m = "invokeSuspend")
        public static final class C0535a extends p150gi.i implements p308oi.p<P9.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f45142a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.listennow.ListenNowViewModel f45143b;

            public C0535a(com.apple.android.music.listennow.ListenNowViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.listennow.ListenNowViewModel.a.C0535a> r2) {
                    r0 = this;
                    r0.f45143b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.listennow.ListenNowViewModel$a$a r1 = new com.apple.android.music.listennow.ListenNowViewModel$a$a
                    com.apple.android.music.listennow.ListenNowViewModel r0 = r0.f45143b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(P9.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    P9.a r1 = (P9.a) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.listennow.ListenNowViewModel$a$a r0 = (com.apple.android.music.listennow.ListenNowViewModel.a.C0535a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f45142a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r4)
                    goto L23
                Ld:
                    java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                    java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                    r3.<init>(r4)
                    throw r3
                L15:
                    p020ai.r.b(r4)
                    r3.f45142a = r2
                    com.apple.android.music.listennow.ListenNowViewModel r4 = r3.f45143b
                    java.lang.Object r3 = com.apple.android.music.listennow.ListenNowViewModel.access$onSocialOnboardingStatusChanged(r4, r3)
                    if (r3 != r0) goto L23
                    return r0
                L23:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements Qj.InterfaceC1832g<P9.a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.n0 f45144a;

            /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0536a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Qj.InterfaceC1833h f45145a;

                /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$a$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel$1$invokeSuspend$$inlined$filter$1$2", f = "ListenNowViewModel.kt", l = {50}, m = "emit")
                public static final class C0537a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ java.lang.Object f45146a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f45147b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ com.apple.android.music.listennow.ListenNowViewModel.a.b.C0536a f45148c;

                    public C0537a(com.apple.android.music.listennow.ListenNowViewModel.a.b.C0536a r1, kotlin.coroutines.Continuation r2) {
                            r0 = this;
                            r0.f45148c = r1
                            r0.<init>(r2)
                            return
                    }

                    @Override // p150gi.a
                    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                            r1 = this;
                            r1.f45146a = r2
                            int r2 = r1.f45147b
                            r0 = -2147483648(0xffffffff80000000, float:-0.0)
                            r2 = r2 | r0
                            r1.f45147b = r2
                            com.apple.android.music.listennow.ListenNowViewModel$a$b$a r2 = r1.f45148c
                            r0 = 0
                            java.lang.Object r1 = r2.emit(r0, r1)
                            return r1
                    }
                }

                public C0536a(Qj.InterfaceC1833h r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f45145a = r1
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        r4 = this;
                        boolean r0 = r6 instanceof com.apple.android.music.listennow.ListenNowViewModel.a.b.C0536a.C0537a
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.apple.android.music.listennow.ListenNowViewModel$a$b$a$a r0 = (com.apple.android.music.listennow.ListenNowViewModel.a.b.C0536a.C0537a) r0
                        int r1 = r0.f45147b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f45147b = r1
                        goto L18
                    L13:
                        com.apple.android.music.listennow.ListenNowViewModel$a$b$a$a r0 = new com.apple.android.music.listennow.ListenNowViewModel$a$b$a$a
                        r0.<init>(r4, r6)
                    L18:
                        java.lang.Object r6 = r0.f45146a
                        fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                        int r2 = r0.f45147b
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p020ai.r.b(r6)
                        goto L46
                    L27:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L2f:
                        p020ai.r.b(r6)
                        r6 = r5
                        P9.a r6 = (P9.a) r6
                        com.apple.android.music.viewmodel.e r6 = r6.f15327a
                        com.apple.android.music.viewmodel.e r2 = com.apple.android.music.viewmodel.e.SOCIAL_ONBOARDED_CHANGED
                        if (r6 != r2) goto L46
                        r0.f45147b = r3
                        Qj.h r4 = r4.f45145a
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L46
                        return r1
                    L46:
                        kotlin.Unit r4 = kotlin.Unit.f62964a
                        return r4
                }
            }

            public b(Qj.n0 r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f45144a = r1
                    return
            }

            @Override // Qj.InterfaceC1832g
            public final java.lang.Object collect(Qj.InterfaceC1833h<? super P9.a> r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    com.apple.android.music.listennow.ListenNowViewModel$a$b$a r0 = new com.apple.android.music.listennow.ListenNowViewModel$a$b$a
                    r0.<init>(r2)
                    Qj.n0 r1 = r1.f45144a
                    java.lang.Object r1 = r1.collect(r0, r3)
                    fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                    if (r1 != r2) goto L10
                    return r1
                L10:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public a(com.apple.android.music.listennow.ListenNowViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.listennow.ListenNowViewModel.a> r2) {
                r0 = this;
                r0.f45141b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.listennow.ListenNowViewModel$a r1 = new com.apple.android.music.listennow.ListenNowViewModel$a
                com.apple.android.music.listennow.ListenNowViewModel r0 = r0.f45141b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.listennow.ListenNowViewModel$a r0 = (com.apple.android.music.listennow.ListenNowViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f45140a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L35
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                P9.f r6 = P9.f.f15333a
                r6.getClass()
                Qj.k0 r6 = P9.f.f15342j
                com.apple.android.music.listennow.ListenNowViewModel$a$b r1 = new com.apple.android.music.listennow.ListenNowViewModel$a$b
                r1.<init>(r6)
                com.apple.android.music.listennow.ListenNowViewModel$a$a r6 = new com.apple.android.music.listennow.ListenNowViewModel$a$a
                com.apple.android.music.listennow.ListenNowViewModel r3 = r5.f45141b
                r4 = 0
                r6.<init>(r3, r4)
                r5.f45140a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.k(r1, r6, r5)
                if (r5 != r0) goto L35
                return r0
            L35:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowViewModel f45149a;

        public c(com.apple.android.music.listennow.ListenNowViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f45149a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.listennow.ListenNowViewModel.access$getTAG$cp()
                com.apple.android.music.listennow.ListenNowViewModel r2 = r2.f45149a
                androidx.lifecycle.MediatorLiveData r3 = com.apple.android.music.listennow.ListenNowViewModel.access$getMRecommendationsResult(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                boolean r2 = com.apple.android.music.listennow.ListenNowViewModel.access$canLoadContent(r2)
                if (r2 == 0) goto L14
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.FAIL
                goto L16
            L14:
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.NETWORK_FAIL
            L16:
                r1 = 0
                r0.<init>(r2, r1, r4)
                r3.postValue(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel$loadRecommendations$1", f = "ListenNowViewModel.kt", l = {225}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder f45150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f45151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f45152c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f45153d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowViewModel f45154e;

        public d(com.apple.android.music.listennow.ListenNowViewModel r1, boolean r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f45153d = r2
                r0.f45154e = r1
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.listennow.ListenNowViewModel$d r0 = new com.apple.android.music.listennow.ListenNowViewModel$d
                boolean r1 = r2.f45153d
                com.apple.android.music.listennow.ListenNowViewModel r2 = r2.f45154e
                r0.<init>(r2, r1, r4)
                r0.f45152c = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.listennow.ListenNowViewModel$d r0 = (com.apple.android.music.listennow.ListenNowViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f45151b
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r5.f45150a
                java.lang.Object r1 = r5.f45152c
                Nj.G r1 = (Nj.G) r1
                p020ai.r.b(r6)
                goto L65
            L13:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1b:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.f45152c
                r1 = r6
                Nj.G r1 = (Nj.G) r1
                com.apple.android.music.mediaapi.models.Recommendation r6 = new com.apple.android.music.mediaapi.models.Recommendation
                java.lang.String r3 = "listen-now"
                r4 = 0
                r6.<init>(r4, r3, r2, r4)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r3 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
                r3.<init>()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = r3.forEntity(r6)
                java.lang.Integer r3 = new java.lang.Integer
                r3.<init>(r2)
                java.util.Set r3 = G.b.m(r3)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = r6.withSources(r3)
                java.lang.Integer r3 = new java.lang.Integer
                r4 = 8
                r3.<init>(r4)
                java.util.Set r3 = G.b.m(r3)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = r6.withMergeStrategy(r3)
                ai.t r3 = com.apple.android.music.listennow.RecommendationHelper.f45194c
                com.apple.android.music.listennow.RecommendationHelper r3 = com.apple.android.music.listennow.RecommendationHelper.b.a()
                r5.f45152c = r1
                r5.f45150a = r6
                r5.f45151b = r2
                java.io.Serializable r3 = r3.b(r5)
                if (r3 != r0) goto L63
                return r0
            L63:
                r0 = r6
                r6 = r3
            L65:
                java.util.Map r6 = (java.util.Map) r6
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = r0.withUrlQueryParams(r6)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = r6.shouldEmitExpiredResponse(r2)
                boolean r0 = r5.f45153d
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = r6.ignoreCache(r0)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r6 = r6.forceRefresh(r0)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r6 = r6.build()
                com.apple.android.music.listennow.ListenNowViewModel.access$getTAG$cp()
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                com.apple.android.music.mediaapi.repository.MediaApiRepository r0 = r0.getInstance()
                androidx.lifecycle.H r6 = r0.queryEntity(r6)
                com.apple.android.music.listennow.ListenNowViewModel r5 = r5.f45154e
                java.util.Set r0 = com.apple.android.music.listennow.ListenNowViewModel.access$getMRecommendationsSources$p(r5)
                r0.add(r6)
                androidx.lifecycle.MediatorLiveData r0 = com.apple.android.music.listennow.ListenNowViewModel.access$getMRecommendationsResult(r5)
                com.apple.android.music.listennow.V r2 = new com.apple.android.music.listennow.V
                r2.<init>(r1, r5, r6)
                com.apple.android.music.listennow.ListenNowViewModel$sam$androidx_lifecycle_Observer$0 r5 = new com.apple.android.music.listennow.ListenNowViewModel$sam$androidx_lifecycle_Observer$0
                r5.<init>(r2)
                r0.addSource(r6, r5)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.listennow.ListenNowViewModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel", f = "ListenNowViewModel.kt", l = {316}, m = "loadUserSocialProfile")
    public static final class f extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.listennow.ListenNowViewModel f45155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f45156b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f45157c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowViewModel f45158d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f45159e;

        public f(com.apple.android.music.listennow.ListenNowViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.listennow.ListenNowViewModel.f> r2) {
                r0 = this;
                r0.f45158d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f45157c = r2
                int r2 = r1.f45159e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f45159e = r2
                com.apple.android.music.listennow.ListenNowViewModel r2 = r1.f45158d
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.listennow.ListenNowViewModel.access$loadUserSocialProfile(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel$loadUserSocialProfile$2", f = "ListenNowViewModel.kt", l = {330}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f45161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f45162c;

        public g(boolean r1, kotlin.coroutines.Continuation<? super com.apple.android.music.listennow.ListenNowViewModel.g> r2) {
                r0 = this;
                r0.f45162c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.listennow.ListenNowViewModel$g r0 = new com.apple.android.music.listennow.ListenNowViewModel$g
                boolean r1 = r1.f45162c
                r0.<init>(r1, r3)
                r0.f45161b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.listennow.ListenNowViewModel$g r0 = (com.apple.android.music.listennow.ListenNowViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f45160a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2e
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.f45161b
                Nj.G r4 = (Nj.G) r4
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r4, r1)
                Xa.q r4 = Xa.q.f26161a
                r3.f45160a = r2
                boolean r1 = r3.f45162c
                java.io.Serializable r3 = r4.b(r1, r3)
                if (r3 != r0) goto L2e
                return r0
            L2e:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowViewModel f45163a;

        public h(com.apple.android.music.listennow.ListenNowViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f45163a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.listennow.ListenNowViewModel.access$getTAG$cp()
                com.apple.android.music.listennow.ListenNowViewModel r2 = r2.f45163a
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.listennow.ListenNowViewModel.access$getMInflectionPtsResult(r2)
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                bi.y r1 = p042bi.y.f36259a
                r3.<init>(r0, r1, r4)
                r2.postValue(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel$lookupInflectionPoints$1", f = "ListenNowViewModel.kt", l = {348}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowViewModel f45165b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.util.Collection<java.lang.String> f45166c;

        public i(com.apple.android.music.listennow.ListenNowViewModel r1, java.util.Collection<java.lang.String> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.listennow.ListenNowViewModel.i> r3) {
                r0 = this;
                r0.f45165b = r1
                r0.f45166c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.listennow.ListenNowViewModel$i r2 = new com.apple.android.music.listennow.ListenNowViewModel$i
                com.apple.android.music.listennow.ListenNowViewModel r0 = r1.f45165b
                java.util.Collection<java.lang.String> r1 = r1.f45166c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.listennow.ListenNowViewModel$i r0 = (com.apple.android.music.listennow.ListenNowViewModel.i) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f45164a
                com.apple.android.music.listennow.ListenNowViewModel r2 = r6.f45165b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r7)
                goto L29
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L17:
                p020ai.r.b(r7)
                w9.a r7 = com.apple.android.music.listennow.ListenNowViewModel.access$getMMediaApi(r2)
                r6.f45164a = r3
                java.util.Collection<java.lang.String> r1 = r6.f45166c
                java.lang.Object r7 = r7.g0(r1, r6)
                if (r7 != r0) goto L29
                return r0
            L29:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7
                java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
                r6.<init>()
                androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.listennow.ListenNowViewModel.access$getMInflectionPtsResult(r2)
                java.lang.Object r0 = r0.getValue()
                com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
                if (r0 == 0) goto L6e
                T r0 = r0.f40704c
                java.util.Map r0 = (java.util.Map) r0
                if (r0 == 0) goto L6e
                java.util.Set r0 = r0.entrySet()
                java.util.Iterator r0 = r0.iterator()
            L4a:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L6e
                java.lang.Object r1 = r0.next()
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r3 = r1.getValue()
                com.apple.android.music.mediaapi.models.internals.InflectionPoints r3 = (com.apple.android.music.mediaapi.models.internals.InflectionPoints) r3
                boolean r3 = r3.isExpired()
                if (r3 != 0) goto L4a
                java.lang.Object r3 = r1.getKey()
                java.lang.Object r1 = r1.getValue()
                r6.put(r3, r1)
                goto L4a
            L6e:
                if (r7 == 0) goto L9e
                com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getData()
                if (r7 == 0) goto L9e
                int r0 = r7.length
                r1 = 0
            L78:
                if (r1 >= r0) goto L9e
                r3 = r7[r1]
                java.lang.String r4 = r3.getId()
                if (r4 == 0) goto L9b
                com.apple.android.music.mediaapi.models.internals.Meta r3 = r3.getMeta()
                if (r3 == 0) goto L9b
                com.apple.android.music.mediaapi.models.internals.InflectionPoints r3 = r3.getInflectionPoints()
                if (r3 == 0) goto L9b
                java.lang.Object r5 = r6.get(r4)
                boolean r5 = r3.equals(r5)
                if (r5 != 0) goto L9b
                r6.put(r4, r3)
            L9b:
                int r1 = r1 + 1
                goto L78
            L9e:
                androidx.lifecycle.MutableLiveData r7 = com.apple.android.music.listennow.ListenNowViewModel.access$getMInflectionPtsResult(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
                r2 = 0
                r0.<init>(r1, r6, r2)
                r7.postValue(r0)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel$mUserProfileResult$2$1", f = "ListenNowViewModel.kt", l = {77}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowViewModel f45168b;

        public j(com.apple.android.music.listennow.ListenNowViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.listennow.ListenNowViewModel.j> r2) {
                r0 = this;
                r0.f45168b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.listennow.ListenNowViewModel$j r1 = new com.apple.android.music.listennow.ListenNowViewModel$j
                com.apple.android.music.listennow.ListenNowViewModel r0 = r0.f45168b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.listennow.ListenNowViewModel$j r0 = (com.apple.android.music.listennow.ListenNowViewModel.j) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f45167a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L25
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                r4.f45167a = r2
                r5 = 0
                r1 = 0
                com.apple.android.music.listennow.ListenNowViewModel r3 = r4.f45168b
                java.lang.Object r4 = com.apple.android.music.listennow.ListenNowViewModel.loadUserSocialProfile$default(r3, r5, r4, r2, r1)
                if (r4 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements Qj.InterfaceC1832g<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.SocialProfile>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.x0 f45169a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1833h f45170a;

            /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowViewModel$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel$mUserProfileResult_delegate$lambda$3$$inlined$map$1$2", f = "ListenNowViewModel.kt", l = {50}, m = "emit")
            public static final class C0538a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f45171a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f45172b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ com.apple.android.music.listennow.ListenNowViewModel.k.a f45173c;

                public C0538a(com.apple.android.music.listennow.ListenNowViewModel.k.a r1, kotlin.coroutines.Continuation r2) {
                        r0 = this;
                        r0.f45173c = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f45171a = r2
                        int r2 = r1.f45172b
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f45172b = r2
                        com.apple.android.music.listennow.ListenNowViewModel$k$a r2 = r1.f45173c
                        r0 = 0
                        java.lang.Object r1 = r2.emit(r0, r1)
                        return r1
                }
            }

            public a(Qj.InterfaceC1833h r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f45170a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    r5 = this;
                    boolean r0 = r7 instanceof com.apple.android.music.listennow.ListenNowViewModel.k.a.C0538a
                    if (r0 == 0) goto L13
                    r0 = r7
                    com.apple.android.music.listennow.ListenNowViewModel$k$a$a r0 = (com.apple.android.music.listennow.ListenNowViewModel.k.a.C0538a) r0
                    int r1 = r0.f45172b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f45172b = r1
                    goto L18
                L13:
                    com.apple.android.music.listennow.ListenNowViewModel$k$a$a r0 = new com.apple.android.music.listennow.ListenNowViewModel$k$a$a
                    r0.<init>(r5, r7)
                L18:
                    java.lang.Object r7 = r0.f45171a
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f45172b
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    p020ai.r.b(r7)
                    goto L47
                L27:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L2f:
                    p020ai.r.b(r7)
                    com.apple.android.music.mediaapi.models.PersonalSocialProfile r6 = (com.apple.android.music.mediaapi.models.PersonalSocialProfile) r6
                    com.apple.android.music.common.T0 r7 = new com.apple.android.music.common.T0
                    com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.SUCCESS
                    r4 = 0
                    r7.<init>(r2, r6, r4)
                    r0.f45172b = r3
                    Qj.h r5 = r5.f45170a
                    java.lang.Object r5 = r5.emit(r7, r0)
                    if (r5 != r1) goto L47
                    return r1
                L47:
                    kotlin.Unit r5 = kotlin.Unit.f62964a
                    return r5
            }
        }

        public k(Qj.x0 r1) {
                r0 = this;
                r0.<init>()
                r0.f45169a = r1
                return
        }

        @Override // Qj.InterfaceC1832g
        public final java.lang.Object collect(Qj.InterfaceC1833h<? super com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.SocialProfile>> r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                com.apple.android.music.listennow.ListenNowViewModel$k$a r0 = new com.apple.android.music.listennow.ListenNowViewModel$k$a
                r0.<init>(r2)
                Qj.x0 r1 = r1.f45169a
                java.lang.Object r1 = r1.collect(r0, r3)
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                if (r1 != r2) goto L10
                return r1
            L10:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel", f = "ListenNowViewModel.kt", l = {434, 444}, m = "onSocialOnboardingStatusChanged")
    public static final class l extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.listennow.ListenNowViewModel f45174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f45175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowViewModel f45176c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f45177d;

        public l(com.apple.android.music.listennow.ListenNowViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.listennow.ListenNowViewModel.l> r2) {
                r0 = this;
                r0.f45176c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f45175b = r2
                int r2 = r1.f45177d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f45177d = r2
                com.apple.android.music.listennow.ListenNowViewModel r2 = r1.f45176c
                java.lang.Object r1 = com.apple.android.music.listennow.ListenNowViewModel.access$onSocialOnboardingStatusChanged(r2, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowViewModel$reload$1", f = "ListenNowViewModel.kt", l = {406}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowViewModel f45179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f45180c;

        public m(com.apple.android.music.listennow.ListenNowViewModel r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.listennow.ListenNowViewModel.m> r3) {
                r0 = this;
                r0.f45179b = r1
                r0.f45180c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.listennow.ListenNowViewModel$m r2 = new com.apple.android.music.listennow.ListenNowViewModel$m
                com.apple.android.music.listennow.ListenNowViewModel r0 = r1.f45179b
                boolean r1 = r1.f45180c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.listennow.ListenNowViewModel$m r0 = (com.apple.android.music.listennow.ListenNowViewModel.m) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f45178a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f45178a = r2
                com.apple.android.music.listennow.ListenNowViewModel r4 = r3.f45179b
                boolean r1 = r3.f45180c
                java.lang.Object r3 = com.apple.android.music.listennow.ListenNowViewModel.access$loadUserSocialProfile(r4, r1, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    static {
            com.apple.android.music.listennow.ListenNowViewModel$b r0 = new com.apple.android.music.listennow.ListenNowViewModel$b
            r0.<init>()
            com.apple.android.music.listennow.ListenNowViewModel.Companion = r0
            return
    }

    public ListenNowViewModel(android.app.Application r4) {
            r3 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.<init>(r4)
            com.apple.android.music.u r4 = new com.apple.android.music.u
            r0 = 1
            r4.<init>(r0)
            ai.t r4 = p020ai.l.b(r4)
            r3.mMediaApi$delegate = r4
            F7.k r4 = new F7.k
            r0 = 4
            r4.<init>(r0)
            ai.t r4 = p020ai.l.b(r4)
            r3.mRecommendationsResult$delegate = r4
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r4.<init>()
            r3.mRecommendationsSources = r4
            F7.l r4 = new F7.l
            r0 = 7
            r4.<init>(r3, r0)
            ai.t r4 = p020ai.l.b(r4)
            r3.mUserProfileResult$delegate = r4
            com.apple.android.music.collection.mediaapi.viewmodel.x r4 = new com.apple.android.music.collection.mediaapi.viewmodel.x
            r0 = 1
            r4.<init>(r0)
            ai.t r4 = p020ai.l.b(r4)
            r3.mInflectionPtsResult$delegate = r4
            K.V0 r4 = new K.V0
            r0 = 2
            r4.<init>(r0)
            ai.t r4 = p020ai.l.b(r4)
            r3.mUpsellBannerResult$delegate = r4
            Ua.Q r4 = new Ua.Q
            r0 = 2
            r4.<init>(r0)
            ai.t r4 = p020ai.l.b(r4)
            r3.mCompDisposableDelegate = r4
            Ua.S r4 = new Ua.S
            r0 = 4
            r4.<init>(r0)
            ai.t r4 = p020ai.l.b(r4)
            r3.mEpoxyBundle$delegate = r4
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            r3.localMLArtworkURLCache = r4
            u3.a r4 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.listennow.ListenNowViewModel$a r0 = new com.apple.android.music.listennow.ListenNowViewModel$a
            r1 = 0
            r0.<init>(r3, r1)
            r2 = 3
            Nj.J0 r4 = Nj.C1699g.c(r4, r1, r1, r0, r2)
            r3.socialJob = r4
            return
    }

    public static /* synthetic */ androidx.lifecycle.MediatorLiveData a() {
            androidx.lifecycle.MediatorLiveData r0 = mRecommendationsResult_delegate$lambda$1()
            return r0
    }

    public static final /* synthetic */ boolean access$canLoadContent(com.apple.android.music.listennow.ListenNowViewModel r0) {
            boolean r0 = r0.canLoadContent()
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getMInflectionPtsResult(com.apple.android.music.listennow.ListenNowViewModel r0) {
            androidx.lifecycle.MutableLiveData r0 = r0.getMInflectionPtsResult()
            return r0
    }

    public static final /* synthetic */ p455w9.InterfaceC6589a access$getMMediaApi(com.apple.android.music.listennow.ListenNowViewModel r0) {
            w9.a r0 = r0.getMMediaApi()
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MediatorLiveData access$getMRecommendationsResult(com.apple.android.music.listennow.ListenNowViewModel r0) {
            androidx.lifecycle.MediatorLiveData r0 = r0.getMRecommendationsResult()
            return r0
    }

    public static final /* synthetic */ java.util.Set access$getMRecommendationsSources$p(com.apple.android.music.listennow.ListenNowViewModel r0) {
            java.util.Set<androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse>> r0 = r0.mRecommendationsSources
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.listennow.ListenNowViewModel.TAG
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$loadUserSocialProfile(com.apple.android.music.listennow.ListenNowViewModel r0, boolean r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.loadUserSocialProfile(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$onSocialOnboardingStatusChanged(com.apple.android.music.listennow.ListenNowViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.onSocialOnboardingStatusChanged(r1)
            return r0
    }

    public static /* synthetic */ android.os.Bundle b() {
            android.os.Bundle r0 = mEpoxyBundle_delegate$lambda$7()
            return r0
    }

    public static /* synthetic */ Ah.a c() {
            Ah.a r0 = mCompDisposableDelegate$lambda$6()
            return r0
    }

    private final boolean canLoadContent() {
            r2 = this;
            gc.d r2 = p144gc.d.d()
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r2.getClass()
            boolean r2 = p144gc.d.f(r0)
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r0 = r0.getUseCellularData(r1)
            if (r2 == 0) goto L30
            if (r0 != 0) goto L2e
            gc.d r2 = p144gc.d.d()
            r2.getClass()
            boolean r2 = p144gc.d.g()
            if (r2 == 0) goto L30
        L2e:
            r2 = 1
            return r2
        L30:
            r2 = 0
            return r2
    }

    public static /* synthetic */ androidx.lifecycle.H d(com.apple.android.music.listennow.ListenNowViewModel r0) {
            androidx.lifecycle.H r0 = mUserProfileResult_delegate$lambda$3(r0)
            return r0
    }

    public static /* synthetic */ p455w9.InterfaceC6589a e() {
            w9.a r0 = mMediaApi_delegate$lambda$0()
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData f() {
            androidx.lifecycle.MutableLiveData r0 = mInflectionPtsResult_delegate$lambda$4()
            return r0
    }

    public static /* synthetic */ Ah.b g(com.apple.android.music.listennow.ListenNowViewModel r0) {
            Ah.b r0 = refreshForUpsellBanner$lambda$14(r0)
            return r0
    }

    private final Ah.a getMCompDisposable() {
            r0 = this;
            ai.k<Ah.a> r0 = r0.mCompDisposableDelegate
            java.lang.Object r0 = r0.getValue()
            Ah.a r0 = (Ah.a) r0
            return r0
    }

    private static java.lang.Object getMCompDisposable$delegate(com.apple.android.music.listennow.ListenNowViewModel r0) {
            ai.k<Ah.a> r0 = r0.mCompDisposableDelegate
            return r0
    }

    private final android.os.Bundle getMEpoxyBundle() {
            r0 = this;
            ai.k r0 = r0.mEpoxyBundle$delegate
            java.lang.Object r0 = r0.getValue()
            android.os.Bundle r0 = (android.os.Bundle) r0
            return r0
    }

    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.InflectionPoints>>> getMInflectionPtsResult() {
            r0 = this;
            ai.k r0 = r0.mInflectionPtsResult$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    private final p455w9.InterfaceC6589a getMMediaApi() {
            r0 = this;
            ai.k r0 = r0.mMediaApi$delegate
            java.lang.Object r0 = r0.getValue()
            w9.a r0 = (p455w9.InterfaceC6589a) r0
            return r0
    }

    private final androidx.lifecycle.MediatorLiveData<com.apple.android.music.common.T0<java.util.List<com.apple.android.music.mediaapi.models.Recommendation>>> getMRecommendationsResult() {
            r0 = this;
            ai.k r0 = r0.mRecommendationsResult$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MediatorLiveData r0 = (androidx.lifecycle.MediatorLiveData) r0
            return r0
    }

    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<R7.a<com.apple.android.music.common.w0>>> getMUpsellBannerResult() {
            r0 = this;
            ai.k r0 = r0.mUpsellBannerResult$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    private final androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.SocialProfile>> getMUserProfileResult() {
            r0 = this;
            ai.k r0 = r0.mUserProfileResult$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.H r0 = (androidx.lifecycle.H) r0
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData h() {
            androidx.lifecycle.MutableLiveData r0 = mUpsellBannerResult_delegate$lambda$5()
            return r0
    }

    private final java.lang.Object loadUserSocialProfile(boolean r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            boolean r0 = r6 instanceof com.apple.android.music.listennow.ListenNowViewModel.f
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.listennow.ListenNowViewModel$f r0 = (com.apple.android.music.listennow.ListenNowViewModel.f) r0
            int r1 = r0.f45159e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f45159e = r1
            goto L18
        L13:
            com.apple.android.music.listennow.ListenNowViewModel$f r0 = new com.apple.android.music.listennow.ListenNowViewModel$f
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f45157c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f45159e
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            boolean r5 = r0.f45156b
            com.apple.android.music.listennow.ListenNowViewModel r4 = r0.f45155a
            p020ai.r.b(r6)     // Catch: java.io.IOException -> L6e
            goto L43
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r6)
            r0.f45155a = r4     // Catch: java.io.IOException -> L6e
            r0.f45156b = r5     // Catch: java.io.IOException -> L6e
            r0.f45159e = r3     // Catch: java.io.IOException -> L6e
            java.lang.Object r6 = p202ja.T0.g(r0)     // Catch: java.io.IOException -> L6e
            if (r6 != r1) goto L43
            return r1
        L43:
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.io.IOException -> L6e
            boolean r6 = r6.booleanValue()     // Catch: java.io.IOException -> L6e
            if (r6 != 0) goto L4e
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L4e:
            Nj.D$a r6 = Nj.D.a.f13561a
            com.apple.android.music.listennow.ListenNowViewModel$e r0 = new com.apple.android.music.listennow.ListenNowViewModel$e
            r0.<init>(r6)
            u3.a r4 = androidx.lifecycle.c0.a(r4)
            Xj.c r6 = Nj.Y.f13596a
            Xj.b r6 = Xj.b.f26480b
            ei.e r6 = r6.plus(r0)
            com.apple.android.music.listennow.ListenNowViewModel$g r0 = new com.apple.android.music.listennow.ListenNowViewModel$g
            r1 = 0
            r0.<init>(r5, r1)
            r5 = 2
            Nj.C1699g.c(r4, r6, r1, r0, r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L6e:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public static /* synthetic */ java.lang.Object loadUserSocialProfile$default(com.apple.android.music.listennow.ListenNowViewModel r0, boolean r1, kotlin.coroutines.Continuation r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            java.lang.Object r0 = r0.loadUserSocialProfile(r1, r2)
            return r0
    }

    private static final Ah.a mCompDisposableDelegate$lambda$6() {
            Ah.a r0 = new Ah.a
            r0.<init>()
            return r0
    }

    private static final android.os.Bundle mEpoxyBundle_delegate$lambda$7() {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            return r0
    }

    private static final androidx.lifecycle.MutableLiveData mInflectionPtsResult_delegate$lambda$4() {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            return r0
    }

    private static final p455w9.InterfaceC6589a mMediaApi_delegate$lambda$0() {
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r0 = r0.getMediaApiWithHTTPCache()
            return r0
    }

    private static final androidx.lifecycle.MediatorLiveData mRecommendationsResult_delegate$lambda$1() {
            androidx.lifecycle.MediatorLiveData r0 = new androidx.lifecycle.MediatorLiveData
            r0.<init>()
            return r0
    }

    private static final androidx.lifecycle.MutableLiveData mUpsellBannerResult_delegate$lambda$5() {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            return r0
    }

    private static final androidx.lifecycle.H mUserProfileResult_delegate$lambda$3(com.apple.android.music.listennow.ListenNowViewModel r4) {
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.listennow.ListenNowViewModel$j r1 = new com.apple.android.music.listennow.ListenNowViewModel$j
            r2 = 0
            r1.<init>(r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            Xa.q r0 = Xa.q.f26161a
            r0.getClass()
            Qj.l0 r0 = Xa.q.f26165e
            com.apple.android.music.listennow.ListenNowViewModel$k r1 = new com.apple.android.music.listennow.ListenNowViewModel$k
            r1.<init>(r0)
            u3.a r4 = androidx.lifecycle.c0.a(r4)
            r0 = 2
            ei.e r4 = r4.f76407a
            androidx.lifecycle.CoroutineLiveData r4 = androidx.lifecycle.C2916n.b(r1, r4, r0)
            return r4
    }

    private final java.lang.Object onSocialOnboardingStatusChanged(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.listennow.ListenNowViewModel.l
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.listennow.ListenNowViewModel$l r0 = (com.apple.android.music.listennow.ListenNowViewModel.l) r0
            int r1 = r0.f45177d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f45177d = r1
            goto L18
        L13:
            com.apple.android.music.listennow.ListenNowViewModel$l r0 = new com.apple.android.music.listennow.ListenNowViewModel$l
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f45175b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f45177d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r6)
            goto L5a
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            com.apple.android.music.listennow.ListenNowViewModel r5 = r0.f45174a
            p020ai.r.b(r6)     // Catch: java.io.IOException -> L7a
            goto L46
        L38:
            p020ai.r.b(r6)
            r0.f45174a = r5     // Catch: java.io.IOException -> L7a
            r0.f45177d = r4     // Catch: java.io.IOException -> L7a
            java.lang.Object r6 = p202ja.T0.g(r0)     // Catch: java.io.IOException -> L7a
            if (r6 != r1) goto L46
            goto L59
        L46:
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.io.IOException -> L7a
            boolean r6 = r6.booleanValue()     // Catch: java.io.IOException -> L7a
            r2 = 0
            if (r6 == 0) goto L5d
            r0.f45174a = r2
            r0.f45177d = r3
            java.lang.Object r5 = r5.loadUserSocialProfile(r4, r0)
            if (r5 != r1) goto L5a
        L59:
            return r1
        L5a:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L5d:
            androidx.lifecycle.H r5 = r5.getMUserProfileResult()
            java.lang.Object r5 = r5.getValue()
            com.apple.android.music.common.T0 r5 = (com.apple.android.music.common.T0) r5
            if (r5 == 0) goto L6e
            T r5 = r5.f40704c
            r2 = r5
            com.apple.android.music.mediaapi.models.SocialProfile r2 = (com.apple.android.music.mediaapi.models.SocialProfile) r2
        L6e:
            if (r2 == 0) goto L77
            Xa.q r5 = Xa.q.f26161a
            r5.getClass()
            Xa.q.f26167g = r4
        L77:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L7a:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }

    private static final Ah.b refreshForUpsellBanner$lambda$14(com.apple.android.music.listennow.ListenNowViewModel r3) {
            Q7.n$a r0 = Q7.n.f15730a
            androidx.lifecycle.MutableLiveData r1 = r3.getMUpsellBannerResult()
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.common.T0 r1 = (com.apple.android.music.common.T0) r1
            if (r1 == 0) goto L13
            T r1 = r1.f40704c
            R7.a r1 = (R7.a) r1
            goto L14
        L13:
            r1 = 0
        L14:
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            r0.getClass()
            Q7.n.a.a(r1, r2)
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = com.apple.android.music.listennow.ListenNowFragment.f45070d0
            androidx.lifecycle.MutableLiveData r1 = r3.getMUpsellBannerResult()
            Ah.e r0 = Q7.n.a.d(r0, r1)
            Ah.a r3 = r3.getMCompDisposable()
            r3.c(r0)
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.InflectionPoints>>> getLiveEventInflectionPointsLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData r0 = r0.getMInflectionPtsResult()
            return r0
    }

    public final java.util.Map<kotlin.Pair<java.lang.Integer, java.lang.Long>, java.lang.String[]> getLocalMLArtworkURLCache() {
            r0 = this;
            java.util.Map<kotlin.Pair<java.lang.Integer, java.lang.Long>, java.lang.String[]> r0 = r0.localMLArtworkURLCache
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<java.util.List<com.apple.android.music.mediaapi.models.Recommendation>>> getRecommendationsLiveResult() {
            r0 = this;
            androidx.lifecycle.MediatorLiveData r0 = r0.getMRecommendationsResult()
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<R7.a<com.apple.android.music.common.w0>>> getUpsellBannerLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData r0 = r0.getMUpsellBannerResult()
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.SocialProfile>> getUserSocialProfileLiveResult() {
            r0 = this;
            androidx.lifecycle.H r0 = r0.getMUserProfileResult()
            return r0
    }

    public final void invalidateLiveEventInflectionPoints(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.MutableLiveData r1 = r1.getMInflectionPtsResult()
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.common.T0 r1 = (com.apple.android.music.common.T0) r1
            if (r1 == 0) goto L29
            T r1 = r1.f40704c
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L29
            java.lang.Object r0 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.InflectionPoints r0 = (com.apple.android.music.mediaapi.models.internals.InflectionPoints) r0
            if (r0 == 0) goto L22
            r0.invalidate()
        L22:
            java.lang.Object r1 = r1.get(r2)
            java.util.Objects.toString(r1)
        L29:
            return
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<java.util.List<com.apple.android.music.mediaapi.models.Recommendation>>> loadRecommendations(boolean r5) {
            r4 = this;
            com.apple.android.music.listennow.ListenNowViewModel$c r0 = new com.apple.android.music.listennow.ListenNowViewModel$c
            r0.<init>(r4)
            u3.a r1 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.listennow.ListenNowViewModel$d r2 = new com.apple.android.music.listennow.ListenNowViewModel$d
            r3 = 0
            r2.<init>(r4, r5, r3)
            r5 = 2
            Nj.C1699g.c(r1, r0, r3, r2, r5)
            androidx.lifecycle.MediatorLiveData r4 = r4.getMRecommendationsResult()
            return r4
    }

    public final void lookupInflectionPoints(java.util.Collection<java.lang.String> r5) {
            r4 = this;
            java.lang.String r0 = "ids"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.music.listennow.ListenNowViewModel$h r0 = new com.apple.android.music.listennow.ListenNowViewModel$h
            r0.<init>(r4)
            u3.a r1 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r0 = r2.plus(r0)
            com.apple.android.music.listennow.ListenNowViewModel$i r2 = new com.apple.android.music.listennow.ListenNowViewModel$i
            r3 = 0
            r2.<init>(r4, r5, r3)
            r4 = 2
            Nj.C1699g.c(r1, r0, r3, r2, r4)
            return
    }

    public final void notifyRecommendationsUpdated() {
            r1 = this;
            androidx.lifecycle.MediatorLiveData r0 = r1.getMRecommendationsResult()
            androidx.lifecycle.MediatorLiveData r1 = r1.getMRecommendationsResult()
            java.lang.Object r1 = r1.getValue()
            r0.postValue(r1)
            return
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r3 = this;
            super.onCleared()
            java.util.Set<androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse>> r0 = r3.mRecommendationsSources
            java.util.Iterator r0 = r0.iterator()
        L9:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L20
            androidx.lifecycle.MediatorLiveData r1 = r3.getMRecommendationsResult()
            java.lang.Object r2 = r0.next()
            androidx.lifecycle.H r2 = (androidx.lifecycle.H) r2
            r1.removeSource(r2)
            r0.remove()
            goto L9
        L20:
            ai.k<Ah.a> r0 = r3.mCompDisposableDelegate
            boolean r0 = r0.isInitialized()
            if (r0 == 0) goto L2f
            Ah.a r0 = r3.getMCompDisposable()
            r0.d()
        L2f:
            java.util.Map<kotlin.Pair<java.lang.Integer, java.lang.Long>, java.lang.String[]> r0 = r3.localMLArtworkURLCache
            r0.clear()
            Nj.r0 r0 = r3.socialJob
            r1 = 0
            if (r0 == 0) goto L3c
            r0.a(r1)
        L3c:
            r3.socialJob = r1
            return
    }

    public final void onRestoreInstanceState(com.apple.android.music.listennow.ListenNowEpoxyController r3) {
            r2 = this;
            android.os.Bundle r0 = r2.getMEpoxyBundle()
            java.lang.String r1 = "saved_state_view_holders"
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L15
            if (r3 == 0) goto L15
            android.os.Bundle r2 = r2.getMEpoxyBundle()
            r3.onRestoreInstanceState(r2)
        L15:
            return
    }

    public final void onSaveInstanceState(com.apple.android.music.listennow.ListenNowEpoxyController r1) {
            r0 = this;
            if (r1 == 0) goto L9
            android.os.Bundle r0 = r0.getMEpoxyBundle()
            r1.onSaveInstanceState(r0)
        L9:
            return
    }

    public final void refreshForUpsellBanner(androidx.lifecycle.C r5) {
            r4 = this;
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r5, r0)
            F7.j r0 = new F7.j
            r1 = 6
            r0.<init>(r4, r1)
            Q7.n$a r1 = Q7.n.f15730a
            com.apple.android.music.model.notifications.BannerTargetLocation r2 = com.apple.android.music.listennow.ListenNowFragment.f45070d0
            androidx.lifecycle.MutableLiveData r4 = r4.getMUpsellBannerResult()
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.common.T0 r4 = (com.apple.android.music.common.T0) r4
            if (r4 == 0) goto L20
            T r4 = r4.f40704c
            R7.a r4 = (R7.a) r4
            goto L21
        L20:
            r4 = 0
        L21:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            r1.getClass()
            Q7.n.a.c(r2, r4, r0, r5, r3)
            return
    }

    public final void reload(boolean r4) {
            r3 = this;
            r3.loadRecommendations(r4)
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.listennow.ListenNowViewModel$m r1 = new com.apple.android.music.listennow.ListenNowViewModel$m
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }
}
