package p224kb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B<T> implements p522zh.p {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.storeapi.adapters.SocialRxBridge$socialOffboardSingle$$inlined$singleFromCoroutine$1$1", f = "SocialRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f62662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p224kb.E f62663c;

        public a(Mh.a.C0120a r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f62662b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                kb.B$a r1 = new kb.B$a
                Mh.a$a r0 = r0.f62662b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                kb.B$a r0 = (kb.B.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f62661a
                Mh.a$a r2 = r5.f62662b
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 != r3) goto L13
                kb.E r5 = r5.f62663c
                p020ai.r.b(r6)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4d
                goto L31
            L11:
                r5 = move-exception
                goto L44
            L13:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1b:
                p020ai.r.b(r6)
                kb.E r6 = p224kb.E.f62677a     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4d
                D1.v.e()     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4d
                r5.f62663c = r6     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4d
                r5.f62661a = r3     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4d
                java.lang.Object r5 = Mb.p.i(r5)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4d
                if (r5 != r0) goto L2e
                return r0
            L2e:
                r4 = r6
                r6 = r5
                r5 = r4
            L31:
                com.apple.android.music.storeapi.model.responses.connect.BaseResponse r6 = (com.apple.android.music.storeapi.model.responses.connect.BaseResponse) r6     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4d
                r5.getClass()     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4d
                com.apple.android.music.model.BaseResponse r5 = p224kb.E.a(r6)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4d
                boolean r6 = r2.e()     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4d
                if (r6 != 0) goto L4d
                r2.a(r5)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L4d
                goto L4d
            L44:
                boolean r6 = r2.e()
                if (r6 != 0) goto L4d
                r2.c(r5)
            L4d:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Dh.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.J0 f62664a;

        public b(Nj.J0 r1) {
                r0 = this;
                r0.<init>()
                r0.f62664a = r1
                return
        }

        @Override // Dh.d
        public final void cancel() {
                r1 = this;
                Nj.J0 r1 = r1.f62664a
                r0 = 0
                r1.a(r0)
                return
        }
    }

    @Override // p522zh.p
    public final void subscribe(p522zh.n<T> r4) {
            r3 = this;
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            Uj.d r3 = Nj.H.a(r3)
            kb.B$a r0 = new kb.B$a
            Mh.a$a r4 = (Mh.a.C0120a) r4
            r1 = 0
            r0.<init>(r4, r1)
            r2 = 3
            Nj.J0 r3 = Nj.C1699g.c(r3, r1, r1, r0, r2)
            kb.B$b r0 = new kb.B$b
            r0.<init>(r3)
            r4.b(r0)
            return
    }
}
