package A0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public A0.d[] f106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.Object[] f110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f111g;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f113b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f114c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ A0.h f115d;

        public a(A0.h r1) {
                r0 = this;
                r0.<init>()
                r0.f115d = r1
                return
        }

        public final int a(int r2) {
                r1 = this;
                A0.h r0 = r1.f115d
                int[] r0 = r0.f108d
                int r1 = r1.f113b
                int r1 = r1 + r2
                r1 = r0[r1]
                return r1
        }

        public final <T> T b(int r2) {
                r1 = this;
                A0.h r0 = r1.f115d
                java.lang.Object[] r0 = r0.f110f
                int r1 = r1.f114c
                int r1 = r1 + r2
                r1 = r0[r1]
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p287ni.b
    public static final class b {
        public static final <T> void a(A0.h r3, int r4, T r5) {
                java.lang.Object[] r0 = r3.f110f
                int r1 = r3.f111g
                A0.d[] r2 = r3.f106b
                int r3 = r3.f107c
                int r3 = r3 + (-1)
                r3 = r2[r3]
                int r3 = r3.f64b
                int r1 = r1 - r3
                int r1 = r1 + r4
                r0[r1] = r5
                return
        }

        public static final <T, U> void b(A0.h r3, int r4, T r5, int r6, U r7) {
                int r0 = r3.f111g
                A0.d[] r1 = r3.f106b
                int r2 = r3.f107c
                int r2 = r2 + (-1)
                r1 = r1[r2]
                int r1 = r1.f64b
                int r0 = r0 - r1
                java.lang.Object[] r3 = r3.f110f
                int r4 = r4 + r0
                r3[r4] = r5
                int r0 = r0 + r6
                r3[r0] = r7
                return
        }

        public static final void c(A0.h r3, java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
                int r0 = r3.f111g
                A0.d[] r1 = r3.f106b
                int r2 = r3.f107c
                int r2 = r2 + (-1)
                r1 = r1[r2]
                int r1 = r1.f64b
                int r0 = r0 - r1
                java.lang.Object[] r3 = r3.f110f
                r3[r0] = r4
                int r4 = r0 + 1
                r3[r4] = r5
                int r0 = r0 + 2
                r3[r0] = r6
                return
        }
    }

    public h() {
            r2 = this;
            r0 = 1
            r2.<init>(r0)
            r0 = 16
            A0.d[] r1 = new A0.d[r0]
            r2.f106b = r1
            int[] r1 = new int[r0]
            r2.f108d = r1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2.f110f = r0
            return
    }

    public final void h1() {
            r4 = this;
            r0 = 0
            r4.f107c = r0
            r4.f109e = r0
            java.lang.Object[] r1 = r4.f110f
            int r2 = r4.f111g
            r3 = 0
            java.util.Arrays.fill(r1, r0, r2, r3)
            r4.f111g = r0
            return
    }

    public final void i1(p506z0.InterfaceC6959c r9, p506z0.o1 r10, H0.o r11, A0.e r12) {
            r8 = this;
            boolean r0 = r8.k1()
            if (r0 == 0) goto L50
            A0.h$a r2 = new A0.h$a
            r2.<init>(r8)
        Lb:
            A0.h r0 = r2.f115d
            A0.d[] r1 = r0.f106b
            int r3 = r2.f112a
            r1 = r1[r3]
            z0.a r7 = r1.b(r2)
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.a(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L42
            int r9 = r2.f112a
            int r10 = r0.f107c
            if (r9 < r10) goto L25
            goto L50
        L25:
            A0.d[] r11 = r0.f106b
            r11 = r11[r9]
            int r12 = r2.f113b
            int r0 = r11.f63a
            int r12 = r12 + r0
            r2.f113b = r12
            int r12 = r2.f114c
            int r11 = r11.f64b
            int r12 = r12 + r11
            r2.f114c = r12
            int r9 = r9 + 1
            r2.f112a = r9
            if (r9 >= r10) goto L50
            r9 = r3
            r10 = r4
            r11 = r5
            r12 = r6
            goto Lb
        L42:
            r0 = move-exception
            r8 = r0
            if (r6 != 0) goto L47
            goto L4f
        L47:
            A0.f r9 = new A0.f
            r9.<init>(r7, r4, r6)
            G.b.o(r8, r9)
        L4f:
            throw r8
        L50:
            r8.h1()
            return
    }

    public final boolean j1() {
            r0 = this;
            int r0 = r0.f107c
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final boolean k1() {
            r0 = this;
            int r0 = r0.f107c
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final void l1(A0.d r7) {
            r6 = this;
            int r0 = r6.f107c
            A0.d[] r1 = r6.f106b
            int r2 = r1.length
            r3 = 1024(0x400, float:1.435E-42)
            r4 = 0
            if (r0 != r2) goto L17
            if (r0 <= r3) goto Le
            r2 = r3
            goto Lf
        Le:
            r2 = r0
        Lf:
            int r2 = r2 + r0
            A0.d[] r2 = new A0.d[r2]
            java.lang.System.arraycopy(r1, r4, r2, r4, r0)
            r6.f106b = r2
        L17:
            int r0 = r6.f109e
            int r1 = r7.f63a
            int r0 = r0 + r1
            int[] r1 = r6.f108d
            int r2 = r1.length
            if (r0 <= r2) goto L32
            if (r2 <= r3) goto L25
            r5 = r3
            goto L26
        L25:
            r5 = r2
        L26:
            int r5 = r5 + r2
            if (r5 >= r0) goto L2a
            goto L2b
        L2a:
            r0 = r5
        L2b:
            int[] r0 = new int[r0]
            p242la.C5335f0.f(r4, r4, r2, r1, r0)
            r6.f108d = r0
        L32:
            int r0 = r6.f111g
            int r1 = r7.f64b
            int r0 = r0 + r1
            java.lang.Object[] r2 = r6.f110f
            int r5 = r2.length
            if (r0 <= r5) goto L4c
            if (r5 <= r3) goto L3f
            goto L40
        L3f:
            r3 = r5
        L40:
            int r3 = r3 + r5
            if (r3 >= r0) goto L44
            goto L45
        L44:
            r0 = r3
        L45:
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.System.arraycopy(r2, r4, r0, r4, r5)
            r6.f110f = r0
        L4c:
            A0.d[] r0 = r6.f106b
            int r2 = r6.f107c
            int r3 = r2 + 1
            r6.f107c = r3
            r0[r2] = r7
            int r0 = r6.f109e
            int r7 = r7.f63a
            int r0 = r0 + r7
            r6.f109e = r0
            int r7 = r6.f111g
            int r7 = r7 + r1
            r6.f111g = r7
            return
    }
}
