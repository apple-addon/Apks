package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.SimpleActor$offer$2", f = "SimpleActor.kt", l = {121, 121}, m = "invokeSuspend")
public final class f0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K2.H f9988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K2.g0<java.lang.Object> f9990c;

    public f0(K2.g0<java.lang.Object> r1, kotlin.coroutines.Continuation<? super K2.f0> r2) {
            r0 = this;
            r0.f9990c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            K2.f0 r1 = new K2.f0
            K2.g0<java.lang.Object> r0 = r0.f9990c
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            K2.f0 r0 = (K2.f0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f9989b
            r2 = 2
            r3 = 1
            K2.g0<java.lang.Object> r4 = r6.f9990c
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            p020ai.r.b(r7)
            goto L53
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            K2.H r1 = r6.f9988a
            p020ai.r.b(r7)
            goto L47
        L20:
            p020ai.r.b(r7)
            E1.S r7 = r4.f9998d
            java.lang.Object r7 = r7.f3096a
            java.util.concurrent.atomic.AtomicInteger r7 = (java.util.concurrent.atomic.AtomicInteger) r7
            int r7 = r7.get()
            if (r7 <= 0) goto L62
        L2f:
            Nj.G r7 = r4.f9995a
            ei.e r7 = r7.getCoroutineContext()
            Nj.C1727u0.i(r7)
            K2.H r1 = r4.f9996b
            Pj.c r7 = r4.f9997c
            r6.f9988a = r1
            r6.f9989b = r3
            java.lang.Object r7 = r7.F(r6)
            if (r7 != r0) goto L47
            goto L52
        L47:
            r5 = 0
            r6.f9988a = r5
            r6.f9989b = r2
            java.lang.Object r7 = r1.invoke(r7, r6)
            if (r7 != r0) goto L53
        L52:
            return r0
        L53:
            E1.S r7 = r4.f9998d
            java.lang.Object r7 = r7.f3096a
            java.util.concurrent.atomic.AtomicInteger r7 = (java.util.concurrent.atomic.AtomicInteger) r7
            int r7 = r7.decrementAndGet()
            if (r7 != 0) goto L2f
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L62:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Check failed."
            r6.<init>(r7)
            throw r6
    }
}
