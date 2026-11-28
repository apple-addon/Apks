package p332q1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: q1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0809a extends kotlin.jvm.internal.n implements p308oi.a<java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p332q1.a.C0809a f69350a = null;

        static {
                q1.a$a r0 = new q1.a$a
                r1 = 0
                r0.<init>(r1)
                p332q1.a.C0809a.f69350a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.Boolean invoke() {
                r0 = this;
                java.lang.Boolean r0 = java.lang.Boolean.FALSE
                return r0
        }
    }

    public static final boolean a(java.util.ArrayList r14) {
            int r0 = r14.size()
            r1 = 2
            r2 = 1
            if (r0 >= r1) goto La
            goto Le8
        La:
            int r0 = r14.size()
            r1 = 0
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r5 = 32
            if (r0 > r2) goto L1c
            bi.x r14 = p042bi.x.f36258a
            goto L91
        L1c:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Object r6 = r14.get(r1)
            int r7 = p042bi.o.s(r14)
            r8 = r1
        L2a:
            if (r8 >= r7) goto L90
            int r8 = r8 + 1
            java.lang.Object r9 = r14.get(r8)
            r10 = r9
            w1.y r10 = (p447w1.y) r10
            w1.y r6 = (p447w1.y) r6
            U0.d r11 = r6.g()
            long r11 = r11.d()
            long r11 = r11 >> r5
            int r11 = (int) r11
            float r11 = java.lang.Float.intBitsToFloat(r11)
            U0.d r12 = r10.g()
            long r12 = r12.d()
            long r12 = r12 >> r5
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            float r11 = r11 - r12
            float r11 = java.lang.Math.abs(r11)
            U0.d r6 = r6.g()
            long r12 = r6.d()
            long r12 = r12 & r3
            int r6 = (int) r12
            float r6 = java.lang.Float.intBitsToFloat(r6)
            U0.d r10 = r10.g()
            long r12 = r10.d()
            long r12 = r12 & r3
            int r10 = (int) r12
            float r10 = java.lang.Float.intBitsToFloat(r10)
            float r6 = r6 - r10
            float r6 = java.lang.Math.abs(r6)
            int r10 = java.lang.Float.floatToRawIntBits(r11)
            long r10 = (long) r10
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r12 = (long) r6
            long r10 = r10 << r5
            long r12 = r12 & r3
            long r10 = r10 | r12
            U0.c r6 = new U0.c
            r6.<init>(r10)
            r0.add(r6)
            r6 = r9
            goto L2a
        L90:
            r14 = r0
        L91:
            r0 = r14
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            if (r0 != r2) goto La3
            java.lang.Object r14 = p042bi.v.b0(r14)
            U0.c r14 = (U0.c) r14
            long r6 = r14.f21743a
            goto Ld7
        La3:
            boolean r0 = r14.isEmpty()
            if (r0 == 0) goto Lae
            java.lang.String r0 = "Empty collection can't be reduced."
            Q1.a.d(r0)
        Lae:
            java.lang.Object r0 = p042bi.v.b0(r14)
            int r6 = p042bi.o.s(r14)
            if (r2 > r6) goto Ld3
            r7 = r2
        Lb9:
            java.lang.Object r8 = r14.get(r7)
            U0.c r8 = (U0.c) r8
            long r8 = r8.f21743a
            U0.c r0 = (U0.c) r0
            long r10 = r0.f21743a
            long r8 = U0.c.f(r10, r8)
            U0.c r0 = new U0.c
            r0.<init>(r8)
            if (r7 == r6) goto Ld3
            int r7 = r7 + 1
            goto Lb9
        Ld3:
            U0.c r0 = (U0.c) r0
            long r6 = r0.f21743a
        Ld7:
            long r8 = r6 >> r5
            int r14 = (int) r8
            float r14 = java.lang.Float.intBitsToFloat(r14)
            long r3 = r3 & r6
            int r0 = (int) r3
            float r0 = java.lang.Float.intBitsToFloat(r0)
            int r14 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r14 >= 0) goto Le9
        Le8:
            return r2
        Le9:
            return r1
    }

    public static final void b(p447w1.y r7, p488y2.j r8) {
            w1.q r0 = r7.k()
            w1.K<w1.d> r1 = p447w1.D.f80071f
            java.lang.Object r0 = p447w1.r.a(r0, r1)
            w1.d r0 = (p447w1.C6549d) r0
            r1 = 0
            if (r0 == 0) goto L1b
            int r7 = r0.f80133b
            int r0 = r0.f80132a
            y2.j$d r7 = y2.j.d.a(r0, r7, r1)
            r8.i(r7)
            return
        L1b:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            w1.q r2 = r7.k()
            w1.K<kotlin.Unit> r3 = p447w1.D.f80070e
            java.lang.Object r2 = p447w1.r.a(r2, r3)
            if (r2 == 0) goto L55
            r2 = 4
            java.util.List r7 = p447w1.y.j(r2, r7)
            r2 = r7
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = r1
        L39:
            if (r3 >= r2) goto L55
            java.lang.Object r4 = r7.get(r3)
            w1.y r4 = (p447w1.y) r4
            w1.q r5 = r4.k()
            w1.K<java.lang.Boolean> r6 = p447w1.D.f80058I
            F.K<w1.K<?>, java.lang.Object> r5 = r5.f80178a
            boolean r5 = r5.b(r6)
            if (r5 == 0) goto L52
            r0.add(r4)
        L52:
            int r3 = r3 + 1
            goto L39
        L55:
            boolean r7 = r0.isEmpty()
            if (r7 != 0) goto L75
            boolean r7 = a(r0)
            r2 = 1
            if (r7 == 0) goto L64
            r3 = r2
            goto L68
        L64:
            int r3 = r0.size()
        L68:
            if (r7 == 0) goto L6e
            int r2 = r0.size()
        L6e:
            y2.j$d r7 = y2.j.d.a(r3, r2, r1)
            r8.i(r7)
        L75:
            return
    }

    public static final void c(p447w1.y r12, p488y2.j r13) {
            w1.q r0 = r12.k()
            w1.K<w1.e> r1 = p447w1.D.f80072g
            java.lang.Object r0 = p447w1.r.a(r0, r1)
            w1.e r0 = (p447w1.C6550e) r0
            if (r0 == 0) goto L2c
            w1.q r0 = r12.k()
            w1.K<java.lang.Boolean> r1 = p447w1.D.f80058I
            q1.b r2 = p332q1.b.f69351a
            java.lang.Object r0 = r0.q(r1, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            r2 = 0
            r3 = 0
            r1 = 0
            r4 = 0
            r5 = 0
            y2.j$e r0 = y2.j.e.a(r1, r2, r3, r4, r5, r6)
            r13.j(r0)
        L2c:
            w1.y r0 = r12.l()
            if (r0 != 0) goto L34
            goto Ld8
        L34:
            w1.q r1 = r0.k()
            w1.K<kotlin.Unit> r2 = p447w1.D.f80070e
            java.lang.Object r1 = p447w1.r.a(r1, r2)
            if (r1 == 0) goto Ld8
            w1.q r1 = r0.k()
            w1.K<w1.d> r2 = p447w1.D.f80071f
            java.lang.Object r1 = p447w1.r.a(r1, r2)
            w1.d r1 = (p447w1.C6549d) r1
            if (r1 == 0) goto L58
            int r2 = r1.f80132a
            if (r2 < 0) goto Ld8
            int r1 = r1.f80133b
            if (r1 >= 0) goto L58
            goto Ld8
        L58:
            w1.q r1 = r12.k()
            w1.K<java.lang.Boolean> r2 = p447w1.D.f80058I
            F.K<w1.K<?>, java.lang.Object> r1 = r1.f80178a
            boolean r1 = r1.b(r2)
            if (r1 != 0) goto L68
            goto Ld8
        L68:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 4
            java.util.List r0 = p447w1.y.j(r2, r0)
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = 0
            r4 = r3
            r5 = r4
        L7c:
            if (r4 >= r2) goto La8
            java.lang.Object r6 = r0.get(r4)
            w1.y r6 = (p447w1.y) r6
            w1.q r7 = r6.k()
            w1.K<java.lang.Boolean> r8 = p447w1.D.f80058I
            F.K<w1.K<?>, java.lang.Object> r7 = r7.f80178a
            boolean r7 = r7.b(r8)
            if (r7 == 0) goto La5
            r1.add(r6)
            o1.E r6 = r6.f80188c
            int r6 = r6.I()
            o1.E r7 = r12.f80188c
            int r7 = r7.I()
            if (r6 >= r7) goto La5
            int r5 = r5 + 1
        La5:
            int r4 = r4 + 1
            goto L7c
        La8:
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Ld8
            boolean r0 = a(r1)
            if (r0 == 0) goto Lb6
            r6 = r3
            goto Lb7
        Lb6:
            r6 = r5
        Lb7:
            if (r0 == 0) goto Lbb
            r8 = r5
            goto Lbc
        Lbb:
            r8 = r3
        Lbc:
            w1.q r12 = r12.k()
            w1.K<java.lang.Boolean> r0 = p447w1.D.f80058I
            q1.a$a r1 = p332q1.a.C0809a.f69350a
            java.lang.Object r12 = r12.q(r0, r1)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r11 = r12.booleanValue()
            r9 = 1
            r10 = 0
            r7 = 1
            y2.j$e r12 = y2.j.e.a(r6, r7, r8, r9, r10, r11)
            r13.j(r12)
        Ld8:
            return
    }
}
