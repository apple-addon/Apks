package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR#\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;", "Landroidx/lifecycle/b0;", "", "containerId", "", "queryParams", "Lj8/u;", "dataSource", "<init>", "(Ljava/lang/String;Ljava/util/Map;Lj8/u;)V", "Lj8/u;", "LPj/h;", "", "loadShelves", "LPj/h;", "LQj/x0;", "Lcom/apple/android/music/concerts/x;", "shelvesUiStateFlow", "LQj/x0;", "getShelvesUiStateFlow", "()LQj/x0;", "getShelvesUiStateFlow$annotations", "()V", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConcertHubRoomViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    private final p200j8.u dataSource;
    private final Pj.h<kotlin.Unit> loadShelves;
    private final Qj.x0<com.apple.android.music.concerts.x> shelvesUiStateFlow;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.lifecycle.e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f42813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Object f42814b;

        public a(java.lang.String r2, java.util.Map<java.lang.String, java.lang.String> r3) {
                r1 = this;
                java.lang.String r0 = "queryParams"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.f42813a = r2
                r1.f42814b = r3
                return
        }

        @Override // androidx.lifecycle.e0.c
        public final <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r7) {
                r6 = this;
                com.apple.android.music.concerts.ConcertHubRoomViewModel r0 = new com.apple.android.music.concerts.ConcertHubRoomViewModel
                java.lang.Object r2 = r6.f42814b
                r3 = 0
                java.lang.String r1 = r6.f42813a
                r4 = 4
                r5 = 0
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubRoomViewModel$shelvesUiStateFlow$1", f = "ConcertHubRoomViewModel.kt", l = {30}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubRoomViewModel f42816b;

        public b(com.apple.android.music.concerts.ConcertHubRoomViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.concerts.ConcertHubRoomViewModel.b> r2) {
                r0 = this;
                r0.f42816b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.concerts.ConcertHubRoomViewModel$b r1 = new com.apple.android.music.concerts.ConcertHubRoomViewModel$b
                com.apple.android.music.concerts.ConcertHubRoomViewModel r0 = r0.f42816b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.concerts.ConcertHubRoomViewModel$b r0 = (com.apple.android.music.concerts.ConcertHubRoomViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f42815a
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
                com.apple.android.music.concerts.ConcertHubRoomViewModel r4 = r3.f42816b
                Pj.h r4 = com.apple.android.music.concerts.ConcertHubRoomViewModel.access$getLoadShelves$p(r4)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r3.f42815a = r2
                java.lang.Object r3 = r4.I(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubRoomViewModel$shelvesUiStateFlow$2$1", f = "ConcertHubRoomViewModel.kt", l = {35, 48, 51, 85}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super com.apple.android.music.concerts.x>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42818b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42819c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubRoomViewModel f42820d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> f42821e;

        public c(com.apple.android.music.concerts.ConcertHubRoomViewModel r1, java.lang.String r2, java.util.Map r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f42819c = r2
                r0.f42820d = r1
                r0.f42821e = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                com.apple.android.music.concerts.ConcertHubRoomViewModel$c r0 = new com.apple.android.music.concerts.ConcertHubRoomViewModel$c
                com.apple.android.music.concerts.ConcertHubRoomViewModel r1 = r3.f42820d
                java.util.Map<java.lang.String, java.lang.String> r2 = r3.f42821e
                java.lang.String r3 = r3.f42819c
                r0.<init>(r1, r3, r2, r5)
                r0.f42818b = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.concerts.x> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.concerts.ConcertHubRoomViewModel$c r0 = (com.apple.android.music.concerts.ConcertHubRoomViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                r0 = 1
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r12.f42817a
                java.lang.String r3 = r12.f42819c
                r4 = 4
                r5 = 3
                r6 = 2
                r7 = 0
                if (r2 == 0) goto L33
                if (r2 == r0) goto L2e
                if (r2 == r6) goto L26
                if (r2 == r5) goto L1e
                if (r2 != r4) goto L16
                goto L2e
            L16:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1e:
                java.lang.Object r2 = r12.f42818b
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r13)     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                goto L7e
            L26:
                java.lang.Object r2 = r12.f42818b
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                p020ai.r.b(r13)     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                goto L58
            L2e:
                p020ai.r.b(r13)
                goto L10c
            L33:
                p020ai.r.b(r13)
                java.lang.Object r13 = r12.f42818b
                r2 = r13
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                if (r3 != 0) goto L4c
                com.apple.android.music.concerts.x$a r13 = new com.apple.android.music.concerts.x$a
                r13.<init>(r7)
                r12.f42817a = r0
                java.lang.Object r12 = r2.emit(r13, r12)
                if (r12 != r1) goto L10c
                goto L10b
            L4c:
                r12.f42818b = r2     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                r12.f42817a = r6     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                java.lang.Object r13 = p202ja.r.a(r12)     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                if (r13 != r1) goto L58
                goto L10b
            L58:
                j8.B r13 = (p200j8.B) r13     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                java.lang.String r13 = p200j8.J.f(r13)     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                com.apple.android.music.concerts.ConcertHubRoomViewModel r6 = r12.f42820d     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                j8.u r6 = com.apple.android.music.concerts.ConcertHubRoomViewModel.access$getDataSource$p(r6)     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                java.util.Map<java.lang.String, java.lang.String> r8 = r12.f42821e     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                r12.f42818b = r2     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                r12.f42817a = r5     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                r6.getClass()     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                Xj.c r5 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                Xj.b r5 = Xj.b.f26480b     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                j8.r r6 = new j8.r     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                r6.<init>(r8, r13, r3, r7)     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                java.lang.Object r13 = Nj.C1699g.f(r5, r6, r12)     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                if (r13 != r1) goto L7e
                goto L10b
            L7e:
                com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse) r13     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                if (r13 == 0) goto Le7
                com.apple.android.music.mediaapi.models.Error[] r3 = r13.getErrors()     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                if (r3 == 0) goto L8b
                int r3 = r3.length     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                if (r3 != 0) goto Le7
            L8b:
                com.apple.android.music.mediaapi.repository.ConcertHubResults r3 = r13.getResults()     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                if (r3 == 0) goto La2
                com.apple.android.music.mediaapi.models.internals.Meta r3 = r3.getMeta()     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                if (r3 == 0) goto La2
                com.apple.android.music.mediaapi.models.internals.Containers r3 = r3.getContainers()     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                if (r3 == 0) goto La2
                java.lang.String[] r3 = r3.getOrder()     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                goto La3
            La2:
                r3 = r7
            La3:
                com.apple.android.music.mediaapi.repository.ConcertHubResults r13 = r13.getResults()     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                if (r13 == 0) goto Lae
                java.util.Map r13 = r13.getContainers()     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                goto Laf
            Lae:
                r13 = r7
            Laf:
                if (r3 == 0) goto Le1
                int r5 = r3.length     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                if (r5 != 0) goto Lb5
                goto Le1
            Lb5:
                if (r13 == 0) goto Le1
                boolean r5 = r13.isEmpty()     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                if (r5 == 0) goto Lbe
                goto Le1
            Lbe:
                java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                r5.<init>()     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                int r6 = r3.length     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                r8 = 0
            Lc5:
                if (r8 >= r6) goto Ldb
                r9 = r3[r8]     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                java.lang.Object r10 = r13.get(r9)     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                com.apple.android.music.mediaapi.models.internals.Relationship r10 = (com.apple.android.music.mediaapi.models.internals.Relationship) r10     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                if (r10 == 0) goto Ld9
                kotlin.Pair r11 = new kotlin.Pair     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                r11.<init>(r9, r10)     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                r5.add(r11)     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
            Ld9:
                int r8 = r8 + r0
                goto Lc5
            Ldb:
                com.apple.android.music.concerts.x$c r13 = new com.apple.android.music.concerts.x$c     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                r13.<init>(r5)     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                goto L101
            Le1:
                com.apple.android.music.concerts.x$a r13 = new com.apple.android.music.concerts.x$a     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                r13.<init>(r7)     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                goto L101
            Le7:
                com.apple.android.music.concerts.x$a r0 = new com.apple.android.music.concerts.x$a     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                if (r13 == 0) goto Lf6
                com.apple.android.music.mediaapi.models.Error[] r13 = r13.getErrors()     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                if (r13 == 0) goto Lf6
                java.util.List r13 = p042bi.n.m0(r13)     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                goto Lf7
            Lf6:
                r13 = r7
            Lf7:
                r0.<init>(r13)     // Catch: java.lang.Throwable -> Lfc java.util.concurrent.CancellationException -> L10f
                r13 = r0
                goto L101
            Lfc:
                com.apple.android.music.concerts.x$a r13 = new com.apple.android.music.concerts.x$a
                r13.<init>(r7)
            L101:
                r12.f42818b = r7
                r12.f42817a = r4
                java.lang.Object r12 = r2.emit(r13, r12)
                if (r12 != r1) goto L10c
            L10b:
                return r1
            L10c:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            L10f:
                r12 = move-exception
                throw r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubRoomViewModel$special$$inlined$flatMapLatest$1", f = "ConcertHubRoomViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.concerts.x>, kotlin.Unit, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42822a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f42823b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42824c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42825d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubRoomViewModel f42826e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.util.Map f42827f;

        public d(com.apple.android.music.concerts.ConcertHubRoomViewModel r1, java.lang.String r2, java.util.Map r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f42825d = r2
                r0.f42826e = r1
                r0.f42827f = r3
                r1 = 3
                r0.<init>(r1, r4)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.concerts.x> r4, kotlin.Unit r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                r3 = this;
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                com.apple.android.music.concerts.ConcertHubRoomViewModel$d r0 = new com.apple.android.music.concerts.ConcertHubRoomViewModel$d
                java.util.Map r1 = r3.f42827f
                com.apple.android.music.concerts.ConcertHubRoomViewModel r2 = r3.f42826e
                java.lang.String r3 = r3.f42825d
                r0.<init>(r2, r3, r1, r6)
                r0.f42823b = r4
                r0.f42824c = r5
                kotlin.Unit r3 = kotlin.Unit.f62964a
                java.lang.Object r3 = r0.invokeSuspend(r3)
                return r3
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f42822a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L38
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                Qj.h r8 = r7.f42823b
                java.lang.Object r1 = r7.f42824c
                kotlin.Unit r1 = (kotlin.Unit) r1
                com.apple.android.music.concerts.ConcertHubRoomViewModel$c r1 = new com.apple.android.music.concerts.ConcertHubRoomViewModel$c
                java.util.Map r3 = r7.f42827f
                com.apple.android.music.concerts.ConcertHubRoomViewModel r4 = r7.f42826e
                java.lang.String r5 = r7.f42825d
                r6 = 0
                r1.<init>(r4, r5, r3, r6)
                Qj.m0 r3 = new Qj.m0
                r3.<init>(r1)
                r7.f42822a = r2
                java.lang.Object r7 = com.apple.android.music.library3.Q0.q(r8, r3, r7)
                if (r7 != r0) goto L38
                return r0
            L38:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public ConcertHubRoomViewModel(java.lang.String r4, java.util.Map<java.lang.String, java.lang.String> r5, p200j8.u r6) {
            r3 = this;
            java.lang.String r0 = "queryParams"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "dataSource"
            kotlin.jvm.internal.l.g(r6, r0)
            r3.<init>()
            r3.dataSource = r6
            r6 = -1
            r0 = 0
            r1 = 6
            Pj.c r6 = Pj.k.a(r6, r1, r0)
            r3.loadShelves = r6
            Qj.c r6 = com.apple.android.music.library3.Q0.D(r6)
            com.apple.android.music.concerts.ConcertHubRoomViewModel$b r1 = new com.apple.android.music.concerts.ConcertHubRoomViewModel$b
            r1.<init>(r3, r0)
            Qj.y r2 = new Qj.y
            r2.<init>(r6, r1)
            com.apple.android.music.concerts.ConcertHubRoomViewModel$d r6 = new com.apple.android.music.concerts.ConcertHubRoomViewModel$d
            r6.<init>(r3, r4, r5, r0)
            Rj.k r4 = com.apple.android.music.library3.Q0.H(r2, r6)
            u3.a r5 = androidx.lifecycle.c0.a(r3)
            r6 = 2
            Qj.w0 r6 = Qj.u0.a.a(r6)
            com.apple.android.music.concerts.x$b r0 = com.apple.android.music.concerts.x.b.f42893a
            Qj.l0 r4 = com.apple.android.music.library3.Q0.E(r4, r5, r6, r0)
            r3.shelvesUiStateFlow = r4
            return
    }

    public /* synthetic */ ConcertHubRoomViewModel(java.lang.String r1, java.util.Map r2, p200j8.u r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L9
            j8.u r3 = new j8.u
            r3.<init>()
        L9:
            r0.<init>(r1, r2, r3)
            return
    }

    public static final /* synthetic */ p200j8.u access$getDataSource$p(com.apple.android.music.concerts.ConcertHubRoomViewModel r0) {
            j8.u r0 = r0.dataSource
            return r0
    }

    public static final /* synthetic */ Pj.h access$getLoadShelves$p(com.apple.android.music.concerts.ConcertHubRoomViewModel r0) {
            Pj.h<kotlin.Unit> r0 = r0.loadShelves
            return r0
    }

    public static /* synthetic */ void getShelvesUiStateFlow$annotations() {
            return
    }

    public final Qj.x0<com.apple.android.music.concerts.x> getShelvesUiStateFlow() {
            r0 = this;
            Qj.x0<com.apple.android.music.concerts.x> r0 = r0.shelvesUiStateFlow
            return r0
    }
}
