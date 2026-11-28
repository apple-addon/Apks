package Nj;

/* JADX INFO: renamed from: Nj.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.InterruptibleKt$runInterruptible$2", f = "Interruptible.kt", l = {}, m = "invokeSuspend")
public final class C1716o0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f13647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Z5.d f13648b;

    public C1716o0(Z5.d r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f13648b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Nj.o0 r0 = new Nj.o0
            Z5.d r1 = r1.f13648b
            r0.<init>(r1, r3)
            r0.f13647a = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Nj.o0 r0 = (Nj.C1716o0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r4)
            java.lang.Object r4 = r3.f13647a
            Nj.G r4 = (Nj.G) r4
            ei.e r4 = r4.getCoroutineContext()
            Z5.d r3 = r3.f13648b
            Nj.P0 r0 = new Nj.P0     // Catch: java.lang.InterruptedException -> L46
            r0.<init>()     // Catch: java.lang.InterruptedException -> L46
            Nj.r0 r4 = Nj.C1727u0.k(r4)     // Catch: java.lang.InterruptedException -> L46
            Nj.a0 r4 = Nj.C1727u0.l(r4, r0)     // Catch: java.lang.InterruptedException -> L46
            r0.f13578f = r4     // Catch: java.lang.InterruptedException -> L46
        L1e:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = Nj.P0.f13576g     // Catch: java.lang.InterruptedException -> L46
            int r1 = r4.get(r0)     // Catch: java.lang.InterruptedException -> L46
            if (r1 == 0) goto L32
            r4 = 2
            if (r1 == r4) goto L39
            r4 = 3
            if (r1 != r4) goto L2d
            goto L39
        L2d:
            Nj.P0.l(r1)     // Catch: java.lang.InterruptedException -> L46
            r3 = 0
            throw r3     // Catch: java.lang.InterruptedException -> L46
        L32:
            r2 = 0
            boolean r4 = r4.compareAndSet(r0, r1, r2)     // Catch: java.lang.InterruptedException -> L46
            if (r4 == 0) goto L1e
        L39:
            java.lang.Object r3 = r3.invoke()     // Catch: java.lang.Throwable -> L41
            r0.k()     // Catch: java.lang.InterruptedException -> L46
            return r3
        L41:
            r3 = move-exception
            r0.k()     // Catch: java.lang.InterruptedException -> L46
            throw r3     // Catch: java.lang.InterruptedException -> L46
        L46:
            r3 = move-exception
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "Blocking call was interrupted due to parent cancellation"
            r4.<init>(r0)
            java.lang.Throwable r3 = r4.initCause(r3)
            throw r3
    }
}
