package p113f2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements java.lang.Comparable<p113f2.r> {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final java.lang.String[] f57720T = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.a> f57721H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f57722L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public double[] f57723M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public double[] f57724Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public X1.c f57725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f57726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f57727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f57728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f57729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f57730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f57731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f57732h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f57733j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f57734k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f57735x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p113f2.n f57736y;

    static {
            java.lang.String r4 = "height"
            java.lang.String r5 = "pathRotate"
            java.lang.String r0 = "position"
            java.lang.String r1 = "x"
            java.lang.String r2 = "y"
            java.lang.String r3 = "width"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2, r3, r4, r5}
            p113f2.r.f57720T = r0
            return
    }

    public r() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.f57726b = r0
            r1 = 2143289344(0x7fc00000, float:NaN)
            r3.f57733j = r1
            r2 = -1
            r3.f57734k = r2
            r3.l = r2
            r3.f57735x = r1
            r1 = 0
            r3.f57736y = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r3.f57721H = r1
            r3.f57722L = r0
            r0 = 18
            double[] r1 = new double[r0]
            r3.f57723M = r1
            double[] r0 = new double[r0]
            r3.f57724Q = r0
            return
    }

    public static boolean e(float r1, float r2) {
            boolean r0 = java.lang.Float.isNaN(r1)
            if (r0 != 0) goto L1a
            boolean r0 = java.lang.Float.isNaN(r2)
            if (r0 == 0) goto Ld
            goto L1a
        Ld:
            float r1 = r1 - r2
            float r1 = java.lang.Math.abs(r1)
            r2 = 897988541(0x358637bd, float:1.0E-6)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L26
            goto L24
        L1a:
            boolean r1 = java.lang.Float.isNaN(r1)
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r1 == r2) goto L26
        L24:
            r1 = 1
            return r1
        L26:
            r1 = 0
            return r1
    }

    public static void o(float r11, float r12, float[] r13, int[] r14, double[] r15, double[] r16) {
            r0 = 0
            r1 = 0
            r3 = r0
            r4 = r3
            r5 = r4
            r6 = r5
            r2 = r1
        L7:
            int r7 = r14.length
            r8 = 1
            if (r2 >= r7) goto L28
            r9 = r15[r2]
            float r7 = (float) r9
            r9 = r16[r2]
            r9 = r14[r2]
            if (r9 == r8) goto L24
            r8 = 2
            if (r9 == r8) goto L22
            r8 = 3
            if (r9 == r8) goto L20
            r8 = 4
            if (r9 == r8) goto L1e
            goto L25
        L1e:
            r6 = r7
            goto L25
        L20:
            r4 = r7
            goto L25
        L22:
            r5 = r7
            goto L25
        L24:
            r3 = r7
        L25:
            int r2 = r2 + 1
            goto L7
        L28:
            float r14 = r0 * r4
            r2 = 1073741824(0x40000000, float:2.0)
            float r14 = r14 / r2
            float r3 = r3 - r14
            float r14 = r0 * r6
            float r14 = r14 / r2
            float r5 = r5 - r14
            r14 = 1065353216(0x3f800000, float:1.0)
            float r4 = r4 * r14
            float r6 = r6 * r14
            float r4 = r4 + r3
            float r6 = r6 + r5
            float r2 = r14 - r11
            float r2 = r2 * r3
            float r4 = r4 * r11
            float r4 = r4 + r2
            float r4 = r4 + r0
            r13[r1] = r4
            float r14 = r14 - r12
            float r14 = r14 * r5
            float r6 = r6 * r12
            float r6 = r6 + r14
            float r6 = r6 + r0
            r13[r8] = r6
            return
    }

    public final void a(androidx.constraintlayout.widget.c.a r6) {
            r5 = this;
            androidx.constraintlayout.widget.c$c r0 = r6.f30302d
            java.lang.String r0 = r0.f30389d
            X1.c r0 = X1.c.c(r0)
            r5.f57725a = r0
            androidx.constraintlayout.widget.c$c r0 = r6.f30302d
            int r1 = r0.f30390e
            r5.f57734k = r1
            int r1 = r0.f30387b
            r5.l = r1
            float r1 = r0.f30393h
            r5.f57733j = r1
            int r0 = r0.f30391f
            r5.f57726b = r0
            androidx.constraintlayout.widget.c$b r0 = r6.f30303e
            float r0 = r0.f30321C
            r5.f57735x = r0
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r0 = r6.f30305g
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        L2c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5b
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r2 = r6.f30305g
            java.lang.Object r2 = r2.get(r1)
            androidx.constraintlayout.widget.a r2 = (androidx.constraintlayout.widget.a) r2
            if (r2 == 0) goto L2c
            int[] r3 = androidx.constraintlayout.widget.a.C0350a.f30281a
            androidx.constraintlayout.widget.a$b r4 = r2.f30275c
            int r4 = r4.ordinal()
            r3 = r3[r4]
            r4 = 1
            if (r3 == r4) goto L2c
            r4 = 2
            if (r3 == r4) goto L2c
            r4 = 3
            if (r3 == r4) goto L2c
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.a> r3 = r5.f57721H
            r3.put(r1, r2)
            goto L2c
        L5b:
            return
    }

    @Override // java.lang.Comparable
    public final int compareTo(p113f2.r r1) {
            r0 = this;
            f2.r r1 = (p113f2.r) r1
            float r0 = r0.f57728d
            float r1 = r1.f57728d
            int r0 = java.lang.Float.compare(r0, r1)
            return r0
    }

    public final void g(double r15, int[] r17, double[] r18, float[] r19, int r20) {
            r14 = this;
            r0 = r17
            float r1 = r14.f57729e
            float r2 = r14.f57730f
            float r3 = r14.f57731g
            float r4 = r14.f57732h
            r5 = 0
            r6 = r5
        Lc:
            int r7 = r0.length
            r8 = 2
            r9 = 1
            if (r6 >= r7) goto L2b
            r10 = r18[r6]
            float r7 = (float) r10
            r10 = r0[r6]
            if (r10 == r9) goto L27
            if (r10 == r8) goto L25
            r8 = 3
            if (r10 == r8) goto L23
            r8 = 4
            if (r10 == r8) goto L21
            goto L28
        L21:
            r4 = r7
            goto L28
        L23:
            r3 = r7
            goto L28
        L25:
            r2 = r7
            goto L28
        L27:
            r1 = r7
        L28:
            int r6 = r6 + 1
            goto Lc
        L2b:
            f2.n r14 = r14.f57736y
            r0 = 1073741824(0x40000000, float:2.0)
            if (r14 == 0) goto L58
            float[] r6 = new float[r8]
            float[] r7 = new float[r8]
            r10 = r15
            r14.b(r10, r6, r7)
            r14 = r6[r5]
            r5 = r6[r9]
            double r6 = (double) r14
            double r10 = (double) r1
            double r1 = (double) r2
            double r12 = java.lang.Math.sin(r1)
            double r12 = r12 * r10
            double r12 = r12 + r6
            float r14 = r3 / r0
            double r6 = (double) r14
            double r12 = r12 - r6
            float r14 = (float) r12
            double r5 = (double) r5
            double r1 = java.lang.Math.cos(r1)
            double r1 = r1 * r10
            double r5 = r5 - r1
            float r1 = r4 / r0
            double r1 = (double) r1
            double r5 = r5 - r1
            float r2 = (float) r5
            r1 = r14
        L58:
            float r3 = r3 / r0
            float r3 = r3 + r1
            r14 = 0
            float r3 = r3 + r14
            r19[r20] = r3
            int r1 = r20 + 1
            float r4 = r4 / r0
            float r4 = r4 + r2
            float r4 = r4 + r14
            r19[r1] = r4
            return
    }

    public final void n(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.f57729e = r1
            r0.f57730f = r2
            r0.f57731g = r3
            r0.f57732h = r4
            return
    }

    public final void p(p113f2.n r6, p113f2.r r7) {
            r5 = this;
            float r0 = r5.f57729e
            float r1 = r5.f57731g
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            float r1 = r1 + r0
            float r0 = r7.f57729e
            float r1 = r1 - r0
            float r0 = r7.f57731g
            float r0 = r0 / r2
            float r1 = r1 - r0
            double r0 = (double) r1
            float r3 = r5.f57730f
            float r4 = r5.f57732h
            float r4 = r4 / r2
            float r4 = r4 + r3
            float r3 = r7.f57730f
            float r4 = r4 - r3
            float r7 = r7.f57732h
            float r7 = r7 / r2
            float r4 = r4 - r7
            double r2 = (double) r4
            r5.f57736y = r6
            double r6 = java.lang.Math.hypot(r2, r0)
            float r6 = (float) r6
            r5.f57729e = r6
            float r6 = r5.f57735x
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 == 0) goto L3d
            double r6 = java.lang.Math.atan2(r2, r0)
            r0 = 4609753056924675352(0x3ff921fb54442d18, double:1.5707963267948966)
            double r6 = r6 + r0
            float r6 = (float) r6
            r5.f57730f = r6
            return
        L3d:
            float r6 = r5.f57735x
            double r6 = (double) r6
            double r6 = java.lang.Math.toRadians(r6)
            float r6 = (float) r6
            r5.f57730f = r6
            return
    }
}
