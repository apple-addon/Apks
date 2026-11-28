package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001cB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;", "Landroidx/lifecycle/b0;", "", "artistId", "Lj8/u;", "dataSource", "<init>", "(Ljava/lang/String;Lj8/u;)V", "Ljava/lang/String;", "LPj/h;", "", "loadPage", "LPj/h;", "shareUrl", "getShareUrl", "()Ljava/lang/String;", "setShareUrl", "(Ljava/lang/String;)V", "LQj/x0;", "Lcom/apple/android/music/concerts/c;", "uiState", "LQj/x0;", "getUiState", "()LQj/x0;", "getUiState$annotations", "()V", "Companion", "a", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtistConcertRoomViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    public static final com.apple.android.music.concerts.ArtistConcertRoomViewModel.a Companion = null;
    private static final java.lang.String TAG = "ArtistConcertRoomViewModel";
    private final java.lang.String artistId;
    private final Pj.h<kotlin.Unit> loadPage;
    private java.lang.String shareUrl;
    private final Qj.x0<com.apple.android.music.concerts.c> uiState;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements androidx.lifecycle.e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f42709a;

        public b(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f42709a = r1
                return
        }

        @Override // androidx.lifecycle.e0.c
        public final <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r3) {
                r2 = this;
                com.apple.android.music.concerts.ArtistConcertRoomViewModel r3 = new com.apple.android.music.concerts.ArtistConcertRoomViewModel
                r0 = 2
                java.lang.String r2 = r2.f42709a
                r1 = 0
                r3.<init>(r2, r1, r0, r1)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ArtistConcertRoomViewModel$special$$inlined$flatMapLatest$1", f = "ArtistConcertRoomViewModel.kt", l = {192, 189}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.concerts.c>, kotlin.Unit, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f42711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42712c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p200j8.u f42713d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ArtistConcertRoomViewModel f42714e;

        public c(kotlin.coroutines.Continuation r1, p200j8.u r2, com.apple.android.music.concerts.ArtistConcertRoomViewModel r3) {
                r0 = this;
                r0.f42713d = r2
                r0.f42714e = r3
                r2 = 3
                r0.<init>(r2, r1)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.concerts.c> r3, kotlin.Unit r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
                r2 = this;
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                com.apple.android.music.concerts.ArtistConcertRoomViewModel$c r0 = new com.apple.android.music.concerts.ArtistConcertRoomViewModel$c
                j8.u r1 = r2.f42713d
                com.apple.android.music.concerts.ArtistConcertRoomViewModel r2 = r2.f42714e
                r0.<init>(r5, r1, r2)
                r0.f42711b = r3
                r0.f42712c = r4
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r2 = r0.invokeSuspend(r2)
                return r2
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f42710a
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                p020ai.r.b(r8)
                goto L7d
            L11:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L19:
                Qj.h r1 = r7.f42711b
                p020ai.r.b(r8)     // Catch: java.util.concurrent.CancellationException -> L66 java.lang.Throwable -> L68
                goto L33
            L1f:
                p020ai.r.b(r8)
                Qj.h r1 = r7.f42711b
                java.lang.Object r8 = r7.f42712c
                kotlin.Unit r8 = (kotlin.Unit) r8
                r7.f42711b = r1     // Catch: java.util.concurrent.CancellationException -> L66 java.lang.Throwable -> L68
                r7.f42710a = r3     // Catch: java.util.concurrent.CancellationException -> L66 java.lang.Throwable -> L68
                java.lang.Object r8 = p202ja.r.a(r7)     // Catch: java.util.concurrent.CancellationException -> L66 java.lang.Throwable -> L68
                if (r8 != r0) goto L33
                goto L7c
            L33:
                j8.B r8 = (p200j8.B) r8     // Catch: java.util.concurrent.CancellationException -> L66 java.lang.Throwable -> L68
                java.lang.String r8 = p200j8.J.f(r8)     // Catch: java.util.concurrent.CancellationException -> L66 java.lang.Throwable -> L68
                com.apple.android.music.concerts.ArtistConcertRoomViewModel r3 = r7.f42714e
                java.lang.String r5 = com.apple.android.music.concerts.ArtistConcertRoomViewModel.access$getArtistId$p(r3)
                j8.n r6 = new j8.n
                r6.<init>(r5, r8, r4)
                Qj.m0 r8 = new Qj.m0
                r8.<init>(r6)
                Xj.c r5 = Nj.Y.f13596a
                Xj.b r5 = Xj.b.f26480b
                Qj.g r8 = com.apple.android.music.library3.Q0.z(r8, r5)
                com.apple.android.music.concerts.ArtistConcertRoomViewModel$e r5 = new com.apple.android.music.concerts.ArtistConcertRoomViewModel$e
                r5.<init>(r3, r4)
                Rj.k r8 = com.apple.android.music.library3.Q0.C(r8, r5)
                com.apple.android.music.concerts.ArtistConcertRoomViewModel$f r3 = new com.apple.android.music.concerts.ArtistConcertRoomViewModel$f
                r5 = 3
                r3.<init>(r5, r4)
                Qj.z r5 = new Qj.z
                r5.<init>(r8, r3)
                goto L72
            L66:
                r7 = move-exception
                goto L80
            L68:
                com.apple.android.music.concerts.c$a r8 = new com.apple.android.music.concerts.c$a
                r8.<init>(r4)
                Qj.j r5 = new Qj.j
                r5.<init>(r8)
            L72:
                r7.f42711b = r4
                r7.f42710a = r2
                java.lang.Object r7 = com.apple.android.music.library3.Q0.q(r1, r5, r7)
                if (r7 != r0) goto L7d
            L7c:
                return r0
            L7d:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            L80:
                throw r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ArtistConcertRoomViewModel$uiState$1", f = "ArtistConcertRoomViewModel.kt", l = {37}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ArtistConcertRoomViewModel f42716b;

        public d(com.apple.android.music.concerts.ArtistConcertRoomViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.concerts.ArtistConcertRoomViewModel.d> r2) {
                r0 = this;
                r0.f42716b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.concerts.ArtistConcertRoomViewModel$d r1 = new com.apple.android.music.concerts.ArtistConcertRoomViewModel$d
                com.apple.android.music.concerts.ArtistConcertRoomViewModel r0 = r0.f42716b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.concerts.ArtistConcertRoomViewModel$d r0 = (com.apple.android.music.concerts.ArtistConcertRoomViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f42715a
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
                com.apple.android.music.concerts.ArtistConcertRoomViewModel r4 = r3.f42716b
                Pj.h r4 = com.apple.android.music.concerts.ArtistConcertRoomViewModel.access$getLoadPage$p(r4)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r3.f42715a = r2
                java.lang.Object r3 = r4.I(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ArtistConcertRoomViewModel$uiState$2$1", f = "ArtistConcertRoomViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<com.apple.android.music.mediaapi.repository.MediaApiResponse, kotlin.coroutines.Continuation<? super com.apple.android.music.concerts.c>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f42717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ArtistConcertRoomViewModel f42718b;

        public e(com.apple.android.music.concerts.ArtistConcertRoomViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.concerts.ArtistConcertRoomViewModel.e> r2) {
                r0 = this;
                r0.f42718b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.concerts.ArtistConcertRoomViewModel$e r0 = new com.apple.android.music.concerts.ArtistConcertRoomViewModel$e
                com.apple.android.music.concerts.ArtistConcertRoomViewModel r1 = r1.f42718b
                r0.<init>(r1, r3)
                r0.f42717a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, kotlin.coroutines.Continuation<? super com.apple.android.music.concerts.c> r2) {
                r0 = this;
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.concerts.ArtistConcertRoomViewModel$e r0 = (com.apple.android.music.concerts.ArtistConcertRoomViewModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.f42717a
                com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
                r0 = 0
                if (r4 == 0) goto L19
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r4.getData()
                if (r1 == 0) goto L19
                java.lang.Object r1 = p042bi.n.S(r1)
                com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
                goto L1a
            L19:
                r1 = r0
            L1a:
                if (r4 == 0) goto L3d
                com.apple.android.music.mediaapi.models.Error[] r2 = r4.getErrors()
                if (r2 == 0) goto L25
                int r2 = r2.length
                if (r2 != 0) goto L3d
            L25:
                if (r1 != 0) goto L28
                goto L3d
            L28:
                com.apple.android.music.mediaapi.models.internals.Attributes r4 = r1.getAttributes()
                if (r4 == 0) goto L32
                java.lang.String r0 = r4.getUrl()
            L32:
                com.apple.android.music.concerts.ArtistConcertRoomViewModel r3 = r3.f42718b
                r3.setShareUrl(r0)
                com.apple.android.music.concerts.c$c r3 = new com.apple.android.music.concerts.c$c
                r3.<init>(r1)
                return r3
            L3d:
                com.apple.android.music.concerts.c$a r3 = new com.apple.android.music.concerts.c$a
                if (r4 == 0) goto L4b
                com.apple.android.music.mediaapi.models.Error[] r4 = r4.getErrors()
                if (r4 == 0) goto L4b
                java.util.List r0 = p042bi.n.m0(r4)
            L4b:
                r3.<init>(r0)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ArtistConcertRoomViewModel$uiState$2$2", f = "ArtistConcertRoomViewModel.kt", l = {72}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.concerts.c>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f42720b;

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.concerts.c> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                com.apple.android.music.concerts.ArtistConcertRoomViewModel$f r0 = new com.apple.android.music.concerts.ArtistConcertRoomViewModel$f
                r2 = 3
                r0.<init>(r2, r3)
                r0.f42720b = r1
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f42719a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L29
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                Qj.h r5 = r4.f42720b
                com.apple.android.music.concerts.c$a r1 = new com.apple.android.music.concerts.c$a
                r3 = 0
                r1.<init>(r3)
                r4.f42719a = r2
                java.lang.Object r4 = r5.emit(r1, r4)
                if (r4 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    static {
            com.apple.android.music.concerts.ArtistConcertRoomViewModel$a r0 = new com.apple.android.music.concerts.ArtistConcertRoomViewModel$a
            r0.<init>()
            com.apple.android.music.concerts.ArtistConcertRoomViewModel.Companion = r0
            return
    }

    public ArtistConcertRoomViewModel(java.lang.String r5, p200j8.u r6) {
            r4 = this;
            java.lang.String r0 = "dataSource"
            kotlin.jvm.internal.l.g(r6, r0)
            r4.<init>()
            r4.artistId = r5
            r0 = -1
            r1 = 0
            r2 = 6
            Pj.c r0 = Pj.k.a(r0, r2, r1)
            r4.loadPage = r0
            Qj.c r0 = com.apple.android.music.library3.Q0.D(r0)
            com.apple.android.music.concerts.ArtistConcertRoomViewModel$d r2 = new com.apple.android.music.concerts.ArtistConcertRoomViewModel$d
            r2.<init>(r4, r1)
            Qj.y r3 = new Qj.y
            r3.<init>(r0, r2)
            com.apple.android.music.concerts.ArtistConcertRoomViewModel$c r0 = new com.apple.android.music.concerts.ArtistConcertRoomViewModel$c
            r0.<init>(r1, r6, r4)
            Rj.k r6 = com.apple.android.music.library3.Q0.H(r3, r0)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            r1 = 2
            Qj.w0 r1 = Qj.u0.a.a(r1)
            com.apple.android.music.concerts.c$b r2 = new com.apple.android.music.concerts.c$b
            r2.<init>(r5)
            Qj.l0 r5 = com.apple.android.music.library3.Q0.E(r6, r0, r1, r2)
            r4.uiState = r5
            return
    }

    public /* synthetic */ ArtistConcertRoomViewModel(java.lang.String r1, p200j8.u r2, int r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L9
            j8.u r2 = new j8.u
            r2.<init>()
        L9:
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ java.lang.String access$getArtistId$p(com.apple.android.music.concerts.ArtistConcertRoomViewModel r0) {
            java.lang.String r0 = r0.artistId
            return r0
    }

    public static final /* synthetic */ Pj.h access$getLoadPage$p(com.apple.android.music.concerts.ArtistConcertRoomViewModel r0) {
            Pj.h<kotlin.Unit> r0 = r0.loadPage
            return r0
    }

    public static /* synthetic */ void getUiState$annotations() {
            return
    }

    public final java.lang.String getShareUrl() {
            r0 = this;
            java.lang.String r0 = r0.shareUrl
            return r0
    }

    public final Qj.x0<com.apple.android.music.concerts.c> getUiState() {
            r0 = this;
            Qj.x0<com.apple.android.music.concerts.c> r0 = r0.uiState
            return r0
    }

    public final void setShareUrl(java.lang.String r1) {
            r0 = this;
            r0.shareUrl = r1
            return
    }
}
