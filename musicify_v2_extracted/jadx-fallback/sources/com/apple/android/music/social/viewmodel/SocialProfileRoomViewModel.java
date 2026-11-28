package com.apple.android.music.social.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 92\u00020\u0001:\u0001:B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0006*\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u0004\u0018\u00010\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\b¢\u0006\u0004\b#\u0010\fJ\r\u0010$\u001a\u00020\b¢\u0006\u0004\b$\u0010\fJ\u0015\u0010%\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\nR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010&R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010&R\u0016\u0010(\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010&R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000e0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u001a\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001d\u00105\u001a\b\u0012\u0004\u0012\u000201048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u0006;"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialPageViewModel;", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "metricsPageRenderEvent", "<init>", "(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "Ldb/g;", "person", "", "revertFollowState", "(Ldb/g;)V", "publish", "()V", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "newEntities", "", "addPeople", "(Ljava/util/List;)Z", "toRoomPerson", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ldb/g;", "", "url", "", "nextPageQueryParams", "(Ljava/lang/String;)Ljava/util/Map;", "moduleType", "relationshipKeyFor", "(Ljava/lang/String;)Ljava/lang/String;", "profileId", "init", "(Ljava/lang/String;Ljava/lang/String;)V", "", "titleRes", "()I", "load", "loadMore", "toggleFollow", "Ljava/lang/String;", "relationshipKey", "isPeople", "Z", "nextPageUrl", "", "people", "Ljava/util/List;", "peopleEntities", "content", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/social/viewmodel/c;", "_uiState", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/H;", "uiState", "Landroidx/lifecycle/H;", "getUiState", "()Landroidx/lifecycle/H;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfileRoomViewModel extends com.apple.android.music.social.viewmodel.SocialPageViewModel {
    public static final int $stable = 8;

    @java.lang.Deprecated
    public static final java.lang.String ATTRIBUTE_FOLLOW_STATE = "followState";
    private static final com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.a Companion = null;

    @java.lang.Deprecated
    public static final int MAX_PAGES_PER_LOAD_MORE = 5;

    @java.lang.Deprecated
    public static final java.lang.String QUERY_PARAM_EXTEND = "extend";
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.social.viewmodel.c> _uiState;
    private final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> content;
    private boolean isPeople;
    private java.lang.String moduleType;
    private java.lang.String nextPageUrl;
    private final java.util.List<p079db.g> people;
    private final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> peopleEntities;
    private java.lang.String profileId;
    private java.lang.String relationshipKey;
    private final androidx.lifecycle.H<com.apple.android.music.social.viewmodel.c> uiState;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$load$1", f = "SocialProfileRoomViewModel.kt", l = {113, 115}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel f50433c;

        public b(com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.b> r2) {
                r0 = this;
                r0.f50433c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$b r0 = new com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$b
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r1 = r1.f50433c
                r0.<init>(r1, r3)
                r0.f50432b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$b r0 = (com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f50431a
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r2 = r10.f50433c
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2c
                if (r1 == r4) goto L23
                if (r1 != r3) goto L1b
                java.lang.Object r10 = r10.f50432b
                Nj.G r10 = (Nj.G) r10
                p020ai.r.b(r11)     // Catch: java.lang.Exception -> L18
                goto La2
            L18:
                r11 = move-exception
                goto L132
            L1b:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L23:
                java.lang.Object r10 = r10.f50432b
                Nj.G r10 = (Nj.G) r10
                p020ai.r.b(r11)     // Catch: java.lang.Exception -> L18
                goto Lc5
            L2c:
                p020ai.r.b(r11)
                java.lang.Object r11 = r10.f50432b
                Nj.G r11 = (Nj.G) r11
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion     // Catch: java.lang.Exception -> L66
                w9.a r1 = r1.getMediaApi()     // Catch: java.lang.Exception -> L66
                lb.b r6 = D1.v.e()     // Catch: java.lang.Exception -> L66
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r6 = r6.a()     // Catch: java.lang.Exception -> L66
                boolean r6 = r6.isLoggedIn()     // Catch: java.lang.Exception -> L66
                if (r6 == 0) goto L6c
                lb.b r6 = D1.v.e()     // Catch: java.lang.Exception -> L66
                com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r6 = r6.i()     // Catch: java.lang.Exception -> L66
                lb.b r7 = D1.v.e()     // Catch: java.lang.Exception -> L66
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r7 = r7.a()     // Catch: java.lang.Exception -> L66
                long r7 = r7.dsid()     // Catch: java.lang.Exception -> L66
                com.apple.android.music.storeapi.model.UserProfile r6 = r6.userProfile(r7)     // Catch: java.lang.Exception -> L66
                if (r6 == 0) goto L6c
                java.lang.String r6 = r6.getSocialProfileId()     // Catch: java.lang.Exception -> L66
                goto L6d
            L66:
                r10 = move-exception
                r9 = r11
                r11 = r10
                r10 = r9
                goto L132
            L6c:
                r6 = r5
            L6d:
                java.lang.String r7 = com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$getProfileId$p(r2)     // Catch: java.lang.Exception -> L66
                if (r7 == 0) goto Lb5
                if (r6 == 0) goto L80
                java.lang.String r7 = com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$getProfileId$p(r2)     // Catch: java.lang.Exception -> L66
                boolean r6 = kotlin.jvm.internal.l.c(r7, r6)     // Catch: java.lang.Exception -> L66
                if (r6 == 0) goto L80
                goto Lb5
            L80:
                java.lang.String r4 = com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$getProfileId$p(r2)     // Catch: java.lang.Exception -> L66
                kotlin.jvm.internal.l.d(r4)     // Catch: java.lang.Exception -> L66
                java.util.Locale r6 = java.util.Locale.getDefault()     // Catch: java.lang.Exception -> L66
                java.lang.String r6 = r6.toLanguageTag()     // Catch: java.lang.Exception -> L66
                java.lang.String r7 = "toLanguageTag(...)"
                kotlin.jvm.internal.l.f(r6, r7)     // Catch: java.lang.Exception -> L66
                r10.f50432b = r11     // Catch: java.lang.Exception -> L66
                r10.f50431a = r3     // Catch: java.lang.Exception -> L66
                java.lang.Object r10 = r1.u(r4, r6, r10)     // Catch: java.lang.Exception -> L66
                if (r10 != r0) goto L9f
                goto Lc1
            L9f:
                r9 = r11
                r11 = r10
                r10 = r9
            La2:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r11 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r11     // Catch: java.lang.Exception -> L18
                if (r11 == 0) goto Lb3
                com.apple.android.music.mediaapi.models.MediaEntity[] r11 = r11.getData()     // Catch: java.lang.Exception -> L18
                if (r11 == 0) goto Lb3
                java.lang.Object r11 = p042bi.n.S(r11)     // Catch: java.lang.Exception -> L18
                com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11     // Catch: java.lang.Exception -> L18
                goto Lc7
            Lb3:
                r11 = r5
                goto Lc7
            Lb5:
                Xa.q r1 = Xa.q.f26161a     // Catch: java.lang.Exception -> L66
                r10.f50432b = r11     // Catch: java.lang.Exception -> L66
                r10.f50431a = r4     // Catch: java.lang.Exception -> L66
                java.io.Serializable r10 = r1.b(r4, r10)     // Catch: java.lang.Exception -> L66
                if (r10 != r0) goto Lc2
            Lc1:
                return r0
            Lc2:
                r9 = r11
                r11 = r10
                r10 = r9
            Lc5:
                com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11     // Catch: java.lang.Exception -> L18
            Lc7:
                if (r11 == 0) goto Lda
                java.util.Map r11 = r11.getRelationships()     // Catch: java.lang.Exception -> L18
                if (r11 == 0) goto Lda
                java.lang.String r0 = com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$getRelationshipKey$p(r2)     // Catch: java.lang.Exception -> L18
                java.lang.Object r11 = r11.get(r0)     // Catch: java.lang.Exception -> L18
                com.apple.android.music.mediaapi.models.internals.Relationship r11 = (com.apple.android.music.mediaapi.models.internals.Relationship) r11     // Catch: java.lang.Exception -> L18
                goto Ldb
            Lda:
                r11 = r5
            Ldb:
                if (r11 == 0) goto Le2
                java.lang.String r0 = r11.getNext()     // Catch: java.lang.Exception -> L18
                goto Le3
            Le2:
                r0 = r5
            Le3:
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$setNextPageUrl$p(r2, r0)     // Catch: java.lang.Exception -> L18
                if (r11 == 0) goto Lf3
                com.apple.android.music.mediaapi.models.MediaEntity[] r11 = r11.getEntities()     // Catch: java.lang.Exception -> L18
                if (r11 == 0) goto Lf3
                java.util.List r11 = p042bi.n.m0(r11)     // Catch: java.lang.Exception -> L18
                goto Lf4
            Lf3:
                r11 = r5
            Lf4:
                if (r11 != 0) goto Lf8
                bi.x r11 = p042bi.x.f36258a     // Catch: java.lang.Exception -> L18
            Lf8:
                boolean r0 = com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$isPeople$p(r2)     // Catch: java.lang.Exception -> L18
                if (r0 == 0) goto L110
                java.util.List r0 = com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$getPeople$p(r2)     // Catch: java.lang.Exception -> L18
                r0.clear()     // Catch: java.lang.Exception -> L18
                java.util.List r0 = com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$getPeopleEntities$p(r2)     // Catch: java.lang.Exception -> L18
                r0.clear()     // Catch: java.lang.Exception -> L18
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$addPeople(r2, r11)     // Catch: java.lang.Exception -> L18
                goto L120
            L110:
                java.util.List r0 = com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$getContent$p(r2)     // Catch: java.lang.Exception -> L18
                r0.clear()     // Catch: java.lang.Exception -> L18
                java.util.List r0 = com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$getContent$p(r2)     // Catch: java.lang.Exception -> L18
                java.util.Collection r11 = (java.util.Collection) r11     // Catch: java.lang.Exception -> L18
                r0.addAll(r11)     // Catch: java.lang.Exception -> L18
            L120:
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$publish(r2)     // Catch: java.lang.Exception -> L18
                androidx.lifecycle.MutableLiveData r11 = r2.getPageResponse()     // Catch: java.lang.Exception -> L18
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0     // Catch: java.lang.Exception -> L18
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS     // Catch: java.lang.Exception -> L18
                r0.<init>(r1, r5, r5)     // Catch: java.lang.Exception -> L18
                r11.postValue(r0)     // Catch: java.lang.Exception -> L18
                goto L155
            L132:
                com.apple.android.music.collection.mediaapi.viewmodel.x r0 = new com.apple.android.music.collection.mediaapi.viewmodel.x
                r1 = 3
                r0.<init>(r1)
                C3.C0984b.i(r10, r0)
                androidx.lifecycle.MutableLiveData r10 = com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$get_uiState$p(r2)
                com.apple.android.music.social.viewmodel.c$c r0 = new com.apple.android.music.social.viewmodel.c$c
                r0.<init>(r11)
                r10.postValue(r0)
                androidx.lifecycle.MutableLiveData r10 = r2.getPageResponse()
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
                r0.<init>(r1, r5, r11)
                r10.postValue(r0)
            L155:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$loadMore$1", f = "SocialProfileRoomViewModel.kt", l = {154}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f50435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f50437d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel f50438e;

        public c(java.lang.String r1, com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.c> r3) {
                r0 = this;
                r0.f50437d = r1
                r0.f50438e = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$c r0 = new com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$c
                java.lang.String r1 = r2.f50437d
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r2 = r2.f50438e
                r0.<init>(r1, r2, r4)
                r0.f50436c = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$c r0 = (com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f50435b
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r2 = r9.f50438e
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 != r4) goto L16
                int r1 = r9.f50434a
                java.lang.Object r5 = r9.f50436c
                Nj.G r5 = (Nj.G) r5
                p020ai.r.b(r10)     // Catch: java.lang.Exception -> L90
                goto L4a
            L16:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1e:
                p020ai.r.b(r10)
                java.lang.Object r10 = r9.f50436c
                Nj.G r10 = (Nj.G) r10
                java.lang.String r1 = r9.f50437d
                r5 = r10
                r10 = r1
                r1 = r3
                r6 = r1
            L2b:
                if (r6 != 0) goto L89
                r6 = 5
                if (r1 >= r6) goto L89
                if (r10 != 0) goto L33
                goto L89
            L33:
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r6 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion     // Catch: java.lang.Exception -> L90
                w9.a r6 = r6.getMediaApi()     // Catch: java.lang.Exception -> L90
                java.util.Map r7 = com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$nextPageQueryParams(r2, r10)     // Catch: java.lang.Exception -> L90
                r9.f50436c = r5     // Catch: java.lang.Exception -> L90
                r9.f50434a = r1     // Catch: java.lang.Exception -> L90
                r9.f50435b = r4     // Catch: java.lang.Exception -> L90
                java.lang.Object r10 = r6.T(r9, r10, r7)     // Catch: java.lang.Exception -> L90
                if (r10 != r0) goto L4a
                return r0
            L4a:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r10     // Catch: java.lang.Exception -> L90
                int r1 = r1 + r4
                r6 = 0
                if (r10 == 0) goto L55
                java.lang.String r7 = r10.getNext()     // Catch: java.lang.Exception -> L90
                goto L56
            L55:
                r7 = r6
            L56:
                if (r10 == 0) goto L62
                com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r10.getData()     // Catch: java.lang.Exception -> L90
                if (r10 == 0) goto L62
                java.util.List r6 = p042bi.n.m0(r10)     // Catch: java.lang.Exception -> L90
            L62:
                if (r6 != 0) goto L66
                bi.x r6 = p042bi.x.f36258a     // Catch: java.lang.Exception -> L90
            L66:
                boolean r10 = com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$isPeople$p(r2)     // Catch: java.lang.Exception -> L90
                if (r10 == 0) goto L72
                boolean r10 = com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$addPeople(r2, r6)     // Catch: java.lang.Exception -> L90
                r6 = r10
                goto L87
            L72:
                java.util.List r10 = com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$getContent$p(r2)     // Catch: java.lang.Exception -> L90
                r8 = r6
                java.util.Collection r8 = (java.util.Collection) r8     // Catch: java.lang.Exception -> L90
                r10.addAll(r8)     // Catch: java.lang.Exception -> L90
                java.util.Collection r6 = (java.util.Collection) r6     // Catch: java.lang.Exception -> L90
                boolean r10 = r6.isEmpty()     // Catch: java.lang.Exception -> L90
                if (r10 != 0) goto L86
                r6 = r4
                goto L87
            L86:
                r6 = r3
            L87:
                r10 = r7
                goto L2b
            L89:
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$setNextPageUrl$p(r2, r10)     // Catch: java.lang.Exception -> L90
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$publish(r2)     // Catch: java.lang.Exception -> L90
                goto L99
            L90:
                K.V0 r9 = new K.V0
                r10 = 6
                r9.<init>(r10)
                C3.C0984b.i(r5, r9)
            L99:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$toggleFollow$1", f = "SocialProfileRoomViewModel.kt", l = {191, 192, 193}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f50441c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p079db.g f50442d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f50443e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel f50444f;

        public d(boolean r1, p079db.g r2, boolean r3, com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r4, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.d> r5) {
                r0 = this;
                r0.f50441c = r1
                r0.f50442d = r2
                r0.f50443e = r3
                r0.f50444f = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$d r0 = new com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$d
                boolean r3 = r6.f50443e
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r4 = r6.f50444f
                boolean r1 = r6.f50441c
                db.g r2 = r6.f50442d
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.f50440b = r7
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$d r0 = (com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f50439a
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L30
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                java.lang.Object r0 = r6.f50440b
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r7)     // Catch: java.lang.Exception -> Lb0
                goto L88
            L18:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L20:
                java.lang.Object r0 = r6.f50440b
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r7)     // Catch: java.lang.Exception -> Lb0
                goto L70
            L28:
                java.lang.Object r0 = r6.f50440b
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r7)     // Catch: java.lang.Exception -> Lb0
                goto L56
            L30:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f50440b
                Nj.G r7 = (Nj.G) r7
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion     // Catch: java.lang.Exception -> L59
                w9.a r1 = r1.getMediaApi()     // Catch: java.lang.Exception -> L59
                boolean r5 = r6.f50441c     // Catch: java.lang.Exception -> L59
                if (r5 == 0) goto L5b
                db.g r2 = r6.f50442d     // Catch: java.lang.Exception -> L59
                java.lang.String r2 = r2.f56715a     // Catch: java.lang.Exception -> L59
                java.util.List r2 = Bd.c.l(r2)     // Catch: java.lang.Exception -> L59
                r6.f50440b = r7     // Catch: java.lang.Exception -> L59
                r6.f50439a = r4     // Catch: java.lang.Exception -> L59
                java.lang.Object r1 = r1.a0(r2, r6)     // Catch: java.lang.Exception -> L59
                if (r1 != r0) goto L54
                goto L85
            L54:
                r0 = r7
                r7 = r1
            L56:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7     // Catch: java.lang.Exception -> Lb0
                goto L8a
            L59:
                r0 = r7
                goto Lb0
            L5b:
                boolean r5 = r6.f50443e     // Catch: java.lang.Exception -> L59
                if (r5 == 0) goto L73
                db.g r2 = r6.f50442d     // Catch: java.lang.Exception -> L59
                java.lang.String r2 = r2.f56715a     // Catch: java.lang.Exception -> L59
                r6.f50440b = r7     // Catch: java.lang.Exception -> L59
                r6.f50439a = r3     // Catch: java.lang.Exception -> L59
                java.lang.Object r1 = r1.p0(r2, r6)     // Catch: java.lang.Exception -> L59
                if (r1 != r0) goto L6e
                goto L85
            L6e:
                r0 = r7
                r7 = r1
            L70:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7     // Catch: java.lang.Exception -> Lb0
                goto L8a
            L73:
                db.g r3 = r6.f50442d     // Catch: java.lang.Exception -> L59
                java.lang.String r3 = r3.f56715a     // Catch: java.lang.Exception -> L59
                java.util.List r3 = Bd.c.l(r3)     // Catch: java.lang.Exception -> L59
                r6.f50440b = r7     // Catch: java.lang.Exception -> L59
                r6.f50439a = r2     // Catch: java.lang.Exception -> L59
                java.lang.Object r1 = r1.c0(r3, r6)     // Catch: java.lang.Exception -> L59
                if (r1 != r0) goto L86
            L85:
                return r0
            L86:
                r0 = r7
                r7 = r1
            L88:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7     // Catch: java.lang.Exception -> Lb0
            L8a:
                boolean r1 = O2.j.i(r7)     // Catch: java.lang.Exception -> Lb0
                if (r1 != 0) goto La5
                db.g r1 = r6.f50442d     // Catch: java.lang.Exception -> Lb0
                Sb.K r2 = new Sb.K     // Catch: java.lang.Exception -> Lb0
                r3 = 4
                r2.<init>(r1, r3, r7)     // Catch: java.lang.Exception -> Lb0
                C3.C0984b.i(r0, r2)     // Catch: java.lang.Exception -> Lb0
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r7 = r6.f50444f     // Catch: java.lang.Exception -> Lb0
                db.g r1 = r6.f50442d     // Catch: java.lang.Exception -> Lb0
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$revertFollowState(r7, r1)     // Catch: java.lang.Exception -> Lb0
                kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> Lb0
                return r6
            La5:
                p202ja.T0.n(r4)     // Catch: java.lang.Exception -> Lb0
                Xa.q r7 = Xa.q.f26161a     // Catch: java.lang.Exception -> Lb0
                r7.getClass()     // Catch: java.lang.Exception -> Lb0
                Xa.q.f26167g = r4     // Catch: java.lang.Exception -> Lb0
                goto Lc2
            Lb0:
                db.g r7 = r6.f50442d
                F7.p r1 = new F7.p
                r2 = 4
                r1.<init>(r7, r2)
                C3.C0984b.i(r0, r1)
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r7 = r6.f50444f
                db.g r6 = r6.f50442d
                com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.access$revertFollowState(r7, r6)
            Lc2:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    static {
            com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$a r0 = new com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$a
            r0.<init>()
            com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.Companion = r0
            return
    }

    public SocialProfileRoomViewModel(com.apple.android.music.figarometrics.events.PageRenderEvent r2) {
            r1 = this;
            java.lang.String r0 = "metricsPageRenderEvent"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.people = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.peopleEntities = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.content = r2
            androidx.lifecycle.MutableLiveData r2 = new androidx.lifecycle.MutableLiveData
            com.apple.android.music.social.viewmodel.c$d r0 = com.apple.android.music.social.viewmodel.c.d.f50517a
            r2.<init>(r0)
            r1._uiState = r2
            r1.uiState = r2
            return
    }

    public static final /* synthetic */ boolean access$addPeople(com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r0, java.util.List r1) {
            boolean r0 = r0.addPeople(r1)
            return r0
    }

    public static final /* synthetic */ java.util.List access$getContent$p(com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r0) {
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.content
            return r0
    }

    public static final /* synthetic */ java.util.List access$getPeople$p(com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r0) {
            java.util.List<db.g> r0 = r0.people
            return r0
    }

    public static final /* synthetic */ java.util.List access$getPeopleEntities$p(com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r0) {
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.peopleEntities
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getProfileId$p(com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r0) {
            java.lang.String r0 = r0.profileId
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getRelationshipKey$p(com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r0) {
            java.lang.String r0 = r0.relationshipKey
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_uiState$p(com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.social.viewmodel.c> r0 = r0._uiState
            return r0
    }

    public static final /* synthetic */ boolean access$isPeople$p(com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r0) {
            boolean r0 = r0.isPeople
            return r0
    }

    public static final /* synthetic */ java.util.Map access$nextPageQueryParams(com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r0, java.lang.String r1) {
            java.util.Map r0 = r0.nextPageQueryParams(r1)
            return r0
    }

    public static final /* synthetic */ void access$publish(com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r0) {
            r0.publish()
            return
    }

    public static final /* synthetic */ void access$revertFollowState(com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r0, p079db.g r1) {
            r0.revertFollowState(r1)
            return
    }

    public static final /* synthetic */ void access$setNextPageUrl$p(com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r0, java.lang.String r1) {
            r0.nextPageUrl = r1
            return
    }

    private final boolean addPeople(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r6) {
            r5 = this;
            java.util.List<db.g> r0 = r5.people
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        Ld:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1f
            java.lang.Object r2 = r0.next()
            db.g r2 = (p079db.g) r2
            java.lang.String r2 = r2.f56715a
            r1.add(r2)
            goto Ld
        L1f:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
            r0 = 0
        L26:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L4e
            java.lang.Object r2 = r6.next()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            db.g r3 = r5.toRoomPerson(r2)
            if (r3 != 0) goto L39
            goto L26
        L39:
            java.lang.String r4 = r3.f56715a
            boolean r4 = r1.add(r4)
            if (r4 != 0) goto L42
            goto L26
        L42:
            java.util.List<db.g> r0 = r5.people
            r0.add(r3)
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r5.peopleEntities
            r0.add(r2)
            r0 = 1
            goto L26
        L4e:
            return r0
    }

    public static /* synthetic */ java.lang.String b(java.lang.String r0) {
            java.lang.String r0 = toRoomPerson$lambda$4(r0)
            return r0
    }

    public static /* synthetic */ java.lang.String c(java.lang.String r0, java.lang.String r1) {
            java.lang.String r0 = toRoomPerson$lambda$6$lambda$5(r0, r1)
            return r0
    }

    private final java.util.Map<java.lang.String, java.lang.String> nextPageQueryParams(java.lang.String r3) {
            r2 = this;
            boolean r2 = r2.isPeople
            bi.y r0 = p042bi.y.f36259a
            if (r2 != 0) goto L7
            goto L10
        L7:
            r2 = 0
            java.lang.String r1 = "extend="
            boolean r2 = Gj.A.F(r3, r1, r2)
            if (r2 == 0) goto L11
        L10:
            return r0
        L11:
            java.lang.String r2 = "extend"
            java.lang.String r3 = "followState"
            java.util.Map r2 = F9.d.a(r2, r3)
            return r2
    }

    private final void publish() {
            r3 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.social.viewmodel.c> r0 = r3._uiState
            boolean r1 = r3.isPeople
            if (r1 == 0) goto L11
            java.util.List<db.g> r1 = r3.people
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L11
            com.apple.android.music.social.viewmodel.c$b r3 = com.apple.android.music.social.viewmodel.c.b.f50515a
            goto L45
        L11:
            boolean r1 = r3.isPeople
            if (r1 == 0) goto L2c
            com.apple.android.music.social.viewmodel.c$e r1 = new com.apple.android.music.social.viewmodel.c$e
            java.util.List<db.g> r2 = r3.people
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.List r2 = p042bi.v.M0(r2)
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r3 = r3.peopleEntities
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.List r3 = p042bi.v.M0(r3)
            r1.<init>(r2, r3)
        L2a:
            r3 = r1
            goto L45
        L2c:
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r3.content
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L37
            com.apple.android.music.social.viewmodel.c$b r3 = com.apple.android.music.social.viewmodel.c.b.f50515a
            goto L45
        L37:
            com.apple.android.music.social.viewmodel.c$a r1 = new com.apple.android.music.social.viewmodel.c$a
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r3 = r3.content
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.List r3 = p042bi.v.M0(r3)
            r1.<init>(r3)
            goto L2a
        L45:
            r0.postValue(r3)
            return
    }

    private final java.lang.String relationshipKeyFor(java.lang.String r1) {
            r0 = this;
            if (r1 == 0) goto L3a
            int r0 = r1.hashCode()
            switch(r0) {
                case -1841180946: goto L2e;
                case -1841180543: goto L22;
                case -780207821: goto L16;
                case -177953459: goto La;
                default: goto L9;
            }
        L9:
            goto L3a
        La:
            java.lang.String r0 = "USER_PLAYLISTS"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L13
            goto L3a
        L13:
            java.lang.String r0 = "shared-playlists"
            return r0
        L16:
            java.lang.String r0 = "USER_ENGAGEMENT"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L1f
            goto L3a
        L1f:
            java.lang.String r0 = "listening-to"
            return r0
        L22:
            java.lang.String r0 = "USER_FOLLOWERS"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L2b
            goto L3a
        L2b:
            java.lang.String r0 = "followers"
            return r0
        L2e:
            java.lang.String r0 = "USER_FOLLOWEES"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L37
            goto L3a
        L37:
            java.lang.String r0 = "followees"
            return r0
        L3a:
            r0 = 0
            return r0
    }

    private final void revertFollowState(p079db.g r5) {
            r4 = this;
            java.util.List<db.g> r0 = r4.people
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L7:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L21
            java.lang.Object r2 = r0.next()
            db.g r2 = (p079db.g) r2
            java.lang.String r2 = r2.f56715a
            java.lang.String r3 = r5.f56715a
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L1e
            goto L22
        L1e:
            int r1 = r1 + 1
            goto L7
        L21:
            r1 = -1
        L22:
            if (r1 < 0) goto L38
            java.util.List<db.g> r0 = r4.people
            java.lang.Object r2 = r0.get(r1)
            db.g r2 = (p079db.g) r2
            com.apple.android.music.model.SocialProfileStatus r5 = r5.f56720f
            db.g r5 = p079db.g.a(r2, r5)
            r0.set(r1, r5)
            r4.publish()
        L38:
            return
    }

    private final p079db.g toRoomPerson(com.apple.android.music.mediaapi.models.MediaEntity r8) {
            r7 = this;
            java.lang.String r1 = r8.getId()
            r7 = 0
            if (r1 != 0) goto L8
            return r7
        L8:
            boolean r0 = P0.o.l(r8)
            if (r0 != 0) goto L18
            O4.u r0 = new O4.u
            r2 = 6
            r0.<init>(r1, r2)
            C3.C0984b.i(r8, r0)
            return r7
        L18:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r8.getAttributes()
            if (r0 == 0) goto L36
            java.lang.String r2 = r0.getFollowState()
            if (r2 == 0) goto L36
            com.apple.android.music.model.SocialProfileStatus r2 = com.apple.android.music.model.SocialProfileStatus.fromString(r2)     // Catch: java.lang.Exception -> L29
            goto L33
        L29:
            com.apple.android.music.library.fragments.N r3 = new com.apple.android.music.library.fragments.N
            r4 = 1
            r3.<init>(r2, r4, r1)
            C3.C0984b.i(r8, r3)
            r2 = r7
        L33:
            r6 = r2
        L34:
            r2 = r0
            goto L38
        L36:
            r6 = r7
            goto L34
        L38:
            db.g r0 = new db.g
            java.lang.String r3 = r8.getTitle()
            if (r3 != 0) goto L42
            java.lang.String r3 = ""
        L42:
            if (r2 == 0) goto L48
            java.lang.String r7 = r2.getHandle()
        L48:
            java.lang.String r4 = r8.getImageUrl()
            if (r2 == 0) goto L5c
            java.lang.Boolean r8 = r2.isPrivate()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r8 = kotlin.jvm.internal.l.c(r8, r2)
        L58:
            r5 = r8
            r2 = r3
            r3 = r7
            goto L5e
        L5c:
            r8 = 0
            goto L58
        L5e:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    private static final java.lang.String toRoomPerson$lambda$4(java.lang.String r2) {
            java.lang.String r0 = "Skipping social profile "
            java.lang.String r1 = " with no name or handle"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            return r2
    }

    private static final java.lang.String toRoomPerson$lambda$6$lambda$5(java.lang.String r2, java.lang.String r3) {
            java.lang.String r0 = "Unrecognized followState '"
            java.lang.String r1 = "' for profile "
            java.lang.String r2 = J4.C1480w1.d(r0, r2, r1, r3)
            return r2
    }

    public final androidx.lifecycle.H<com.apple.android.music.social.viewmodel.c> getUiState() {
            r0 = this;
            androidx.lifecycle.H<com.apple.android.music.social.viewmodel.c> r0 = r0.uiState
            return r0
    }

    public final void init(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.moduleType = r1
            r0.profileId = r2
            java.lang.String r2 = r0.relationshipKeyFor(r1)
            r0.relationshipKey = r2
            java.lang.String r2 = "USER_FOLLOWERS"
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            if (r2 != 0) goto L1d
            java.lang.String r2 = "USER_FOLLOWEES"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L1b
            goto L1d
        L1b:
            r1 = 0
            goto L1e
        L1d:
            r1 = 1
        L1e:
            r0.isPeople = r1
            return
    }

    public final void load() {
            r4 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.social.viewmodel.c> r0 = r4._uiState
            com.apple.android.music.social.viewmodel.c$d r1 = com.apple.android.music.social.viewmodel.c.d.f50517a
            r0.postValue(r1)
            androidx.lifecycle.MutableLiveData r0 = r4.getPageResponse()
            com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.LOADING
            r3 = 0
            r1.<init>(r2, r3, r3)
            r0.postValue(r1)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$b r1 = new com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$b
            r1.<init>(r4, r3)
            r4 = 3
            Nj.C1699g.c(r0, r3, r3, r1, r4)
            return
    }

    public final void loadMore() {
            r4 = this;
            java.lang.String r0 = r4.nextPageUrl
            if (r0 != 0) goto L5
            return
        L5:
            r1 = 0
            r4.nextPageUrl = r1
            u3.a r2 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$c r3 = new com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$c
            r3.<init>(r0, r4, r1)
            r4 = 3
            Nj.C1699g.c(r2, r1, r1, r3, r4)
            return
    }

    public final int titleRes() {
            r1 = this;
            java.lang.String r1 = r1.moduleType
            if (r1 == 0) goto L39
            int r0 = r1.hashCode()
            switch(r0) {
                case -1841180946: goto L2c;
                case -1841180543: goto L26;
                case -780207821: goto L19;
                case -177953459: goto Lc;
                default: goto Lb;
            }
        Lb:
            goto L39
        Lc:
            java.lang.String r0 = "USER_PLAYLISTS"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L15
            goto L39
        L15:
            r1 = 2132019883(0x7f140aab, float:1.9678113E38)
            return r1
        L19:
            java.lang.String r0 = "USER_ENGAGEMENT"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L22
            goto L39
        L22:
            r1 = 2132019867(0x7f140a9b, float:1.967808E38)
            return r1
        L26:
            java.lang.String r0 = "USER_FOLLOWERS"
            r1.equals(r0)
            goto L39
        L2c:
            java.lang.String r0 = "USER_FOLLOWEES"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L35
            goto L39
        L35:
            r1 = 2132019863(0x7f140a97, float:1.9678073E38)
            return r1
        L39:
            r1 = 2132019862(0x7f140a96, float:1.967807E38)
            return r1
    }

    public final void toggleFollow(p079db.g r12) {
            r11 = this;
            java.lang.String r0 = "person"
            kotlin.jvm.internal.l.g(r12, r0)
            java.util.List<db.g> r0 = r11.people
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = r1
        Ld:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L27
            java.lang.Object r3 = r0.next()
            db.g r3 = (p079db.g) r3
            java.lang.String r3 = r3.f56715a
            java.lang.String r4 = r12.f56715a
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L24
            goto L28
        L24:
            int r2 = r2 + 1
            goto Ld
        L27:
            r2 = -1
        L28:
            if (r2 >= 0) goto L2b
            return
        L2b:
            com.apple.android.music.model.SocialProfileStatus r0 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOW_REQUESTED
            r3 = 1
            com.apple.android.music.model.SocialProfileStatus r4 = r12.f56720f
            if (r4 != r0) goto L34
            r6 = r3
            goto L35
        L34:
            r6 = r1
        L35:
            com.apple.android.music.model.SocialProfileStatus r5 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOWING
            if (r4 == r5) goto L3e
            if (r6 == 0) goto L3c
            goto L3e
        L3c:
            r8 = r1
            goto L3f
        L3e:
            r8 = r3
        L3f:
            if (r8 == 0) goto L44
            com.apple.android.music.model.SocialProfileStatus r0 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NOT_FOLLOWING
            goto L4a
        L44:
            boolean r1 = r12.f56719e
            if (r1 == 0) goto L49
            goto L4a
        L49:
            r0 = r5
        L4a:
            java.util.List<db.g> r1 = r11.people
            db.g r0 = p079db.g.a(r12, r0)
            r1.set(r2, r0)
            r11.publish()
            u3.a r0 = androidx.lifecycle.c0.a(r11)
            com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$d r5 = new com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$d
            r10 = 0
            r9 = r11
            r7 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            r11 = 3
            r12 = 0
            Nj.C1699g.c(r0, r12, r12, r5, r11)
            return
    }
}
