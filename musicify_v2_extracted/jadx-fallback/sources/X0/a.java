package X0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements X0.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X0.a.C0267a f25366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X0.a.b f25367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public V0.C2543i f25368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V0.C2543i f25369d;

    /* JADX INFO: renamed from: X0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0267a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public O1.c f25370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public O1.n f25371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public V0.InterfaceC2557x f25372c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f25373d;

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L33
            L3:
                boolean r0 = r3 instanceof X0.a.C0267a
                if (r0 != 0) goto L8
                goto L31
            L8:
                X0.a$a r3 = (X0.a.C0267a) r3
                O1.c r0 = r2.f25370a
                O1.c r1 = r3.f25370a
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L15
                goto L31
            L15:
                O1.n r0 = r2.f25371b
                O1.n r1 = r3.f25371b
                if (r0 == r1) goto L1c
                goto L31
            L1c:
                V0.x r0 = r2.f25372c
                V0.x r1 = r3.f25372c
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L27
                goto L31
            L27:
                long r0 = r2.f25373d
                long r2 = r3.f25373d
                boolean r2 = U0.f.a(r0, r2)
                if (r2 != 0) goto L33
            L31:
                r2 = 0
                return r2
            L33:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                O1.c r0 = r3.f25370a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                O1.n r1 = r3.f25371b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                int r1 = r1 * 31
                V0.x r0 = r3.f25372c
                int r0 = r0.hashCode()
                int r0 = r0 + r1
                int r0 = r0 * 31
                long r1 = r3.f25373d
                int r3 = java.lang.Long.hashCode(r1)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "DrawParams(density="
                r0.<init>(r1)
                O1.c r1 = r3.f25370a
                r0.append(r1)
                java.lang.String r1 = ", layoutDirection="
                r0.append(r1)
                O1.n r1 = r3.f25371b
                r0.append(r1)
                java.lang.String r1 = ", canvas="
                r0.append(r1)
                V0.x r1 = r3.f25372c
                r0.append(r1)
                java.lang.String r1 = ", size="
                r0.append(r1)
                long r1 = r3.f25373d
                java.lang.String r3 = U0.f.g(r1)
                r0.append(r3)
                r3 = 41
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final X0.b f25374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Y0.e f25375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ X0.a f25376c;

        public b(X0.a r1) {
                r0 = this;
                r0.<init>()
                r0.f25376c = r1
                X0.b r1 = new X0.b
                r1.<init>(r0)
                r0.f25374a = r1
                return
        }

        public final V0.InterfaceC2557x a() {
                r0 = this;
                X0.a r0 = r0.f25376c
                X0.a$a r0 = r0.f25366a
                V0.x r0 = r0.f25372c
                return r0
        }

        public final O1.c b() {
                r0 = this;
                X0.a r0 = r0.f25376c
                X0.a$a r0 = r0.f25366a
                O1.c r0 = r0.f25370a
                return r0
        }

        public final O1.n c() {
                r0 = this;
                X0.a r0 = r0.f25376c
                X0.a$a r0 = r0.f25366a
                O1.n r0 = r0.f25371b
                return r0
        }

        public final long d() {
                r2 = this;
                X0.a r2 = r2.f25376c
                X0.a$a r2 = r2.f25366a
                long r0 = r2.f25373d
                return r0
        }

        public final void e(V0.InterfaceC2557x r1) {
                r0 = this;
                X0.a r0 = r0.f25376c
                X0.a$a r0 = r0.f25366a
                r0.f25372c = r1
                return
        }

        public final void f(O1.c r1) {
                r0 = this;
                X0.a r0 = r0.f25376c
                X0.a$a r0 = r0.f25366a
                r0.f25370a = r1
                return
        }

        public final void g(O1.n r1) {
                r0 = this;
                X0.a r0 = r0.f25376c
                X0.a$a r0 = r0.f25366a
                r0.f25371b = r1
                return
        }

        public final void h(long r1) {
                r0 = this;
                X0.a r0 = r0.f25376c
                X0.a$a r0 = r0.f25366a
                r0.f25373d = r1
                return
        }
    }

    public a() {
            r4 = this;
            r4.<init>()
            X0.a$a r0 = new X0.a$a
            O1.d r1 = X0.d.f25378a
            O1.n r2 = O1.n.Ltr
            X0.h r3 = X0.h.f25381a
            r0.<init>()
            r0.f25370a = r1
            r0.f25371b = r2
            r0.f25372c = r3
            r1 = 0
            r0.f25373d = r1
            r4.f25366a = r0
            X0.a$b r0 = new X0.a$b
            r0.<init>(r4)
            r4.f25367b = r0
            return
    }

    public static V0.W b(X0.a r2, long r3, X0.f r5, float r6, V0.C2559z r7, int r8) {
            V0.W r2 = r2.f(r5)
            r5 = 1065353216(0x3f800000, float:1.0)
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 != 0) goto Lb
            goto L14
        Lb:
            float r5 = V0.C2558y.d(r3)
            float r5 = r5 * r6
            long r3 = V0.C2558y.b(r3, r5)
        L14:
            r5 = r2
            V0.i r5 = (V0.C2543i) r5
            long r0 = r5.a()
            boolean r6 = V0.C2558y.c(r0, r3)
            if (r6 != 0) goto L24
            r5.c(r3)
        L24:
            android.graphics.Shader r3 = r5.f23275c
            if (r3 == 0) goto L2c
            r3 = 0
            r5.f(r3)
        L2c:
            V0.z r3 = r5.f23276d
            boolean r3 = kotlin.jvm.internal.l.c(r3, r7)
            if (r3 != 0) goto L37
            r5.l(r7)
        L37:
            int r3 = r5.f23274b
            if (r3 != r8) goto L3c
            goto L3f
        L3c:
            r5.e(r8)
        L3f:
            android.graphics.Paint r3 = r5.f23273a
            boolean r3 = r3.isFilterBitmap()
            r4 = 1
            if (r3 != r4) goto L49
            return r2
        L49:
            r5.b(r4)
            return r2
    }

    @Override // X0.e
    public final void D(V0.AbstractC2555v r15, long r16, long r18, long r20, float r22, X0.f r23, V0.C2559z r24, int r25) {
            r14 = this;
            X0.a$a r1 = r14.f25366a
            V0.x r7 = r1.f25372c
            r1 = 32
            long r2 = r16 >> r1
            int r2 = (int) r2
            float r8 = java.lang.Float.intBitsToFloat(r2)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r16 & r3
            int r5 = (int) r5
            float r9 = java.lang.Float.intBitsToFloat(r5)
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r10 = r18 >> r1
            int r6 = (int) r10
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r10 = r6 + r2
            float r2 = java.lang.Float.intBitsToFloat(r5)
            long r5 = r18 & r3
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r11 = r5 + r2
            long r1 = r20 >> r1
            int r1 = (int) r1
            float r12 = java.lang.Float.intBitsToFloat(r1)
            long r1 = r20 & r3
            int r1 = (int) r1
            float r13 = java.lang.Float.intBitsToFloat(r1)
            r6 = 1
            r0 = r14
            r1 = r15
            r3 = r22
            r2 = r23
            r4 = r24
            r5 = r25
            V0.W r0 = r0.d(r1, r2, r3, r4, r5, r6)
            r21 = r0
            r14 = r7
            r15 = r8
            r16 = r9
            r17 = r10
            r18 = r11
            r19 = r12
            r20 = r13
            r14.k(r15, r16, r17, r18, r19, r20, r21)
            return
    }

    @Override // X0.e
    public final void D0(V0.AbstractC2555v r12, long r13, long r15, X0.f r17) {
            r11 = this;
            X0.a$a r0 = r11.f25366a
            V0.x r0 = r0.f25372c
            r1 = 32
            long r2 = r13 >> r1
            int r2 = (int) r2
            float r3 = java.lang.Float.intBitsToFloat(r2)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r13 = r13 & r4
            int r13 = (int) r13
            float r14 = java.lang.Float.intBitsToFloat(r13)
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r6 = r15 >> r1
            int r1 = (int) r6
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r1 = r1 + r2
            float r13 = java.lang.Float.intBitsToFloat(r13)
            long r4 = r4 & r15
            int r2 = (int) r4
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r2 = r2 + r13
            r10 = 1
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = 0
            r9 = 3
            r4 = r11
            r5 = r12
            r6 = r17
            V0.W r11 = r4.d(r5, r6, r7, r8, r9, r10)
            r16 = r11
            r13 = r14
            r11 = r0
            r14 = r1
            r15 = r2
            r12 = r3
            r11.u(r12, r13, r14, r15, r16)
            return
    }

    @Override // X0.e
    public final void E0(V0.j0 r13, long r14, long r16, X0.f r18) {
            r12 = this;
            X0.a$a r1 = r12.f25366a
            V0.x r7 = r1.f25372c
            r1 = 32
            long r2 = r14 >> r1
            int r2 = (int) r2
            float r8 = java.lang.Float.intBitsToFloat(r2)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r14 & r3
            int r5 = (int) r5
            float r9 = java.lang.Float.intBitsToFloat(r5)
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r10 = r16 >> r1
            int r1 = (int) r10
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r10 = r1 + r2
            float r1 = java.lang.Float.intBitsToFloat(r5)
            long r2 = r16 & r3
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r11 = r2 + r1
            r6 = 1
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            r5 = 3
            r0 = r12
            r1 = r13
            r2 = r18
            V0.W r0 = r0.d(r1, r2, r3, r4, r5, r6)
            r2 = r7
            r7 = 0
            r3 = r8
            r8 = 1135869952(0x43b40000, float:360.0)
            r4 = r9
            r9 = 0
            r5 = r10
            r6 = r11
            r10 = r0
            r2.d(r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    @Override // X0.e
    public final X0.a.b E1() {
            r0 = this;
            X0.a$b r0 = r0.f25367b
            return r0
    }

    @Override // X0.e
    public final void M(long r6, long r8, long r10, float r12, int r13) {
            r5 = this;
            X0.a$a r0 = r5.f25366a
            V0.x r0 = r0.f25372c
            V0.i r1 = r5.f25369d
            r2 = 1
            if (r1 != 0) goto L12
            V0.i r1 = V0.C2544j.a()
            r1.i(r2)
            r5.f25369d = r1
        L12:
            long r3 = r1.a()
            boolean r5 = V0.C2558y.c(r3, r6)
            if (r5 != 0) goto L1f
            r1.c(r6)
        L1f:
            android.graphics.Shader r5 = r1.f23275c
            r6 = 0
            if (r5 == 0) goto L27
            r1.f(r6)
        L27:
            V0.z r5 = r1.f23276d
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 != 0) goto L32
            r1.l(r6)
        L32:
            int r5 = r1.f23274b
            r6 = 3
            if (r5 != r6) goto L38
            goto L3b
        L38:
            r1.e(r6)
        L3b:
            android.graphics.Paint r5 = r1.f23273a
            float r5 = r5.getStrokeWidth()
            int r5 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r5 != 0) goto L46
            goto L49
        L46:
            r1.p(r12)
        L49:
            android.graphics.Paint r5 = r1.f23273a
            float r5 = r5.getStrokeMiter()
            r6 = 1082130432(0x40800000, float:4.0)
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 != 0) goto L56
            goto L59
        L56:
            r1.o(r6)
        L59:
            int r5 = r1.j()
            if (r5 != r13) goto L60
            goto L63
        L60:
            r1.m(r13)
        L63:
            int r5 = r1.k()
            if (r5 != 0) goto L6a
            goto L6e
        L6a:
            r5 = 0
            r1.n(r5)
        L6e:
            android.graphics.Paint r5 = r1.f23273a
            boolean r5 = r5.isFilterBitmap()
            if (r5 != r2) goto L7b
        L76:
            r6 = r8
            r8 = r10
            r5 = r0
            r10 = r1
            goto L7f
        L7b:
            r1.b(r2)
            goto L76
        L7f:
            r5.l(r6, r8, r10)
            return
    }

    @Override // X0.e
    public final void P0(V0.AbstractC2555v r12, long r13, long r15, float r17, X0.f r18, V0.C2559z r19, int r20) {
            r11 = this;
            X0.a$a r0 = r11.f25366a
            V0.x r0 = r0.f25372c
            r1 = 32
            long r2 = r13 >> r1
            int r2 = (int) r2
            float r3 = java.lang.Float.intBitsToFloat(r2)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r13 = r13 & r4
            int r13 = (int) r13
            float r14 = java.lang.Float.intBitsToFloat(r13)
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r6 = r15 >> r1
            int r1 = (int) r6
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r1 = r1 + r2
            float r13 = java.lang.Float.intBitsToFloat(r13)
            long r4 = r4 & r15
            int r2 = (int) r4
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r2 = r2 + r13
            r10 = 1
            r4 = r11
            r5 = r12
            r7 = r17
            r6 = r18
            r8 = r19
            r9 = r20
            V0.W r11 = r4.d(r5, r6, r7, r8, r9, r10)
            r16 = r11
            r13 = r14
            r11 = r0
            r14 = r1
            r15 = r2
            r12 = r3
            r11.c(r12, r13, r14, r15, r16)
            return
    }

    @Override // X0.e
    public final void R(V0.X r9, long r10, float r12, X0.f r13) {
            r8 = this;
            X0.a$a r0 = r8.f25366a
            V0.x r0 = r0.f25372c
            r6 = 0
            r7 = 3
            r1 = r8
            r2 = r10
            r5 = r12
            r4 = r13
            V0.W r8 = b(r1, r2, r4, r5, r6, r7)
            r0.o(r9, r8)
            return
    }

    @Override // X0.e
    public final void V1(V0.O r13, long r14, long r16, long r18, long r20, float r22, X0.f r23, V0.C2559z r24, int r25, int r26) {
            r12 = this;
            X0.a$a r0 = r12.f25366a
            V0.x r1 = r0.f25372c
            r3 = 0
            r2 = r12
            r5 = r22
            r4 = r23
            r6 = r24
            r7 = r25
            r8 = r26
            V0.W r11 = r2.d(r3, r4, r5, r6, r7, r8)
            r2 = r13
            r3 = r14
            r5 = r16
            r7 = r18
            r9 = r20
            r1.e(r2, r3, r5, r7, r9, r11)
            return
    }

    @Override // X0.e
    public final void a0(long r15, long r17, long r19, long r21, X0.f r23, V0.C2559z r24) {
            r14 = this;
            X0.a$a r1 = r14.f25366a
            V0.x r7 = r1.f25372c
            r1 = 32
            long r2 = r17 >> r1
            int r2 = (int) r2
            float r8 = java.lang.Float.intBitsToFloat(r2)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r17 & r3
            int r5 = (int) r5
            float r9 = java.lang.Float.intBitsToFloat(r5)
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r10 = r19 >> r1
            int r6 = (int) r10
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r10 = r6 + r2
            float r2 = java.lang.Float.intBitsToFloat(r5)
            long r5 = r19 & r3
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r11 = r5 + r2
            long r1 = r21 >> r1
            int r1 = (int) r1
            float r12 = java.lang.Float.intBitsToFloat(r1)
            long r1 = r21 & r3
            int r1 = (int) r1
            float r13 = java.lang.Float.intBitsToFloat(r1)
            r4 = 1065353216(0x3f800000, float:1.0)
            r6 = 3
            r0 = r14
            r1 = r15
            r3 = r23
            r5 = r24
            V0.W r0 = b(r0, r1, r3, r4, r5, r6)
            r21 = r0
            r14 = r7
            r15 = r8
            r16 = r9
            r17 = r10
            r18 = r11
            r19 = r12
            r20 = r13
            r14.k(r15, r16, r17, r18, r19, r20, r21)
            return
    }

    @Override // X0.e
    public final void b0(V0.O r9, long r10, float r12, X0.f r13, V0.C2559z r14, int r15) {
            r8 = this;
            X0.a$a r0 = r8.f25366a
            V0.x r0 = r0.f25372c
            r7 = 1
            r2 = 0
            r1 = r8
            r4 = r12
            r3 = r13
            r5 = r14
            r6 = r15
            V0.W r8 = r1.d(r2, r3, r4, r5, r6, r7)
            r0.h(r9, r10, r8)
            return
    }

    @Override // X0.e
    public final void b2(V0.X r9, V0.AbstractC2555v r10, float r11, X0.f r12, V0.C2559z r13, int r14) {
            r8 = this;
            X0.a$a r0 = r8.f25366a
            V0.x r0 = r0.f25372c
            r7 = 1
            r1 = r8
            r2 = r10
            r4 = r11
            r3 = r12
            r5 = r13
            r6 = r14
            V0.W r8 = r1.d(r2, r3, r4, r5, r6, r7)
            r0.o(r9, r8)
            return
    }

    @Override // X0.e
    public final void c2(long r9, float r11, long r12, X0.f r14, V0.C2559z r15, int r16) {
            r8 = this;
            X0.a$a r0 = r8.f25366a
            V0.x r0 = r0.f25372c
            r5 = 1065353216(0x3f800000, float:1.0)
            r1 = r8
            r2 = r9
            r4 = r14
            r6 = r15
            r7 = r16
            V0.W r8 = b(r1, r2, r4, r5, r6, r7)
            r0.t(r11, r12, r8)
            return
    }

    public final V0.W d(V0.AbstractC2555v r5, X0.f r6, float r7, V0.C2559z r8, int r9, int r10) {
            r4 = this;
            V0.W r6 = r4.f(r6)
            if (r5 == 0) goto Le
            long r0 = r4.c()
            r5.a(r7, r0, r6)
            goto L34
        Le:
            r4 = r6
            V0.i r4 = (V0.C2543i) r4
            android.graphics.Shader r5 = r4.f23275c
            if (r5 == 0) goto L19
            r5 = 0
            r4.f(r5)
        L19:
            long r0 = r4.a()
            long r2 = V0.C2558y.f23304b
            boolean r5 = V0.C2558y.c(r0, r2)
            if (r5 != 0) goto L28
            r4.c(r2)
        L28:
            float r5 = r4.getAlpha()
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L31
            goto L34
        L31:
            r4.r(r7)
        L34:
            r4 = r6
            V0.i r4 = (V0.C2543i) r4
            V0.z r5 = r4.f23276d
            boolean r5 = kotlin.jvm.internal.l.c(r5, r8)
            if (r5 != 0) goto L42
            r4.l(r8)
        L42:
            int r5 = r4.f23274b
            if (r5 != r9) goto L47
            goto L4a
        L47:
            r4.e(r9)
        L4a:
            android.graphics.Paint r5 = r4.f23273a
            boolean r5 = r5.isFilterBitmap()
            if (r5 != r10) goto L53
            return r6
        L53:
            r4.b(r10)
            return r6
    }

    @Override // X0.e
    public final void d0(long r13, float r15, float r16, boolean r17, long r18, long r20, float r22, X0.f r23, V0.C2559z r24, int r25) {
            r12 = this;
            X0.a$a r1 = r12.f25366a
            V0.x r7 = r1.f25372c
            r1 = 32
            long r2 = r18 >> r1
            int r2 = (int) r2
            float r8 = java.lang.Float.intBitsToFloat(r2)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r18 & r3
            int r5 = (int) r5
            float r9 = java.lang.Float.intBitsToFloat(r5)
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r10 = r20 >> r1
            int r1 = (int) r10
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r10 = r1 + r2
            float r1 = java.lang.Float.intBitsToFloat(r5)
            long r2 = r20 & r3
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r11 = r2 + r1
            r0 = r12
            r1 = r13
            r4 = r22
            r3 = r23
            r5 = r24
            r6 = r25
            V0.W r0 = b(r0, r1, r3, r4, r5, r6)
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            r7 = r15
            r8 = r16
            r9 = r17
            r10 = r0
            r2.d(r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public final V0.W f(X0.f r3) {
            r2 = this;
            X0.i r0 = X0.i.f25382a
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L17
            V0.i r3 = r2.f25368c
            if (r3 != 0) goto L16
            V0.i r3 = V0.C2544j.a()
            r0 = 0
            r3.i(r0)
            r2.f25368c = r3
        L16:
            return r3
        L17:
            boolean r0 = r3 instanceof X0.j
            if (r0 == 0) goto L64
            V0.i r0 = r2.f25369d
            if (r0 != 0) goto L29
            V0.i r0 = V0.C2544j.a()
            r1 = 1
            r0.i(r1)
            r2.f25369d = r0
        L29:
            android.graphics.Paint r2 = r0.f23273a
            float r2 = r2.getStrokeWidth()
            X0.j r3 = (X0.j) r3
            float r1 = r3.f25383a
            int r2 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r2 != 0) goto L38
            goto L3b
        L38:
            r0.p(r1)
        L3b:
            int r2 = r0.j()
            int r1 = r3.f25385c
            if (r2 != r1) goto L44
            goto L47
        L44:
            r0.m(r1)
        L47:
            android.graphics.Paint r2 = r0.f23273a
            float r2 = r2.getStrokeMiter()
            float r1 = r3.f25384b
            int r2 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r2 != 0) goto L54
            goto L57
        L54:
            r0.o(r1)
        L57:
            int r2 = r0.k()
            int r3 = r3.f25386d
            if (r2 != r3) goto L60
            goto L63
        L60:
            r0.n(r3)
        L63:
            return r0
        L64:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
    }

    @Override // O1.c
    public final float getDensity() {
            r0 = this;
            X0.a$a r0 = r0.f25366a
            O1.c r0 = r0.f25370a
            float r0 = r0.getDensity()
            return r0
    }

    @Override // X0.e
    public final O1.n getLayoutDirection() {
            r0 = this;
            X0.a$a r0 = r0.f25366a
            O1.n r0 = r0.f25371b
            return r0
    }

    @Override // X0.e
    public final void h0(V0.AbstractC2555v r9, float r10, long r11, X0.f r13, int r14) {
            r8 = this;
            X0.a$a r0 = r8.f25366a
            V0.x r0 = r0.f25372c
            r7 = 1
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            r1 = r8
            r2 = r9
            r3 = r13
            r6 = r14
            V0.W r8 = r1.d(r2, r3, r4, r5, r6, r7)
            r0.t(r10, r11, r8)
            return
    }

    @Override // X0.e
    public final void i0(long r13, long r15, long r17, float r19, X0.f r20, int r21) {
            r12 = this;
            X0.a$a r1 = r12.f25366a
            V0.x r7 = r1.f25372c
            r1 = 32
            long r2 = r15 >> r1
            int r2 = (int) r2
            float r8 = java.lang.Float.intBitsToFloat(r2)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r15 & r3
            int r5 = (int) r5
            float r9 = java.lang.Float.intBitsToFloat(r5)
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r10 = r17 >> r1
            int r1 = (int) r10
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r10 = r1 + r2
            float r1 = java.lang.Float.intBitsToFloat(r5)
            long r2 = r17 & r3
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r11 = r2 + r1
            r5 = 0
            r0 = r12
            r1 = r13
            r4 = r19
            r3 = r20
            r6 = r21
            V0.W r0 = b(r0, r1, r3, r4, r5, r6)
            r17 = r0
            r12 = r7
            r13 = r8
            r14 = r9
            r15 = r10
            r16 = r11
            r12.c(r13, r14, r15, r16, r17)
            return
    }

    @Override // X0.e
    public final void j0(V0.i0 r6, long r7, long r9, float r11, float r12) {
            r5 = this;
            X0.a$a r0 = r5.f25366a
            V0.x r0 = r0.f25372c
            V0.i r1 = r5.f25369d
            r2 = 1
            if (r1 != 0) goto L12
            V0.i r1 = V0.C2544j.a()
            r1.i(r2)
            r5.f25369d = r1
        L12:
            if (r6 == 0) goto L1c
            long r3 = r5.c()
            r6.a(r12, r3, r1)
            goto L28
        L1c:
            float r5 = r1.getAlpha()
            int r5 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r5 != 0) goto L25
            goto L28
        L25:
            r1.r(r12)
        L28:
            V0.z r5 = r1.f23276d
            r6 = 0
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 != 0) goto L34
            r1.l(r6)
        L34:
            int r5 = r1.f23274b
            r6 = 3
            if (r5 != r6) goto L3a
            goto L3d
        L3a:
            r1.e(r6)
        L3d:
            android.graphics.Paint r5 = r1.f23273a
            float r5 = r5.getStrokeWidth()
            int r5 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r5 != 0) goto L48
            goto L4b
        L48:
            r1.p(r11)
        L4b:
            android.graphics.Paint r5 = r1.f23273a
            float r5 = r5.getStrokeMiter()
            r6 = 1082130432(0x40800000, float:4.0)
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 != 0) goto L58
            goto L5b
        L58:
            r1.o(r6)
        L5b:
            int r5 = r1.j()
            r6 = 0
            if (r5 != 0) goto L63
            goto L66
        L63:
            r1.m(r6)
        L66:
            int r5 = r1.k()
            if (r5 != 0) goto L6d
            goto L70
        L6d:
            r1.n(r6)
        L70:
            android.graphics.Paint r5 = r1.f23273a
            boolean r5 = r5.isFilterBitmap()
            if (r5 != r2) goto L7d
        L78:
            r6 = r7
            r8 = r9
            r5 = r0
            r10 = r1
            goto L81
        L7d:
            r1.b(r2)
            goto L78
        L81:
            r5.l(r6, r8, r10)
            return
    }

    @Override // O1.c
    public final float y1() {
            r0 = this;
            X0.a$a r0 = r0.f25366a
            O1.c r0 = r0.f25370a
            float r0 = r0.y1()
            return r0
    }
}
