package p509z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p509z3.Q f86674b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String f86675c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uf.E<z3.Q.a> f86676a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final java.lang.String f86677f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final java.lang.String f86678g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final java.lang.String f86679h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final java.lang.String f86680i = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f86681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p509z3.N f86682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f86683c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f86684d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean[] f86685e;

        static {
                int r0 = C3.d0.f1720a
                r0 = 0
                r1 = 36
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                z3.Q.a.f86677f = r0
                r0 = 1
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                z3.Q.a.f86678g = r0
                r0 = 3
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                z3.Q.a.f86679h = r0
                r0 = 4
                java.lang.String r0 = java.lang.Integer.toString(r0, r1)
                z3.Q.a.f86680i = r0
                return
        }

        public a(p509z3.N r5, boolean r6, int[] r7, boolean[] r8) {
                r4 = this;
                r4.<init>()
                int r0 = r5.f86550a
                r4.f86681a = r0
                int r1 = r7.length
                r2 = 0
                r3 = 1
                if (r0 != r1) goto L11
                int r1 = r8.length
                if (r0 != r1) goto L11
                r1 = r3
                goto L12
            L11:
                r1 = r2
            L12:
                F3.m.n(r1)
                r4.f86682b = r5
                if (r6 == 0) goto L1c
                if (r0 <= r3) goto L1c
                r2 = r3
            L1c:
                r4.f86683c = r2
                java.lang.Object r5 = r7.clone()
                int[] r5 = (int[]) r5
                r4.f86684d = r5
                java.lang.Object r5 = r8.clone()
                boolean[] r5 = (boolean[]) r5
                r4.f86685e = r5
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 == 0) goto L37
                java.lang.Class r2 = r5.getClass()
                java.lang.Class<z3.Q$a> r3 = z3.Q.a.class
                if (r3 == r2) goto L10
                goto L37
            L10:
                z3.Q$a r5 = (z3.Q.a) r5
                boolean r2 = r4.f86683c
                boolean r3 = r5.f86683c
                if (r2 != r3) goto L37
                z3.N r2 = r4.f86682b
                z3.N r3 = r5.f86682b
                boolean r2 = r2.equals(r3)
                if (r2 == 0) goto L37
                int[] r2 = r4.f86684d
                int[] r3 = r5.f86684d
                boolean r2 = java.util.Arrays.equals(r2, r3)
                if (r2 == 0) goto L37
                boolean[] r4 = r4.f86685e
                boolean[] r5 = r5.f86685e
                boolean r4 = java.util.Arrays.equals(r4, r5)
                if (r4 == 0) goto L37
                return r0
            L37:
                return r1
        }

        public final int hashCode() {
                r2 = this;
                z3.N r0 = r2.f86682b
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                boolean r1 = r2.f86683c
                int r0 = r0 + r1
                int r0 = r0 * 31
                int[] r1 = r2.f86684d
                int r1 = java.util.Arrays.hashCode(r1)
                int r1 = r1 + r0
                int r1 = r1 * 31
                boolean[] r2 = r2.f86685e
                int r2 = java.util.Arrays.hashCode(r2)
                int r2 = r2 + r1
                return r2
        }
    }

    static {
            z3.Q r0 = new z3.Q
            Uf.E$b r1 = Uf.E.f22670b
            Uf.l0 r1 = Uf.l0.f22820e
            r0.<init>(r1)
            p509z3.Q.f86674b = r0
            int r0 = C3.d0.f1720a
            r0 = 36
            r1 = 0
            java.lang.String r0 = java.lang.Integer.toString(r1, r0)
            p509z3.Q.f86675c = r0
            return
    }

    public Q(Uf.E r1) {
            r0 = this;
            r0.<init>()
            Uf.E r1 = Uf.E.y(r1)
            r0.f86676a = r1
            return
    }

    public final boolean a(int r9) {
            r8 = this;
            r0 = 0
            r1 = r0
        L2:
            Uf.E<z3.Q$a> r2 = r8.f86676a
            int r3 = r2.size()
            if (r1 >= r3) goto L28
            java.lang.Object r2 = r2.get(r1)
            z3.Q$a r2 = (z3.Q.a) r2
            boolean[] r3 = r2.f86685e
            int r4 = r3.length
            r5 = r0
        L14:
            if (r5 >= r4) goto L25
            boolean r6 = r3[r5]
            r7 = 1
            if (r6 != r7) goto L22
            z3.N r2 = r2.f86682b
            int r2 = r2.f86552c
            if (r2 != r9) goto L25
            return r7
        L22:
            int r5 = r5 + 1
            goto L14
        L25:
            int r1 = r1 + 1
            goto L2
        L28:
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            if (r3 == 0) goto L1a
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<z3.Q> r1 = p509z3.Q.class
            if (r1 == r0) goto Lf
            goto L1a
        Lf:
            z3.Q r3 = (p509z3.Q) r3
            Uf.E<z3.Q$a> r2 = r2.f86676a
            Uf.E<z3.Q$a> r3 = r3.f86676a
            boolean r2 = r2.equals(r3)
            return r2
        L1a:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r0 = this;
            Uf.E<z3.Q$a> r0 = r0.f86676a
            int r0 = r0.hashCode()
            return r0
    }
}
