package p048c2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends p048c2.e {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public boolean f36536A0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public float f36537v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f36538w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f36539x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public p048c2.d f36540y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f36541z0;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36542a = null;

        static {
                c2.d$a[] r0 = c2.d.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                c2.h.a.f36542a = r0
                c2.d$a r1 = c2.d.a.LEFT     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = c2.h.a.f36542a     // Catch: java.lang.NoSuchFieldError -> L1d
                c2.d$a r1 = c2.d.a.RIGHT     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = c2.h.a.f36542a     // Catch: java.lang.NoSuchFieldError -> L28
                c2.d$a r1 = c2.d.a.TOP     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = c2.h.a.f36542a     // Catch: java.lang.NoSuchFieldError -> L33
                c2.d$a r1 = c2.d.a.BOTTOM     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = c2.h.a.f36542a     // Catch: java.lang.NoSuchFieldError -> L3e
                c2.d$a r1 = c2.d.a.BASELINE     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = c2.h.a.f36542a     // Catch: java.lang.NoSuchFieldError -> L49
                c2.d$a r1 = c2.d.a.CENTER     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                int[] r0 = c2.h.a.f36542a     // Catch: java.lang.NoSuchFieldError -> L54
                c2.d$a r1 = c2.d.a.CENTER_X     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                int[] r0 = c2.h.a.f36542a     // Catch: java.lang.NoSuchFieldError -> L60
                c2.d$a r1 = c2.d.a.CENTER_Y     // Catch: java.lang.NoSuchFieldError -> L60
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L60
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L60
            L60:
                int[] r0 = c2.h.a.f36542a     // Catch: java.lang.NoSuchFieldError -> L6c
                c2.d$a r1 = c2.d.a.NONE     // Catch: java.lang.NoSuchFieldError -> L6c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6c
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6c
            L6c:
                return
        }
    }

    public h() {
            r4 = this;
            r4.<init>()
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r4.f36537v0 = r0
            r0 = -1
            r4.f36538w0 = r0
            r4.f36539x0 = r0
            c2.d r0 = r4.f36412L
            r4.f36540y0 = r0
            r0 = 0
            r4.f36541z0 = r0
            java.util.ArrayList<c2.d> r1 = r4.f36420T
            r1.clear()
            java.util.ArrayList<c2.d> r1 = r4.f36420T
            c2.d r2 = r4.f36540y0
            r1.add(r2)
            c2.d[] r1 = r4.f36419S
            int r1 = r1.length
        L22:
            if (r0 >= r1) goto L2d
            c2.d[] r2 = r4.f36419S
            c2.d r3 = r4.f36540y0
            r2[r0] = r3
            int r0 = r0 + 1
            goto L22
        L2d:
            return
    }

    @Override // p048c2.e
    public final boolean F() {
            r0 = this;
            boolean r0 = r0.f36536A0
            return r0
    }

    @Override // p048c2.e
    public final boolean G() {
            r0 = this;
            boolean r0 = r0.f36536A0
            return r0
    }

    @Override // p048c2.e
    public final void Y(V1.d r3, boolean r4) {
            r2 = this;
            c2.e r4 = r2.f36423W
            if (r4 != 0) goto L5
            return
        L5:
            c2.d r4 = r2.f36540y0
            r3.getClass()
            int r3 = V1.d.n(r4)
            int r4 = r2.f36541z0
            r0 = 1
            r1 = 0
            if (r4 != r0) goto L25
            r2.f36430b0 = r3
            r2.f36432c0 = r1
            c2.e r3 = r2.f36423W
            int r3 = r3.p()
            r2.R(r3)
            r2.W(r1)
            return
        L25:
            r2.f36430b0 = r1
            r2.f36432c0 = r3
            c2.e r3 = r2.f36423W
            int r3 = r3.v()
            r2.W(r3)
            r2.R(r1)
            return
    }

    public final void Z(int r2) {
            r1 = this;
            c2.d r0 = r1.f36540y0
            r0.l(r2)
            r2 = 1
            r1.f36536A0 = r2
            return
    }

    public final void a0(int r4) {
            r3 = this;
            int r0 = r3.f36541z0
            if (r0 != r4) goto L5
            goto L2c
        L5:
            r3.f36541z0 = r4
            java.util.ArrayList<c2.d> r4 = r3.f36420T
            r4.clear()
            int r0 = r3.f36541z0
            r1 = 1
            if (r0 != r1) goto L16
            c2.d r0 = r3.f36411K
            r3.f36540y0 = r0
            goto L1a
        L16:
            c2.d r0 = r3.f36412L
            r3.f36540y0 = r0
        L1a:
            c2.d r0 = r3.f36540y0
            r4.add(r0)
            c2.d[] r4 = r3.f36419S
            int r0 = r4.length
            r1 = 0
        L23:
            if (r1 >= r0) goto L2c
            c2.d r2 = r3.f36540y0
            r4[r1] = r2
            int r1 = r1 + 1
            goto L23
        L2c:
            return
    }

    @Override // p048c2.e
    public final void f(V1.d r8, boolean r9) {
            r7 = this;
            c2.e r9 = r7.f36423W
            c2.f r9 = (p048c2.f) r9
            if (r9 != 0) goto L8
            goto Le7
        L8:
            c2.d$a r0 = c2.d.a.LEFT
            c2.d r0 = r9.n(r0)
            c2.d$a r1 = c2.d.a.RIGHT
            c2.d r1 = r9.n(r1)
            c2.e r2 = r7.f36423W
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L24
            c2.e$b[] r2 = r2.f36422V
            r2 = r2[r4]
            c2.e$b r5 = c2.e.b.WRAP_CONTENT
            if (r2 != r5) goto L24
            r2 = r3
            goto L25
        L24:
            r2 = r4
        L25:
            int r5 = r7.f36541z0
            if (r5 != 0) goto L44
            c2.d$a r0 = c2.d.a.TOP
            c2.d r0 = r9.n(r0)
            c2.d$a r1 = c2.d.a.BOTTOM
            c2.d r1 = r9.n(r1)
            c2.e r9 = r7.f36423W
            if (r9 == 0) goto L42
            c2.e$b[] r9 = r9.f36422V
            r9 = r9[r3]
            c2.e$b r2 = c2.e.b.WRAP_CONTENT
            if (r9 != r2) goto L42
            goto L43
        L42:
            r3 = r4
        L43:
            r2 = r3
        L44:
            boolean r9 = r7.f36536A0
            r3 = -1
            r5 = 5
            if (r9 == 0) goto L82
            c2.d r9 = r7.f36540y0
            boolean r6 = r9.f36394c
            if (r6 == 0) goto L82
            V1.g r9 = r8.k(r9)
            c2.d r6 = r7.f36540y0
            int r6 = r6.d()
            r8.d(r9, r6)
            int r6 = r7.f36538w0
            if (r6 == r3) goto L6b
            if (r2 == 0) goto L7f
            V1.g r0 = r8.k(r1)
            r8.f(r0, r9, r4, r5)
            goto L7f
        L6b:
            int r6 = r7.f36539x0
            if (r6 == r3) goto L7f
            if (r2 == 0) goto L7f
            V1.g r1 = r8.k(r1)
            V1.g r0 = r8.k(r0)
            r8.f(r9, r0, r4, r5)
            r8.f(r1, r9, r4, r5)
        L7f:
            r7.f36536A0 = r4
            return
        L82:
            int r9 = r7.f36538w0
            r6 = 8
            if (r9 == r3) goto La1
            c2.d r9 = r7.f36540y0
            V1.g r9 = r8.k(r9)
            V1.g r0 = r8.k(r0)
            int r7 = r7.f36538w0
            r8.e(r9, r0, r7, r6)
            if (r2 == 0) goto Le7
            V1.g r7 = r8.k(r1)
            r8.f(r7, r9, r4, r5)
            return
        La1:
            int r9 = r7.f36539x0
            if (r9 == r3) goto Lc2
            c2.d r9 = r7.f36540y0
            V1.g r9 = r8.k(r9)
            V1.g r1 = r8.k(r1)
            int r7 = r7.f36539x0
            int r7 = -r7
            r8.e(r9, r1, r7, r6)
            if (r2 == 0) goto Le7
            V1.g r7 = r8.k(r0)
            r8.f(r9, r7, r4, r5)
            r8.f(r1, r9, r4, r5)
            return
        Lc2:
            float r9 = r7.f36537v0
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 == 0) goto Le7
            c2.d r9 = r7.f36540y0
            V1.g r9 = r8.k(r9)
            V1.g r1 = r8.k(r1)
            float r7 = r7.f36537v0
            V1.b r2 = r8.l()
            V1.b$a r3 = r2.f23328d
            r3.j(r9, r0)
            V1.b$a r9 = r2.f23328d
            r9.j(r1, r7)
            r8.c(r2)
        Le7:
            return
    }

    @Override // p048c2.e
    public final boolean g() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p048c2.e
    public final void k(p048c2.e r1, java.util.HashMap<p048c2.e, p048c2.e> r2) {
            r0 = this;
            super.k(r1, r2)
            c2.h r1 = (p048c2.h) r1
            float r2 = r1.f36537v0
            r0.f36537v0 = r2
            int r2 = r1.f36538w0
            r0.f36538w0 = r2
            int r2 = r1.f36539x0
            r0.f36539x0 = r2
            int r1 = r1.f36541z0
            r0.a0(r1)
            return
    }

    @Override // p048c2.e
    public final p048c2.d n(c2.d.a r3) {
            r2 = this;
            int[] r0 = c2.h.a.f36542a
            int r3 = r3.ordinal()
            r3 = r0[r3]
            r0 = 1
            if (r3 == r0) goto L1c
            r1 = 2
            if (r3 == r1) goto L1c
            r0 = 3
            if (r3 == r0) goto L15
            r0 = 4
            if (r3 == r0) goto L15
            goto L23
        L15:
            int r3 = r2.f36541z0
            if (r3 != 0) goto L23
            c2.d r2 = r2.f36540y0
            return r2
        L1c:
            int r3 = r2.f36541z0
            if (r3 != r0) goto L23
            c2.d r2 = r2.f36540y0
            return r2
        L23:
            r2 = 0
            return r2
    }
}
