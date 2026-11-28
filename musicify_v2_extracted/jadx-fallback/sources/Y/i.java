package Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends O0.i.c implements p391t1.a, p291o1.A {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public O.C1781w f26528L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f26529M;

    public static final U0.d r2(Y.i r2, p291o1.AbstractC5558d0 r3, p391t1.b r4) {
            boolean r0 = r2.f14366H
            r1 = 0
            if (r0 != 0) goto L6
            goto L24
        L6:
            boolean r0 = r2.f26529M
            if (r0 != 0) goto Lb
            goto L24
        Lb:
            o1.d0 r2 = p291o1.C5571k.f(r2)
            O0.i$c r0 = r3.n1()
            boolean r0 = r0.f14366H
            if (r0 == 0) goto L18
            goto L19
        L18:
            r3 = r1
        L19:
            if (r3 != 0) goto L1c
            goto L24
        L1c:
            java.lang.Object r4 = r4.invoke()
            U0.d r4 = (U0.d) r4
            if (r4 != 0) goto L25
        L24:
            return r1
        L25:
            r0 = 0
            U0.d r2 = r2.N(r3, r0)
            long r2 = r2.f()
            U0.d r2 = r4.k(r2)
            return r2
    }

    @Override // p391t1.a
    public final java.lang.Object Y1(p291o1.AbstractC5558d0 r7, p391t1.b r8, p150gi.c r9) {
            r6 = this;
            Y.g r4 = new Y.g
            r4.<init>(r6, r7, r8)
            Y.h r0 = new Y.h
            r5 = 0
            r1 = r6
            r2 = r7
            r3 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Object r6 = Nj.H.e(r0, r9)
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            if (r6 != r7) goto L17
            return r6
        L17:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    @Override // O0.i.c
    public final boolean g2() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p291o1.A
    public final void j(p252m1.A r1) {
            r0 = this;
            r1 = 1
            r0.f26529M = r1
            return
    }
}
