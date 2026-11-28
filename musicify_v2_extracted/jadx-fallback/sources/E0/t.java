package E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final E0.t f3036e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bh.b f3039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Object[] f3040d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public E0.t<K, V> f3041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3042b;

        public a(E0.t<K, V> r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f3041a = r1
                r0.f3042b = r2
                return
        }
    }

    static {
            E0.t r0 = new E0.t
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r3 = 0
            r0.<init>(r1, r1, r2, r3)
            E0.t.f3036e = r0
            return
    }

    public t(int r1, int r2, java.lang.Object[] r3, Bh.b r4) {
            r0 = this;
            r0.<init>()
            r0.f3037a = r1
            r0.f3038b = r2
            r0.f3039c = r4
            r0.f3040d = r3
            return
    }

    public static E0.t j(int r11, java.lang.Object r12, java.lang.Object r13, int r14, java.lang.Object r15, java.lang.Object r16, int r17, Bh.b r18) {
            r5 = r16
            r0 = r17
            r7 = r18
            r1 = 30
            r8 = 0
            if (r0 <= r1) goto L15
            E0.t r11 = new E0.t
            java.lang.Object[] r12 = new java.lang.Object[]{r12, r13, r15, r5}
            r11.<init>(r8, r8, r12, r7)
            return r11
        L15:
            int r9 = E0.x.o(r11, r0)
            int r1 = E0.x.o(r14, r0)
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
            E0.t r11 = new E0.t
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
            E0.t r11 = j(r0, r1, r2, r3, r4, r5, r6, r7)
            E0.t r12 = new E0.t
            int r13 = r10 << r9
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            r12.<init>(r8, r13, r11, r7)
            return r12
    }

    public final java.lang.Object[] a(int r10, int r11, int r12, K r13, V r14, int r15, Bh.b r16) {
            r9 = this;
            java.lang.Object[] r0 = r9.f3040d
            r2 = r0[r10]
            r0 = 0
            if (r2 == 0) goto Lc
            int r1 = r2.hashCode()
            goto Ld
        Lc:
            r1 = r0
        Ld:
            java.lang.Object r3 = r9.x(r10)
            int r7 = r15 + 5
            r4 = r12
            r5 = r13
            r6 = r14
            r8 = r16
            E0.t r12 = j(r1, r2, r3, r4, r5, r6, r7, r8)
            int r11 = r9.t(r11)
            int r13 = r11 + 1
            java.lang.Object[] r9 = r9.f3040d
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
            int r0 = r4.f3038b
            if (r0 != 0) goto La
            java.lang.Object[] r4 = r4.f3040d
            int r4 = r4.length
            int r4 = r4 / 2
            return r4
        La:
            int r0 = r4.f3037a
            int r0 = java.lang.Integer.bitCount(r0)
            int r1 = r0 * 2
            java.lang.Object[] r2 = r4.f3040d
            int r2 = r2.length
        L15:
            if (r1 >= r2) goto L23
            E0.t r3 = r4.s(r1)
            int r3 = r3.b()
            int r0 = r0 + r3
            int r1 = r1 + 1
            goto L15
        L23:
            return r0
    }

    public final boolean c(K r6) {
            r5 = this;
            java.lang.Object[] r0 = r5.f3040d
            int r0 = r0.length
            r1 = 0
            ui.f r0 = p425ui.j.n(r1, r0)
            r2 = 2
            ui.d r0 = p425ui.j.m(r2, r0)
            int r2 = r0.f76976a
            int r3 = r0.f76977b
            int r0 = r0.f76978c
            if (r0 <= 0) goto L17
            if (r2 <= r3) goto L1b
        L17:
            if (r0 >= 0) goto L2b
            if (r3 > r2) goto L2b
        L1b:
            java.lang.Object[] r4 = r5.f3040d
            r4 = r4[r2]
            boolean r4 = kotlin.jvm.internal.l.c(r6, r4)
            if (r4 == 0) goto L27
            r5 = 1
            return r5
        L27:
            if (r2 == r3) goto L2b
            int r2 = r2 + r0
            goto L1b
        L2b:
            return r1
    }

    public final boolean d(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            r0 = 1
            int r1 = E0.x.o(r3, r4)
            int r0 = r0 << r1
            boolean r1 = r2.h(r0)
            if (r1 == 0) goto L19
            int r3 = r2.f(r0)
            java.lang.Object[] r2 = r2.f3040d
            r2 = r2[r3]
            boolean r2 = kotlin.jvm.internal.l.c(r5, r2)
            return r2
        L19:
            boolean r1 = r2.i(r0)
            if (r1 == 0) goto L37
            int r0 = r2.t(r0)
            E0.t r2 = r2.s(r0)
            r0 = 30
            if (r4 != r0) goto L30
            boolean r2 = r2.c(r5)
            return r2
        L30:
            int r4 = r4 + 5
            boolean r2 = r2.d(r3, r4, r5)
            return r2
        L37:
            r2 = 0
            return r2
    }

    public final boolean e(E0.t<K, V> r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            int r1 = r6.f3038b
            int r2 = r7.f3038b
            r3 = 0
            if (r1 == r2) goto Lc
            return r3
        Lc:
            int r1 = r6.f3037a
            int r2 = r7.f3037a
            if (r1 == r2) goto L13
            return r3
        L13:
            java.lang.Object[] r1 = r6.f3040d
            int r1 = r1.length
            r2 = r3
        L17:
            if (r2 >= r1) goto L27
            java.lang.Object[] r4 = r6.f3040d
            r4 = r4[r2]
            java.lang.Object[] r5 = r7.f3040d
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
            int r0 = r0.f3037a
            int r1 = r1 + (-1)
            r0 = r0 & r1
            int r0 = java.lang.Integer.bitCount(r0)
            int r0 = r0 * 2
            return r0
    }

    public final java.lang.Object g(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            r0 = 1
            int r1 = E0.x.o(r3, r4)
            int r0 = r0 << r1
            boolean r1 = r2.h(r0)
            if (r1 == 0) goto L1f
            int r3 = r2.f(r0)
            java.lang.Object[] r4 = r2.f3040d
            r4 = r4[r3]
            boolean r4 = kotlin.jvm.internal.l.c(r5, r4)
            if (r4 == 0) goto L66
            java.lang.Object r2 = r2.x(r3)
            return r2
        L1f:
            boolean r1 = r2.i(r0)
            if (r1 == 0) goto L66
            int r0 = r2.t(r0)
            E0.t r2 = r2.s(r0)
            r0 = 30
            if (r4 != r0) goto L5f
            java.lang.Object[] r3 = r2.f3040d
            int r3 = r3.length
            r4 = 0
            ui.f r3 = p425ui.j.n(r4, r3)
            r4 = 2
            ui.d r3 = p425ui.j.m(r4, r3)
            int r4 = r3.f76976a
            int r0 = r3.f76977b
            int r3 = r3.f76978c
            if (r3 <= 0) goto L48
            if (r4 <= r0) goto L4c
        L48:
            if (r3 >= 0) goto L66
            if (r0 > r4) goto L66
        L4c:
            java.lang.Object[] r1 = r2.f3040d
            r1 = r1[r4]
            boolean r1 = kotlin.jvm.internal.l.c(r5, r1)
            if (r1 == 0) goto L5b
            java.lang.Object r2 = r2.x(r4)
            return r2
        L5b:
            if (r4 == r0) goto L66
            int r4 = r4 + r3
            goto L4c
        L5f:
            int r4 = r4 + 5
            java.lang.Object r2 = r2.g(r3, r4, r5)
            return r2
        L66:
            r2 = 0
            return r2
    }

    public final boolean h(int r1) {
            r0 = this;
            int r0 = r0.f3037a
            r0 = r0 & r1
            if (r0 == 0) goto L7
            r0 = 1
            return r0
        L7:
            r0 = 0
            return r0
    }

    public final boolean i(int r1) {
            r0 = this;
            int r0 = r0.f3038b
            r0 = r0 & r1
            if (r0 == 0) goto L7
            r0 = 1
            return r0
        L7:
            r0 = 0
            return r0
    }

    public final E0.t<K, V> k(int r4, E0.f<K, V> r5) {
            r3 = this;
            int r0 = r5.f3024f
            int r0 = r0 + (-1)
            r5.h(r0)
            java.lang.Object r0 = r3.x(r4)
            r5.f3022d = r0
            java.lang.Object[] r0 = r3.f3040d
            int r1 = r0.length
            r2 = 2
            if (r1 != r2) goto L15
            r3 = 0
            return r3
        L15:
            Bh.b r1 = r5.f3020b
            Bh.b r2 = r3.f3039c
            if (r2 != r1) goto L22
            java.lang.Object[] r4 = E0.x.i(r4, r0)
            r3.f3040d = r4
            return r3
        L22:
            java.lang.Object[] r3 = E0.x.i(r4, r0)
            E0.t r4 = new E0.t
            Bh.b r5 = r5.f3020b
            r0 = 0
            r4.<init>(r0, r0, r3, r5)
            return r4
    }

    public final E0.t<K, V> l(int r11, K r12, V r13, int r14, E0.f<K, V> r15) {
            r10 = this;
            int r0 = E0.x.o(r11, r14)
            r1 = 1
            int r4 = r1 << r0
            boolean r0 = r10.h(r4)
            java.lang.String r2 = "copyOf(...)"
            Bh.b r3 = r10.f3039c
            if (r0 == 0) goto L8d
            r0 = r3
            int r3 = r10.f(r4)
            java.lang.Object[] r5 = r10.f3040d
            r5 = r5[r3]
            boolean r5 = kotlin.jvm.internal.l.c(r12, r5)
            if (r5 == 0) goto L57
            java.lang.Object r11 = r10.x(r3)
            r15.f3022d = r11
            java.lang.Object r11 = r10.x(r3)
            if (r11 != r13) goto L2f
            r11 = r10
            goto L11c
        L2f:
            Bh.b r11 = r15.f3020b
            if (r0 != r11) goto L39
            java.lang.Object[] r11 = r10.f3040d
            int r3 = r3 + r1
            r11[r3] = r13
            return r10
        L39:
            int r11 = r15.f3023e
            int r11 = r11 + r1
            r15.f3023e = r11
            java.lang.Object[] r11 = r10.f3040d
            int r12 = r11.length
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r12)
            kotlin.jvm.internal.l.f(r11, r2)
            int r3 = r3 + r1
            r11[r3] = r13
            E0.t r12 = new E0.t
            int r13 = r10.f3037a
            int r10 = r10.f3038b
            Bh.b r14 = r15.f3020b
            r12.<init>(r13, r10, r11, r14)
            return r12
        L57:
            int r2 = r15.f3024f
            int r2 = r2 + r1
            r15.h(r2)
            Bh.b r9 = r15.f3020b
            if (r0 != r9) goto L77
            r2 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            java.lang.Object[] r10 = r2.a(r3, r4, r5, r6, r7, r8, r9)
            r2.f3040d = r10
            int r10 = r2.f3037a
            r10 = r10 ^ r4
            r2.f3037a = r10
            int r10 = r2.f3038b
            r10 = r10 | r4
            r2.f3038b = r10
            return r2
        L77:
            r2 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            java.lang.Object[] r10 = r2.a(r3, r4, r5, r6, r7, r8, r9)
            r11 = r2
            E0.t r12 = new E0.t
            int r13 = r11.f3037a
            r13 = r13 ^ r4
            int r11 = r11.f3038b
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
            boolean r10 = r11.i(r4)
            if (r10 == 0) goto L124
            int r10 = r11.t(r4)
            E0.t r0 = r11.s(r10)
            r12 = 30
            if (r8 != r12) goto L110
            java.lang.Object[] r12 = r0.f3040d
            int r12 = r12.length
            r13 = 0
            ui.f r12 = p425ui.j.n(r13, r12)
            r14 = 2
            ui.d r12 = p425ui.j.m(r14, r12)
            int r14 = r12.f76976a
            int r3 = r12.f76977b
            int r12 = r12.f76978c
            if (r12 <= 0) goto Lbc
            if (r14 <= r3) goto Lc0
        Lbc:
            if (r12 >= 0) goto Lfb
            if (r3 > r14) goto Lfb
        Lc0:
            java.lang.Object[] r4 = r0.f3040d
            r4 = r4[r14]
            boolean r4 = kotlin.jvm.internal.l.c(r6, r4)
            if (r4 == 0) goto Lf7
            java.lang.Object r12 = r0.x(r14)
            r15.f3022d = r12
            Bh.b r12 = r15.f3020b
            Bh.b r3 = r0.f3039c
            if (r3 != r12) goto Ldd
            java.lang.Object[] r12 = r0.f3040d
            int r14 = r14 + r1
            r12[r14] = r7
            r14 = r0
            goto L10e
        Ldd:
            int r12 = r15.f3023e
            int r12 = r12 + r1
            r15.f3023e = r12
            java.lang.Object[] r12 = r0.f3040d
            int r3 = r12.length
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r12, r3)
            kotlin.jvm.internal.l.f(r12, r2)
            int r14 = r14 + r1
            r12[r14] = r7
            E0.t r14 = new E0.t
            Bh.b r1 = r15.f3020b
            r14.<init>(r13, r13, r12, r1)
            goto L10e
        Lf7:
            if (r14 == r3) goto Lfb
            int r14 = r14 + r12
            goto Lc0
        Lfb:
            int r12 = r15.f3024f
            int r12 = r12 + r1
            r15.h(r12)
            java.lang.Object[] r12 = r0.f3040d
            java.lang.Object[] r12 = E0.x.h(r12, r13, r6, r7)
            E0.t r14 = new E0.t
            Bh.b r1 = r15.f3020b
            r14.<init>(r13, r13, r12, r1)
        L10e:
            r5 = r15
            goto L11a
        L110:
            int r4 = r8 + 5
            r1 = r5
            r2 = r6
            r3 = r7
            r5 = r15
            E0.t r14 = r0.l(r1, r2, r3, r4, r5)
        L11a:
            if (r0 != r14) goto L11d
        L11c:
            return r11
        L11d:
            Bh.b r12 = r5.f3020b
            E0.t r10 = r11.r(r10, r14, r12)
            return r10
        L124:
            r5 = r15
            int r10 = r5.f3024f
            int r10 = r10 + r1
            r5.h(r10)
            Bh.b r10 = r5.f3020b
            int r12 = r11.f(r4)
            if (r0 != r10) goto L141
            java.lang.Object[] r10 = r11.f3040d
            java.lang.Object[] r10 = E0.x.h(r10, r12, r6, r7)
            r11.f3040d = r10
            int r10 = r11.f3037a
            r10 = r10 | r4
            r11.f3037a = r10
            return r11
        L141:
            java.lang.Object[] r13 = r11.f3040d
            java.lang.Object[] r12 = E0.x.h(r13, r12, r6, r7)
            E0.t r13 = new E0.t
            int r14 = r11.f3037a
            r14 = r14 | r4
            int r11 = r11.f3038b
            r13.<init>(r14, r11, r12, r10)
            return r13
    }

    public final E0.t<K, V> m(E0.t<K, V> r28, int r29, G0.a r30, E0.f<K, V> r31) {
            r27 = this;
            r0 = r27
            r1 = r28
            r2 = r29
            r3 = r30
            r9 = r31
            if (r0 != r1) goto L16
            int r1 = r0.b()
            int r2 = r3.f4530a
            int r2 = r2 + r1
            r3.f4530a = r2
            return r0
        L16:
            r4 = 2
            r5 = 30
            r10 = 0
            if (r2 <= r5) goto L94
            Bh.b r2 = r9.f3020b
            int r5 = r1.f3038b
            java.lang.Object[] r5 = r0.f3040d
            int r6 = r5.length
            java.lang.Object[] r7 = r1.f3040d
            int r7 = r7.length
            int r6 = r6 + r7
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r6)
            java.lang.String r6 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            java.lang.Object[] r7 = r0.f3040d
            int r7 = r7.length
            java.lang.Object[] r8 = r1.f3040d
            int r8 = r8.length
            ui.f r8 = p425ui.j.n(r10, r8)
            ui.d r4 = p425ui.j.m(r4, r8)
            int r8 = r4.f76976a
            int r9 = r4.f76977b
            int r4 = r4.f76978c
            if (r4 <= 0) goto L48
            if (r8 <= r9) goto L4c
        L48:
            if (r4 >= 0) goto L71
            if (r9 > r8) goto L71
        L4c:
            java.lang.Object[] r11 = r1.f3040d
            r11 = r11[r8]
            boolean r11 = r0.c(r11)
            if (r11 != 0) goto L67
            java.lang.Object[] r11 = r1.f3040d
            r12 = r11[r8]
            r5[r7] = r12
            int r12 = r7 + 1
            int r13 = r8 + 1
            r11 = r11[r13]
            r5[r12] = r11
            int r7 = r7 + 2
            goto L6d
        L67:
            int r11 = r3.f4530a
            int r11 = r11 + 1
            r3.f4530a = r11
        L6d:
            if (r8 == r9) goto L71
            int r8 = r8 + r4
            goto L4c
        L71:
            java.lang.Object[] r3 = r0.f3040d
            int r3 = r3.length
            if (r7 != r3) goto L78
            goto L242
        L78:
            java.lang.Object[] r0 = r1.f3040d
            int r0 = r0.length
            if (r7 != r0) goto L7e
            return r1
        L7e:
            int r0 = r5.length
            if (r7 != r0) goto L87
            E0.t r0 = new E0.t
            r0.<init>(r10, r10, r5, r2)
            return r0
        L87:
            E0.t r0 = new E0.t
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r5, r7)
            kotlin.jvm.internal.l.f(r1, r6)
            r0.<init>(r10, r10, r1, r2)
            return r0
        L94:
            int r5 = r0.f3038b
            int r6 = r1.f3038b
            r5 = r5 | r6
            int r6 = r0.f3037a
            int r7 = r1.f3037a
            r8 = r6 ^ r7
            int r11 = ~r5
            r8 = r8 & r11
            r6 = r6 & r7
            r11 = r8
        La3:
            if (r6 == 0) goto Lc6
            int r7 = java.lang.Integer.lowestOneBit(r6)
            int r8 = r0.f(r7)
            java.lang.Object[] r12 = r0.f3040d
            r8 = r12[r8]
            int r12 = r1.f(r7)
            java.lang.Object[] r13 = r1.f3040d
            r12 = r13[r12]
            boolean r8 = kotlin.jvm.internal.l.c(r8, r12)
            if (r8 == 0) goto Lc3
            r8 = r11 | r7
            r11 = r8
            goto Lc4
        Lc3:
            r5 = r5 | r7
        Lc4:
            r6 = r6 ^ r7
            goto La3
        Lc6:
            r6 = r5 & r11
            if (r6 != 0) goto Lcb
            goto Ld0
        Lcb:
            java.lang.String r6 = "Check failed."
            p506z0.K0.b(r6)
        Ld0:
            Bh.b r6 = r9.f3020b
            Bh.b r7 = r0.f3039c
            boolean r6 = kotlin.jvm.internal.l.c(r7, r6)
            if (r6 == 0) goto Le4
            int r6 = r0.f3037a
            if (r6 != r11) goto Le4
            int r6 = r0.f3038b
            if (r6 != r5) goto Le4
            r12 = r0
            goto Lf7
        Le4:
            int r6 = java.lang.Integer.bitCount(r11)
            int r6 = r6 * r4
            int r4 = java.lang.Integer.bitCount(r5)
            int r4 = r4 + r6
            java.lang.Object[] r4 = new java.lang.Object[r4]
            E0.t r6 = new E0.t
            r7 = 0
            r6.<init>(r11, r5, r4, r7)
            r12 = r6
        Lf7:
            r13 = r5
            r14 = r10
        Lf9:
            if (r13 == 0) goto L1f4
            int r15 = java.lang.Integer.lowestOneBit(r13)
            java.lang.Object[] r4 = r12.f3040d
            int r5 = r4.length
            int r5 = r5 + (-1)
            int r16 = r5 - r14
            boolean r5 = r0.i(r15)
            if (r5 == 0) goto L16d
            int r5 = r0.t(r15)
            E0.t r5 = r0.s(r5)
            boolean r6 = r1.i(r15)
            if (r6 == 0) goto L12c
            int r6 = r1.t(r15)
            E0.t r6 = r1.s(r6)
            int r7 = r2 + 5
            E0.t r5 = r5.m(r6, r7, r3, r9)
            r17 = r4
            goto L1ec
        L12c:
            boolean r6 = r1.h(r15)
            if (r6 == 0) goto L168
            int r6 = r1.f(r15)
            java.lang.Object[] r7 = r1.f3040d
            r7 = r7[r6]
            java.lang.Object r6 = r1.x(r6)
            int r8 = r9.f3024f
            if (r7 == 0) goto L147
            int r17 = r7.hashCode()
            goto L149
        L147:
            r17 = r10
        L149:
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
            E0.t r5 = r4.l(r5, r6, r7, r8, r9)
            int r4 = r9.f3024f
            if (r4 != r10) goto L1ec
            int r4 = r3.f4530a
            int r4 = r4 + 1
            r3.f4530a = r4
            goto L1ec
        L168:
            r17 = r4
            r4 = r5
            goto L1ec
        L16d:
            r17 = r4
            boolean r4 = r1.i(r15)
            if (r4 == 0) goto L1b4
            int r4 = r1.t(r15)
            E0.t r4 = r1.s(r4)
            boolean r5 = r0.h(r15)
            if (r5 == 0) goto L1a1
            int r5 = r0.f(r15)
            java.lang.Object[] r6 = r0.f3040d
            r6 = r6[r5]
            if (r6 == 0) goto L192
            int r7 = r6.hashCode()
            goto L193
        L192:
            r7 = 0
        L193:
            int r8 = r2 + 5
            boolean r7 = r4.d(r7, r8, r6)
            if (r7 == 0) goto L1a3
            int r5 = r3.f4530a
            int r5 = r5 + 1
            r3.f4530a = r5
        L1a1:
            r5 = r4
            goto L1ec
        L1a3:
            java.lang.Object r7 = r0.x(r5)
            if (r6 == 0) goto L1ae
            int r5 = r6.hashCode()
            goto L1af
        L1ae:
            r5 = 0
        L1af:
            E0.t r5 = r4.l(r5, r6, r7, r8, r9)
            goto L1ec
        L1b4:
            int r4 = r0.f(r15)
            java.lang.Object[] r5 = r0.f3040d
            r20 = r5[r4]
            java.lang.Object r21 = r0.x(r4)
            int r4 = r1.f(r15)
            java.lang.Object[] r5 = r1.f3040d
            r23 = r5[r4]
            java.lang.Object r24 = r1.x(r4)
            if (r20 == 0) goto L1d5
            int r4 = r20.hashCode()
            r19 = r4
            goto L1d7
        L1d5:
            r19 = 0
        L1d7:
            if (r23 == 0) goto L1e0
            int r4 = r23.hashCode()
            r22 = r4
            goto L1e2
        L1e0:
            r22 = 0
        L1e2:
            int r25 = r2 + 5
            Bh.b r4 = r9.f3020b
            r26 = r4
            E0.t r5 = j(r19, r20, r21, r22, r23, r24, r25, r26)
        L1ec:
            r17[r16] = r5
            int r14 = r14 + 1
            r13 = r13 ^ r15
            r10 = 0
            goto Lf9
        L1f4:
            r10 = 0
        L1f5:
            if (r11 == 0) goto L23c
            int r2 = java.lang.Integer.lowestOneBit(r11)
            int r4 = r10 * 2
            boolean r5 = r1.h(r2)
            if (r5 != 0) goto L218
            int r5 = r0.f(r2)
            java.lang.Object[] r6 = r12.f3040d
            java.lang.Object[] r7 = r0.f3040d
            r7 = r7[r5]
            r6[r4] = r7
            int r4 = r4 + 1
            java.lang.Object r5 = r0.x(r5)
            r6[r4] = r5
            goto L238
        L218:
            int r5 = r1.f(r2)
            java.lang.Object[] r6 = r12.f3040d
            java.lang.Object[] r7 = r1.f3040d
            r7 = r7[r5]
            r6[r4] = r7
            int r4 = r4 + 1
            java.lang.Object r5 = r1.x(r5)
            r6[r4] = r5
            boolean r4 = r0.h(r2)
            if (r4 == 0) goto L238
            int r4 = r3.f4530a
            int r4 = r4 + 1
            r3.f4530a = r4
        L238:
            int r10 = r10 + 1
            r11 = r11 ^ r2
            goto L1f5
        L23c:
            boolean r2 = r0.e(r12)
            if (r2 == 0) goto L243
        L242:
            return r0
        L243:
            boolean r0 = r1.e(r12)
            if (r0 == 0) goto L24a
            return r1
        L24a:
            return r12
    }

    public final E0.t<K, V> n(int r9, K r10, int r11, E0.f<K, V> r12) {
            r8 = this;
            r0 = 1
            int r1 = E0.x.o(r9, r11)
            int r6 = r0 << r1
            boolean r0 = r8.h(r6)
            if (r0 == 0) goto L22
            int r9 = r8.f(r6)
            java.lang.Object[] r11 = r8.f3040d
            r11 = r11[r9]
            boolean r10 = kotlin.jvm.internal.l.c(r10, r11)
            if (r10 == 0) goto L20
            E0.t r8 = r8.p(r9, r6, r12)
            return r8
        L20:
            r2 = r8
            goto L74
        L22:
            boolean r0 = r8.i(r6)
            if (r0 == 0) goto L20
            int r5 = r8.t(r6)
            E0.t r3 = r8.s(r5)
            r0 = 30
            if (r11 != r0) goto L65
            java.lang.Object[] r9 = r3.f3040d
            int r9 = r9.length
            r11 = 0
            ui.f r9 = p425ui.j.n(r11, r9)
            r11 = 2
            ui.d r9 = p425ui.j.m(r11, r9)
            int r11 = r9.f76976a
            int r0 = r9.f76977b
            int r9 = r9.f76978c
            if (r9 <= 0) goto L4b
            if (r11 <= r0) goto L4f
        L4b:
            if (r9 >= 0) goto L62
            if (r0 > r11) goto L62
        L4f:
            java.lang.Object[] r1 = r3.f3040d
            r1 = r1[r11]
            boolean r1 = kotlin.jvm.internal.l.c(r10, r1)
            if (r1 == 0) goto L5e
            E0.t r9 = r3.k(r11, r12)
            goto L63
        L5e:
            if (r11 == r0) goto L62
            int r11 = r11 + r9
            goto L4f
        L62:
            r9 = r3
        L63:
            r4 = r9
            goto L6c
        L65:
            int r11 = r11 + 5
            E0.t r9 = r3.n(r9, r10, r11, r12)
            goto L63
        L6c:
            Bh.b r7 = r12.f3020b
            r2 = r8
            E0.t r8 = r2.q(r3, r4, r5, r6, r7)
            return r8
        L74:
            return r2
    }

    public final E0.t<K, V> o(int r8, K r9, V r10, int r11, E0.f<K, V> r12) {
            r7 = this;
            r0 = 1
            int r1 = E0.x.o(r8, r11)
            int r0 = r0 << r1
            boolean r1 = r7.h(r0)
            if (r1 == 0) goto L29
            int r8 = r7.f(r0)
            java.lang.Object[] r11 = r7.f3040d
            r11 = r11[r8]
            boolean r9 = kotlin.jvm.internal.l.c(r9, r11)
            if (r9 == 0) goto L8a
            java.lang.Object r9 = r7.x(r8)
            boolean r9 = kotlin.jvm.internal.l.c(r10, r9)
            if (r9 == 0) goto L8a
            E0.t r7 = r7.p(r8, r0, r12)
            return r7
        L29:
            boolean r1 = r7.i(r0)
            if (r1 == 0) goto L8a
            r4 = r10
            int r10 = r7.t(r0)
            E0.t r1 = r7.s(r10)
            r2 = 30
            if (r11 != r2) goto L78
            java.lang.Object[] r8 = r1.f3040d
            int r8 = r8.length
            r11 = 0
            ui.f r8 = p425ui.j.n(r11, r8)
            r11 = 2
            ui.d r8 = p425ui.j.m(r11, r8)
            int r11 = r8.f76976a
            int r2 = r8.f76977b
            int r8 = r8.f76978c
            if (r8 <= 0) goto L53
            if (r11 <= r2) goto L57
        L53:
            if (r8 >= 0) goto L74
            if (r2 > r11) goto L74
        L57:
            java.lang.Object[] r3 = r1.f3040d
            r3 = r3[r11]
            boolean r3 = kotlin.jvm.internal.l.c(r9, r3)
            if (r3 == 0) goto L70
            java.lang.Object r3 = r1.x(r11)
            boolean r3 = kotlin.jvm.internal.l.c(r4, r3)
            if (r3 == 0) goto L70
            E0.t r8 = r1.k(r11, r12)
            goto L75
        L70:
            if (r11 == r2) goto L74
            int r11 = r11 + r8
            goto L57
        L74:
            r8 = r1
        L75:
            r6 = r12
        L76:
            r9 = r8
            goto L82
        L78:
            int r5 = r11 + 5
            r2 = r8
            r3 = r9
            r6 = r12
            E0.t r8 = r1.o(r2, r3, r4, r5, r6)
            goto L76
        L82:
            Bh.b r12 = r6.f3020b
            r11 = r0
            r8 = r1
            E0.t r7 = r7.q(r8, r9, r10, r11, r12)
        L8a:
            return r7
    }

    public final E0.t<K, V> p(int r4, int r5, E0.f<K, V> r6) {
            r3 = this;
            int r0 = r6.f3024f
            int r0 = r0 + (-1)
            r6.h(r0)
            java.lang.Object r0 = r3.x(r4)
            r6.f3022d = r0
            java.lang.Object[] r0 = r3.f3040d
            int r1 = r0.length
            r2 = 2
            if (r1 != r2) goto L15
            r3 = 0
            return r3
        L15:
            Bh.b r1 = r6.f3020b
            Bh.b r2 = r3.f3039c
            if (r2 != r1) goto L27
            java.lang.Object[] r4 = E0.x.i(r4, r0)
            r3.f3040d = r4
            int r4 = r3.f3037a
            r4 = r4 ^ r5
            r3.f3037a = r4
            return r3
        L27:
            java.lang.Object[] r4 = E0.x.i(r4, r0)
            E0.t r0 = new E0.t
            int r1 = r3.f3037a
            r5 = r5 ^ r1
            int r3 = r3.f3038b
            Bh.b r6 = r6.f3020b
            r0.<init>(r5, r3, r4, r6)
            return r0
    }

    public final E0.t<K, V> q(E0.t<K, V> r3, E0.t<K, V> r4, int r5, int r6, Bh.b r7) {
            r2 = this;
            Bh.b r0 = r2.f3039c
            if (r4 != 0) goto L29
            java.lang.Object[] r3 = r2.f3040d
            int r4 = r3.length
            r1 = 1
            if (r4 != r1) goto Lc
            r2 = 0
            return r2
        Lc:
            if (r0 != r7) goto L1a
            java.lang.Object[] r3 = E0.x.j(r5, r3)
            r2.f3040d = r3
            int r3 = r2.f3038b
            r3 = r3 ^ r6
            r2.f3038b = r3
            return r2
        L1a:
            java.lang.Object[] r3 = E0.x.j(r5, r3)
            E0.t r4 = new E0.t
            int r5 = r2.f3037a
            int r2 = r2.f3038b
            r2 = r2 ^ r6
            r4.<init>(r5, r2, r3, r7)
            return r4
        L29:
            if (r0 == r7) goto L2f
            if (r3 == r4) goto L2e
            goto L2f
        L2e:
            return r2
        L2f:
            E0.t r2 = r2.r(r5, r4, r7)
            return r2
    }

    public final E0.t<K, V> r(int r4, E0.t<K, V> r5, Bh.b r6) {
            r3 = this;
            java.lang.Object[] r0 = r3.f3040d
            int r1 = r0.length
            r2 = 1
            if (r1 != r2) goto L15
            java.lang.Object[] r1 = r5.f3040d
            int r1 = r1.length
            r2 = 2
            if (r1 != r2) goto L15
            int r1 = r5.f3038b
            if (r1 != 0) goto L15
            int r3 = r3.f3038b
            r5.f3037a = r3
            return r5
        L15:
            Bh.b r1 = r3.f3039c
            if (r1 != r6) goto L1c
            r0[r4] = r5
            return r3
        L1c:
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r0[r4] = r5
            E0.t r4 = new E0.t
            int r5 = r3.f3037a
            int r3 = r3.f3038b
            r4.<init>(r5, r3, r0, r6)
            return r4
    }

    public final E0.t<K, V> s(int r1) {
            r0 = this;
            java.lang.Object[] r0 = r0.f3040d
            r0 = r0[r1]
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>"
            kotlin.jvm.internal.l.e(r0, r1)
            E0.t r0 = (E0.t) r0
            return r0
    }

    public final int t(int r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.f3040d
            int r0 = r0.length
            int r0 = r0 + (-1)
            int r1 = r1.f3038b
            int r2 = r2 + (-1)
            r1 = r1 & r2
            int r1 = java.lang.Integer.bitCount(r1)
            int r0 = r0 - r1
            return r0
    }

    public final E0.t.a u(int r12, int r13, java.lang.Object r14, java.lang.Object r15) {
            r11 = this;
            int r0 = E0.x.o(r12, r13)
            r1 = 1
            int r4 = r1 << r0
            boolean r0 = r11.h(r4)
            r2 = 0
            java.lang.String r3 = "copyOf(...)"
            r10 = 0
            if (r0 == 0) goto L60
            r0 = r3
            int r3 = r11.f(r4)
            java.lang.Object[] r5 = r11.f3040d
            r5 = r5[r3]
            boolean r5 = kotlin.jvm.internal.l.c(r14, r5)
            if (r5 == 0) goto L44
            java.lang.Object r12 = r11.x(r3)
            if (r12 != r15) goto L28
            goto Ldb
        L28:
            java.lang.Object[] r12 = r11.f3040d
            int r13 = r12.length
            java.lang.Object[] r12 = java.util.Arrays.copyOf(r12, r13)
            kotlin.jvm.internal.l.f(r12, r0)
            int r3 = r3 + r1
            r12[r3] = r15
            E0.t r13 = new E0.t
            int r14 = r11.f3037a
            int r11 = r11.f3038b
            r13.<init>(r14, r11, r12, r10)
            E0.t$a r11 = new E0.t$a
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
            E0.t r13 = new E0.t
            int r14 = r12.f3037a
            r14 = r14 ^ r4
            int r12 = r12.f3038b
            r12 = r12 | r4
            r13.<init>(r14, r12, r11, r10)
            E0.t$a r11 = new E0.t$a
            r11.<init>(r13, r1)
            return r11
        L60:
            r5 = r12
            r8 = r13
            r6 = r14
            r7 = r15
            r0 = r3
            r12 = r11
            boolean r11 = r12.i(r4)
            if (r11 == 0) goto Le5
            int r11 = r12.t(r4)
            E0.t r13 = r12.s(r11)
            r14 = 30
            if (r8 != r14) goto Ld3
            java.lang.Object[] r14 = r13.f3040d
            int r14 = r14.length
            ui.f r14 = p425ui.j.n(r2, r14)
            r15 = 2
            ui.d r14 = p425ui.j.m(r15, r14)
            int r15 = r14.f76976a
            int r3 = r14.f76977b
            int r14 = r14.f76978c
            if (r14 <= 0) goto L8e
            if (r15 <= r3) goto L92
        L8e:
            if (r14 >= 0) goto Lc0
            if (r3 > r15) goto Lc0
        L92:
            java.lang.Object[] r5 = r13.f3040d
            r5 = r5[r15]
            boolean r5 = kotlin.jvm.internal.l.c(r6, r5)
            if (r5 == 0) goto Lbc
            java.lang.Object r14 = r13.x(r15)
            if (r7 != r14) goto La4
            r13 = r10
            goto Ld0
        La4:
            java.lang.Object[] r13 = r13.f3040d
            int r14 = r13.length
            java.lang.Object[] r13 = java.util.Arrays.copyOf(r13, r14)
            kotlin.jvm.internal.l.f(r13, r0)
            int r15 = r15 + r1
            r13[r15] = r7
            E0.t r14 = new E0.t
            r14.<init>(r2, r2, r13, r10)
            E0.t$a r13 = new E0.t$a
            r13.<init>(r14, r2)
            goto Ld0
        Lbc:
            if (r15 == r3) goto Lc0
            int r15 = r15 + r14
            goto L92
        Lc0:
            java.lang.Object[] r13 = r13.f3040d
            java.lang.Object[] r13 = E0.x.h(r13, r2, r6, r7)
            E0.t r14 = new E0.t
            r14.<init>(r2, r2, r13, r10)
            E0.t$a r13 = new E0.t$a
            r13.<init>(r14, r1)
        Ld0:
            if (r13 != 0) goto Ldc
            goto Ldb
        Ld3:
            int r14 = r8 + 5
            E0.t$a r13 = r13.u(r5, r14, r6, r7)
            if (r13 != 0) goto Ldc
        Ldb:
            return r10
        Ldc:
            E0.t<K, V> r14 = r13.f3041a
            E0.t r11 = r12.w(r11, r4, r14)
            r13.f3041a = r11
            return r13
        Le5:
            int r11 = r12.f(r4)
            java.lang.Object[] r13 = r12.f3040d
            java.lang.Object[] r11 = E0.x.h(r13, r11, r6, r7)
            E0.t r13 = new E0.t
            int r14 = r12.f3037a
            r14 = r14 | r4
            int r12 = r12.f3038b
            r13.<init>(r14, r12, r11, r10)
            E0.t$a r11 = new E0.t$a
            r11.<init>(r13, r1)
            return r11
    }

    public final E0.t v(int r10, z0.U0.c r11, int r12) {
            r9 = this;
            int r0 = E0.x.o(r10, r12)
            r1 = 1
            int r0 = r1 << r0
            boolean r2 = r9.h(r0)
            r3 = 2
            r4 = 0
            if (r2 == 0) goto L33
            int r10 = r9.f(r0)
            java.lang.Object[] r12 = r9.f3040d
            r12 = r12[r10]
            boolean r11 = kotlin.jvm.internal.l.c(r11, r12)
            if (r11 == 0) goto La3
            java.lang.Object[] r11 = r9.f3040d
            int r12 = r11.length
            if (r12 != r3) goto L24
            goto L8d
        L24:
            java.lang.Object[] r10 = E0.x.i(r10, r11)
            E0.t r11 = new E0.t
            int r12 = r9.f3037a
            r12 = r12 ^ r0
            int r9 = r9.f3038b
            r11.<init>(r12, r9, r10, r4)
            return r11
        L33:
            boolean r2 = r9.i(r0)
            if (r2 == 0) goto La3
            int r2 = r9.t(r0)
            E0.t r5 = r9.s(r2)
            r6 = 30
            if (r12 != r6) goto L80
            java.lang.Object[] r10 = r5.f3040d
            int r10 = r10.length
            r12 = 0
            ui.f r10 = p425ui.j.n(r12, r10)
            ui.d r10 = p425ui.j.m(r3, r10)
            int r6 = r10.f76976a
            int r7 = r10.f76977b
            int r10 = r10.f76978c
            if (r10 <= 0) goto L5b
            if (r6 <= r7) goto L5f
        L5b:
            if (r10 >= 0) goto L7e
            if (r7 > r6) goto L7e
        L5f:
            java.lang.Object[] r8 = r5.f3040d
            r8 = r8[r6]
            boolean r8 = kotlin.jvm.internal.l.c(r11, r8)
            if (r8 == 0) goto L7a
            java.lang.Object[] r10 = r5.f3040d
            int r11 = r10.length
            if (r11 != r3) goto L70
            r11 = r4
            goto L86
        L70:
            java.lang.Object[] r10 = E0.x.i(r6, r10)
            E0.t r11 = new E0.t
            r11.<init>(r12, r12, r10, r4)
            goto L86
        L7a:
            if (r6 == r7) goto L7e
            int r6 = r6 + r10
            goto L5f
        L7e:
            r11 = r5
            goto L86
        L80:
            int r12 = r12 + 5
            E0.t r11 = r5.v(r10, r11, r12)
        L86:
            if (r11 != 0) goto L9d
            java.lang.Object[] r10 = r9.f3040d
            int r11 = r10.length
            if (r11 != r1) goto L8e
        L8d:
            return r4
        L8e:
            java.lang.Object[] r10 = E0.x.j(r2, r10)
            E0.t r11 = new E0.t
            int r12 = r9.f3037a
            int r9 = r9.f3038b
            r9 = r9 ^ r0
            r11.<init>(r12, r9, r10, r4)
            return r11
        L9d:
            if (r5 == r11) goto La3
            E0.t r9 = r9.w(r2, r0, r11)
        La3:
            return r9
    }

    public final E0.t<K, V> w(int r9, int r10, E0.t<K, V> r11) {
            r8 = this;
            java.lang.Object[] r0 = r11.f3040d
            int r1 = r0.length
            r2 = 2
            r3 = 0
            java.lang.String r4 = "copyOf(...)"
            if (r1 != r2) goto L4a
            int r1 = r11.f3038b
            if (r1 != 0) goto L4a
            java.lang.Object[] r1 = r8.f3040d
            int r1 = r1.length
            r2 = 1
            if (r1 != r2) goto L18
            int r8 = r8.f3038b
            r11.f3037a = r8
            return r11
        L18:
            int r11 = r8.f(r10)
            java.lang.Object[] r1 = r8.f3040d
            r5 = 0
            r5 = r0[r5]
            r0 = r0[r2]
            int r6 = r1.length
            int r6 = r6 + r2
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r1, r6)
            kotlin.jvm.internal.l.f(r6, r4)
            int r4 = r9 + 2
            int r7 = r9 + 1
            int r1 = r1.length
            p242la.C5335f0.g(r4, r7, r1, r6, r6)
            int r1 = r11 + 2
            p242la.C5335f0.g(r1, r11, r9, r6, r6)
            r6[r11] = r5
            int r11 = r11 + r2
            r6[r11] = r0
            E0.t r9 = new E0.t
            int r11 = r8.f3037a
            r11 = r11 ^ r10
            int r8 = r8.f3038b
            r8 = r8 ^ r10
            r9.<init>(r11, r8, r6, r3)
            return r9
        L4a:
            java.lang.Object[] r10 = r8.f3040d
            int r0 = r10.length
            java.lang.Object[] r10 = java.util.Arrays.copyOf(r10, r0)
            kotlin.jvm.internal.l.f(r10, r4)
            r10[r9] = r11
            E0.t r9 = new E0.t
            int r11 = r8.f3037a
            int r8 = r8.f3038b
            r9.<init>(r11, r8, r10, r3)
            return r9
    }

    public final V x(int r1) {
            r0 = this;
            java.lang.Object[] r0 = r0.f3040d
            int r1 = r1 + 1
            r0 = r0[r1]
            return r0
    }
}
