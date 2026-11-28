package N9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.handlers.LyricsShareDeepLinkHandler$awaitMediaBrowser$3", f = "LyricsShareDeepLinkHandler.kt", l = {198}, m = "invokeSuspend")
public final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super J4.C1483x>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13319a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ N9.c.b f13320a;

        public a(N9.c.b r1) {
                r0 = this;
                r0.<init>()
                r0.f13320a = r1
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Throwable r1) {
                r0 = this;
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                N9.c$b r0 = r0.f13320a
                p182ia.a.f(r0)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p182ia.a.InterfaceC0705a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.C1709l f13321a;

        public b(Nj.C1709l r1) {
                r0 = this;
                r0.<init>()
                r0.f13321a = r1
                return
        }

        @Override // p182ia.a.InterfaceC0705a
        public final void onBrowserConnected(J4.C1483x r2) {
                r1 = this;
                java.lang.String r0 = "mediaBrowser"
                kotlin.jvm.internal.l.g(r2, r0)
                p182ia.a.f(r1)
                Nj.l r1 = r1.f13321a
                Uj.y r2 = r1.g(r2)
                if (r2 == 0) goto L13
                r1.N(r2)
            L13:
                return
        }

        @Override // p182ia.a.InterfaceC0705a
        public final void onConnectionFailed() {
                r1 = this;
                p182ia.a.f(r1)
                Nj.l r1 = r1.f13321a
                r0 = 0
                Uj.y r0 = r1.g(r0)
                if (r0 == 0) goto Lf
                r1.N(r0)
            Lf:
                return
        }
    }

    public c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            N9.c r0 = new N9.c
            r1 = 2
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super J4.C1483x> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            N9.c r0 = (N9.c) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f13319a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            return r4
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            r3.f13319a = r2
            Nj.l r4 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r4.<init>(r2, r3)
            r4.s()
            N9.c$b r3 = new N9.c$b
            r3.<init>(r4)
            N9.c$a r1 = new N9.c$a
            r1.<init>(r3)
            r4.u(r1)
            p182ia.a.a(r3)
            p182ia.a.b()
            java.lang.Object r3 = r4.r()
            if (r3 != r0) goto L40
            return r0
        L40:
            return r3
    }
}
