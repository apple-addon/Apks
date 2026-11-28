package X0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface e extends O1.c {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<X0.e, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ X0.e f25379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<X0.e, kotlin.Unit> f25380b;

        public a(X0.e r1, p308oi.l<? super X0.e, kotlin.Unit> r2) {
                r0 = this;
                r0.f25379a = r1
                r0.f25380b = r2
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(X0.e r14) {
                r13 = this;
                X0.e r14 = (X0.e) r14
                X0.a$b r0 = r14.E1()
                O1.c r0 = r0.b()
                X0.a$b r1 = r14.E1()
                O1.n r1 = r1.c()
                X0.a$b r2 = r14.E1()
                V0.x r2 = r2.a()
                X0.a$b r3 = r14.E1()
                long r3 = r3.d()
                X0.a$b r14 = r14.E1()
                Y0.e r14 = r14.f25375b
                oi.l<X0.e, kotlin.Unit> r5 = r13.f25380b
                X0.e r13 = r13.f25379a
                X0.a$b r6 = r13.E1()
                O1.c r6 = r6.b()
                X0.a$b r7 = r13.E1()
                O1.n r7 = r7.c()
                X0.a$b r8 = r13.E1()
                V0.x r8 = r8.a()
                X0.a$b r9 = r13.E1()
                long r9 = r9.d()
                X0.a$b r11 = r13.E1()
                Y0.e r11 = r11.f25375b
                X0.a$b r12 = r13.E1()
                r12.f(r0)
                r12.g(r1)
                r12.e(r2)
                r12.h(r3)
                r12.f25375b = r14
                r2.save()
                r5.invoke(r13)     // Catch: java.lang.Throwable -> L82
                r2.g()
                X0.a$b r13 = r13.E1()
                r13.f(r6)
                r13.g(r7)
                r13.e(r8)
                r13.h(r9)
                r13.f25375b = r11
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
            L82:
                r14 = move-exception
                r2.g()
                X0.a$b r13 = r13.E1()
                r13.f(r6)
                r13.g(r7)
                r13.e(r8)
                r13.h(r9)
                r13.f25375b = r11
                throw r14
        }
    }

    static /* synthetic */ void A(X0.e r7, V0.X r8, V0.AbstractC2555v r9, float r10, X0.f r11, V0.C2559z r12, int r13, int r14) {
            r0 = r14 & 4
            if (r0 == 0) goto L6
            r10 = 1065353216(0x3f800000, float:1.0)
        L6:
            r3 = r10
            r10 = r14 & 8
            if (r10 == 0) goto Ld
            X0.i r11 = X0.i.f25382a
        Ld:
            r4 = r11
            r10 = r14 & 16
            if (r10 == 0) goto L13
            r12 = 0
        L13:
            r5 = r12
            r10 = r14 & 32
            if (r10 == 0) goto L19
            r13 = 3
        L19:
            r0 = r7
            r1 = r8
            r2 = r9
            r6 = r13
            r0.b2(r1, r2, r3, r4, r5, r6)
            return
    }

    static /* synthetic */ void J1(X0.e r10, V0.AbstractC2555v r11, long r12, long r14, float r16, X0.f r17, V0.C2559z r18, int r19, int r20) {
            r0 = r20 & 2
            if (r0 == 0) goto L6
            r12 = 0
        L6:
            r2 = r12
            r12 = r20 & 4
            if (r12 == 0) goto L15
            long r12 = r10.c()
            long r12 = v1(r12, r2)
            r4 = r12
            goto L16
        L15:
            r4 = r14
        L16:
            r12 = r20 & 8
            if (r12 == 0) goto L1e
            r12 = 1065353216(0x3f800000, float:1.0)
            r6 = r12
            goto L20
        L1e:
            r6 = r16
        L20:
            r12 = r20 & 16
            if (r12 == 0) goto L28
            X0.i r12 = X0.i.f25382a
            r7 = r12
            goto L2a
        L28:
            r7 = r17
        L2a:
            r12 = r20 & 32
            if (r12 == 0) goto L31
            r12 = 0
            r8 = r12
            goto L33
        L31:
            r8 = r18
        L33:
            r12 = r20 & 64
            if (r12 == 0) goto L3c
            r12 = 3
            r9 = r12
        L39:
            r0 = r10
            r1 = r11
            goto L3f
        L3c:
            r9 = r19
            goto L39
        L3f:
            r0.P0(r1, r2, r4, r6, r7, r8, r9)
            return
    }

    static /* synthetic */ void M1(X0.e r7, V0.AbstractC2555v r8, float r9, long r10, X0.i r12, int r13, int r14) {
            r0 = r14 & 2
            if (r0 == 0) goto Lf
            long r0 = r7.c()
            float r9 = U0.f.c(r0)
            r0 = 1073741824(0x40000000, float:2.0)
            float r9 = r9 / r0
        Lf:
            r2 = r9
            r9 = r14 & 4
            if (r9 == 0) goto L18
            long r10 = r7.t()
        L18:
            r3 = r10
            r9 = r14 & 16
            if (r9 == 0) goto L1f
            X0.i r12 = X0.i.f25382a
        L1f:
            r5 = r12
            r9 = r14 & 64
            if (r9 == 0) goto L25
            r13 = 3
        L25:
            r0 = r7
            r1 = r8
            r6 = r13
            r0.h0(r1, r2, r3, r5, r6)
            return
    }

    static /* synthetic */ void O1(X0.e r15, V0.AbstractC2555v r16, long r17, long r19, long r21, float r23, X0.f r24, V0.C2559z r25, int r26, int r27) {
            r0 = r27
            r1 = r0 & 2
            if (r1 == 0) goto La
            r1 = 0
            r5 = r1
            goto Lc
        La:
            r5 = r17
        Lc:
            r1 = r0 & 4
            if (r1 == 0) goto L1a
            long r1 = r15.c()
            long r1 = v1(r1, r5)
            r7 = r1
            goto L1c
        L1a:
            r7 = r19
        L1c:
            r1 = r0 & 16
            if (r1 == 0) goto L24
            r1 = 1065353216(0x3f800000, float:1.0)
            r11 = r1
            goto L26
        L24:
            r11 = r23
        L26:
            r1 = r0 & 32
            if (r1 == 0) goto L2e
            X0.i r1 = X0.i.f25382a
            r12 = r1
            goto L30
        L2e:
            r12 = r24
        L30:
            r1 = r0 & 64
            if (r1 == 0) goto L37
            r1 = 0
            r13 = r1
            goto L39
        L37:
            r13 = r25
        L39:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L45
            r0 = 3
            r14 = r0
        L3f:
            r3 = r15
            r4 = r16
            r9 = r21
            goto L48
        L45:
            r14 = r26
            goto L3f
        L48:
            r3.D(r4, r5, r7, r9, r11, r12, r13, r14)
            return
    }

    static /* synthetic */ void T0(X0.e r10, long r11, long r13, long r15, float r17, int r18, int r19) {
            r0 = r19 & 16
            if (r0 == 0) goto Ld
            r0 = 0
            r9 = r0
        L6:
            r1 = r10
            r2 = r11
            r4 = r13
            r6 = r15
            r8 = r17
            goto L10
        Ld:
            r9 = r18
            goto L6
        L10:
            r1.M(r2, r4, r6, r8, r9)
            return
    }

    static /* synthetic */ void U0(X0.e r8, V0.O r9, long r10, float r12, V0.C2559z r13, int r14, int r15) {
            r0 = r15 & 2
            if (r0 == 0) goto L6
            r10 = 0
        L6:
            r2 = r10
            r10 = r15 & 4
            if (r10 == 0) goto Ld
            r12 = 1065353216(0x3f800000, float:1.0)
        Ld:
            r4 = r12
            X0.i r5 = X0.i.f25382a
            r10 = r15 & 16
            if (r10 == 0) goto L15
            r13 = 0
        L15:
            r6 = r13
            r10 = r15 & 32
            if (r10 == 0) goto L1b
            r14 = 3
        L1b:
            r0 = r8
            r1 = r9
            r7 = r14
            r0.b0(r1, r2, r4, r5, r6, r7)
            return
    }

    static void b1(X0.e r19, V0.O r20, long r21, long r23, long r25, long r27, float r29, X0.f r30, V0.C2559z r31, int r32, int r33, int r34) {
            r0 = r34
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto La
            r6 = r2
            goto Lc
        La:
            r6 = r21
        Lc:
            r1 = r0 & 8
            if (r1 == 0) goto L12
            r10 = r2
            goto L14
        L12:
            r10 = r25
        L14:
            r1 = r0 & 16
            if (r1 == 0) goto L1b
            r12 = r23
            goto L1d
        L1b:
            r12 = r27
        L1d:
            r1 = r0 & 32
            if (r1 == 0) goto L25
            r1 = 1065353216(0x3f800000, float:1.0)
            r14 = r1
            goto L27
        L25:
            r14 = r29
        L27:
            r1 = r0 & 64
            if (r1 == 0) goto L2f
            X0.i r1 = X0.i.f25382a
            r15 = r1
            goto L31
        L2f:
            r15 = r30
        L31:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L39
            r1 = 3
            r17 = r1
            goto L3b
        L39:
            r17 = r32
        L3b:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L4b
            r0 = 1
            r18 = r0
        L42:
            r4 = r19
            r5 = r20
            r8 = r23
            r16 = r31
            goto L4e
        L4b:
            r18 = r33
            goto L42
        L4e:
            r4.V1(r5, r6, r8, r10, r12, r14, r15, r16, r17, r18)
            return
    }

    static /* synthetic */ void f0(X0.e r13, long r14, long r16, long r18, long r20, X0.f r22, V0.B r23, int r24) {
            r0 = r24 & 2
            if (r0 == 0) goto L8
            r0 = 0
            r5 = r0
            goto La
        L8:
            r5 = r16
        La:
            r0 = r24 & 4
            if (r0 == 0) goto L18
            long r0 = r13.c()
            long r0 = v1(r0, r5)
            r7 = r0
            goto L1a
        L18:
            r7 = r18
        L1a:
            r0 = r24 & 16
            if (r0 == 0) goto L22
            X0.i r0 = X0.i.f25382a
            r11 = r0
            goto L24
        L22:
            r11 = r22
        L24:
            r0 = r24 & 64
            if (r0 == 0) goto L2f
            r0 = 0
            r12 = r0
        L2a:
            r2 = r13
            r3 = r14
            r9 = r20
            goto L32
        L2f:
            r12 = r23
            goto L2a
        L32:
            r2.a0(r3, r5, r7, r9, r11, r12)
            return
    }

    static /* synthetic */ void g0(X0.e r6, V0.X r7, long r8, float r10, X0.f r11, int r12) {
            r0 = r12 & 4
            if (r0 == 0) goto L6
            r10 = 1065353216(0x3f800000, float:1.0)
        L6:
            r4 = r10
            r10 = r12 & 8
            if (r10 == 0) goto Ld
            X0.i r11 = X0.i.f25382a
        Ld:
            r0 = r6
            r1 = r7
            r2 = r8
            r5 = r11
            r0.R(r1, r2, r4, r5)
            return
    }

    static /* synthetic */ void k1(X0.e r9, long r10, float r12, long r13, X0.f r15, V0.B r16, int r17, int r18) {
            r0 = r18 & 2
            if (r0 == 0) goto Lf
            long r0 = r9.c()
            float r12 = U0.f.c(r0)
            r0 = 1073741824(0x40000000, float:2.0)
            float r12 = r12 / r0
        Lf:
            r3 = r12
            r12 = r18 & 4
            if (r12 == 0) goto L18
            long r13 = r9.t()
        L18:
            r4 = r13
            r12 = r18 & 16
            if (r12 == 0) goto L21
            X0.i r12 = X0.i.f25382a
            r6 = r12
            goto L22
        L21:
            r6 = r15
        L22:
            r12 = r18 & 32
            if (r12 == 0) goto L29
            r12 = 0
            r7 = r12
            goto L2b
        L29:
            r7 = r16
        L2b:
            r12 = r18 & 64
            if (r12 == 0) goto L34
            r12 = 3
            r8 = r12
        L31:
            r0 = r9
            r1 = r10
            goto L37
        L34:
            r8 = r17
            goto L31
        L37:
            r0.c2(r1, r3, r4, r6, r7, r8)
            return
    }

    static /* synthetic */ void t0(X0.c r2, Y0.e r3, p308oi.l r4) {
            long r0 = r2.c()
            long r0 = O1.m.b(r0)
            r2.h1(r0, r3, r4)
            return
    }

    static /* synthetic */ void u1(X0.e r12, long r13, long r15, long r17, float r19, int r20, int r21) {
            r0 = r21 & 2
            if (r0 == 0) goto L8
            r0 = 0
            r5 = r0
            goto L9
        L8:
            r5 = r15
        L9:
            r0 = r21 & 4
            if (r0 == 0) goto L17
            long r0 = r12.c()
            long r0 = v1(r0, r5)
            r7 = r0
            goto L19
        L17:
            r7 = r17
        L19:
            r0 = r21 & 8
            if (r0 == 0) goto L21
            r0 = 1065353216(0x3f800000, float:1.0)
            r9 = r0
            goto L23
        L21:
            r9 = r19
        L23:
            X0.i r10 = X0.i.f25382a
            r0 = r21 & 64
            if (r0 == 0) goto L2e
            r0 = 3
            r11 = r0
        L2b:
            r2 = r12
            r3 = r13
            goto L31
        L2e:
            r11 = r20
            goto L2b
        L31:
            r2.i0(r3, r5, r7, r9, r10, r11)
            return
    }

    static long v1(long r6, long r8) {
            r0 = 32
            long r1 = r6 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            long r2 = r8 >> r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r1 = r1 - r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r2
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            long r7 = r8 & r2
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            float r6 = r6 - r7
            int r7 = java.lang.Float.floatToRawIntBits(r1)
            long r7 = (long) r7
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r4 = (long) r6
            long r6 = r7 << r0
            long r8 = r4 & r2
            long r6 = r6 | r8
            return r6
    }

    static /* synthetic */ void w1(X0.e r17, long r18, float r20, float r21, boolean r22, long r23, long r25, float r27, X0.f r28, int r29, int r30) {
            r0 = r30
            r1 = r0 & 32
            if (r1 == 0) goto L12
            long r1 = r17.c()
            r9 = r23
            long r1 = v1(r1, r9)
            r11 = r1
            goto L16
        L12:
            r9 = r23
            r11 = r25
        L16:
            r1 = r0 & 64
            if (r1 == 0) goto L1e
            r1 = 1065353216(0x3f800000, float:1.0)
            r13 = r1
            goto L20
        L1e:
            r13 = r27
        L20:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L28
            X0.i r1 = X0.i.f25382a
            r14 = r1
            goto L2a
        L28:
            r14 = r28
        L2a:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L32
            r0 = 3
            r16 = r0
            goto L34
        L32:
            r16 = r29
        L34:
            r15 = 0
            r3 = r17
            r4 = r18
            r6 = r20
            r7 = r21
            r8 = r22
            r3.d0(r4, r6, r7, r8, r9, r11, r13, r14, r15, r16)
            return
    }

    void D(V0.AbstractC2555v r1, long r2, long r4, long r6, float r8, X0.f r9, V0.C2559z r10, int r11);

    void D0(V0.AbstractC2555v r1, long r2, long r4, X0.f r6);

    void E0(V0.j0 r1, long r2, long r4, X0.f r6);

    X0.a.b E1();

    void M(long r1, long r3, long r5, float r7, int r8);

    void P0(V0.AbstractC2555v r1, long r2, long r4, float r6, X0.f r7, V0.C2559z r8, int r9);

    void R(V0.X r1, long r2, float r4, X0.f r5);

    default void V1(V0.O r17, long r18, long r20, long r22, long r24, float r26, X0.f r27, V0.C2559z r28, int r29, int r30) {
            r16 = this;
            r15 = 512(0x200, float:7.17E-43)
            r14 = 0
            r0 = r16
            r1 = r17
            r2 = r18
            r4 = r20
            r6 = r22
            r8 = r24
            r10 = r26
            r11 = r27
            r12 = r28
            r13 = r29
            b1(r0, r1, r2, r4, r6, r8, r10, r11, r12, r13, r14, r15)
            return
    }

    void a0(long r1, long r3, long r5, long r7, X0.f r9, V0.C2559z r10);

    void b0(V0.O r1, long r2, float r4, X0.f r5, V0.C2559z r6, int r7);

    void b2(V0.X r1, V0.AbstractC2555v r2, float r3, X0.f r4, V0.C2559z r5, int r6);

    default long c() {
            r2 = this;
            X0.a$b r2 = r2.E1()
            long r0 = r2.d()
            return r0
    }

    void c2(long r1, float r3, long r4, X0.f r6, V0.C2559z r7, int r8);

    void d0(long r1, float r3, float r4, boolean r5, long r6, long r8, float r10, X0.f r11, V0.C2559z r12, int r13);

    O1.n getLayoutDirection();

    void h0(V0.AbstractC2555v r1, float r2, long r3, X0.f r5, int r6);

    default void h1(long r7, Y0.e r9, p308oi.l r10) {
            r6 = this;
            O1.n r2 = r6.getLayoutDirection()
            X0.e$a r5 = new X0.e$a
            r5.<init>(r6, r10)
            r1 = r6
            r3 = r7
            r0 = r9
            r0.g(r1, r2, r3, r5)
            return
    }

    void i0(long r1, long r3, long r5, float r7, X0.f r8, int r9);

    void j0(V0.i0 r1, long r2, long r4, float r6, float r7);

    default long t() {
            r2 = this;
            X0.a$b r2 = r2.E1()
            long r0 = r2.d()
            long r0 = J2.a.g(r0)
            return r0
    }
}
