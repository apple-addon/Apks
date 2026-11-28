package p224kb;

/* JADX INFO: renamed from: kb.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5251e<T> implements p522zh.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.Map f62716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62717c;

    /* JADX INFO: renamed from: kb.e$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.storeapi.adapters.BrowseRxBridge$postToUrlWithHeadersSingle$$inlined$singleFromCoroutine$1$1", f = "BrowseRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f62719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f62720c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.util.Map f62721d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f62722e;

        public a(Mh.a.C0120a r2, kotlin.coroutines.Continuation r3, java.lang.String r4, java.util.Map r5, java.lang.String r6) {
                r1 = this;
                com.google.gson.Gson r0 = p224kb.C5252f.f62724a
                r1.f62719b = r2
                r1.f62720c = r4
                r1.f62721d = r5
                r1.f62722e = r6
                r2 = 2
                r1.<init>(r2, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                kb.e$a r0 = new kb.e$a
                Mh.a$a r1 = r6.f62719b
                com.google.gson.Gson r7 = p224kb.C5252f.f62724a
                java.lang.String r3 = r6.f62720c
                java.util.Map r4 = r6.f62721d
                java.lang.String r5 = r6.f62722e
                r2 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                kb.e$a r0 = (p224kb.C5251e.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f62718a
                Mh.a$a r2 = r5.f62719b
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
                java.lang.String r6 = r5.f62720c     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                java.util.Map r1 = r5.f62721d     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                java.lang.String r4 = r5.f62722e     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                r5.f62718a = r3     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                java.lang.Object r6 = Bb.g.f(r5, r6, r4, r1)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                if (r6 != r0) goto L2e
                return r0
            L2e:
                java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                com.google.gson.Gson r5 = p224kb.C5252f.f62724a     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
                java.lang.Class<com.apple.android.music.model.BaseResponse> r0 = com.apple.android.music.model.BaseResponse.class
                java.lang.Object r5 = r5.fromJson(r6, r0)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L59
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

    /* JADX INFO: renamed from: kb.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Dh.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.J0 f62723a;

        public b(Nj.J0 r1) {
                r0 = this;
                r0.<init>()
                r0.f62723a = r1
                return
        }

        @Override // Dh.d
        public final void cancel() {
                r1 = this;
                Nj.J0 r1 = r1.f62723a
                r0 = 0
                r1.a(r0)
                return
        }
    }

    public C5251e(java.lang.String r2, java.lang.String r3, java.util.Map r4) {
            r1 = this;
            com.google.gson.Gson r0 = p224kb.C5252f.f62724a
            r1.<init>()
            r1.f62715a = r2
            r1.f62716b = r4
            r1.f62717c = r3
            return
    }

    @Override // p522zh.p
    public final void subscribe(p522zh.n<T> r8) {
            r7 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            kb.e$a r1 = new kb.e$a
            com.google.gson.Gson r2 = p224kb.C5252f.f62724a
            java.lang.String r4 = r7.f62715a
            r2 = r8
            Mh.a$a r2 = (Mh.a.C0120a) r2
            r3 = 0
            java.util.Map r5 = r7.f62716b
            java.lang.String r6 = r7.f62717c
            r1.<init>(r2, r3, r4, r5, r6)
            r7 = 3
            r8 = 0
            Nj.J0 r7 = Nj.C1699g.c(r0, r8, r8, r1, r7)
            kb.e$b r8 = new kb.e$b
            r8.<init>(r7)
            r2.b(r8)
            return
    }
}
