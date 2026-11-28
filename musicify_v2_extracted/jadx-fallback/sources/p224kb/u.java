package p224kb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class u<T> implements p522zh.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62774a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.storeapi.adapters.SocialRxBridge$getRecommendationsAfterFollowSingle$$inlined$singleFromCoroutine$1$1", f = "SocialRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f62776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f62777c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p224kb.E f62778d;

        public a(Mh.a.C0120a r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f62776b = r1
                r0.f62777c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                kb.u$a r2 = new kb.u$a
                java.lang.String r0 = r1.f62777c
                Mh.a$a r1 = r1.f62776b
                r2.<init>(r1, r0, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                kb.u$a r0 = (kb.u.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f62775a
                Mh.a$a r2 = r5.f62776b
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 != r3) goto L13
                kb.E r5 = r5.f62778d
                p020ai.r.b(r6)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4f
                goto L33
            L11:
                r5 = move-exception
                goto L46
            L13:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1b:
                p020ai.r.b(r6)
                kb.E r6 = p224kb.E.f62677a     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4f
                D1.v.e()     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4f
                java.lang.String r1 = r5.f62777c     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4f
                r5.f62778d = r6     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4f
                r5.f62775a = r3     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4f
                java.lang.Object r5 = Mb.p.a(r1, r5)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4f
                if (r5 != r0) goto L30
                return r0
            L30:
                r4 = r6
                r6 = r5
                r5 = r4
            L33:
                com.apple.android.music.storeapi.model.responses.social.RecommendedFriendsResponse r6 = (com.apple.android.music.storeapi.model.responses.social.RecommendedFriendsResponse) r6     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4f
                r5.getClass()     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4f
                com.apple.android.music.model.RecommendedFriendsResponse r5 = p224kb.E.b(r6)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4f
                boolean r6 = r2.e()     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4f
                if (r6 != 0) goto L4f
                r2.a(r5)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4f
                goto L4f
            L46:
                boolean r6 = r2.e()
                if (r6 != 0) goto L4f
                r2.c(r5)
            L4f:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Dh.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.J0 f62779a;

        public b(Nj.J0 r1) {
                r0 = this;
                r0.<init>()
                r0.f62779a = r1
                return
        }

        @Override // Dh.d
        public final void cancel() {
                r1 = this;
                Nj.J0 r1 = r1.f62779a
                r0 = 0
                r1.a(r0)
                return
        }
    }

    public u(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f62774a = r1
            return
    }

    @Override // p522zh.p
    public final void subscribe(p522zh.n<T> r4) {
            r3 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            kb.u$a r1 = new kb.u$a
            java.lang.String r3 = r3.f62774a
            Mh.a$a r4 = (Mh.a.C0120a) r4
            r2 = 0
            r1.<init>(r4, r3, r2)
            r3 = 3
            Nj.J0 r3 = Nj.C1699g.c(r0, r2, r2, r1, r3)
            kb.u$b r0 = new kb.u$b
            r0.<init>(r3)
            r4.b(r0)
            return
    }
}
