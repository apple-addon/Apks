package p482xh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "io.morfly.compose.bottomsheet.material3.BottomSheetStateKt$rememberBottomSheetState$3", f = "BottomSheetState.kt", l = {}, m = "invokeSuspend")
public final class V extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p482xh.C6870o<java.lang.Object>> f83984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6995q0 f83985b;

    public V(kotlin.jvm.internal.F<p482xh.C6870o<java.lang.Object>> r1, p506z0.InterfaceC6995q0 r2, kotlin.coroutines.Continuation<? super p482xh.V> r3) {
            r0 = this;
            r0.f83984a = r1
            r0.f83985b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            xh.V r2 = new xh.V
            kotlin.jvm.internal.F<xh.o<java.lang.Object>> r0 = r1.f83984a
            z0.q0 r1 = r1.f83985b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            xh.V r0 = (p482xh.V) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            z0.q0 r2 = r1.f83985b
            float r0 = r2.a()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L32
            kotlin.jvm.internal.F<xh.o<java.lang.Object>> r1 = r1.f83984a
            T r1 = r1.f62969a
            if (r1 == 0) goto L2b
            xh.o r1 = (p482xh.C6870o) r1
            xh.Y r0 = r1.e()
            z0.C0 r1 = r1.f84072g
            java.lang.Object r1 = r1.getValue()
            float r1 = r0.c(r1)
            r2.o(r1)
            goto L32
        L2b:
            java.lang.String r1 = "draggableState"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
        L32:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
