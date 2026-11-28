package p224kb;

/* JADX INFO: renamed from: kb.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5249c<T> implements p522zh.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.HashMap f62701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.Map f62702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Class f62703d;

    /* JADX INFO: renamed from: kb.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.storeapi.adapters.BrowseRxBridge$getPageFromUrlSingle$$inlined$singleFromCoroutine$1$1", f = "BrowseRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f62705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f62706c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.util.HashMap f62707d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.util.Map f62708e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.Class f62709f;

        public a(Mh.a.C0120a r2, kotlin.coroutines.Continuation r3, java.lang.String r4, java.util.HashMap r5, java.util.Map r6, java.lang.Class r7) {
                r1 = this;
                com.google.gson.Gson r0 = p224kb.C5252f.f62724a
                r1.f62705b = r2
                r1.f62706c = r4
                r1.f62707d = r5
                r1.f62708e = r6
                r1.f62709f = r7
                r2 = 2
                r1.<init>(r2, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                kb.c$a r0 = new kb.c$a
                Mh.a$a r1 = r7.f62705b
                com.google.gson.Gson r8 = p224kb.C5252f.f62724a
                java.util.HashMap r4 = r7.f62707d
                java.lang.String r3 = r7.f62706c
                java.util.Map r5 = r7.f62708e
                java.lang.Class r6 = r7.f62709f
                r2 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                kb.c$a r0 = (p224kb.C5249c.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f62704a
                Mh.a$a r2 = r5.f62705b
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 != r3) goto L11
                p020ai.r.b(r6)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                goto L2e
            Lf:
                r5 = move-exception
                goto L50
            L11:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L19:
                p020ai.r.b(r6)
                D1.v.e()     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                java.lang.String r6 = r5.f62706c     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                java.util.HashMap r1 = r5.f62707d     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                java.util.Map r4 = r5.f62708e     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                r5.f62704a = r3     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                java.lang.Object r6 = Bb.g.c(r6, r1, r4, r5)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                if (r6 != r0) goto L2e
                return r0
            L2e:
                java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                com.google.gson.Gson r0 = p224kb.C5252f.f62724a     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                java.lang.Class r5 = r5.f62709f     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                java.lang.Object r5 = r0.fromJson(r6, r5)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                boolean r6 = r5 instanceof com.apple.android.music.model.PageModuleResponse     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                if (r6 == 0) goto L40
                r6 = r5
                com.apple.android.music.model.PageModuleResponse r6 = (com.apple.android.music.model.PageModuleResponse) r6     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                goto L41
            L40:
                r6 = 0
            L41:
                if (r6 == 0) goto L46
                com.apple.android.music.model.PageModuleResponseLinkerKt.linkContentItems(r6)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
            L46:
                boolean r6 = r2.e()     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                if (r6 != 0) goto L59
                r2.a(r5)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                goto L59
            L50:
                boolean r6 = r2.e()
                if (r6 != 0) goto L59
                r2.c(r5)
            L59:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: renamed from: kb.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Dh.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.J0 f62710a;

        public b(Nj.J0 r1) {
                r0 = this;
                r0.<init>()
                r0.f62710a = r1
                return
        }

        @Override // Dh.d
        public final void cancel() {
                r1 = this;
                Nj.J0 r1 = r1.f62710a
                r0 = 0
                r1.a(r0)
                return
        }
    }

    public C5249c(java.lang.String r2, java.util.HashMap r3, java.util.Map r4, java.lang.Class r5) {
            r1 = this;
            com.google.gson.Gson r0 = p224kb.C5252f.f62724a
            r1.<init>()
            r1.f62700a = r2
            r1.f62701b = r3
            r1.f62702c = r4
            r1.f62703d = r5
            return
    }

    @Override // p522zh.p
    public final void subscribe(p522zh.n<T> r9) {
            r8 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            kb.c$a r1 = new kb.c$a
            com.google.gson.Gson r2 = p224kb.C5252f.f62724a
            java.util.HashMap r5 = r8.f62701b
            r2 = r9
            Mh.a$a r2 = (Mh.a.C0120a) r2
            r3 = 0
            java.lang.String r4 = r8.f62700a
            java.util.Map r6 = r8.f62702c
            java.lang.Class r7 = r8.f62703d
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8 = 3
            r9 = 0
            Nj.J0 r8 = Nj.C1699g.c(r0, r9, r9, r1, r8)
            kb.c$b r9 = new kb.c$b
            r9.<init>(r8)
            r2.b(r9)
            return
    }
}
