package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2912j implements Nj.InterfaceC1688a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.H<?> f31567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.CoroutineLiveData f31568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31569c;

    /* JADX INFO: renamed from: androidx.lifecycle.j$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.lifecycle.EmittedSource$dispose$1", f = "CoroutineLiveData.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.C2912j f31570a;

        public a(androidx.lifecycle.C2912j r1, kotlin.coroutines.Continuation<? super androidx.lifecycle.C2912j.a> r2) {
                r0 = this;
                r0.f31570a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                androidx.lifecycle.j$a r1 = new androidx.lifecycle.j$a
                androidx.lifecycle.j r0 = r0.f31570a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.lifecycle.j$a r0 = (androidx.lifecycle.C2912j.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                androidx.lifecycle.j r1 = r1.f31570a
                boolean r2 = r1.f31569c
                if (r2 != 0) goto L15
                androidx.lifecycle.CoroutineLiveData r2 = r1.f31568b
                androidx.lifecycle.H<?> r0 = r1.f31567a
                r2.removeSource(r0)
                r2 = 1
                r1.f31569c = r2
            L15:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public C2912j(androidx.lifecycle.H r2, androidx.lifecycle.CoroutineLiveData r3) {
            r1 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f31567a = r2
            r1.f31568b = r3
            return
    }

    @Override // Nj.InterfaceC1688a0
    public final void dispose() {
            r3 = this;
            Xj.c r0 = Nj.Y.f13596a
            Oj.e r0 = Uj.q.f22955a
            Oj.e r0 = r0.z0()
            Uj.d r0 = Nj.H.a(r0)
            androidx.lifecycle.j$a r1 = new androidx.lifecycle.j$a
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }
}
