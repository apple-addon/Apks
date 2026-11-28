package p048c2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.HashSet<p048c2.d> f36392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p048c2.e f36395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c2.d.a f36396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p048c2.d f36397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36398g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36399h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public V1.g f36400i;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<c2.d.a> {
        private static final /* synthetic */ c2.d.a[] $VALUES = null;
        public static final c2.d.a BASELINE = null;
        public static final c2.d.a BOTTOM = null;
        public static final c2.d.a CENTER = null;
        public static final c2.d.a CENTER_X = null;
        public static final c2.d.a CENTER_Y = null;
        public static final c2.d.a LEFT = null;
        public static final c2.d.a NONE = null;
        public static final c2.d.a RIGHT = null;
        public static final c2.d.a TOP = null;

        static {
                c2.d$a r0 = new c2.d$a
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2)
                c2.d.a.NONE = r0
                c2.d$a r1 = new c2.d$a
                java.lang.String r2 = "LEFT"
                r3 = 1
                r1.<init>(r2, r3)
                c2.d.a.LEFT = r1
                c2.d$a r2 = new c2.d$a
                java.lang.String r3 = "TOP"
                r4 = 2
                r2.<init>(r3, r4)
                c2.d.a.TOP = r2
                c2.d$a r3 = new c2.d$a
                java.lang.String r4 = "RIGHT"
                r5 = 3
                r3.<init>(r4, r5)
                c2.d.a.RIGHT = r3
                c2.d$a r4 = new c2.d$a
                java.lang.String r5 = "BOTTOM"
                r6 = 4
                r4.<init>(r5, r6)
                c2.d.a.BOTTOM = r4
                c2.d$a r5 = new c2.d$a
                java.lang.String r6 = "BASELINE"
                r7 = 5
                r5.<init>(r6, r7)
                c2.d.a.BASELINE = r5
                c2.d$a r6 = new c2.d$a
                java.lang.String r7 = "CENTER"
                r8 = 6
                r6.<init>(r7, r8)
                c2.d.a.CENTER = r6
                c2.d$a r7 = new c2.d$a
                java.lang.String r8 = "CENTER_X"
                r9 = 7
                r7.<init>(r8, r9)
                c2.d.a.CENTER_X = r7
                c2.d$a r8 = new c2.d$a
                java.lang.String r9 = "CENTER_Y"
                r10 = 8
                r8.<init>(r9, r10)
                c2.d.a.CENTER_Y = r8
                c2.d$a[] r0 = new c2.d.a[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
                c2.d.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static c2.d.a valueOf(java.lang.String r1) {
                java.lang.Class<c2.d$a> r0 = c2.d.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                c2.d$a r1 = (c2.d.a) r1
                return r1
        }

        public static c2.d.a[] values() {
                c2.d$a[] r0 = c2.d.a.$VALUES
                java.lang.Object r0 = r0.clone()
                c2.d$a[] r0 = (c2.d.a[]) r0
                return r0
        }
    }

    public d(p048c2.e r2, c2.d.a r3) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f36392a = r0
            r0 = 0
            r1.f36398g = r0
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1.f36399h = r0
            r1.f36395d = r2
            r1.f36396e = r3
            return
    }

    public final void a(p048c2.d r3, int r4) {
            r2 = this;
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = 0
            r2.b(r3, r4, r0, r1)
            return
    }

    public final boolean b(p048c2.d r2, int r3, int r4, boolean r5) {
            r1 = this;
            r0 = 1
            if (r2 != 0) goto L7
            r1.j()
            return r0
        L7:
            if (r5 != 0) goto L11
            boolean r5 = r1.i(r2)
            if (r5 != 0) goto L11
            r1 = 0
            return r1
        L11:
            r1.f36397f = r2
            java.util.HashSet<c2.d> r5 = r2.f36392a
            if (r5 != 0) goto L1e
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            r2.f36392a = r5
        L1e:
            c2.d r2 = r1.f36397f
            java.util.HashSet<c2.d> r2 = r2.f36392a
            if (r2 == 0) goto L27
            r2.add(r1)
        L27:
            r1.f36398g = r3
            r1.f36399h = r4
            return r0
    }

    public final void c(int r2, p070d2.o r3, java.util.ArrayList r4) {
            r1 = this;
            java.util.HashSet<c2.d> r1 = r1.f36392a
            if (r1 == 0) goto L1a
            java.util.Iterator r1 = r1.iterator()
        L8:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r1.next()
            c2.d r0 = (p048c2.d) r0
            c2.e r0 = r0.f36395d
            p070d2.i.a(r0, r2, r4, r3)
            goto L8
        L1a:
            return
    }

    public final int d() {
            r1 = this;
            boolean r0 = r1.f36394c
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            int r1 = r1.f36393b
            return r1
    }

    public final int e() {
            r3 = this;
            c2.e r0 = r3.f36395d
            int r0 = r0.f36446j0
            r1 = 8
            if (r0 != r1) goto La
            r3 = 0
            return r3
        La:
            int r0 = r3.f36399h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r2) goto L1b
            c2.d r2 = r3.f36397f
            if (r2 == 0) goto L1b
            c2.e r2 = r2.f36395d
            int r2 = r2.f36446j0
            if (r2 != r1) goto L1b
            return r0
        L1b:
            int r3 = r3.f36398g
            return r3
    }

    public final p048c2.d f() {
            r2 = this;
            c2.d$a r0 = r2.f36396e
            int r1 = r0.ordinal()
            c2.e r2 = r2.f36395d
            switch(r1) {
                case 0: goto L21;
                case 1: goto L1e;
                case 2: goto L1b;
                case 3: goto L18;
                case 4: goto L15;
                case 5: goto L21;
                case 6: goto L21;
                case 7: goto L21;
                case 8: goto L21;
                default: goto Lb;
            }
        Lb:
            java.lang.AssertionError r2 = new java.lang.AssertionError
            java.lang.String r0 = r0.name()
            r2.<init>(r0)
            throw r2
        L15:
            c2.d r2 = r2.f36412L
            return r2
        L18:
            c2.d r2 = r2.f36411K
            return r2
        L1b:
            c2.d r2 = r2.f36414N
            return r2
        L1e:
            c2.d r2 = r2.f36413M
            return r2
        L21:
            r2 = 0
            return r2
    }

    public final boolean g() {
            r2 = this;
            java.util.HashSet<c2.d> r2 = r2.f36392a
            r0 = 0
            if (r2 != 0) goto L6
            return r0
        L6:
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r2.next()
            c2.d r1 = (p048c2.d) r1
            c2.d r1 = r1.f()
            boolean r1 = r1.h()
            if (r1 == 0) goto La
            r2 = 1
            return r2
        L22:
            return r0
    }

    public final boolean h() {
            r0 = this;
            c2.d r0 = r0.f36397f
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final boolean i(p048c2.d r5) {
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            c2.d$a r1 = r4.f36396e
            r2 = 1
            c2.e r3 = r5.f36395d
            c2.d$a r5 = r5.f36396e
            if (r5 != r1) goto L1d
            c2.d$a r5 = c2.d.a.BASELINE
            if (r1 != r5) goto L1c
            boolean r5 = r3.f36406F
            if (r5 == 0) goto L1b
            c2.e r4 = r4.f36395d
            boolean r4 = r4.f36406F
            if (r4 != 0) goto L1c
        L1b:
            return r0
        L1c:
            return r2
        L1d:
            int r4 = r1.ordinal()
            switch(r4) {
                case 0: goto L7b;
                case 1: goto L61;
                case 2: goto L47;
                case 3: goto L61;
                case 4: goto L47;
                case 5: goto L3c;
                case 6: goto L2e;
                case 7: goto L7b;
                case 8: goto L7b;
                default: goto L24;
            }
        L24:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            java.lang.String r5 = r1.name()
            r4.<init>(r5)
            throw r4
        L2e:
            c2.d$a r4 = c2.d.a.BASELINE
            if (r5 == r4) goto L3b
            c2.d$a r4 = c2.d.a.CENTER_X
            if (r5 == r4) goto L3b
            c2.d$a r4 = c2.d.a.CENTER_Y
            if (r5 == r4) goto L3b
            return r2
        L3b:
            return r0
        L3c:
            c2.d$a r4 = c2.d.a.LEFT
            if (r5 == r4) goto L46
            c2.d$a r4 = c2.d.a.RIGHT
            if (r5 != r4) goto L45
            goto L46
        L45:
            return r2
        L46:
            return r0
        L47:
            c2.d$a r4 = c2.d.a.TOP
            if (r5 == r4) goto L52
            c2.d$a r4 = c2.d.a.BOTTOM
            if (r5 != r4) goto L50
            goto L52
        L50:
            r4 = r0
            goto L53
        L52:
            r4 = r2
        L53:
            boolean r1 = r3 instanceof p048c2.h
            if (r1 == 0) goto L60
            if (r4 != 0) goto L5f
            c2.d$a r4 = c2.d.a.CENTER_Y
            if (r5 != r4) goto L5e
            goto L5f
        L5e:
            return r0
        L5f:
            return r2
        L60:
            return r4
        L61:
            c2.d$a r4 = c2.d.a.LEFT
            if (r5 == r4) goto L6c
            c2.d$a r4 = c2.d.a.RIGHT
            if (r5 != r4) goto L6a
            goto L6c
        L6a:
            r4 = r0
            goto L6d
        L6c:
            r4 = r2
        L6d:
            boolean r1 = r3 instanceof p048c2.h
            if (r1 == 0) goto L7a
            if (r4 != 0) goto L79
            c2.d$a r4 = c2.d.a.CENTER_X
            if (r5 != r4) goto L78
            goto L79
        L78:
            return r0
        L79:
            return r2
        L7a:
            return r4
        L7b:
            return r0
    }

    public final void j() {
            r2 = this;
            c2.d r0 = r2.f36397f
            r1 = 0
            if (r0 == 0) goto L1a
            java.util.HashSet<c2.d> r0 = r0.f36392a
            if (r0 == 0) goto L1a
            r0.remove(r2)
            c2.d r0 = r2.f36397f
            java.util.HashSet<c2.d> r0 = r0.f36392a
            int r0 = r0.size()
            if (r0 != 0) goto L1a
            c2.d r0 = r2.f36397f
            r0.f36392a = r1
        L1a:
            r2.f36392a = r1
            r2.f36397f = r1
            r0 = 0
            r2.f36398g = r0
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2.f36399h = r1
            r2.f36394c = r0
            r2.f36393b = r0
            return
    }

    public final void k() {
            r2 = this;
            V1.g r0 = r2.f36400i
            if (r0 != 0) goto Le
            V1.g r0 = new V1.g
            V1.g$a r1 = V1.g.a.UNRESTRICTED
            r0.<init>(r1)
            r2.f36400i = r0
            return
        Le:
            r0.g()
            return
    }

    public final void l(int r1) {
            r0 = this;
            r0.f36393b = r1
            r1 = 1
            r0.f36394c = r1
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            c2.e r1 = r2.f36395d
            java.lang.String r1 = r1.f36449l0
            r0.append(r1)
            java.lang.String r1 = ":"
            r0.append(r1)
            c2.d$a r2 = r2.f36396e
            java.lang.String r2 = r2.toString()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
