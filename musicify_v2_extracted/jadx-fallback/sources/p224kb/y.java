package p224kb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class y<T> implements p522zh.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62797b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.storeapi.adapters.SocialRxBridge$profileActionSingle$$inlined$singleFromCoroutine$1$1", f = "SocialRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f62799b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f62800c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f62801d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public p224kb.E f62802e;

        public a(Mh.a.C0120a r1, kotlin.coroutines.Continuation r2, java.lang.String r3, java.lang.String r4) {
                r0 = this;
                r0.f62799b = r1
                r0.f62800c = r3
                r0.f62801d = r4
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                kb.y$a r3 = new kb.y$a
                java.lang.String r0 = r2.f62800c
                java.lang.String r1 = r2.f62801d
                Mh.a$a r2 = r2.f62799b
                r3.<init>(r2, r4, r0, r1)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                kb.y$a r0 = (kb.y.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f62798a
                Mh.a$a r2 = r6.f62799b
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 != r3) goto L13
                kb.E r6 = r6.f62802e
                p020ai.r.b(r7)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L65
                goto L35
            L11:
                r6 = move-exception
                goto L5c
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                p020ai.r.b(r7)
                kb.E r7 = p224kb.E.f62677a     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L65
                D1.v.e()     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L65
                java.lang.String r1 = r6.f62800c     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L65
                java.lang.String r4 = r6.f62801d     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L65
                r6.f62802e = r7     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L65
                r6.f62798a = r3     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L65
                java.lang.Object r6 = Mb.p.f(r1, r4, r6)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L65
                if (r6 != r0) goto L32
                return r0
            L32:
                r5 = r7
                r7 = r6
                r6 = r5
            L35:
                com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowResponse r7 = (com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowResponse) r7     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L65
                r6.getClass()     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L65
                java.lang.String r6 = "<this>"
                kotlin.jvm.internal.l.g(r7, r6)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L65
                com.google.gson.Gson r6 = p224kb.E.f62678b     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L65
                java.lang.String r7 = r6.toJson(r7)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L65
                java.lang.Class<com.apple.android.music.model.SocialProfileFollowResponse> r0 = com.apple.android.music.model.SocialProfileFollowResponse.class
                java.lang.Object r6 = r6.fromJson(r7, r0)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L65
                java.lang.String r7 = "fromJson(...)"
                kotlin.jvm.internal.l.f(r6, r7)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L65
                com.apple.android.music.model.SocialProfileFollowResponse r6 = (com.apple.android.music.model.SocialProfileFollowResponse) r6     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L65
                boolean r7 = r2.e()     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L65
                if (r7 != 0) goto L65
                r2.a(r6)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L65
                goto L65
            L5c:
                boolean r7 = r2.e()
                if (r7 != 0) goto L65
                r2.c(r6)
            L65:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Dh.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.J0 f62803a;

        public b(Nj.J0 r1) {
                r0 = this;
                r0.<init>()
                r0.f62803a = r1
                return
        }

        @Override // Dh.d
        public final void cancel() {
                r1 = this;
                Nj.J0 r1 = r1.f62803a
                r0 = 0
                r1.a(r0)
                return
        }
    }

    public y(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f62796a = r1
            r0.f62797b = r2
            return
    }

    @Override // p522zh.p
    public final void subscribe(p522zh.n<T> r5) {
            r4 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            kb.y$a r1 = new kb.y$a
            java.lang.String r2 = r4.f62796a
            java.lang.String r4 = r4.f62797b
            Mh.a$a r5 = (Mh.a.C0120a) r5
            r3 = 0
            r1.<init>(r5, r3, r2, r4)
            r4 = 3
            Nj.J0 r4 = Nj.C1699g.c(r0, r3, r3, r1, r4)
            kb.y$b r0 = new kb.y$b
            r0.<init>(r4)
            r5.b(r0)
            return
    }
}
