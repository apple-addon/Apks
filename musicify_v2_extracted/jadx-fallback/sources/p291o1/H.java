package p291o1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H implements X0.e, X0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X0.a f66522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p291o1.r f66523b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<X0.e, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p291o1.H f66524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p291o1.r f66525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<X0.e, kotlin.Unit> f66526c;

        public a(p291o1.H r1, p291o1.r r2, p308oi.l<? super X0.e, kotlin.Unit> r3) {
                r0 = this;
                r0.f66524a = r1
                r0.f66525b = r2
                r0.f66526c = r3
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(X0.e r17) {
                r16 = this;
                r0 = r16
                r1 = r17
                X0.e r1 = (X0.e) r1
                o1.H r2 = r0.f66524a
                o1.r r3 = r2.f66523b
                X0.a r4 = r2.f66522a
                o1.r r5 = r0.f66525b
                r2.f66523b = r5
                X0.a$b r5 = r1.E1()     // Catch: java.lang.Throwable -> La1
                O1.c r5 = r5.b()     // Catch: java.lang.Throwable -> La1
                X0.a$b r6 = r1.E1()     // Catch: java.lang.Throwable -> La1
                O1.n r6 = r6.c()     // Catch: java.lang.Throwable -> La1
                X0.a$b r7 = r1.E1()     // Catch: java.lang.Throwable -> La1
                V0.x r7 = r7.a()     // Catch: java.lang.Throwable -> La1
                X0.a$b r8 = r1.E1()     // Catch: java.lang.Throwable -> La1
                long r8 = r8.d()     // Catch: java.lang.Throwable -> La1
                X0.a$b r1 = r1.E1()     // Catch: java.lang.Throwable -> La1
                Y0.e r1 = r1.f25375b     // Catch: java.lang.Throwable -> La1
                oi.l<X0.e, kotlin.Unit> r0 = r0.f66526c     // Catch: java.lang.Throwable -> La1
                X0.a$b r10 = r4.f25367b     // Catch: java.lang.Throwable -> La1
                O1.c r10 = r10.b()     // Catch: java.lang.Throwable -> La1
                X0.a$b r11 = r4.f25367b     // Catch: java.lang.Throwable -> La1
                O1.n r11 = r11.c()     // Catch: java.lang.Throwable -> La1
                X0.a$b r12 = r4.f25367b     // Catch: java.lang.Throwable -> La1
                V0.x r12 = r12.a()     // Catch: java.lang.Throwable -> La1
                X0.a$b r13 = r4.f25367b     // Catch: java.lang.Throwable -> La1
                long r13 = r13.d()     // Catch: java.lang.Throwable -> La1
                X0.a$b r15 = r4.f25367b     // Catch: java.lang.Throwable -> La1
                r17 = r3
                Y0.e r3 = r15.f25375b     // Catch: java.lang.Throwable -> L84
                r15.f(r5)     // Catch: java.lang.Throwable -> L84
                r15.g(r6)     // Catch: java.lang.Throwable -> L84
                r15.e(r7)     // Catch: java.lang.Throwable -> L84
                r15.h(r8)     // Catch: java.lang.Throwable -> L84
                r15.f25375b = r1     // Catch: java.lang.Throwable -> L84
                r7.save()     // Catch: java.lang.Throwable -> L84
                r0.invoke(r2)     // Catch: java.lang.Throwable -> L88
                r7.g()     // Catch: java.lang.Throwable -> L84
                X0.a$b r0 = r4.f25367b     // Catch: java.lang.Throwable -> L84
                r0.f(r10)     // Catch: java.lang.Throwable -> L84
                r0.g(r11)     // Catch: java.lang.Throwable -> L84
                r0.e(r12)     // Catch: java.lang.Throwable -> L84
                r0.h(r13)     // Catch: java.lang.Throwable -> L84
                r0.f25375b = r3     // Catch: java.lang.Throwable -> L84
                r1 = r17
                r2.f66523b = r1
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L84:
                r0 = move-exception
                r1 = r17
                goto La3
            L88:
                r0 = move-exception
                r1 = r17
                r7.g()     // Catch: java.lang.Throwable -> L9f
                X0.a$b r4 = r4.f25367b     // Catch: java.lang.Throwable -> L9f
                r4.f(r10)     // Catch: java.lang.Throwable -> L9f
                r4.g(r11)     // Catch: java.lang.Throwable -> L9f
                r4.e(r12)     // Catch: java.lang.Throwable -> L9f
                r4.h(r13)     // Catch: java.lang.Throwable -> L9f
                r4.f25375b = r3     // Catch: java.lang.Throwable -> L9f
                throw r0     // Catch: java.lang.Throwable -> L9f
            L9f:
                r0 = move-exception
                goto La3
            La1:
                r0 = move-exception
                r1 = r3
            La3:
                r2.f66523b = r1
                throw r0
        }
    }

    public H() {
            r1 = this;
            X0.a r0 = new X0.a
            r0.<init>()
            r1.<init>()
            r1.f66522a = r0
            return
    }

    @Override // O1.c
    public final float A1(float r1) {
            r0 = this;
            X0.a r0 = r0.f66522a
            float r0 = r0.getDensity()
            float r0 = r0 * r1
            return r0
    }

    @Override // O1.c
    public final long B(float r1) {
            r0 = this;
            X0.a r0 = r0.f66522a
            long r0 = r0.B(r1)
            return r0
    }

    @Override // O1.c
    public final long C(long r1) {
            r0 = this;
            X0.a r0 = r0.f66522a
            long r0 = r0.C(r1)
            return r0
    }

    @Override // X0.e
    public final void D(V0.AbstractC2555v r1, long r2, long r4, long r6, float r8, X0.f r9, V0.C2559z r10, int r11) {
            r0 = this;
            X0.a r0 = r0.f66522a
            r0.D(r1, r2, r4, r6, r8, r9, r10, r11)
            return
    }

    @Override // X0.e
    public final void D0(V0.AbstractC2555v r1, long r2, long r4, X0.f r6) {
            r0 = this;
            X0.a r0 = r0.f66522a
            r0.D0(r1, r2, r4, r6)
            return
    }

    @Override // X0.e
    public final void E0(V0.j0 r1, long r2, long r4, X0.f r6) {
            r0 = this;
            X0.a r0 = r0.f66522a
            r0.E0(r1, r2, r4, r6)
            return
    }

    @Override // X0.e
    public final X0.a.b E1() {
            r0 = this;
            X0.a r0 = r0.f66522a
            X0.a$b r0 = r0.f25367b
            return r0
    }

    @Override // O1.c
    public final float H0(long r1) {
            r0 = this;
            X0.a r0 = r0.f66522a
            float r0 = r0.H0(r1)
            return r0
    }

    @Override // O1.c
    public final float K(long r1) {
            r0 = this;
            X0.a r0 = r0.f66522a
            float r0 = r0.K(r1)
            return r0
    }

    @Override // X0.e
    public final void M(long r1, long r3, long r5, float r7, int r8) {
            r0 = this;
            X0.a r0 = r0.f66522a
            r0.M(r1, r3, r5, r7, r8)
            return
    }

    @Override // X0.e
    public final void P0(V0.AbstractC2555v r1, long r2, long r4, float r6, X0.f r7, V0.C2559z r8, int r9) {
            r0 = this;
            X0.a r0 = r0.f66522a
            r0.P0(r1, r2, r4, r6, r7, r8, r9)
            return
    }

    @Override // X0.e
    public final void R(V0.X r1, long r2, float r4, X0.f r5) {
            r0 = this;
            X0.a r0 = r0.f66522a
            r0.R(r1, r2, r4, r5)
            return
    }

    @Override // O1.c
    public final long U(float r1) {
            r0 = this;
            X0.a r0 = r0.f66522a
            long r0 = r0.U(r1)
            return r0
    }

    @Override // O1.c
    public final long U1(long r1) {
            r0 = this;
            X0.a r0 = r0.f66522a
            long r0 = r0.U1(r1)
            return r0
    }

    @Override // X0.e
    public final void V1(V0.O r1, long r2, long r4, long r6, long r8, float r10, X0.f r11, V0.C2559z r12, int r13, int r14) {
            r0 = this;
            X0.a r0 = r0.f66522a
            r0.V1(r1, r2, r4, r6, r8, r10, r11, r12, r13, r14)
            return
    }

    @Override // X0.c
    public final void Z1() {
            r11 = this;
            X0.a r0 = r11.f66522a
            X0.a$b r1 = r0.f25367b
            V0.x r3 = r1.a()
            o1.r r11 = r11.f66523b
            if (r11 == 0) goto Lb3
            O0.i$c r1 = r11.g()
            O0.i$c r1 = r1.f14372f
            r9 = 4
            r10 = 0
            if (r1 != 0) goto L17
            goto L2e
        L17:
            int r2 = r1.f14370d
            r2 = r2 & r9
            if (r2 != 0) goto L1d
            goto L2e
        L1d:
            if (r1 == 0) goto L2e
            int r2 = r1.f14369c
            r4 = r2 & 2
            if (r4 == 0) goto L26
            goto L2e
        L26:
            r2 = r2 & 4
            if (r2 == 0) goto L2b
            goto L2f
        L2b:
            O0.i$c r1 = r1.f14372f
            goto L1d
        L2e:
            r1 = r10
        L2f:
            if (r1 == 0) goto L98
            r11 = r10
        L32:
            if (r1 == 0) goto L97
            boolean r2 = r1 instanceof p291o1.r
            if (r2 == 0) goto L5a
            r7 = r1
            o1.r r7 = (p291o1.r) r7
            X0.a$b r1 = r0.f25367b
            Y0.e r8 = r1.f25375b
            o1.d0 r6 = p291o1.C5571k.e(r7, r9)
            long r1 = r6.f65021c
            long r4 = O1.m.c(r1)
            o1.E r1 = r6.f66708M
            r1.getClass()
            o1.q0 r1 = p291o1.I.a(r1)
            o1.H r2 = r1.getSharedDrawScope()
            r2.b(r3, r4, r6, r7, r8)
            goto L92
        L5a:
            int r2 = r1.f14369c
            r2 = r2 & r9
            if (r2 == 0) goto L92
            boolean r2 = r1 instanceof p291o1.AbstractC5575m
            if (r2 == 0) goto L92
            r2 = r1
            o1.m r2 = (p291o1.AbstractC5575m) r2
            O0.i$c r2 = r2.f66782M
            r4 = 0
            r5 = r4
        L6a:
            r6 = 1
            if (r2 == 0) goto L8f
            int r7 = r2.f14369c
            r7 = r7 & r9
            if (r7 == 0) goto L8c
            int r5 = r5 + 1
            if (r5 != r6) goto L78
            r1 = r2
            goto L8c
        L78:
            if (r11 != 0) goto L83
            B0.c r11 = new B0.c
            r6 = 16
            O0.i$c[] r6 = new O0.i.c[r6]
            r11.<init>(r4, r6)
        L83:
            if (r1 == 0) goto L89
            r11.e(r1)
            r1 = r10
        L89:
            r11.e(r2)
        L8c:
            O0.i$c r2 = r2.f14372f
            goto L6a
        L8f:
            if (r5 != r6) goto L92
            goto L32
        L92:
            O0.i$c r1 = p291o1.C5571k.b(r11)
            goto L32
        L97:
            return
        L98:
            o1.d0 r1 = p291o1.C5571k.e(r11, r9)
            O0.i$c r2 = r1.n1()
            O0.i$c r11 = r11.g()
            if (r2 != r11) goto Lab
            o1.d0 r1 = r1.f66711U
            kotlin.jvm.internal.l.d(r1)
        Lab:
            X0.a$b r11 = r0.f25367b
            Y0.e r11 = r11.f25375b
            r1.Q1(r3, r11)
            return
        Lb3:
            java.lang.String r11 = "Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer."
            ai.h r11 = J3.C1336f.a(r11)
            throw r11
    }

    @Override // X0.e
    public final void a0(long r1, long r3, long r5, long r7, X0.f r9, V0.C2559z r10) {
            r0 = this;
            X0.a r0 = r0.f66522a
            r0.a0(r1, r3, r5, r7, r9, r10)
            return
    }

    public final void b(V0.InterfaceC2557x r10, long r11, p291o1.AbstractC5558d0 r13, p291o1.r r14, Y0.e r15) {
            r9 = this;
            o1.r r0 = r9.f66523b
            r9.f66523b = r14
            o1.E r1 = r13.f66708M
            O1.n r1 = r1.f66483c0
            X0.a r2 = r9.f66522a
            X0.a$b r3 = r2.f25367b
            O1.c r3 = r3.b()
            X0.a$b r2 = r2.f25367b
            O1.n r4 = r2.c()
            V0.x r5 = r2.a()
            long r6 = r2.d()
            Y0.e r8 = r2.f25375b
            r2.f(r13)
            r2.g(r1)
            r2.e(r10)
            r2.h(r11)
            r2.f25375b = r15
            r10.save()
            r14.i(r9)     // Catch: java.lang.Throwable -> L48
            r10.g()
            r2.f(r3)
            r2.g(r4)
            r2.e(r5)
            r2.h(r6)
            r2.f25375b = r8
            r9.f66523b = r0
            return
        L48:
            r9 = move-exception
            r10.g()
            r2.f(r3)
            r2.g(r4)
            r2.e(r5)
            r2.h(r6)
            r2.f25375b = r8
            throw r9
    }

    @Override // X0.e
    public final void b0(V0.O r1, long r2, float r4, X0.f r5, V0.C2559z r6, int r7) {
            r0 = this;
            X0.a r0 = r0.f66522a
            r0.b0(r1, r2, r4, r5, r6, r7)
            return
    }

    @Override // X0.e
    public final void b2(V0.X r1, V0.AbstractC2555v r2, float r3, X0.f r4, V0.C2559z r5, int r6) {
            r0 = this;
            X0.a r0 = r0.f66522a
            r0.b2(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // X0.e
    public final long c() {
            r2 = this;
            X0.a r2 = r2.f66522a
            long r0 = r2.c()
            return r0
    }

    @Override // X0.e
    public final void c2(long r1, float r3, long r4, X0.f r6, V0.C2559z r7, int r8) {
            r0 = this;
            X0.a r0 = r0.f66522a
            r0.c2(r1, r3, r4, r6, r7, r8)
            return
    }

    @Override // X0.e
    public final void d0(long r1, float r3, float r4, boolean r5, long r6, long r8, float r10, X0.f r11, V0.C2559z r12, int r13) {
            r0 = this;
            X0.a r0 = r0.f66522a
            r0.d0(r1, r3, r4, r5, r6, r8, r10, r11, r12, r13)
            return
    }

    @Override // O1.c
    public final float getDensity() {
            r0 = this;
            X0.a r0 = r0.f66522a
            float r0 = r0.getDensity()
            return r0
    }

    @Override // X0.e
    public final O1.n getLayoutDirection() {
            r0 = this;
            X0.a r0 = r0.f66522a
            X0.a$a r0 = r0.f25366a
            O1.n r0 = r0.f25371b
            return r0
    }

    @Override // X0.e
    public final void h0(V0.AbstractC2555v r1, float r2, long r3, X0.f r5, int r6) {
            r0 = this;
            X0.a r0 = r0.f66522a
            r0.h0(r1, r2, r3, r5, r6)
            return
    }

    @Override // X0.e
    public final void h1(long r8, Y0.e r10, p308oi.l r11) {
            r7 = this;
            o1.r r0 = r7.f66523b
            O1.n r3 = r7.getLayoutDirection()
            o1.H$a r6 = new o1.H$a
            r6.<init>(r7, r0, r11)
            r2 = r7
            r4 = r8
            r1 = r10
            r1.g(r2, r3, r4, r6)
            return
    }

    @Override // X0.e
    public final void i0(long r1, long r3, long r5, float r7, X0.f r8, int r9) {
            r0 = this;
            X0.a r0 = r0.f66522a
            r0.i0(r1, r3, r5, r7, r8, r9)
            return
    }

    @Override // X0.e
    public final void j0(V0.i0 r1, long r2, long r4, float r6, float r7) {
            r0 = this;
            X0.a r0 = r0.f66522a
            r0.j0(r1, r2, r4, r6, r7)
            return
    }

    @Override // O1.c
    public final float q1(int r1) {
            r0 = this;
            X0.a r0 = r0.f66522a
            float r0 = r0.q1(r1)
            return r0
    }

    @Override // O1.c
    public final float r1(float r1) {
            r0 = this;
            X0.a r0 = r0.f66522a
            float r0 = r0.getDensity()
            float r1 = r1 / r0
            return r1
    }

    @Override // X0.e
    public final long t() {
            r2 = this;
            X0.a r2 = r2.f66522a
            long r0 = r2.t()
            return r0
    }

    @Override // O1.c
    public final int x0(float r1) {
            r0 = this;
            X0.a r0 = r0.f66522a
            int r0 = r0.x0(r1)
            return r0
    }

    @Override // O1.c
    public final float y1() {
            r0 = this;
            X0.a r0 = r0.f66522a
            float r0 = r0.y1()
            return r0
    }
}
