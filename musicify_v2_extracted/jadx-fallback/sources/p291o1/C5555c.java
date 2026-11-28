package p291o1;

/* JADX INFO: renamed from: o1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5555c extends O0.i.c implements p291o1.B, p291o1.r, p291o1.G0, p291o1.D0, p271n1.f, p291o1.B0, p291o1.A, p291o1.InterfaceC5584t, T0.InterfaceC2342j, T0.z, T0.E, p291o1.r0, S0.b {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public O0.i.b f66691L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f66692M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p271n1.a f66693Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public java.util.HashSet<p271n1.c<?>> f66694T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public p252m1.A f66695U;

    /* JADX INFO: renamed from: o1.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p291o1.C5555c f66696a;

        public a(p291o1.C5555c r1) {
                r0 = this;
                r0.f66696a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r0 = this;
                o1.c r0 = r0.f66696a
                r0.t2()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: o1.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements o1.q0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p291o1.C5555c f66697a;

        public b(p291o1.C5555c r1) {
                r0 = this;
                r0.<init>()
                r0.f66697a = r1
                return
        }

        @Override // o1.q0.a
        public final void i() {
                r1 = this;
                o1.c r1 = r1.f66697a
                m1.A r0 = r1.f66695U
                if (r0 != 0) goto Lf
                r0 = 4194304(0x400000, float:5.877472E-39)
                o1.d0 r0 = p291o1.C5571k.e(r1, r0)
                r1.j(r0)
            Lf:
                return
        }
    }

    /* JADX INFO: renamed from: o1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0783c extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p291o1.C5555c f66698a;

        public C0783c(p291o1.C5555c r1) {
                r0 = this;
                r0.f66698a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r1 = this;
                o1.c r1 = r1.f66698a
                O0.i$b r1 = r1.f66691L
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer"
                kotlin.jvm.internal.l.e(r1, r0)
                n1.d r1 = (p271n1.d) r1
                r1.s1()
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L r17) {
            r16 = this;
            r0 = r16
            r1 = r17
            O0.i$b r0 = r0.f66691L
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier"
            kotlin.jvm.internal.l.e(r0, r2)
            w1.u r0 = (p447w1.u) r0
            w1.q r0 = r0.u()
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration"
            kotlin.jvm.internal.l.e(r1, r2)
            w1.q r1 = (p447w1.C6562q) r1
            boolean r2 = r0.f80180c
            r3 = 1
            if (r2 == 0) goto L1f
            r1.f80180c = r3
        L1f:
            boolean r2 = r0.f80181d
            if (r2 == 0) goto L25
            r1.f80181d = r3
        L25:
            F.K<w1.K<?>, java.lang.Object> r0 = r0.f80178a
            java.lang.Object[] r2 = r0.f3548b
            java.lang.Object[] r3 = r0.f3549c
            long[] r0 = r0.f3547a
            int r4 = r0.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto La9
            r6 = 0
        L33:
            r7 = r0[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto La4
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = 0
        L4d:
            if (r11 >= r9) goto La1
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L98
            int r12 = r6 << 3
            int r12 = r12 + r11
            r13 = r2[r12]
            r12 = r3[r12]
            w1.K r13 = (p447w1.K) r13
            F.K<w1.K<?>, java.lang.Object> r14 = r1.f80178a
            boolean r15 = r14.a(r13)
            if (r15 != 0) goto L6d
            r14.m(r13, r12)
            goto L98
        L6d:
            boolean r15 = r12 instanceof p447w1.C6546a
            if (r15 == 0) goto L98
            java.lang.Object r15 = r14.d(r13)
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>"
            kotlin.jvm.internal.l.e(r15, r5)
            w1.a r15 = (p447w1.C6546a) r15
            w1.a r5 = new w1.a
            r17 = r10
            java.lang.String r10 = r15.f80127a
            if (r10 != 0) goto L89
            r10 = r12
            w1.a r10 = (p447w1.C6546a) r10
            java.lang.String r10 = r10.f80127a
        L89:
            T extends ai.f<? extends java.lang.Boolean> r15 = r15.f80128b
            if (r15 != 0) goto L91
            w1.a r12 = (p447w1.C6546a) r12
            T extends ai.f<? extends java.lang.Boolean> r15 = r12.f80128b
        L91:
            r5.<init>(r10, r15)
            r14.m(r13, r5)
            goto L9a
        L98:
            r17 = r10
        L9a:
            long r7 = r7 >> r17
            int r11 = r11 + 1
            r10 = r17
            goto L4d
        La1:
            r5 = r10
            if (r9 != r5) goto La9
        La4:
            if (r6 == r4) goto La9
            int r6 = r6 + 1
            goto L33
        La9:
            return
    }

    @Override // p271n1.f
    public final java.lang.Object K1(p271n1.h r10) {
            r9 = this;
            java.util.HashSet<n1.c<?>> r0 = r9.f66694T
            r0.add(r10)
            O0.i$c r0 = r9.f14367a
            boolean r0 = r0.f14366H
            if (r0 != 0) goto L10
            java.lang.String r0 = "visitAncestors called on an unattached node"
            p234l1.a.b(r0)
        L10:
            O0.i$c r0 = r9.f14367a
            O0.i$c r0 = r0.f14371e
            o1.E r9 = p291o1.C5571k.g(r9)
        L18:
            if (r9 == 0) goto L9d
            o1.b0 r1 = r9.f66494i0
            O0.i$c r1 = r1.f66680f
            int r1 = r1.f14370d
            r1 = r1 & 32
            r2 = 0
            if (r1 == 0) goto L8c
        L25:
            if (r0 == 0) goto L8c
            int r1 = r0.f14369c
            r1 = r1 & 32
            if (r1 == 0) goto L89
            r1 = r0
            r3 = r2
        L2f:
            if (r1 == 0) goto L89
            boolean r4 = r1 instanceof p271n1.f
            if (r4 == 0) goto L4a
            n1.f r1 = (p271n1.f) r1
            de.f r4 = r1.e0()
            boolean r4 = r4.H0(r10)
            if (r4 == 0) goto L84
            de.f r9 = r1.e0()
            java.lang.Object r9 = r9.O0(r10)
            return r9
        L4a:
            int r4 = r1.f14369c
            r4 = r4 & 32
            if (r4 == 0) goto L84
            boolean r4 = r1 instanceof p291o1.AbstractC5575m
            if (r4 == 0) goto L84
            r4 = r1
            o1.m r4 = (p291o1.AbstractC5575m) r4
            O0.i$c r4 = r4.f66782M
            r5 = 0
            r6 = r5
        L5b:
            r7 = 1
            if (r4 == 0) goto L81
            int r8 = r4.f14369c
            r8 = r8 & 32
            if (r8 == 0) goto L7e
            int r6 = r6 + 1
            if (r6 != r7) goto L6a
            r1 = r4
            goto L7e
        L6a:
            if (r3 != 0) goto L75
            B0.c r3 = new B0.c
            r7 = 16
            O0.i$c[] r7 = new O0.i.c[r7]
            r3.<init>(r5, r7)
        L75:
            if (r1 == 0) goto L7b
            r3.e(r1)
            r1 = r2
        L7b:
            r3.e(r4)
        L7e:
            O0.i$c r4 = r4.f14372f
            goto L5b
        L81:
            if (r6 != r7) goto L84
            goto L2f
        L84:
            O0.i$c r1 = p291o1.C5571k.b(r3)
            goto L2f
        L89:
            O0.i$c r0 = r0.f14371e
            goto L25
        L8c:
            o1.E r9 = r9.H()
            if (r9 == 0) goto L9a
            o1.b0 r0 = r9.f66494i0
            if (r0 == 0) goto L9a
            o1.I0 r0 = r0.f66679e
            goto L18
        L9a:
            r0 = r2
            goto L18
        L9d:
            oi.a<T> r9 = r10.f65660a
            java.lang.Object r9 = r9.invoke()
            return r9
    }

    @Override // p291o1.D0
    public final boolean R1() {
            r1 = this;
            O0.i$b r1 = r1.f66691L
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"
            kotlin.jvm.internal.l.e(r1, r0)
            i1.C r1 = (p173i1.C) r1
            i1.F$b r1 = r1.p1()
            r1.getClass()
            r1 = 1
            return r1
    }

    @Override // p291o1.D0
    public final void X() {
            r1 = this;
            O0.i$b r1 = r1.f66691L
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"
            kotlin.jvm.internal.l.e(r1, r0)
            i1.C r1 = (p173i1.C) r1
            i1.F$b r1 = r1.p1()
            r1.getClass()
            return
    }

    @Override // p291o1.r0
    public final boolean Z0() {
            r0 = this;
            boolean r0 = r0.f14366H
            return r0
    }

    @Override // S0.b
    public final long c() {
            r2 = this;
            r0 = 128(0x80, float:1.8E-43)
            o1.d0 r2 = p291o1.C5571k.e(r2, r0)
            long r0 = r2.f65021c
            long r0 = O1.m.c(r0)
            return r0
    }

    @Override // T0.InterfaceC2342j
    public final void d(T0.H r2) {
            r1 = this;
            O0.i$b r1 = r1.f66691L
            boolean r0 = r1 instanceof T0.InterfaceC2341i
            if (r0 != 0) goto Lb
            java.lang.String r0 = "onFocusEvent called on wrong node"
            p234l1.a.b(r0)
        Lb:
            T0.i r1 = (T0.InterfaceC2341i) r1
            r1.d(r2)
            return
    }

    @Override // p271n1.f
    public final p082de.AbstractC4927f e0() {
            r0 = this;
            n1.a r0 = r0.f66693Q
            if (r0 == 0) goto L5
            return r0
        L5:
            n1.b r0 = p271n1.b.f65659b
            return r0
    }

    @Override // p291o1.A
    public final void f(long r2) {
            r1 = this;
            O0.i$b r1 = r1.f66691L
            boolean r0 = r1 instanceof p252m1.InterfaceC5466q0
            if (r0 == 0) goto Lb
            m1.q0 r1 = (p252m1.InterfaceC5466q0) r1
            r1.f(r2)
        Lb:
            return
    }

    @Override // S0.b
    public final O1.c getDensity() {
            r0 = this;
            o1.E r0 = p291o1.C5571k.g(r0)
            O1.c r0 = r0.f66481b0
            return r0
    }

    @Override // S0.b
    public final O1.n getLayoutDirection() {
            r0 = this;
            o1.E r0 = p291o1.C5571k.g(r0)
            O1.n r0 = r0.f66483c0
            return r0
    }

    @Override // p291o1.B
    public final int h(p291o1.L r2, p252m1.InterfaceC5472u r3, int r4) {
            r1 = this;
            O0.i$b r1 = r1.f66691L
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"
            kotlin.jvm.internal.l.e(r1, r0)
            m1.M r1 = (p252m1.M) r1
            int r1 = r1.h(r2, r3, r4)
            return r1
    }

    @Override // p291o1.r
    public final void i(p291o1.H r6) {
            r5 = this;
            O0.i$b r0 = r5.f66691L
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier"
            kotlin.jvm.internal.l.e(r0, r1)
            r1 = r0
            S0.k r1 = (S0.k) r1
            boolean r2 = r5.f66692M
            if (r2 == 0) goto L2f
            boolean r0 = r0 instanceof S0.j
            if (r0 == 0) goto L2f
            O0.i$b r0 = r5.f66691L
            boolean r2 = r0 instanceof S0.j
            if (r2 == 0) goto L2c
            o1.q0 r2 = p291o1.C5571k.h(r5)
            o1.A0 r2 = r2.getSnapshotObserver()
            o1.e$b r3 = p291o1.C5559e.f66749a
            o1.d r4 = new o1.d
            r4.<init>(r0, r5)
            M0.t r0 = r2.f66444a
            r0.c(r5, r3, r4)
        L2c:
            r0 = 0
            r5.f66692M = r0
        L2f:
            r1.i(r6)
            return
    }

    @Override // p291o1.A
    public final void j(p252m1.A r2) {
            r1 = this;
            r1.f66695U = r2
            O0.i$b r1 = r1.f66691L
            boolean r0 = r1 instanceof p252m1.InterfaceC5464p0
            if (r0 == 0) goto Ld
            m1.p0 r1 = (p252m1.InterfaceC5464p0) r1
            r1.j(r2)
        Ld:
            return
    }

    @Override // O0.i.c
    public final void j2() {
            r1 = this;
            r0 = 1
            r1.r2(r0)
            return
    }

    @Override // p291o1.B
    public final int k(p291o1.L r2, p252m1.InterfaceC5472u r3, int r4) {
            r1 = this;
            O0.i$b r1 = r1.f66691L
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"
            kotlin.jvm.internal.l.e(r1, r0)
            m1.M r1 = (p252m1.M) r1
            int r1 = r1.k(r2, r3, r4)
            return r1
    }

    @Override // O0.i.c
    public final void k2() {
            r0 = this;
            r0.s2()
            return
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(p291o1.AbstractC5558d0 r2) {
            r1 = this;
            O0.i$b r1 = r1.f66691L
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier"
            kotlin.jvm.internal.l.e(r1, r0)
            m1.m0 r1 = (p252m1.InterfaceC5458m0) r1
            r1.m(r2)
            return
    }

    @Override // p291o1.D0
    public final void m1() {
            r10 = this;
            O0.i$b r10 = r10.f66691L
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"
            kotlin.jvm.internal.l.e(r10, r0)
            i1.C r10 = (p173i1.C) r10
            i1.F$b r10 = r10.p1()
            i1.F$a r0 = r10.f59428b
            i1.F$a r1 = i1.F.a.Dispatching
            if (r0 != r1) goto L3a
            long r2 = android.os.SystemClock.uptimeMillis()
            i1.G r0 = new i1.G
            i1.F r1 = r10.f59430d
            r0.<init>(r1)
            r6 = 3
            r7 = 0
            r8 = 0
            r9 = 0
            r4 = r2
            android.view.MotionEvent r2 = android.view.MotionEvent.obtain(r2, r4, r6, r7, r8, r9)
            r3 = 0
            r2.setSource(r3)
            r0.invoke(r2)
            r2.recycle()
            i1.F$a r0 = i1.F.a.Unknown
            r10.f59428b = r0
            r1.f59426c = r3
            r0 = 0
            r10.f59429c = r0
        L3a:
            return
    }

    @Override // p291o1.B
    public final int n(p291o1.L r2, p252m1.InterfaceC5472u r3, int r4) {
            r1 = this;
            O0.i$b r1 = r1.f66691L
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"
            kotlin.jvm.internal.l.e(r1, r0)
            m1.M r1 = (p252m1.M) r1
            int r1 = r1.n(r2, r3, r4)
            return r1
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r2, p252m1.Z r3, long r4) {
            r1 = this;
            O0.i$b r1 = r1.f66691L
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"
            kotlin.jvm.internal.l.e(r1, r0)
            m1.M r1 = (p252m1.M) r1
            m1.b0 r1 = r1.o(r2, r3, r4)
            return r1
    }

    @Override // p291o1.r
    public final void o1() {
            r1 = this;
            r0 = 1
            r1.f66692M = r0
            p291o1.C5583s.a(r1)
            return
    }

    @Override // p291o1.InterfaceC5569j, p291o1.D0
    public final void p() {
            r1 = this;
            O0.i$b r0 = r1.f66691L
            boolean r0 = r0 instanceof p173i1.C
            if (r0 == 0) goto L9
            r1.m1()
        L9:
            return
    }

    @Override // p291o1.D0
    public final void p0(p173i1.C5058o r10, p173i1.EnumC5059p r11, long r12) {
            r9 = this;
            O0.i$b r9 = r9.f66691L
            java.lang.String r12 = "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"
            kotlin.jvm.internal.l.e(r9, r12)
            i1.C r9 = (p173i1.C) r9
            i1.F$b r9 = r9.p1()
            r9.getClass()
            java.lang.Object r12 = r10.f59518a
            r13 = r12
            java.util.Collection r13 = (java.util.Collection) r13
            int r0 = r13.size()
            r1 = 0
            r2 = r1
        L1b:
            r3 = 1
            if (r2 >= r0) goto L35
            java.lang.Object r4 = r12.get(r2)
            i1.x r4 = (p173i1.x) r4
            boolean r5 = Oc.c.e(r4)
            if (r5 != 0) goto L33
            boolean r4 = Oc.c.g(r4)
            if (r4 != 0) goto L33
            int r2 = r2 + 1
            goto L1b
        L33:
            r0 = r1
            goto L36
        L35:
            r0 = r3
        L36:
            if (r0 == 0) goto L51
            int r2 = r13.size()
            r4 = r1
        L3d:
            if (r4 >= r2) goto L4f
            java.lang.Object r5 = r12.get(r4)
            i1.x r5 = (p173i1.x) r5
            boolean r5 = r5.b()
            if (r5 == 0) goto L4c
            goto L51
        L4c:
            int r4 = r4 + 1
            goto L3d
        L4f:
            r2 = r3
            goto L52
        L51:
            r2 = r1
        L52:
            i1.F r4 = r9.f59430d
            boolean r5 = r4.f59426c
            if (r5 != 0) goto L7a
            int r5 = r13.size()
            r6 = r1
        L5d:
            if (r6 >= r5) goto L75
            java.lang.Object r7 = r12.get(r6)
            i1.x r7 = (p173i1.x) r7
            boolean r8 = Oc.c.e(r7)
            if (r8 != 0) goto L7a
            boolean r7 = Oc.c.g(r7)
            if (r7 == 0) goto L72
            goto L7a
        L72:
            int r6 = r6 + 1
            goto L5d
        L75:
            if (r2 == 0) goto L78
            goto L7a
        L78:
            r2 = r1
            goto L7b
        L7a:
            r2 = r3
        L7b:
            i1.F$a r5 = r9.f59428b
            i1.F$a r6 = i1.F.a.NotDispatching
            if (r5 == r6) goto Lcc
            i1.p r5 = p173i1.EnumC5059p.Initial
            if (r11 != r5) goto L96
            if (r2 == 0) goto L96
            r9.f59429c = r10
            if (r0 == 0) goto L92
            boolean r5 = r4.f59426c
            if (r5 == 0) goto L90
            goto L92
        L90:
            r5 = r1
            goto L93
        L92:
            r5 = r3
        L93:
            r9.C(r10, r5)
        L96:
            i1.p r5 = p173i1.EnumC5059p.Main
            if (r11 != r5) goto Lbb
            if (r0 == 0) goto Lbb
            i1.o r5 = r9.f59429c
            boolean r5 = r10.equals(r5)
            if (r5 == 0) goto Lbb
            boolean r5 = r4.f59426c
            if (r5 == 0) goto Lbb
            int r5 = r13.size()
            r6 = r1
        Lad:
            if (r6 >= r5) goto Lbb
            java.lang.Object r7 = r12.get(r6)
            i1.x r7 = (p173i1.x) r7
            r7.a()
            int r6 = r6 + 1
            goto Lad
        Lbb:
            i1.p r5 = p173i1.EnumC5059p.Final
            if (r11 != r5) goto Lcc
            if (r2 != 0) goto Lcc
            i1.o r2 = r9.f59429c
            boolean r2 = r10.equals(r2)
            if (r2 != 0) goto Lcc
            r9.C(r10, r3)
        Lcc:
            i1.p r2 = p173i1.EnumC5059p.Final
            if (r11 != r2) goto L12a
            int r11 = r13.size()
            r2 = r1
        Ld5:
            if (r2 >= r11) goto Le7
            java.lang.Object r3 = r12.get(r2)
            i1.x r3 = (p173i1.x) r3
            boolean r3 = Oc.c.g(r3)
            if (r3 != 0) goto Le4
            goto Lf0
        Le4:
            int r2 = r2 + 1
            goto Ld5
        Le7:
            i1.F$a r11 = i1.F.a.Unknown
            r9.f59428b = r11
            r4.f59426c = r1
            r11 = 0
            r9.f59429c = r11
        Lf0:
            i1.o r11 = r9.f59429c
            boolean r11 = r10.equals(r11)
            if (r11 == 0) goto L12a
            if (r0 == 0) goto L12a
            int r11 = r13.size()
            r0 = r1
        Lff:
            if (r0 >= r11) goto L118
            java.lang.Object r2 = r12.get(r0)
            i1.x r2 = (p173i1.x) r2
            boolean r2 = r2.b()
            if (r2 == 0) goto L115
            boolean r11 = r4.f59426c
            if (r11 != 0) goto L118
            r9.F(r10)
            return
        L115:
            int r0 = r0 + 1
            goto Lff
        L118:
            int r9 = r13.size()
        L11c:
            if (r1 >= r9) goto L12a
            java.lang.Object r10 = r12.get(r1)
            i1.x r10 = (p173i1.x) r10
            r10.a()
            int r1 = r1 + 1
            goto L11c
        L12a:
            return
    }

    @Override // p291o1.B0
    public final java.lang.Object q(O1.c r2, java.lang.Object r3) {
            r1 = this;
            O0.i$b r1 = r1.f66691L
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier"
            kotlin.jvm.internal.l.e(r1, r0)
            m1.v0 r1 = (p252m1.InterfaceC5475v0) r1
            java.lang.Object r1 = r1.q(r2, r3)
            return r1
    }

    public final void r2(boolean r5) {
            r4 = this;
            boolean r0 = r4.f14366H
            if (r0 != 0) goto L9
            java.lang.String r0 = "initializeModifier called on unattached node"
            p234l1.a.b(r0)
        L9:
            O0.i$b r0 = r4.f66691L
            int r1 = r4.f14369c
            r1 = r1 & 32
            if (r1 == 0) goto L7e
            boolean r1 = r0 instanceof p271n1.d
            if (r1 == 0) goto L23
            o1.c$a r1 = new o1.c$a
            r1.<init>(r4)
            o1.q0 r2 = p291o1.C5571k.h(r4)
            androidx.compose.ui.platform.a r2 = (androidx.compose.ui.platform.a) r2
            r2.I(r1)
        L23:
            boolean r1 = r0 instanceof p271n1.g
            if (r1 == 0) goto L7e
            r1 = r0
            n1.g r1 = (p271n1.g) r1
            n1.a r2 = r4.f66693Q
            if (r2 == 0) goto L54
            n1.h r3 = r1.getKey()
            boolean r3 = r2.H0(r3)
            if (r3 == 0) goto L54
            r2.f65658b = r1
            o1.q0 r2 = p291o1.C5571k.h(r4)
            n1.e r2 = r2.getModifierLocalManager()
            n1.h r1 = r1.getKey()
            B0.c<o1.c> r3 = r2.f65662b
            r3.e(r4)
            B0.c<n1.c<?>> r3 = r2.f65663c
            r3.e(r1)
            r2.a()
            goto L7e
        L54:
            n1.a r2 = new n1.a
            r3 = 22
            r2.<init>(r3)
            r2.f65658b = r1
            r4.f66693Q = r2
            boolean r2 = p291o1.C5559e.a(r4)
            if (r2 == 0) goto L7e
            o1.q0 r2 = p291o1.C5571k.h(r4)
            n1.e r2 = r2.getModifierLocalManager()
            n1.h r1 = r1.getKey()
            B0.c<o1.c> r3 = r2.f65662b
            r3.e(r4)
            B0.c<n1.c<?>> r3 = r2.f65663c
            r3.e(r1)
            r2.a()
        L7e:
            int r1 = r4.f14369c
            r1 = r1 & 4
            r2 = 2
            if (r1 == 0) goto L95
            boolean r1 = r0 instanceof S0.j
            if (r1 == 0) goto L8c
            r1 = 1
            r4.f66692M = r1
        L8c:
            if (r5 != 0) goto L95
            o1.d0 r1 = p291o1.C5571k.e(r4, r2)
            r1.C1()
        L95:
            int r1 = r4.f14369c
            r1 = r1 & r2
            if (r1 == 0) goto Lc2
            boolean r1 = p291o1.C5559e.a(r4)
            if (r1 == 0) goto Lb2
            o1.d0 r1 = r4.f14374h
            kotlin.jvm.internal.l.d(r1)
            r3 = r1
            o1.C r3 = (p291o1.C) r3
            r3.k2(r4)
            o1.p0 r1 = r1.f66733q0
            if (r1 == 0) goto Lb2
            r1.invalidate()
        Lb2:
            if (r5 != 0) goto Lc2
            o1.d0 r5 = p291o1.C5571k.e(r4, r2)
            r5.C1()
            o1.E r5 = p291o1.C5571k.g(r4)
            r5.P()
        Lc2:
            boolean r5 = r0 instanceof p252m1.D0
            if (r5 == 0) goto Ld0
            r5 = r0
            m1.D0 r5 = (p252m1.D0) r5
            o1.E r1 = p291o1.C5571k.g(r4)
            r5.c0(r1)
        Ld0:
            int r5 = r4.f14369c
            r5 = r5 & 128(0x80, float:1.8E-43)
            if (r5 == 0) goto Le7
            boolean r5 = r0 instanceof p252m1.InterfaceC5466q0
            if (r5 == 0) goto Le7
            boolean r5 = p291o1.C5559e.a(r4)
            if (r5 == 0) goto Le7
            o1.E r5 = p291o1.C5571k.g(r4)
            r5.P()
        Le7:
            int r5 = r4.f14369c
            r1 = 4194304(0x400000, float:5.877472E-39)
            r5 = r5 & r1
            if (r5 == 0) goto L110
            boolean r5 = r0 instanceof p252m1.InterfaceC5464p0
            if (r5 == 0) goto L110
            r5 = 0
            r4.f66695U = r5
            boolean r1 = p291o1.C5559e.a(r4)
            if (r1 == 0) goto L110
            o1.q0 r1 = p291o1.C5571k.h(r4)
            o1.c$b r2 = new o1.c$b
            r2.<init>(r4)
            androidx.compose.ui.platform.a r1 = (androidx.compose.ui.platform.a) r1
            o1.S r3 = r1.f30082y0
            B0.c<o1.q0$a> r3 = r3.f66613f
            r3.e(r2)
            r1.L(r5)
        L110:
            int r5 = r4.f14369c
            r5 = r5 & 256(0x100, float:3.59E-43)
            if (r5 == 0) goto L127
            boolean r5 = r0 instanceof p252m1.InterfaceC5458m0
            if (r5 == 0) goto L127
            boolean r5 = p291o1.C5559e.a(r4)
            if (r5 == 0) goto L127
            o1.E r5 = p291o1.C5571k.g(r4)
            r5.P()
        L127:
            boolean r5 = r0 instanceof T0.C
            if (r5 == 0) goto L137
            r5 = r0
            T0.C r5 = (T0.C) r5
            T0.A r5 = r5.W()
            B0.c<T0.E> r5 = r5.f20681a
            r5.e(r4)
        L137:
            int r5 = r4.f14369c
            r5 = r5 & 16
            if (r5 == 0) goto L14b
            boolean r5 = r0 instanceof p173i1.C
            if (r5 == 0) goto L14b
            i1.C r0 = (p173i1.C) r0
            i1.F$b r5 = r0.p1()
            o1.d0 r0 = r4.f14374h
            r5.f6668a = r0
        L14b:
            int r5 = r4.f14369c
            r5 = r5 & 8
            if (r5 == 0) goto L15a
            o1.q0 r4 = p291o1.C5571k.h(r4)
            androidx.compose.ui.platform.a r4 = (androidx.compose.ui.platform.a) r4
            r4.F()
        L15a:
            return
    }

    @Override // p291o1.B
    public final int s(p291o1.L r2, p252m1.InterfaceC5472u r3, int r4) {
            r1 = this;
            O0.i$b r1 = r1.f66691L
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"
            kotlin.jvm.internal.l.e(r1, r0)
            m1.M r1 = (p252m1.M) r1
            int r1 = r1.s(r2, r3, r4)
            return r1
    }

    public final void s2() {
            r5 = this;
            boolean r0 = r5.f14366H
            if (r0 != 0) goto L9
            java.lang.String r0 = "unInitializeModifier called on unattached node"
            p234l1.a.b(r0)
        L9:
            O0.i$b r0 = r5.f66691L
            int r1 = r5.f14369c
            r1 = r1 & 32
            if (r1 == 0) goto L41
            boolean r1 = r0 instanceof p271n1.g
            if (r1 == 0) goto L35
            o1.q0 r1 = p291o1.C5571k.h(r5)
            n1.e r1 = r1.getModifierLocalManager()
            r2 = r0
            n1.g r2 = (p271n1.g) r2
            n1.h r2 = r2.getKey()
            B0.c<o1.E> r3 = r1.f65664d
            o1.E r4 = p291o1.C5571k.g(r5)
            r3.e(r4)
            B0.c<n1.c<?>> r3 = r1.f65665e
            r3.e(r2)
            r1.a()
        L35:
            boolean r1 = r0 instanceof p271n1.d
            if (r1 == 0) goto L41
            r1 = r0
            n1.d r1 = (p271n1.d) r1
            o1.e$b r2 = p291o1.C5559e.f66749a
            r1.s1()
        L41:
            int r1 = r5.f14369c
            r1 = r1 & 8
            if (r1 == 0) goto L50
            o1.q0 r1 = p291o1.C5571k.h(r5)
            androidx.compose.ui.platform.a r1 = (androidx.compose.ui.platform.a) r1
            r1.F()
        L50:
            boolean r1 = r0 instanceof T0.C
            if (r1 == 0) goto L5f
            T0.C r0 = (T0.C) r0
            T0.A r0 = r0.W()
            B0.c<T0.E> r0 = r0.f20681a
            r0.s(r5)
        L5f:
            return
    }

    public final void t2() {
            r3 = this;
            boolean r0 = r3.f14366H
            if (r0 == 0) goto L1d
            java.util.HashSet<n1.c<?>> r0 = r3.f66694T
            r0.clear()
            o1.q0 r0 = p291o1.C5571k.h(r3)
            o1.A0 r0 = r0.getSnapshotObserver()
            o1.e$c r1 = p291o1.C5559e.f66750b
            o1.c$c r2 = new o1.c$c
            r2.<init>(r3)
            M0.t r0 = r0.f66444a
            r0.c(r3, r1, r2)
        L1d:
            return
    }

    public final java.lang.String toString() {
            r0 = this;
            O0.i$b r0 = r0.f66691L
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // T0.z
    public final void x1(T0.v r1) {
            r0 = this;
            O0.i$b r0 = r0.f66691L
            boolean r1 = r0 instanceof T0.InterfaceC2348p
            if (r1 != 0) goto Lb
            java.lang.String r1 = "applyFocusProperties called on wrong node"
            p234l1.a.b(r1)
        Lb:
            T0.p r0 = (T0.InterfaceC2348p) r0
            r0.a2()
            return
    }
}
