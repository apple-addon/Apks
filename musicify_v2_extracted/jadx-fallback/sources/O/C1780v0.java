package O;

/* JADX INFO: renamed from: O.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$2", f = "MouseWheelScrollable.kt", l = {266}, m = "invokeSuspend", v = 1)
public final class C1780v0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super O.C1767o0.a>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O.C1767o0 f14275b;

    public C1780v0(O.C1767o0 r1, kotlin.coroutines.Continuation<? super O.C1780v0> r2) {
            r0 = this;
            r0.f14275b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            O.v0 r1 = new O.v0
            O.o0 r0 = r0.f14275b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super O.C1767o0.a> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.v0 r0 = (O.C1780v0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f14274a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            return r4
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            O.o0 r4 = r3.f14275b
            Pj.c r4 = r4.f14149e
            r3.f14274a = r2
            O.q0 r1 = new O.q0
            r2 = 0
            r1.<init>(r4, r2)
            java.lang.Object r3 = Nj.H.e(r1, r3)
            if (r3 != r0) goto L2b
            return r0
        L2b:
            return r3
    }
}
