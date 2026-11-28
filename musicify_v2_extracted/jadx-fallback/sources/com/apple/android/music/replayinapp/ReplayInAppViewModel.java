package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001?B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0012J#\u0010\u0017\u001a\u00020\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001f\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010 R\u001f\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0!8\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010,R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\n0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010/R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R#\u00105\u001a\b\u0012\u0004\u0012\u0002040!8\u0006¢\u0006\u0012\n\u0004\b5\u0010#\u0012\u0004\b7\u0010\u0012\u001a\u0004\b6\u0010%R#\u00109\u001a\b\u0012\u0004\u0012\u0002080!8\u0006¢\u0006\u0012\n\u0004\b9\u0010#\u0012\u0004\b;\u0010\u0012\u001a\u0004\b:\u0010%R#\u0010<\u001a\b\u0012\u0004\u0012\u00020)0!8\u0006¢\u0006\u0012\n\u0004\b<\u0010#\u0012\u0004\b>\u0010\u0012\u001a\u0004\b=\u0010%¨\u0006@"}, d2 = {"Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;", "Landroidx/lifecycle/b0;", "", "preselectedYear", "Lwa/U;", "dataSource", "<init>", "(Ljava/lang/String;Lwa/U;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "year", "", "onYearSelected", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lwa/B0;", "tab", "onTabSelected", "(Lwa/B0;)V", "reload", "()V", "reloadMainContent", "previousTab", "currentTab", "", "shouldShowLoading", "(Lwa/B0;Lwa/B0;)Z", "data", "prepareMainContentData", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Ljava/lang/String;", "Lwa/U;", "LQj/j0;", "_selectedYearStateFlow", "LQj/j0;", "LQj/x0;", "selectedYearStateFlow", "LQj/x0;", "getSelectedYearStateFlow", "()LQj/x0;", "_selectedTabStateFlow", "selectedTabStateFlow", "getSelectedTabStateFlow", "Lcom/apple/android/music/replayinapp/b;", "previousMainUiState", "Lcom/apple/android/music/replayinapp/b;", "Lwa/B0;", "LPj/h;", "loadPage", "LPj/h;", "loadMainContent", "", "firstYearOfListening", "I", "Lcom/apple/android/music/replayinapp/s;", "yearSelectorUiStateFlow", "getYearSelectorUiStateFlow", "getYearSelectorUiStateFlow$annotations", "Lcom/apple/android/music/replayinapp/r;", "tabBarUiStateFlow", "getTabBarUiStateFlow", "getTabBarUiStateFlow$annotations", "mainContentUiState", "getMainContentUiState", "getMainContentUiState$annotations", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReplayInAppViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    private final Qj.j0<p456wa.B0> _selectedTabStateFlow;
    private final Qj.j0<com.apple.android.music.mediaapi.models.MediaEntity> _selectedYearStateFlow;
    private final p456wa.U dataSource;
    private int firstYearOfListening;
    private final Pj.h<kotlin.Unit> loadMainContent;
    private final Pj.h<kotlin.Unit> loadPage;
    private final Qj.x0<com.apple.android.music.replayinapp.b> mainContentUiState;
    private final java.lang.String preselectedYear;
    private com.apple.android.music.replayinapp.b previousMainUiState;
    private p456wa.B0 previousTab;
    private final Qj.x0<p456wa.B0> selectedTabStateFlow;
    private final Qj.x0<com.apple.android.music.mediaapi.models.MediaEntity> selectedYearStateFlow;
    private final Qj.x0<com.apple.android.music.replayinapp.r> tabBarUiStateFlow;
    private final Qj.x0<com.apple.android.music.replayinapp.s> yearSelectorUiStateFlow;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.lifecycle.e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f48426a;

        public a(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f48426a = r1
                return
        }

        @Override // androidx.lifecycle.e0.c
        public final <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r3) {
                r2 = this;
                com.apple.android.music.replayinapp.ReplayInAppViewModel r3 = new com.apple.android.music.replayinapp.ReplayInAppViewModel
                r0 = 2
                java.lang.String r2 = r2.f48426a
                r1 = 0
                r3.<init>(r2, r1, r0, r1)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$mainContentUiState$1", f = "ReplayInAppViewModel.kt", l = {179}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48427a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayInAppViewModel f48428b;

        public b(com.apple.android.music.replayinapp.ReplayInAppViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.replayinapp.ReplayInAppViewModel.b> r2) {
                r0 = this;
                r0.f48428b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.replayinapp.ReplayInAppViewModel$b r1 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$b
                com.apple.android.music.replayinapp.ReplayInAppViewModel r0 = r0.f48428b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.replayinapp.ReplayInAppViewModel$b r0 = (com.apple.android.music.replayinapp.ReplayInAppViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f48427a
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
                com.apple.android.music.replayinapp.ReplayInAppViewModel r4 = r3.f48428b
                Pj.h r4 = com.apple.android.music.replayinapp.ReplayInAppViewModel.access$getLoadMainContent$p(r4)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r3.f48427a = r2
                java.lang.Object r3 = r4.I(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$mainContentUiState$2", f = "ReplayInAppViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.q<kotlin.Unit, p456wa.B0, kotlin.coroutines.Continuation<? super p456wa.B0>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ p456wa.B0 f48429a;

        @Override // p308oi.q
        public final java.lang.Object invoke(kotlin.Unit r1, p456wa.B0 r2, kotlin.coroutines.Continuation<? super p456wa.B0> r3) {
                r0 = this;
                kotlin.Unit r1 = (kotlin.Unit) r1
                wa.B0 r2 = (p456wa.B0) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.replayinapp.ReplayInAppViewModel$c r0 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$c
                r1 = 3
                r0.<init>(r1, r3)
                r0.f48429a = r2
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                wa.B0 r1 = r1.f48429a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$mainContentUiState$3$1", f = "ReplayInAppViewModel.kt", l = {188, 193, 196, 209}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.replayinapp.b>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p456wa.B0 f48432c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayInAppViewModel f48433d;

        public d(com.apple.android.music.replayinapp.ReplayInAppViewModel r1, kotlin.coroutines.Continuation r2, p456wa.B0 r3) {
                r0 = this;
                r0.f48432c = r3
                r0.f48433d = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.replayinapp.ReplayInAppViewModel$d r0 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$d
                wa.B0 r1 = r2.f48432c
                com.apple.android.music.replayinapp.ReplayInAppViewModel r2 = r2.f48433d
                r0.<init>(r2, r4, r1)
                r0.f48431b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.replayinapp.b> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.replayinapp.ReplayInAppViewModel$d r0 = (com.apple.android.music.replayinapp.ReplayInAppViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f48430a
                com.apple.android.music.replayinapp.ReplayInAppViewModel r2 = r9.f48433d
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                r7 = 0
                wa.B0 r8 = r9.f48432c
                if (r1 == 0) goto L35
                if (r1 == r6) goto L30
                if (r1 == r5) goto L28
                if (r1 == r4) goto L20
                if (r1 != r3) goto L18
                goto L30
            L18:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L20:
                java.lang.Object r1 = r9.f48431b
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                p020ai.r.b(r10)
                goto L95
            L28:
                java.lang.Object r1 = r9.f48431b
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                p020ai.r.b(r10)
                goto L7a
            L30:
                p020ai.r.b(r10)
                goto Le5
            L35:
                p020ai.r.b(r10)
                java.lang.Object r10 = r9.f48431b
                r1 = r10
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                boolean r10 = r8 instanceof p456wa.C6690m
                if (r10 == 0) goto L5a
                r10 = r8
                wa.m r10 = (p456wa.C6690m) r10
                java.lang.String r10 = r10.f82110g
                if (r10 == 0) goto L5a
                com.apple.android.music.replayinapp.b$a r3 = new com.apple.android.music.replayinapp.b$a
                r3.<init>(r10)
                com.apple.android.music.replayinapp.ReplayInAppViewModel.access$setPreviousMainUiState$p(r2, r3)
                r9.f48430a = r6
                java.lang.Object r9 = r1.emit(r3, r9)
                if (r9 != r0) goto Le5
                goto Le4
            L5a:
                com.apple.android.music.replayinapp.b r10 = com.apple.android.music.replayinapp.ReplayInAppViewModel.access$getPreviousMainUiState$p(r2)
                boolean r10 = r10 instanceof com.apple.android.music.replayinapp.b.d
                if (r10 == 0) goto L6c
                wa.B0 r10 = com.apple.android.music.replayinapp.ReplayInAppViewModel.access$getPreviousTab$p(r2)
                boolean r10 = com.apple.android.music.replayinapp.ReplayInAppViewModel.access$shouldShowLoading(r2, r10, r8)
                if (r10 == 0) goto L7a
            L6c:
                com.apple.android.music.replayinapp.b$c r10 = com.apple.android.music.replayinapp.b.c.f48500a
                r9.f48431b = r1
                r9.f48430a = r5
                java.lang.Object r10 = r1.emit(r10, r9)
                if (r10 != r0) goto L7a
                goto Le4
            L7a:
                wa.U r10 = com.apple.android.music.replayinapp.ReplayInAppViewModel.access$getDataSource$p(r2)
                r9.f48431b = r1
                r9.f48430a = r4
                r10.getClass()
                Xj.c r10 = Nj.Y.f13596a
                Xj.b r10 = Xj.b.f26480b
                wa.Q r4 = new wa.Q
                r4.<init>(r8, r7)
                java.lang.Object r10 = Nj.C1699g.f(r10, r4, r9)
                if (r10 != r0) goto L95
                goto Le4
            L95:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r10
                if (r10 == 0) goto Lc3
                com.apple.android.music.mediaapi.models.Error[] r4 = r10.getErrors()
                if (r4 == 0) goto La2
                int r4 = r4.length
                if (r4 != 0) goto Lc3
            La2:
                com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r10.getData()
                if (r10 == 0) goto Laf
                java.lang.Object r10 = p042bi.n.S(r10)
                com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
                goto Lb0
            Laf:
                r10 = r7
            Lb0:
                if (r10 != 0) goto Lb8
                com.apple.android.music.replayinapp.b$b r10 = new com.apple.android.music.replayinapp.b$b
                r10.<init>(r7)
                goto Ld7
            Lb8:
                com.apple.android.music.replayinapp.b$d r4 = new com.apple.android.music.replayinapp.b$d
                com.apple.android.music.mediaapi.models.MediaEntity r10 = com.apple.android.music.replayinapp.ReplayInAppViewModel.access$prepareMainContentData(r2, r10)
                r4.<init>(r8, r10)
            Lc1:
                r10 = r4
                goto Ld7
            Lc3:
                com.apple.android.music.replayinapp.b$b r4 = new com.apple.android.music.replayinapp.b$b
                if (r10 == 0) goto Ld2
                com.apple.android.music.mediaapi.models.Error[] r10 = r10.getErrors()
                if (r10 == 0) goto Ld2
                java.util.List r10 = p042bi.n.m0(r10)
                goto Ld3
            Ld2:
                r10 = r7
            Ld3:
                r4.<init>(r10)
                goto Lc1
            Ld7:
                com.apple.android.music.replayinapp.ReplayInAppViewModel.access$setPreviousMainUiState$p(r2, r10)
                r9.f48431b = r7
                r9.f48430a = r3
                java.lang.Object r9 = r1.emit(r10, r9)
                if (r9 != r0) goto Le5
            Le4:
                return r0
            Le5:
                com.apple.android.music.replayinapp.ReplayInAppViewModel.access$setPreviousTab$p(r2, r8)
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$onTabSelected$1", f = "ReplayInAppViewModel.kt", l = {228}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayInAppViewModel f48435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p456wa.B0 f48436c;

        public e(com.apple.android.music.replayinapp.ReplayInAppViewModel r1, kotlin.coroutines.Continuation r2, p456wa.B0 r3) {
                r0 = this;
                r0.f48435b = r1
                r0.f48436c = r3
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.replayinapp.ReplayInAppViewModel$e r2 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$e
                com.apple.android.music.replayinapp.ReplayInAppViewModel r0 = r1.f48435b
                wa.B0 r1 = r1.f48436c
                r2.<init>(r0, r3, r1)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.replayinapp.ReplayInAppViewModel$e r0 = (com.apple.android.music.replayinapp.ReplayInAppViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f48434a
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
                com.apple.android.music.replayinapp.ReplayInAppViewModel r4 = r3.f48435b
                Qj.j0 r4 = com.apple.android.music.replayinapp.ReplayInAppViewModel.access$get_selectedTabStateFlow$p(r4)
                r3.f48434a = r2
                wa.B0 r1 = r3.f48436c
                java.lang.Object r3 = r4.emit(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$onYearSelected$1", f = "ReplayInAppViewModel.kt", l = {222}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48437a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayInAppViewModel f48438b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f48439c;

        public f(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.replayinapp.ReplayInAppViewModel r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f48438b = r2
                r0.f48439c = r1
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.replayinapp.ReplayInAppViewModel$f r2 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$f
                com.apple.android.music.replayinapp.ReplayInAppViewModel r0 = r1.f48438b
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f48439c
                r2.<init>(r1, r0, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.replayinapp.ReplayInAppViewModel$f r0 = (com.apple.android.music.replayinapp.ReplayInAppViewModel.f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f48437a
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
                com.apple.android.music.replayinapp.ReplayInAppViewModel r4 = r3.f48438b
                Qj.j0 r4 = com.apple.android.music.replayinapp.ReplayInAppViewModel.access$get_selectedYearStateFlow$p(r4)
                r3.f48437a = r2
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f48439c
                java.lang.Object r3 = r4.emit(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$reload$1", f = "ReplayInAppViewModel.kt", l = {246}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayInAppViewModel f48441b;

        public g(com.apple.android.music.replayinapp.ReplayInAppViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.replayinapp.ReplayInAppViewModel.g> r2) {
                r0 = this;
                r0.f48441b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.replayinapp.ReplayInAppViewModel$g r1 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$g
                com.apple.android.music.replayinapp.ReplayInAppViewModel r0 = r0.f48441b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.replayinapp.ReplayInAppViewModel$g r0 = (com.apple.android.music.replayinapp.ReplayInAppViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f48440a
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
                com.apple.android.music.replayinapp.ReplayInAppViewModel r4 = r3.f48441b
                Pj.h r4 = com.apple.android.music.replayinapp.ReplayInAppViewModel.access$getLoadPage$p(r4)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r3.f48440a = r2
                java.lang.Object r3 = r4.I(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$reloadMainContent$1", f = "ReplayInAppViewModel.kt", l = {255}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayInAppViewModel f48443b;

        public h(com.apple.android.music.replayinapp.ReplayInAppViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.replayinapp.ReplayInAppViewModel.h> r2) {
                r0 = this;
                r0.f48443b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.replayinapp.ReplayInAppViewModel$h r1 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$h
                com.apple.android.music.replayinapp.ReplayInAppViewModel r0 = r0.f48443b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.replayinapp.ReplayInAppViewModel$h r0 = (com.apple.android.music.replayinapp.ReplayInAppViewModel.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f48442a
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
                com.apple.android.music.replayinapp.ReplayInAppViewModel r4 = r3.f48443b
                Pj.h r4 = com.apple.android.music.replayinapp.ReplayInAppViewModel.access$getLoadMainContent$p(r4)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r3.f48442a = r2
                java.lang.Object r3 = r4.I(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$special$$inlined$flatMapLatest$1", f = "ReplayInAppViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.replayinapp.s>, java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f48445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48446c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayInAppViewModel f48447d;

        public i(com.apple.android.music.replayinapp.ReplayInAppViewModel r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f48447d = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.replayinapp.s> r2, java.lang.Boolean r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.replayinapp.ReplayInAppViewModel$i r0 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$i
                com.apple.android.music.replayinapp.ReplayInAppViewModel r1 = r1.f48447d
                r0.<init>(r1, r4)
                r0.f48445b = r2
                r0.f48446c = r3
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f48444a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L5e
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                Qj.h r7 = r6.f48445b
                java.lang.Object r1 = r6.f48446c
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                r3 = 2
                r4 = 0
                if (r1 != 0) goto L31
                com.apple.android.music.replayinapp.ReplayInAppViewModel$o r1 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$o
                r1.<init>(r3, r4)
                Qj.m0 r3 = new Qj.m0
                r3.<init>(r1)
                goto L55
            L31:
                com.apple.android.music.replayinapp.ReplayInAppViewModel r1 = r6.f48447d
                wa.U r5 = com.apple.android.music.replayinapp.ReplayInAppViewModel.access$getDataSource$p(r1)
                r5.getClass()
                wa.T r5 = new wa.T
                r5.<init>(r3, r4)
                Qj.m0 r3 = new Qj.m0
                r3.<init>(r5)
                Xj.c r5 = Nj.Y.f13596a
                Xj.b r5 = Xj.b.f26480b
                Qj.g r3 = com.apple.android.music.library3.Q0.z(r3, r5)
                com.apple.android.music.replayinapp.ReplayInAppViewModel$p r5 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$p
                r5.<init>(r1, r4)
                Rj.k r3 = com.apple.android.music.library3.Q0.C(r3, r5)
            L55:
                r6.f48444a = r2
                java.lang.Object r6 = com.apple.android.music.library3.Q0.q(r7, r3, r6)
                if (r6 != r0) goto L5e
                return r0
            L5e:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$special$$inlined$flatMapLatest$2", f = "ReplayInAppViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.replayinapp.r>, com.apple.android.music.mediaapi.models.MediaEntity, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f48449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48450c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayInAppViewModel f48451d;

        public j(com.apple.android.music.replayinapp.ReplayInAppViewModel r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f48451d = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.replayinapp.r> r2, com.apple.android.music.mediaapi.models.MediaEntity r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.replayinapp.ReplayInAppViewModel$j r0 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$j
                com.apple.android.music.replayinapp.ReplayInAppViewModel r1 = r1.f48451d
                r0.<init>(r1, r4)
                r0.f48449b = r2
                r0.f48450c = r3
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f48448a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L34
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                Qj.h r7 = r6.f48449b
                java.lang.Object r1 = r6.f48450c
                com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
                com.apple.android.music.replayinapp.ReplayInAppViewModel$l r3 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$l
                com.apple.android.music.replayinapp.ReplayInAppViewModel r4 = r6.f48451d
                r5 = 0
                r3.<init>(r1, r4, r5)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r6.f48448a = r2
                java.lang.Object r6 = com.apple.android.music.library3.Q0.q(r7, r1, r6)
                if (r6 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$special$$inlined$flatMapLatest$3", f = "ReplayInAppViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.replayinapp.b>, p456wa.B0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f48453b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48454c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayInAppViewModel f48455d;

        public k(com.apple.android.music.replayinapp.ReplayInAppViewModel r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f48455d = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.replayinapp.b> r2, p456wa.B0 r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.replayinapp.ReplayInAppViewModel$k r0 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$k
                com.apple.android.music.replayinapp.ReplayInAppViewModel r1 = r1.f48455d
                r0.<init>(r1, r4)
                r0.f48453b = r2
                r0.f48454c = r3
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f48452a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L34
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                Qj.h r7 = r6.f48453b
                java.lang.Object r1 = r6.f48454c
                wa.B0 r1 = (p456wa.B0) r1
                com.apple.android.music.replayinapp.ReplayInAppViewModel$d r3 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$d
                com.apple.android.music.replayinapp.ReplayInAppViewModel r4 = r6.f48455d
                r5 = 0
                r3.<init>(r4, r5, r1)
                Qj.m0 r1 = new Qj.m0
                r1.<init>(r3)
                r6.f48452a = r2
                java.lang.Object r6 = com.apple.android.music.library3.Q0.q(r7, r1, r6)
                if (r6 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$tabBarUiStateFlow$1$1", f = "ReplayInAppViewModel.kt", l = {119, 123, 127, 133, 137, 157, 164}, m = "invokeSuspend")
    public static final class l extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.replayinapp.r>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.ArrayList f48456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f48457b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48458c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f48459d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayInAppViewModel f48460e;

        public l(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.replayinapp.ReplayInAppViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.replayinapp.ReplayInAppViewModel.l> r3) {
                r0 = this;
                r0.f48459d = r1
                r0.f48460e = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.replayinapp.ReplayInAppViewModel$l r0 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$l
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f48459d
                com.apple.android.music.replayinapp.ReplayInAppViewModel r2 = r2.f48460e
                r0.<init>(r1, r2, r4)
                r0.f48458c = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.replayinapp.r> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.replayinapp.ReplayInAppViewModel$l r0 = (com.apple.android.music.replayinapp.ReplayInAppViewModel.l) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
                r19 = this;
                r0 = r19
                r1 = 1
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                int r3 = r0.f48457b
                com.apple.android.music.replayinapp.ReplayInAppViewModel r4 = r0.f48460e
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r0.f48459d
                r6 = 0
                switch(r3) {
                    case 0: goto L47;
                    case 1: goto L3f;
                    case 2: goto L3b;
                    case 3: goto L37;
                    case 4: goto L32;
                    case 5: goto L27;
                    case 6: goto L1c;
                    case 7: goto L17;
                    default: goto Lf;
                }
            Lf:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L17:
                p020ai.r.b(r20)
                goto L242
            L1c:
                java.util.ArrayList r1 = r0.f48456a
                java.lang.Object r3 = r0.f48458c
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                p020ai.r.b(r20)
                goto L215
            L27:
                java.lang.Object r3 = r0.f48458c
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                p020ai.r.b(r20)
                r5 = r20
                goto Leb
            L32:
                p020ai.r.b(r20)
                goto Lc7
            L37:
                p020ai.r.b(r20)
                goto La4
            L3b:
                p020ai.r.b(r20)
                goto L84
            L3f:
                java.lang.Object r3 = r0.f48458c
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                p020ai.r.b(r20)
                goto L5c
            L47:
                p020ai.r.b(r20)
                java.lang.Object r3 = r0.f48458c
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                com.apple.android.music.replayinapp.r$b r7 = com.apple.android.music.replayinapp.r.b.f48546a
                r0.f48458c = r3
                r0.f48457b = r1
                java.lang.Object r7 = r3.emit(r7, r0)
                if (r7 != r2) goto L5c
                goto L241
            L5c:
                com.apple.android.music.mediaapi.models.internals.Attributes r7 = r5.getAttributes()
                if (r7 == 0) goto L67
                java.lang.String r7 = r7.getPeriod()
                goto L68
            L67:
                r7 = r6
            L68:
                java.lang.String r8 = "all-time"
                boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
                if (r7 == 0) goto La7
                com.apple.android.music.replayinapp.r$c r1 = new com.apple.android.music.replayinapp.r$c
                bi.x r7 = p042bi.x.f36258a
                r1.<init>(r7)
                r0.f48458c = r6
                r6 = 2
                r0.f48457b = r6
                java.lang.Object r1 = r3.emit(r1, r0)
                if (r1 != r2) goto L84
                goto L241
            L84:
                java.lang.String r1 = r5.getTitle()
                if (r1 != 0) goto L8c
                java.lang.String r1 = ""
            L8c:
                Qj.j0 r3 = com.apple.android.music.replayinapp.ReplayInAppViewModel.access$get_selectedTabStateFlow$p(r4)
                int r4 = com.apple.android.music.replayinapp.ReplayInAppViewModel.access$getFirstYearOfListening$p(r4)
                wa.a r5 = new wa.a
                r5.<init>(r1, r1, r4)
                r1 = 3
                r0.f48457b = r1
                java.lang.Object r0 = r3.emit(r5, r0)
                if (r0 != r2) goto La4
                goto L241
            La4:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            La7:
                com.apple.android.music.mediaapi.models.internals.Attributes r5 = r5.getAttributes()
                if (r5 == 0) goto Lb2
                java.lang.Integer r5 = r5.getYear()
                goto Lb3
            Lb2:
                r5 = r6
            Lb3:
                if (r5 != 0) goto Lca
                com.apple.android.music.replayinapp.r$a r1 = new com.apple.android.music.replayinapp.r$a
                r1.<init>(r6)
                r0.f48458c = r6
                r4 = 4
                r0.f48457b = r4
                java.lang.Object r0 = r3.emit(r1, r0)
                if (r0 != r2) goto Lc7
                goto L241
            Lc7:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            Lca:
                wa.U r7 = com.apple.android.music.replayinapp.ReplayInAppViewModel.access$getDataSource$p(r4)
                java.lang.String r5 = r5.toString()
                r0.f48458c = r3
                r8 = 5
                r0.f48457b = r8
                r7.getClass()
                Xj.c r7 = Nj.Y.f13596a
                Xj.b r7 = Xj.b.f26480b
                wa.S r8 = new wa.S
                r8.<init>(r5, r6)
                java.lang.Object r5 = Nj.C1699g.f(r7, r8, r0)
                if (r5 != r2) goto Leb
                goto L241
            Leb:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
                if (r5 == 0) goto L221
                com.apple.android.music.mediaapi.models.Error[] r7 = r5.getErrors()
                if (r7 == 0) goto Lf8
                int r7 = r7.length
                if (r7 != 0) goto L221
            Lf8:
                Qj.x0 r7 = r4.getSelectedYearStateFlow()
                java.lang.Object r7 = r7.getValue()
                com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
                com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r5.getData()
                if (r8 != 0) goto L10b
            L108:
                r1 = r6
                goto L1bf
            L10b:
                com.apple.android.music.mediaapi.models.internals.Meta r9 = r5.getMeta()
                if (r9 == 0) goto L108
                java.lang.Integer r9 = r9.getLatestYear()
                if (r9 == 0) goto L108
                int r9 = r9.intValue()
                com.apple.android.music.mediaapi.models.internals.Meta r5 = r5.getMeta()
                if (r5 == 0) goto L108
                java.lang.Boolean r5 = r5.isEndOfYear()
                if (r5 == 0) goto L108
                boolean r5 = r5.booleanValue()
                if (r7 == 0) goto L108
                com.apple.android.music.mediaapi.models.internals.Attributes r10 = r7.getAttributes()
                if (r10 == 0) goto L108
                java.lang.Integer r10 = r10.getYear()
                if (r10 == 0) goto L108
                int r12 = r10.intValue()
                r10 = 0
                if (r12 != r9) goto L142
                r14 = r1
                goto L143
            L142:
                r14 = r10
            L143:
                java.lang.String r13 = r7.getId()
                if (r13 != 0) goto L14a
                goto L108
            L14a:
                java.util.ArrayList r7 = new java.util.ArrayList
                r7.<init>()
                if (r5 != 0) goto L153
                if (r12 >= r9) goto L156
            L153:
                r16 = r14
                goto L159
            L156:
                r16 = r14
                goto L166
            L159:
                java.lang.String r14 = com.apple.android.music.utils.C4153i.p(r12)
                wa.Q0 r11 = new wa.Q0
                r15 = r14
                r11.<init>(r12, r13, r14, r15, r16)
                r7.add(r11)
            L166:
                int r5 = r8.length
            L167:
                if (r10 >= r5) goto L1be
                r9 = r8[r10]
                r13 = r12
                java.lang.String r12 = r9.getId()
                com.apple.android.music.mediaapi.models.internals.Attributes r11 = r9.getAttributes()
                if (r11 == 0) goto L17d
                java.lang.Integer r11 = r11.getMonth()
            L17a:
                r14 = r16
                goto L17f
            L17d:
                r11 = r6
                goto L17a
            L17f:
                java.lang.String r16 = r9.getTitle()
                if (r12 == 0) goto L1b9
                if (r11 == 0) goto L1b9
                if (r16 == 0) goto L1b9
                com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
                if (r9 == 0) goto L19c
                com.apple.android.music.mediaapi.models.internals.Description r9 = r9.getDescription()
                if (r9 == 0) goto L19c
                java.lang.String r9 = r9.getStandard()
                r18 = r9
                goto L19e
            L19c:
                r18 = r6
            L19e:
                int r9 = r11.intValue()
                java.time.format.TextStyle r15 = java.time.format.TextStyle.SHORT_STANDALONE
                java.lang.String r15 = com.apple.android.music.utils.C4153i.n(r9, r15)
                r9 = r11
                wa.m r11 = new wa.m
                int r17 = r9.intValue()
                r11.<init>(r12, r13, r14, r15, r16, r17, r18)
                r12 = r13
                r16 = r14
                r7.add(r11)
                goto L1bc
            L1b9:
                r12 = r13
                r16 = r14
            L1bc:
                int r10 = r10 + r1
                goto L167
            L1be:
                r1 = r7
            L1bf:
                if (r1 == 0) goto L21b
                boolean r5 = r1.isEmpty()
                if (r5 == 0) goto L1c8
                goto L21b
            L1c8:
                java.lang.Object r5 = p042bi.v.d0(r1)
                boolean r5 = r5 instanceof p456wa.Q0
                if (r5 == 0) goto L1d7
                java.lang.Object r5 = p042bi.v.d0(r1)
                wa.B0 r5 = (p456wa.B0) r5
                goto L203
            L1d7:
                int r5 = r1.size()
                java.util.ListIterator r5 = r1.listIterator(r5)
            L1df:
                boolean r7 = r5.hasPrevious()
                if (r7 == 0) goto L1f7
                java.lang.Object r7 = r5.previous()
                r8 = r7
                wa.B0 r8 = (p456wa.B0) r8
                boolean r9 = r8 instanceof p456wa.C6690m
                if (r9 == 0) goto L1df
                wa.m r8 = (p456wa.C6690m) r8
                java.lang.String r8 = r8.f82110g
                if (r8 != 0) goto L1df
                goto L1f8
            L1f7:
                r7 = r6
            L1f8:
                r5 = r7
                wa.B0 r5 = (p456wa.B0) r5
                if (r5 != 0) goto L203
                java.lang.Object r5 = p042bi.v.m0(r1)
                wa.B0 r5 = (p456wa.B0) r5
            L203:
                Qj.j0 r4 = com.apple.android.music.replayinapp.ReplayInAppViewModel.access$get_selectedTabStateFlow$p(r4)
                r0.f48458c = r3
                r0.f48456a = r1
                r7 = 6
                r0.f48457b = r7
                java.lang.Object r4 = r4.emit(r5, r0)
                if (r4 != r2) goto L215
                goto L241
            L215:
                com.apple.android.music.replayinapp.r$c r4 = new com.apple.android.music.replayinapp.r$c
                r4.<init>(r1)
                goto L234
            L21b:
                com.apple.android.music.replayinapp.r$a r4 = new com.apple.android.music.replayinapp.r$a
                r4.<init>(r6)
                goto L234
            L221:
                com.apple.android.music.replayinapp.r$a r4 = new com.apple.android.music.replayinapp.r$a
                if (r5 == 0) goto L230
                com.apple.android.music.mediaapi.models.Error[] r1 = r5.getErrors()
                if (r1 == 0) goto L230
                java.util.List r1 = p042bi.n.m0(r1)
                goto L231
            L230:
                r1 = r6
            L231:
                r4.<init>(r1)
            L234:
                r0.f48458c = r6
                r0.f48456a = r6
                r1 = 7
                r0.f48457b = r1
                java.lang.Object r0 = r3.emit(r4, r0)
                if (r0 != r2) goto L242
            L241:
                return r2
            L242:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$yearSelectorUiStateFlow$1", f = "ReplayInAppViewModel.kt", l = {61}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48461a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayInAppViewModel f48462b;

        public m(com.apple.android.music.replayinapp.ReplayInAppViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.replayinapp.ReplayInAppViewModel.m> r2) {
                r0 = this;
                r0.f48462b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.replayinapp.ReplayInAppViewModel$m r1 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$m
                com.apple.android.music.replayinapp.ReplayInAppViewModel r0 = r0.f48462b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.replayinapp.ReplayInAppViewModel$m r0 = (com.apple.android.music.replayinapp.ReplayInAppViewModel.m) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f48461a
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
                com.apple.android.music.replayinapp.ReplayInAppViewModel r4 = r3.f48462b
                Pj.h r4 = com.apple.android.music.replayinapp.ReplayInAppViewModel.access$getLoadPage$p(r4)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r3.f48461a = r2
                java.lang.Object r3 = r4.I(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$yearSelectorUiStateFlow$2", f = "ReplayInAppViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p308oi.p<kotlin.Unit, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {
        public n() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.replayinapp.ReplayInAppViewModel$n r0 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$n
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
                com.apple.android.music.replayinapp.ReplayInAppViewModel$n r0 = (com.apple.android.music.replayinapp.ReplayInAppViewModel.n) r0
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
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$yearSelectorUiStateFlow$3$1", f = "ReplayInAppViewModel.kt", l = {69}, m = "invokeSuspend")
    public static final class o extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.replayinapp.s>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48464b;

        public o() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.replayinapp.ReplayInAppViewModel$o r1 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$o
                r0 = 2
                r1.<init>(r0, r3)
                r1.f48464b = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.replayinapp.s> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.replayinapp.ReplayInAppViewModel$o r0 = (com.apple.android.music.replayinapp.ReplayInAppViewModel.o) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f48463a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L27
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.f48464b
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                com.apple.android.music.replayinapp.s$c r1 = com.apple.android.music.replayinapp.s.c.f48550a
                r3.f48463a = r2
                java.lang.Object r3 = r4.emit(r1, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$yearSelectorUiStateFlow$3$2", f = "ReplayInAppViewModel.kt", l = {87}, m = "invokeSuspend")
    public static final class p extends p150gi.i implements p308oi.p<com.apple.android.music.mediaapi.repository.MediaApiResponse, kotlin.coroutines.Continuation<? super com.apple.android.music.replayinapp.s>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f48466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayInAppViewModel f48467c;

        public p(com.apple.android.music.replayinapp.ReplayInAppViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.replayinapp.ReplayInAppViewModel.p> r2) {
                r0 = this;
                r0.f48467c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.replayinapp.ReplayInAppViewModel$p r0 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$p
                com.apple.android.music.replayinapp.ReplayInAppViewModel r1 = r1.f48467c
                r0.<init>(r1, r3)
                r0.f48466b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, kotlin.coroutines.Continuation<? super com.apple.android.music.replayinapp.s> r2) {
                r0 = this;
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.replayinapp.ReplayInAppViewModel$p r0 = (com.apple.android.music.replayinapp.ReplayInAppViewModel.p) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f48465a
                r2 = 1
                if (r1 == 0) goto L1a
                if (r1 != r2) goto L12
                java.lang.Object r11 = r11.f48466b
                java.util.List r11 = (java.util.List) r11
                p020ai.r.b(r12)
                goto Le9
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                p020ai.r.b(r12)
                java.lang.Object r12 = r11.f48466b
                com.apple.android.music.mediaapi.repository.MediaApiResponse r12 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r12
                r1 = 0
                if (r12 == 0) goto Lf5
                com.apple.android.music.mediaapi.models.Error[] r3 = r12.getErrors()
                if (r3 == 0) goto L2d
                int r3 = r3.length
                if (r3 != 0) goto Lf5
            L2d:
                com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r12.getData()
                if (r3 == 0) goto L38
                java.util.List r3 = p042bi.n.m0(r3)
                goto L39
            L38:
                r3 = r1
            L39:
                r4 = r3
                java.util.Collection r4 = (java.util.Collection) r4
                if (r4 == 0) goto Lef
                boolean r4 = r4.isEmpty()
                if (r4 == 0) goto L46
                goto Lef
            L46:
                com.apple.android.music.mediaapi.models.internals.Meta r12 = r12.getMeta()
                if (r12 == 0) goto L51
                java.lang.Integer r12 = r12.getLatestYear()
                goto L52
            L51:
                r12 = r1
            L52:
                int r4 = r3.size()
                java.util.ListIterator r4 = r3.listIterator(r4)
            L5a:
                boolean r5 = r4.hasPrevious()
                if (r5 == 0) goto L76
                java.lang.Object r5 = r4.previous()
                r6 = r5
                com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
                com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
                if (r6 == 0) goto L72
                java.lang.Integer r6 = r6.getYear()
                goto L73
            L72:
                r6 = r1
            L73:
                if (r6 == 0) goto L5a
                goto L77
            L76:
                r5 = r1
            L77:
                com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
                if (r5 == 0) goto L8c
                com.apple.android.music.mediaapi.models.internals.Attributes r4 = r5.getAttributes()
                if (r4 == 0) goto L8c
                java.lang.Integer r4 = r4.getYear()
                if (r4 == 0) goto L8c
                int r4 = r4.intValue()
                goto L8e
            L8c:
                r4 = 2015(0x7df, float:2.824E-42)
            L8e:
                com.apple.android.music.replayinapp.ReplayInAppViewModel r5 = r11.f48467c
                com.apple.android.music.replayinapp.ReplayInAppViewModel.access$setFirstYearOfListening$p(r5, r4)
                Qj.j0 r4 = com.apple.android.music.replayinapp.ReplayInAppViewModel.access$get_selectedYearStateFlow$p(r5)
                r6 = r3
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                java.util.Iterator r6 = r6.iterator()
            L9e:
                boolean r7 = r6.hasNext()
                if (r7 == 0) goto Ldd
                java.lang.Object r7 = r6.next()
                r8 = r7
                com.apple.android.music.mediaapi.models.MediaEntity r8 = (com.apple.android.music.mediaapi.models.MediaEntity) r8
                java.lang.String r9 = com.apple.android.music.replayinapp.ReplayInAppViewModel.access$getPreselectedYear$p(r5)
                java.lang.String r10 = "all-time-insights"
                boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
                if (r9 == 0) goto Lca
                com.apple.android.music.mediaapi.models.internals.Attributes r8 = r8.getAttributes()
                if (r8 == 0) goto Lc2
                java.lang.String r8 = r8.getPeriod()
                goto Lc3
            Lc2:
                r8 = r1
            Lc3:
                java.lang.String r9 = "all-time"
                boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
                goto Lda
            Lca:
                com.apple.android.music.mediaapi.models.internals.Attributes r8 = r8.getAttributes()
                if (r8 == 0) goto Ld5
                java.lang.Integer r8 = r8.getYear()
                goto Ld6
            Ld5:
                r8 = r1
            Ld6:
                boolean r8 = kotlin.jvm.internal.l.c(r8, r12)
            Lda:
                if (r8 == 0) goto L9e
                r1 = r7
            Ldd:
                r11.f48466b = r3
                r11.f48465a = r2
                java.lang.Object r11 = r4.emit(r1, r11)
                if (r11 != r0) goto Le8
                return r0
            Le8:
                r11 = r3
            Le9:
                com.apple.android.music.replayinapp.s$d r12 = new com.apple.android.music.replayinapp.s$d
                r12.<init>(r11)
                return r12
            Lef:
                com.apple.android.music.replayinapp.s$a r11 = new com.apple.android.music.replayinapp.s$a
                r11.<init>(r1)
                return r11
            Lf5:
                com.apple.android.music.replayinapp.s$a r11 = new com.apple.android.music.replayinapp.s$a
                if (r12 == 0) goto L103
                com.apple.android.music.mediaapi.models.Error[] r12 = r12.getErrors()
                if (r12 == 0) goto L103
                java.util.List r1 = p042bi.n.m0(r12)
            L103:
                r11.<init>(r1)
                return r11
        }
    }

    public ReplayInAppViewModel(java.lang.String r7, p456wa.U r8) {
            r6 = this;
            java.lang.String r0 = "dataSource"
            kotlin.jvm.internal.l.g(r8, r0)
            r6.<init>()
            r6.preselectedYear = r7
            r6.dataSource = r8
            r7 = 0
            Qj.y0 r8 = Qj.z0.a(r7)
            r6._selectedYearStateFlow = r8
            Qj.l0 r8 = com.apple.android.music.library3.Q0.f(r8)
            r6.selectedYearStateFlow = r8
            Qj.y0 r0 = Qj.z0.a(r7)
            r6._selectedTabStateFlow = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r6.selectedTabStateFlow = r0
            r1 = -1
            r2 = 6
            Pj.c r3 = Pj.k.a(r1, r2, r7)
            r6.loadPage = r3
            Pj.c r1 = Pj.k.a(r1, r2, r7)
            r6.loadMainContent = r1
            r2 = 2015(0x7df, float:2.824E-42)
            r6.firstYearOfListening = r2
            Qj.c r2 = com.apple.android.music.library3.Q0.D(r3)
            com.apple.android.music.replayinapp.ReplayInAppViewModel$m r3 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$m
            r3.<init>(r6, r7)
            Qj.y r4 = new Qj.y
            r4.<init>(r2, r3)
            com.apple.android.music.replayinapp.ReplayInAppViewModel$n r2 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$n
            r3 = 2
            r2.<init>(r3, r7)
            Rj.k r2 = com.apple.android.music.library3.Q0.C(r4, r2)
            com.apple.android.music.replayinapp.ReplayInAppViewModel$i r3 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$i
            r3.<init>(r6, r7)
            Rj.k r2 = com.apple.android.music.library3.Q0.H(r2, r3)
            u3.a r3 = androidx.lifecycle.c0.a(r6)
            Qj.v0 r4 = Qj.u0.a.f16219b
            com.apple.android.music.replayinapp.s$b r5 = com.apple.android.music.replayinapp.s.b.f48549a
            Qj.l0 r2 = com.apple.android.music.library3.Q0.E(r2, r3, r4, r5)
            r6.yearSelectorUiStateFlow = r2
            Qj.a0 r2 = new Qj.a0
            r2.<init>(r8)
            com.apple.android.music.replayinapp.ReplayInAppViewModel$j r8 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$j
            r8.<init>(r6, r7)
            Rj.k r8 = com.apple.android.music.library3.Q0.H(r2, r8)
            u3.a r2 = androidx.lifecycle.c0.a(r6)
            com.apple.android.music.replayinapp.r$b r3 = com.apple.android.music.replayinapp.r.b.f48546a
            Qj.l0 r8 = com.apple.android.music.library3.Q0.E(r8, r2, r4, r3)
            r6.tabBarUiStateFlow = r8
            Qj.c r8 = com.apple.android.music.library3.Q0.D(r1)
            com.apple.android.music.replayinapp.ReplayInAppViewModel$b r1 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$b
            r1.<init>(r6, r7)
            Qj.y r2 = new Qj.y
            r2.<init>(r8, r1)
            com.apple.android.music.replayinapp.ReplayInAppViewModel$c r8 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$c
            r1 = 3
            r8.<init>(r1, r7)
            Qj.f0 r1 = new Qj.f0
            r1.<init>(r2, r0, r8)
            Qj.a0 r8 = new Qj.a0
            r8.<init>(r1)
            com.apple.android.music.replayinapp.ReplayInAppViewModel$k r0 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$k
            r0.<init>(r6, r7)
            Rj.k r7 = com.apple.android.music.library3.Q0.H(r8, r0)
            u3.a r8 = androidx.lifecycle.c0.a(r6)
            com.apple.android.music.replayinapp.b$c r0 = com.apple.android.music.replayinapp.b.c.f48500a
            Qj.l0 r7 = com.apple.android.music.library3.Q0.E(r7, r8, r4, r0)
            r6.mainContentUiState = r7
            return
    }

    public ReplayInAppViewModel(java.lang.String r1, p456wa.U r2, int r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L9
            wa.U r2 = new wa.U
            r2.<init>()
        L9:
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ p456wa.U access$getDataSource$p(com.apple.android.music.replayinapp.ReplayInAppViewModel r0) {
            wa.U r0 = r0.dataSource
            return r0
    }

    public static final /* synthetic */ int access$getFirstYearOfListening$p(com.apple.android.music.replayinapp.ReplayInAppViewModel r0) {
            int r0 = r0.firstYearOfListening
            return r0
    }

    public static final /* synthetic */ Pj.h access$getLoadMainContent$p(com.apple.android.music.replayinapp.ReplayInAppViewModel r0) {
            Pj.h<kotlin.Unit> r0 = r0.loadMainContent
            return r0
    }

    public static final /* synthetic */ Pj.h access$getLoadPage$p(com.apple.android.music.replayinapp.ReplayInAppViewModel r0) {
            Pj.h<kotlin.Unit> r0 = r0.loadPage
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getPreselectedYear$p(com.apple.android.music.replayinapp.ReplayInAppViewModel r0) {
            java.lang.String r0 = r0.preselectedYear
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.replayinapp.b access$getPreviousMainUiState$p(com.apple.android.music.replayinapp.ReplayInAppViewModel r0) {
            com.apple.android.music.replayinapp.b r0 = r0.previousMainUiState
            return r0
    }

    public static final /* synthetic */ p456wa.B0 access$getPreviousTab$p(com.apple.android.music.replayinapp.ReplayInAppViewModel r0) {
            wa.B0 r0 = r0.previousTab
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_selectedTabStateFlow$p(com.apple.android.music.replayinapp.ReplayInAppViewModel r0) {
            Qj.j0<wa.B0> r0 = r0._selectedTabStateFlow
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_selectedYearStateFlow$p(com.apple.android.music.replayinapp.ReplayInAppViewModel r0) {
            Qj.j0<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0._selectedYearStateFlow
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity access$prepareMainContentData(com.apple.android.music.replayinapp.ReplayInAppViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity r1) {
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.prepareMainContentData(r1)
            return r0
    }

    public static final /* synthetic */ void access$setFirstYearOfListening$p(com.apple.android.music.replayinapp.ReplayInAppViewModel r0, int r1) {
            r0.firstYearOfListening = r1
            return
    }

    public static final /* synthetic */ void access$setPreviousMainUiState$p(com.apple.android.music.replayinapp.ReplayInAppViewModel r0, com.apple.android.music.replayinapp.b r1) {
            r0.previousMainUiState = r1
            return
    }

    public static final /* synthetic */ void access$setPreviousTab$p(com.apple.android.music.replayinapp.ReplayInAppViewModel r0, p456wa.B0 r1) {
            r0.previousTab = r1
            return
    }

    public static final /* synthetic */ boolean access$shouldShowLoading(com.apple.android.music.replayinapp.ReplayInAppViewModel r0, p456wa.B0 r1, p456wa.B0 r2) {
            boolean r0 = r0.shouldShowLoading(r1, r2)
            return r0
    }

    public static /* synthetic */ void getMainContentUiState$annotations() {
            return
    }

    public static /* synthetic */ void getTabBarUiStateFlow$annotations() {
            return
    }

    public static /* synthetic */ void getYearSelectorUiStateFlow$annotations() {
            return
    }

    private final com.apple.android.music.mediaapi.models.MediaEntity prepareMainContentData(com.apple.android.music.mediaapi.models.MediaEntity r17) {
            r16 = this;
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r17.getMeta()
            if (r0 == 0) goto L11
            com.apple.android.music.mediaapi.models.internals.Views r0 = r0.getViews()
            if (r0 == 0) goto L11
            java.lang.String[] r0 = r0.getOrder()
            goto L12
        L11:
            r0 = 0
        L12:
            if (r0 == 0) goto L14b
            int r2 = r0.length
            r4 = 0
        L16:
            if (r4 >= r2) goto L14b
            r5 = r0[r4]
            java.util.Map r6 = r17.getViews()
            if (r6 == 0) goto L33
            java.lang.Object r6 = r6.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = (com.apple.android.music.mediaapi.models.internals.Relationship) r6
            if (r6 == 0) goto L33
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getEntities()
            if (r6 == 0) goto L33
            java.util.List r6 = p042bi.n.m0(r6)
            goto L34
        L33:
            r6 = 0
        L34:
            java.lang.String r7 = "year-summary-comparison"
            boolean r7 = kotlin.jvm.internal.l.c(r5, r7)
            if (r7 == 0) goto L125
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Map r9 = r17.getViews()
            if (r9 == 0) goto L5f
            java.lang.Object r9 = r9.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = (com.apple.android.music.mediaapi.models.internals.Relationship) r9
            if (r9 == 0) goto L5f
            com.apple.android.music.mediaapi.models.internals.Meta r9 = r9.getMeta()
            if (r9 == 0) goto L5f
            com.apple.android.music.mediaapi.models.internals.Comparison[] r9 = r9.getComparisonOrder()
            goto L60
        L5f:
            r9 = 0
        L60:
            if (r9 == 0) goto Le8
            int r10 = r9.length
            r11 = 0
        L64:
            if (r11 >= r10) goto Le8
            r12 = r9[r11]
            if (r6 == 0) goto Lb0
            r13 = r6
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.Iterator r13 = r13.iterator()
        L76:
            boolean r15 = r13.hasNext()
            if (r15 == 0) goto L88
            java.lang.Object r15 = r13.next()
            boolean r1 = r15 instanceof com.apple.android.music.mediaapi.models.MusicSummaries
            if (r1 == 0) goto L76
            r14.add(r15)
            goto L76
        L88:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r13 = r14.iterator()
        L91:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto Lb1
            java.lang.Object r14 = r13.next()
            r15 = r14
            com.apple.android.music.mediaapi.models.MusicSummaries r15 = (com.apple.android.music.mediaapi.models.MusicSummaries) r15
            java.lang.String r15 = r15.getType()
            java.lang.String r3 = r12.getType()
            boolean r3 = kotlin.jvm.internal.l.c(r15, r3)
            if (r3 == 0) goto L91
            r1.add(r14)
            goto L91
        Lb0:
            r1 = 0
        Lb1:
            if (r1 == 0) goto Le4
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r13 = r1.iterator()
        Lbc:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto Ld7
            java.lang.Object r14 = r13.next()
            r15 = r14
            com.apple.android.music.mediaapi.models.MusicSummaries r15 = (com.apple.android.music.mediaapi.models.MusicSummaries) r15
            com.apple.android.music.mediaapi.models.MediaEntity r15 = r15.unwrapEntity()
            com.apple.android.music.mediaapi.models.internals.Attributes r15 = r15.getAttributes()
            if (r15 == 0) goto Lbc
            r3.add(r14)
            goto Lbc
        Ld7:
            int r3 = r3.size()
            r13 = 2
            if (r3 != r13) goto Le4
            r7.add(r12)
            r8.addAll(r1)
        Le4:
            int r11 = r11 + 1
            goto L64
        Le8:
            java.util.Map r1 = r17.getViews()
            if (r1 == 0) goto L108
            java.lang.Object r1 = r1.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L108
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r1.getMeta()
            if (r1 == 0) goto L108
            r3 = 0
            com.apple.android.music.mediaapi.models.internals.Comparison[] r6 = new com.apple.android.music.mediaapi.models.internals.Comparison[r3]
            java.lang.Object[] r3 = r7.toArray(r6)
            com.apple.android.music.mediaapi.models.internals.Comparison[] r3 = (com.apple.android.music.mediaapi.models.internals.Comparison[]) r3
            r1.setComparisonOrder(r3)
        L108:
            java.util.Map r1 = r17.getViews()
            if (r1 == 0) goto L123
            java.lang.Object r1 = r1.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L123
            r3 = 0
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = new com.apple.android.music.mediaapi.models.MediaEntity[r3]
            java.lang.Object[] r5 = r8.toArray(r5)
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r5
            r1.setEntities(r5)
            goto L147
        L123:
            r3 = 0
            goto L147
        L125:
            r3 = 0
            java.util.ArrayList r1 = com.apple.android.music.replayinapp.q.e(r5, r6)
            if (r1 == 0) goto L135
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = new com.apple.android.music.mediaapi.models.MediaEntity[r3]
            java.lang.Object[] r1 = r1.toArray(r6)
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r1
            goto L136
        L135:
            r1 = 0
        L136:
            java.util.Map r6 = r17.getViews()
            if (r6 == 0) goto L147
            java.lang.Object r5 = r6.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            if (r5 == 0) goto L147
            r5.setEntities(r1)
        L147:
            int r4 = r4 + 1
            goto L16
        L14b:
            return r17
    }

    private final boolean shouldShowLoading(p456wa.B0 r1, p456wa.B0 r2) {
            r0 = this;
            boolean r0 = r1 instanceof p456wa.C6690m
            if (r0 == 0) goto L8
            boolean r0 = r2 instanceof p456wa.Q0
            if (r0 != 0) goto L2d
        L8:
            boolean r0 = r1 instanceof p456wa.Q0
            if (r0 == 0) goto L10
            boolean r0 = r2 instanceof p456wa.C6690m
            if (r0 != 0) goto L2d
        L10:
            r0 = 0
            if (r1 == 0) goto L1c
            int r1 = r1.getYear()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L1d
        L1c:
            r1 = r0
        L1d:
            if (r2 == 0) goto L27
            int r0 = r2.getYear()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L27:
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L2f
        L2d:
            r0 = 1
            return r0
        L2f:
            r0 = 0
            return r0
    }

    public final Qj.x0<com.apple.android.music.replayinapp.b> getMainContentUiState() {
            r0 = this;
            Qj.x0<com.apple.android.music.replayinapp.b> r0 = r0.mainContentUiState
            return r0
    }

    public final Qj.x0<p456wa.B0> getSelectedTabStateFlow() {
            r0 = this;
            Qj.x0<wa.B0> r0 = r0.selectedTabStateFlow
            return r0
    }

    public final Qj.x0<com.apple.android.music.mediaapi.models.MediaEntity> getSelectedYearStateFlow() {
            r0 = this;
            Qj.x0<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.selectedYearStateFlow
            return r0
    }

    public final Qj.x0<com.apple.android.music.replayinapp.r> getTabBarUiStateFlow() {
            r0 = this;
            Qj.x0<com.apple.android.music.replayinapp.r> r0 = r0.tabBarUiStateFlow
            return r0
    }

    public final Qj.x0<com.apple.android.music.replayinapp.s> getYearSelectorUiStateFlow() {
            r0 = this;
            Qj.x0<com.apple.android.music.replayinapp.s> r0 = r0.yearSelectorUiStateFlow
            return r0
    }

    public final void onTabSelected(p456wa.B0 r4) {
            r3 = this;
            java.lang.String r0 = "tab"
            kotlin.jvm.internal.l.g(r4, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.replayinapp.ReplayInAppViewModel$e r1 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$e
            r2 = 0
            r1.<init>(r3, r2, r4)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final void onYearSelected(com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r3 = this;
            java.lang.String r0 = "year"
            kotlin.jvm.internal.l.g(r4, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.replayinapp.ReplayInAppViewModel$f r1 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$f
            r2 = 0
            r1.<init>(r4, r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final void reload() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.replayinapp.ReplayInAppViewModel$g r1 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$g
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final void reloadMainContent() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.replayinapp.ReplayInAppViewModel$h r1 = new com.apple.android.music.replayinapp.ReplayInAppViewModel$h
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }
}
