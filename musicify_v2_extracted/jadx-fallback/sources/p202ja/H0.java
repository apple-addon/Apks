package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.preferences.PreferencesManagerBridge$readBlockingSafely$1", f = "PreferencesManagerBridge.kt", l = {93}, m = "invokeSuspend")
public final class H0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O2.e.a<?> f60474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f60475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f60476d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManagerBridge$readBlockingSafely$1$1", f = "PreferencesManagerBridge.kt", l = {94}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f60478b;

        public a(p308oi.l<? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r1, kotlin.coroutines.Continuation<? super ja.H0.a> r2) {
                r0 = this;
                gi.i r1 = (p150gi.i) r1
                r0.f60478b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                ja.H0$a r1 = new ja.H0$a
                gi.i r0 = r0.f60478b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.H0$a r0 = (ja.H0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f60477a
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
                r3.f60477a = r2
                gi.i r4 = r3.f60478b
                java.lang.Object r3 = r4.invoke(r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                return r3
        }
    }

    public H0(O2.e.a<?> r1, java.lang.Object r2, p308oi.l<? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super p202ja.H0> r4) {
            r0 = this;
            r0.f60474b = r1
            r0.f60475c = r2
            gi.i r3 = (p150gi.i) r3
            r0.f60476d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            ja.H0 r3 = new ja.H0
            java.lang.Object r0 = r2.f60475c
            gi.i r1 = r2.f60476d
            O2.e$a<?> r2 = r2.f60474b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ja.H0 r0 = (p202ja.H0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f60473a
            O2.e$a<?> r2 = r5.f60474b
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            p020ai.r.b(r6)     // Catch: java.lang.Exception -> L2e Nj.Q0 -> L33
            return r6
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L17:
            p020ai.r.b(r6)
            ja.H0$a r6 = new ja.H0$a     // Catch: java.lang.Exception -> L2e Nj.Q0 -> L33
            gi.i r1 = r5.f60476d     // Catch: java.lang.Exception -> L2e Nj.Q0 -> L33
            r4 = 0
            r6.<init>(r1, r4)     // Catch: java.lang.Exception -> L2e Nj.Q0 -> L33
            r5.f60473a = r3     // Catch: java.lang.Exception -> L2e Nj.Q0 -> L33
            r3 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r5 = Nj.S0.b(r3, r6, r5)     // Catch: java.lang.Exception -> L2e Nj.Q0 -> L33
            if (r5 != r0) goto L2d
            return r0
        L2d:
            return r5
        L2e:
            ja.I0 r6 = p202ja.I0.f60480a
            java.lang.String r6 = r2.f14422a
            goto L37
        L33:
            ja.I0 r6 = p202ja.I0.f60480a
            java.lang.String r6 = r2.f14422a
        L37:
            java.lang.Object r5 = r5.f60475c
            return r5
    }
}
