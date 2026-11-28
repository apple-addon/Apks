package G3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f4588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.TreeSet<G3.s> f4589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList<G3.i.a> f4590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public G3.m f4591e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f4592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f4593b;

        public a(long r1, long r3) {
                r0 = this;
                r0.<init>()
                r0.f4592a = r1
                r0.f4593b = r3
                return
        }
    }

    public i(int r1, java.lang.String r2, G3.m r3) {
            r0 = this;
            r0.<init>()
            r0.f4587a = r1
            r0.f4588b = r2
            r0.f4591e = r3
            java.util.TreeSet r1 = new java.util.TreeSet
            r1.<init>()
            r0.f4589c = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f4590d = r1
            return
    }

    public final boolean a(long r11, long r13) {
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.util.ArrayList<G3.i$a> r2 = r10.f4590d
            int r3 = r2.size()
            if (r1 >= r3) goto L34
            java.lang.Object r2 = r2.get(r1)
            G3.i$a r2 = (G3.i.a) r2
            long r3 = r2.f4593b
            r5 = -1
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            long r8 = r2.f4592a
            if (r7 != 0) goto L1f
            int r2 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r2 < 0) goto L31
            goto L2f
        L1f:
            int r2 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r2 != 0) goto L24
            goto L31
        L24:
            int r2 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r2 > 0) goto L31
            long r5 = r11 + r13
            long r8 = r8 + r3
            int r2 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r2 > 0) goto L31
        L2f:
            r10 = 1
            return r10
        L31:
            int r1 = r1 + 1
            goto L2
        L34:
            return r0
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
            java.lang.Class<G3.i> r3 = G3.i.class
            if (r3 == r2) goto L10
            goto L37
        L10:
            G3.i r5 = (G3.i) r5
            int r2 = r4.f4587a
            int r3 = r5.f4587a
            if (r2 != r3) goto L37
            java.lang.String r2 = r4.f4588b
            java.lang.String r3 = r5.f4588b
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L37
            java.util.TreeSet<G3.s> r2 = r4.f4589c
            java.util.TreeSet<G3.s> r3 = r5.f4589c
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L37
            G3.m r4 = r4.f4591e
            G3.m r5 = r5.f4591e
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L37
            return r0
        L37:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f4587a
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.f4588b
            int r0 = J3.C.a(r0, r1, r2)
            G3.m r3 = r3.f4591e
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }
}
