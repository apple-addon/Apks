package V1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements java.lang.Comparable<V1.g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f23357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f23361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f23362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f23363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f23364h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public V1.g.a f23365j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public V1.b[] f23366k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f23367x;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<V1.g.a> {
        private static final /* synthetic */ V1.g.a[] $VALUES = null;
        public static final V1.g.a CONSTANT = null;
        public static final V1.g.a ERROR = null;
        public static final V1.g.a SLACK = null;
        public static final V1.g.a UNKNOWN = null;
        public static final V1.g.a UNRESTRICTED = null;

        static {
                V1.g$a r0 = new V1.g$a
                java.lang.String r1 = "UNRESTRICTED"
                r2 = 0
                r0.<init>(r1, r2)
                V1.g.a.UNRESTRICTED = r0
                V1.g$a r1 = new V1.g$a
                java.lang.String r2 = "CONSTANT"
                r3 = 1
                r1.<init>(r2, r3)
                V1.g.a.CONSTANT = r1
                V1.g$a r2 = new V1.g$a
                java.lang.String r3 = "SLACK"
                r4 = 2
                r2.<init>(r3, r4)
                V1.g.a.SLACK = r2
                V1.g$a r3 = new V1.g$a
                java.lang.String r4 = "ERROR"
                r5 = 3
                r3.<init>(r4, r5)
                V1.g.a.ERROR = r3
                V1.g$a r4 = new V1.g$a
                java.lang.String r5 = "UNKNOWN"
                r6 = 4
                r4.<init>(r5, r6)
                V1.g.a.UNKNOWN = r4
                V1.g$a[] r0 = new V1.g.a[]{r0, r1, r2, r3, r4}
                V1.g.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static V1.g.a valueOf(java.lang.String r1) {
                java.lang.Class<V1.g$a> r0 = V1.g.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                V1.g$a r1 = (V1.g.a) r1
                return r1
        }

        public static V1.g.a[] values() {
                V1.g$a[] r0 = V1.g.a.$VALUES
                java.lang.Object r0 = r0.clone()
                V1.g$a[] r0 = (V1.g.a[]) r0
                return r0
        }
    }

    public g(V1.g.a r4) {
            r3 = this;
            r3.<init>()
            r0 = -1
            r3.f23358b = r0
            r3.f23359c = r0
            r0 = 0
            r3.f23360d = r0
            r3.f23362f = r0
            r1 = 9
            float[] r2 = new float[r1]
            r3.f23363g = r2
            float[] r1 = new float[r1]
            r3.f23364h = r1
            r1 = 16
            V1.b[] r1 = new V1.b[r1]
            r3.f23366k = r1
            r3.l = r0
            r3.f23367x = r0
            r3.f23365j = r4
            return
    }

    public final void a(V1.b r4) {
            r3 = this;
            r0 = 0
        L1:
            int r1 = r3.l
            if (r0 >= r1) goto Lf
            V1.b[] r1 = r3.f23366k
            r1 = r1[r0]
            if (r1 != r4) goto Lc
            return
        Lc:
            int r0 = r0 + 1
            goto L1
        Lf:
            V1.b[] r0 = r3.f23366k
            int r2 = r0.length
            if (r1 < r2) goto L1f
            int r1 = r0.length
            int r1 = r1 * 2
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            V1.b[] r0 = (V1.b[]) r0
            r3.f23366k = r0
        L1f:
            V1.b[] r0 = r3.f23366k
            int r1 = r3.l
            r0[r1] = r4
            int r1 = r1 + 1
            r3.l = r1
            return
    }

    @Override // java.lang.Comparable
    public final int compareTo(V1.g r1) {
            r0 = this;
            V1.g r1 = (V1.g) r1
            int r0 = r0.f23358b
            int r1 = r1.f23358b
            int r0 = r0 - r1
            return r0
    }

    public final void e(V1.b r5) {
            r4 = this;
            int r0 = r4.l
            r1 = 0
        L3:
            if (r1 >= r0) goto L23
            V1.b[] r2 = r4.f23366k
            r2 = r2[r1]
            if (r2 != r5) goto L20
        Lb:
            int r5 = r0 + (-1)
            if (r1 >= r5) goto L19
            V1.b[] r5 = r4.f23366k
            int r2 = r1 + 1
            r3 = r5[r2]
            r5[r1] = r3
            r1 = r2
            goto Lb
        L19:
            int r5 = r4.l
            int r5 = r5 + (-1)
            r4.l = r5
            return
        L20:
            int r1 = r1 + 1
            goto L3
        L23:
            return
    }

    public final void g() {
            r6 = this;
            V1.g$a r0 = V1.g.a.UNKNOWN
            r6.f23365j = r0
            r0 = 0
            r6.f23360d = r0
            r1 = -1
            r6.f23358b = r1
            r6.f23359c = r1
            r1 = 0
            r6.f23361e = r1
            r6.f23362f = r0
            int r2 = r6.l
            r3 = r0
        L14:
            if (r3 >= r2) goto L1e
            V1.b[] r4 = r6.f23366k
            r5 = 0
            r4[r3] = r5
            int r3 = r3 + 1
            goto L14
        L1e:
            r6.l = r0
            r6.f23367x = r0
            r6.f23357a = r0
            float[] r6 = r6.f23364h
            java.util.Arrays.fill(r6, r1)
            return
    }

    public final void n(V1.d r4, float r5) {
            r3 = this;
            r3.f23361e = r5
            r5 = 1
            r3.f23362f = r5
            int r5 = r3.l
            r0 = -1
            r3.f23359c = r0
            r0 = 0
            r1 = r0
        Lc:
            if (r1 >= r5) goto L18
            V1.b[] r2 = r3.f23366k
            r2 = r2[r1]
            r2.h(r4, r3, r0)
            int r1 = r1 + 1
            goto Lc
        L18:
            r3.l = r0
            return
    }

    public final void o(V1.d r5, V1.b r6) {
            r4 = this;
            int r0 = r4.l
            r1 = 0
            r2 = r1
        L4:
            if (r2 >= r0) goto L10
            V1.b[] r3 = r4.f23366k
            r3 = r3[r2]
            r3.i(r5, r6, r1)
            int r2 = r2 + 1
            goto L4
        L10:
            r4.l = r1
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            int r2 = r2.f23358b
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
