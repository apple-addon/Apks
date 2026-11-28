package Z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.String f27580h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.lang.String f27581i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.lang.String f27582j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final java.lang.String f27583k = null;
    public static final java.lang.String l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final java.lang.String f27584m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f27587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f27589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f27590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f27591g;

    static {
            java.lang.String r0 = new java.lang.String
            java.lang.String r1 = "FIXED_DIMENSION"
            r0.<init>(r1)
            Z1.c.f27580h = r0
            java.lang.String r0 = new java.lang.String
            java.lang.String r1 = "WRAP_DIMENSION"
            r0.<init>(r1)
            Z1.c.f27581i = r0
            java.lang.String r0 = new java.lang.String
            java.lang.String r1 = "SPREAD_DIMENSION"
            r0.<init>(r1)
            Z1.c.f27582j = r0
            java.lang.String r0 = new java.lang.String
            java.lang.String r1 = "PARENT_DIMENSION"
            r0.<init>(r1)
            Z1.c.f27583k = r0
            java.lang.String r0 = new java.lang.String
            java.lang.String r1 = "PERCENT_DIMENSION"
            r0.<init>(r1)
            Z1.c.l = r0
            java.lang.String r0 = new java.lang.String
            java.lang.String r1 = "RATIO_DIMENSION"
            r0.<init>(r1)
            Z1.c.f27584m = r0
            return
    }

    public c(java.lang.String r3) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f27585a = r0
            r1 = 2147483647(0x7fffffff, float:NaN)
            r2.f27586b = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r2.f27587c = r1
            r2.f27588d = r0
            r1 = 0
            r2.f27589e = r1
            r2.f27591g = r0
            r2.f27590f = r3
            return
    }

    public static Z1.c b(int r2) {
            Z1.c r0 = new Z1.c
            java.lang.String r1 = Z1.c.f27580h
            r0.<init>(r1)
            r1 = 0
            r0.f27590f = r1
            r0.f27588d = r2
            return r0
    }

    public static Z1.c c(java.lang.String r3) {
            Z1.c r0 = new Z1.c
            r0.<init>()
            r1 = 0
            r0.f27585a = r1
            r2 = 2147483647(0x7fffffff, float:NaN)
            r0.f27586b = r2
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.f27587c = r2
            r0.f27588d = r1
            r1 = 0
            r0.f27589e = r1
            r0.f27590f = r3
            r3 = 1
            r0.f27591g = r3
            return r0
    }

    public final void a(p048c2.e r8, int r9) {
            r7 = this;
            java.lang.String r0 = r7.f27589e
            if (r0 == 0) goto L7
            r8.O(r0)
        L7:
            java.lang.String r0 = Z1.c.f27583k
            java.lang.String r1 = Z1.c.l
            java.lang.String r2 = Z1.c.f27581i
            r3 = 1
            r4 = 0
            r5 = 2147483647(0x7fffffff, float:NaN)
            r6 = 2
            if (r9 != 0) goto L64
            boolean r9 = r7.f27591g
            if (r9 == 0) goto L32
            c2.e$b r9 = c2.e.b.MATCH_CONSTRAINT
            r8.S(r9)
            java.lang.String r9 = r7.f27590f
            if (r9 != r2) goto L23
            goto L28
        L23:
            if (r9 != r1) goto L27
            r3 = r6
            goto L28
        L27:
            r3 = r4
        L28:
            int r9 = r7.f27585a
            int r0 = r7.f27586b
            float r7 = r7.f27587c
            r8.T(r3, r9, r0, r7)
            return
        L32:
            int r9 = r7.f27585a
            if (r9 <= 0) goto L3d
            if (r9 >= 0) goto L3b
            r8.f36436e0 = r4
            goto L3d
        L3b:
            r8.f36436e0 = r9
        L3d:
            int r9 = r7.f27586b
            if (r9 >= r5) goto L45
            int[] r1 = r8.f36404D
            r1[r4] = r9
        L45:
            java.lang.String r9 = r7.f27590f
            if (r9 != r2) goto L4f
            c2.e$b r7 = c2.e.b.WRAP_CONTENT
            r8.S(r7)
            return
        L4f:
            if (r9 != r0) goto L57
            c2.e$b r7 = c2.e.b.MATCH_PARENT
            r8.S(r7)
            return
        L57:
            if (r9 != 0) goto Lb2
            c2.e$b r9 = c2.e.b.FIXED
            r8.S(r9)
            int r7 = r7.f27588d
            r8.W(r7)
            return
        L64:
            boolean r9 = r7.f27591g
            if (r9 == 0) goto L81
            c2.e$b r9 = c2.e.b.MATCH_CONSTRAINT
            r8.U(r9)
            java.lang.String r9 = r7.f27590f
            if (r9 != r2) goto L72
            goto L77
        L72:
            if (r9 != r1) goto L76
            r3 = r6
            goto L77
        L76:
            r3 = r4
        L77:
            int r9 = r7.f27585a
            int r0 = r7.f27586b
            float r7 = r7.f27587c
            r8.V(r3, r9, r0, r7)
            return
        L81:
            int r9 = r7.f27585a
            if (r9 <= 0) goto L8c
            if (r9 >= 0) goto L8a
            r8.f36438f0 = r4
            goto L8c
        L8a:
            r8.f36438f0 = r9
        L8c:
            int r9 = r7.f27586b
            if (r9 >= r5) goto L94
            int[] r1 = r8.f36404D
            r1[r3] = r9
        L94:
            java.lang.String r9 = r7.f27590f
            if (r9 != r2) goto L9e
            c2.e$b r7 = c2.e.b.WRAP_CONTENT
            r8.U(r7)
            return
        L9e:
            if (r9 != r0) goto La6
            c2.e$b r7 = c2.e.b.MATCH_PARENT
            r8.U(r7)
            return
        La6:
            if (r9 != 0) goto Lb2
            c2.e$b r9 = c2.e.b.FIXED
            r8.U(r9)
            int r7 = r7.f27588d
            r8.R(r7)
        Lb2:
            return
    }
}
