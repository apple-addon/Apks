package com.apple.android.music.newtab;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R$\u0010'\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R#\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0006¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u0010\u0015\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/apple/android/music/newtab/NewTabViewModel;", "Landroidx/lifecycle/b0;", "LO9/f;", "dataSource", "<init>", "(LO9/f;)V", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "editorialElements", "prepareMainContentData", "(Ljava/util/List;)Ljava/util/List;", "element", "", "isEditorialIncluded", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "", "fcKind", "isValidFcKind", "(I)Z", "", "reload", "()V", "LO9/f;", "LPj/h;", "loadPage", "LPj/h;", "Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;", "fcStructureTypeAdapter", "Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;", "", "pageId", "Ljava/lang/String;", "getPageId", "()Ljava/lang/String;", "setPageId", "(Ljava/lang/String;)V", "pageRecoId", "getPageRecoId", "setPageRecoId", "rootUrl", "getRootUrl", "setRootUrl", "LQj/x0;", "Lcom/apple/android/music/newtab/f;", "newTabUiStateFlow", "LQj/x0;", "getNewTabUiStateFlow", "()LQj/x0;", "getNewTabUiStateFlow$annotations", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewTabViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    private final O9.f dataSource;
    private final com.apple.android.music.typeadapter.FcStructureTypeAdapter fcStructureTypeAdapter;
    private final Pj.h<kotlin.Unit> loadPage;
    private final Qj.x0<com.apple.android.music.newtab.f> newTabUiStateFlow;
    private java.lang.String pageId;
    private java.lang.String pageRecoId;
    private java.lang.String rootUrl;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.newtab.NewTabViewModel$newTabUiStateFlow$1", f = "NewTabViewModel.kt", l = {61}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.newtab.NewTabViewModel f45655b;

        public a(com.apple.android.music.newtab.NewTabViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.newtab.NewTabViewModel.a> r2) {
                r0 = this;
                r0.f45655b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.newtab.NewTabViewModel$a r1 = new com.apple.android.music.newtab.NewTabViewModel$a
                com.apple.android.music.newtab.NewTabViewModel r0 = r0.f45655b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.newtab.NewTabViewModel$a r0 = (com.apple.android.music.newtab.NewTabViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f45654a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.newtab.NewTabViewModel r4 = r3.f45655b
                Pj.h r4 = com.apple.android.music.newtab.NewTabViewModel.access$getLoadPage$p(r4)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r3.f45654a = r2
                java.lang.Object r3 = r4.I(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.newtab.NewTabViewModel$newTabUiStateFlow$2", f = "NewTabViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<kotlin.Unit, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {
        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.newtab.NewTabViewModel$b r0 = new com.apple.android.music.newtab.NewTabViewModel$b
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(kotlin.Unit r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                kotlin.Unit r1 = (kotlin.Unit) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.newtab.NewTabViewModel$b r0 = (com.apple.android.music.newtab.NewTabViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r1) {
                r0 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r1)
                lb.b r0 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
                boolean r0 = r0.isLoggedIn()
                if (r0 == 0) goto L20
                Qb.a r0 = Qb.a.f15781a
                r0.getClass()
                boolean r0 = Qb.a.j()
                if (r0 == 0) goto L20
                r0 = 1
                goto L21
            L20:
                r0 = 0
            L21:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.newtab.NewTabViewModel$newTabUiStateFlow$3", f = "NewTabViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.q<java.lang.Boolean, java.lang.String, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f45656a;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f45657a = null;

            static {
                    com.apple.android.music.utils.x[] r0 = com.apple.android.music.utils.EnumC4182x.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.android.music.utils.x r1 = com.apple.android.music.utils.EnumC4182x.NOT_CIP_ELIGIBLE     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.android.music.utils.x r1 = com.apple.android.music.utils.EnumC4182x.CIP_ELIGIBLE     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.android.music.utils.x r1 = com.apple.android.music.utils.EnumC4182x.CIP_CHECK_IN_PROGRESS     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.android.music.utils.x r1 = com.apple.android.music.utils.EnumC4182x.HAS_CIP_LINKED_INDICATOR     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    com.apple.android.music.newtab.NewTabViewModel.c.a.f45657a = r0
                    return
            }
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(java.lang.Boolean r1, java.lang.String r2, kotlin.coroutines.Continuation<? super java.lang.Boolean> r3) {
                r0 = this;
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r0 = r1.booleanValue()
                java.lang.String r2 = (java.lang.String) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.newtab.NewTabViewModel$c r1 = new com.apple.android.music.newtab.NewTabViewModel$c
                r2 = 3
                r1.<init>(r2, r3)
                r1.f45656a = r0
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                boolean r1 = r1.f45656a
                com.apple.android.music.utils.x r2 = com.apple.android.music.utils.C4153i.s()
                int[] r0 = com.apple.android.music.newtab.NewTabViewModel.c.a.f45657a
                int r2 = r2.ordinal()
                r2 = r0[r2]
                r0 = 1
                if (r2 == r0) goto L26
                r1 = 2
                if (r2 == r1) goto L2a
                r1 = 3
                if (r2 == r1) goto L2a
                r1 = 4
                if (r2 != r1) goto L20
                goto L2a
            L20:
                ai.n r1 = new ai.n
                r1.<init>()
                throw r1
            L26:
                if (r1 == 0) goto L29
                goto L2a
            L29:
                r0 = 0
            L2a:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.newtab.NewTabViewModel$newTabUiStateFlow$4$1", f = "NewTabViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<com.apple.android.music.mediaapi.repository.MediaApiResponse, kotlin.coroutines.Continuation<? super com.apple.android.music.newtab.f>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f45658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.newtab.NewTabViewModel f45659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f45660c;

        public d(com.apple.android.music.newtab.NewTabViewModel r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.newtab.NewTabViewModel.d> r3) {
                r0 = this;
                r0.f45659b = r1
                r0.f45660c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.newtab.NewTabViewModel$d r0 = new com.apple.android.music.newtab.NewTabViewModel$d
                com.apple.android.music.newtab.NewTabViewModel r1 = r2.f45659b
                boolean r2 = r2.f45660c
                r0.<init>(r1, r2, r4)
                r0.f45658a = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, kotlin.coroutines.Continuation<? super com.apple.android.music.newtab.f> r2) {
                r0 = this;
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.newtab.NewTabViewModel$d r0 = (com.apple.android.music.newtab.NewTabViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f45658a
                com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7
                r0 = 0
                if (r7 == 0) goto L1f
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r7.getData()
                if (r1 == 0) goto L1f
                java.lang.Object r1 = p042bi.n.S(r1)
                com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
                if (r1 == 0) goto L1f
                java.lang.String r1 = r1.getId()
                goto L20
            L1f:
                r1 = r0
            L20:
                com.apple.android.music.newtab.NewTabViewModel r2 = r6.f45659b
                r2.setPageId(r1)
                if (r7 == 0) goto L38
                com.apple.android.music.mediaapi.models.internals.Meta r1 = r7.getMeta()
                if (r1 == 0) goto L38
                com.apple.android.music.mediaapi.models.internals.Metrics r1 = r1.getMetrics()
                if (r1 == 0) goto L38
                java.lang.String r1 = r1.getRecoId()
                goto L39
            L38:
                r1 = r0
            L39:
                r2.setPageRecoId(r1)
                if (r7 == 0) goto Lcf
                com.apple.android.music.mediaapi.models.Error[] r1 = r7.getErrors()
                if (r1 == 0) goto L47
                int r1 = r1.length
                if (r1 != 0) goto Lcf
            L47:
                com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getData()
                if (r7 == 0) goto L54
                java.lang.Object r7 = p042bi.n.S(r7)
                com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
                goto L55
            L54:
                r7 = r0
            L55:
                if (r7 == 0) goto L5d
                java.lang.String r1 = r7.getUrl()
                if (r1 != 0) goto L65
            L5d:
                if (r7 == 0) goto L64
                java.lang.String r1 = r7.getHref()
                goto L65
            L64:
                r1 = r0
            L65:
                r2.setRootUrl(r1)
                if (r7 == 0) goto L87
                java.util.Map r7 = r7.getRelationships()
                if (r7 == 0) goto L87
                java.lang.String r1 = "tabs"
                java.lang.Object r7 = r7.get(r1)
                com.apple.android.music.mediaapi.models.internals.Relationship r7 = (com.apple.android.music.mediaapi.models.internals.Relationship) r7
                if (r7 == 0) goto L87
                com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getEntities()
                if (r7 == 0) goto L87
                java.lang.Object r7 = p042bi.n.S(r7)
                com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
                goto L88
            L87:
                r7 = r0
            L88:
                if (r7 == 0) goto L9f
                java.util.Map r7 = r7.getRelationships()
                if (r7 == 0) goto L9f
                java.lang.String r1 = "children"
                java.lang.Object r7 = r7.get(r1)
                com.apple.android.music.mediaapi.models.internals.Relationship r7 = (com.apple.android.music.mediaapi.models.internals.Relationship) r7
                if (r7 == 0) goto L9f
                com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getEntities()
                goto La0
            L9f:
                r7 = r0
            La0:
                if (r7 == 0) goto Lc9
                int r1 = r7.length
                if (r1 != 0) goto La6
                goto Lc9
            La6:
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                int r1 = r7.length
                r3 = 0
            Lad:
                if (r3 >= r1) goto Lbd
                r4 = r7[r3]
                boolean r5 = com.apple.android.music.newtab.NewTabViewModel.access$isEditorialIncluded(r2, r4)
                if (r5 == 0) goto Lba
                r0.add(r4)
            Lba:
                int r3 = r3 + 1
                goto Lad
            Lbd:
                com.apple.android.music.newtab.f$c r7 = new com.apple.android.music.newtab.f$c
                boolean r6 = r6.f45660c
                java.util.List r0 = com.apple.android.music.newtab.NewTabViewModel.access$prepareMainContentData(r2, r0)
                r7.<init>(r0, r6)
                return r7
            Lc9:
                com.apple.android.music.newtab.f$a r6 = new com.apple.android.music.newtab.f$a
                r6.<init>(r0)
                return r6
            Lcf:
                com.apple.android.music.newtab.f$a r6 = new com.apple.android.music.newtab.f$a
                if (r7 == 0) goto Ldd
                com.apple.android.music.mediaapi.models.Error[] r7 = r7.getErrors()
                if (r7 == 0) goto Ldd
                java.util.List r0 = p042bi.n.m0(r7)
            Ldd:
                r6.<init>(r0)
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.newtab.NewTabViewModel$reload$1", f = "NewTabViewModel.kt", l = {125}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.newtab.NewTabViewModel f45662b;

        public e(com.apple.android.music.newtab.NewTabViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.newtab.NewTabViewModel.e> r2) {
                r0 = this;
                r0.f45662b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.newtab.NewTabViewModel$e r1 = new com.apple.android.music.newtab.NewTabViewModel$e
                com.apple.android.music.newtab.NewTabViewModel r0 = r0.f45662b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.newtab.NewTabViewModel$e r0 = (com.apple.android.music.newtab.NewTabViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f45661a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.newtab.NewTabViewModel r4 = r3.f45662b
                Pj.h r4 = com.apple.android.music.newtab.NewTabViewModel.access$getLoadPage$p(r4)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r3.f45661a = r2
                java.lang.Object r3 = r4.I(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.newtab.NewTabViewModel$special$$inlined$flatMapLatest$1", f = "NewTabViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.newtab.f>, java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f45664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f45665c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.newtab.NewTabViewModel f45666d;

        public f(com.apple.android.music.newtab.NewTabViewModel r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f45666d = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.newtab.f> r2, java.lang.Boolean r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.newtab.NewTabViewModel$f r0 = new com.apple.android.music.newtab.NewTabViewModel$f
                com.apple.android.music.newtab.NewTabViewModel r1 = r1.f45666d
                r0.<init>(r1, r4)
                r0.f45664b = r2
                r0.f45665c = r3
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f45663a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L51
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                Qj.h r8 = r7.f45664b
                java.lang.Object r1 = r7.f45665c
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                com.apple.android.music.newtab.NewTabViewModel r3 = r7.f45666d
                O9.f r4 = com.apple.android.music.newtab.NewTabViewModel.access$getDataSource$p(r3)
                r4.getClass()
                O9.e r4 = new O9.e
                r5 = 2
                r6 = 0
                r4.<init>(r5, r6)
                Qj.m0 r5 = new Qj.m0
                r5.<init>(r4)
                Xj.c r4 = Nj.Y.f13596a
                Xj.b r4 = Xj.b.f26480b
                Qj.g r4 = com.apple.android.music.library3.Q0.z(r5, r4)
                com.apple.android.music.newtab.NewTabViewModel$d r5 = new com.apple.android.music.newtab.NewTabViewModel$d
                r5.<init>(r3, r1, r6)
                Rj.k r1 = com.apple.android.music.library3.Q0.C(r4, r5)
                r7.f45663a = r2
                java.lang.Object r7 = com.apple.android.music.library3.Q0.q(r8, r1, r7)
                if (r7 != r0) goto L51
                return r0
            L51:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public NewTabViewModel() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public NewTabViewModel(O9.f r5) {
            r4 = this;
            java.lang.String r0 = "dataSource"
            kotlin.jvm.internal.l.g(r5, r0)
            r4.<init>()
            r4.dataSource = r5
            r5 = -1
            r0 = 0
            r1 = 6
            Pj.c r5 = Pj.k.a(r5, r1, r0)
            r4.loadPage = r5
            com.apple.android.music.typeadapter.FcStructureTypeAdapter r1 = new com.apple.android.music.typeadapter.FcStructureTypeAdapter
            r1.<init>()
            r4.fcStructureTypeAdapter = r1
            Qj.c r5 = com.apple.android.music.library3.Q0.D(r5)
            com.apple.android.music.newtab.NewTabViewModel$a r1 = new com.apple.android.music.newtab.NewTabViewModel$a
            r1.<init>(r4, r0)
            Qj.y r2 = new Qj.y
            r2.<init>(r5, r1)
            com.apple.android.music.newtab.NewTabViewModel$b r5 = new com.apple.android.music.newtab.NewTabViewModel$b
            r1 = 2
            r5.<init>(r1, r0)
            Rj.k r5 = com.apple.android.music.library3.Q0.C(r2, r5)
            ja.a1 r1 = p202ja.a1.f60659a
            r1.getClass()
            Qj.g r1 = p202ja.a1.a()
            com.apple.android.music.newtab.NewTabViewModel$c r2 = new com.apple.android.music.newtab.NewTabViewModel$c
            r3 = 3
            r2.<init>(r3, r0)
            Qj.f0 r3 = new Qj.f0
            r3.<init>(r5, r1, r2)
            com.apple.android.music.newtab.NewTabViewModel$f r5 = new com.apple.android.music.newtab.NewTabViewModel$f
            r5.<init>(r4, r0)
            Rj.k r5 = com.apple.android.music.library3.Q0.H(r3, r5)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Qj.v0 r1 = Qj.u0.a.f16219b
            com.apple.android.music.newtab.f$b r2 = com.apple.android.music.newtab.f.b.f45676a
            Qj.l0 r5 = com.apple.android.music.library3.Q0.E(r5, r0, r1, r2)
            r4.newTabUiStateFlow = r5
            return
    }

    public NewTabViewModel(O9.f r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L9
            O9.f r1 = new O9.f
            r1.<init>()
        L9:
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ O9.f access$getDataSource$p(com.apple.android.music.newtab.NewTabViewModel r0) {
            O9.f r0 = r0.dataSource
            return r0
    }

    public static final /* synthetic */ Pj.h access$getLoadPage$p(com.apple.android.music.newtab.NewTabViewModel r0) {
            Pj.h<kotlin.Unit> r0 = r0.loadPage
            return r0
    }

    public static final /* synthetic */ boolean access$isEditorialIncluded(com.apple.android.music.newtab.NewTabViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity r1) {
            boolean r0 = r0.isEditorialIncluded(r1)
            return r0
    }

    public static final /* synthetic */ java.util.List access$prepareMainContentData(com.apple.android.music.newtab.NewTabViewModel r0, java.util.List r1) {
            java.util.List r0 = r0.prepareMainContentData(r1)
            return r0
    }

    public static /* synthetic */ void getNewTabUiStateFlow$annotations() {
            return
    }

    private final boolean isEditorialIncluded(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r2 = this;
            java.lang.String r0 = r3.getKind()
            if (r0 == 0) goto Lf
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L10
        Lf:
            r0 = 0
        L10:
            boolean r1 = r3 instanceof com.apple.android.music.mediaapi.models.EditorialElement
            if (r1 == 0) goto L2a
            if (r0 == 0) goto L2a
            int r0 = r0.intValue()
            boolean r2 = r2.isValidFcKind(r0)
            if (r2 == 0) goto L2a
            com.apple.android.music.mediaapi.models.EditorialElement r3 = (com.apple.android.music.mediaapi.models.EditorialElement) r3
            boolean r2 = r3.shouldExclude()
            if (r2 != 0) goto L2a
            r2 = 1
            return r2
        L2a:
            r2 = 0
            return r2
    }

    private final boolean isValidFcKind(int r2) {
            r1 = this;
            r0 = 322(0x142, float:4.51E-43)
            if (r2 == r0) goto Lf
            r0 = 323(0x143, float:4.53E-43)
            if (r2 == r0) goto Lf
            com.apple.android.music.typeadapter.FcStructureTypeAdapter r1 = r1.fcStructureTypeAdapter
            boolean r1 = r1.isValidFcKind(r2)
            return r1
        Lf:
            r1 = 0
            return r1
    }

    private final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> prepareMainContentData(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r12) {
            r11 = this;
            r11 = r12
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
        L7:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L80
            java.lang.Object r0 = r11.next()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            java.util.Map r1 = r0.getRelationships()
            java.lang.String r2 = "contents"
            r3 = 0
            if (r1 == 0) goto L29
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L29
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            goto L2a
        L29:
            r1 = r3
        L2a:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r0.getAttributes()
            if (r4 == 0) goto L7
            java.lang.String r4 = r4.getEditorialElementKind()
            if (r4 == 0) goto L7
            int r4 = java.lang.Integer.parseInt(r4)
            r5 = 327(0x147, float:4.58E-43)
            if (r4 != r5) goto L7
            r4 = 0
            if (r1 == 0) goto L62
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r6 = r1.length
            r7 = r4
        L48:
            if (r7 >= r6) goto L63
            r8 = r1[r7]
            java.lang.String r9 = r8.getType()
            com.apple.android.music.mediaapi.models.Type r10 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r10 = r10.getType()
            boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
            if (r9 == 0) goto L5f
            r5.add(r8)
        L5f:
            int r7 = r7 + 1
            goto L48
        L62:
            r5 = r3
        L63:
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto L7
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L7
            if (r5 == 0) goto L7c
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = new com.apple.android.music.mediaapi.models.MediaEntity[r4]
            java.lang.Object[] r1 = r5.toArray(r1)
            r3 = r1
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r3
        L7c:
            r0.setEntities(r3)
            goto L7
        L80:
            return r12
    }

    public final Qj.x0<com.apple.android.music.newtab.f> getNewTabUiStateFlow() {
            r0 = this;
            Qj.x0<com.apple.android.music.newtab.f> r0 = r0.newTabUiStateFlow
            return r0
    }

    public final java.lang.String getPageId() {
            r0 = this;
            java.lang.String r0 = r0.pageId
            return r0
    }

    public final java.lang.String getPageRecoId() {
            r0 = this;
            java.lang.String r0 = r0.pageRecoId
            return r0
    }

    public final java.lang.String getRootUrl() {
            r0 = this;
            java.lang.String r0 = r0.rootUrl
            return r0
    }

    public final void reload() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.newtab.NewTabViewModel$e r1 = new com.apple.android.music.newtab.NewTabViewModel$e
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final void setPageId(java.lang.String r1) {
            r0 = this;
            r0.pageId = r1
            return
    }

    public final void setPageRecoId(java.lang.String r1) {
            r0 = this;
            r0.pageRecoId = r1
            return
    }

    public final void setRootUrl(java.lang.String r1) {
            r0 = this;
            r0.rootUrl = r1
            return
    }
}
