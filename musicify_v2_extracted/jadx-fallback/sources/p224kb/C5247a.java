package p224kb;

/* JADX INFO: renamed from: kb.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5247a<T> implements p522zh.p {

    /* JADX INFO: renamed from: kb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.storeapi.adapters.BrowseRxBridge$getAppUpdateCheckSingle$$inlined$singleFromCoroutine$1$1", f = "BrowseRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class C0739a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f62694b;

        public C0739a(Mh.a.C0120a r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                com.google.gson.Gson r0 = p224kb.C5252f.f62724a
                r1.f62694b = r2
                r2 = 2
                r1.<init>(r2, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                kb.a$a r2 = new kb.a$a
                Mh.a$a r1 = r1.f62694b
                com.google.gson.Gson r0 = p224kb.C5252f.f62724a
                r2.<init>(r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                kb.a$a r0 = (p224kb.C5247a.C0739a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f62693a
                Mh.a$a r2 = r4.f62694b
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 != r3) goto L11
                p020ai.r.b(r5)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L3b
                goto L28
            Lf:
                r4 = move-exception
                goto L32
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L19:
                p020ai.r.b(r5)
                D1.v.e()     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L3b
                r4.f62693a = r3     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L3b
                java.lang.Object r5 = Bb.g.a(r4)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L3b
                if (r5 != r0) goto L28
                return r0
            L28:
                boolean r4 = r2.e()     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L3b
                if (r4 != 0) goto L3b
                r2.a(r5)     // Catch: java.lang.Exception -> Lf java.util.concurrent.CancellationException -> L3b
                goto L3b
            L32:
                boolean r5 = r2.e()
                if (r5 != 0) goto L3b
                r2.c(r4)
            L3b:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: kb.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Dh.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.J0 f62695a;

        public b(Nj.J0 r1) {
                r0 = this;
                r0.<init>()
                r0.f62695a = r1
                return
        }

        @Override // Dh.d
        public final void cancel() {
                r1 = this;
                Nj.J0 r1 = r1.f62695a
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
            kb.a$a r0 = new kb.a$a
            com.google.gson.Gson r1 = p224kb.C5252f.f62724a
            Mh.a$a r4 = (Mh.a.C0120a) r4
            r1 = 0
            r0.<init>(r4, r1)
            r2 = 3
            Nj.J0 r3 = Nj.C1699g.c(r3, r1, r1, r0, r2)
            kb.a$b r0 = new kb.a$b
            r0.<init>(r3)
            r4.b(r0)
            return
    }
}
