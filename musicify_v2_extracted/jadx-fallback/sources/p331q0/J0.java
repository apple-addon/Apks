package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material.SnackbarHostKt$SnackbarHost$1$1", f = "SnackbarHost.kt", l = {166}, m = "invokeSuspend", v = 1)
public final class J0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p331q0.E0 f68972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p312p1.InterfaceC5658g f68973c;

    public J0(p331q0.E0 r1, p312p1.InterfaceC5658g r2, kotlin.coroutines.Continuation<? super p331q0.J0> r3) {
            r0 = this;
            r0.f68972b = r1
            r0.f68973c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            q0.J0 r2 = new q0.J0
            q0.E0 r0 = r1.f68972b
            p1.g r1 = r1.f68973c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            q0.J0 r0 = (p331q0.J0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f68971a
            q0.E0 r2 = r6.f68972b
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            p020ai.r.b(r7)
            goto L5c
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L17:
            p020ai.r.b(r7)
            if (r2 == 0) goto L5f
            q0.F0 r7 = r2.getDuration()
            java.lang.String r1 = r2.a()
            if (r1 == 0) goto L28
            r1 = r3
            goto L29
        L28:
            r1 = 0
        L29:
            int[] r4 = q0.K0.a.f68975a
            int r7 = r7.ordinal()
            r7 = r4[r7]
            if (r7 == r3) goto L45
            r4 = 2
            if (r7 == r4) goto L42
            r4 = 3
            if (r7 != r4) goto L3c
            r4 = 4000(0xfa0, double:1.9763E-320)
            goto L4a
        L3c:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L42:
            r4 = 10000(0x2710, double:4.9407E-320)
            goto L4a
        L45:
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L4a:
            p1.g r7 = r6.f68973c
            if (r7 != 0) goto L4f
            goto L53
        L4f:
            long r4 = r7.a(r4, r1)
        L53:
            r6.f68971a = r3
            java.lang.Object r6 = Nj.S.b(r4, r6)
            if (r6 != r0) goto L5c
            return r0
        L5c:
            r2.dismiss()
        L5f:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
