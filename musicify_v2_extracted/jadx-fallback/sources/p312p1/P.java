package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P implements p312p1.V0, Nj.G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.View f67829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E1.N f67830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Nj.G f67831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference<O0.l<p312p1.F0>> f67832d;

    public P(android.view.View r1, E1.N r2, Nj.G r3) {
            r0 = this;
            r0.<init>()
            r0.f67829a = r1
            r0.f67830b = r2
            r0.f67831c = r3
            java.util.concurrent.atomic.AtomicReference r1 = new java.util.concurrent.atomic.AtomicReference
            r2 = 0
            r1.<init>(r2)
            r0.f67832d = r1
            return
    }

    @Override // p312p1.U0
    public final p129fi.a a(p312p1.P0 r6, p150gi.c r7) {
            r5 = this;
            boolean r0 = r7 instanceof p312p1.M
            if (r0 == 0) goto L13
            r0 = r7
            p1.M r0 = (p312p1.M) r0
            int r1 = r0.f67818c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67818c = r1
            goto L18
        L13:
            p1.M r0 = new p1.M
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f67816a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f67818c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2b:
            p020ai.r.b(r7)
            goto L4d
        L2f:
            p020ai.r.b(r7)
            java.util.concurrent.atomic.AtomicReference<O0.l<p1.F0>> r7 = r5.f67832d
            p1.N r2 = new p1.N
            r2.<init>(r6, r5)
            p1.O r6 = new p1.O
            r4 = 0
            r6.<init>(r5, r4)
            r0.f67818c = r3
            O0.m r5 = new O0.m
            r5.<init>(r2, r7, r6, r4)
            java.lang.Object r5 = Nj.H.e(r5, r0)
            if (r5 != r1) goto L4d
            return r1
        L4d:
            ai.h r5 = new ai.h
            r5.<init>()
            throw r5
    }

    @Override // Nj.G
    public final p108ei.e getCoroutineContext() {
            r0 = this;
            Nj.G r0 = r0.f67831c
            ei.e r0 = r0.getCoroutineContext()
            return r0
    }

    @Override // p312p1.U0
    public final android.view.View getView() {
            r0 = this;
            android.view.View r0 = r0.f67829a
            return r0
    }
}
