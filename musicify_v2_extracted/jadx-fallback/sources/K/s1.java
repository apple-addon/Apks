package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s1 extends p291o1.AbstractC5575m implements p291o1.InterfaceC5565h, p291o1.InterfaceC5572k0 {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public O.e1 f9786Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public O.D0 f9787T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f9788U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public O.InterfaceC1749f0 f9789V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Q.l f9790W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public X.C2689p f9791X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f9792Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public K.X0 f9793Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public O.C1738a1 f9794a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public p291o1.InterfaceC5569j f9795b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public K.Y0 f9796c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public K.X0 f9797d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f9798e0;

    @Override // p291o1.InterfaceC5569j
    public final void Z() {
            r11 = this;
            boolean r0 = r11.v2()
            boolean r1 = r11.f9798e0
            if (r1 == r0) goto L25
            r11.f9798e0 = r0
            O.e1 r6 = r11.f9786Q
            O.D0 r5 = r11.f9787T
            boolean r9 = r11.f9792Y
            if (r9 == 0) goto L16
            K.X0 r0 = r11.f9797d0
        L14:
            r3 = r0
            goto L19
        L16:
            K.X0 r0 = r11.f9793Z
            goto L14
        L19:
            boolean r10 = r11.f9788U
            O.f0 r4 = r11.f9789V
            Q.l r7 = r11.f9790W
            X.p r8 = r11.f9791X
            r2 = r11
            r2.w2(r3, r4, r5, r6, r7, r8, r9, r10)
        L25:
            return
    }

    @Override // O0.i.c
    public final boolean g2() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // O0.i.c
    public final void j2() {
            r10 = this;
            boolean r0 = r10.v2()
            r10.f9798e0 = r0
            r10.u2()
            O.a1 r0 = r10.f9794a0
            if (r0 != 0) goto L30
            O.a1 r1 = new O.a1
            O.e1 r5 = r10.f9786Q
            boolean r0 = r10.f9792Y
            if (r0 == 0) goto L19
            K.X0 r0 = r10.f9797d0
        L17:
            r2 = r0
            goto L1c
        L19:
            K.X0 r0 = r10.f9793Z
            goto L17
        L1c:
            O.f0 r3 = r10.f9789V
            O.D0 r4 = r10.f9787T
            boolean r8 = r10.f9788U
            boolean r9 = r10.f9798e0
            Q.l r6 = r10.f9790W
            X.p r7 = r10.f9791X
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r10.r2(r1)
            r10.f9794a0 = r1
        L30:
            return
    }

    @Override // O0.i.c
    public final void k2() {
            r1 = this;
            o1.j r0 = r1.f9795b0
            if (r0 == 0) goto L7
            r1.s2(r0)
        L7:
            return
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
            r11 = this;
            z0.J r0 = K.a1.f9577a
            java.lang.Object r0 = p291o1.C5567i.a(r11, r0)
            K.Y0 r0 = (K.Y0) r0
            K.Y0 r1 = r11.f9796c0
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 != 0) goto L41
            r11.f9796c0 = r0
            r0 = 0
            r11.f9797d0 = r0
            o1.j r1 = r11.f9795b0
            if (r1 == 0) goto L1c
            r11.s2(r1)
        L1c:
            r11.f9795b0 = r0
            r11.u2()
            O.a1 r2 = r11.f9794a0
            if (r2 == 0) goto L41
            O.e1 r6 = r11.f9786Q
            O.D0 r5 = r11.f9787T
            boolean r0 = r11.f9792Y
            if (r0 == 0) goto L31
            K.X0 r0 = r11.f9797d0
        L2f:
            r3 = r0
            goto L34
        L31:
            K.X0 r0 = r11.f9793Z
            goto L2f
        L34:
            boolean r9 = r11.f9788U
            boolean r10 = r11.f9798e0
            O.f0 r4 = r11.f9789V
            Q.l r7 = r11.f9790W
            X.p r8 = r11.f9791X
            r2.M2(r3, r4, r5, r6, r7, r8, r9, r10)
        L41:
            return
    }

    public final void u2() {
            r2 = this;
            o1.j r0 = r2.f9795b0
            if (r0 != 0) goto L2e
            boolean r0 = r2.f9792Y
            if (r0 == 0) goto L11
            Ba.J r0 = new Ba.J
            r1 = 2
            r0.<init>(r2, r1)
            p291o1.C5574l0.a(r2, r0)
        L11:
            boolean r0 = r2.f9792Y
            if (r0 == 0) goto L18
            K.X0 r0 = r2.f9797d0
            goto L1a
        L18:
            K.X0 r0 = r2.f9793Z
        L1a:
            if (r0 == 0) goto L39
            o1.j r0 = r0.g()
            O0.i$c r1 = r0.g()
            boolean r1 = r1.f14366H
            if (r1 != 0) goto L39
            r2.r2(r0)
            r2.f9795b0 = r0
            return
        L2e:
            O0.i$c r1 = r0.g()
            boolean r1 = r1.f14366H
            if (r1 != 0) goto L39
            r2.r2(r0)
        L39:
            return
    }

    public final boolean v2() {
            r2 = this;
            O1.n r0 = O1.n.Ltr
            boolean r1 = r2.f14366H
            if (r1 == 0) goto Lc
            o1.E r0 = p291o1.C5571k.g(r2)
            O1.n r0 = r0.f66483c0
        Lc:
            O.D0 r2 = r2.f9787T
            O1.n r1 = O1.n.Rtl
            if (r0 != r1) goto L18
            O.D0 r0 = O.D0.Vertical
            if (r2 == r0) goto L18
            r2 = 0
            return r2
        L18:
            r2 = 1
            return r2
    }

    public final void w2(K.X0 r10, O.InterfaceC1749f0 r11, O.D0 r12, O.e1 r13, Q.l r14, X.C2689p r15, boolean r16, boolean r17) {
            r9 = this;
            r0 = r16
            r9.f9786Q = r13
            r9.f9787T = r12
            boolean r1 = r9.f9792Y
            r2 = 1
            r3 = 0
            if (r1 == r0) goto L10
            r9.f9792Y = r0
            r1 = r2
            goto L11
        L10:
            r1 = r3
        L11:
            K.X0 r4 = r9.f9793Z
            boolean r4 = kotlin.jvm.internal.l.c(r4, r10)
            if (r4 != 0) goto L1c
            r9.f9793Z = r10
            goto L1d
        L1c:
            r2 = r3
        L1d:
            if (r1 != 0) goto L27
            if (r2 == 0) goto L24
            if (r0 != 0) goto L24
            goto L27
        L24:
            r7 = r17
            goto L35
        L27:
            o1.j r10 = r9.f9795b0
            if (r10 == 0) goto L2e
            r9.s2(r10)
        L2e:
            r10 = 0
            r9.f9795b0 = r10
            r9.u2()
            goto L24
        L35:
            r9.f9788U = r7
            r9.f9789V = r11
            r9.f9790W = r14
            r9.f9791X = r15
            boolean r8 = r9.v2()
            r9.f9798e0 = r8
            O.a1 r0 = r9.f9794a0
            if (r0 == 0) goto L5a
            boolean r10 = r9.f9792Y
            if (r10 == 0) goto L54
            K.X0 r9 = r9.f9797d0
        L4d:
            r1 = r9
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            goto L57
        L54:
            K.X0 r9 = r9.f9793Z
            goto L4d
        L57:
            r0.M2(r1, r2, r3, r4, r5, r6, r7, r8)
        L5a:
            return
    }
}
