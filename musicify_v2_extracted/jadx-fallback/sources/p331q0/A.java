package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material.DefaultButtonElevation$elevation$2$1", f = "Button.kt", l = {551, 560}, m = "invokeSuspend", v = 1)
public final class A extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C1231c<O1.f, I.C1255o> f68926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f68927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q.j f68928d;

    public A(I.C1231c r1, float r2, R6.b r3, Q.j r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f68926b = r1
            r0.f68927c = r2
            r0.f68928d = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            q0.A r0 = new q0.A
            I.c<O1.f, I.o> r1 = r6.f68926b
            float r2 = r6.f68927c
            r3 = 0
            Q.j r4 = r6.f68928d
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            q0.A r0 = (p331q0.A) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r2.f68925a
            r1 = 2
            if (r0 == 0) goto L18
            r2 = 1
            if (r0 == r2) goto Lc
            if (r0 != r1) goto L10
        Lc:
            p020ai.r.b(r3)
            goto L2f
        L10:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r3)
            throw r2
        L18:
            p020ai.r.b(r3)
            I.c<O1.f, I.o> r3 = r2.f68926b
            z0.C0 r0 = r3.f6719e
            java.lang.Object r0 = r0.getValue()
            O1.f r0 = (O1.f) r0
            float r0 = r0.f14397a
            float r2 = r2.f68927c
            boolean r2 = O1.f.e(r0, r2)
            if (r2 == 0) goto L32
        L2f:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L32:
            z0.C0 r2 = r3.f6719e
            java.lang.Object r2 = r2.getValue()
            O1.f r2 = (O1.f) r2
            float r2 = r2.f14397a
            r2 = 0
            throw r2
    }
}
