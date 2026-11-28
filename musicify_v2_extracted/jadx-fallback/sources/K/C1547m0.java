package K;

/* JADX INFO: renamed from: K.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.FocusableNode$onFocusStateChange$1", f = "Focusable.kt", l = {225}, m = "invokeSuspend", v = 1)
public final class C1547m0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K.C1545l0 f9744b;

    public C1547m0(K.C1545l0 r1, kotlin.coroutines.Continuation<? super K.C1547m0> r2) {
            r0 = this;
            r0.f9744b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            K.m0 r1 = new K.m0
            K.l0 r0 = r0.f9744b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            K.m0 r0 = (K.C1547m0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f9743a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L24
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            r3.f9743a = r2
            K.l0 r4 = r3.f9744b
            r1 = 0
            java.lang.Object r3 = p391t1.c.a(r4, r1, r3)
            if (r3 != r0) goto L24
            return r0
        L24:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
