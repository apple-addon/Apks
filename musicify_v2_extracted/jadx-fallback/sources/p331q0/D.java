package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$2$1$1$1", f = "FloatingActionButton.kt", l = {307}, m = "invokeSuspend", v = 1)
public final class D extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p331q0.X f68938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q.j f68939c;

    public D(p331q0.X r1, Q.j r2, kotlin.coroutines.Continuation<? super p331q0.D> r3) {
            r0 = this;
            r0.f68938b = r1
            r0.f68939c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            q0.D r2 = new q0.D
            q0.X r0 = r1.f68938b
            Q.j r1 = r1.f68939c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            q0.D r0 = (p331q0.D) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f68937a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L25
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            r3.f68937a = r2
            q0.X r4 = r3.f68938b
            Q.j r1 = r3.f68939c
            java.lang.Object r3 = r4.a(r1, r3)
            if (r3 != r0) goto L25
            return r0
        L25:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
