package p070d2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class p implements p070d2.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p048c2.e f56560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p070d2.m f56561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c2.e.b f56562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p070d2.g f56563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f56564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f56565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p070d2.f f56566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p070d2.f f56567i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d2.p.b f56568j;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56569a = null;

        static {
                c2.d$a[] r0 = c2.d.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                d2.p.a.f56569a = r0
                c2.d$a r1 = c2.d.a.LEFT     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = d2.p.a.f56569a     // Catch: java.lang.NoSuchFieldError -> L1d
                c2.d$a r1 = c2.d.a.RIGHT     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = d2.p.a.f56569a     // Catch: java.lang.NoSuchFieldError -> L28
                c2.d$a r1 = c2.d.a.TOP     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = d2.p.a.f56569a     // Catch: java.lang.NoSuchFieldError -> L33
                c2.d$a r1 = c2.d.a.BASELINE     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = d2.p.a.f56569a     // Catch: java.lang.NoSuchFieldError -> L3e
                c2.d$a r1 = c2.d.a.BOTTOM     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<d2.p.b> {
        private static final /* synthetic */ d2.p.b[] $VALUES = null;
        public static final d2.p.b CENTER = null;
        public static final d2.p.b END = null;
        public static final d2.p.b NONE = null;
        public static final d2.p.b START = null;

        static {
                d2.p$b r0 = new d2.p$b
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2)
                d2.p.b.NONE = r0
                d2.p$b r1 = new d2.p$b
                java.lang.String r2 = "START"
                r3 = 1
                r1.<init>(r2, r3)
                d2.p.b.START = r1
                d2.p$b r2 = new d2.p$b
                java.lang.String r3 = "END"
                r4 = 2
                r2.<init>(r3, r4)
                d2.p.b.END = r2
                d2.p$b r3 = new d2.p$b
                java.lang.String r4 = "CENTER"
                r5 = 3
                r3.<init>(r4, r5)
                d2.p.b.CENTER = r3
                d2.p$b[] r0 = new d2.p.b[]{r0, r1, r2, r3}
                d2.p.b.$VALUES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static d2.p.b valueOf(java.lang.String r1) {
                java.lang.Class<d2.p$b> r0 = d2.p.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                d2.p$b r1 = (d2.p.b) r1
                return r1
        }

        public static d2.p.b[] values() {
                d2.p$b[] r0 = d2.p.b.$VALUES
                java.lang.Object r0 = r0.clone()
                d2.p$b[] r0 = (d2.p.b[]) r0
                return r0
        }
    }

    public p(p048c2.e r2) {
            r1 = this;
            r1.<init>()
            d2.g r0 = new d2.g
            r0.<init>(r1)
            r1.f56563e = r0
            r0 = 0
            r1.f56564f = r0
            r1.f56565g = r0
            d2.f r0 = new d2.f
            r0.<init>(r1)
            r1.f56566h = r0
            d2.f r0 = new d2.f
            r0.<init>(r1)
            r1.f56567i = r0
            d2.p$b r0 = d2.p.b.NONE
            r1.f56568j = r0
            r1.f56560b = r2
            return
    }

    public static void b(p070d2.f r1, p070d2.f r2, int r3) {
            java.util.ArrayList r0 = r1.l
            r0.add(r2)
            r1.f56539f = r3
            java.util.ArrayList r2 = r2.f56544k
            r2.add(r1)
            return
    }

    public static p070d2.f h(p048c2.d r2) {
            c2.d r2 = r2.f36397f
            if (r2 != 0) goto L5
            goto L20
        L5:
            c2.e r0 = r2.f36395d
            int[] r1 = d2.p.a.f56569a
            c2.d$a r2 = r2.f36396e
            int r2 = r2.ordinal()
            r2 = r1[r2]
            r1 = 1
            if (r2 == r1) goto L36
            r1 = 2
            if (r2 == r1) goto L31
            r1 = 3
            if (r2 == r1) goto L2c
            r1 = 4
            if (r2 == r1) goto L27
            r1 = 5
            if (r2 == r1) goto L22
        L20:
            r2 = 0
            return r2
        L22:
            d2.n r2 = r0.f36435e
            d2.f r2 = r2.f56567i
            return r2
        L27:
            d2.n r2 = r0.f36435e
            d2.f r2 = r2.f56551k
            return r2
        L2c:
            d2.n r2 = r0.f36435e
            d2.f r2 = r2.f56566h
            return r2
        L31:
            d2.l r2 = r0.f36433d
            d2.f r2 = r2.f56567i
            return r2
        L36:
            d2.l r2 = r0.f36433d
            d2.f r2 = r2.f56566h
            return r2
    }

    public static p070d2.f i(p048c2.d r1, int r2) {
            c2.d r1 = r1.f36397f
            if (r1 != 0) goto L5
            goto L24
        L5:
            c2.e r0 = r1.f36395d
            if (r2 != 0) goto Lc
            d2.l r2 = r0.f36433d
            goto Le
        Lc:
            d2.n r2 = r0.f36435e
        Le:
            int[] r0 = d2.p.a.f56569a
            c2.d$a r1 = r1.f36396e
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 1
            if (r1 == r0) goto L29
            r0 = 2
            if (r1 == r0) goto L26
            r0 = 3
            if (r1 == r0) goto L29
            r0 = 5
            if (r1 == r0) goto L26
        L24:
            r1 = 0
            return r1
        L26:
            d2.f r1 = r2.f56567i
            return r1
        L29:
            d2.f r1 = r2.f56566h
            return r1
    }

    @Override // p070d2.d
    public void a(p070d2.d r1) {
            r0 = this;
            return
    }

    public final void c(p070d2.f r2, p070d2.f r3, int r4, p070d2.g r5) {
            r1 = this;
            java.util.ArrayList r0 = r2.l
            r0.add(r3)
            java.util.ArrayList r0 = r2.l
            d2.g r1 = r1.f56563e
            r0.add(r1)
            r2.f56541h = r4
            r2.f56542i = r5
            java.util.ArrayList r1 = r3.f56544k
            r1.add(r2)
            java.util.ArrayList r1 = r5.f56544k
            r1.add(r2)
            return
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int r1, int r2) {
            r0 = this;
            if (r2 != 0) goto L15
            c2.e r0 = r0.f56560b
            int r2 = r0.w
            int r0 = r0.f36468v
            int r0 = java.lang.Math.max(r0, r1)
            if (r2 <= 0) goto L12
            int r0 = java.lang.Math.min(r2, r1)
        L12:
            if (r0 == r1) goto L28
            return r0
        L15:
            c2.e r0 = r0.f56560b
            int r2 = r0.f36471z
            int r0 = r0.f36470y
            int r0 = java.lang.Math.max(r0, r1)
            if (r2 <= 0) goto L25
            int r0 = java.lang.Math.min(r2, r1)
        L25:
            if (r0 == r1) goto L28
            return r0
        L28:
            return r1
    }

    public long j() {
            r2 = this;
            d2.g r2 = r2.f56563e
            boolean r0 = r2.f56543j
            if (r0 == 0) goto La
            int r2 = r2.f56540g
            long r0 = (long) r2
            return r0
        La:
            r0 = 0
            return r0
    }

    public abstract boolean k();

    public final void l(p048c2.d r13, p048c2.d r14, int r15) {
            r12 = this;
            d2.f r0 = h(r13)
            d2.f r1 = h(r14)
            boolean r2 = r0.f56543j
            if (r2 == 0) goto Leb
            boolean r2 = r1.f56543j
            if (r2 != 0) goto L12
            goto Leb
        L12:
            int r2 = r0.f56540g
            int r13 = r13.e()
            int r13 = r13 + r2
            int r2 = r1.f56540g
            int r14 = r14.e()
            int r2 = r2 - r14
            int r14 = r2 - r13
            d2.g r3 = r12.f56563e
            boolean r4 = r3.f56543j
            r5 = 1056964608(0x3f000000, float:0.5)
            if (r4 != 0) goto Lb2
            c2.e$b r4 = r12.f56562d
            c2.e$b r6 = c2.e.b.MATCH_CONSTRAINT
            if (r4 != r6) goto Lb2
            int r4 = r12.f56559a
            if (r4 == 0) goto Lab
            r7 = 1
            if (r4 == r7) goto L9d
            r8 = 2
            if (r4 == r8) goto L75
            r8 = 3
            if (r4 == r8) goto L3f
            goto Lb2
        L3f:
            c2.e r4 = r12.f56560b
            d2.l r9 = r4.f36433d
            c2.e$b r10 = r9.f56562d
            if (r10 != r6) goto L56
            int r10 = r9.f56559a
            if (r10 != r8) goto L56
            d2.n r10 = r4.f36435e
            c2.e$b r11 = r10.f56562d
            if (r11 != r6) goto L56
            int r6 = r10.f56559a
            if (r6 != r8) goto L56
            goto Lb2
        L56:
            if (r15 != 0) goto L5a
            d2.n r9 = r4.f36435e
        L5a:
            d2.g r6 = r9.f56563e
            boolean r8 = r6.f56543j
            if (r8 == 0) goto Lb2
            float r4 = r4.f36426Z
            if (r15 != r7) goto L6b
            int r6 = r6.f56540g
            float r6 = (float) r6
            float r6 = r6 / r4
            float r6 = r6 + r5
            int r4 = (int) r6
            goto L71
        L6b:
            int r6 = r6.f56540g
            float r6 = (float) r6
            float r4 = r4 * r6
            float r4 = r4 + r5
            int r4 = (int) r4
        L71:
            r3.d(r4)
            goto Lb2
        L75:
            c2.e r4 = r12.f56560b
            c2.e r6 = r4.f36423W
            if (r6 == 0) goto Lb2
            if (r15 != 0) goto L80
            d2.l r6 = r6.f36433d
            goto L82
        L80:
            d2.n r6 = r6.f36435e
        L82:
            d2.g r6 = r6.f56563e
            boolean r7 = r6.f56543j
            if (r7 == 0) goto Lb2
            if (r15 != 0) goto L8d
            float r4 = r4.f36469x
            goto L8f
        L8d:
            float r4 = r4.f36401A
        L8f:
            int r6 = r6.f56540g
            float r6 = (float) r6
            float r6 = r6 * r4
            float r6 = r6 + r5
            int r4 = (int) r6
            int r4 = r12.g(r4, r15)
            r3.d(r4)
            goto Lb2
        L9d:
            int r4 = r3.f56545m
            int r4 = r12.g(r4, r15)
            int r4 = java.lang.Math.min(r4, r14)
            r3.d(r4)
            goto Lb2
        Lab:
            int r4 = r12.g(r14, r15)
            r3.d(r4)
        Lb2:
            boolean r4 = r3.f56543j
            if (r4 != 0) goto Lb7
            goto Leb
        Lb7:
            int r4 = r3.f56540g
            d2.f r6 = r12.f56567i
            d2.f r7 = r12.f56566h
            if (r4 != r14) goto Lc6
            r7.d(r13)
            r6.d(r2)
            return
        Lc6:
            if (r15 != 0) goto Lcd
            c2.e r12 = r12.f56560b
            float r12 = r12.f36440g0
            goto Ld1
        Lcd:
            c2.e r12 = r12.f56560b
            float r12 = r12.f36442h0
        Ld1:
            if (r0 != r1) goto Ld8
            int r13 = r0.f56540g
            int r2 = r1.f56540g
            r12 = r5
        Ld8:
            int r2 = r2 - r13
            int r2 = r2 - r4
            float r13 = (float) r13
            float r13 = r13 + r5
            float r14 = (float) r2
            float r14 = r14 * r12
            float r14 = r14 + r13
            int r12 = (int) r14
            r7.d(r12)
            int r12 = r7.f56540g
            int r13 = r3.f56540g
            int r12 = r12 + r13
            r6.d(r12)
        Leb:
            return
    }
}
