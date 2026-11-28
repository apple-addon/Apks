package p224kb;

/* JADX INFO: renamed from: kb.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5253g<T> implements p522zh.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62726b;

    /* JADX INFO: renamed from: kb.g$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.storeapi.adapters.ConnectRxBridge$getFollowsSingle$$inlined$singleFromCoroutine$1$1", f = "ConnectRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f62728b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f62729c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f62730d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public p224kb.C5254h f62731e;

        public a(Mh.a.C0120a r1, kotlin.coroutines.Continuation r2, java.lang.String r3, java.lang.String r4) {
                r0 = this;
                r0.f62728b = r1
                r0.f62729c = r3
                r0.f62730d = r4
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                kb.g$a r3 = new kb.g$a
                Mh.a$a r0 = r2.f62728b
                java.lang.String r1 = r2.f62729c
                java.lang.String r2 = r2.f62730d
                r3.<init>(r0, r4, r1, r2)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                kb.g$a r0 = (p224kb.C5253g.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f62727a
                Mh.a$a r2 = r7.f62728b
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 != r3) goto L13
                kb.h r7 = r7.f62731e
                p020ai.r.b(r8)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L53
                goto L37
            L11:
                r7 = move-exception
                goto L4a
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1b:
                p020ai.r.b(r8)
                kb.h r8 = p224kb.C5254h.f62733a     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L53
                D1.v.e()     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L53
                java.lang.String r1 = r7.f62729c     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L53
                java.lang.String r4 = "200"
                java.lang.String r5 = r7.f62730d     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L53
                r7.f62731e = r8     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L53
                r7.f62727a = r3     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L53
                java.lang.Object r7 = Eb.b.a(r1, r4, r5, r7)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L53
                if (r7 != r0) goto L34
                return r0
            L34:
                r6 = r8
                r8 = r7
                r7 = r6
            L37:
                com.apple.android.music.storeapi.model.responses.connect.FollowsResponse r8 = (com.apple.android.music.storeapi.model.responses.connect.FollowsResponse) r8     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L53
                r7.getClass()     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L53
                com.apple.android.music.model.FollowsResponse r7 = p224kb.C5254h.b(r8)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L53
                boolean r8 = r2.e()     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L53
                if (r8 != 0) goto L53
                r2.a(r7)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L53
                goto L53
            L4a:
                boolean r8 = r2.e()
                if (r8 != 0) goto L53
                r2.c(r7)
            L53:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: renamed from: kb.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Dh.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.J0 f62732a;

        public b(Nj.J0 r1) {
                r0 = this;
                r0.<init>()
                r0.f62732a = r1
                return
        }

        @Override // Dh.d
        public final void cancel() {
                r1 = this;
                Nj.J0 r1 = r1.f62732a
                r0 = 0
                r1.a(r0)
                return
        }
    }

    public C5253g(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f62725a = r1
            r0.f62726b = r2
            return
    }

    @Override // p522zh.p
    public final void subscribe(p522zh.n<T> r5) {
            r4 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            kb.g$a r1 = new kb.g$a
            java.lang.String r2 = r4.f62725a
            Mh.a$a r5 = (Mh.a.C0120a) r5
            r3 = 0
            java.lang.String r4 = r4.f62726b
            r1.<init>(r5, r3, r2, r4)
            r4 = 3
            Nj.J0 r4 = Nj.C1699g.c(r0, r3, r3, r1, r4)
            kb.g$b r0 = new kb.g$b
            r0.<init>(r4)
            r5.b(r0)
            return
    }
}
