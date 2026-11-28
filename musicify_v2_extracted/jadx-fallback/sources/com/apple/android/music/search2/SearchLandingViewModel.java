package com.apple.android.music.search2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 62\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00040\u0001:\u00017B)\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010#\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R$\u0010&\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R0\u0010-\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010%0,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00068"}, d2 = {"Lcom/apple/android/music/search2/SearchLandingViewModel;", "Lcom/apple/android/music/search/Search2ViewModel;", "Ljava/util/ArrayList;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lkotlin/collections/ArrayList;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "", "data", "fetchSearchLandingItems", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;", "", "getLandingSearchItems", "()V", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "", "b", "setSearchNonSubscriberUpsellVisible", "(Z)V", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "offer", "purchaseSubscription", "(Lcom/apple/android/music/mediaapi/models/internals/Offer;)V", "Lw9/a;", "mediaApi", "Lw9/a;", "searchNonSubscriberUpsellVisible", "Z", "", "dataSetId", "Ljava/lang/String;", "getDataSetId", "()Ljava/lang/String;", "setDataSetId", "(Ljava/lang/String;)V", "", "idsToRecommendationId", "Ljava/util/Map;", "getIdsToRecommendationId", "()Ljava/util/Map;", "setIdsToRecommendationId", "(Ljava/util/Map;)V", "LNj/r0;", "searchLandingRequestJob", "LNj/r0;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchLandingViewModel extends com.apple.android.music.search.Search2ViewModel<java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity>> {
    public static final int $stable = 8;
    public static final com.apple.android.music.search2.SearchLandingViewModel.a Companion = null;
    private static final java.lang.String TAG = "SearchLandingViewModel";
    private java.lang.String dataSetId;
    private java.util.Map<java.lang.String, java.lang.String> idsToRecommendationId;
    private p455w9.InterfaceC6589a mediaApi;
    private Nj.InterfaceC1721r0 searchLandingRequestJob;
    private boolean searchNonSubscriberUpsellVisible;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search2.SearchLandingViewModel f49071a;

        public b(com.apple.android.music.search2.SearchLandingViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f49071a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.search2.SearchLandingViewModel.access$getTAG$cp()
                boolean r3 = r4 instanceof android.accounts.NetworkErrorException
                r0 = 0
                com.apple.android.music.search2.SearchLandingViewModel r2 = r2.f49071a
                if (r3 != 0) goto L2e
                java.lang.Throwable r3 = r4.getCause()
                boolean r3 = r3 instanceof android.accounts.NetworkErrorException
                if (r3 != 0) goto L2e
                boolean r3 = r4 instanceof java.nio.channels.ConnectionPendingException
                if (r3 != 0) goto L2e
                java.lang.Throwable r3 = r4.getCause()
                boolean r3 = r3 instanceof java.net.ConnectException
                if (r3 == 0) goto L1f
                goto L2e
            L1f:
                androidx.lifecycle.MutableLiveData r2 = r2.getPageResponse()
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
                r3.<init>(r1, r0, r4)
                r2.postValue(r3)
                goto L3c
            L2e:
                androidx.lifecycle.MutableLiveData r2 = r2.getPageResponse()
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.NETWORK_FAIL
                r3.<init>(r1, r0, r4)
                r2.postValue(r3)
            L3c:
                com.apple.android.music.search2.SearchLandingViewModel.access$getTAG$cp()
                java.util.Objects.toString(r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search2.SearchLandingViewModel$getLandingSearchItems$1", f = "SearchLandingViewModel.kt", l = {106}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search2.SearchLandingViewModel f49073b;

        public c(com.apple.android.music.search2.SearchLandingViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.search2.SearchLandingViewModel.c> r2) {
                r0 = this;
                r0.f49073b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.search2.SearchLandingViewModel$c r1 = new com.apple.android.music.search2.SearchLandingViewModel$c
                com.apple.android.music.search2.SearchLandingViewModel r0 = r0.f49073b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.search2.SearchLandingViewModel$c r0 = (com.apple.android.music.search2.SearchLandingViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.f49072a
                com.apple.android.music.search2.SearchLandingViewModel r2 = r12.f49073b
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L19
                if (r1 != r3) goto L11
                p020ai.r.b(r13)
                goto Lae
            L11:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L19:
                p020ai.r.b(r13)
                androidx.lifecycle.MutableLiveData r13 = r2.getPageResponse()
                com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r5 = com.apple.android.music.common.U0.LOADING
                r1.<init>(r5, r4, r4)
                r13.postValue(r1)
                lb.b r13 = D1.v.e()
                com.apple.android.music.storeapi.stores.ConfigurationStore r13 = r13.d()
                java.lang.String r13 = r13.storeFrontLanguageOrDefault()
                kotlin.Pair r5 = new kotlin.Pair
                java.lang.String r1 = "name"
                java.lang.String r6 = "search-landing"
                r5.<init>(r1, r6)
                kotlin.Pair r6 = new kotlin.Pair
                java.lang.String r1 = "l"
                r6.<init>(r1, r13)
                kotlin.Pair r7 = new kotlin.Pair
                java.lang.String r13 = "platform"
                java.lang.String r1 = "android"
                r7.<init>(r13, r1)
                kotlin.Pair r8 = new kotlin.Pair
                java.lang.String r13 = "art[url]"
                java.lang.String r1 = "c"
                r8.<init>(r13, r1)
                kotlin.Pair r9 = new kotlin.Pair
                java.lang.String r13 = "extend"
                java.lang.String r1 = "editorialArtwork"
                r9.<init>(r13, r1)
                kotlin.Pair r10 = new kotlin.Pair
                java.lang.String r13 = "types"
                java.lang.String r1 = "editorial-items,apple-curators,activities"
                r10.<init>(r13, r1)
                kotlin.Pair r11 = new kotlin.Pair
                java.lang.String r13 = "concerts,generativePlaylist"
                java.lang.String r1 = "with"
                r11.<init>(r1, r13)
                kotlin.Pair[] r13 = new kotlin.Pair[]{r5, r6, r7, r8, r9, r10, r11}
                java.util.LinkedHashMap r13 = p042bi.H.t(r13)
                Qb.a r5 = Qb.a.f15781a
                r5.getClass()
                boolean r5 = Qb.a.j()
                if (r5 != 0) goto La1
                java.lang.String r5 = "marketingItems"
                r13.put(r1, r5)
                com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
                java.lang.String r1 = r1.getPackageName()
                java.lang.String r5 = "appPackage"
                r13.put(r5, r1)
                java.lang.String r1 = "externalDistributor"
                java.lang.String r5 = "EXTERNAL_STORE_PARTNER_GOOGLE_PLAY"
                r13.put(r1, r5)
            La1:
                w9.a r1 = com.apple.android.music.search2.SearchLandingViewModel.access$getMediaApi$p(r2)
                r12.f49072a = r3
                java.lang.Object r13 = r1.s(r13, r12)
                if (r13 != r0) goto Lae
                return r0
            Lae:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r13
                if (r13 == 0) goto Lb7
                com.apple.android.music.mediaapi.models.Error[] r12 = r13.getErrors()
                goto Lb8
            Lb7:
                r12 = r4
            Lb8:
                if (r12 == 0) goto Lc9
                androidx.lifecycle.MutableLiveData r12 = r2.getPageResponse()
                com.apple.android.music.common.T0 r13 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                r13.<init>(r0, r4, r4)
                r12.postValue(r13)
                goto L10f
            Lc9:
                if (r13 == 0) goto Ld0
                com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r13.getData()
                goto Ld1
            Ld0:
                r12 = r4
            Ld1:
                if (r13 == 0) goto Le4
                com.apple.android.music.mediaapi.models.internals.Meta r13 = r13.getMeta()
                if (r13 == 0) goto Le4
                com.apple.android.music.mediaapi.models.internals.Metrics r13 = r13.getMetrics()
                if (r13 == 0) goto Le4
                java.lang.String r13 = r13.getRecoId()
                goto Le5
            Le4:
                r13 = r4
            Le5:
                r2.setDataSetId(r13)
                if (r12 == 0) goto L101
                int r13 = r12.length
                if (r13 != 0) goto Lee
                goto L101
            Lee:
                java.util.ArrayList r12 = com.apple.android.music.search2.SearchLandingViewModel.access$fetchSearchLandingItems(r2, r12)
                androidx.lifecycle.MutableLiveData r13 = r2.getPageResponse()
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
                r0.<init>(r1, r12, r4)
                r13.postValue(r0)
                goto L10f
            L101:
                androidx.lifecycle.MutableLiveData r12 = r2.getPageResponse()
                com.apple.android.music.common.T0 r13 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                r13.<init>(r0, r4, r4)
                r12.postValue(r13)
            L10f:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search2.SearchLandingViewModel$purchaseSubscription$1$1", f = "SearchLandingViewModel.kt", l = {174}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f49075b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.search2.SearchLandingViewModel f49076c;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f49077a = null;

            static {
                    Qb.g[] r0 = Qb.g.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    Qb.g r1 = Qb.g.SUCCESS     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    Qb.g r1 = Qb.g.FAILED     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    Qb.g r1 = Qb.g.CANCELLED     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.android.music.search2.SearchLandingViewModel.d.a.f49077a = r0
                    return
            }
        }

        public d(java.lang.String r1, com.apple.android.music.search2.SearchLandingViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.search2.SearchLandingViewModel.d> r3) {
                r0 = this;
                r0.f49075b = r1
                r0.f49076c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.search2.SearchLandingViewModel$d r2 = new com.apple.android.music.search2.SearchLandingViewModel$d
                java.lang.String r0 = r1.f49075b
                com.apple.android.music.search2.SearchLandingViewModel r1 = r1.f49076c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.search2.SearchLandingViewModel$d r0 = (com.apple.android.music.search2.SearchLandingViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f49074a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L28
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                Qb.a r5 = Qb.a.f15781a
                r4.f49074a = r2
                java.lang.String r1 = r4.f49075b
                r5.getClass()
                java.lang.Object r5 = Qb.a.l(r1, r4)
                if (r5 != r0) goto L28
                return r0
            L28:
                Qb.g r5 = (Qb.g) r5
                int[] r0 = com.apple.android.music.search2.SearchLandingViewModel.d.a.f49077a
                int r5 = r5.ordinal()
                r5 = r0[r5]
                com.apple.android.music.search2.SearchLandingViewModel r4 = r4.f49076c
                java.lang.String r0 = "hide_loader_dont_refresh_data"
                r1 = 0
                if (r5 == r2) goto L77
                r2 = 2
                if (r5 == r2) goto L5e
                r2 = 3
                if (r5 != r2) goto L58
                com.apple.android.music.search2.SearchLandingViewModel.access$getTAG$cp()
                androidx.lifecycle.MutableLiveData r4 = r4.getPageResponse()
                if (r4 == 0) goto L8f
                com.apple.android.music.common.T0 r5 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.LOADING
                java.lang.Throwable r3 = new java.lang.Throwable
                r3.<init>(r0)
                r5.<init>(r2, r1, r3)
                r4.postValue(r5)
                goto L8f
            L58:
                ai.n r4 = new ai.n
                r4.<init>()
                throw r4
            L5e:
                com.apple.android.music.search2.SearchLandingViewModel.access$getTAG$cp()
                androidx.lifecycle.MutableLiveData r4 = r4.getPageResponse()
                if (r4 == 0) goto L8f
                com.apple.android.music.common.T0 r5 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.LOADING
                java.lang.Throwable r3 = new java.lang.Throwable
                r3.<init>(r0)
                r5.<init>(r2, r1, r3)
                r4.postValue(r5)
                goto L8f
            L77:
                com.apple.android.music.search2.SearchLandingViewModel.access$getTAG$cp()
                androidx.lifecycle.MutableLiveData r4 = r4.getPageResponse()
                if (r4 == 0) goto L8f
                com.apple.android.music.common.T0 r5 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.LOADING
                java.lang.Throwable r3 = new java.lang.Throwable
                r3.<init>(r0)
                r5.<init>(r2, r1, r3)
                r4.postValue(r5)
            L8f:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    static {
            com.apple.android.music.search2.SearchLandingViewModel$a r0 = new com.apple.android.music.search2.SearchLandingViewModel$a
            r0.<init>()
            com.apple.android.music.search2.SearchLandingViewModel.Companion = r0
            return
    }

    public SearchLandingViewModel(com.apple.android.music.viewmodel.a r2, com.apple.android.music.viewmodel.a r3, com.apple.android.music.library2.LibraryViewModel r4, com.apple.android.music.viewmodel.c r5) {
            r1 = this;
            java.lang.String r0 = "activityLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "playerLevelAttributesReaderInterface"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "notifyActivityOfChanges"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>(r2, r3, r4, r5)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r2 = r2.getMediaApi()
            r1.mediaApi = r2
            r2 = 1
            r1.searchNonSubscriberUpsellVisible = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r1.idsToRecommendationId = r2
            return
    }

    public static final /* synthetic */ java.util.ArrayList access$fetchSearchLandingItems(com.apple.android.music.search2.SearchLandingViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity[] r1) {
            java.util.ArrayList r0 = r0.fetchSearchLandingItems(r1)
            return r0
    }

    public static final /* synthetic */ p455w9.InterfaceC6589a access$getMediaApi$p(com.apple.android.music.search2.SearchLandingViewModel r0) {
            w9.a r0 = r0.mediaApi
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.search2.SearchLandingViewModel.TAG
            return r0
    }

    private final java.util.ArrayList<com.apple.android.music.mediaapi.models.MediaEntity> fetchSearchLandingItems(com.apple.android.music.mediaapi.models.MediaEntity[] r14) {
            r13 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r14.length
            r2 = 0
            r3 = r2
            r4 = r3
        L9:
            if (r3 >= r1) goto Lab
            r5 = r14[r3]
            int r6 = r4 + 1
            java.lang.String r7 = r5.getType()
            com.apple.android.music.mediaapi.models.Type r8 = com.apple.android.music.mediaapi.models.Type.PERSONAL_RECOMMENDATIONS
            java.lang.String r8 = r8.getType()
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto L63
            com.apple.android.music.mediaapi.models.internals.Meta r7 = r5.getMeta()
            if (r4 != 0) goto L2e
            r0.add(r5)
            java.lang.String r4 = r5.getHref()
            r13.mainDataMetricsPageUrl = r4
        L2e:
            java.util.Map r4 = r5.getRelationships()
            if (r4 == 0) goto La6
            java.lang.String r8 = "contents"
            java.lang.Object r4 = r4.get(r8)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto La6
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            if (r4 == 0) goto La6
            int r8 = r4.length
            r9 = r2
        L46:
            if (r9 >= r8) goto L5f
            r10 = r4[r9]
            r10.setMeta(r7)
            java.lang.String r10 = r10.getId()
            if (r10 == 0) goto L5c
            java.util.Map<java.lang.String, java.lang.String> r11 = r13.idsToRecommendationId
            java.lang.String r12 = r5.getId()
            r11.put(r10, r12)
        L5c:
            int r9 = r9 + 1
            goto L46
        L5f:
            p042bi.s.E(r0, r4)
            goto La6
        L63:
            java.lang.String r4 = r5.getType()
            com.apple.android.music.mediaapi.models.Type r7 = com.apple.android.music.mediaapi.models.Type.MARKETING_ITEMS
            java.lang.String r7 = r7.getType()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r7)
            if (r4 == 0) goto La6
            boolean r4 = r13.searchNonSubscriberUpsellVisible
            if (r4 == 0) goto La6
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r5.getAttributes()
            if (r4 == 0) goto L80
            r4.getCampaignId()
        L80:
            r4 = r5
            com.apple.android.music.mediaapi.models.MarketingItems r4 = (com.apple.android.music.mediaapi.models.MarketingItems) r4
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
            r7 = 0
            if (r4 == 0) goto L99
            java.util.Map r4 = r4.getOffers()
            if (r4 == 0) goto L99
            java.lang.String r8 = "link"
            java.lang.Object r4 = r4.get(r8)
            com.apple.android.music.mediaapi.models.internals.Offer r4 = (com.apple.android.music.mediaapi.models.internals.Offer) r4
            goto L9a
        L99:
            r4 = r7
        L9a:
            if (r4 == 0) goto La0
            java.lang.String r7 = r4.getProductCode()
        La0:
            p202ja.a1.l(r7)
            r0.add(r5)
        La6:
            int r3 = r3 + 1
            r4 = r6
            goto L9
        Lab:
            boolean r13 = A.b.g()
            if (r13 == 0) goto Lc9
            Qb.a r13 = Qb.a.f15781a
            r13.getClass()
            boolean r13 = Qb.a.j()
            if (r13 == 0) goto Lc9
            java.lang.Object r13 = p042bi.v.d0(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r13 = (com.apple.android.music.mediaapi.models.MediaEntity) r13
            boolean r13 = r13 instanceof com.apple.android.music.mediaapi.models.Recommendation
            if (r13 == 0) goto Lc9
            r0.remove(r2)
        Lc9:
            return r0
    }

    public final java.lang.String getDataSetId() {
            r0 = this;
            java.lang.String r0 = r0.dataSetId
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.String> getIdsToRecommendationId() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.idsToRecommendationId
            return r0
    }

    public final void getLandingSearchItems() {
            r5 = this;
            com.apple.android.music.search2.SearchLandingViewModel$b r0 = new com.apple.android.music.search2.SearchLandingViewModel$b
            r0.<init>(r5)
            boolean r1 = r5.canLoadContent()
            r2 = 0
            if (r1 != 0) goto L1b
            androidx.lifecycle.MutableLiveData r5 = r5.getPageResponse()
            com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.NETWORK_FAIL
            r0.<init>(r1, r2, r2)
            r5.postValue(r0)
            return
        L1b:
            com.apple.android.music.storeapi.model.BagConfig r1 = H.C1151a.b()
            if (r1 != 0) goto L30
            androidx.lifecycle.MutableLiveData r5 = r5.getPageResponse()
            com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
            r0.<init>(r1, r2, r2)
            r5.postValue(r0)
            return
        L30:
            Nj.r0 r1 = r5.searchLandingRequestJob
            if (r1 == 0) goto L42
            boolean r1 = r1.isActive()
            r3 = 1
            if (r1 != r3) goto L42
            Nj.r0 r1 = r5.searchLandingRequestJob
            if (r1 == 0) goto L42
            r1.a(r2)
        L42:
            u3.a r1 = androidx.lifecycle.c0.a(r5)
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            ei.e r0 = r3.plus(r0)
            com.apple.android.music.search2.SearchLandingViewModel$c r3 = new com.apple.android.music.search2.SearchLandingViewModel$c
            r3.<init>(r5, r2)
            r4 = 2
            Nj.J0 r0 = Nj.C1699g.c(r1, r0, r2, r3, r4)
            r5.searchLandingRequestJob = r0
            return
    }

    public final void purchaseSubscription(com.apple.android.music.mediaapi.models.internals.Offer r4) {
            r3 = this;
            java.lang.String r0 = "offer"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r4 = r4.getBuyParams()
            if (r4 == 0) goto L19
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.search2.SearchLandingViewModel$d r1 = new com.apple.android.music.search2.SearchLandingViewModel$d
            r2 = 0
            r1.<init>(r4, r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
        L19:
            return
    }

    @Override // com.apple.android.music.search.Search2ViewModel
    public com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType sessionType() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiRepository$SearchSessionType r0 = com.apple.android.music.mediaapi.repository.MediaApiRepository.SearchSessionType.LANDING
            return r0
    }

    public final void setDataSetId(java.lang.String r1) {
            r0 = this;
            r0.dataSetId = r1
            return
    }

    public final void setIdsToRecommendationId(java.util.Map<java.lang.String, java.lang.String> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.idsToRecommendationId = r2
            return
    }

    public final void setSearchNonSubscriberUpsellVisible(boolean r1) {
            r0 = this;
            r0.searchNonSubscriberUpsellVisible = r1
            r0.getLandingSearchItems()
            return
    }
}
