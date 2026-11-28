package com.apple.android.music.listennow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 42\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0\r¢\u0006\u0004\b\u0018\u0010\u0012J\u001f\u0010\u001b\u001a\u00020\b2\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"R\"\u0010#\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\"\u0010'\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00190&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R-\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e0)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u00102¨\u00066"}, d2 = {"Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;", "response", "", "checkIfCIPOffer", "(Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;)V", "onCleared", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "Lcom/apple/android/music/mediaapi/models/MarketingItems;", "getMarketingItemsLiveResult", "()Landroidx/lifecycle/H;", "Lcom/apple/android/music/listennow/ListenNowEpoxyController;", "epoxyCtrl", "onSaveInstanceState", "(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V", "onRestoreInstanceState", "loadUnsubscribedMarketingItems", "Landroidx/lifecycle/MutableLiveData;", "liveEngagementResponse", "addSource", "(Landroidx/lifecycle/MutableLiveData;)V", "", "isCarrier", "Z", "()Z", "setCarrier", "(Z)V", "showTasteProfileUpsell", "getShowTasteProfileUpsell", "setShowTasteProfileUpsell", "", "mMarketingItemsSources", "Ljava/util/Set;", "Landroidx/lifecycle/MediatorLiveData;", "mMarketingItemsResult$delegate", "Lai/k;", "getMMarketingItemsResult", "()Landroidx/lifecycle/MediatorLiveData;", "mMarketingItemsResult", "Landroid/os/Bundle;", "mEpoxyBundle$delegate", "getMEpoxyBundle", "()Landroid/os/Bundle;", "mEpoxyBundle", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListenNowUnsubscribedViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.listennow.ListenNowUnsubscribedViewModel.a Companion = null;
    private static final java.lang.String TAG = "ListenNowUnsubscribedViewModel";
    private boolean isCarrier;
    private final p020ai.k mEpoxyBundle$delegate;
    private final p020ai.k mMarketingItemsResult$delegate;
    private final java.util.Set<androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse>> mMarketingItemsSources;
    private boolean showTasteProfileUpsell;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$loadUnsubscribedMarketingItems$1", f = "ListenNowUnsubscribedViewModel.kt", l = {104, 109}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.LinkedHashMap f45136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.listennow.ListenNowUnsubscribedViewModel f45137c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$loadUnsubscribedMarketingItems$1$1", f = "ListenNowUnsubscribedViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.listennow.ListenNowUnsubscribedViewModel f45138a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse> f45139b;

            public a(com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r1, androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.listennow.ListenNowUnsubscribedViewModel.b.a> r3) {
                    r0 = this;
                    r0.f45138a = r1
                    r0.f45139b = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$b$a r2 = new com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$b$a
                    com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r0 = r1.f45138a
                    androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse> r1 = r1.f45139b
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$b$a r0 = (com.apple.android.music.listennow.ListenNowUnsubscribedViewModel.b.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r2 = r1.f45138a
                    java.util.Set r0 = com.apple.android.music.listennow.ListenNowUnsubscribedViewModel.access$getMMarketingItemsSources$p(r2)
                    androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse> r1 = r1.f45139b
                    r0.add(r1)
                    r2.addSource(r1)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public b(java.util.LinkedHashMap r1, com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f45136b = r1
                r0.f45137c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$b r2 = new com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$b
                java.util.LinkedHashMap r0 = r1.f45136b
                com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r1 = r1.f45137c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$b r0 = (com.apple.android.music.listennow.ListenNowUnsubscribedViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f45135a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r7)
                goto L51
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L18:
                p020ai.r.b(r7)
                goto L30
            L1c:
                p020ai.r.b(r7)
                w9.Q r7 = new w9.Q
                r1 = 0
                r7.<init>(r1)
                r6.f45135a = r3
                java.util.LinkedHashMap r1 = r6.f45136b
                java.lang.Object r7 = r7.J(r1, r6)
                if (r7 != r0) goto L30
                goto L50
            L30:
                com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse) r7
                if (r7 == 0) goto L54
                com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r1 = r6.f45137c
                com.apple.android.music.listennow.ListenNowUnsubscribedViewModel.access$checkIfCIPOffer(r1, r7)
                androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
                r3.<init>(r7)
                Xj.c r7 = Nj.Y.f13596a
                Oj.e r7 = Uj.q.f22955a
                com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$b$a r4 = new com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$b$a
                r5 = 0
                r4.<init>(r1, r3, r5)
                r6.f45135a = r2
                java.lang.Object r6 = Nj.C1699g.f(r7, r4, r6)
                if (r6 != r0) goto L51
            L50:
                return r0
            L51:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L54:
                com.apple.android.music.listennow.ListenNowUnsubscribedViewModel.access$getTAG$cp()
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    static {
            com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$a r0 = new com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$a
            r0.<init>()
            com.apple.android.music.listennow.ListenNowUnsubscribedViewModel.Companion = r0
            return
    }

    public ListenNowUnsubscribedViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            r1.mMarketingItemsSources = r2
            Sa.G r2 = new Sa.G
            r0 = 6
            r2.<init>(r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.mMarketingItemsResult$delegate = r2
            F7.i r2 = new F7.i
            r0 = 4
            r2.<init>(r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.mEpoxyBundle$delegate = r2
            return
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r0, androidx.lifecycle.MutableLiveData r1, com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse r2) {
            kotlin.Unit r0 = addSource$lambda$4(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$checkIfCIPOffer(com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r0, com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse r1) {
            r0.checkIfCIPOffer(r1)
            return
    }

    public static final /* synthetic */ java.util.Set access$getMMarketingItemsSources$p(com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r0) {
            java.util.Set<androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse>> r0 = r0.mMarketingItemsSources
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.listennow.ListenNowUnsubscribedViewModel.TAG
            return r0
    }

    private static final kotlin.Unit addSource$lambda$4(com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r5, androidx.lifecycle.MutableLiveData r6, com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse r7) {
            java.util.Objects.toString(r7)
            if (r7 == 0) goto L3b
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = r7.getMarketingItemsResults()
            if (r7 == 0) goto L3b
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getData()
            if (r7 == 0) goto L3b
            int r0 = r7.length
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 0
        L18:
            if (r2 >= r0) goto L2c
            r3 = r7[r2]
            java.lang.String r4 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.MarketingItems"
            kotlin.jvm.internal.l.e(r3, r4)
            com.apple.android.music.mediaapi.models.MarketingItems r3 = (com.apple.android.music.mediaapi.models.MarketingItems) r3
            r3.getId()
            r1.add(r3)
            int r2 = r2 + 1
            goto L18
        L2c:
            androidx.lifecycle.MediatorLiveData r7 = r5.getMMarketingItemsResult()
            com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.SUCCESS
            r3 = 0
            r0.<init>(r2, r1, r3)
            r7.postValue(r0)
        L3b:
            androidx.lifecycle.MediatorLiveData r7 = r5.getMMarketingItemsResult()
            r7.removeSource(r6)
            java.util.Set<androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse>> r5 = r5.mMarketingItemsSources
            r5.remove(r6)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }

    public static /* synthetic */ androidx.lifecycle.MediatorLiveData b() {
            androidx.lifecycle.MediatorLiveData r0 = mMarketingItemsResult_delegate$lambda$0()
            return r0
    }

    public static /* synthetic */ android.os.Bundle c() {
            android.os.Bundle r0 = mEpoxyBundle_delegate$lambda$1()
            return r0
    }

    private final void checkIfCIPOffer(com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse r1) {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r1.getMarketingItemsResults()
            if (r0 == 0) goto L30
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getData()
            if (r0 == 0) goto L30
            r1 = 0
            java.lang.Object r0 = p042bi.n.W(r1, r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            if (r0 == 0) goto L30
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L30
            java.util.Map r0 = r0.getOffers()
            if (r0 == 0) goto L30
            java.lang.String r1 = "link"
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.mediaapi.models.internals.Offer r0 = (com.apple.android.music.mediaapi.models.internals.Offer) r0
            if (r0 == 0) goto L30
            java.lang.String r0 = r0.getProductCode()
            goto L31
        L30:
            r0 = 0
        L31:
            p202ja.a1.l(r0)
            return
    }

    private final android.os.Bundle getMEpoxyBundle() {
            r0 = this;
            ai.k r0 = r0.mEpoxyBundle$delegate
            java.lang.Object r0 = r0.getValue()
            android.os.Bundle r0 = (android.os.Bundle) r0
            return r0
    }

    private final androidx.lifecycle.MediatorLiveData<com.apple.android.music.common.T0<java.util.List<com.apple.android.music.mediaapi.models.MarketingItems>>> getMMarketingItemsResult() {
            r0 = this;
            ai.k r0 = r0.mMarketingItemsResult$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MediatorLiveData r0 = (androidx.lifecycle.MediatorLiveData) r0
            return r0
    }

    private static final android.os.Bundle mEpoxyBundle_delegate$lambda$1() {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            return r0
    }

    private static final androidx.lifecycle.MediatorLiveData mMarketingItemsResult_delegate$lambda$0() {
            androidx.lifecycle.MediatorLiveData r0 = new androidx.lifecycle.MediatorLiveData
            r0.<init>()
            return r0
    }

    public final void addSource(androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse> r4) {
            r3 = this;
            java.lang.String r0 = "liveEngagementResponse"
            kotlin.jvm.internal.l.g(r4, r0)
            androidx.lifecycle.MediatorLiveData r0 = r3.getMMarketingItemsResult()
            I.F0 r1 = new I.F0
            r2 = 3
            r1.<init>(r3, r2, r4)
            com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$sam$androidx_lifecycle_Observer$0
            r3.<init>(r1)
            r0.addSource(r4, r3)
            return
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<java.util.List<com.apple.android.music.mediaapi.models.MarketingItems>>> getMarketingItemsLiveResult() {
            r0 = this;
            androidx.lifecycle.MediatorLiveData r0 = r0.getMMarketingItemsResult()
            return r0
    }

    public final boolean getShowTasteProfileUpsell() {
            r0 = this;
            boolean r0 = r0.showTasteProfileUpsell
            return r0
    }

    public final boolean isCarrier() {
            r0 = this;
            boolean r0 = r0.isCarrier
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<java.util.List<com.apple.android.music.mediaapi.models.MarketingItems>>> loadUnsubscribedMarketingItems() {
            r7 = this;
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "platform"
            java.lang.String r2 = "android"
            r0.<init>(r1, r2)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "placement"
            java.lang.String r3 = "musicListenNowUpsell"
            r1.<init>(r2, r3)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "serviceType"
            java.lang.String r4 = "music"
            r2.<init>(r3, r4)
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.String r3 = r3.getPackageName()
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "appPackage"
            r4.<init>(r5, r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r5 = "externalDistributor"
            java.lang.String r6 = "EXTERNAL_STORE_PARTNER_GOOGLE_PLAY"
            r3.<init>(r5, r6)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r1, r2, r4, r3}
            java.util.LinkedHashMap r0 = p042bi.H.t(r0)
            boolean r1 = r7.isCarrier
            if (r1 == 0) goto L48
            java.lang.String r1 = "offerHints"
            java.lang.String r2 = "CARRIER"
            r0.put(r1, r2)
        L48:
            u3.a r1 = androidx.lifecycle.c0.a(r7)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$b r3 = new com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$b
            r4 = 0
            r3.<init>(r0, r7, r4)
            r0 = 2
            Nj.C1699g.c(r1, r2, r4, r3, r0)
            androidx.lifecycle.MediatorLiveData r7 = r7.getMMarketingItemsResult()
            return r7
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r3 = this;
            super.onCleared()
            java.util.Set<androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse>> r0 = r3.mMarketingItemsSources
            java.util.Iterator r0 = r0.iterator()
        L9:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L20
            androidx.lifecycle.MediatorLiveData r1 = r3.getMMarketingItemsResult()
            java.lang.Object r2 = r0.next()
            androidx.lifecycle.H r2 = (androidx.lifecycle.H) r2
            r1.removeSource(r2)
            r0.remove()
            goto L9
        L20:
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

    public final void setCarrier(boolean r1) {
            r0 = this;
            r0.isCarrier = r1
            return
    }

    public final void setShowTasteProfileUpsell(boolean r1) {
            r0 = this;
            r0.showTasteProfileUpsell = r1
            return
    }
}
