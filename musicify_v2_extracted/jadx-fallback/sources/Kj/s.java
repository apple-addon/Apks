package Kj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Kj.s f11299e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H1.n f11302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Object[] f11303d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Kj.s<K, V> f11304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11305b;

        public a(Kj.s<K, V> r2, int r3) {
                r1 = this;
                java.lang.String r0 = "node"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f11304a = r2
                r1.f11305b = r3
                return
        }
    }

    static {
            Kj.s r0 = new Kj.s
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r3 = 0
            r0.<init>(r1, r1, r2, r3)
            Kj.s.f11299e = r0
            return
    }

    public s(int r1, int r2, java.lang.Object[] r3, H1.n r4) {
            r0 = this;
            r0.<init>()
            r0.f11300a = r1
            r0.f11301b = r2
            r0.f11302c = r4
            r0.f11303d = r3
            return
    }

    public static Kj.s k(int r11, java.lang.Object r12, java.lang.Object r13, int r14, java.lang.Object r15, java.lang.Object r16, int r17, H1.n r18) {
            r5 = r16
            r0 = r17
            r7 = r18
            r1 = 30
            r8 = 0
            if (r0 <= r1) goto L15
            Kj.s r11 = new Kj.s
            java.lang.Object[] r12 = new java.lang.Object[]{r12, r13, r15, r5}
            r11.<init>(r8, r8, r12, r7)
            return r11
        L15:
            int r9 = com.apple.android.music.library3.Q0.A(r11, r0)
            int r1 = com.apple.android.music.library3.Q0.A(r14, r0)
            r10 = 1
            if (r9 == r1) goto L45
            r11 = 3
            r14 = 2
            r0 = 4
            if (r9 >= r1) goto L30
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r8] = r12
            r0[r10] = r13
            r0[r14] = r15
            r0[r11] = r5
            goto L3a
        L30:
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r8] = r15
            r0[r10] = r5
            r0[r14] = r12
            r0[r11] = r13
        L3a:
            Kj.s r11 = new Kj.s
            int r12 = r10 << r9
            int r13 = r10 << r1
            r12 = r12 | r13
            r11.<init>(r12, r8, r0, r7)
            return r11
        L45:
            int r6 = r0 + 5
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            Kj.s r11 = k(r0, r1, r2, r3, r4, r5, r6, r7)
            Kj.s r12 = new Kj.s
            int r13 = r10 << r9
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            r12.<init>(r8, r13, r11, r7)
            return r12
    }

    public final java.lang.Object[] a(int r10, int r11, int r12, K r13, V r14, int r15, H1.n r16) {
            r9 = this;
            java.lang.Object[] r0 = r9.f11303d
            r2 = r0[r10]
            r0 = 0
            if (r2 == 0) goto Lc
            int r1 = r2.hashCode()
            goto Ld
        Lc:
            r1 = r0
        Ld:
            java.lang.Object r3 = r9.w(r10)
            int r7 = r15 + 5
            r4 = r12
            r5 = r13
            r6 = r14
            r8 = r16
            Kj.s r12 = k(r1, r2, r3, r4, r5, r6, r7, r8)
            int r11 = r9.u(r11)
            int r13 = r11 + 1
            java.lang.Object[] r9 = r9.f11303d
            int r1 = r11 + (-1)
            int r2 = r9.length
            int r2 = r2 + (-1)
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 6
            p242la.C5335f0.l(r0, r10, r3, r9, r2)
            int r0 = r10 + 2
            p242la.C5335f0.g(r10, r0, r13, r9, r2)
            r2[r1] = r12
            int r10 = r9.length
            p242la.C5335f0.g(r11, r13, r10, r9, r2)
            return r2
    }

    public final int b() {
            r4 = this;
            int r0 = r4.f11301b
            if (r0 != 0) goto La
            java.lang.Object[] r4 = r4.f11303d
            int r4 = r4.length
            int r4 = r4 / 2
            return r4
        La:
            int r0 = r4.f11300a
            int r0 = java.lang.Integer.bitCount(r0)
            int r1 = r0 * 2
            java.lang.Object[] r2 = r4.f11303d
            int r2 = r2.length
        L15:
            if (r1 >= r2) goto L23
            Kj.s r3 = r4.t(r1)
            int r3 = r3.b()
            int r0 = r0 + r3
            int r1 = r1 + 1
            goto L15
        L23:
            return r0
    }

    public final int c(java.lang.Object r5) {
            r4 = this;
            java.lang.Object[] r0 = r4.f11303d
            int r0 = r0.length
            r1 = 0
            ui.f r0 = p425ui.j.n(r1, r0)
            r1 = 2
            ui.d r0 = p425ui.j.m(r1, r0)
            int r1 = r0.f76976a
            int r2 = r0.f76977b
            int r0 = r0.f76978c
            if (r0 <= 0) goto L17
            if (r1 <= r2) goto L1b
        L17:
            if (r0 >= 0) goto L2a
            if (r2 > r1) goto L2a
        L1b:
            java.lang.Object[] r3 = r4.f11303d
            r3 = r3[r1]
            boolean r3 = kotlin.jvm.internal.l.c(r5, r3)
            if (r3 == 0) goto L26
            return r1
        L26:
            if (r1 == r2) goto L2a
            int r1 = r1 + r0
            goto L1b
        L2a:
            r4 = -1
            return r4
    }

    public final boolean d(int r5, int r6, java.lang.Object r7) {
            r4 = this;
            int r0 = com.apple.android.music.library3.Q0.A(r5, r6)
            r1 = 1
            int r0 = r1 << r0
            boolean r2 = r4.i(r0)
            if (r2 == 0) goto L1a
            int r5 = r4.f(r0)
            java.lang.Object[] r4 = r4.f11303d
            r4 = r4[r5]
            boolean r4 = kotlin.jvm.internal.l.c(r7, r4)
            return r4
        L1a:
            boolean r2 = r4.j(r0)
            r3 = 0
            if (r2 == 0) goto L3d
            int r0 = r4.u(r0)
            Kj.s r4 = r4.t(r0)
            r0 = 30
            if (r6 != r0) goto L36
            int r4 = r4.c(r7)
            r5 = -1
            if (r4 == r5) goto L35
            return r1
        L35:
            return r3
        L36:
            int r6 = r6 + 5
            boolean r4 = r4.d(r5, r6, r7)
            return r4
        L3d:
            return r3
    }

    public final boolean e(Kj.s<K, V> r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            int r1 = r6.f11301b
            int r2 = r7.f11301b
            r3 = 0
            if (r1 == r2) goto Lc
            return r3
        Lc:
            int r1 = r6.f11300a
            int r2 = r7.f11300a
            if (r1 == r2) goto L13
            return r3
        L13:
            java.lang.Object[] r1 = r6.f11303d
            int r1 = r1.length
            r2 = r3
        L17:
            if (r2 >= r1) goto L27
            java.lang.Object[] r4 = r6.f11303d
            r4 = r4[r2]
            java.lang.Object[] r5 = r7.f11303d
            r5 = r5[r2]
            if (r4 == r5) goto L24
            return r3
        L24:
            int r2 = r2 + 1
            goto L17
        L27:
            return r0
    }

    public final int f(int r1) {
            r0 = this;
            int r0 = r0.f11300a
            int r1 = r1 + (-1)
            r0 = r0 & r1
            int r0 = java.lang.Integer.bitCount(r0)
            int r0 = r0 * 2
            return r0
    }

    public final <K1, V1> boolean g(Kj.s<K1, V1> r8, p308oi.p<? super V, ? super V1, java.lang.Boolean> r9) {
            r7 = this;
            java.lang.String r0 = "that"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "equalityComparator"
            kotlin.jvm.internal.l.g(r9, r0)
            if (r7 != r8) goto Le
            goto Ld2
        Le:
            int r0 = r7.f11300a
            int r1 = r8.f11300a
            r2 = 0
            if (r0 != r1) goto Ld4
            int r1 = r7.f11301b
            int r3 = r8.f11301b
            if (r1 == r3) goto L1d
            goto Ld4
        L1d:
            r3 = 2
            if (r0 != 0) goto L78
            if (r1 != 0) goto L78
            java.lang.Object[] r0 = r7.f11303d
            int r1 = r0.length
            java.lang.Object[] r4 = r8.f11303d
            int r4 = r4.length
            if (r1 == r4) goto L2c
            goto Ld4
        L2c:
            int r0 = r0.length
            ui.f r0 = p425ui.j.n(r2, r0)
            ui.d r0 = p425ui.j.m(r3, r0)
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L44
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L44
            goto Ld2
        L44:
            java.util.Iterator r0 = r0.iterator()
        L48:
            r1 = r0
            ui.e r1 = (p425ui.e) r1
            boolean r1 = r1.f76981c
            if (r1 == 0) goto Ld2
            r1 = r0
            bi.D r1 = (p042bi.D) r1
            int r1 = r1.a()
            java.lang.Object[] r3 = r8.f11303d
            r3 = r3[r1]
            java.lang.Object r1 = r8.w(r1)
            int r3 = r7.c(r3)
            r4 = -1
            if (r3 == r4) goto L74
            java.lang.Object r3 = r7.w(r3)
            java.lang.Object r1 = r9.invoke(r3, r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            goto L75
        L74:
            r1 = r2
        L75:
            if (r1 != 0) goto L48
            goto Ld4
        L78:
            int r0 = java.lang.Integer.bitCount(r0)
            int r0 = r0 * r3
            ui.f r1 = p425ui.j.n(r2, r0)
            ui.d r1 = p425ui.j.m(r3, r1)
            int r3 = r1.f76976a
            int r4 = r1.f76977b
            int r1 = r1.f76978c
            if (r1 <= 0) goto L8f
            if (r3 <= r4) goto L93
        L8f:
            if (r1 >= 0) goto Lbb
            if (r4 > r3) goto Lbb
        L93:
            java.lang.Object[] r5 = r7.f11303d
            r5 = r5[r3]
            java.lang.Object[] r6 = r8.f11303d
            r6 = r6[r3]
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 != 0) goto La2
            goto Ld4
        La2:
            java.lang.Object r5 = r7.w(r3)
            java.lang.Object r6 = r8.w(r3)
            java.lang.Object r5 = r9.invoke(r5, r6)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto Lb7
            goto Ld4
        Lb7:
            if (r3 == r4) goto Lbb
            int r3 = r3 + r1
            goto L93
        Lbb:
            java.lang.Object[] r1 = r7.f11303d
            int r1 = r1.length
        Lbe:
            if (r0 >= r1) goto Ld2
            Kj.s r3 = r7.t(r0)
            Kj.s r4 = r8.t(r0)
            boolean r3 = r3.g(r4, r9)
            if (r3 != 0) goto Lcf
            goto Ld4
        Lcf:
            int r0 = r0 + 1
            goto Lbe
        Ld2:
            r7 = 1
            return r7
        Ld4:
            return r2
    }

    public final java.lang.Object h(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            int r1 = com.apple.android.music.library3.Q0.A(r4, r5)
            int r0 = r0 << r1
            boolean r1 = r3.i(r0)
            r2 = 0
            if (r1 == 0) goto L21
            int r4 = r3.f(r0)
            java.lang.Object[] r5 = r3.f11303d
            r5 = r5[r4]
            boolean r5 = kotlin.jvm.internal.l.c(r6, r5)
            if (r5 == 0) goto L20
            java.lang.Object r3 = r3.w(r4)
            return r3
        L20:
            return r2
        L21:
            boolean r1 = r3.j(r0)
            if (r1 == 0) goto L47
            int r0 = r3.u(r0)
            Kj.s r3 = r3.t(r0)
            r0 = 30
            if (r5 != r0) goto L40
            int r4 = r3.c(r6)
            r5 = -1
            if (r4 == r5) goto L3f
            java.lang.Object r3 = r3.w(r4)
            return r3
        L3f:
            return r2
        L40:
            int r5 = r5 + 5
            java.lang.Object r3 = r3.h(r4, r5, r6)
            return r3
        L47:
            return r2
    }

    public final boolean i(int r1) {
            r0 = this;
            int r0 = r0.f11300a
            r0 = r0 & r1
            if (r0 == 0) goto L7
            r0 = 1
            return r0
        L7:
            r0 = 0
            return r0
    }

    public final boolean j(int r1) {
            r0 = this;
            int r0 = r0.f11301b
            r0 = r0 & r1
            if (r0 == 0) goto L7
            r0 = 1
            return r0
        L7:
            r0 = 0
            return r0
    }

    public final Kj.s<K, V> l(int r4, Kj.e<K, V> r5) {
            r3 = this;
            int r0 = r5.f11283f
            int r0 = r0 + (-1)
            r5.i(r0)
            java.lang.Object r0 = r3.w(r4)
            r5.f11281d = r0
            java.lang.Object[] r0 = r3.f11303d
            int r1 = r0.length
            r2 = 2
            if (r1 != r2) goto L15
            r3 = 0
            return r3
        L15:
            H1.n r1 = r5.f11279b
            H1.n r2 = r3.f11302c
            if (r2 != r1) goto L22
            java.lang.Object[] r4 = com.apple.android.music.library3.Q0.d(r4, r0)
            r3.f11303d = r4
            return r3
        L22:
            java.lang.Object[] r3 = com.apple.android.music.library3.Q0.d(r4, r0)
            Kj.s r4 = new Kj.s
            H1.n r5 = r5.f11279b
            r0 = 0
            r4.<init>(r0, r0, r3, r5)
            return r4
    }

    public final Kj.s<K, V> m(int r11, K r12, V r13, int r14, Kj.e<K, V> r15) {
            r10 = this;
            int r0 = com.apple.android.music.library3.Q0.A(r11, r14)
            r1 = 1
            int r4 = r1 << r0
            boolean r0 = r10.i(r4)
            java.lang.String r2 = "copyOf(...)"
            H1.n r3 = r10.f11302c
            if (r0 == 0) goto L8d
            r0 = r3
            int r3 = r10.f(r4)
            java.lang.Object[] r5 = r10.f11303d
            r5 = r5[r3]
            boolean r5 = kotlin.jvm.internal.l.c(r12, r5)
            if (r5 == 0) goto L57
            java.lang.Object r11 = r10.w(r3)
            r15.f11281d = r11
            java.lang.Object r11 = r10.w(r3)
            if (r11 != r13) goto L2f
            r11 = r10
            goto Lfc
        L2f:
            H1.n r11 = r15.f11279b
            if (r0 != r11) goto L39
            java.lang.Object[] r11 = r10.f11303d
            int r3 = r3 + r1
            r11[r3] = r13
            return r10
        L39:
            int r11 = r15.f11282e
            int r11 = r11 + r1
            r15.f11282e = r11
            java.lang.Object[] r11 = r10.f11303d
            int r12 = r11.length
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r12)
            kotlin.jvm.internal.l.f(r11, r2)
            int r3 = r3 + r1
            r11[r3] = r13
            Kj.s r12 = new Kj.s
            int r13 = r10.f11300a
            int r10 = r10.f11301b
            H1.n r14 = r15.f11279b
            r12.<init>(r13, r10, r11, r14)
            return r12
        L57:
            int r2 = r15.f11283f
            int r2 = r2 + r1
            r15.i(r2)
            H1.n r9 = r15.f11279b
            if (r0 != r9) goto L77
            r2 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            java.lang.Object[] r10 = r2.a(r3, r4, r5, r6, r7, r8, r9)
            r2.f11303d = r10
            int r10 = r2.f11300a
            r10 = r10 ^ r4
            r2.f11300a = r10
            int r10 = r2.f11301b
            r10 = r10 | r4
            r2.f11301b = r10
            return r2
        L77:
            r2 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            java.lang.Object[] r10 = r2.a(r3, r4, r5, r6, r7, r8, r9)
            r11 = r2
            Kj.s r12 = new Kj.s
            int r13 = r11.f11300a
            r13 = r13 ^ r4
            int r11 = r11.f11301b
            r11 = r11 | r4
            r12.<init>(r13, r11, r10, r9)
            return r12
        L8d:
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            r0 = r3
            r11 = r10
            boolean r10 = r11.j(r4)
            if (r10 == 0) goto L104
            int r10 = r11.u(r4)
            Kj.s r0 = r11.t(r10)
            r12 = 30
            if (r8 != r12) goto Lf0
            int r12 = r0.c(r6)
            r13 = -1
            r14 = 0
            if (r12 == r13) goto Lda
            java.lang.Object r13 = r0.w(r12)
            r15.f11281d = r13
            H1.n r13 = r15.f11279b
            H1.n r3 = r0.f11302c
            if (r3 != r13) goto Lc0
            java.lang.Object[] r13 = r0.f11303d
            int r12 = r12 + r1
            r13[r12] = r7
            r12 = r0
            goto Lee
        Lc0:
            int r13 = r15.f11282e
            int r13 = r13 + r1
            r15.f11282e = r13
            java.lang.Object[] r13 = r0.f11303d
            int r3 = r13.length
            java.lang.Object[] r13 = java.util.Arrays.copyOf(r13, r3)
            kotlin.jvm.internal.l.f(r13, r2)
            int r12 = r12 + r1
            r13[r12] = r7
            Kj.s r12 = new Kj.s
            H1.n r1 = r15.f11279b
            r12.<init>(r14, r14, r13, r1)
            goto Lee
        Lda:
            int r12 = r15.f11283f
            int r12 = r12 + r1
            r15.i(r12)
            java.lang.Object[] r12 = r0.f11303d
            java.lang.Object[] r12 = com.apple.android.music.library3.Q0.b(r12, r14, r6, r7)
            Kj.s r13 = new Kj.s
            H1.n r1 = r15.f11279b
            r13.<init>(r14, r14, r12, r1)
            r12 = r13
        Lee:
            r5 = r15
            goto Lfa
        Lf0:
            int r4 = r8 + 5
            r1 = r5
            r2 = r6
            r3 = r7
            r5 = r15
            Kj.s r12 = r0.m(r1, r2, r3, r4, r5)
        Lfa:
            if (r0 != r12) goto Lfd
        Lfc:
            return r11
        Lfd:
            H1.n r13 = r5.f11279b
            Kj.s r10 = r11.s(r10, r12, r13)
            return r10
        L104:
            r5 = r15
            int r10 = r5.f11283f
            int r10 = r10 + r1
            r5.i(r10)
            H1.n r10 = r5.f11279b
            int r12 = r11.f(r4)
            if (r0 != r10) goto L121
            java.lang.Object[] r10 = r11.f11303d
            java.lang.Object[] r10 = com.apple.android.music.library3.Q0.b(r10, r12, r6, r7)
            r11.f11303d = r10
            int r10 = r11.f11300a
            r10 = r10 | r4
            r11.f11300a = r10
            return r11
        L121:
            java.lang.Object[] r13 = r11.f11303d
            java.lang.Object[] r12 = com.apple.android.music.library3.Q0.b(r13, r12, r6, r7)
            Kj.s r13 = new Kj.s
            int r14 = r11.f11300a
            r14 = r14 | r4
            int r11 = r11.f11301b
            r13.<init>(r14, r11, r12, r10)
            return r13
    }

    public final Kj.s<K, V> n(Kj.s<K, V> r28, int r29, Mj.a r30, Kj.e<K, V> r31) {
            r27 = this;
            r0 = r27
            r1 = r28
            r2 = r29
            r3 = r30
            r9 = r31
            java.lang.String r4 = "otherNode"
            kotlin.jvm.internal.l.g(r1, r4)
            if (r0 != r1) goto L1b
            int r1 = r0.b()
            int r2 = r3.f12591a
            int r2 = r2 + r1
            r3.f12591a = r2
            return r0
        L1b:
            r4 = 2
            r5 = 30
            r10 = 0
            if (r2 <= r5) goto L99
            H1.n r2 = r9.f11279b
            java.lang.Object[] r5 = r0.f11303d
            int r6 = r5.length
            java.lang.Object[] r7 = r1.f11303d
            int r7 = r7.length
            int r6 = r6 + r7
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r6)
            java.lang.String r6 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            java.lang.Object[] r7 = r0.f11303d
            int r7 = r7.length
            java.lang.Object[] r8 = r1.f11303d
            int r8 = r8.length
            ui.f r8 = p425ui.j.n(r10, r8)
            ui.d r4 = p425ui.j.m(r4, r8)
            int r8 = r4.f76976a
            int r9 = r4.f76977b
            int r4 = r4.f76978c
            if (r4 <= 0) goto L4b
            if (r8 <= r9) goto L4f
        L4b:
            if (r4 >= 0) goto L75
            if (r9 > r8) goto L75
        L4f:
            java.lang.Object[] r11 = r1.f11303d
            r11 = r11[r8]
            int r11 = r0.c(r11)
            r12 = -1
            if (r11 == r12) goto L61
            int r11 = r3.f12591a
            int r11 = r11 + 1
            r3.f12591a = r11
            goto L71
        L61:
            java.lang.Object[] r11 = r1.f11303d
            r12 = r11[r8]
            r5[r7] = r12
            int r12 = r7 + 1
            int r13 = r8 + 1
            r11 = r11[r13]
            r5[r12] = r11
            int r7 = r7 + 2
        L71:
            if (r8 == r9) goto L75
            int r8 = r8 + r4
            goto L4f
        L75:
            java.lang.Object[] r3 = r0.f11303d
            int r3 = r3.length
            if (r7 != r3) goto L7c
            goto L241
        L7c:
            java.lang.Object[] r0 = r1.f11303d
            int r0 = r0.length
            if (r7 != r0) goto L83
            goto L248
        L83:
            int r0 = r5.length
            if (r7 != r0) goto L8c
            Kj.s r0 = new Kj.s
            r0.<init>(r10, r10, r5, r2)
            return r0
        L8c:
            Kj.s r0 = new Kj.s
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r5, r7)
            kotlin.jvm.internal.l.f(r1, r6)
            r0.<init>(r10, r10, r1, r2)
            return r0
        L99:
            int r5 = r0.f11301b
            int r6 = r1.f11301b
            r5 = r5 | r6
            int r6 = r0.f11300a
            int r7 = r1.f11300a
            r8 = r6 ^ r7
            int r11 = ~r5
            r8 = r8 & r11
            r6 = r6 & r7
            r11 = r8
        La8:
            if (r6 == 0) goto Lcb
            int r7 = java.lang.Integer.lowestOneBit(r6)
            int r8 = r0.f(r7)
            java.lang.Object[] r12 = r0.f11303d
            r8 = r12[r8]
            int r12 = r1.f(r7)
            java.lang.Object[] r13 = r1.f11303d
            r12 = r13[r12]
            boolean r8 = kotlin.jvm.internal.l.c(r8, r12)
            if (r8 == 0) goto Lc8
            r8 = r11 | r7
            r11 = r8
            goto Lc9
        Lc8:
            r5 = r5 | r7
        Lc9:
            r6 = r6 ^ r7
            goto La8
        Lcb:
            r6 = r5 & r11
            if (r6 != 0) goto L24a
            H1.n r6 = r9.f11279b
            H1.n r7 = r0.f11302c
            boolean r6 = kotlin.jvm.internal.l.c(r7, r6)
            if (r6 == 0) goto Le3
            int r6 = r0.f11300a
            if (r6 != r11) goto Le3
            int r6 = r0.f11301b
            if (r6 != r5) goto Le3
            r12 = r0
            goto Lf6
        Le3:
            int r6 = java.lang.Integer.bitCount(r11)
            int r6 = r6 * r4
            int r4 = java.lang.Integer.bitCount(r5)
            int r4 = r4 + r6
            java.lang.Object[] r4 = new java.lang.Object[r4]
            Kj.s r6 = new Kj.s
            r7 = 0
            r6.<init>(r11, r5, r4, r7)
            r12 = r6
        Lf6:
            r13 = r5
            r14 = r10
        Lf8:
            if (r13 == 0) goto L1f3
            int r15 = java.lang.Integer.lowestOneBit(r13)
            java.lang.Object[] r4 = r12.f11303d
            int r5 = r4.length
            int r5 = r5 + (-1)
            int r16 = r5 - r14
            boolean r5 = r0.j(r15)
            if (r5 == 0) goto L16c
            int r5 = r0.u(r15)
            Kj.s r5 = r0.t(r5)
            boolean r6 = r1.j(r15)
            if (r6 == 0) goto L12b
            int r6 = r1.u(r15)
            Kj.s r6 = r1.t(r6)
            int r7 = r2 + 5
            Kj.s r5 = r5.n(r6, r7, r3, r9)
            r17 = r4
            goto L1eb
        L12b:
            boolean r6 = r1.i(r15)
            if (r6 == 0) goto L167
            int r6 = r1.f(r15)
            java.lang.Object[] r7 = r1.f11303d
            r7 = r7[r6]
            java.lang.Object r6 = r1.w(r6)
            int r8 = r9.f11283f
            if (r7 == 0) goto L146
            int r17 = r7.hashCode()
            goto L148
        L146:
            r17 = r10
        L148:
            r18 = r8
            int r8 = r2 + 5
            r10 = r17
            r17 = r4
            r4 = r5
            r5 = r10
            r10 = r7
            r7 = r6
            r6 = r10
            r10 = r18
            Kj.s r5 = r4.m(r5, r6, r7, r8, r9)
            int r4 = r9.f11283f
            if (r4 != r10) goto L1eb
            int r4 = r3.f12591a
            int r4 = r4 + 1
            r3.f12591a = r4
            goto L1eb
        L167:
            r17 = r4
            r4 = r5
            goto L1eb
        L16c:
            r17 = r4
            boolean r4 = r1.j(r15)
            if (r4 == 0) goto L1b3
            int r4 = r1.u(r15)
            Kj.s r4 = r1.t(r4)
            boolean r5 = r0.i(r15)
            if (r5 == 0) goto L1a0
            int r5 = r0.f(r15)
            java.lang.Object[] r6 = r0.f11303d
            r6 = r6[r5]
            if (r6 == 0) goto L191
            int r7 = r6.hashCode()
            goto L192
        L191:
            r7 = 0
        L192:
            int r8 = r2 + 5
            boolean r7 = r4.d(r7, r8, r6)
            if (r7 == 0) goto L1a2
            int r5 = r3.f12591a
            int r5 = r5 + 1
            r3.f12591a = r5
        L1a0:
            r5 = r4
            goto L1eb
        L1a2:
            java.lang.Object r7 = r0.w(r5)
            if (r6 == 0) goto L1ad
            int r5 = r6.hashCode()
            goto L1ae
        L1ad:
            r5 = 0
        L1ae:
            Kj.s r5 = r4.m(r5, r6, r7, r8, r9)
            goto L1eb
        L1b3:
            int r4 = r0.f(r15)
            java.lang.Object[] r5 = r0.f11303d
            r20 = r5[r4]
            java.lang.Object r21 = r0.w(r4)
            int r4 = r1.f(r15)
            java.lang.Object[] r5 = r1.f11303d
            r23 = r5[r4]
            java.lang.Object r24 = r1.w(r4)
            if (r20 == 0) goto L1d4
            int r4 = r20.hashCode()
            r19 = r4
            goto L1d6
        L1d4:
            r19 = 0
        L1d6:
            if (r23 == 0) goto L1df
            int r4 = r23.hashCode()
            r22 = r4
            goto L1e1
        L1df:
            r22 = 0
        L1e1:
            int r25 = r2 + 5
            H1.n r4 = r9.f11279b
            r26 = r4
            Kj.s r5 = k(r19, r20, r21, r22, r23, r24, r25, r26)
        L1eb:
            r17[r16] = r5
            int r14 = r14 + 1
            r13 = r13 ^ r15
            r10 = 0
            goto Lf8
        L1f3:
            r10 = 0
        L1f4:
            if (r11 == 0) goto L23b
            int r2 = java.lang.Integer.lowestOneBit(r11)
            int r4 = r10 * 2
            boolean r5 = r1.i(r2)
            if (r5 != 0) goto L217
            int r5 = r0.f(r2)
            java.lang.Object[] r6 = r12.f11303d
            java.lang.Object[] r7 = r0.f11303d
            r7 = r7[r5]
            r6[r4] = r7
            int r4 = r4 + 1
            java.lang.Object r5 = r0.w(r5)
            r6[r4] = r5
            goto L237
        L217:
            int r5 = r1.f(r2)
            java.lang.Object[] r6 = r12.f11303d
            java.lang.Object[] r7 = r1.f11303d
            r7 = r7[r5]
            r6[r4] = r7
            int r4 = r4 + 1
            java.lang.Object r5 = r1.w(r5)
            r6[r4] = r5
            boolean r4 = r0.i(r2)
            if (r4 == 0) goto L237
            int r4 = r3.f12591a
            int r4 = r4 + 1
            r3.f12591a = r4
        L237:
            int r10 = r10 + 1
            r11 = r11 ^ r2
            goto L1f4
        L23b:
            boolean r2 = r0.e(r12)
            if (r2 == 0) goto L242
        L241:
            return r0
        L242:
            boolean r0 = r1.e(r12)
            if (r0 == 0) goto L249
        L248:
            return r1
        L249:
            return r12
        L24a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Check failed."
            r0.<init>(r1)
            throw r0
    }

    public final Kj.s<K, V> o(int r9, K r10, int r11, Kj.e<K, V> r12) {
            r8 = this;
            r0 = 1
            int r1 = com.apple.android.music.library3.Q0.A(r9, r11)
            int r6 = r0 << r1
            boolean r0 = r8.i(r6)
            if (r0 == 0) goto L22
            int r9 = r8.f(r6)
            java.lang.Object[] r11 = r8.f11303d
            r11 = r11[r9]
            boolean r10 = kotlin.jvm.internal.l.c(r10, r11)
            if (r10 == 0) goto L20
            Kj.s r8 = r8.q(r9, r6, r12)
            return r8
        L20:
            r2 = r8
            goto L52
        L22:
            boolean r0 = r8.j(r6)
            if (r0 == 0) goto L20
            int r5 = r8.u(r6)
            Kj.s r3 = r8.t(r5)
            r0 = 30
            if (r11 != r0) goto L43
            int r9 = r3.c(r10)
            r10 = -1
            if (r9 == r10) goto L40
            Kj.s r9 = r3.l(r9, r12)
            goto L41
        L40:
            r9 = r3
        L41:
            r4 = r9
            goto L4a
        L43:
            int r11 = r11 + 5
            Kj.s r9 = r3.o(r9, r10, r11, r12)
            goto L41
        L4a:
            H1.n r7 = r12.f11279b
            r2 = r8
            Kj.s r8 = r2.r(r3, r4, r5, r6, r7)
            return r8
        L52:
            return r2
    }

    public final Kj.s<K, V> p(int r8, K r9, V r10, int r11, Kj.e<K, V> r12) {
            r7 = this;
            r0 = 1
            int r1 = com.apple.android.music.library3.Q0.A(r8, r11)
            int r0 = r0 << r1
            boolean r1 = r7.i(r0)
            if (r1 == 0) goto L29
            int r8 = r7.f(r0)
            java.lang.Object[] r11 = r7.f11303d
            r11 = r11[r8]
            boolean r9 = kotlin.jvm.internal.l.c(r9, r11)
            if (r9 == 0) goto L68
            java.lang.Object r9 = r7.w(r8)
            boolean r9 = kotlin.jvm.internal.l.c(r10, r9)
            if (r9 == 0) goto L68
            Kj.s r7 = r7.q(r8, r0, r12)
            return r7
        L29:
            boolean r1 = r7.j(r0)
            if (r1 == 0) goto L68
            r4 = r10
            int r10 = r7.u(r0)
            Kj.s r1 = r7.t(r10)
            r2 = 30
            if (r11 != r2) goto L56
            int r8 = r1.c(r9)
            r9 = -1
            if (r8 == r9) goto L52
            java.lang.Object r9 = r1.w(r8)
            boolean r9 = kotlin.jvm.internal.l.c(r4, r9)
            if (r9 == 0) goto L52
            Kj.s r8 = r1.l(r8, r12)
            goto L53
        L52:
            r8 = r1
        L53:
            r6 = r12
        L54:
            r9 = r8
            goto L60
        L56:
            int r5 = r11 + 5
            r2 = r8
            r3 = r9
            r6 = r12
            Kj.s r8 = r1.p(r2, r3, r4, r5, r6)
            goto L54
        L60:
            H1.n r12 = r6.f11279b
            r11 = r0
            r8 = r1
            Kj.s r7 = r7.r(r8, r9, r10, r11, r12)
        L68:
            return r7
    }

    public final Kj.s<K, V> q(int r4, int r5, Kj.e<K, V> r6) {
            r3 = this;
            int r0 = r6.f11283f
            int r0 = r0 + (-1)
            r6.i(r0)
            java.lang.Object r0 = r3.w(r4)
            r6.f11281d = r0
            java.lang.Object[] r0 = r3.f11303d
            int r1 = r0.length
            r2 = 2
            if (r1 != r2) goto L15
            r3 = 0
            return r3
        L15:
            H1.n r1 = r6.f11279b
            H1.n r2 = r3.f11302c
            if (r2 != r1) goto L27
            java.lang.Object[] r4 = com.apple.android.music.library3.Q0.d(r4, r0)
            r3.f11303d = r4
            int r4 = r3.f11300a
            r4 = r4 ^ r5
            r3.f11300a = r4
            return r3
        L27:
            java.lang.Object[] r4 = com.apple.android.music.library3.Q0.d(r4, r0)
            Kj.s r0 = new Kj.s
            int r1 = r3.f11300a
            r5 = r5 ^ r1
            int r3 = r3.f11301b
            H1.n r6 = r6.f11279b
            r0.<init>(r5, r3, r4, r6)
            return r0
    }

    public final Kj.s<K, V> r(Kj.s<K, V> r4, Kj.s<K, V> r5, int r6, int r7, H1.n r8) {
            r3 = this;
            if (r5 != 0) goto L3d
            java.lang.Object[] r4 = r3.f11303d
            int r5 = r4.length
            r0 = 1
            if (r5 != r0) goto La
            r3 = 0
            return r3
        La:
            H1.n r5 = r3.f11302c
            r1 = 6
            r2 = 0
            if (r5 != r8) goto L25
            int r5 = r4.length
            int r5 = r5 - r0
            java.lang.Object[] r5 = new java.lang.Object[r5]
            p242la.C5335f0.l(r2, r6, r1, r4, r5)
            int r8 = r6 + 1
            int r0 = r4.length
            p242la.C5335f0.g(r6, r8, r0, r4, r5)
            r3.f11303d = r5
            int r4 = r3.f11301b
            r4 = r4 ^ r7
            r3.f11301b = r4
            return r3
        L25:
            int r5 = r4.length
            int r5 = r5 - r0
            java.lang.Object[] r5 = new java.lang.Object[r5]
            p242la.C5335f0.l(r2, r6, r1, r4, r5)
            int r0 = r6 + 1
            int r1 = r4.length
            p242la.C5335f0.g(r6, r0, r1, r4, r5)
            Kj.s r4 = new Kj.s
            int r6 = r3.f11300a
            int r3 = r3.f11301b
            r3 = r3 ^ r7
            r4.<init>(r6, r3, r5, r8)
            return r4
        L3d:
            if (r4 == r5) goto L43
            Kj.s r3 = r3.s(r6, r5, r8)
        L43:
            return r3
    }

    public final Kj.s<K, V> s(int r4, Kj.s<K, V> r5, H1.n r6) {
            r3 = this;
            H1.n r0 = r5.f11302c
            java.lang.Object[] r0 = r3.f11303d
            int r1 = r0.length
            r2 = 1
            if (r1 != r2) goto L17
            java.lang.Object[] r1 = r5.f11303d
            int r1 = r1.length
            r2 = 2
            if (r1 != r2) goto L17
            int r1 = r5.f11301b
            if (r1 != 0) goto L17
            int r3 = r3.f11301b
            r5.f11300a = r3
            return r5
        L17:
            H1.n r1 = r3.f11302c
            if (r1 != r6) goto L1e
            r0[r4] = r5
            return r3
        L1e:
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r0[r4] = r5
            Kj.s r4 = new Kj.s
            int r5 = r3.f11300a
            int r3 = r3.f11301b
            r4.<init>(r5, r3, r0, r6)
            return r4
    }

    public final Kj.s<K, V> t(int r1) {
            r0 = this;
            java.lang.Object[] r0 = r0.f11303d
            r0 = r0[r1]
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of kotlinx.collections.immutable.implementations.immutableMap.TrieNode>"
            kotlin.jvm.internal.l.e(r0, r1)
            Kj.s r0 = (Kj.s) r0
            return r0
    }

    public final int u(int r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.f11303d
            int r0 = r0.length
            int r0 = r0 + (-1)
            int r1 = r1.f11301b
            int r2 = r2 + (-1)
            r1 = r1 & r2
            int r1 = java.lang.Integer.bitCount(r1)
            int r0 = r0 - r1
            return r0
    }

    public final Kj.s.a v(int r12, int r13, java.lang.Object r14, java.lang.Object r15) {
            r11 = this;
            int r0 = com.apple.android.music.library3.Q0.A(r12, r13)
            r1 = 1
            int r4 = r1 << r0
            boolean r0 = r11.i(r4)
            r2 = 0
            java.lang.String r3 = "copyOf(...)"
            r10 = 0
            if (r0 == 0) goto L60
            r0 = r3
            int r3 = r11.f(r4)
            java.lang.Object[] r5 = r11.f11303d
            r5 = r5[r3]
            boolean r5 = kotlin.jvm.internal.l.c(r14, r5)
            if (r5 == 0) goto L44
            java.lang.Object r12 = r11.w(r3)
            if (r12 != r15) goto L28
            goto Lba
        L28:
            java.lang.Object[] r12 = r11.f11303d
            int r13 = r12.length
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r12, r13)
            kotlin.jvm.internal.l.f(r12, r0)
            int r3 = r3 + r1
            r12[r3] = r15
            Kj.s r13 = new Kj.s
            int r14 = r11.f11300a
            int r11 = r11.f11301b
            r13.<init>(r14, r11, r12, r10)
            Kj.s$a r11 = new Kj.s$a
            r11.<init>(r13, r2)
            return r11
        L44:
            r9 = 0
            r2 = r11
            r5 = r12
            r8 = r13
            r6 = r14
            r7 = r15
            java.lang.Object[] r11 = r2.a(r3, r4, r5, r6, r7, r8, r9)
            r12 = r2
            Kj.s r13 = new Kj.s
            int r14 = r12.f11300a
            r14 = r14 ^ r4
            int r12 = r12.f11301b
            r12 = r12 | r4
            r13.<init>(r14, r12, r11, r10)
            Kj.s$a r11 = new Kj.s$a
            r11.<init>(r13, r1)
            return r11
        L60:
            r5 = r12
            r8 = r13
            r6 = r14
            r7 = r15
            r0 = r3
            r12 = r11
            boolean r11 = r12.j(r4)
            if (r11 == 0) goto L11a
            int r11 = r12.u(r4)
            Kj.s r13 = r12.t(r11)
            r14 = 30
            if (r8 != r14) goto Lb2
            int r14 = r13.c(r6)
            r15 = -1
            if (r14 == r15) goto L9f
            java.lang.Object r15 = r13.w(r14)
            if (r7 != r15) goto L87
            r13 = r10
            goto Laf
        L87:
            java.lang.Object[] r13 = r13.f11303d
            int r15 = r13.length
            java.lang.Object[] r13 = java.util.Arrays.copyOf(r13, r15)
            kotlin.jvm.internal.l.f(r13, r0)
            int r14 = r14 + r1
            r13[r14] = r7
            Kj.s r14 = new Kj.s
            r14.<init>(r2, r2, r13, r10)
            Kj.s$a r13 = new Kj.s$a
            r13.<init>(r14, r2)
            goto Laf
        L9f:
            java.lang.Object[] r13 = r13.f11303d
            java.lang.Object[] r13 = com.apple.android.music.library3.Q0.b(r13, r2, r6, r7)
            Kj.s r14 = new Kj.s
            r14.<init>(r2, r2, r13, r10)
            Kj.s$a r13 = new Kj.s$a
            r13.<init>(r14, r1)
        Laf:
            if (r13 != 0) goto Lbb
            goto Lba
        Lb2:
            int r14 = r8 + 5
            Kj.s$a r13 = r13.v(r5, r14, r6, r7)
            if (r13 != 0) goto Lbb
        Lba:
            return r10
        Lbb:
            Kj.s<K, V> r14 = r13.f11304a
            java.lang.Object[] r15 = r14.f11303d
            int r3 = r15.length
            r5 = 2
            if (r3 != r5) goto L102
            int r3 = r14.f11301b
            if (r3 != 0) goto L102
            java.lang.Object[] r3 = r12.f11303d
            int r3 = r3.length
            if (r3 != r1) goto Ld1
            int r11 = r12.f11301b
            r14.f11300a = r11
            goto L117
        Ld1:
            int r14 = r12.f(r4)
            java.lang.Object[] r3 = r12.f11303d
            r2 = r15[r2]
            r15 = r15[r1]
            int r5 = r3.length
            int r5 = r5 + r1
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r3, r5)
            kotlin.jvm.internal.l.f(r5, r0)
            int r0 = r11 + 2
            int r6 = r11 + 1
            int r3 = r3.length
            p242la.C5335f0.g(r0, r6, r3, r5, r5)
            int r0 = r14 + 2
            p242la.C5335f0.g(r0, r14, r11, r5, r5)
            r5[r14] = r2
            int r14 = r14 + r1
            r5[r14] = r15
            Kj.s r14 = new Kj.s
            int r11 = r12.f11300a
            r11 = r11 ^ r4
            int r12 = r12.f11301b
            r12 = r12 ^ r4
            r14.<init>(r11, r12, r5, r10)
            goto L117
        L102:
            java.lang.Object[] r15 = r12.f11303d
            int r1 = r15.length
            java.lang.Object[] r15 = java.util.Arrays.copyOf(r15, r1)
            kotlin.jvm.internal.l.f(r15, r0)
            r15[r11] = r14
            Kj.s r14 = new Kj.s
            int r11 = r12.f11300a
            int r12 = r12.f11301b
            r14.<init>(r11, r12, r15, r10)
        L117:
            r13.f11304a = r14
            return r13
        L11a:
            int r11 = r12.f(r4)
            java.lang.Object[] r13 = r12.f11303d
            java.lang.Object[] r11 = com.apple.android.music.library3.Q0.b(r13, r11, r6, r7)
            Kj.s r13 = new Kj.s
            int r14 = r12.f11300a
            r14 = r14 | r4
            int r12 = r12.f11301b
            r13.<init>(r14, r12, r11, r10)
            Kj.s$a r11 = new Kj.s$a
            r11.<init>(r13, r1)
            return r11
    }

    public final V w(int r1) {
            r0 = this;
            java.lang.Object[] r0 = r0.f11303d
            int r1 = r1 + 1
            r0 = r0[r1]
            return r0
    }
}
