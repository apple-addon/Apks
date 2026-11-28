package K2;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.SimpleActor$offer$2", f = "SimpleActor.kt", l = {121, 121}, m = "invokeSuspend")
public final class f0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public H f9988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g0<Object> f9990c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(g0<Object> g0Var, Continuation<? super f0> continuation) {
        super(2, continuation);
        this.f9990c = g0Var;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new f0(this.f9990c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((f0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0047 A[PHI: r1 r7
      0x0047: PHI (r1v1 K2.H) = (r1v2 K2.H), (r1v3 K2.H) binds: [B:13:0x0044, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r7v6 java.lang.Object) = (r7v11 java.lang.Object), (r7v0 java.lang.Object) binds: [B:13:0x0044, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
    
        if (r1.invoke(r7, r6) == r0) goto L17;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0050 -> B:18:0x0053). Please report as a decompilation issue!!! */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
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
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.f0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
