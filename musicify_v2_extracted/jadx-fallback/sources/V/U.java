package V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.lazy.grid.LazyGridState$animateScrollToItem$2", f = "LazyGridState.kt", l = {615}, m = "invokeSuspend", v = 1)
public final class U extends p150gi.i implements p308oi.p<O.O0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f23070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ V.Z f23071c;

    public U(V.Z r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f23071c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            V.U r0 = new V.U
            V.Z r1 = r1.f23071c
            r0.<init>(r1, r3)
            r0.f23070b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O.O0 r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O.O0 r1 = (O.O0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            V.U r0 = (V.U) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f23069a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L43
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            java.lang.Object r5 = r4.f23070b
            O.O0 r5 = (O.O0) r5
            V.O r1 = new V.O
            V.Z r3 = r4.f23071c
            r1.<init>(r5, r3)
            L0.u r5 = V.Z.w
            z0.C0 r5 = r3.f23084e
            java.lang.Object r3 = r5.getValue()
            V.H r3 = (V.H) r3
            int r3 = r3.f22999j
            int r3 = r3 * 100
            java.lang.Object r5 = r5.getValue()
            V.H r5 = (V.H) r5
            O1.c r5 = r5.f22998i
            r4.f23069a = r2
            r2 = 0
            java.lang.Object r4 = W.n0.a(r1, r2, r3, r5, r4)
            if (r4 != r0) goto L43
            return r0
        L43:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
