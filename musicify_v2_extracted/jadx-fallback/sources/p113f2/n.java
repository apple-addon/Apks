package p113f2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public p113f2.k[] f57587A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f57588B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f57589C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public android.view.View f57590D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f57591E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public float f57592F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public android.view.animation.Interpolator f57593G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f57594H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Rect f57595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.view.View f57596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f57598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f57599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p113f2.r f57600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p113f2.r f57601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p113f2.l f57602h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p113f2.l f57603i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public X1.b[] f57604j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public X1.a f57605k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f57606m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f57607n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int[] f57608o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public double[] f57609p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public double[] f57610q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public java.lang.String[] f57611r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int[] f57612s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float[] f57613t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final java.util.ArrayList<p113f2.r> f57614u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final float[] f57615v;
    public final java.util.ArrayList<p113f2.d> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.util.HashMap<java.lang.String, p092e2.e> f57616x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.util.HashMap<java.lang.String, p092e2.d> f57617y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public java.util.HashMap<java.lang.String, p092e2.c> f57618z;

    public n(android.view.View r5) {
            r4 = this;
            r4.<init>()
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r4.f57595a = r0
            r0 = 0
            r4.f57598d = r0
            r1 = -1
            r4.f57599e = r1
            f2.r r2 = new f2.r
            r2.<init>()
            r4.f57600f = r2
            f2.r r2 = new f2.r
            r2.<init>()
            r4.f57601g = r2
            f2.l r2 = new f2.l
            r2.<init>()
            r4.f57602h = r2
            f2.l r2 = new f2.l
            r2.<init>()
            r4.f57603i = r2
            r2 = 2143289344(0x7fc00000, float:NaN)
            r4.l = r2
            r3 = 0
            r4.f57606m = r3
            r3 = 1065353216(0x3f800000, float:1.0)
            r4.f57607n = r3
            r3 = 4
            float[] r3 = new float[r3]
            r4.f57613t = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r4.f57614u = r3
            r3 = 1
            float[] r3 = new float[r3]
            r4.f57615v = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r4.w = r3
            r4.f57588B = r1
            r4.f57589C = r1
            r3 = 0
            r4.f57590D = r3
            r4.f57591E = r1
            r4.f57592F = r2
            r4.f57593G = r3
            r4.f57594H = r0
            r4.f57596b = r5
            int r0 = r5.getId()
            r4.f57597c = r0
            android.view.ViewGroup$LayoutParams r4 = r5.getLayoutParams()
            boolean r5 = r4 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r5 == 0) goto L73
            androidx.constraintlayout.widget.ConstraintLayout$b r4 = (androidx.constraintlayout.widget.ConstraintLayout.b) r4
            r4.getClass()
        L73:
            return
    }

    public static void f(android.graphics.Rect r2, android.graphics.Rect r3, int r4, int r5, int r6) {
            r0 = 1
            r1 = 2
            if (r4 == r0) goto L97
            if (r4 == r1) goto L69
            r0 = 3
            if (r4 == r0) goto L3b
            r6 = 4
            if (r4 == r6) goto Ld
            return
        Ld:
            int r4 = r2.left
            int r6 = r2.right
            int r4 = r4 + r6
            int r6 = r2.bottom
            int r0 = r2.top
            int r6 = r6 + r0
            int r0 = r2.width()
            int r0 = r0 + r6
            int r0 = r0 / r1
            int r5 = r5 - r0
            r3.left = r5
            int r5 = r2.height()
            int r4 = r4 - r5
            int r4 = r4 / r1
            r3.top = r4
            int r4 = r3.left
            int r5 = r2.width()
            int r5 = r5 + r4
            r3.right = r5
            int r4 = r3.top
            int r2 = r2.height()
            int r2 = r2 + r4
            r3.bottom = r2
            return
        L3b:
            int r4 = r2.left
            int r5 = r2.right
            int r4 = r4 + r5
            int r5 = r2.height()
            int r5 = r5 / r1
            int r0 = r2.top
            int r5 = r5 + r0
            int r0 = r4 / 2
            int r5 = r5 - r0
            r3.left = r5
            int r5 = r2.height()
            int r5 = r5 + r4
            int r5 = r5 / r1
            int r6 = r6 - r5
            r3.top = r6
            int r4 = r3.left
            int r5 = r2.width()
            int r5 = r5 + r4
            r3.right = r5
            int r4 = r3.top
            int r2 = r2.height()
            int r2 = r2 + r4
            r3.bottom = r2
            return
        L69:
            int r4 = r2.left
            int r6 = r2.right
            int r4 = r4 + r6
            int r6 = r2.top
            int r0 = r2.bottom
            int r6 = r6 + r0
            int r0 = r2.width()
            int r0 = r0 + r6
            int r0 = r0 / r1
            int r5 = r5 - r0
            r3.left = r5
            int r5 = r2.height()
            int r4 = r4 - r5
            int r4 = r4 / r1
            r3.top = r4
            int r4 = r3.left
            int r5 = r2.width()
            int r5 = r5 + r4
            r3.right = r5
            int r4 = r3.top
            int r2 = r2.height()
            int r2 = r2 + r4
            r3.bottom = r2
            return
        L97:
            int r4 = r2.left
            int r5 = r2.right
            int r4 = r4 + r5
            int r5 = r2.top
            int r0 = r2.bottom
            int r5 = r5 + r0
            int r0 = r2.width()
            int r5 = r5 - r0
            int r5 = r5 / r1
            r3.left = r5
            int r5 = r2.height()
            int r5 = r5 + r4
            int r5 = r5 / r1
            int r6 = r6 - r5
            r3.top = r6
            int r4 = r3.left
            int r5 = r2.width()
            int r5 = r5 + r4
            r3.right = r5
            int r4 = r3.top
            int r2 = r2.height()
            int r2 = r2 + r4
            r3.bottom = r2
            return
    }

    public final float a(float r11, float[] r12) {
            r10 = this;
            r0 = 0
            r1 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r12 == 0) goto L9
            r12[r1] = r2
            goto L28
        L9:
            float r3 = r10.f57607n
            double r4 = (double) r3
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L28
            float r4 = r10.f57606m
            int r5 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r5 >= 0) goto L19
            r11 = r0
        L19:
            int r5 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r5 <= 0) goto L28
            double r8 = (double) r11
            int r5 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r5 >= 0) goto L28
            float r11 = r11 - r4
            float r11 = r11 * r3
            float r11 = java.lang.Math.min(r11, r2)
        L28:
            f2.r r3 = r10.f57600f
            X1.c r3 = r3.f57725a
            java.util.ArrayList<f2.r> r10 = r10.f57614u
            java.util.Iterator r10 = r10.iterator()
            r4 = 2143289344(0x7fc00000, float:NaN)
        L34:
            boolean r5 = r10.hasNext()
            if (r5 == 0) goto L56
            java.lang.Object r5 = r10.next()
            f2.r r5 = (p113f2.r) r5
            X1.c r6 = r5.f57725a
            if (r6 == 0) goto L34
            float r7 = r5.f57727c
            int r8 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r8 >= 0) goto L4d
            r3 = r6
            r0 = r7
            goto L34
        L4d:
            boolean r6 = java.lang.Float.isNaN(r4)
            if (r6 == 0) goto L34
            float r4 = r5.f57727c
            goto L34
        L56:
            if (r3 == 0) goto L75
            boolean r10 = java.lang.Float.isNaN(r4)
            if (r10 == 0) goto L5f
            goto L60
        L5f:
            r2 = r4
        L60:
            float r11 = r11 - r0
            float r2 = r2 - r0
            float r11 = r11 / r2
            double r10 = (double) r11
            double r4 = r3.a(r10)
            float r4 = (float) r4
            float r4 = r4 * r2
            float r4 = r4 + r0
            if (r12 == 0) goto L74
            double r10 = r3.b(r10)
            float r10 = (float) r10
            r12[r1] = r10
        L74:
            return r4
        L75:
            return r11
    }

    public final void b(double r24, float[] r26, float[] r27) {
            r23 = this;
            r0 = r23
            r1 = r24
            r3 = r27
            r4 = 4
            double[] r5 = new double[r4]
            double[] r6 = new double[r4]
            X1.b[] r7 = r0.f57604j
            r8 = 0
            r7 = r7[r8]
            r7.c(r1, r5)
            X1.b[] r7 = r0.f57604j
            r7 = r7[r8]
            r7.e(r1, r6)
            r7 = 0
            java.util.Arrays.fill(r3, r7)
            int[] r9 = r0.f57608o
            f2.r r0 = r0.f57600f
            float r10 = r0.f57729e
            float r11 = r0.f57730f
            float r12 = r0.f57731g
            float r13 = r0.f57732h
            r15 = r7
            r16 = r15
            r17 = r16
            r18 = r17
            r14 = r8
            r19 = r14
        L34:
            int r8 = r9.length
            if (r14 >= r8) goto L69
            r8 = r5
            r4 = r8[r14]
            float r4 = (float) r4
            r5 = r4
            r3 = r6[r14]
            float r3 = (float) r3
            r4 = r9[r14]
            r22 = r3
            r3 = 1
            if (r4 == r3) goto L5e
            r3 = 2
            if (r4 == r3) goto L59
            r3 = 3
            if (r4 == r3) goto L54
            r3 = 4
            if (r4 == r3) goto L50
            goto L62
        L50:
            r13 = r5
            r18 = r22
            goto L62
        L54:
            r3 = 4
            r12 = r5
            r16 = r22
            goto L62
        L59:
            r3 = 4
            r11 = r5
            r7 = r22
            goto L62
        L5e:
            r3 = 4
            r10 = r5
            r15 = r22
        L62:
            int r14 = r14 + 1
            r4 = r3
            r5 = r8
            r3 = r27
            goto L34
        L69:
            r3 = 1073741824(0x40000000, float:2.0)
            float r16 = r16 / r3
            float r16 = r16 + r15
            float r18 = r18 / r3
            float r18 = r18 + r7
            f2.n r0 = r0.f57736y
            if (r0 == 0) goto Ld1
            r4 = 2
            float[] r5 = new float[r4]
            float[] r4 = new float[r4]
            r0.b(r1, r5, r4)
            r0 = r5[r19]
            r1 = 1
            r2 = r5[r1]
            r5 = r4[r19]
            r4 = r4[r1]
            double r0 = (double) r0
            double r8 = (double) r10
            double r10 = (double) r11
            double r20 = java.lang.Math.sin(r10)
            double r20 = r20 * r8
            double r20 = r20 + r0
            float r0 = r12 / r3
            double r0 = (double) r0
            double r0 = r20 - r0
            float r0 = (float) r0
            double r1 = (double) r2
            double r20 = java.lang.Math.cos(r10)
            double r20 = r20 * r8
            double r1 = r1 - r20
            float r6 = r13 / r3
            double r8 = (double) r6
            double r1 = r1 - r8
            float r1 = (float) r1
            double r5 = (double) r5
            double r8 = (double) r15
            double r14 = java.lang.Math.sin(r10)
            double r14 = r14 * r8
            double r14 = r14 + r5
            double r5 = java.lang.Math.cos(r10)
            r2 = r3
            r24 = r4
            double r3 = (double) r7
            double r5 = r5 * r3
            double r5 = r5 + r14
            float r5 = (float) r5
            r6 = r24
            double r6 = (double) r6
            double r14 = java.lang.Math.cos(r10)
            double r14 = r14 * r8
            double r6 = r6 - r14
            double r8 = java.lang.Math.sin(r10)
            double r8 = r8 * r3
            double r8 = r8 + r6
            float r3 = (float) r8
            r10 = r0
            r11 = r1
            r18 = r3
            r16 = r5
            goto Ld2
        Ld1:
            r2 = r3
        Ld2:
            float r12 = r12 / r2
            float r12 = r12 + r10
            float r12 = r12 + r17
            r26[r19] = r12
            float r13 = r13 / r2
            float r13 = r13 + r11
            float r13 = r13 + r17
            r1 = 1
            r26[r1] = r13
            r27[r19] = r16
            r27[r1] = r18
            return
    }

    public final float c() {
            r21 = this;
            r0 = r21
            r1 = 2
            float[] r7 = new float[r1]
            r1 = 99
            float r1 = (float) r1
            r9 = 1065353216(0x3f800000, float:1.0)
            float r1 = r9 / r1
            r2 = 0
            r12 = r2
            r14 = r12
            r2 = 0
            r3 = 0
        L12:
            r4 = 100
            if (r2 >= r4) goto Lab
            float r4 = (float) r2
            float r4 = r4 * r1
            double r5 = (double) r4
            f2.r r8 = r0.f57600f
            X1.c r8 = r8.f57725a
            java.util.ArrayList<f2.r> r9 = r0.f57614u
            java.util.Iterator r9 = r9.iterator()
            r16 = 2143289344(0x7fc00000, float:NaN)
            r17 = 0
        L27:
            boolean r18 = r9.hasNext()
            if (r18 == 0) goto L54
            java.lang.Object r18 = r9.next()
            r10 = r18
            f2.r r10 = (p113f2.r) r10
            r18 = 0
            X1.c r11 = r10.f57725a
            r19 = r1
            if (r11 == 0) goto L51
            float r1 = r10.f57727c
            int r20 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r20 >= 0) goto L47
            r17 = r1
            r8 = r11
            goto L51
        L47:
            boolean r1 = java.lang.Float.isNaN(r16)
            if (r1 == 0) goto L51
            float r1 = r10.f57727c
            r16 = r1
        L51:
            r1 = r19
            goto L27
        L54:
            r19 = r1
            r18 = 0
            if (r8 == 0) goto L73
            boolean r1 = java.lang.Float.isNaN(r16)
            if (r1 == 0) goto L62
            r16 = 1065353216(0x3f800000, float:1.0)
        L62:
            float r4 = r4 - r17
            float r16 = r16 - r17
            float r4 = r4 / r16
            double r4 = (double) r4
            double r4 = r8.a(r4)
            float r1 = (float) r4
            float r1 = r1 * r16
            float r1 = r1 + r17
            double r5 = (double) r1
        L73:
            X1.b[] r1 = r0.f57604j
            r1 = r1[r18]
            double[] r4 = r0.f57609p
            r1.c(r5, r4)
            r10 = r3
            r3 = r5
            int[] r5 = r0.f57608o
            double[] r6 = r0.f57609p
            r8 = 0
            r11 = r2
            f2.r r2 = r0.f57600f
            r2.g(r3, r5, r6, r7, r8)
            r1 = 1
            if (r11 <= 0) goto L9c
            double r2 = (double) r10
            r4 = r7[r1]
            double r4 = (double) r4
            double r14 = r14 - r4
            r4 = r7[r18]
            double r4 = (double) r4
            double r12 = r12 - r4
            double r4 = java.lang.Math.hypot(r14, r12)
            double r4 = r4 + r2
            float r3 = (float) r4
            goto L9d
        L9c:
            r3 = r10
        L9d:
            r2 = r7[r18]
            double r12 = (double) r2
            r1 = r7[r1]
            double r14 = (double) r1
            int r2 = r11 + 1
            r1 = r19
            r9 = 1065353216(0x3f800000, float:1.0)
            goto L12
        Lab:
            r10 = r3
            return r10
    }

    public final boolean d(float r37, long r38, M0.k r40, android.view.View r41) {
            r36 = this;
            r0 = r36
            r6 = r41
            r1 = 0
            r2 = r37
            float r2 = r0.a(r2, r1)
            int r3 = r0.f57591E
            r8 = 1065353216(0x3f800000, float:1.0)
            r9 = -1
            if (r3 == r9) goto L41
            float r3 = (float) r3
            float r3 = r8 / r3
            float r4 = r2 / r3
            double r4 = (double) r4
            double r4 = java.lang.Math.floor(r4)
            float r4 = (float) r4
            float r4 = r4 * r3
            float r2 = r2 % r3
            float r2 = r2 / r3
            float r5 = r0.f57592F
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L2c
            float r5 = r0.f57592F
            float r2 = r2 + r5
            float r2 = r2 % r8
        L2c:
            android.view.animation.Interpolator r5 = r0.f57593G
            if (r5 == 0) goto L35
            float r2 = r5.getInterpolation(r2)
            goto L3f
        L35:
            double r10 = (double) r2
            r12 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r2 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r2 <= 0) goto L3e
            r2 = r8
            goto L3f
        L3e:
            r2 = 0
        L3f:
            float r2 = r2 * r3
            float r2 = r2 + r4
        L41:
            java.util.HashMap<java.lang.String, e2.d> r3 = r0.f57617y
            if (r3 == 0) goto L5d
            java.util.Collection r3 = r3.values()
            java.util.Iterator r3 = r3.iterator()
        L4d:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L5d
            java.lang.Object r4 = r3.next()
            e2.d r4 = (p092e2.d) r4
            r4.d(r6, r2)
            goto L4d
        L5d:
            java.util.HashMap<java.lang.String, e2.e> r3 = r0.f57616x
            r10 = 0
            if (r3 == 0) goto L8c
            java.util.Collection r3 = r3.values()
            java.util.Iterator r11 = r3.iterator()
            r12 = r1
            r13 = r10
        L6c:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L8a
            java.lang.Object r1 = r11.next()
            e2.e r1 = (p092e2.e) r1
            boolean r3 = r1 instanceof e2.e.d
            if (r3 == 0) goto L80
            r12 = r1
            e2.e$d r12 = (e2.e.d) r12
            goto L6c
        L80:
            r3 = r38
            r5 = r40
            boolean r1 = r1.e(r2, r3, r5, r6)
            r13 = r13 | r1
            goto L6c
        L8a:
            r1 = r12
            goto L8d
        L8c:
            r13 = r10
        L8d:
            X1.b[] r3 = r0.f57604j
            f2.r r11 = r0.f57600f
            if (r3 == 0) goto L3c1
            r3 = r3[r10]
            double r14 = (double) r2
            r37 = 1056964608(0x3f000000, float:0.5)
            double[] r5 = r0.f57609p
            r3.c(r14, r5)
            X1.b[] r3 = r0.f57604j
            r3 = r3[r10]
            double[] r5 = r0.f57610q
            r3.e(r14, r5)
            X1.a r3 = r0.f57605k
            if (r3 == 0) goto Lbc
            double[] r5 = r0.f57609p
            r16 = r8
            int r8 = r5.length
            if (r8 <= 0) goto Lbe
            r3.c(r14, r5)
            X1.a r3 = r0.f57605k
            double[] r5 = r0.f57610q
            r3.e(r14, r5)
            goto Lbe
        Lbc:
            r16 = r8
        Lbe:
            boolean r3 = r0.f57594H
            if (r3 != 0) goto L295
            int[] r3 = r0.f57608o
            double[] r8 = r0.f57609p
            r17 = 1073741824(0x40000000, float:2.0)
            double[] r5 = r0.f57610q
            boolean r9 = r0.f57598d
            r18 = r10
            float r10 = r11.f57729e
            float r4 = r11.f57730f
            float r7 = r11.f57731g
            r20 = 1
            float r12 = r11.f57732h
            r21 = r1
            int r1 = r3.length
            if (r1 == 0) goto Lf9
            double[] r1 = r11.f57723M
            int r1 = r1.length
            r22 = r4
            int r4 = r3.length
            int r4 = r4 + (-1)
            r4 = r3[r4]
            if (r1 > r4) goto Lfb
            int r1 = r3.length
            int r1 = r1 + (-1)
            r1 = r3[r1]
            int r1 = r1 + 1
            double[] r4 = new double[r1]
            r11.f57723M = r4
            double[] r1 = new double[r1]
            r11.f57724Q = r1
            goto Lfb
        Lf9:
            r22 = r4
        Lfb:
            double[] r1 = r11.f57723M
            r23 = r7
            r4 = r8
            r7 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            java.util.Arrays.fill(r1, r7)
            r1 = r18
        L107:
            int r7 = r3.length
            if (r1 >= r7) goto L11b
            double[] r7 = r11.f57723M
            r8 = r3[r1]
            r24 = r4[r1]
            r7[r8] = r24
            double[] r7 = r11.f57724Q
            r24 = r5[r1]
            r7[r8] = r24
            int r1 = r1 + 1
            goto L107
        L11b:
            r1 = 2143289344(0x7fc00000, float:NaN)
            r25 = r9
            r3 = r18
            r4 = r22
            r22 = r23
            r7 = 0
            r8 = 0
            r23 = 0
            r24 = 0
        L12b:
            double[] r9 = r11.f57723M
            r26 = r12
            int r12 = r9.length
            r27 = r9
            if (r3 >= r12) goto L196
            r27 = r27[r3]
            boolean r12 = java.lang.Double.isNaN(r27)
            if (r12 == 0) goto L13e
            r12 = r10
            goto L16d
        L13e:
            double[] r12 = r11.f57723M
            r27 = r12[r3]
            boolean r12 = java.lang.Double.isNaN(r27)
            r27 = 0
            if (r12 == 0) goto L14e
        L14a:
            r12 = r10
            r9 = r27
            goto L155
        L14e:
            double[] r12 = r11.f57723M
            r29 = r12[r3]
            double r27 = r29 + r27
            goto L14a
        L155:
            float r9 = (float) r9
            double[] r10 = r11.f57724Q
            r27 = r9
            r9 = r10[r3]
            float r9 = (float) r9
            r10 = r20
            if (r3 == r10) goto L18c
            r10 = 2
            if (r3 == r10) goto L185
            r10 = 3
            if (r3 == r10) goto L17d
            r10 = 4
            if (r3 == r10) goto L177
            r9 = 5
            if (r3 == r9) goto L171
        L16d:
            r10 = r12
            r12 = r26
            goto L191
        L171:
            r10 = r12
            r12 = r26
            r1 = r27
            goto L191
        L177:
            r24 = r9
            r10 = r12
            r12 = r27
            goto L191
        L17d:
            r23 = r9
            r10 = r12
            r12 = r26
            r22 = r27
            goto L191
        L185:
            r7 = r9
            r10 = r12
            r12 = r26
            r4 = r27
            goto L191
        L18c:
            r8 = r9
            r12 = r26
            r10 = r27
        L191:
            int r3 = r3 + 1
            r20 = 1
            goto L12b
        L196:
            r12 = r10
            f2.n r3 = r11.f57736y
            if (r3 == 0) goto L22e
            r10 = 2
            float[] r9 = new float[r10]
            r27 = r12
            float[] r12 = new float[r10]
            r3.b(r14, r9, r12)
            r3 = r9[r18]
            r20 = 1
            r9 = r9[r20]
            r10 = r12[r18]
            r12 = r12[r20]
            r28 = r13
            r30 = r14
            double r13 = (double) r3
            r23 = r13
            r3 = r27
            double r13 = (double) r3
            double r3 = (double) r4
            double r32 = java.lang.Math.sin(r3)
            double r32 = r32 * r13
            double r32 = r32 + r23
            float r15 = r22 / r17
            r23 = r3
            double r3 = (double) r15
            double r3 = r32 - r3
            float r3 = (float) r3
            r15 = r3
            double r3 = (double) r9
            double r32 = java.lang.Math.cos(r23)
            double r32 = r32 * r13
            double r3 = r3 - r32
            float r9 = r26 / r17
            r32 = r3
            double r3 = (double) r9
            double r3 = r32 - r3
            float r4 = (float) r3
            double r9 = (double) r10
            r27 = r4
            double r3 = (double) r8
            double r32 = java.lang.Math.sin(r23)
            double r32 = r32 * r3
            double r32 = r32 + r9
            double r8 = java.lang.Math.cos(r23)
            double r8 = r8 * r13
            r34 = r3
            double r3 = (double) r7
            double r8 = r8 * r3
            double r8 = r8 + r32
            float r7 = (float) r8
            double r8 = (double) r12
            double r32 = java.lang.Math.cos(r23)
            double r32 = r32 * r34
            double r8 = r8 - r32
            double r23 = java.lang.Math.sin(r23)
            double r23 = r23 * r13
            double r23 = r23 * r3
            double r3 = r23 + r8
            float r3 = (float) r3
            int r4 = r5.length
            r10 = 2
            if (r4 < r10) goto L214
            double r8 = (double) r7
            r5[r18] = r8
            double r8 = (double) r3
            r20 = 1
            r5[r20] = r8
        L214:
            boolean r4 = java.lang.Float.isNaN(r1)
            if (r4 != 0) goto L22a
            double r4 = (double) r1
            double r8 = (double) r3
            double r12 = (double) r7
            double r7 = java.lang.Math.atan2(r8, r12)
            double r7 = java.lang.Math.toDegrees(r7)
            double r7 = r7 + r4
            float r1 = (float) r7
            r6.setRotation(r1)
        L22a:
            r10 = r15
            r4 = r27
            goto L255
        L22e:
            r3 = r12
            r28 = r13
            r30 = r14
            boolean r5 = java.lang.Float.isNaN(r1)
            if (r5 != 0) goto L254
            float r23 = r23 / r17
            float r5 = r23 + r8
            float r24 = r24 / r17
            float r7 = r24 + r7
            r8 = 0
            double r9 = (double) r8
            double r12 = (double) r1
            double r7 = (double) r7
            double r14 = (double) r5
            double r7 = java.lang.Math.atan2(r7, r14)
            double r7 = java.lang.Math.toDegrees(r7)
            double r7 = r7 + r12
            double r7 = r7 + r9
            float r1 = (float) r7
            r6.setRotation(r1)
        L254:
            r10 = r3
        L255:
            boolean r1 = r6 instanceof p113f2.c
            if (r1 == 0) goto L262
            r1 = r6
            f2.c r1 = (p113f2.c) r1
            r1.a()
        L25f:
            r1 = r18
            goto L292
        L262:
            float r10 = r10 + r37
            int r1 = (int) r10
            float r4 = r4 + r37
            int r3 = (int) r4
            float r10 = r10 + r22
            int r5 = (int) r10
            float r4 = r4 + r26
            int r4 = (int) r4
            int r7 = r5 - r1
            int r8 = r4 - r3
            int r9 = r6.getMeasuredWidth()
            if (r7 != r9) goto L281
            int r9 = r6.getMeasuredHeight()
            if (r8 == r9) goto L27f
            goto L281
        L27f:
            if (r25 == 0) goto L28e
        L281:
            r9 = 1073741824(0x40000000, float:2.0)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r9)
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r9)
            r6.measure(r7, r8)
        L28e:
            r6.layout(r1, r3, r5, r4)
            goto L25f
        L292:
            r0.f57598d = r1
            goto L29d
        L295:
            r21 = r1
            r28 = r13
            r30 = r14
            r17 = 1073741824(0x40000000, float:2.0)
        L29d:
            int r1 = r0.f57589C
            r3 = -1
            if (r1 == r3) goto L2fe
            android.view.View r1 = r0.f57590D
            if (r1 != 0) goto L2b4
            android.view.ViewParent r1 = r6.getParent()
            android.view.View r1 = (android.view.View) r1
            int r3 = r0.f57589C
            android.view.View r1 = r1.findViewById(r3)
            r0.f57590D = r1
        L2b4:
            android.view.View r1 = r0.f57590D
            if (r1 == 0) goto L2fe
            int r1 = r1.getTop()
            android.view.View r3 = r0.f57590D
            int r3 = r3.getBottom()
            int r3 = r3 + r1
            float r1 = (float) r3
            float r1 = r1 / r17
            android.view.View r3 = r0.f57590D
            int r3 = r3.getLeft()
            android.view.View r4 = r0.f57590D
            int r4 = r4.getRight()
            int r4 = r4 + r3
            float r3 = (float) r4
            float r3 = r3 / r17
            int r4 = r6.getRight()
            int r5 = r6.getLeft()
            int r4 = r4 - r5
            if (r4 <= 0) goto L2fe
            int r4 = r6.getBottom()
            int r5 = r6.getTop()
            int r4 = r4 - r5
            if (r4 <= 0) goto L2fe
            int r4 = r6.getLeft()
            float r4 = (float) r4
            float r3 = r3 - r4
            int r4 = r6.getTop()
            float r4 = (float) r4
            float r1 = r1 - r4
            r6.setPivotX(r3)
            r6.setPivotY(r1)
        L2fe:
            java.util.HashMap<java.lang.String, e2.d> r1 = r0.f57617y
            if (r1 == 0) goto L33a
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        L30a:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L33a
            java.lang.Object r3 = r1.next()
            X1.j r3 = (X1.j) r3
            boolean r4 = r3 instanceof p092e2.d.C0666d
            if (r4 == 0) goto L30a
            double[] r4 = r0.f57610q
            int r5 = r4.length
            r10 = 1
            if (r5 <= r10) goto L30a
            e2.d$d r3 = (p092e2.d.C0666d) r3
            r18 = 0
            r7 = r4[r18]
            r4 = r4[r10]
            float r3 = r3.a(r2)
            double r4 = java.lang.Math.atan2(r4, r7)
            double r4 = java.lang.Math.toDegrees(r4)
            float r4 = (float) r4
            float r3 = r3 + r4
            r6.setRotation(r3)
            goto L30a
        L33a:
            if (r21 == 0) goto L362
            double[] r1 = r0.f57610q
            r18 = 0
            r7 = r1[r18]
            r20 = 1
            r9 = r1[r20]
            r3 = r38
            r5 = r40
            r1 = r21
            float r3 = r1.d(r2, r3, r5, r6)
            double r4 = java.lang.Math.atan2(r9, r7)
            double r4 = java.lang.Math.toDegrees(r4)
            float r4 = (float) r4
            float r3 = r3 + r4
            r6.setRotation(r3)
            boolean r1 = r1.f25484h
            r13 = r28 | r1
            goto L364
        L362:
            r13 = r28
        L364:
            r10 = 1
        L365:
            X1.b[] r1 = r0.f57604j
            int r3 = r1.length
            if (r10 >= r3) goto L387
            r1 = r1[r10]
            float[] r3 = r0.f57613t
            r4 = r30
            r1.d(r4, r3)
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.a> r1 = r11.f57721H
            java.lang.String[] r7 = r0.f57611r
            int r8 = r10 + (-1)
            r7 = r7[r8]
            java.lang.Object r1 = r1.get(r7)
            androidx.constraintlayout.widget.a r1 = (androidx.constraintlayout.widget.a) r1
            p092e2.a.b(r1, r6, r3)
            int r10 = r10 + 1
            goto L365
        L387:
            f2.l r1 = r0.f57602h
            int r3 = r1.f57575b
            if (r3 != 0) goto L3af
            r19 = 0
            int r3 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r3 > 0) goto L399
            int r1 = r1.f57576c
            r6.setVisibility(r1)
            goto L3af
        L399:
            int r3 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            f2.l r4 = r0.f57603i
            if (r3 < 0) goto L3a5
            int r1 = r4.f57576c
            r6.setVisibility(r1)
            goto L3af
        L3a5:
            int r3 = r4.f57576c
            int r1 = r1.f57576c
            if (r3 == r1) goto L3af
            r1 = 0
            r6.setVisibility(r1)
        L3af:
            f2.k[] r1 = r0.f57587A
            if (r1 == 0) goto L416
            r1 = 0
        L3b4:
            f2.k[] r3 = r0.f57587A
            int r4 = r3.length
            if (r1 >= r4) goto L416
            r3 = r3[r1]
            r3.g(r6, r2)
            int r1 = r1 + 1
            goto L3b4
        L3c1:
            r28 = r13
            r37 = 1056964608(0x3f000000, float:0.5)
            float r1 = r11.f57729e
            f2.r r3 = r0.f57601g
            float r4 = r3.f57729e
            float r1 = I6.P.a(r4, r1, r2, r1)
            float r4 = r11.f57730f
            float r5 = r3.f57730f
            float r4 = I6.P.a(r5, r4, r2, r4)
            float r5 = r11.f57731g
            float r7 = r3.f57731g
            float r8 = I6.P.a(r7, r5, r2, r5)
            float r9 = r11.f57732h
            float r3 = r3.f57732h
            float r10 = I6.P.a(r3, r9, r2, r9)
            float r1 = r1 + r37
            int r11 = (int) r1
            float r4 = r4 + r37
            int r12 = (int) r4
            float r1 = r1 + r8
            int r1 = (int) r1
            float r4 = r4 + r10
            int r4 = (int) r4
            int r8 = r1 - r11
            int r10 = r4 - r12
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 != 0) goto L401
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 != 0) goto L401
            boolean r3 = r0.f57598d
            if (r3 == 0) goto L411
        L401:
            r9 = 1073741824(0x40000000, float:2.0)
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r9)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r10, r9)
            r6.measure(r3, r5)
            r3 = 0
            r0.f57598d = r3
        L411:
            r6.layout(r11, r12, r1, r4)
            r13 = r28
        L416:
            java.util.HashMap<java.lang.String, e2.c> r1 = r0.f57618z
            if (r1 == 0) goto L458
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        L422:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L458
            java.lang.Object r3 = r1.next()
            e2.c r3 = (p092e2.c) r3
            boolean r4 = r3 instanceof e2.c.d
            if (r4 == 0) goto L450
            e2.c$d r3 = (e2.c.d) r3
            double[] r4 = r0.f57610q
            r18 = 0
            r7 = r4[r18]
            r20 = 1
            r4 = r4[r20]
            float r3 = r3.a(r2)
            double r4 = java.lang.Math.atan2(r4, r7)
            double r4 = java.lang.Math.toDegrees(r4)
            float r4 = (float) r4
            float r3 = r3 + r4
            r6.setRotation(r3)
            goto L422
        L450:
            r18 = 0
            r20 = 1
            r3.d(r6, r2)
            goto L422
        L458:
            return r13
    }

    public final void e(p113f2.r r4) {
            r3 = this;
            android.view.View r0 = r3.f57596b
            float r0 = r0.getX()
            int r0 = (int) r0
            float r0 = (float) r0
            android.view.View r1 = r3.f57596b
            float r1 = r1.getY()
            int r1 = (int) r1
            float r1 = (float) r1
            android.view.View r2 = r3.f57596b
            int r2 = r2.getWidth()
            float r2 = (float) r2
            android.view.View r3 = r3.f57596b
            int r3 = r3.getHeight()
            float r3 = (float) r3
            r4.n(r0, r1, r2, r3)
            return
    }

    public final void g(int r53, int r54) {
            r52 = this;
            r0 = r52
            java.lang.String r4 = "translationZ"
            java.lang.String r5 = "translationY"
            java.lang.String r6 = "translationX"
            java.lang.String r7 = "scaleY"
            java.lang.String r8 = "scaleX"
            java.lang.String r9 = "rotationY"
            java.lang.String r10 = "rotationX"
            java.lang.String r11 = "progress"
            java.lang.String r12 = "transitionPathRotate"
            java.lang.String r13 = "rotation"
            java.lang.String r14 = "elevation"
            java.lang.String r15 = "alpha"
            r16 = 4
            r17 = 3
            r18 = 5
            java.util.HashSet r20 = new java.util.HashSet
            r20.<init>()
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            r23 = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r24 = r2
            int r2 = r0.f57588B
            r25 = r3
            f2.r r3 = r0.f57600f
            r26 = r4
            r4 = -1
            if (r2 == r4) goto L4a
            r3.f57734k = r2
        L4a:
            f2.l r2 = r0.f57602h
            float r4 = r2.f57574a
            r27 = r3
            f2.l r3 = r0.f57603i
            float r0 = r3.f57574a
            boolean r0 = p113f2.l.g(r4, r0)
            if (r0 == 0) goto L5d
            r1.add(r15)
        L5d:
            float r0 = r2.f57577d
            float r4 = r3.f57577d
            boolean r0 = p113f2.l.g(r0, r4)
            if (r0 == 0) goto L6a
            r1.add(r14)
        L6a:
            int r0 = r2.f57576c
            int r4 = r3.f57576c
            if (r0 == r4) goto L7d
            r28 = r0
            int r0 = r2.f57575b
            if (r0 != 0) goto L7d
            if (r28 == 0) goto L7a
            if (r4 != 0) goto L7d
        L7a:
            r1.add(r15)
        L7d:
            float r0 = r2.f57578e
            float r4 = r3.f57578e
            boolean r0 = p113f2.l.g(r0, r4)
            if (r0 == 0) goto L8a
            r1.add(r13)
        L8a:
            float r0 = r2.f57571L
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L9a
            float r0 = r3.f57571L
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L9d
        L9a:
            r1.add(r12)
        L9d:
            float r0 = r2.f57572M
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto Lad
            float r0 = r3.f57572M
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto Lb0
        Lad:
            r1.add(r11)
        Lb0:
            float r0 = r2.f57579f
            float r4 = r3.f57579f
            boolean r0 = p113f2.l.g(r0, r4)
            if (r0 == 0) goto Lbd
            r1.add(r10)
        Lbd:
            float r0 = r2.f57580g
            float r4 = r3.f57580g
            boolean r0 = p113f2.l.g(r0, r4)
            if (r0 == 0) goto Lca
            r1.add(r9)
        Lca:
            float r0 = r2.f57583k
            float r4 = r3.f57583k
            boolean r0 = p113f2.l.g(r0, r4)
            if (r0 == 0) goto Ld9
            java.lang.String r0 = "transformPivotX"
            r1.add(r0)
        Ld9:
            float r0 = r2.l
            float r4 = r3.l
            boolean r0 = p113f2.l.g(r0, r4)
            if (r0 == 0) goto Le8
            java.lang.String r0 = "transformPivotY"
            r1.add(r0)
        Le8:
            float r0 = r2.f57581h
            float r4 = r3.f57581h
            boolean r0 = p113f2.l.g(r0, r4)
            if (r0 == 0) goto Lf5
            r1.add(r8)
        Lf5:
            float r0 = r2.f57582j
            float r4 = r3.f57582j
            boolean r0 = p113f2.l.g(r0, r4)
            if (r0 == 0) goto L102
            r1.add(r7)
        L102:
            float r0 = r2.f57584x
            float r4 = r3.f57584x
            boolean r0 = p113f2.l.g(r0, r4)
            if (r0 == 0) goto L10f
            r1.add(r6)
        L10f:
            float r0 = r2.f57585y
            float r4 = r3.f57585y
            boolean r0 = p113f2.l.g(r0, r4)
            if (r0 == 0) goto L11c
            r1.add(r5)
        L11c:
            float r0 = r2.f57570H
            float r4 = r3.f57570H
            boolean r0 = p113f2.l.g(r0, r4)
            if (r0 == 0) goto L130
            r0 = r26
            r1.add(r0)
        L12b:
            r4 = r52
            r26 = r3
            goto L133
        L130:
            r0 = r26
            goto L12b
        L133:
            java.util.ArrayList<f2.d> r3 = r4.w
            r28 = r3
            f2.r r3 = r4.f57601g
            r29 = r2
            java.util.ArrayList<f2.r> r2 = r4.f57614u
            r30 = r10
            if (r28 == 0) goto L5c2
            java.util.Iterator r32 = r28.iterator()
            r33 = 0
        L147:
            boolean r34 = r32.hasNext()
            if (r34 == 0) goto L5a9
            java.lang.Object r34 = r32.next()
            r10 = r34
            f2.d r10 = (p113f2.d) r10
            r34 = r9
            boolean r9 = r10 instanceof p113f2.h
            if (r9 == 0) goto L54a
            f2.h r10 = (p113f2.h) r10
            f2.r r9 = new f2.r
            r9.<init>()
            r35 = r6
            r6 = 0
            r9.f57726b = r6
            r6 = 2143289344(0x7fc00000, float:NaN)
            r9.f57733j = r6
            r6 = -1
            r9.f57734k = r6
            r9.l = r6
            r6 = 2143289344(0x7fc00000, float:NaN)
            r9.f57735x = r6
            r6 = 0
            r9.f57736y = r6
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            r9.f57721H = r6
            r6 = 0
            r9.f57722L = r6
            r36 = r5
            r6 = 18
            double[] r5 = new double[r6]
            r9.f57723M = r5
            double[] r5 = new double[r6]
            r9.f57724Q = r5
            r5 = r27
            int r6 = r5.l
            r27 = 1120403456(0x42c80000, float:100.0)
            r37 = r0
            r0 = -1
            if (r6 == r0) goto L290
            int r0 = r10.f57485a
            float r0 = (float) r0
            float r0 = r0 / r27
            r9.f57727c = r0
            int r6 = r10.f57526h
            r9.f57726b = r6
            int r6 = r10.f57532o
            r9.f57722L = r6
            float r6 = r10.f57527i
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 == 0) goto L1b3
            r6 = r0
        L1b0:
            r38 = r11
            goto L1b6
        L1b3:
            float r6 = r10.f57527i
            goto L1b0
        L1b6:
            float r11 = r10.f57528j
            boolean r11 = java.lang.Float.isNaN(r11)
            if (r11 == 0) goto L1c2
            r11 = r0
        L1bf:
            r39 = r8
            goto L1c5
        L1c2:
            float r11 = r10.f57528j
            goto L1bf
        L1c5:
            float r8 = r3.f57731g
            r27 = r8
            float r8 = r5.f57731g
            float r27 = r27 - r8
            r40 = r8
            float r8 = r3.f57732h
            r41 = r8
            float r8 = r5.f57732h
            float r41 = r41 - r8
            r42 = r8
            float r8 = r9.f57727c
            r9.f57728d = r8
            float r27 = r27 * r6
            float r8 = r27 + r40
            int r8 = (int) r8
            float r8 = (float) r8
            r9.f57731g = r8
            float r41 = r41 * r11
            float r8 = r41 + r42
            int r8 = (int) r8
            float r8 = (float) r8
            r9.f57732h = r8
            int r8 = r10.f57532o
            r40 = r7
            r7 = 1
            if (r8 == r7) goto L253
            r7 = 2
            if (r8 == r7) goto L223
            float r6 = r10.f57529k
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 == 0) goto L201
            r6 = r0
            goto L203
        L201:
            float r6 = r10.f57529k
        L203:
            float r7 = r3.f57729e
            float r8 = r5.f57729e
            float r6 = I6.P.a(r7, r8, r6, r8)
            r9.f57729e = r6
            float r6 = r10.l
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 == 0) goto L216
            goto L218
        L216:
            float r0 = r10.l
        L218:
            float r6 = r3.f57730f
            float r7 = r5.f57730f
            float r0 = I6.P.a(r6, r7, r0, r7)
            r9.f57730f = r0
            goto L27e
        L223:
            float r7 = r10.f57529k
            boolean r7 = java.lang.Float.isNaN(r7)
            if (r7 == 0) goto L234
            float r6 = r3.f57729e
            float r7 = r5.f57729e
            float r6 = I6.P.a(r6, r7, r0, r7)
            goto L23b
        L234:
            float r7 = r10.f57529k
            float r6 = java.lang.Math.min(r11, r6)
            float r6 = r6 * r7
        L23b:
            r9.f57729e = r6
            float r6 = r10.l
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 == 0) goto L24e
            float r6 = r3.f57730f
            float r7 = r5.f57730f
            float r0 = I6.P.a(r6, r7, r0, r7)
            goto L250
        L24e:
            float r0 = r10.l
        L250:
            r9.f57730f = r0
            goto L27e
        L253:
            float r6 = r10.f57529k
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 == 0) goto L25d
            r6 = r0
            goto L25f
        L25d:
            float r6 = r10.f57529k
        L25f:
            float r7 = r3.f57729e
            float r8 = r5.f57729e
            float r6 = I6.P.a(r7, r8, r6, r8)
            r9.f57729e = r6
            float r6 = r10.l
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 == 0) goto L272
            goto L274
        L272:
            float r0 = r10.l
        L274:
            float r6 = r3.f57730f
            float r7 = r5.f57730f
            float r0 = I6.P.a(r6, r7, r0, r7)
            r9.f57730f = r0
        L27e:
            int r0 = r5.l
            r9.l = r0
            java.lang.String r0 = r10.f57524f
            X1.c r0 = X1.c.c(r0)
            r9.f57725a = r0
            int r0 = r10.f57525g
            r9.f57734k = r0
            goto L530
        L290:
            r40 = r7
            r39 = r8
            r38 = r11
            int r0 = r10.f57532o
            r8 = 1
            if (r0 == r8) goto L452
            r8 = 2
            if (r0 == r8) goto L388
            int r0 = r10.f57485a
            float r0 = (float) r0
            float r0 = r0 / r27
            r9.f57727c = r0
            int r8 = r10.f57526h
            r9.f57726b = r8
            float r8 = r10.f57527i
            boolean r8 = java.lang.Float.isNaN(r8)
            if (r8 == 0) goto L2b3
            r8 = r0
            goto L2b5
        L2b3:
            float r8 = r10.f57527i
        L2b5:
            float r11 = r10.f57528j
            boolean r11 = java.lang.Float.isNaN(r11)
            if (r11 == 0) goto L2bf
            r11 = r0
            goto L2c1
        L2bf:
            float r11 = r10.f57528j
        L2c1:
            float r6 = r3.f57731g
            r42 = 1073741824(0x40000000, float:2.0)
            float r7 = r5.f57731g
            float r27 = r6 - r7
            r43 = r0
            float r0 = r3.f57732h
            r44 = r0
            float r0 = r5.f57732h
            float r45 = r44 - r0
            r46 = r0
            float r0 = r9.f57727c
            r9.f57728d = r0
            float r0 = r5.f57729e
            float r47 = r7 / r42
            float r47 = r47 + r0
            r48 = r0
            float r0 = r5.f57730f
            float r49 = r46 / r42
            float r49 = r49 + r0
            r50 = r0
            float r0 = r3.f57729e
            float r6 = r6 / r42
            float r6 = r6 + r0
            float r0 = r3.f57730f
            float r44 = r44 / r42
            float r44 = r44 + r0
            float r6 = r6 - r47
            float r44 = r44 - r49
            float r0 = r6 * r43
            float r0 = r0 + r48
            float r27 = r27 * r8
            float r8 = r27 / r42
            float r0 = r0 - r8
            int r0 = (int) r0
            float r0 = (float) r0
            r9.f57729e = r0
            float r0 = r44 * r43
            float r0 = r0 + r50
            float r45 = r45 * r11
            float r11 = r45 / r42
            float r0 = r0 - r11
            int r0 = (int) r0
            float r0 = (float) r0
            r9.f57730f = r0
            float r7 = r7 + r27
            int r0 = (int) r7
            float r0 = (float) r0
            r9.f57731g = r0
            float r0 = r46 + r45
            int r0 = (int) r0
            float r0 = (float) r0
            r9.f57732h = r0
            float r0 = r10.f57529k
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L329
            r0 = r43
            goto L32b
        L329:
            float r0 = r10.f57529k
        L32b:
            float r7 = r10.f57531n
            boolean r7 = java.lang.Float.isNaN(r7)
            if (r7 == 0) goto L337
            r7 = 0
        L334:
            r27 = r0
            goto L33a
        L337:
            float r7 = r10.f57531n
            goto L334
        L33a:
            float r0 = r10.l
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L345
            r42 = r43
            goto L349
        L345:
            float r0 = r10.l
            r42 = r0
        L349:
            float r0 = r10.f57530m
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L355
            r41 = 0
        L353:
            r0 = 0
            goto L35a
        L355:
            float r0 = r10.f57530m
            r41 = r0
            goto L353
        L35a:
            r9.f57722L = r0
            float r0 = r5.f57729e
            float r27 = r27 * r6
            float r27 = r27 + r0
            float r41 = r41 * r44
            float r41 = r41 + r27
            float r0 = r41 - r8
            int r0 = (int) r0
            float r0 = (float) r0
            r9.f57729e = r0
            float r0 = r5.f57730f
            float r6 = r6 * r7
            float r6 = r6 + r0
            float r44 = r44 * r42
            float r44 = r44 + r6
            float r0 = r44 - r11
            int r0 = (int) r0
            float r0 = (float) r0
            r9.f57730f = r0
            java.lang.String r0 = r10.f57524f
            X1.c r0 = X1.c.c(r0)
            r9.f57725a = r0
            int r0 = r10.f57525g
            r9.f57734k = r0
            goto L530
        L388:
            r42 = 1073741824(0x40000000, float:2.0)
            int r0 = r10.f57485a
            float r0 = (float) r0
            float r0 = r0 / r27
            r9.f57727c = r0
            int r6 = r10.f57526h
            r9.f57726b = r6
            float r6 = r10.f57527i
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 == 0) goto L39f
            r6 = r0
            goto L3a1
        L39f:
            float r6 = r10.f57527i
        L3a1:
            float r7 = r10.f57528j
            boolean r7 = java.lang.Float.isNaN(r7)
            if (r7 == 0) goto L3ab
            r7 = r0
            goto L3ad
        L3ab:
            float r7 = r10.f57528j
        L3ad:
            float r8 = r3.f57731g
            float r11 = r5.f57731g
            float r27 = r8 - r11
            r41 = r0
            float r0 = r3.f57732h
            r43 = r0
            float r0 = r5.f57732h
            float r44 = r43 - r0
            r45 = r0
            float r0 = r9.f57727c
            r9.f57728d = r0
            float r0 = r5.f57729e
            float r46 = r11 / r42
            float r46 = r46 + r0
            r47 = r0
            float r0 = r5.f57730f
            float r48 = r45 / r42
            float r48 = r48 + r0
            r49 = r0
            float r0 = r3.f57729e
            float r8 = r8 / r42
            float r8 = r8 + r0
            float r0 = r3.f57730f
            float r43 = r43 / r42
            float r43 = r43 + r0
            float r8 = r8 - r46
            float r43 = r43 - r48
            float r8 = r8 * r41
            float r8 = r8 + r47
            float r27 = r27 * r6
            float r0 = r27 / r42
            float r8 = r8 - r0
            int r0 = (int) r8
            float r0 = (float) r0
            r9.f57729e = r0
            float r43 = r43 * r41
            float r43 = r43 + r49
            float r44 = r44 * r7
            float r0 = r44 / r42
            float r0 = r43 - r0
            int r0 = (int) r0
            float r0 = (float) r0
            r9.f57730f = r0
            float r11 = r11 + r27
            int r0 = (int) r11
            float r0 = (float) r0
            r9.f57731g = r0
            float r0 = r45 + r44
            int r0 = (int) r0
            float r0 = (float) r0
            r9.f57732h = r0
            r7 = 2
            r9.f57722L = r7
            float r0 = r10.f57529k
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L424
            r0 = r53
            float r6 = (float) r0
            float r7 = r9.f57731g
            float r6 = r6 - r7
            int r6 = (int) r6
            float r7 = r10.f57529k
            float r6 = (float) r6
            float r7 = r7 * r6
            int r6 = (int) r7
            float r6 = (float) r6
            r9.f57729e = r6
            goto L426
        L424:
            r0 = r53
        L426:
            float r6 = r10.l
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 != 0) goto L43e
            r6 = r54
            float r7 = (float) r6
            float r8 = r9.f57732h
            float r7 = r7 - r8
            int r7 = (int) r7
            float r8 = r10.l
            float r7 = (float) r7
            float r8 = r8 * r7
            int r7 = (int) r8
            float r7 = (float) r7
            r9.f57730f = r7
            goto L440
        L43e:
            r6 = r54
        L440:
            int r7 = r9.l
            r9.l = r7
            java.lang.String r7 = r10.f57524f
            X1.c r7 = X1.c.c(r7)
            r9.f57725a = r7
            int r7 = r10.f57525g
            r9.f57734k = r7
            goto L530
        L452:
            r0 = r53
            r6 = r54
            r42 = 1073741824(0x40000000, float:2.0)
            int r7 = r10.f57485a
            float r7 = (float) r7
            float r7 = r7 / r27
            r9.f57727c = r7
            int r8 = r10.f57526h
            r9.f57726b = r8
            float r8 = r10.f57527i
            boolean r8 = java.lang.Float.isNaN(r8)
            if (r8 == 0) goto L46d
            r8 = r7
            goto L46f
        L46d:
            float r8 = r10.f57527i
        L46f:
            float r11 = r10.f57528j
            boolean r11 = java.lang.Float.isNaN(r11)
            if (r11 == 0) goto L479
            r11 = r7
            goto L47b
        L479:
            float r11 = r10.f57528j
        L47b:
            float r0 = r3.f57731g
            r27 = r0
            float r0 = r5.f57731g
            float r0 = r27 - r0
            r27 = r0
            float r0 = r3.f57732h
            r43 = r0
            float r0 = r5.f57732h
            float r0 = r43 - r0
            r43 = r0
            float r0 = r9.f57727c
            r9.f57728d = r0
            float r0 = r10.f57529k
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L49c
            goto L49e
        L49c:
            float r7 = r10.f57529k
        L49e:
            float r0 = r5.f57729e
            r44 = r0
            float r0 = r5.f57731g
            float r45 = r0 / r42
            float r45 = r45 + r44
            r46 = r0
            float r0 = r5.f57730f
            r47 = r0
            float r0 = r5.f57732h
            float r48 = r0 / r42
            float r48 = r48 + r47
            r49 = r0
            float r0 = r3.f57729e
            r50 = r0
            float r0 = r3.f57731g
            float r0 = r0 / r42
            float r0 = r0 + r50
            r50 = r0
            float r0 = r3.f57730f
            r51 = r0
            float r0 = r3.f57732h
            float r0 = r0 / r42
            float r0 = r0 + r51
            float r45 = r50 - r45
            float r0 = r0 - r48
            float r48 = r45 * r7
            float r44 = r44 + r48
            float r8 = r8 * r27
            float r27 = r8 / r42
            float r6 = r44 - r27
            int r6 = (int) r6
            float r6 = (float) r6
            r9.f57729e = r6
            float r7 = r7 * r0
            float r6 = r47 + r7
            float r11 = r11 * r43
            float r42 = r11 / r42
            float r6 = r6 - r42
            int r6 = (int) r6
            float r6 = (float) r6
            r9.f57730f = r6
            float r6 = r46 + r8
            int r6 = (int) r6
            float r6 = (float) r6
            r9.f57731g = r6
            float r6 = r49 + r11
            int r6 = (int) r6
            float r6 = (float) r6
            r9.f57732h = r6
            float r6 = r10.l
            boolean r6 = java.lang.Float.isNaN(r6)
            if (r6 == 0) goto L501
            r6 = 0
            goto L503
        L501:
            float r6 = r10.l
        L503:
            float r0 = -r0
            float r0 = r0 * r6
            float r45 = r45 * r6
            r8 = 1
            r9.f57722L = r8
            float r6 = r5.f57729e
            float r6 = r6 + r48
            float r6 = r6 - r27
            int r6 = (int) r6
            float r6 = (float) r6
            float r8 = r5.f57730f
            float r8 = r8 + r7
            float r8 = r8 - r42
            int r7 = (int) r8
            float r7 = (float) r7
            float r6 = r6 + r0
            r9.f57729e = r6
            float r7 = r7 + r45
            r9.f57730f = r7
            int r0 = r9.l
            r9.l = r0
            java.lang.String r0 = r10.f57524f
            X1.c r0 = X1.c.c(r0)
            r9.f57725a = r0
            int r0 = r10.f57525g
            r9.f57734k = r0
        L530:
            int r0 = java.util.Collections.binarySearch(r2, r9)
            int r0 = -r0
            r21 = 1
            int r0 = r0 + (-1)
            r2.add(r0, r9)
            int r0 = r10.f57534e
            r6 = -1
            if (r0 == r6) goto L543
            r4.f57599e = r0
        L543:
            r6 = r23
            r7 = r24
            r0 = r25
            goto L591
        L54a:
            r37 = r0
            r36 = r5
            r35 = r6
            r40 = r7
            r39 = r8
            r38 = r11
            r5 = r27
            boolean r0 = r10 instanceof p113f2.f
            if (r0 == 0) goto L564
            r0 = r25
            r10.d(r0)
            r6 = r23
            goto L586
        L564:
            r0 = r25
            boolean r6 = r10 instanceof p113f2.j
            if (r6 == 0) goto L570
            r6 = r23
            r10.d(r6)
            goto L586
        L570:
            r6 = r23
            boolean r7 = r10 instanceof p113f2.k
            if (r7 == 0) goto L589
            if (r33 != 0) goto L57d
            java.util.ArrayList r33 = new java.util.ArrayList
            r33.<init>()
        L57d:
            r7 = r33
            f2.k r10 = (p113f2.k) r10
            r7.add(r10)
            r33 = r7
        L586:
            r7 = r24
            goto L591
        L589:
            r7 = r24
            r10.f(r7)
            r10.d(r1)
        L591:
            r25 = r0
            r27 = r5
            r23 = r6
            r24 = r7
            r9 = r34
            r6 = r35
            r5 = r36
            r0 = r37
            r11 = r38
            r8 = r39
            r7 = r40
            goto L147
        L5a9:
            r39 = r8
            r8 = r33
        L5ad:
            r37 = r0
            r36 = r5
            r35 = r6
            r40 = r7
            r34 = r9
            r38 = r11
            r6 = r23
            r7 = r24
            r0 = r25
            r5 = r27
            goto L5c6
        L5c2:
            r39 = r8
            r8 = 0
            goto L5ad
        L5c6:
            if (r8 == 0) goto L5d3
            r9 = 0
            f2.k[] r10 = new p113f2.k[r9]
            java.lang.Object[] r8 = r8.toArray(r10)
            f2.k[] r8 = (p113f2.k[]) r8
            r4.f57587A = r8
        L5d3:
            boolean r8 = r1.isEmpty()
            java.lang.String r9 = "CUSTOM,"
            java.lang.String r10 = ","
            if (r8 != 0) goto L958
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            r4.f57617y = r8
            java.util.Iterator r8 = r1.iterator()
        L5e8:
            boolean r11 = r8.hasNext()
            if (r11 == 0) goto L8d8
            java.lang.Object r11 = r8.next()
            java.lang.String r11 = (java.lang.String) r11
            boolean r23 = r11.startsWith(r9)
            if (r23 == 0) goto L65e
            r25 = r0
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            java.lang.String[] r23 = r11.split(r10)
            r24 = r2
            r21 = 1
            r2 = r23[r21]
            java.util.Iterator r23 = r28.iterator()
        L60f:
            boolean r27 = r23.hasNext()
            if (r27 == 0) goto L638
            java.lang.Object r27 = r23.next()
            r32 = r6
            r6 = r27
            f2.d r6 = (p113f2.d) r6
            r53 = r8
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r8 = r6.f57488d
            if (r8 != 0) goto L62a
        L625:
            r8 = r53
            r6 = r32
            goto L60f
        L62a:
            java.lang.Object r8 = r8.get(r2)
            androidx.constraintlayout.widget.a r8 = (androidx.constraintlayout.widget.a) r8
            if (r8 == 0) goto L625
            int r6 = r6.f57485a
            r0.append(r6, r8)
            goto L625
        L638:
            r32 = r6
            r53 = r8
            e2.d$b r2 = new e2.d$b
            r2.<init>()
            java.lang.String[] r6 = r11.split(r10)
            r21 = 1
            r6 = r6[r21]
            r2.f57087f = r0
            r23 = r1
            r33 = r3
            r27 = r5
            r1 = r36
            r8 = r37
            r6 = r38
            r0 = r40
            r3 = r2
            r2 = r39
            goto L8b4
        L65e:
            r25 = r0
            r24 = r2
            r32 = r6
            r53 = r8
            int r0 = r11.hashCode()
            switch(r0) {
                case -1249320806: goto L809;
                case -1249320805: goto L7e2;
                case -1225497657: goto L7c2;
                case -1225497656: goto L79c;
                case -1225497655: goto L770;
                case -1001078227: goto L74e;
                case -908189618: goto L72c;
                case -908189617: goto L70a;
                case -797520672: goto L6e8;
                case -760884510: goto L6c5;
                case -760884509: goto L6b9;
                case -40300674: goto L6af;
                case -4379043: goto L6a5;
                case 37232917: goto L69b;
                case 92909918: goto L691;
                case 156108012: goto L685;
                default: goto L66d;
            }
        L66d:
            r23 = r1
            r33 = r3
            r27 = r5
            r3 = r30
            r5 = r35
            r1 = r36
            r8 = r37
            r6 = r38
            r2 = r39
            r0 = r40
        L681:
            r30 = -1
            goto L827
        L685:
            java.lang.String r0 = "waveOffset"
            boolean r0 = r11.equals(r0)
            if (r0 != 0) goto L68e
            goto L66d
        L68e:
            r0 = 15
            goto L6d0
        L691:
            boolean r0 = r11.equals(r15)
            if (r0 != 0) goto L698
            goto L66d
        L698:
            r0 = 14
            goto L6d0
        L69b:
            boolean r0 = r11.equals(r12)
            if (r0 != 0) goto L6a2
            goto L66d
        L6a2:
            r0 = 13
            goto L6d0
        L6a5:
            boolean r0 = r11.equals(r14)
            if (r0 != 0) goto L6ac
            goto L66d
        L6ac:
            r0 = 12
            goto L6d0
        L6af:
            boolean r0 = r11.equals(r13)
            if (r0 != 0) goto L6b6
            goto L66d
        L6b6:
            r0 = 11
            goto L6d0
        L6b9:
            java.lang.String r0 = "transformPivotY"
            boolean r0 = r11.equals(r0)
            if (r0 != 0) goto L6c2
            goto L66d
        L6c2:
            r0 = 10
            goto L6d0
        L6c5:
            java.lang.String r0 = "transformPivotX"
            boolean r0 = r11.equals(r0)
            if (r0 != 0) goto L6ce
            goto L66d
        L6ce:
            r0 = 9
        L6d0:
            r23 = r1
            r33 = r3
            r27 = r5
            r3 = r30
            r5 = r35
            r1 = r36
            r8 = r37
            r6 = r38
            r2 = r39
            r30 = r0
            r0 = r40
            goto L827
        L6e8:
            java.lang.String r0 = "waveVariesBy"
            boolean r0 = r11.equals(r0)
            if (r0 != 0) goto L6f2
            goto L66d
        L6f2:
            r23 = r1
            r33 = r3
            r27 = r5
            r3 = r30
            r5 = r35
            r1 = r36
            r8 = r37
            r6 = r38
            r2 = r39
            r0 = r40
            r30 = 8
            goto L827
        L70a:
            r0 = r40
            boolean r2 = r11.equals(r0)
            r23 = r1
            r33 = r3
            r27 = r5
            r3 = r30
            r5 = r35
            r1 = r36
            r8 = r37
            r6 = r38
            if (r2 != 0) goto L726
            r2 = r39
            goto L681
        L726:
            r2 = r39
            r30 = 7
            goto L827
        L72c:
            r2 = r39
            r0 = r40
            boolean r6 = r11.equals(r2)
            r23 = r1
            r33 = r3
            r27 = r5
            r3 = r30
            r5 = r35
            r1 = r36
            r8 = r37
            if (r6 != 0) goto L748
            r6 = r38
            goto L681
        L748:
            r6 = r38
            r30 = 6
            goto L827
        L74e:
            r6 = r38
            r2 = r39
            r0 = r40
            boolean r8 = r11.equals(r6)
            r23 = r1
            r33 = r3
            r27 = r5
            r3 = r30
            r5 = r35
            r1 = r36
            if (r8 != 0) goto L76a
            r8 = r37
            goto L681
        L76a:
            r8 = r37
            r30 = r18
            goto L827
        L770:
            r8 = r37
            r6 = r38
            r2 = r39
            r0 = r40
            boolean r23 = r11.equals(r8)
            if (r23 != 0) goto L78c
            r23 = r1
            r33 = r3
            r27 = r5
            r3 = r30
            r5 = r35
            r1 = r36
            goto L681
        L78c:
            r23 = r1
            r33 = r3
            r27 = r5
            r3 = r30
            r5 = r35
            r1 = r36
            r30 = r16
            goto L827
        L79c:
            r23 = r1
            r1 = r36
            r8 = r37
            r6 = r38
            r2 = r39
            r0 = r40
            boolean r27 = r11.equals(r1)
            r33 = r3
            if (r27 != 0) goto L7b8
            r27 = r5
            r3 = r30
            r5 = r35
            goto L681
        L7b8:
            r27 = r5
            r3 = r30
            r5 = r35
            r30 = r17
            goto L827
        L7c2:
            r23 = r1
            r27 = r5
            r5 = r35
            r1 = r36
            r8 = r37
            r6 = r38
            r2 = r39
            r0 = r40
            boolean r33 = r11.equals(r5)
            if (r33 != 0) goto L7db
            r33 = r3
            goto L7fe
        L7db:
            r33 = r3
            r3 = r30
            r30 = 2
            goto L827
        L7e2:
            r23 = r1
            r33 = r3
            r27 = r5
            r3 = r34
            r5 = r35
            r1 = r36
            r8 = r37
            r6 = r38
            r2 = r39
            r0 = r40
            boolean r34 = r11.equals(r3)
            if (r34 != 0) goto L802
            r34 = r3
        L7fe:
            r3 = r30
            goto L681
        L802:
            r34 = r3
            r3 = r30
            r30 = 1
            goto L827
        L809:
            r23 = r1
            r33 = r3
            r27 = r5
            r3 = r30
            r5 = r35
            r1 = r36
            r8 = r37
            r6 = r38
            r2 = r39
            r0 = r40
            boolean r30 = r11.equals(r3)
            if (r30 != 0) goto L825
            goto L681
        L825:
            r30 = 0
        L827:
            switch(r30) {
                case 0: goto L8ab;
                case 1: goto L8a1;
                case 2: goto L897;
                case 3: goto L88d;
                case 4: goto L883;
                case 5: goto L876;
                case 6: goto L870;
                case 7: goto L86a;
                case 8: goto L864;
                case 9: goto L85e;
                case 10: goto L858;
                case 11: goto L852;
                case 12: goto L84c;
                case 13: goto L846;
                case 14: goto L840;
                case 15: goto L831;
                default: goto L82a;
            }
        L82a:
            r30 = r3
            r35 = r5
            r3 = 0
            goto L8b4
        L831:
            e2.d$a r30 = new e2.d$a
            r30.<init>()
        L836:
            r35 = r30
            r30 = r3
            r3 = r35
            r35 = r5
            goto L8b4
        L840:
            e2.d$a r30 = new e2.d$a
            r30.<init>()
            goto L836
        L846:
            e2.d$d r30 = new e2.d$d
            r30.<init>()
            goto L836
        L84c:
            e2.d$c r30 = new e2.d$c
            r30.<init>()
            goto L836
        L852:
            e2.d$h r30 = new e2.d$h
            r30.<init>()
            goto L836
        L858:
            e2.d$f r30 = new e2.d$f
            r30.<init>()
            goto L836
        L85e:
            e2.d$e r30 = new e2.d$e
            r30.<init>()
            goto L836
        L864:
            e2.d$a r30 = new e2.d$a
            r30.<init>()
            goto L836
        L86a:
            e2.d$l r30 = new e2.d$l
            r30.<init>()
            goto L836
        L870:
            e2.d$k r30 = new e2.d$k
            r30.<init>()
            goto L836
        L876:
            r30 = r3
            e2.d$g r3 = new e2.d$g
            r3.<init>()
            r35 = r5
            r5 = 0
            r3.f57089f = r5
            goto L8b4
        L883:
            r30 = r3
            r35 = r5
            e2.d$o r3 = new e2.d$o
            r3.<init>()
            goto L8b4
        L88d:
            r30 = r3
            r35 = r5
            e2.d$n r3 = new e2.d$n
            r3.<init>()
            goto L8b4
        L897:
            r30 = r3
            r35 = r5
            e2.d$m r3 = new e2.d$m
            r3.<init>()
            goto L8b4
        L8a1:
            r30 = r3
            r35 = r5
            e2.d$j r3 = new e2.d$j
            r3.<init>()
            goto L8b4
        L8ab:
            r30 = r3
            r35 = r5
            e2.d$i r3 = new e2.d$i
            r3.<init>()
        L8b4:
            if (r3 != 0) goto L8d0
        L8b6:
            r40 = r0
            r36 = r1
            r39 = r2
            r38 = r6
            r37 = r8
            r1 = r23
            r2 = r24
            r0 = r25
            r5 = r27
            r6 = r32
            r3 = r33
            r8 = r53
            goto L5e8
        L8d0:
            r3.f25453e = r11
            java.util.HashMap<java.lang.String, e2.d> r5 = r4.f57617y
            r5.put(r11, r3)
            goto L8b6
        L8d8:
            r25 = r0
            r23 = r1
            r24 = r2
            r33 = r3
            r27 = r5
            r32 = r6
            r1 = r36
            r8 = r37
            r6 = r38
            r2 = r39
            r0 = r40
            if (r28 == 0) goto L90a
            java.util.Iterator r3 = r28.iterator()
        L8f4:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L90a
            java.lang.Object r5 = r3.next()
            f2.d r5 = (p113f2.d) r5
            boolean r11 = r5 instanceof p113f2.e
            if (r11 == 0) goto L8f4
            java.util.HashMap<java.lang.String, e2.d> r11 = r4.f57617y
            r5.a(r11)
            goto L8f4
        L90a:
            java.util.HashMap<java.lang.String, e2.d> r3 = r4.f57617y
            r5 = r29
            r11 = 0
            r5.a(r3, r11)
            java.util.HashMap<java.lang.String, e2.d> r3 = r4.f57617y
            r5 = 100
            r11 = r26
            r11.a(r3, r5)
            java.util.HashMap<java.lang.String, e2.d> r3 = r4.f57617y
            java.util.Set r3 = r3.keySet()
            java.util.Iterator r3 = r3.iterator()
        L925:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L96e
            java.lang.Object r5 = r3.next()
            java.lang.String r5 = (java.lang.String) r5
            boolean r11 = r7.containsKey(r5)
            if (r11 == 0) goto L946
            java.lang.Object r11 = r7.get(r5)
            java.lang.Integer r11 = (java.lang.Integer) r11
            if (r11 == 0) goto L946
            int r11 = r11.intValue()
        L943:
            r53 = r3
            goto L948
        L946:
            r11 = 0
            goto L943
        L948:
            java.util.HashMap<java.lang.String, e2.d> r3 = r4.f57617y
            java.lang.Object r3 = r3.get(r5)
            X1.j r3 = (X1.j) r3
            if (r3 == 0) goto L955
            r3.c(r11)
        L955:
            r3 = r53
            goto L925
        L958:
            r25 = r0
            r23 = r1
            r24 = r2
            r33 = r3
            r27 = r5
            r32 = r6
            r1 = r36
            r8 = r37
            r6 = r38
            r2 = r39
            r0 = r40
        L96e:
            boolean r3 = r32.isEmpty()
            if (r3 != 0) goto Lba2
            java.util.HashMap<java.lang.String, e2.e> r3 = r4.f57616x
            if (r3 != 0) goto L97f
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r4.f57616x = r3
        L97f:
            java.util.Iterator r3 = r32.iterator()
        L983:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto Lb39
            java.lang.Object r5 = r3.next()
            java.lang.String r5 = (java.lang.String) r5
            java.util.HashMap<java.lang.String, e2.e> r11 = r4.f57616x
            boolean r11 = r11.containsKey(r5)
            if (r11 == 0) goto L998
            goto L983
        L998:
            boolean r11 = r5.startsWith(r9)
            if (r11 == 0) goto La01
            android.util.SparseArray r11 = new android.util.SparseArray
            r11.<init>()
            java.lang.String[] r26 = r5.split(r10)
            r53 = r3
            r21 = 1
            r3 = r26[r21]
            java.util.Iterator r26 = r28.iterator()
        L9b1:
            boolean r29 = r26.hasNext()
            if (r29 == 0) goto L9da
            java.lang.Object r29 = r26.next()
            r54 = r9
            r9 = r29
            f2.d r9 = (p113f2.d) r9
            r29 = r7
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.a> r7 = r9.f57488d
            if (r7 != 0) goto L9cc
        L9c7:
            r9 = r54
            r7 = r29
            goto L9b1
        L9cc:
            java.lang.Object r7 = r7.get(r3)
            androidx.constraintlayout.widget.a r7 = (androidx.constraintlayout.widget.a) r7
            if (r7 == 0) goto L9c7
            int r9 = r9.f57485a
            r11.append(r9, r7)
            goto L9c7
        L9da:
            r29 = r7
            r54 = r9
            e2.e$b r3 = new e2.e$b
            r3.<init>()
            android.util.SparseArray r7 = new android.util.SparseArray
            r7.<init>()
            r3.f57092k = r7
            java.lang.String[] r7 = r5.split(r10)
            r21 = 1
            r7 = r7[r21]
            r3.f57090i = r7
            r3.f57091j = r11
            r11 = r3
            r26 = r10
            r9 = r30
            r7 = r34
            r3 = r35
            goto Lb1f
        La01:
            r53 = r3
            r29 = r7
            r54 = r9
            int r3 = r5.hashCode()
            switch(r3) {
                case -1249320806: goto Laaf;
                case -1249320805: goto La9d;
                case -1225497657: goto La8b;
                case -1225497656: goto La7b;
                case -1225497655: goto La71;
                case -1001078227: goto La67;
                case -908189618: goto La57;
                case -908189617: goto La47;
                case -40300674: goto La36;
                case -4379043: goto La2b;
                case 37232917: goto La21;
                case 92909918: goto La17;
                default: goto La0e;
            }
        La0e:
            r9 = r30
            r7 = r34
            r3 = r35
        La14:
            r11 = -1
            goto Labe
        La17:
            boolean r3 = r5.equals(r15)
            if (r3 != 0) goto La1e
            goto La0e
        La1e:
            r3 = 11
            goto La34
        La21:
            boolean r3 = r5.equals(r12)
            if (r3 != 0) goto La28
            goto La0e
        La28:
            r3 = 10
            goto La34
        La2b:
            boolean r3 = r5.equals(r14)
            if (r3 != 0) goto La32
            goto La0e
        La32:
            r3 = 9
        La34:
            r11 = r3
            goto La84
        La36:
            boolean r3 = r5.equals(r13)
            if (r3 != 0) goto La3d
            goto La0e
        La3d:
            r9 = r30
            r7 = r34
            r3 = r35
            r11 = 8
            goto Labe
        La47:
            boolean r3 = r5.equals(r0)
            if (r3 != 0) goto La4e
            goto La0e
        La4e:
            r9 = r30
            r7 = r34
            r3 = r35
            r11 = 7
            goto Labe
        La57:
            boolean r3 = r5.equals(r2)
            if (r3 != 0) goto La5e
            goto La0e
        La5e:
            r9 = r30
            r7 = r34
            r3 = r35
            r11 = 6
            goto Labe
        La67:
            boolean r3 = r5.equals(r6)
            if (r3 != 0) goto La6e
            goto La0e
        La6e:
            r11 = r18
            goto La84
        La71:
            boolean r3 = r5.equals(r8)
            if (r3 != 0) goto La78
            goto La0e
        La78:
            r11 = r16
            goto La84
        La7b:
            boolean r3 = r5.equals(r1)
            if (r3 != 0) goto La82
            goto La0e
        La82:
            r11 = r17
        La84:
            r9 = r30
            r7 = r34
            r3 = r35
            goto Labe
        La8b:
            r3 = r35
            boolean r7 = r5.equals(r3)
            r9 = r30
            if (r7 != 0) goto La99
            r7 = r34
            goto La14
        La99:
            r7 = r34
            r11 = 2
            goto Labe
        La9d:
            r7 = r34
            r3 = r35
            boolean r9 = r5.equals(r7)
            if (r9 != 0) goto Laab
            r9 = r30
            goto La14
        Laab:
            r9 = r30
            r11 = 1
            goto Labe
        Laaf:
            r9 = r30
            r7 = r34
            r3 = r35
            boolean r11 = r5.equals(r9)
            if (r11 != 0) goto Labd
            goto La14
        Labd:
            r11 = 0
        Labe:
            switch(r11) {
                case 0: goto Lb17;
                case 1: goto Lb0f;
                case 2: goto Lb07;
                case 3: goto Laff;
                case 4: goto Laf6;
                case 5: goto Laeb;
                case 6: goto Lae5;
                case 7: goto Ladf;
                case 8: goto Lad9;
                case 9: goto Lad3;
                case 10: goto Lacd;
                case 11: goto Lac5;
                default: goto Lac1;
            }
        Lac1:
            r26 = r10
            r11 = 0
            goto Lb1f
        Lac5:
            e2.e$a r11 = new e2.e$a
            r11.<init>()
        Laca:
            r26 = r10
            goto Lb1f
        Lacd:
            e2.e$d r11 = new e2.e$d
            r11.<init>()
            goto Laca
        Lad3:
            e2.e$c r11 = new e2.e$c
            r11.<init>()
            goto Laca
        Lad9:
            e2.e$f r11 = new e2.e$f
            r11.<init>()
            goto Laca
        Ladf:
            e2.e$j r11 = new e2.e$j
            r11.<init>()
            goto Laca
        Lae5:
            e2.e$i r11 = new e2.e$i
            r11.<init>()
            goto Laca
        Laeb:
            e2.e$e r11 = new e2.e$e
            r11.<init>()
            r26 = r10
            r10 = 0
            r11.f57094i = r10
            goto Lb1f
        Laf6:
            r26 = r10
            e2.e$m r10 = new e2.e$m
            r10.<init>()
        Lafd:
            r11 = r10
            goto Lb1f
        Laff:
            r26 = r10
            e2.e$l r10 = new e2.e$l
            r10.<init>()
            goto Lafd
        Lb07:
            r26 = r10
            e2.e$k r10 = new e2.e$k
            r10.<init>()
            goto Lafd
        Lb0f:
            r26 = r10
            e2.e$h r10 = new e2.e$h
            r10.<init>()
            goto Lafd
        Lb17:
            r26 = r10
            e2.e$g r10 = new e2.e$g
            r10.<init>()
            goto Lafd
        Lb1f:
            if (r11 != 0) goto Lb31
        Lb21:
            r35 = r3
            r34 = r7
            r30 = r9
            r10 = r26
            r7 = r29
            r3 = r53
            r9 = r54
            goto L983
        Lb31:
            r11.f25482f = r5
            java.util.HashMap<java.lang.String, e2.e> r10 = r4.f57616x
            r10.put(r5, r11)
            goto Lb21
        Lb39:
            r29 = r7
            r54 = r9
            r9 = r30
            r7 = r34
            r3 = r35
            if (r28 == 0) goto Lb61
            java.util.Iterator r5 = r28.iterator()
        Lb49:
            boolean r10 = r5.hasNext()
            if (r10 == 0) goto Lb61
            java.lang.Object r10 = r5.next()
            f2.d r10 = (p113f2.d) r10
            boolean r11 = r10 instanceof p113f2.j
            if (r11 == 0) goto Lb49
            f2.j r10 = (p113f2.j) r10
            java.util.HashMap<java.lang.String, e2.e> r11 = r4.f57616x
            r10.g(r11)
            goto Lb49
        Lb61:
            java.util.HashMap<java.lang.String, e2.e> r5 = r4.f57616x
            java.util.Set r5 = r5.keySet()
            java.util.Iterator r5 = r5.iterator()
        Lb6b:
            boolean r10 = r5.hasNext()
            if (r10 == 0) goto Lbaa
            java.lang.Object r10 = r5.next()
            java.lang.String r10 = (java.lang.String) r10
            r11 = r29
            boolean r26 = r11.containsKey(r10)
            if (r26 == 0) goto Lb90
            java.lang.Object r26 = r11.get(r10)
            java.lang.Integer r26 = (java.lang.Integer) r26
            int r26 = r26.intValue()
            r53 = r5
            r5 = r26
        Lb8d:
            r29 = r11
            goto Lb94
        Lb90:
            r53 = r5
            r5 = 0
            goto Lb8d
        Lb94:
            java.util.HashMap<java.lang.String, e2.e> r11 = r4.f57616x
            java.lang.Object r10 = r11.get(r10)
            e2.e r10 = (p092e2.e) r10
            r10.c(r5)
            r5 = r53
            goto Lb6b
        Lba2:
            r54 = r9
            r9 = r30
            r7 = r34
            r3 = r35
        Lbaa:
            int r5 = r24.size()
            r20 = 2
            int r10 = r5 + 2
            f2.r[] r11 = new p113f2.r[r10]
            r53 = r5
            r5 = 0
            r11[r5] = r27
            r21 = 1
            int r22 = r53 + 1
            r11[r22] = r33
            int r22 = r24.size()
            if (r22 <= 0) goto Lbd1
            r26 = r11
            int r11 = r4.f57599e
            r30 = r9
            r9 = -1
            if (r11 != r9) goto Lbd5
            r4.f57599e = r5
            goto Lbd5
        Lbd1:
            r30 = r9
            r26 = r11
        Lbd5:
            java.util.Iterator r5 = r24.iterator()
            r9 = 1
        Lbda:
            boolean r11 = r5.hasNext()
            if (r11 == 0) goto Lbef
            java.lang.Object r11 = r5.next()
            f2.r r11 = (p113f2.r) r11
            r21 = 1
            int r24 = r9 + 1
            r26[r9] = r11
            r9 = r24
            goto Lbda
        Lbef:
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            r9 = r33
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.a> r9 = r9.f57721H
            java.util.Set r9 = r9.keySet()
            java.util.Iterator r9 = r9.iterator()
        Lc00:
            boolean r11 = r9.hasNext()
            if (r11 == 0) goto Lc41
            java.lang.Object r11 = r9.next()
            java.lang.String r11 = (java.lang.String) r11
            r34 = r7
            r53 = r9
            r9 = r27
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.a> r7 = r9.f57721H
            boolean r7 = r7.containsKey(r11)
            if (r7 == 0) goto Lc36
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r27 = r9
            r9 = r54
            r7.<init>(r9)
            r7.append(r11)
            java.lang.String r7 = r7.toString()
            r9 = r23
            boolean r7 = r9.contains(r7)
            if (r7 != 0) goto Lc3a
            r5.add(r11)
            goto Lc3a
        Lc36:
            r27 = r9
            r9 = r23
        Lc3a:
            r23 = r9
            r7 = r34
            r9 = r53
            goto Lc00
        Lc41:
            r34 = r7
            r11 = 0
            java.lang.String[] r7 = new java.lang.String[r11]
            java.lang.Object[] r5 = r5.toArray(r7)
            java.lang.String[] r5 = (java.lang.String[]) r5
            r4.f57611r = r5
            int r5 = r5.length
            int[] r5 = new int[r5]
            r4.f57612s = r5
            r5 = 0
        Lc54:
            java.lang.String[] r7 = r4.f57611r
            int r9 = r7.length
            if (r5 >= r9) goto Lc90
            r7 = r7[r5]
            int[] r9 = r4.f57612s
            r22 = 0
            r9[r5] = r22
            r9 = 0
        Lc62:
            if (r9 >= r10) goto Lc85
            r11 = r26[r9]
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.a> r11 = r11.f57721H
            boolean r11 = r11.containsKey(r7)
            if (r11 == 0) goto Lc88
            r11 = r26[r9]
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.a> r11 = r11.f57721H
            java.lang.Object r11 = r11.get(r7)
            androidx.constraintlayout.widget.a r11 = (androidx.constraintlayout.widget.a) r11
            if (r11 == 0) goto Lc88
            int[] r7 = r4.f57612s
            r9 = r7[r5]
            int r11 = r11.c()
            int r11 = r11 + r9
            r7[r5] = r11
        Lc85:
            r21 = 1
            goto Lc8d
        Lc88:
            r21 = 1
            int r9 = r9 + 1
            goto Lc62
        Lc8d:
            int r5 = r5 + 1
            goto Lc54
        Lc90:
            r22 = 0
            r5 = r26[r22]
            int r5 = r5.f57734k
            r9 = -1
            if (r5 == r9) goto Lc9b
            r5 = 1
            goto Lc9c
        Lc9b:
            r5 = 0
        Lc9c:
            int r7 = r7.length
            r31 = 18
            int r7 = r31 + r7
            boolean[] r9 = new boolean[r7]
            r11 = 1
        Lca4:
            if (r11 >= r10) goto Ld16
            r53 = r5
            r5 = r26[r11]
            r21 = 1
            int r23 = r11 + (-1)
            r24 = r9
            r9 = r26[r23]
            r23 = r11
            float r11 = r5.f57729e
            r35 = r3
            float r3 = r9.f57729e
            boolean r3 = p113f2.r.e(r11, r3)
            float r11 = r5.f57730f
            r54 = r3
            float r3 = r9.f57730f
            boolean r3 = p113f2.r.e(r11, r3)
            r22 = 0
            boolean r11 = r24[r22]
            r27 = r3
            float r3 = r5.f57728d
            r29 = r11
            float r11 = r9.f57728d
            boolean r3 = p113f2.r.e(r3, r11)
            r3 = r29 | r3
            r24[r22] = r3
            r21 = 1
            boolean r3 = r24[r21]
            r11 = r54 | r27
            r11 = r11 | r53
            r3 = r3 | r11
            r24[r21] = r3
            r20 = 2
            boolean r3 = r24[r20]
            r3 = r3 | r11
            r24[r20] = r3
            boolean r3 = r24[r17]
            float r11 = r5.f57731g
            r54 = r3
            float r3 = r9.f57731g
            boolean r3 = p113f2.r.e(r11, r3)
            r3 = r54 | r3
            r24[r17] = r3
            boolean r3 = r24[r16]
            float r5 = r5.f57732h
            float r9 = r9.f57732h
            boolean r5 = p113f2.r.e(r5, r9)
            r3 = r3 | r5
            r24[r16] = r3
            r21 = 1
            int r11 = r23 + 1
            r5 = r53
            r9 = r24
            r3 = r35
            goto Lca4
        Ld16:
            r35 = r3
            r24 = r9
            r21 = 1
            r3 = r21
            r5 = 0
        Ld1f:
            if (r3 >= r7) goto Ld2c
            boolean r9 = r24[r3]
            if (r9 == 0) goto Ld27
            int r5 = r5 + 1
        Ld27:
            int r3 = r3 + 1
            r21 = 1
            goto Ld1f
        Ld2c:
            int[] r3 = new int[r5]
            r4.f57608o = r3
            r3 = 2
            int r5 = java.lang.Math.max(r3, r5)
            double[] r3 = new double[r5]
            r4.f57609p = r3
            double[] r3 = new double[r5]
            r4.f57610q = r3
            r3 = 1
            r5 = 0
        Ld3f:
            if (r3 >= r7) goto Ld54
            boolean r9 = r24[r3]
            if (r9 == 0) goto Ld4f
            int[] r9 = r4.f57608o
            r21 = 1
            int r11 = r5 + 1
            r9[r5] = r3
            r5 = r11
            goto Ld51
        Ld4f:
            r21 = 1
        Ld51:
            int r3 = r3 + 1
            goto Ld3f
        Ld54:
            r21 = 1
            int[] r3 = r4.f57608o
            int r3 = r3.length
            r7 = 2
            int[] r5 = new int[r7]
            r5[r21] = r3
            r22 = 0
            r5[r22] = r10
            java.lang.Class r3 = java.lang.Double.TYPE
            java.lang.Object r5 = java.lang.reflect.Array.newInstance(r3, r5)
            double[][] r5 = (double[][]) r5
            double[] r7 = new double[r10]
            r9 = 0
        Ld6d:
            if (r9 >= r10) goto Ldde
            r11 = r26[r9]
            r23 = r5[r9]
            r24 = r9
            int[] r9 = r4.f57608o
            r36 = r1
            float r1 = r11.f57728d
            r27 = r1
            float r1 = r11.f57729e
            r29 = r1
            float r1 = r11.f57730f
            r31 = r1
            float r1 = r11.f57731g
            r32 = r1
            float r1 = r11.f57732h
            float r11 = r11.f57733j
            r33 = r1
            r19 = r11
            r1 = 6
            float[] r11 = new float[r1]
            r22 = 0
            r11[r22] = r27
            r21 = 1
            r11[r21] = r29
            r20 = 2
            r11[r20] = r31
            r11[r17] = r32
            r11[r16] = r33
            r11[r18] = r19
            r29 = r11
            r1 = 0
            r27 = 0
        Ldab:
            int r11 = r9.length
            if (r1 >= r11) goto Ldce
            r11 = r9[r1]
            r31 = r1
            r1 = 6
            if (r11 >= r1) goto Ldc3
            int r1 = r27 + 1
            r11 = r29[r11]
            r37 = r8
            r32 = r9
            double r8 = (double) r11
            r23[r27] = r8
            r27 = r1
            goto Ldc7
        Ldc3:
            r37 = r8
            r32 = r9
        Ldc7:
            int r1 = r31 + 1
            r9 = r32
            r8 = r37
            goto Ldab
        Ldce:
            r37 = r8
            r1 = r26[r24]
            float r1 = r1.f57727c
            double r8 = (double) r1
            r7[r24] = r8
            int r9 = r24 + 1
            r1 = r36
            r8 = r37
            goto Ld6d
        Ldde:
            r36 = r1
            r37 = r8
            r1 = 0
        Lde3:
            int[] r8 = r4.f57608o
            int r9 = r8.length
            if (r1 >= r9) goto Le2a
            r8 = r8[r1]
            r9 = 6
            if (r8 >= r9) goto Le1f
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String[] r11 = p113f2.r.f57720T
            int[] r9 = r4.f57608o
            r9 = r9[r1]
            r9 = r11[r9]
            java.lang.String r11 = " ["
            java.lang.String r8 = J3.B.a(r8, r9, r11)
            r9 = 0
        Le01:
            if (r9 >= r10) goto Le1f
            java.lang.StringBuilder r8 = G3.f.c(r8)
            r11 = r5[r9]
            r23 = r1
            r39 = r2
            r1 = r11[r23]
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            r21 = 1
            int r9 = r9 + 1
            r1 = r23
            r2 = r39
            goto Le01
        Le1f:
            r23 = r1
            r39 = r2
            r21 = 1
            int r1 = r23 + 1
            r2 = r39
            goto Lde3
        Le2a:
            r39 = r2
            r21 = 1
            java.lang.String[] r1 = r4.f57611r
            int r1 = r1.length
            int r1 = r1 + 1
            X1.b[] r1 = new X1.b[r1]
            r4.f57604j = r1
            r1 = 0
        Le38:
            java.lang.String[] r2 = r4.f57611r
            int r8 = r2.length
            if (r1 >= r8) goto Lefd
            r2 = r2[r1]
            r23 = r1
            r1 = 0
            r8 = 0
            r9 = 0
            r11 = 0
        Le45:
            if (r8 >= r10) goto Lede
            r24 = r8
            r8 = r26[r24]
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.a> r8 = r8.f57721H
            boolean r8 = r8.containsKey(r2)
            if (r8 == 0) goto Led4
            if (r1 != 0) goto Le7e
            double[] r11 = new double[r10]
            r1 = r26[r24]
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.a> r1 = r1.f57721H
            java.lang.Object r1 = r1.get(r2)
            androidx.constraintlayout.widget.a r1 = (androidx.constraintlayout.widget.a) r1
            if (r1 != 0) goto Le67
            r53 = 0
        Le65:
            r8 = 2
            goto Le6e
        Le67:
            int r1 = r1.c()
            r53 = r1
            goto Le65
        Le6e:
            int[] r1 = new int[r8]
            r21 = 1
            r1[r21] = r53
            r22 = 0
            r1[r22] = r10
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r3, r1)
            double[][] r1 = (double[][]) r1
        Le7e:
            r8 = r26[r24]
            r53 = r1
            float r1 = r8.f57727c
            r40 = r0
            double r0 = (double) r1
            r11[r9] = r0
            r0 = r53[r9]
            java.util.LinkedHashMap<java.lang.String, androidx.constraintlayout.widget.a> r1 = r8.f57721H
            java.lang.Object r1 = r1.get(r2)
            androidx.constraintlayout.widget.a r1 = (androidx.constraintlayout.widget.a) r1
            if (r1 != 0) goto Le98
            r21 = 1
            goto Lecf
        Le98:
            int r8 = r1.c()
            r54 = r0
            r0 = 1
            if (r8 != r0) goto Lead
            float r1 = r1.a()
            r21 = r0
            double r0 = (double) r1
            r22 = 0
            r54[r22] = r0
            goto Lecf
        Lead:
            r21 = r0
            int r0 = r1.c()
            float[] r8 = new float[r0]
            r1.b(r8)
            r1 = 0
            r27 = 0
        Lebb:
            if (r1 >= r0) goto Lecf
            int r29 = r27 + 1
            r31 = r0
            r0 = r8[r1]
            r32 = r1
            double r0 = (double) r0
            r54[r27] = r0
            int r1 = r32 + 1
            r27 = r29
            r0 = r31
            goto Lebb
        Lecf:
            int r9 = r9 + 1
            r1 = r53
            goto Led8
        Led4:
            r40 = r0
            r21 = 1
        Led8:
            int r8 = r24 + 1
            r0 = r40
            goto Le45
        Lede:
            r40 = r0
            r21 = 1
            double[] r0 = java.util.Arrays.copyOf(r11, r9)
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r9)
            double[][] r1 = (double[][]) r1
            X1.b[] r2 = r4.f57604j
            int r8 = r23 + 1
            int r9 = r4.f57599e
            X1.b r0 = X1.b.a(r9, r0, r1)
            r2[r8] = r0
            r1 = r8
            r0 = r40
            goto Le38
        Lefd:
            r40 = r0
            X1.b[] r0 = r4.f57604j
            int r1 = r4.f57599e
            X1.b r1 = X1.b.a(r1, r7, r5)
            r22 = 0
            r0[r22] = r1
            r0 = r26[r22]
            int r0 = r0.f57734k
            r9 = -1
            if (r0 == r9) goto Lf53
            int[] r0 = new int[r10]
            double[] r1 = new double[r10]
            r7 = 2
            int[] r2 = new int[r7]
            r21 = 1
            r2[r21] = r7
            r2[r22] = r10
            java.lang.Object r2 = java.lang.reflect.Array.newInstance(r3, r2)
            double[][] r2 = (double[][]) r2
            r3 = 0
        Lf26:
            if (r3 >= r10) goto Lf4c
            r5 = r26[r3]
            int r8 = r5.f57734k
            r0[r3] = r8
            float r8 = r5.f57727c
            double r7 = (double) r8
            r1[r3] = r7
            r7 = r2[r3]
            float r8 = r5.f57729e
            r53 = r10
            double r9 = (double) r8
            r22 = 0
            r7[r22] = r9
            float r5 = r5.f57730f
            double r8 = (double) r5
            r21 = 1
            r7[r21] = r8
            int r3 = r3 + 1
            r10 = r53
            r7 = 2
            r9 = -1
            goto Lf26
        Lf4c:
            X1.a r3 = new X1.a
            r3.<init>(r0, r1, r2)
            r4.f57605k = r3
        Lf53:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r4.f57618z = r0
            if (r28 == 0) goto L11d5
            java.util.Iterator r0 = r25.iterator()
            r10 = 2143289344(0x7fc00000, float:NaN)
        Lf62:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L119f
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "CUSTOM"
            boolean r2 = r1.startsWith(r2)
            if (r2 == 0) goto Lf8d
            e2.c$b r2 = new e2.c$b
            r2.<init>()
            r53 = r0
            r0 = r2
            r11 = r30
            r9 = r34
            r7 = r35
            r5 = r36
            r8 = r37
            r3 = r39
        Lf8a:
            r2 = 0
            goto L1171
        Lf8d:
            int r2 = r1.hashCode()
            switch(r2) {
                case -1249320806: goto L10d5;
                case -1249320805: goto L10ba;
                case -1225497657: goto L109f;
                case -1225497656: goto L1080;
                case -1225497655: goto L105e;
                case -1001078227: goto L103a;
                case -908189618: goto L1021;
                case -908189617: goto L1006;
                case -797520672: goto Lfeb;
                case -40300674: goto Lfd0;
                case -4379043: goto Lfc6;
                case 37232917: goto Lfbc;
                case 92909918: goto Lfb2;
                case 156108012: goto Lfa6;
                default: goto Lf94;
            }
        Lf94:
            r11 = r30
            r9 = r34
            r7 = r35
            r5 = r36
            r8 = r37
            r3 = r39
            r2 = r40
        Lfa2:
            r23 = -1
            goto L10ed
        Lfa6:
            java.lang.String r2 = "waveOffset"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto Lfaf
            goto Lf94
        Lfaf:
            r2 = 13
            goto Lfd9
        Lfb2:
            boolean r2 = r1.equals(r15)
            if (r2 != 0) goto Lfb9
            goto Lf94
        Lfb9:
            r2 = 12
            goto Lfd9
        Lfbc:
            boolean r2 = r1.equals(r12)
            if (r2 != 0) goto Lfc3
            goto Lf94
        Lfc3:
            r2 = 11
            goto Lfd9
        Lfc6:
            boolean r2 = r1.equals(r14)
            if (r2 != 0) goto Lfcd
            goto Lf94
        Lfcd:
            r2 = 10
            goto Lfd9
        Lfd0:
            boolean r2 = r1.equals(r13)
            if (r2 != 0) goto Lfd7
            goto Lf94
        Lfd7:
            r2 = 9
        Lfd9:
            r23 = r2
            r11 = r30
            r9 = r34
            r7 = r35
            r5 = r36
            r8 = r37
            r3 = r39
            r2 = r40
            goto L10ed
        Lfeb:
            java.lang.String r2 = "waveVariesBy"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto Lff4
            goto Lf94
        Lff4:
            r11 = r30
            r9 = r34
            r7 = r35
            r5 = r36
            r8 = r37
            r3 = r39
            r2 = r40
            r23 = 8
            goto L10ed
        L1006:
            r2 = r40
            boolean r3 = r1.equals(r2)
            r11 = r30
            r9 = r34
            r7 = r35
            r5 = r36
            r8 = r37
            if (r3 != 0) goto L101b
            r3 = r39
            goto Lfa2
        L101b:
            r3 = r39
            r23 = 7
            goto L10ed
        L1021:
            r3 = r39
            r2 = r40
            boolean r5 = r1.equals(r3)
            if (r5 != 0) goto L102c
            goto L1044
        L102c:
            r11 = r30
            r9 = r34
            r7 = r35
            r5 = r36
            r8 = r37
            r23 = 6
            goto L10ed
        L103a:
            r3 = r39
            r2 = r40
            boolean r5 = r1.equals(r6)
            if (r5 != 0) goto L1050
        L1044:
            r11 = r30
            r9 = r34
            r7 = r35
            r5 = r36
            r8 = r37
            goto Lfa2
        L1050:
            r23 = r18
            r11 = r30
            r9 = r34
            r7 = r35
            r5 = r36
            r8 = r37
            goto L10ed
        L105e:
            r8 = r37
            r3 = r39
            r2 = r40
            boolean r5 = r1.equals(r8)
            if (r5 != 0) goto L1074
            r11 = r30
            r9 = r34
            r7 = r35
            r5 = r36
            goto Lfa2
        L1074:
            r23 = r16
            r11 = r30
            r9 = r34
            r7 = r35
            r5 = r36
            goto L10ed
        L1080:
            r5 = r36
            r8 = r37
            r3 = r39
            r2 = r40
            boolean r7 = r1.equals(r5)
            if (r7 != 0) goto L1096
            r11 = r30
            r9 = r34
            r7 = r35
            goto Lfa2
        L1096:
            r23 = r17
            r11 = r30
            r9 = r34
            r7 = r35
            goto L10ed
        L109f:
            r7 = r35
            r5 = r36
            r8 = r37
            r3 = r39
            r2 = r40
            boolean r9 = r1.equals(r7)
            r11 = r30
            if (r9 != 0) goto L10b5
            r9 = r34
            goto Lfa2
        L10b5:
            r9 = r34
            r23 = 2
            goto L10ed
        L10ba:
            r9 = r34
            r7 = r35
            r5 = r36
            r8 = r37
            r3 = r39
            r2 = r40
            boolean r11 = r1.equals(r9)
            if (r11 != 0) goto L10d0
            r11 = r30
            goto Lfa2
        L10d0:
            r11 = r30
            r23 = 1
            goto L10ed
        L10d5:
            r11 = r30
            r9 = r34
            r7 = r35
            r5 = r36
            r8 = r37
            r3 = r39
            r2 = r40
            boolean r23 = r1.equals(r11)
            if (r23 != 0) goto L10eb
            goto Lfa2
        L10eb:
            r23 = 0
        L10ed:
            switch(r23) {
                case 0: goto L1167;
                case 1: goto L115c;
                case 2: goto L1151;
                case 3: goto L1146;
                case 4: goto L113b;
                case 5: goto L112e;
                case 6: goto L1128;
                case 7: goto L1122;
                case 8: goto L111c;
                case 9: goto L1116;
                case 10: goto L1110;
                case 11: goto L110a;
                case 12: goto L1104;
                case 13: goto L10f7;
                default: goto L10f0;
            }
        L10f0:
            r53 = r0
            r40 = r2
            r0 = 0
            goto Lf8a
        L10f7:
            e2.c$a r23 = new e2.c$a
            r23.<init>()
        L10fc:
            r53 = r0
            r40 = r2
            r0 = r23
            goto Lf8a
        L1104:
            e2.c$a r23 = new e2.c$a
            r23.<init>()
            goto L10fc
        L110a:
            e2.c$d r23 = new e2.c$d
            r23.<init>()
            goto L10fc
        L1110:
            e2.c$c r23 = new e2.c$c
            r23.<init>()
            goto L10fc
        L1116:
            e2.c$f r23 = new e2.c$f
            r23.<init>()
            goto L10fc
        L111c:
            e2.c$a r23 = new e2.c$a
            r23.<init>()
            goto L10fc
        L1122:
            e2.c$j r23 = new e2.c$j
            r23.<init>()
            goto L10fc
        L1128:
            e2.c$i r23 = new e2.c$i
            r23.<init>()
            goto L10fc
        L112e:
            r53 = r0
            e2.c$e r0 = new e2.c$e
            r0.<init>()
            r40 = r2
            r2 = 0
            r0.f57086g = r2
            goto L1171
        L113b:
            r53 = r0
            r40 = r2
            r2 = 0
            e2.c$m r0 = new e2.c$m
            r0.<init>()
            goto L1171
        L1146:
            r53 = r0
            r40 = r2
            r2 = 0
            e2.c$l r0 = new e2.c$l
            r0.<init>()
            goto L1171
        L1151:
            r53 = r0
            r40 = r2
            r2 = 0
            e2.c$k r0 = new e2.c$k
            r0.<init>()
            goto L1171
        L115c:
            r53 = r0
            r40 = r2
            r2 = 0
            e2.c$h r0 = new e2.c$h
            r0.<init>()
            goto L1171
        L1167:
            r53 = r0
            r40 = r2
            r2 = 0
            e2.c$g r0 = new e2.c$g
            r0.<init>()
        L1171:
            if (r0 != 0) goto L1183
            r0 = r53
            r39 = r3
        L1177:
            r36 = r5
            r35 = r7
            r37 = r8
            r34 = r9
            r30 = r11
            goto Lf62
        L1183:
            int r2 = r0.f25420e
            r39 = r3
            r3 = 1
            if (r2 != r3) goto L1195
            boolean r2 = java.lang.Float.isNaN(r10)
            if (r2 == 0) goto L1195
            float r2 = r4.c()
            r10 = r2
        L1195:
            r0.f25417b = r1
            java.util.HashMap<java.lang.String, e2.c> r2 = r4.f57618z
            r2.put(r1, r0)
            r0 = r53
            goto L1177
        L119f:
            java.util.Iterator r0 = r28.iterator()
        L11a3:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L11bb
            java.lang.Object r1 = r0.next()
            f2.d r1 = (p113f2.d) r1
            boolean r2 = r1 instanceof p113f2.f
            if (r2 == 0) goto L11a3
            f2.f r1 = (p113f2.f) r1
            java.util.HashMap<java.lang.String, e2.c> r2 = r4.f57618z
            r1.g(r2)
            goto L11a3
        L11bb:
            java.util.HashMap<java.lang.String, e2.c> r0 = r4.f57618z
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L11c5:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L11d5
            java.lang.Object r1 = r0.next()
            e2.c r1 = (p092e2.c) r1
            r1.c()
            goto L11c5
        L11d5:
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = " start: x: "
            r0.<init>(r1)
            f2.r r1 = r3.f57600f
            float r2 = r1.f57729e
            r0.append(r2)
            java.lang.String r2 = " y: "
            r0.append(r2)
            float r1 = r1.f57730f
            r0.append(r1)
            java.lang.String r1 = " end: x: "
            r0.append(r1)
            f2.r r3 = r3.f57601g
            float r1 = r3.f57729e
            r0.append(r1)
            r0.append(r2)
            float r3 = r3.f57730f
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
