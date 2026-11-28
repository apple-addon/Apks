package androidx.constraintlayout.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends android.view.ViewGroup {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static p134g2.e f30178T;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final android.util.SparseArray<p048c2.e> f30179H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final androidx.constraintlayout.widget.ConstraintLayout.c f30180L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f30181M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f30182Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.util.SparseArray<android.view.View> f30183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList<androidx.constraintlayout.widget.b> f30184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p048c2.f f30185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f30189g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f30190h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f30191j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.constraintlayout.widget.c f30192k;
    public p134g2.a l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f30193x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.util.HashMap<java.lang.String, java.lang.Integer> f30194y;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30195a = null;

        static {
                c2.e$b[] r0 = c2.e.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.constraintlayout.widget.ConstraintLayout.a.f30195a = r0
                c2.e$b r1 = c2.e.b.FIXED     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = androidx.constraintlayout.widget.ConstraintLayout.a.f30195a     // Catch: java.lang.NoSuchFieldError -> L1d
                c2.e$b r1 = c2.e.b.WRAP_CONTENT     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = androidx.constraintlayout.widget.ConstraintLayout.a.f30195a     // Catch: java.lang.NoSuchFieldError -> L28
                c2.e$b r1 = c2.e.b.MATCH_PARENT     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = androidx.constraintlayout.widget.ConstraintLayout.a.f30195a     // Catch: java.lang.NoSuchFieldError -> L33
                c2.e$b r1 = c2.e.b.MATCH_CONSTRAINT     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends android.view.ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f30196A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f30197B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public final int f30198C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public final int f30199D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public float f30200E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public float f30201F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public java.lang.String f30202G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public float f30203H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public float f30204I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public int f30205J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public int f30206K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public int f30207L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public int f30208M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public int f30209N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public int f30210O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public int f30211P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f30212Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public float f30213R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public float f30214S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public int f30215T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public int f30216U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public int f30217V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public boolean f30218W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public boolean f30219X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public java.lang.String f30220Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public int f30221Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30222a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public boolean f30223a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f30224b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public boolean f30225b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f30226c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public boolean f30227c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f30228d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public boolean f30229d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f30230e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public boolean f30231e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f30232f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public boolean f30233f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f30234g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public int f30235g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f30236h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public int f30237h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f30238i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f30239i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f30240j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f30241j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f30242k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public int f30243k0;
        public int l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public int f30244l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f30245m;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public float f30246m0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f30247n;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public int f30248n0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f30249o;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public int f30250o0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f30251p;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public float f30252p0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f30253q;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public p048c2.e f30254q0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public float f30255r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f30256s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f30257t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f30258u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f30259v;
        public final int w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f30260x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final int f30261y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f30262z;

        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final android.util.SparseIntArray f30263a = null;

            static {
                    android.util.SparseIntArray r0 = new android.util.SparseIntArray
                    r0.<init>()
                    androidx.constraintlayout.widget.ConstraintLayout.b.a.f30263a = r0
                    r1 = 98
                    r2 = 64
                    r0.append(r1, r2)
                    r1 = 75
                    r3 = 65
                    r0.append(r1, r3)
                    r1 = 84
                    r4 = 8
                    r0.append(r1, r4)
                    r1 = 85
                    r4 = 9
                    r0.append(r1, r4)
                    r1 = 87
                    r4 = 10
                    r0.append(r1, r4)
                    r1 = 88
                    r4 = 11
                    r0.append(r1, r4)
                    r1 = 94
                    r4 = 12
                    r0.append(r1, r4)
                    r1 = 93
                    r4 = 13
                    r0.append(r1, r4)
                    r1 = 14
                    r0.append(r3, r1)
                    r1 = 15
                    r0.append(r2, r1)
                    r1 = 60
                    r2 = 16
                    r0.append(r1, r2)
                    r1 = 62
                    r2 = 52
                    r0.append(r1, r2)
                    r1 = 61
                    r2 = 53
                    r0.append(r1, r2)
                    r1 = 2
                    r2 = 66
                    r0.append(r2, r1)
                    r1 = 68
                    r3 = 3
                    r0.append(r1, r3)
                    r1 = 4
                    r3 = 67
                    r0.append(r3, r1)
                    r1 = 103(0x67, float:1.44E-43)
                    r4 = 49
                    r0.append(r1, r4)
                    r1 = 104(0x68, float:1.46E-43)
                    r4 = 50
                    r0.append(r1, r4)
                    r1 = 72
                    r4 = 5
                    r0.append(r1, r4)
                    r1 = 73
                    r4 = 6
                    r0.append(r1, r4)
                    r1 = 74
                    r4 = 7
                    r0.append(r1, r4)
                    r1 = 55
                    r0.append(r1, r3)
                    r3 = 0
                    r4 = 1
                    r0.append(r3, r4)
                    r3 = 89
                    r4 = 17
                    r0.append(r3, r4)
                    r3 = 90
                    r4 = 18
                    r0.append(r3, r4)
                    r3 = 71
                    r4 = 19
                    r0.append(r3, r4)
                    r3 = 70
                    r4 = 20
                    r0.append(r3, r4)
                    r3 = 108(0x6c, float:1.51E-43)
                    r4 = 21
                    r0.append(r3, r4)
                    r3 = 111(0x6f, float:1.56E-43)
                    r4 = 22
                    r0.append(r3, r4)
                    r3 = 109(0x6d, float:1.53E-43)
                    r4 = 23
                    r0.append(r3, r4)
                    r3 = 106(0x6a, float:1.49E-43)
                    r4 = 24
                    r0.append(r3, r4)
                    r3 = 110(0x6e, float:1.54E-43)
                    r4 = 25
                    r0.append(r3, r4)
                    r3 = 107(0x6b, float:1.5E-43)
                    r4 = 26
                    r0.append(r3, r4)
                    r3 = 105(0x69, float:1.47E-43)
                    r0.append(r3, r1)
                    r1 = 112(0x70, float:1.57E-43)
                    r3 = 54
                    r0.append(r1, r3)
                    r1 = 80
                    r3 = 29
                    r0.append(r1, r3)
                    r1 = 95
                    r3 = 30
                    r0.append(r1, r3)
                    r1 = 69
                    r3 = 44
                    r0.append(r1, r3)
                    r1 = 82
                    r3 = 45
                    r0.append(r1, r3)
                    r1 = 97
                    r3 = 46
                    r0.append(r1, r3)
                    r1 = 81
                    r3 = 47
                    r0.append(r1, r3)
                    r1 = 96
                    r3 = 48
                    r0.append(r1, r3)
                    r1 = 58
                    r3 = 27
                    r0.append(r1, r3)
                    r1 = 57
                    r3 = 28
                    r0.append(r1, r3)
                    r1 = 99
                    r3 = 31
                    r0.append(r1, r3)
                    r1 = 76
                    r3 = 32
                    r0.append(r1, r3)
                    r1 = 101(0x65, float:1.42E-43)
                    r3 = 33
                    r0.append(r1, r3)
                    r1 = 100
                    r3 = 34
                    r0.append(r1, r3)
                    r1 = 102(0x66, float:1.43E-43)
                    r3 = 35
                    r0.append(r1, r3)
                    r1 = 78
                    r3 = 36
                    r0.append(r1, r3)
                    r1 = 77
                    r3 = 37
                    r0.append(r1, r3)
                    r1 = 79
                    r3 = 38
                    r0.append(r1, r3)
                    r1 = 83
                    r3 = 39
                    r0.append(r1, r3)
                    r1 = 92
                    r3 = 40
                    r0.append(r1, r3)
                    r1 = 86
                    r3 = 41
                    r0.append(r1, r3)
                    r1 = 63
                    r3 = 42
                    r0.append(r1, r3)
                    r1 = 59
                    r3 = 43
                    r0.append(r1, r3)
                    r1 = 91
                    r3 = 51
                    r0.append(r1, r3)
                    r1 = 114(0x72, float:1.6E-43)
                    r0.append(r1, r2)
                    return
            }
        }

        public b(int r7) {
                r6 = this;
                r0 = -2
                r6.<init>(r7, r0)
                r7 = -1
                r6.f30222a = r7
                r6.f30224b = r7
                r0 = -1082130432(0xffffffffbf800000, float:-1.0)
                r6.f30226c = r0
                r1 = 1
                r6.f30228d = r1
                r6.f30230e = r7
                r6.f30232f = r7
                r6.f30234g = r7
                r6.f30236h = r7
                r6.f30238i = r7
                r6.f30240j = r7
                r6.f30242k = r7
                r6.l = r7
                r6.f30245m = r7
                r6.f30247n = r7
                r6.f30249o = r7
                r6.f30251p = r7
                r2 = 0
                r6.f30253q = r2
                r3 = 0
                r6.f30255r = r3
                r6.f30256s = r7
                r6.f30257t = r7
                r6.f30258u = r7
                r6.f30259v = r7
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r6.w = r3
                r6.f30260x = r3
                r6.f30261y = r3
                r6.f30262z = r3
                r6.f30196A = r3
                r6.f30197B = r3
                r6.f30198C = r3
                r6.f30199D = r2
                r4 = 1056964608(0x3f000000, float:0.5)
                r6.f30200E = r4
                r6.f30201F = r4
                r5 = 0
                r6.f30202G = r5
                r6.f30203H = r0
                r6.f30204I = r0
                r6.f30205J = r2
                r6.f30206K = r2
                r6.f30207L = r2
                r6.f30208M = r2
                r6.f30209N = r2
                r6.f30210O = r2
                r6.f30211P = r2
                r6.f30212Q = r2
                r0 = 1065353216(0x3f800000, float:1.0)
                r6.f30213R = r0
                r6.f30214S = r0
                r6.f30215T = r7
                r6.f30216U = r7
                r6.f30217V = r7
                r6.f30218W = r2
                r6.f30219X = r2
                r6.f30220Y = r5
                r6.f30221Z = r2
                r6.f30223a0 = r1
                r6.f30225b0 = r1
                r6.f30227c0 = r2
                r6.f30229d0 = r2
                r6.f30231e0 = r2
                r6.f30233f0 = r2
                r6.f30235g0 = r7
                r6.f30237h0 = r7
                r6.f30239i0 = r7
                r6.f30241j0 = r7
                r6.f30243k0 = r3
                r6.f30244l0 = r3
                r6.f30246m0 = r4
                c2.e r7 = new c2.e
                r7.<init>()
                r6.f30254q0 = r7
                return
        }

        public b(android.content.Context r10, android.util.AttributeSet r11) {
                r9 = this;
                r9.<init>(r10, r11)
                r0 = -1
                r9.f30222a = r0
                r9.f30224b = r0
                r1 = -1082130432(0xffffffffbf800000, float:-1.0)
                r9.f30226c = r1
                r2 = 1
                r9.f30228d = r2
                r9.f30230e = r0
                r9.f30232f = r0
                r9.f30234g = r0
                r9.f30236h = r0
                r9.f30238i = r0
                r9.f30240j = r0
                r9.f30242k = r0
                r9.l = r0
                r9.f30245m = r0
                r9.f30247n = r0
                r9.f30249o = r0
                r9.f30251p = r0
                r3 = 0
                r9.f30253q = r3
                r4 = 0
                r9.f30255r = r4
                r9.f30256s = r0
                r9.f30257t = r0
                r9.f30258u = r0
                r9.f30259v = r0
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                r9.w = r5
                r9.f30260x = r5
                r9.f30261y = r5
                r9.f30262z = r5
                r9.f30196A = r5
                r9.f30197B = r5
                r9.f30198C = r5
                r9.f30199D = r3
                r6 = 1056964608(0x3f000000, float:0.5)
                r9.f30200E = r6
                r9.f30201F = r6
                r7 = 0
                r9.f30202G = r7
                r9.f30203H = r1
                r9.f30204I = r1
                r9.f30205J = r3
                r9.f30206K = r3
                r9.f30207L = r3
                r9.f30208M = r3
                r9.f30209N = r3
                r9.f30210O = r3
                r9.f30211P = r3
                r9.f30212Q = r3
                r1 = 1065353216(0x3f800000, float:1.0)
                r9.f30213R = r1
                r9.f30214S = r1
                r9.f30215T = r0
                r9.f30216U = r0
                r9.f30217V = r0
                r9.f30218W = r3
                r9.f30219X = r3
                r9.f30220Y = r7
                r9.f30221Z = r3
                r9.f30223a0 = r2
                r9.f30225b0 = r2
                r9.f30227c0 = r3
                r9.f30229d0 = r3
                r9.f30231e0 = r3
                r9.f30233f0 = r3
                r9.f30235g0 = r0
                r9.f30237h0 = r0
                r9.f30239i0 = r0
                r9.f30241j0 = r0
                r9.f30243k0 = r5
                r9.f30244l0 = r5
                r9.f30246m0 = r6
                c2.e r1 = new c2.e
                r1.<init>()
                r9.f30254q0 = r1
                int[] r1 = p134g2.d.f58507b
                android.content.res.TypedArray r10 = r10.obtainStyledAttributes(r11, r1)
                int r11 = r10.getIndexCount()
                r1 = r3
            La4:
                if (r1 >= r11) goto L386
                int r5 = r10.getIndex(r1)
                android.util.SparseIntArray r6 = androidx.constraintlayout.widget.ConstraintLayout.b.a.f30263a
                int r6 = r6.get(r5)
                r7 = 2
                r8 = -2
                switch(r6) {
                    case 1: goto L37a;
                    case 2: goto L369;
                    case 3: goto L360;
                    case 4: goto L34b;
                    case 5: goto L342;
                    case 6: goto L339;
                    case 7: goto L330;
                    case 8: goto L31f;
                    case 9: goto L30e;
                    case 10: goto L2fc;
                    case 11: goto L2ea;
                    case 12: goto L2d8;
                    case 13: goto L2c6;
                    case 14: goto L2b4;
                    case 15: goto L2a2;
                    case 16: goto L290;
                    case 17: goto L27e;
                    case 18: goto L26c;
                    case 19: goto L25a;
                    case 20: goto L248;
                    case 21: goto L23e;
                    case 22: goto L234;
                    case 23: goto L22a;
                    case 24: goto L220;
                    case 25: goto L216;
                    case 26: goto L20c;
                    case 27: goto L202;
                    case 28: goto L1f8;
                    case 29: goto L1ee;
                    case 30: goto L1e4;
                    case 31: goto L1dc;
                    case 32: goto L1d4;
                    case 33: goto L1be;
                    case 34: goto L1a8;
                    case 35: goto L198;
                    case 36: goto L182;
                    case 37: goto L16c;
                    case 38: goto L15c;
                    default: goto Lb5;
                }
            Lb5:
                switch(r6) {
                    case 44: goto L153;
                    case 45: goto L149;
                    case 46: goto L13f;
                    case 47: goto L137;
                    case 48: goto L12f;
                    case 49: goto L125;
                    case 50: goto L11b;
                    case 51: goto L113;
                    case 52: goto L101;
                    case 53: goto Lef;
                    case 54: goto Le5;
                    case 55: goto Ldb;
                    default: goto Lb8;
                }
            Lb8:
                switch(r6) {
                    case 64: goto Ld6;
                    case 65: goto Ld1;
                    case 66: goto Lc7;
                    case 67: goto Lbd;
                    default: goto Lbb;
                }
            Lbb:
                goto L382
            Lbd:
                boolean r6 = r9.f30228d
                boolean r5 = r10.getBoolean(r5, r6)
                r9.f30228d = r5
                goto L382
            Lc7:
                int r6 = r9.f30221Z
                int r5 = r10.getInt(r5, r6)
                r9.f30221Z = r5
                goto L382
            Ld1:
                androidx.constraintlayout.widget.c.n(r9, r10, r5, r2)
                goto L382
            Ld6:
                androidx.constraintlayout.widget.c.n(r9, r10, r5, r3)
                goto L382
            Ldb:
                int r6 = r9.f30198C
                int r5 = r10.getDimensionPixelSize(r5, r6)
                r9.f30198C = r5
                goto L382
            Le5:
                int r6 = r9.f30199D
                int r5 = r10.getDimensionPixelSize(r5, r6)
                r9.f30199D = r5
                goto L382
            Lef:
                int r6 = r9.f30249o
                int r6 = r10.getResourceId(r5, r6)
                r9.f30249o = r6
                if (r6 != r0) goto L382
                int r5 = r10.getInt(r5, r0)
                r9.f30249o = r5
                goto L382
            L101:
                int r6 = r9.f30247n
                int r6 = r10.getResourceId(r5, r6)
                r9.f30247n = r6
                if (r6 != r0) goto L382
                int r5 = r10.getInt(r5, r0)
                r9.f30247n = r5
                goto L382
            L113:
                java.lang.String r5 = r10.getString(r5)
                r9.f30220Y = r5
                goto L382
            L11b:
                int r6 = r9.f30216U
                int r5 = r10.getDimensionPixelOffset(r5, r6)
                r9.f30216U = r5
                goto L382
            L125:
                int r6 = r9.f30215T
                int r5 = r10.getDimensionPixelOffset(r5, r6)
                r9.f30215T = r5
                goto L382
            L12f:
                int r5 = r10.getInt(r5, r3)
                r9.f30206K = r5
                goto L382
            L137:
                int r5 = r10.getInt(r5, r3)
                r9.f30205J = r5
                goto L382
            L13f:
                float r6 = r9.f30204I
                float r5 = r10.getFloat(r5, r6)
                r9.f30204I = r5
                goto L382
            L149:
                float r6 = r9.f30203H
                float r5 = r10.getFloat(r5, r6)
                r9.f30203H = r5
                goto L382
            L153:
                java.lang.String r5 = r10.getString(r5)
                androidx.constraintlayout.widget.c.o(r9, r5)
                goto L382
            L15c:
                float r6 = r9.f30214S
                float r5 = r10.getFloat(r5, r6)
                float r5 = java.lang.Math.max(r4, r5)
                r9.f30214S = r5
                r9.f30208M = r7
                goto L382
            L16c:
                int r6 = r9.f30212Q     // Catch: java.lang.Exception -> L176
                int r6 = r10.getDimensionPixelSize(r5, r6)     // Catch: java.lang.Exception -> L176
                r9.f30212Q = r6     // Catch: java.lang.Exception -> L176
                goto L382
            L176:
                int r6 = r9.f30212Q
                int r5 = r10.getInt(r5, r6)
                if (r5 != r8) goto L382
                r9.f30212Q = r8
                goto L382
            L182:
                int r6 = r9.f30210O     // Catch: java.lang.Exception -> L18c
                int r6 = r10.getDimensionPixelSize(r5, r6)     // Catch: java.lang.Exception -> L18c
                r9.f30210O = r6     // Catch: java.lang.Exception -> L18c
                goto L382
            L18c:
                int r6 = r9.f30210O
                int r5 = r10.getInt(r5, r6)
                if (r5 != r8) goto L382
                r9.f30210O = r8
                goto L382
            L198:
                float r6 = r9.f30213R
                float r5 = r10.getFloat(r5, r6)
                float r5 = java.lang.Math.max(r4, r5)
                r9.f30213R = r5
                r9.f30207L = r7
                goto L382
            L1a8:
                int r6 = r9.f30211P     // Catch: java.lang.Exception -> L1b2
                int r6 = r10.getDimensionPixelSize(r5, r6)     // Catch: java.lang.Exception -> L1b2
                r9.f30211P = r6     // Catch: java.lang.Exception -> L1b2
                goto L382
            L1b2:
                int r6 = r9.f30211P
                int r5 = r10.getInt(r5, r6)
                if (r5 != r8) goto L382
                r9.f30211P = r8
                goto L382
            L1be:
                int r6 = r9.f30209N     // Catch: java.lang.Exception -> L1c8
                int r6 = r10.getDimensionPixelSize(r5, r6)     // Catch: java.lang.Exception -> L1c8
                r9.f30209N = r6     // Catch: java.lang.Exception -> L1c8
                goto L382
            L1c8:
                int r6 = r9.f30209N
                int r5 = r10.getInt(r5, r6)
                if (r5 != r8) goto L382
                r9.f30209N = r8
                goto L382
            L1d4:
                int r5 = r10.getInt(r5, r3)
                r9.f30208M = r5
                goto L382
            L1dc:
                int r5 = r10.getInt(r5, r3)
                r9.f30207L = r5
                goto L382
            L1e4:
                float r6 = r9.f30201F
                float r5 = r10.getFloat(r5, r6)
                r9.f30201F = r5
                goto L382
            L1ee:
                float r6 = r9.f30200E
                float r5 = r10.getFloat(r5, r6)
                r9.f30200E = r5
                goto L382
            L1f8:
                boolean r6 = r9.f30219X
                boolean r5 = r10.getBoolean(r5, r6)
                r9.f30219X = r5
                goto L382
            L202:
                boolean r6 = r9.f30218W
                boolean r5 = r10.getBoolean(r5, r6)
                r9.f30218W = r5
                goto L382
            L20c:
                int r6 = r9.f30197B
                int r5 = r10.getDimensionPixelSize(r5, r6)
                r9.f30197B = r5
                goto L382
            L216:
                int r6 = r9.f30196A
                int r5 = r10.getDimensionPixelSize(r5, r6)
                r9.f30196A = r5
                goto L382
            L220:
                int r6 = r9.f30262z
                int r5 = r10.getDimensionPixelSize(r5, r6)
                r9.f30262z = r5
                goto L382
            L22a:
                int r6 = r9.f30261y
                int r5 = r10.getDimensionPixelSize(r5, r6)
                r9.f30261y = r5
                goto L382
            L234:
                int r6 = r9.f30260x
                int r5 = r10.getDimensionPixelSize(r5, r6)
                r9.f30260x = r5
                goto L382
            L23e:
                int r6 = r9.w
                int r5 = r10.getDimensionPixelSize(r5, r6)
                r9.w = r5
                goto L382
            L248:
                int r6 = r9.f30259v
                int r6 = r10.getResourceId(r5, r6)
                r9.f30259v = r6
                if (r6 != r0) goto L382
                int r5 = r10.getInt(r5, r0)
                r9.f30259v = r5
                goto L382
            L25a:
                int r6 = r9.f30258u
                int r6 = r10.getResourceId(r5, r6)
                r9.f30258u = r6
                if (r6 != r0) goto L382
                int r5 = r10.getInt(r5, r0)
                r9.f30258u = r5
                goto L382
            L26c:
                int r6 = r9.f30257t
                int r6 = r10.getResourceId(r5, r6)
                r9.f30257t = r6
                if (r6 != r0) goto L382
                int r5 = r10.getInt(r5, r0)
                r9.f30257t = r5
                goto L382
            L27e:
                int r6 = r9.f30256s
                int r6 = r10.getResourceId(r5, r6)
                r9.f30256s = r6
                if (r6 != r0) goto L382
                int r5 = r10.getInt(r5, r0)
                r9.f30256s = r5
                goto L382
            L290:
                int r6 = r9.f30245m
                int r6 = r10.getResourceId(r5, r6)
                r9.f30245m = r6
                if (r6 != r0) goto L382
                int r5 = r10.getInt(r5, r0)
                r9.f30245m = r5
                goto L382
            L2a2:
                int r6 = r9.l
                int r6 = r10.getResourceId(r5, r6)
                r9.l = r6
                if (r6 != r0) goto L382
                int r5 = r10.getInt(r5, r0)
                r9.l = r5
                goto L382
            L2b4:
                int r6 = r9.f30242k
                int r6 = r10.getResourceId(r5, r6)
                r9.f30242k = r6
                if (r6 != r0) goto L382
                int r5 = r10.getInt(r5, r0)
                r9.f30242k = r5
                goto L382
            L2c6:
                int r6 = r9.f30240j
                int r6 = r10.getResourceId(r5, r6)
                r9.f30240j = r6
                if (r6 != r0) goto L382
                int r5 = r10.getInt(r5, r0)
                r9.f30240j = r5
                goto L382
            L2d8:
                int r6 = r9.f30238i
                int r6 = r10.getResourceId(r5, r6)
                r9.f30238i = r6
                if (r6 != r0) goto L382
                int r5 = r10.getInt(r5, r0)
                r9.f30238i = r5
                goto L382
            L2ea:
                int r6 = r9.f30236h
                int r6 = r10.getResourceId(r5, r6)
                r9.f30236h = r6
                if (r6 != r0) goto L382
                int r5 = r10.getInt(r5, r0)
                r9.f30236h = r5
                goto L382
            L2fc:
                int r6 = r9.f30234g
                int r6 = r10.getResourceId(r5, r6)
                r9.f30234g = r6
                if (r6 != r0) goto L382
                int r5 = r10.getInt(r5, r0)
                r9.f30234g = r5
                goto L382
            L30e:
                int r6 = r9.f30232f
                int r6 = r10.getResourceId(r5, r6)
                r9.f30232f = r6
                if (r6 != r0) goto L382
                int r5 = r10.getInt(r5, r0)
                r9.f30232f = r5
                goto L382
            L31f:
                int r6 = r9.f30230e
                int r6 = r10.getResourceId(r5, r6)
                r9.f30230e = r6
                if (r6 != r0) goto L382
                int r5 = r10.getInt(r5, r0)
                r9.f30230e = r5
                goto L382
            L330:
                float r6 = r9.f30226c
                float r5 = r10.getFloat(r5, r6)
                r9.f30226c = r5
                goto L382
            L339:
                int r6 = r9.f30224b
                int r5 = r10.getDimensionPixelOffset(r5, r6)
                r9.f30224b = r5
                goto L382
            L342:
                int r6 = r9.f30222a
                int r5 = r10.getDimensionPixelOffset(r5, r6)
                r9.f30222a = r5
                goto L382
            L34b:
                float r6 = r9.f30255r
                float r5 = r10.getFloat(r5, r6)
                r6 = 1135869952(0x43b40000, float:360.0)
                float r5 = r5 % r6
                r9.f30255r = r5
                int r7 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
                if (r7 >= 0) goto L382
                float r5 = r6 - r5
                float r5 = r5 % r6
                r9.f30255r = r5
                goto L382
            L360:
                int r6 = r9.f30253q
                int r5 = r10.getDimensionPixelSize(r5, r6)
                r9.f30253q = r5
                goto L382
            L369:
                int r6 = r9.f30251p
                int r6 = r10.getResourceId(r5, r6)
                r9.f30251p = r6
                if (r6 != r0) goto L382
                int r5 = r10.getInt(r5, r0)
                r9.f30251p = r5
                goto L382
            L37a:
                int r6 = r9.f30217V
                int r5 = r10.getInt(r5, r6)
                r9.f30217V = r5
            L382:
                int r1 = r1 + 1
                goto La4
            L386:
                r10.recycle()
                r9.a()
                return
        }

        public b(android.view.ViewGroup.LayoutParams r7) {
                r6 = this;
                r6.<init>(r7)
                r7 = -1
                r6.f30222a = r7
                r6.f30224b = r7
                r0 = -1082130432(0xffffffffbf800000, float:-1.0)
                r6.f30226c = r0
                r1 = 1
                r6.f30228d = r1
                r6.f30230e = r7
                r6.f30232f = r7
                r6.f30234g = r7
                r6.f30236h = r7
                r6.f30238i = r7
                r6.f30240j = r7
                r6.f30242k = r7
                r6.l = r7
                r6.f30245m = r7
                r6.f30247n = r7
                r6.f30249o = r7
                r6.f30251p = r7
                r2 = 0
                r6.f30253q = r2
                r3 = 0
                r6.f30255r = r3
                r6.f30256s = r7
                r6.f30257t = r7
                r6.f30258u = r7
                r6.f30259v = r7
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r6.w = r3
                r6.f30260x = r3
                r6.f30261y = r3
                r6.f30262z = r3
                r6.f30196A = r3
                r6.f30197B = r3
                r6.f30198C = r3
                r6.f30199D = r2
                r4 = 1056964608(0x3f000000, float:0.5)
                r6.f30200E = r4
                r6.f30201F = r4
                r5 = 0
                r6.f30202G = r5
                r6.f30203H = r0
                r6.f30204I = r0
                r6.f30205J = r2
                r6.f30206K = r2
                r6.f30207L = r2
                r6.f30208M = r2
                r6.f30209N = r2
                r6.f30210O = r2
                r6.f30211P = r2
                r6.f30212Q = r2
                r0 = 1065353216(0x3f800000, float:1.0)
                r6.f30213R = r0
                r6.f30214S = r0
                r6.f30215T = r7
                r6.f30216U = r7
                r6.f30217V = r7
                r6.f30218W = r2
                r6.f30219X = r2
                r6.f30220Y = r5
                r6.f30221Z = r2
                r6.f30223a0 = r1
                r6.f30225b0 = r1
                r6.f30227c0 = r2
                r6.f30229d0 = r2
                r6.f30231e0 = r2
                r6.f30233f0 = r2
                r6.f30235g0 = r7
                r6.f30237h0 = r7
                r6.f30239i0 = r7
                r6.f30241j0 = r7
                r6.f30243k0 = r3
                r6.f30244l0 = r3
                r6.f30246m0 = r4
                c2.e r7 = new c2.e
                r7.<init>()
                r6.f30254q0 = r7
                return
        }

        public final void a() {
                r6 = this;
                r0 = 0
                r6.f30229d0 = r0
                r1 = 1
                r6.f30223a0 = r1
                r6.f30225b0 = r1
                int r2 = r6.width
                r3 = -2
                if (r2 != r3) goto L19
                boolean r4 = r6.f30218W
                if (r4 == 0) goto L19
                r6.f30223a0 = r0
                int r4 = r6.f30207L
                if (r4 != 0) goto L19
                r6.f30207L = r1
            L19:
                int r4 = r6.height
                if (r4 != r3) goto L29
                boolean r5 = r6.f30219X
                if (r5 == 0) goto L29
                r6.f30225b0 = r0
                int r5 = r6.f30208M
                if (r5 != 0) goto L29
                r6.f30208M = r1
            L29:
                r5 = -1
                if (r2 == 0) goto L2e
                if (r2 != r5) goto L3a
            L2e:
                r6.f30223a0 = r0
                if (r2 != 0) goto L3a
                int r2 = r6.f30207L
                if (r2 != r1) goto L3a
                r6.width = r3
                r6.f30218W = r1
            L3a:
                if (r4 == 0) goto L3e
                if (r4 != r5) goto L4a
            L3e:
                r6.f30225b0 = r0
                if (r4 != 0) goto L4a
                int r0 = r6.f30208M
                if (r0 != r1) goto L4a
                r6.height = r3
                r6.f30219X = r1
            L4a:
                float r0 = r6.f30226c
                r2 = -1082130432(0xffffffffbf800000, float:-1.0)
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L5c
                int r0 = r6.f30222a
                if (r0 != r5) goto L5c
                int r0 = r6.f30224b
                if (r0 == r5) goto L5b
                goto L5c
            L5b:
                return
            L5c:
                r6.f30229d0 = r1
                r6.f30223a0 = r1
                r6.f30225b0 = r1
                c2.e r0 = r6.f30254q0
                boolean r0 = r0 instanceof p048c2.h
                if (r0 != 0) goto L6f
                c2.h r0 = new c2.h
                r0.<init>()
                r6.f30254q0 = r0
            L6f:
                c2.e r0 = r6.f30254q0
                c2.h r0 = (p048c2.h) r0
                int r6 = r6.f30217V
                r0.a0(r6)
                return
        }

        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @android.annotation.TargetApi(17)
        public final void resolveLayoutDirection(int r11) {
                r10 = this;
                int r0 = r10.leftMargin
                int r1 = r10.rightMargin
                super.resolveLayoutDirection(r11)
                int r11 = r10.getLayoutDirection()
                r2 = 0
                r3 = 1
                if (r3 != r11) goto L11
                r11 = r3
                goto L12
            L11:
                r11 = r2
            L12:
                r4 = -1
                r10.f30239i0 = r4
                r10.f30241j0 = r4
                r10.f30235g0 = r4
                r10.f30237h0 = r4
                int r5 = r10.w
                r10.f30243k0 = r5
                int r5 = r10.f30261y
                r10.f30244l0 = r5
                float r5 = r10.f30200E
                r10.f30246m0 = r5
                int r6 = r10.f30222a
                r10.f30248n0 = r6
                int r7 = r10.f30224b
                r10.f30250o0 = r7
                float r8 = r10.f30226c
                r10.f30252p0 = r8
                r9 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r11 == 0) goto L94
                int r11 = r10.f30256s
                if (r11 == r4) goto L3f
                r10.f30239i0 = r11
            L3d:
                r2 = r3
                goto L46
            L3f:
                int r11 = r10.f30257t
                if (r11 == r4) goto L46
                r10.f30241j0 = r11
                goto L3d
            L46:
                int r11 = r10.f30258u
                if (r11 == r4) goto L4d
                r10.f30237h0 = r11
                r2 = r3
            L4d:
                int r11 = r10.f30259v
                if (r11 == r4) goto L54
                r10.f30235g0 = r11
                r2 = r3
            L54:
                int r11 = r10.f30196A
                if (r11 == r9) goto L5a
                r10.f30244l0 = r11
            L5a:
                int r11 = r10.f30197B
                if (r11 == r9) goto L60
                r10.f30243k0 = r11
            L60:
                r11 = 1065353216(0x3f800000, float:1.0)
                if (r2 == 0) goto L68
                float r2 = r11 - r5
                r10.f30246m0 = r2
            L68:
                boolean r2 = r10.f30229d0
                if (r2 == 0) goto Lb8
                int r2 = r10.f30217V
                if (r2 != r3) goto Lb8
                boolean r2 = r10.f30228d
                if (r2 == 0) goto Lb8
                r2 = -1082130432(0xffffffffbf800000, float:-1.0)
                int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                if (r3 == 0) goto L82
                float r11 = r11 - r8
                r10.f30252p0 = r11
                r10.f30248n0 = r4
                r10.f30250o0 = r4
                goto Lb8
            L82:
                if (r6 == r4) goto L8b
                r10.f30250o0 = r6
                r10.f30248n0 = r4
                r10.f30252p0 = r2
                goto Lb8
            L8b:
                if (r7 == r4) goto Lb8
                r10.f30248n0 = r7
                r10.f30250o0 = r4
                r10.f30252p0 = r2
                goto Lb8
            L94:
                int r11 = r10.f30256s
                if (r11 == r4) goto L9a
                r10.f30237h0 = r11
            L9a:
                int r11 = r10.f30257t
                if (r11 == r4) goto La0
                r10.f30235g0 = r11
            La0:
                int r11 = r10.f30258u
                if (r11 == r4) goto La6
                r10.f30239i0 = r11
            La6:
                int r11 = r10.f30259v
                if (r11 == r4) goto Lac
                r10.f30241j0 = r11
            Lac:
                int r11 = r10.f30196A
                if (r11 == r9) goto Lb2
                r10.f30243k0 = r11
            Lb2:
                int r11 = r10.f30197B
                if (r11 == r9) goto Lb8
                r10.f30244l0 = r11
            Lb8:
                int r11 = r10.f30258u
                if (r11 != r4) goto L102
                int r11 = r10.f30259v
                if (r11 != r4) goto L102
                int r11 = r10.f30257t
                if (r11 != r4) goto L102
                int r11 = r10.f30256s
                if (r11 != r4) goto L102
                int r11 = r10.f30234g
                if (r11 == r4) goto Ld7
                r10.f30239i0 = r11
                int r11 = r10.rightMargin
                if (r11 > 0) goto Le5
                if (r1 <= 0) goto Le5
                r10.rightMargin = r1
                goto Le5
            Ld7:
                int r11 = r10.f30236h
                if (r11 == r4) goto Le5
                r10.f30241j0 = r11
                int r11 = r10.rightMargin
                if (r11 > 0) goto Le5
                if (r1 <= 0) goto Le5
                r10.rightMargin = r1
            Le5:
                int r11 = r10.f30230e
                if (r11 == r4) goto Lf4
                r10.f30235g0 = r11
                int r11 = r10.leftMargin
                if (r11 > 0) goto L102
                if (r0 <= 0) goto L102
                r10.leftMargin = r0
                return
            Lf4:
                int r11 = r10.f30232f
                if (r11 == r4) goto L102
                r10.f30237h0 = r11
                int r11 = r10.leftMargin
                if (r11 > 0) goto L102
                if (r0 <= 0) goto L102
                r10.leftMargin = r0
            L102:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements p070d2.b.InterfaceC0658b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.constraintlayout.widget.ConstraintLayout f30264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f30265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f30266c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f30267d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f30268e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f30269f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f30270g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ androidx.constraintlayout.widget.ConstraintLayout f30271h;

        public c(androidx.constraintlayout.widget.ConstraintLayout r1, androidx.constraintlayout.widget.ConstraintLayout r2) {
                r0 = this;
                r0.<init>()
                r0.f30271h = r1
                r0.f30264a = r2
                return
        }

        public static boolean c(int r2, int r3, int r4) {
                if (r2 != r3) goto L3
                goto L1e
            L3:
                int r0 = android.view.View.MeasureSpec.getMode(r2)
                android.view.View.MeasureSpec.getSize(r2)
                int r2 = android.view.View.MeasureSpec.getMode(r3)
                int r3 = android.view.View.MeasureSpec.getSize(r3)
                r1 = 1073741824(0x40000000, float:2.0)
                if (r2 != r1) goto L20
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r0 == r2) goto L1c
                if (r0 != 0) goto L20
            L1c:
                if (r4 != r3) goto L20
            L1e:
                r2 = 1
                return r2
            L20:
                r2 = 0
                return r2
        }

        @Override // p070d2.b.InterfaceC0658b
        public final void a() {
                r9 = this;
                androidx.constraintlayout.widget.ConstraintLayout r9 = r9.f30264a
                int r0 = r9.getChildCount()
                r1 = 0
                r2 = r1
            L8:
                if (r2 >= r0) goto L57
                android.view.View r3 = r9.getChildAt(r2)
                boolean r4 = r3 instanceof androidx.constraintlayout.widget.e
                if (r4 == 0) goto L54
                androidx.constraintlayout.widget.e r3 = (androidx.constraintlayout.widget.e) r3
                android.view.View r4 = r3.f30432b
                if (r4 != 0) goto L19
                goto L54
            L19:
                android.view.ViewGroup$LayoutParams r4 = r3.getLayoutParams()
                androidx.constraintlayout.widget.ConstraintLayout$b r4 = (androidx.constraintlayout.widget.ConstraintLayout.b) r4
                android.view.View r3 = r3.f30432b
                android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
                androidx.constraintlayout.widget.ConstraintLayout$b r3 = (androidx.constraintlayout.widget.ConstraintLayout.b) r3
                c2.e r5 = r3.f30254q0
                r5.f36446j0 = r1
                c2.e r6 = r4.f30254q0
                c2.e$b[] r7 = r6.f36422V
                r7 = r7[r1]
                c2.e$b r8 = c2.e.b.FIXED
                if (r7 == r8) goto L3c
                int r5 = r5.v()
                r6.W(r5)
            L3c:
                c2.e r4 = r4.f30254q0
                c2.e$b[] r5 = r4.f36422V
                r6 = 1
                r5 = r5[r6]
                if (r5 == r8) goto L4e
                c2.e r5 = r3.f30254q0
                int r5 = r5.p()
                r4.R(r5)
            L4e:
                c2.e r3 = r3.f30254q0
                r4 = 8
                r3.f36446j0 = r4
            L54:
                int r2 = r2 + 1
                goto L8
            L57:
                java.util.ArrayList<androidx.constraintlayout.widget.b> r0 = r9.f30184b
                int r0 = r0.size()
                if (r0 <= 0) goto L6f
            L5f:
                if (r1 >= r0) goto L6f
                java.util.ArrayList<androidx.constraintlayout.widget.b> r2 = r9.f30184b
                java.lang.Object r2 = r2.get(r1)
                androidx.constraintlayout.widget.b r2 = (androidx.constraintlayout.widget.b) r2
                r2.getClass()
                int r1 = r1 + 1
                goto L5f
            L6f:
                return
        }

        @Override // p070d2.b.InterfaceC0658b
        @android.annotation.SuppressLint({"WrongCall"})
        public final void b(p048c2.e r17, d2.b.a r18) {
                r16 = this;
                r0 = r16
                r1 = r17
                r2 = r18
                if (r1 != 0) goto La
                goto L1da
            La:
                int r3 = r1.f36446j0
                r4 = 8
                r5 = 0
                if (r3 != r4) goto L1c
                boolean r3 = r1.f36407G
                if (r3 != 0) goto L1c
                r2.f56519e = r5
                r2.f56520f = r5
                r2.f56521g = r5
                return
            L1c:
                c2.e r3 = r1.f36423W
                if (r3 != 0) goto L22
                goto L1da
            L22:
                c2.e$b r3 = r2.f56515a
                c2.e$b r4 = r2.f56516b
                int r6 = r2.f56517c
                int r7 = r2.f56518d
                int r8 = r0.f30265b
                int r9 = r0.f30266c
                int r8 = r8 + r9
                int r9 = r0.f30267d
                java.lang.Object r10 = r1.f36444i0
                android.view.View r10 = (android.view.View) r10
                int[] r11 = androidx.constraintlayout.widget.ConstraintLayout.a.f30195a
                int r12 = r3.ordinal()
                r12 = r11[r12]
                c2.d r13 = r1.f36413M
                c2.d r14 = r1.f36411K
                r15 = 2
                r5 = 1
                if (r12 == r5) goto Lad
                if (r12 == r15) goto La5
                r6 = 3
                if (r12 == r6) goto L91
                r6 = 4
                if (r12 == r6) goto L50
                r6 = 0
                goto Lb3
            L50:
                int r6 = r0.f30269f
                r12 = -2
                int r6 = android.view.ViewGroup.getChildMeasureSpec(r6, r9, r12)
                int r9 = r1.f36462s
                if (r9 != r5) goto L5d
                r9 = r5
                goto L5e
            L5d:
                r9 = 0
            L5e:
                int r12 = r2.f56524j
                if (r12 == r5) goto L64
                if (r12 != r15) goto Lb3
            L64:
                int r12 = r10.getMeasuredHeight()
                int r5 = r1.p()
                if (r12 != r5) goto L70
                r5 = 1
                goto L71
            L70:
                r5 = 0
            L71:
                int r12 = r2.f56524j
                if (r12 == r15) goto L85
                if (r9 == 0) goto L85
                if (r9 == 0) goto L7b
                if (r5 != 0) goto L85
            L7b:
                boolean r5 = r10 instanceof androidx.constraintlayout.widget.e
                if (r5 != 0) goto L85
                boolean r5 = r1.F()
                if (r5 == 0) goto Lb3
            L85:
                int r5 = r1.v()
                r6 = 1073741824(0x40000000, float:2.0)
                int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r6)
            L8f:
                r6 = r5
                goto Lb3
            L91:
                int r5 = r0.f30269f
                if (r14 == 0) goto L98
                int r6 = r14.f36398g
                goto L99
            L98:
                r6 = 0
            L99:
                if (r13 == 0) goto L9e
                int r12 = r13.f36398g
                int r6 = r6 + r12
            L9e:
                int r9 = r9 + r6
                r6 = -1
                int r5 = android.view.ViewGroup.getChildMeasureSpec(r5, r9, r6)
                goto L8f
            La5:
                int r5 = r0.f30269f
                r12 = -2
                int r5 = android.view.ViewGroup.getChildMeasureSpec(r5, r9, r12)
                goto L8f
            Lad:
                r5 = 1073741824(0x40000000, float:2.0)
                int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r5)
            Lb3:
                int r5 = r4.ordinal()
                r5 = r11[r5]
                r9 = 1
                if (r5 == r9) goto L127
                if (r5 == r15) goto L11f
                r7 = 3
                if (r5 == r7) goto L107
                r7 = 4
                if (r5 == r7) goto Lc7
                r5 = 0
                goto L12e
            Lc7:
                int r5 = r0.f30270g
                r12 = -2
                int r5 = android.view.ViewGroup.getChildMeasureSpec(r5, r8, r12)
                int r7 = r1.f36464t
                if (r7 != r9) goto Ld4
                r7 = r9
                goto Ld5
            Ld4:
                r7 = 0
            Ld5:
                int r8 = r2.f56524j
                if (r8 == r9) goto Ldb
                if (r8 != r15) goto L12e
            Ldb:
                int r8 = r10.getMeasuredWidth()
                int r9 = r1.v()
                if (r8 != r9) goto Le7
                r8 = 1
                goto Le8
            Le7:
                r8 = 0
            Le8:
                int r9 = r2.f56524j
                if (r9 == r15) goto Lfc
                if (r7 == 0) goto Lfc
                if (r7 == 0) goto Lf2
                if (r8 != 0) goto Lfc
            Lf2:
                boolean r7 = r10 instanceof androidx.constraintlayout.widget.e
                if (r7 != 0) goto Lfc
                boolean r7 = r1.G()
                if (r7 == 0) goto L12e
            Lfc:
                int r5 = r1.p()
                r7 = 1073741824(0x40000000, float:2.0)
                int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r7)
                goto L12e
            L107:
                int r5 = r0.f30270g
                if (r14 == 0) goto L110
                c2.d r7 = r1.f36412L
                int r7 = r7.f36398g
                goto L111
            L110:
                r7 = 0
            L111:
                if (r13 == 0) goto L118
                c2.d r9 = r1.f36414N
                int r9 = r9.f36398g
                int r7 = r7 + r9
            L118:
                int r8 = r8 + r7
                r7 = -1
                int r5 = android.view.ViewGroup.getChildMeasureSpec(r5, r8, r7)
                goto L12e
            L11f:
                int r5 = r0.f30270g
                r12 = -2
                int r5 = android.view.ViewGroup.getChildMeasureSpec(r5, r8, r12)
                goto L12e
            L127:
                r5 = 1073741824(0x40000000, float:2.0)
                int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
                r5 = r7
            L12e:
                c2.e r7 = r1.f36423W
                c2.f r7 = (p048c2.f) r7
                androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f30271h
                if (r7 == 0) goto L19f
                int r8 = r0.f30191j
                r9 = 256(0x100, float:3.59E-43)
                boolean r8 = p048c2.k.b(r8, r9)
                if (r8 == 0) goto L19f
                int r8 = r10.getMeasuredWidth()
                int r9 = r1.v()
                if (r8 != r9) goto L19f
                int r8 = r10.getMeasuredWidth()
                int r9 = r7.v()
                if (r8 >= r9) goto L19f
                int r8 = r10.getMeasuredHeight()
                int r9 = r1.p()
                if (r8 != r9) goto L19f
                int r8 = r10.getMeasuredHeight()
                int r7 = r7.p()
                if (r8 >= r7) goto L19f
                int r7 = r10.getBaseline()
                int r8 = r1.f36434d0
                if (r7 != r8) goto L19f
                boolean r7 = r1.E()
                if (r7 != 0) goto L19f
                int r7 = r1.f36409I
                int r8 = r1.v()
                boolean r7 = c(r7, r6, r8)
                if (r7 == 0) goto L19f
                int r7 = r1.f36410J
                int r8 = r1.p()
                boolean r7 = c(r7, r5, r8)
                if (r7 == 0) goto L19f
                int r0 = r1.v()
                r2.f56519e = r0
                int r0 = r1.p()
                r2.f56520f = r0
                int r0 = r1.f36434d0
                r2.f56521g = r0
                return
            L19f:
                c2.e$b r7 = c2.e.b.MATCH_CONSTRAINT
                if (r3 != r7) goto L1a5
                r8 = 1
                goto L1a6
            L1a5:
                r8 = 0
            L1a6:
                if (r4 != r7) goto L1aa
                r7 = 1
                goto L1ab
            L1aa:
                r7 = 0
            L1ab:
                c2.e$b r9 = c2.e.b.MATCH_PARENT
                if (r4 == r9) goto L1b6
                c2.e$b r11 = c2.e.b.FIXED
                if (r4 != r11) goto L1b4
                goto L1b6
            L1b4:
                r4 = 0
                goto L1b7
            L1b6:
                r4 = 1
            L1b7:
                if (r3 == r9) goto L1c0
                c2.e$b r9 = c2.e.b.FIXED
                if (r3 != r9) goto L1be
                goto L1c0
            L1be:
                r9 = 0
                goto L1c1
            L1c0:
                r9 = 1
            L1c1:
                r3 = 0
                if (r8 == 0) goto L1cc
                float r11 = r1.f36426Z
                int r11 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
                if (r11 <= 0) goto L1cc
                r11 = 1
                goto L1cd
            L1cc:
                r11 = 0
            L1cd:
                if (r7 == 0) goto L1d7
                float r12 = r1.f36426Z
                int r3 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
                if (r3 <= 0) goto L1d7
                r3 = 1
                goto L1d8
            L1d7:
                r3 = 0
            L1d8:
                if (r10 != 0) goto L1db
            L1da:
                return
            L1db:
                android.view.ViewGroup$LayoutParams r12 = r10.getLayoutParams()
                androidx.constraintlayout.widget.ConstraintLayout$b r12 = (androidx.constraintlayout.widget.ConstraintLayout.b) r12
                int r13 = r2.f56524j
                r14 = 1
                if (r13 == r14) goto L1fc
                if (r13 == r15) goto L1fc
                if (r8 == 0) goto L1fc
                int r8 = r1.f36462s
                if (r8 != 0) goto L1fc
                if (r7 == 0) goto L1fc
                int r7 = r1.f36464t
                if (r7 == 0) goto L1f5
                goto L1fc
            L1f5:
                r6 = -1
                r7 = 0
                r13 = 0
                r14 = 0
                r15 = 0
                goto L2a0
            L1fc:
                boolean r7 = r10 instanceof p134g2.g
                if (r7 == 0) goto L20e
                boolean r7 = r1 instanceof p048c2.m
                if (r7 == 0) goto L20e
                r7 = r1
                c2.m r7 = (p048c2.m) r7
                r8 = r10
                g2.g r8 = (p134g2.g) r8
                r8.l(r7, r6, r5)
                goto L211
            L20e:
                r10.measure(r6, r5)
            L211:
                r1.f36409I = r6
                r1.f36410J = r5
                r7 = 0
                r1.f36439g = r7
                int r7 = r10.getMeasuredWidth()
                int r8 = r10.getMeasuredHeight()
                int r13 = r10.getBaseline()
                int r14 = r1.f36468v
                if (r14 <= 0) goto L22d
                int r14 = java.lang.Math.max(r14, r7)
                goto L22e
            L22d:
                r14 = r7
            L22e:
                int r15 = r1.w
                if (r15 <= 0) goto L236
                int r14 = java.lang.Math.min(r15, r14)
            L236:
                int r15 = r1.f36470y
                if (r15 <= 0) goto L241
                int r15 = java.lang.Math.max(r15, r8)
            L23e:
                r16 = r3
                goto L243
            L241:
                r15 = r8
                goto L23e
            L243:
                int r3 = r1.f36471z
                if (r3 <= 0) goto L24b
                int r15 = java.lang.Math.min(r3, r15)
            L24b:
                int r0 = r0.f30191j
                r3 = 1
                boolean r0 = p048c2.k.b(r0, r3)
                if (r0 != 0) goto L26d
                r0 = 1056964608(0x3f000000, float:0.5)
                if (r11 == 0) goto L262
                if (r4 == 0) goto L262
                float r3 = r1.f36426Z
                float r4 = (float) r15
                float r4 = r4 * r3
                float r4 = r4 + r0
                int r0 = (int) r4
                r14 = r0
                goto L26d
            L262:
                if (r16 == 0) goto L26d
                if (r9 == 0) goto L26d
                float r3 = r1.f36426Z
                float r4 = (float) r14
                float r4 = r4 / r3
                float r4 = r4 + r0
                int r0 = (int) r4
                r15 = r0
            L26d:
                if (r7 != r14) goto L275
                if (r8 == r15) goto L272
                goto L275
            L272:
                r6 = -1
                r7 = 0
                goto L2a0
            L275:
                if (r7 == r14) goto L27e
                r7 = 1073741824(0x40000000, float:2.0)
                int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r14, r7)
                goto L280
            L27e:
                r7 = 1073741824(0x40000000, float:2.0)
            L280:
                if (r8 == r15) goto L286
                int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r15, r7)
            L286:
                r10.measure(r6, r5)
                r1.f36409I = r6
                r1.f36410J = r5
                r7 = 0
                r1.f36439g = r7
                int r0 = r10.getMeasuredWidth()
                int r3 = r10.getMeasuredHeight()
                int r4 = r10.getBaseline()
                r14 = r0
                r15 = r3
                r13 = r4
                r6 = -1
            L2a0:
                if (r13 == r6) goto L2a4
                r9 = 1
                goto L2a5
            L2a4:
                r9 = r7
            L2a5:
                int r0 = r2.f56517c
                if (r14 != r0) goto L2b0
                int r0 = r2.f56518d
                if (r15 == r0) goto L2ae
                goto L2b0
            L2ae:
                r5 = r7
                goto L2b1
            L2b0:
                r5 = 1
            L2b1:
                r2.f56523i = r5
                boolean r0 = r12.f30227c0
                if (r0 == 0) goto L2b8
                r9 = 1
            L2b8:
                if (r9 == 0) goto L2c4
                r6 = -1
                if (r13 == r6) goto L2c4
                int r0 = r1.f36434d0
                if (r0 == r13) goto L2c4
                r3 = 1
                r2.f56523i = r3
            L2c4:
                r2.f56519e = r14
                r2.f56520f = r15
                r2.f56522h = r9
                r2.f56521g = r13
                return
        }
    }

    public ConstraintLayout(android.content.Context r3) {
            r2 = this;
            r2.<init>(r3)
            android.util.SparseArray r3 = new android.util.SparseArray
            r3.<init>()
            r2.f30183a = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 4
            r3.<init>(r0)
            r2.f30184b = r3
            c2.f r3 = new c2.f
            r3.<init>()
            r2.f30185c = r3
            r3 = 0
            r2.f30186d = r3
            r2.f30187e = r3
            r0 = 2147483647(0x7fffffff, float:NaN)
            r2.f30188f = r0
            r2.f30189g = r0
            r0 = 1
            r2.f30190h = r0
            r0 = 257(0x101, float:3.6E-43)
            r2.f30191j = r0
            r0 = 0
            r2.f30192k = r0
            r2.l = r0
            r1 = -1
            r2.f30193x = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r2.f30194y = r1
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            r2.f30179H = r1
            androidx.constraintlayout.widget.ConstraintLayout$c r1 = new androidx.constraintlayout.widget.ConstraintLayout$c
            r1.<init>(r2, r2)
            r2.f30180L = r1
            r2.f30181M = r3
            r2.f30182Q = r3
            r2.e(r0, r3)
            return
    }

    public ConstraintLayout(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r1.<init>(r2, r3)
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r1.f30183a = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 4
            r2.<init>(r0)
            r1.f30184b = r2
            c2.f r2 = new c2.f
            r2.<init>()
            r1.f30185c = r2
            r2 = 0
            r1.f30186d = r2
            r1.f30187e = r2
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1.f30188f = r0
            r1.f30189g = r0
            r0 = 1
            r1.f30190h = r0
            r0 = 257(0x101, float:3.6E-43)
            r1.f30191j = r0
            r0 = 0
            r1.f30192k = r0
            r1.l = r0
            r0 = -1
            r1.f30193x = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f30194y = r0
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            r1.f30179H = r0
            androidx.constraintlayout.widget.ConstraintLayout$c r0 = new androidx.constraintlayout.widget.ConstraintLayout$c
            r0.<init>(r1, r1)
            r1.f30180L = r0
            r1.f30181M = r2
            r1.f30182Q = r2
            r1.e(r3, r2)
            return
    }

    public ConstraintLayout(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r1.<init>(r2, r3, r4)
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            r1.f30183a = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 4
            r2.<init>(r0)
            r1.f30184b = r2
            c2.f r2 = new c2.f
            r2.<init>()
            r1.f30185c = r2
            r2 = 0
            r1.f30186d = r2
            r1.f30187e = r2
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1.f30188f = r0
            r1.f30189g = r0
            r0 = 1
            r1.f30190h = r0
            r0 = 257(0x101, float:3.6E-43)
            r1.f30191j = r0
            r0 = 0
            r1.f30192k = r0
            r1.l = r0
            r0 = -1
            r1.f30193x = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f30194y = r0
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            r1.f30179H = r0
            androidx.constraintlayout.widget.ConstraintLayout$c r0 = new androidx.constraintlayout.widget.ConstraintLayout$c
            r0.<init>(r1, r1)
            r1.f30180L = r0
            r1.f30181M = r2
            r1.f30182Q = r2
            r1.e(r3, r4)
            return
    }

    private int getPaddingWidth() {
            r3 = this;
            int r0 = r3.getPaddingLeft()
            r1 = 0
            int r0 = java.lang.Math.max(r1, r0)
            int r2 = r3.getPaddingRight()
            int r2 = java.lang.Math.max(r1, r2)
            int r2 = r2 + r0
            int r0 = r3.getPaddingStart()
            int r0 = java.lang.Math.max(r1, r0)
            int r3 = r3.getPaddingEnd()
            int r3 = java.lang.Math.max(r1, r3)
            int r3 = r3 + r0
            if (r3 <= 0) goto L26
            return r3
        L26:
            return r2
    }

    public static p134g2.e getSharedValues() {
            g2.e r0 = androidx.constraintlayout.widget.ConstraintLayout.f30178T
            if (r0 != 0) goto L17
            g2.e r0 = new g2.e
            r0.<init>()
            android.util.SparseIntArray r1 = new android.util.SparseIntArray
            r1.<init>()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f58530a = r1
            androidx.constraintlayout.widget.ConstraintLayout.f30178T = r0
        L17:
            g2.e r0 = androidx.constraintlayout.widget.ConstraintLayout.f30178T
            return r0
    }

    public final void b(boolean r15, android.view.View r16, p048c2.e r17, androidx.constraintlayout.widget.ConstraintLayout.b r18, android.util.SparseArray<p048c2.e> r19) {
            r14 = this;
            r0 = r16
            r1 = r17
            r6 = r18
            r7 = r19
            r6.a()
            int r2 = r0.getVisibility()
            r1.f36446j0 = r2
            boolean r2 = r6.f30233f0
            r8 = 1
            if (r2 == 0) goto L1c
            r1.f36407G = r8
            r2 = 8
            r1.f36446j0 = r2
        L1c:
            r1.f36444i0 = r0
            boolean r2 = r0 instanceof androidx.constraintlayout.widget.b
            if (r2 == 0) goto L2b
            androidx.constraintlayout.widget.b r0 = (androidx.constraintlayout.widget.b) r0
            c2.f r2 = r14.f30185c
            boolean r2 = r2.f36473A0
            r0.j(r1, r2)
        L2b:
            boolean r0 = r6.f30229d0
            r9 = -1
            if (r0 == 0) goto L5e
            r14 = r1
            c2.h r14 = (p048c2.h) r14
            int r15 = r6.f30248n0
            int r0 = r6.f30250o0
            float r1 = r6.f30252p0
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 == 0) goto L48
            if (r3 <= 0) goto L5d
            r14.f36537v0 = r1
            r14.f36538w0 = r9
            r14.f36539x0 = r9
            return
        L48:
            if (r15 == r9) goto L53
            if (r15 <= r9) goto L5d
            r14.f36537v0 = r2
            r14.f36538w0 = r15
            r14.f36539x0 = r9
            return
        L53:
            if (r0 == r9) goto L5d
            if (r0 <= r9) goto L5d
            r14.f36537v0 = r2
            r14.f36538w0 = r9
            r14.f36539x0 = r0
        L5d:
            return
        L5e:
            int r0 = r6.f30235g0
            int r2 = r6.f30237h0
            int r10 = r6.f30239i0
            int r11 = r6.f30241j0
            int r5 = r6.f30243k0
            int r12 = r6.f30244l0
            float r13 = r6.f30246m0
            int r3 = r6.f30251p
            if (r3 == r9) goto L8d
            java.lang.Object r14 = r7.get(r3)
            r2 = r14
            c2.e r2 = (p048c2.e) r2
            if (r2 == 0) goto L89
            float r14 = r6.f30255r
            int r4 = r6.f30253q
            c2.d$a r1 = c2.d.a.CENTER
            r5 = 0
            r3 = r1
            r0 = r17
            r0.A(r1, r2, r3, r4, r5)
            r1 = r0
            r1.f36405E = r14
        L89:
            r0 = r1
            r2 = r6
            goto L18e
        L8d:
            if (r0 == r9) goto La3
            java.lang.Object r0 = r7.get(r0)
            r2 = r0
            c2.e r2 = (p048c2.e) r2
            if (r2 == 0) goto Lb9
            c2.d$a r1 = c2.d.a.LEFT
            int r4 = r6.leftMargin
            r3 = r1
            r0 = r17
            r0.A(r1, r2, r3, r4, r5)
            goto Lb9
        La3:
            if (r2 == r9) goto Lb9
            java.lang.Object r0 = r7.get(r2)
            r2 = r0
            c2.e r2 = (p048c2.e) r2
            if (r2 == 0) goto Lb9
            c2.d$a r1 = c2.d.a.LEFT
            c2.d$a r3 = c2.d.a.RIGHT
            int r4 = r6.leftMargin
            r0 = r17
            r0.A(r1, r2, r3, r4, r5)
        Lb9:
            if (r10 == r9) goto Ld1
            java.lang.Object r0 = r7.get(r10)
            r2 = r0
            c2.e r2 = (p048c2.e) r2
            if (r2 == 0) goto Le7
            c2.d$a r1 = c2.d.a.RIGHT
            c2.d$a r3 = c2.d.a.LEFT
            int r4 = r6.rightMargin
            r0 = r17
            r5 = r12
            r0.A(r1, r2, r3, r4, r5)
            goto Le7
        Ld1:
            r5 = r12
            if (r11 == r9) goto Le7
            java.lang.Object r0 = r7.get(r11)
            r2 = r0
            c2.e r2 = (p048c2.e) r2
            if (r2 == 0) goto Le7
            c2.d$a r1 = c2.d.a.RIGHT
            int r4 = r6.rightMargin
            r3 = r1
            r0 = r17
            r0.A(r1, r2, r3, r4, r5)
        Le7:
            int r0 = r6.f30238i
            if (r0 == r9) goto L101
            java.lang.Object r0 = r7.get(r0)
            r2 = r0
            c2.e r2 = (p048c2.e) r2
            if (r2 == 0) goto L11b
            c2.d$a r1 = c2.d.a.TOP
            int r4 = r6.topMargin
            int r5 = r6.f30260x
            r3 = r1
            r0 = r17
            r0.A(r1, r2, r3, r4, r5)
            goto L11b
        L101:
            int r0 = r6.f30240j
            if (r0 == r9) goto L11b
            java.lang.Object r0 = r7.get(r0)
            r2 = r0
            c2.e r2 = (p048c2.e) r2
            if (r2 == 0) goto L11b
            c2.d$a r1 = c2.d.a.TOP
            c2.d$a r3 = c2.d.a.BOTTOM
            int r4 = r6.topMargin
            int r5 = r6.f30260x
            r0 = r17
            r0.A(r1, r2, r3, r4, r5)
        L11b:
            int r0 = r6.f30242k
            if (r0 == r9) goto L136
            java.lang.Object r0 = r7.get(r0)
            r2 = r0
            c2.e r2 = (p048c2.e) r2
            if (r2 == 0) goto L14f
            c2.d$a r1 = c2.d.a.BOTTOM
            c2.d$a r3 = c2.d.a.TOP
            int r4 = r6.bottomMargin
            int r5 = r6.f30262z
            r0 = r17
            r0.A(r1, r2, r3, r4, r5)
            goto L14f
        L136:
            int r0 = r6.l
            if (r0 == r9) goto L14f
            java.lang.Object r0 = r7.get(r0)
            r2 = r0
            c2.e r2 = (p048c2.e) r2
            if (r2 == 0) goto L14f
            c2.d$a r1 = c2.d.a.BOTTOM
            int r4 = r6.bottomMargin
            int r5 = r6.f30262z
            r3 = r1
            r0 = r17
            r0.A(r1, r2, r3, r4, r5)
        L14f:
            int r4 = r6.f30245m
            if (r4 == r9) goto L160
            c2.d$a r5 = c2.d.a.BASELINE
            r0 = r14
            r1 = r17
            r2 = r6
            r3 = r7
            r0.p(r1, r2, r3, r4, r5)
        L15d:
            r0 = r17
            goto L17f
        L160:
            r2 = r6
            int r4 = r2.f30247n
            if (r4 == r9) goto L170
            c2.d$a r5 = c2.d.a.TOP
            r0 = r14
            r1 = r17
            r3 = r19
            r0.p(r1, r2, r3, r4, r5)
            goto L15d
        L170:
            int r4 = r2.f30249o
            if (r4 == r9) goto L15d
            c2.d$a r5 = c2.d.a.BOTTOM
            r0 = r14
            r1 = r17
            r3 = r19
            r0.p(r1, r2, r3, r4, r5)
            r0 = r1
        L17f:
            r14 = 0
            int r1 = (r13 > r14 ? 1 : (r13 == r14 ? 0 : -1))
            if (r1 < 0) goto L186
            r0.f36440g0 = r13
        L186:
            float r1 = r2.f30201F
            int r14 = (r1 > r14 ? 1 : (r1 == r14 ? 0 : -1))
            if (r14 < 0) goto L18e
            r0.f36442h0 = r1
        L18e:
            if (r15 == 0) goto L19e
            int r14 = r2.f30215T
            if (r14 != r9) goto L198
            int r15 = r2.f30216U
            if (r15 == r9) goto L19e
        L198:
            int r15 = r2.f30216U
            r0.f36430b0 = r14
            r0.f36432c0 = r15
        L19e:
            boolean r14 = r2.f30223a0
            r15 = 0
            r1 = -2
            if (r14 != 0) goto L1d5
            int r14 = r2.width
            if (r14 != r9) goto L1cc
            boolean r14 = r2.f30218W
            if (r14 == 0) goto L1b2
            c2.e$b r14 = c2.e.b.MATCH_CONSTRAINT
            r0.S(r14)
            goto L1b7
        L1b2:
            c2.e$b r14 = c2.e.b.MATCH_PARENT
            r0.S(r14)
        L1b7:
            c2.d$a r14 = c2.d.a.LEFT
            c2.d r14 = r0.n(r14)
            int r3 = r2.leftMargin
            r14.f36398g = r3
            c2.d$a r14 = c2.d.a.RIGHT
            c2.d r14 = r0.n(r14)
            int r3 = r2.rightMargin
            r14.f36398g = r3
            goto L1e8
        L1cc:
            c2.e$b r14 = c2.e.b.MATCH_CONSTRAINT
            r0.S(r14)
            r0.W(r15)
            goto L1e8
        L1d5:
            c2.e$b r14 = c2.e.b.FIXED
            r0.S(r14)
            int r14 = r2.width
            r0.W(r14)
            int r14 = r2.width
            if (r14 != r1) goto L1e8
            c2.e$b r14 = c2.e.b.WRAP_CONTENT
            r0.S(r14)
        L1e8:
            boolean r14 = r2.f30225b0
            if (r14 != 0) goto L21d
            int r14 = r2.height
            if (r14 != r9) goto L214
            boolean r14 = r2.f30219X
            if (r14 == 0) goto L1fa
            c2.e$b r14 = c2.e.b.MATCH_CONSTRAINT
            r0.U(r14)
            goto L1ff
        L1fa:
            c2.e$b r14 = c2.e.b.MATCH_PARENT
            r0.U(r14)
        L1ff:
            c2.d$a r14 = c2.d.a.TOP
            c2.d r14 = r0.n(r14)
            int r1 = r2.topMargin
            r14.f36398g = r1
            c2.d$a r14 = c2.d.a.BOTTOM
            c2.d r14 = r0.n(r14)
            int r1 = r2.bottomMargin
            r14.f36398g = r1
            goto L230
        L214:
            c2.e$b r14 = c2.e.b.MATCH_CONSTRAINT
            r0.U(r14)
            r0.R(r15)
            goto L230
        L21d:
            c2.e$b r14 = c2.e.b.FIXED
            r0.U(r14)
            int r14 = r2.height
            r0.R(r14)
            int r14 = r2.height
            if (r14 != r1) goto L230
            c2.e$b r14 = c2.e.b.WRAP_CONTENT
            r0.U(r14)
        L230:
            java.lang.String r14 = r2.f30202G
            r0.O(r14)
            float r14 = r2.f30203H
            float[] r1 = r0.f36455o0
            r1[r15] = r14
            float r14 = r2.f30204I
            r1[r8] = r14
            int r14 = r2.f30205J
            r0.f36451m0 = r14
            int r14 = r2.f30206K
            r0.f36453n0 = r14
            int r14 = r2.f30221Z
            if (r14 < 0) goto L250
            r15 = 3
            if (r14 > r15) goto L250
            r0.f36460r = r14
        L250:
            int r14 = r2.f30207L
            int r15 = r2.f30209N
            int r1 = r2.f30211P
            float r3 = r2.f30213R
            r0.T(r14, r15, r1, r3)
            int r14 = r2.f30208M
            int r15 = r2.f30210O
            int r1 = r2.f30212Q
            float r2 = r2.f30214S
            r0.V(r14, r15, r1, r2)
            return
    }

    public final android.view.View c(int r1) {
            r0 = this;
            android.util.SparseArray<android.view.View> r0 = r0.f30183a
            java.lang.Object r0 = r0.get(r1)
            android.view.View r0 = (android.view.View) r0
            return r0
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(android.view.ViewGroup.LayoutParams r1) {
            r0 = this;
            boolean r0 = r1 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            return r0
    }

    public final p048c2.e d(android.view.View r2) {
            r1 = this;
            if (r2 != r1) goto L5
            c2.f r1 = r1.f30185c
            return r1
        L5:
            if (r2 == 0) goto L35
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            boolean r1 = r1 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r1 == 0) goto L18
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r1 = (androidx.constraintlayout.widget.ConstraintLayout.b) r1
            c2.e r1 = r1.f30254q0
            return r1
        L18:
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = new androidx.constraintlayout.widget.ConstraintLayout$b
            r0.<init>(r1)
            r2.setLayoutParams(r0)
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            boolean r1 = r1 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r1 == 0) goto L35
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r1 = (androidx.constraintlayout.widget.ConstraintLayout.b) r1
            c2.e r1 = r1.f30254q0
            return r1
        L35:
            r1 = 0
            return r1
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(android.graphics.Canvas r18) {
            r17 = this;
            r0 = r17
            r1 = 0
            java.util.ArrayList<androidx.constraintlayout.widget.b> r2 = r0.f30184b
            if (r2 == 0) goto L1c
            int r3 = r2.size()
            if (r3 <= 0) goto L1c
            r4 = r1
        Le:
            if (r4 >= r3) goto L1c
            java.lang.Object r5 = r2.get(r4)
            androidx.constraintlayout.widget.b r5 = (androidx.constraintlayout.widget.b) r5
            r5.getClass()
            int r4 = r4 + 1
            goto Le
        L1c:
            super.dispatchDraw(r18)
            boolean r2 = r0.isInEditMode()
            if (r2 == 0) goto Lcb
            int r2 = r0.getWidth()
            float r2 = (float) r2
            int r3 = r0.getHeight()
            float r3 = (float) r3
            int r4 = r0.getChildCount()
            r5 = r1
        L34:
            if (r5 >= r4) goto Lcb
            android.view.View r6 = r0.getChildAt(r5)
            int r7 = r6.getVisibility()
            r8 = 8
            if (r7 != r8) goto L44
            goto Lc7
        L44:
            java.lang.Object r6 = r6.getTag()
            if (r6 == 0) goto Lc7
            boolean r7 = r6 instanceof java.lang.String
            if (r7 == 0) goto Lc7
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r7 = ","
            java.lang.String[] r6 = r6.split(r7)
            int r7 = r6.length
            r8 = 4
            if (r7 != r8) goto Lc7
            r7 = r6[r1]
            int r7 = java.lang.Integer.parseInt(r7)
            r8 = 1
            r8 = r6[r8]
            int r8 = java.lang.Integer.parseInt(r8)
            r9 = 2
            r9 = r6[r9]
            int r9 = java.lang.Integer.parseInt(r9)
            r10 = 3
            r6 = r6[r10]
            int r6 = java.lang.Integer.parseInt(r6)
            float r7 = (float) r7
            r10 = 1149698048(0x44870000, float:1080.0)
            float r7 = r7 / r10
            float r7 = r7 * r2
            int r7 = (int) r7
            float r8 = (float) r8
            r11 = 1156579328(0x44f00000, float:1920.0)
            float r8 = r8 / r11
            float r8 = r8 * r3
            int r8 = (int) r8
            float r9 = (float) r9
            float r9 = r9 / r10
            float r9 = r9 * r2
            int r9 = (int) r9
            float r6 = (float) r6
            float r6 = r6 / r11
            float r6 = r6 * r3
            int r6 = (int) r6
            android.graphics.Paint r15 = new android.graphics.Paint
            r15.<init>()
            r10 = -65536(0xffffffffffff0000, float:NaN)
            r15.setColor(r10)
            float r11 = (float) r7
            float r12 = (float) r8
            int r7 = r7 + r9
            float r13 = (float) r7
            r14 = r12
            r10 = r18
            r10.drawLine(r11, r12, r13, r14, r15)
            r7 = r11
            int r8 = r8 + r6
            float r14 = (float) r8
            r11 = r13
            r10.drawLine(r11, r12, r13, r14, r15)
            r6 = r12
            r12 = r14
            r13 = r7
            r10.drawLine(r11, r12, r13, r14, r15)
            r7 = r11
            r11 = r13
            r14 = r6
            r10.drawLine(r11, r12, r13, r14, r15)
            r16 = r14
            r14 = r12
            r12 = r16
            r6 = -16711936(0xffffffffff00ff00, float:-1.7146522E38)
            r15.setColor(r6)
            r13 = r7
            r10.drawLine(r11, r12, r13, r14, r15)
            r16 = r14
            r14 = r12
            r12 = r16
            r10.drawLine(r11, r12, r13, r14, r15)
        Lc7:
            int r5 = r5 + 1
            goto L34
        Lcb:
            return
    }

    public final void e(android.util.AttributeSet r8, int r9) {
            r7 = this;
            c2.f r0 = r7.f30185c
            r0.f36444i0 = r7
            androidx.constraintlayout.widget.ConstraintLayout$c r1 = r7.f30180L
            r0.f36493z0 = r1
            d2.e r2 = r0.f36491x0
            r2.f56531f = r1
            android.util.SparseArray<android.view.View> r1 = r7.f30183a
            int r2 = r7.getId()
            r1.put(r2, r7)
            r1 = 0
            r7.f30192k = r1
            if (r8 == 0) goto La3
            android.content.Context r2 = r7.getContext()
            int[] r3 = p134g2.d.f58507b
            r4 = 0
            android.content.res.TypedArray r8 = r2.obtainStyledAttributes(r8, r3, r9, r4)
            int r9 = r8.getIndexCount()
            r2 = r4
        L2a:
            if (r2 >= r9) goto La0
            int r3 = r8.getIndex(r2)
            r5 = 16
            if (r3 != r5) goto L3d
            int r5 = r7.f30186d
            int r3 = r8.getDimensionPixelOffset(r3, r5)
            r7.f30186d = r3
            goto L9d
        L3d:
            r5 = 17
            if (r3 != r5) goto L4a
            int r5 = r7.f30187e
            int r3 = r8.getDimensionPixelOffset(r3, r5)
            r7.f30187e = r3
            goto L9d
        L4a:
            r5 = 14
            if (r3 != r5) goto L57
            int r5 = r7.f30188f
            int r3 = r8.getDimensionPixelOffset(r3, r5)
            r7.f30188f = r3
            goto L9d
        L57:
            r5 = 15
            if (r3 != r5) goto L64
            int r5 = r7.f30189g
            int r3 = r8.getDimensionPixelOffset(r3, r5)
            r7.f30189g = r3
            goto L9d
        L64:
            r5 = 113(0x71, float:1.58E-43)
            if (r3 != r5) goto L71
            int r5 = r7.f30191j
            int r3 = r8.getInt(r3, r5)
            r7.f30191j = r3
            goto L9d
        L71:
            r5 = 56
            if (r3 != r5) goto L82
            int r3 = r8.getResourceId(r3, r4)
            if (r3 == 0) goto L9d
            r7.g(r3)     // Catch: android.content.res.Resources.NotFoundException -> L7f
            goto L9d
        L7f:
            r7.l = r1
            goto L9d
        L82:
            r5 = 34
            if (r3 != r5) goto L9d
            int r3 = r8.getResourceId(r3, r4)
            androidx.constraintlayout.widget.c r5 = new androidx.constraintlayout.widget.c     // Catch: android.content.res.Resources.NotFoundException -> L99
            r5.<init>()     // Catch: android.content.res.Resources.NotFoundException -> L99
            r7.f30192k = r5     // Catch: android.content.res.Resources.NotFoundException -> L99
            android.content.Context r6 = r7.getContext()     // Catch: android.content.res.Resources.NotFoundException -> L99
            r5.k(r6, r3)     // Catch: android.content.res.Resources.NotFoundException -> L99
            goto L9b
        L99:
            r7.f30192k = r1
        L9b:
            r7.f30193x = r3
        L9d:
            int r2 = r2 + 1
            goto L2a
        La0:
            r8.recycle()
        La3:
            int r7 = r7.f30191j
            r0.f36481I0 = r7
            r7 = 512(0x200, float:7.17E-43)
            boolean r7 = r0.f0(r7)
            V1.d.f23333q = r7
            return
    }

    public final boolean f() {
            r2 = this;
            android.content.Context r0 = r2.getContext()
            android.content.pm.ApplicationInfo r0 = r0.getApplicationInfo()
            int r0 = r0.flags
            r1 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r1
            if (r0 == 0) goto L17
            int r2 = r2.getLayoutDirection()
            r0 = 1
            if (r0 != r2) goto L17
            return r0
        L17:
            r2 = 0
            return r2
    }

    @Override // android.view.View
    public final void forceLayout() {
            r1 = this;
            r0 = 1
            r1.f30190h = r0
            super.forceLayout()
            return
    }

    public void g(int r3) {
            r2 = this;
            g2.a r0 = new g2.a
            android.content.Context r1 = r2.getContext()
            r0.<init>(r1, r2, r3)
            r2.l = r0
            return
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateDefaultLayoutParams() {
            r1 = this;
            androidx.constraintlayout.widget.ConstraintLayout$b r1 = new androidx.constraintlayout.widget.ConstraintLayout$b
            r0 = -2
            r1.<init>(r0)
            return r1
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.util.AttributeSet r2) {
            r1 = this;
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = new androidx.constraintlayout.widget.ConstraintLayout$b
            android.content.Context r1 = r1.getContext()
            r0.<init>(r1, r2)
            return r0
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams r1) {
            r0 = this;
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = new androidx.constraintlayout.widget.ConstraintLayout$b
            r0.<init>(r1)
            return r0
    }

    public int getMaxHeight() {
            r0 = this;
            int r0 = r0.f30189g
            return r0
    }

    public int getMaxWidth() {
            r0 = this;
            int r0 = r0.f30188f
            return r0
    }

    public int getMinHeight() {
            r0 = this;
            int r0 = r0.f30187e
            return r0
    }

    public int getMinWidth() {
            r0 = this;
            int r0 = r0.f30186d
            return r0
    }

    public int getOptimizationLevel() {
            r0 = this;
            c2.f r0 = r0.f30185c
            int r0 = r0.f36481I0
            return r0
    }

    public java.lang.String getSceneString() {
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            c2.f r1 = r7.f30185c
            java.lang.String r2 = r1.f36447k
            r3 = -1
            if (r2 != 0) goto L25
            int r2 = r7.getId()
            if (r2 == r3) goto L21
            android.content.Context r4 = r7.getContext()
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r2 = r4.getResourceEntryName(r2)
            r1.f36447k = r2
            goto L25
        L21:
            java.lang.String r2 = "parent"
            r1.f36447k = r2
        L25:
            java.lang.String r2 = r1.f36449l0
            if (r2 != 0) goto L2d
            java.lang.String r2 = r1.f36447k
            r1.f36449l0 = r2
        L2d:
            java.util.ArrayList<c2.e> r2 = r1.f36557v0
            java.util.Iterator r2 = r2.iterator()
        L33:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L66
            java.lang.Object r4 = r2.next()
            c2.e r4 = (p048c2.e) r4
            java.lang.Object r5 = r4.f36444i0
            android.view.View r5 = (android.view.View) r5
            if (r5 == 0) goto L33
            java.lang.String r6 = r4.f36447k
            if (r6 != 0) goto L5d
            int r5 = r5.getId()
            if (r5 == r3) goto L5d
            android.content.Context r6 = r7.getContext()
            android.content.res.Resources r6 = r6.getResources()
            java.lang.String r5 = r6.getResourceEntryName(r5)
            r4.f36447k = r5
        L5d:
            java.lang.String r5 = r4.f36449l0
            if (r5 != 0) goto L33
            java.lang.String r5 = r4.f36447k
            r4.f36449l0 = r5
            goto L33
        L66:
            r1.s(r0)
            java.lang.String r7 = r0.toString()
            return r7
    }

    public final void h(int r3, int r4, int r5, int r6, boolean r7, boolean r8) {
            r2 = this;
            androidx.constraintlayout.widget.ConstraintLayout$c r0 = r2.f30180L
            int r1 = r0.f30268e
            int r0 = r0.f30267d
            int r5 = r5 + r0
            int r6 = r6 + r1
            r0 = 0
            int r3 = android.view.View.resolveSizeAndState(r5, r3, r0)
            int r4 = android.view.View.resolveSizeAndState(r6, r4, r0)
            r5 = 16777215(0xffffff, float:2.3509886E-38)
            r3 = r3 & r5
            r4 = r4 & r5
            int r5 = r2.f30188f
            int r3 = java.lang.Math.min(r5, r3)
            int r5 = r2.f30189g
            int r4 = java.lang.Math.min(r5, r4)
            r5 = 16777216(0x1000000, float:2.3509887E-38)
            if (r7 == 0) goto L27
            r3 = r3 | r5
        L27:
            if (r8 == 0) goto L2a
            r4 = r4 | r5
        L2a:
            r2.setMeasuredDimension(r3, r4)
            return
    }

    public final void l(p048c2.f r19, int r20, int r21, int r22) {
            r18 = this;
            r0 = r18
            r1 = r19
            int r2 = android.view.View.MeasureSpec.getMode(r21)
            int r3 = android.view.View.MeasureSpec.getSize(r21)
            int r4 = android.view.View.MeasureSpec.getMode(r22)
            int r5 = android.view.View.MeasureSpec.getSize(r22)
            int r6 = r0.getPaddingTop()
            r7 = 0
            int r6 = java.lang.Math.max(r7, r6)
            int r8 = r0.getPaddingBottom()
            int r8 = java.lang.Math.max(r7, r8)
            int r9 = r6 + r8
            int r10 = r0.getPaddingWidth()
            androidx.constraintlayout.widget.ConstraintLayout$c r11 = r0.f30180L
            r11.f30265b = r6
            r11.f30266c = r8
            r11.f30267d = r10
            r11.f30268e = r9
            r8 = r21
            r11.f30269f = r8
            r8 = r22
            r11.f30270g = r8
            int r8 = r0.getPaddingStart()
            int r8 = java.lang.Math.max(r7, r8)
            int r12 = r0.getPaddingEnd()
            int r12 = java.lang.Math.max(r7, r12)
            if (r8 > 0) goto L5b
            if (r12 <= 0) goto L52
            goto L5b
        L52:
            int r8 = r0.getPaddingLeft()
            int r8 = java.lang.Math.max(r7, r8)
            goto L62
        L5b:
            boolean r13 = r0.f()
            if (r13 == 0) goto L62
            r8 = r12
        L62:
            int r3 = r3 - r10
            int r5 = r5 - r9
            int r9 = r11.f30268e
            int r10 = r11.f30267d
            c2.e$b r11 = c2.e.b.FIXED
            int r12 = r0.getChildCount()
            r13 = 1073741824(0x40000000, float:2.0)
            r14 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 == r14) goto L96
            if (r2 == 0) goto L83
            if (r2 == r13) goto L7b
            r15 = r7
        L79:
            r13 = r11
            goto La3
        L7b:
            int r15 = r0.f30188f
            int r15 = r15 - r10
            int r15 = java.lang.Math.min(r15, r3)
            goto L79
        L83:
            c2.e$b r15 = c2.e.b.WRAP_CONTENT
            if (r12 != 0) goto L93
            int r13 = r0.f30186d
            int r13 = java.lang.Math.max(r7, r13)
        L8d:
            r17 = r15
            r15 = r13
            r13 = r17
            goto La3
        L93:
            r13 = r15
            r15 = r7
            goto La3
        L96:
            c2.e$b r15 = c2.e.b.WRAP_CONTENT
            if (r12 != 0) goto La1
            int r13 = r0.f30186d
            int r13 = java.lang.Math.max(r7, r13)
            goto L8d
        La1:
            r13 = r15
            r15 = r3
        La3:
            if (r4 == r14) goto Lc0
            if (r4 == 0) goto Lb5
            r14 = 1073741824(0x40000000, float:2.0)
            if (r4 == r14) goto Lad
        Lab:
            r12 = r7
            goto Lcc
        Lad:
            int r12 = r0.f30189g
            int r12 = r12 - r9
            int r12 = java.lang.Math.min(r12, r5)
            goto Lcc
        Lb5:
            c2.e$b r11 = c2.e.b.WRAP_CONTENT
            if (r12 != 0) goto Lab
            int r12 = r0.f30187e
            int r12 = java.lang.Math.max(r7, r12)
            goto Lcc
        Lc0:
            c2.e$b r11 = c2.e.b.WRAP_CONTENT
            if (r12 != 0) goto Lcb
            int r12 = r0.f30187e
            int r12 = java.lang.Math.max(r7, r12)
            goto Lcc
        Lcb:
            r12 = r5
        Lcc:
            int r14 = r1.v()
            r7 = 1
            if (r15 != r14) goto Ldc
            int r14 = r1.p()
            if (r12 == r14) goto Lda
            goto Ldc
        Lda:
            r14 = 0
            goto Le1
        Ldc:
            d2.e r14 = r1.f36491x0
            r14.f56528c = r7
            goto Lda
        Le1:
            r1.f36430b0 = r14
            r1.f36432c0 = r14
            r21 = r7
            int r7 = r0.f30188f
            int r7 = r7 - r10
            r16 = r14
            int[] r14 = r1.f36404D
            r14[r16] = r7
            int r7 = r0.f30189g
            int r7 = r7 - r9
            r14[r21] = r7
            r14 = r16
            r1.f36436e0 = r14
            r1.f36438f0 = r14
            r1.S(r13)
            r1.W(r15)
            r1.U(r11)
            r1.R(r12)
            int r7 = r0.f30186d
            int r7 = r7 - r10
            if (r7 >= 0) goto L10f
            r1.f36436e0 = r14
            goto L111
        L10f:
            r1.f36436e0 = r7
        L111:
            int r0 = r0.f30187e
            int r0 = r0 - r9
            if (r0 >= 0) goto L11e
            r1.f36438f0 = r14
        L118:
            r0 = r1
            r7 = r6
            r6 = r8
            r1 = r20
            goto L121
        L11e:
            r1.f36438f0 = r0
            goto L118
        L121:
            r0.d0(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
            r5 = this;
            int r6 = r5.getChildCount()
            boolean r7 = r5.isInEditMode()
            r8 = 0
            r9 = r8
        La:
            if (r9 >= r6) goto L5a
            android.view.View r10 = r5.getChildAt(r9)
            android.view.ViewGroup$LayoutParams r0 = r10.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = (androidx.constraintlayout.widget.ConstraintLayout.b) r0
            c2.e r1 = r0.f30254q0
            int r2 = r10.getVisibility()
            r3 = 8
            if (r2 != r3) goto L2b
            boolean r2 = r0.f30229d0
            if (r2 != 0) goto L2b
            boolean r2 = r0.f30231e0
            if (r2 != 0) goto L2b
            if (r7 != 0) goto L2b
            goto L57
        L2b:
            boolean r0 = r0.f30233f0
            if (r0 == 0) goto L30
            goto L57
        L30:
            int r0 = r1.w()
            int r2 = r1.x()
            int r3 = r1.v()
            int r3 = r3 + r0
            int r1 = r1.p()
            int r1 = r1 + r2
            r10.layout(r0, r2, r3, r1)
            boolean r4 = r10 instanceof androidx.constraintlayout.widget.e
            if (r4 == 0) goto L57
            androidx.constraintlayout.widget.e r10 = (androidx.constraintlayout.widget.e) r10
            android.view.View r10 = r10.getContent()
            if (r10 == 0) goto L57
            r10.setVisibility(r8)
            r10.layout(r0, r2, r3, r1)
        L57:
            int r9 = r9 + 1
            goto La
        L5a:
            java.util.ArrayList<androidx.constraintlayout.widget.b> r5 = r5.f30184b
            int r6 = r5.size()
            if (r6 <= 0) goto L70
        L62:
            if (r8 >= r6) goto L70
            java.lang.Object r7 = r5.get(r8)
            androidx.constraintlayout.widget.b r7 = (androidx.constraintlayout.widget.b) r7
            r7.getClass()
            int r8 = r8 + 1
            goto L62
        L70:
            return
    }

    @Override // android.view.View
    public void onMeasure(int r18, int r19) {
            r17 = this;
            r0 = r17
            r6 = r18
            r7 = r19
            int r1 = r0.f30181M
            if (r1 != r6) goto Lc
            int r1 = r0.f30182Q
        Lc:
            boolean r1 = r0.f30190h
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L29
            int r1 = r0.getChildCount()
            r4 = r3
        L17:
            if (r4 >= r1) goto L29
            android.view.View r5 = r0.getChildAt(r4)
            boolean r5 = r5.isLayoutRequested()
            if (r5 == 0) goto L26
            r0.f30190h = r2
            goto L29
        L26:
            int r4 = r4 + 1
            goto L17
        L29:
            r0.f30181M = r6
            r0.f30182Q = r7
            boolean r1 = r0.f()
            c2.f r8 = r0.f30185c
            r8.f36473A0 = r1
            boolean r1 = r0.f30190h
            if (r1 == 0) goto L21e
            r0.f30190h = r3
            int r1 = r0.getChildCount()
            r4 = r3
        L40:
            if (r4 >= r1) goto L51
            android.view.View r5 = r0.getChildAt(r4)
            boolean r5 = r5.isLayoutRequested()
            if (r5 == 0) goto L4e
            r9 = r2
            goto L52
        L4e:
            int r4 = r4 + 1
            goto L40
        L51:
            r9 = r3
        L52:
            if (r9 == 0) goto L217
            boolean r1 = r0.isInEditMode()
            int r10 = r0.getChildCount()
            r4 = r3
        L5d:
            if (r4 >= r10) goto L70
            android.view.View r5 = r0.getChildAt(r4)
            c2.e r5 = r0.d(r5)
            if (r5 != 0) goto L6a
            goto L6d
        L6a:
            r5.H()
        L6d:
            int r4 = r4 + 1
            goto L5d
        L70:
            r4 = -1
            if (r1 == 0) goto Lf6
            r5 = r3
        L74:
            if (r5 >= r10) goto Lf6
            android.view.View r11 = r0.getChildAt(r5)
            android.content.res.Resources r12 = r0.getResources()     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            int r13 = r11.getId()     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            java.lang.String r12 = r12.getResourceName(r13)     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            int r13 = r11.getId()     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            if (r12 == 0) goto Lb0
            java.util.HashMap<java.lang.String, java.lang.Integer> r14 = r0.f30194y     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            if (r14 != 0) goto L9b
            java.util.HashMap r14 = new java.util.HashMap     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            r14.<init>()     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            r0.f30194y = r14     // Catch: android.content.res.Resources.NotFoundException -> Lf2
        L9b:
            java.lang.String r14 = "/"
            int r14 = r12.indexOf(r14)     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            if (r14 == r4) goto Laa
            int r14 = r14 + 1
            java.lang.String r14 = r12.substring(r14)     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            goto Lab
        Laa:
            r14 = r12
        Lab:
            java.util.HashMap<java.lang.String, java.lang.Integer> r15 = r0.f30194y     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            r15.put(r14, r13)     // Catch: android.content.res.Resources.NotFoundException -> Lf2
        Lb0:
            r13 = 47
            int r13 = r12.indexOf(r13)     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            if (r13 == r4) goto Lbe
            int r13 = r13 + 1
            java.lang.String r12 = r12.substring(r13)     // Catch: android.content.res.Resources.NotFoundException -> Lf2
        Lbe:
            int r11 = r11.getId()     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            if (r11 != 0) goto Lc6
        Lc4:
            r11 = r8
            goto Lf0
        Lc6:
            android.util.SparseArray<android.view.View> r13 = r0.f30183a     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            java.lang.Object r13 = r13.get(r11)     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            android.view.View r13 = (android.view.View) r13     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            if (r13 != 0) goto Le1
            android.view.View r13 = r0.findViewById(r11)     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            if (r13 == 0) goto Le1
            if (r13 == r0) goto Le1
            android.view.ViewParent r11 = r13.getParent()     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            if (r11 != r0) goto Le1
            r0.onViewAdded(r13)     // Catch: android.content.res.Resources.NotFoundException -> Lf2
        Le1:
            if (r13 != r0) goto Le4
            goto Lc4
        Le4:
            if (r13 != 0) goto Le8
            r11 = 0
            goto Lf0
        Le8:
            android.view.ViewGroup$LayoutParams r11 = r13.getLayoutParams()     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            androidx.constraintlayout.widget.ConstraintLayout$b r11 = (androidx.constraintlayout.widget.ConstraintLayout.b) r11     // Catch: android.content.res.Resources.NotFoundException -> Lf2
            c2.e r11 = r11.f30254q0     // Catch: android.content.res.Resources.NotFoundException -> Lf2
        Lf0:
            r11.f36449l0 = r12     // Catch: android.content.res.Resources.NotFoundException -> Lf2
        Lf2:
            int r5 = r5 + 1
            goto L74
        Lf6:
            int r5 = r0.f30193x
            if (r5 == r4) goto L118
            r5 = r3
        Lfb:
            if (r5 >= r10) goto L118
            android.view.View r11 = r0.getChildAt(r5)
            int r12 = r11.getId()
            int r13 = r0.f30193x
            if (r12 != r13) goto L115
            boolean r12 = r11 instanceof androidx.constraintlayout.widget.d
            if (r12 == 0) goto L115
            androidx.constraintlayout.widget.d r11 = (androidx.constraintlayout.widget.d) r11
            androidx.constraintlayout.widget.c r11 = r11.getConstraintSet()
            r0.f30192k = r11
        L115:
            int r5 = r5 + 1
            goto Lfb
        L118:
            androidx.constraintlayout.widget.c r5 = r0.f30192k
            if (r5 == 0) goto L11f
            r5.c(r0)
        L11f:
            java.util.ArrayList<c2.e> r5 = r8.f36557v0
            r5.clear()
            java.util.ArrayList<androidx.constraintlayout.widget.b> r5 = r0.f30184b
            int r11 = r5.size()
            if (r11 <= 0) goto L196
            r12 = r3
        L12d:
            if (r12 >= r11) goto L196
            java.lang.Object r13 = r5.get(r12)
            androidx.constraintlayout.widget.b r13 = (androidx.constraintlayout.widget.b) r13
            boolean r14 = r13.isInEditMode()
            if (r14 == 0) goto L140
            java.lang.String r14 = r13.f30286e
            r13.setIds(r14)
        L140:
            c2.j r14 = r13.f30285d
            if (r14 != 0) goto L145
            goto L190
        L145:
            r14.b()
            r14 = r3
        L149:
            int r15 = r13.f30283b
            if (r14 >= r15) goto L18b
            int[] r15 = r13.f30282a
            r15 = r15[r14]
            android.view.View r16 = r0.c(r15)
            if (r16 != 0) goto L178
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            java.util.HashMap<java.lang.Integer, java.lang.String> r3 = r13.f30289h
            java.lang.Object r15 = r3.get(r15)
            java.lang.String r15 = (java.lang.String) r15
            int r2 = r13.f(r0, r15)
            if (r2 == 0) goto L178
            int[] r4 = r13.f30282a
            r4[r14] = r2
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r3.put(r4, r15)
            android.view.View r16 = r0.c(r2)
        L178:
            r2 = r16
            if (r2 == 0) goto L185
            c2.j r3 = r13.f30285d
            c2.e r2 = r0.d(r2)
            r3.a(r2)
        L185:
            int r14 = r14 + 1
            r2 = 1
            r3 = 0
            r4 = -1
            goto L149
        L18b:
            c2.j r2 = r13.f30285d
            r2.c()
        L190:
            int r12 = r12 + 1
            r2 = 1
            r3 = 0
            r4 = -1
            goto L12d
        L196:
            r2 = 0
        L197:
            if (r2 >= r10) goto L1d6
            android.view.View r3 = r0.getChildAt(r2)
            boolean r4 = r3 instanceof androidx.constraintlayout.widget.e
            if (r4 == 0) goto L1d0
            androidx.constraintlayout.widget.e r3 = (androidx.constraintlayout.widget.e) r3
            int r4 = r3.f30431a
            r5 = -1
            if (r4 != r5) goto L1b3
            boolean r4 = r3.isInEditMode()
            if (r4 != 0) goto L1b3
            int r4 = r3.f30433c
            r3.setVisibility(r4)
        L1b3:
            int r4 = r3.f30431a
            android.view.View r4 = r0.findViewById(r4)
            r3.f30432b = r4
            if (r4 == 0) goto L1d1
            android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r4 = (androidx.constraintlayout.widget.ConstraintLayout.b) r4
            r11 = 1
            r4.f30233f0 = r11
            android.view.View r4 = r3.f30432b
            r12 = 0
            r4.setVisibility(r12)
            r3.setVisibility(r12)
            goto L1d3
        L1d0:
            r5 = -1
        L1d1:
            r11 = 1
            r12 = 0
        L1d3:
            int r2 = r2 + 1
            goto L197
        L1d6:
            r12 = 0
            android.util.SparseArray<c2.e> r5 = r0.f30179H
            r5.clear()
            r5.put(r12, r8)
            int r2 = r0.getId()
            r5.put(r2, r8)
            r2 = r12
        L1e7:
            if (r2 >= r10) goto L1fb
            android.view.View r3 = r0.getChildAt(r2)
            c2.e r4 = r0.d(r3)
            int r3 = r3.getId()
            r5.put(r3, r4)
            int r2 = r2 + 1
            goto L1e7
        L1fb:
            if (r12 >= r10) goto L217
            android.view.View r2 = r0.getChildAt(r12)
            c2.e r3 = r0.d(r2)
            if (r3 != 0) goto L208
            goto L214
        L208:
            android.view.ViewGroup$LayoutParams r4 = r2.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r4 = (androidx.constraintlayout.widget.ConstraintLayout.b) r4
            r8.a(r3)
            r0.b(r1, r2, r3, r4, r5)
        L214:
            int r12 = r12 + 1
            goto L1fb
        L217:
            if (r9 == 0) goto L21e
            d2.b r1 = r8.f36490w0
            r1.c(r8)
        L21e:
            int r1 = r0.f30191j
            r0.l(r8, r1, r6, r7)
            int r3 = r8.v()
            int r4 = r8.p()
            boolean r5 = r8.f36482J0
            boolean r1 = r8.f36483K0
            r2 = r6
            r6 = r1
            r1 = r2
            r2 = r7
            r0.h(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(android.view.View r5) {
            r4 = this;
            super.onViewAdded(r5)
            c2.e r0 = r4.d(r5)
            boolean r1 = r5 instanceof androidx.constraintlayout.widget.Guideline
            r2 = 1
            if (r1 == 0) goto L24
            boolean r0 = r0 instanceof p048c2.h
            if (r0 != 0) goto L24
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = (androidx.constraintlayout.widget.ConstraintLayout.b) r0
            c2.h r1 = new c2.h
            r1.<init>()
            r0.f30254q0 = r1
            r0.f30229d0 = r2
            int r0 = r0.f30217V
            r1.a0(r0)
        L24:
            boolean r0 = r5 instanceof androidx.constraintlayout.widget.b
            if (r0 == 0) goto L41
            r0 = r5
            androidx.constraintlayout.widget.b r0 = (androidx.constraintlayout.widget.b) r0
            r0.k()
            android.view.ViewGroup$LayoutParams r1 = r5.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r1 = (androidx.constraintlayout.widget.ConstraintLayout.b) r1
            r1.f30231e0 = r2
            java.util.ArrayList<androidx.constraintlayout.widget.b> r1 = r4.f30184b
            boolean r3 = r1.contains(r0)
            if (r3 != 0) goto L41
            r1.add(r0)
        L41:
            int r0 = r5.getId()
            android.util.SparseArray<android.view.View> r1 = r4.f30183a
            r1.put(r0, r5)
            r4.f30190h = r2
            return
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(android.view.View r3) {
            r2 = this;
            super.onViewRemoved(r3)
            int r0 = r3.getId()
            android.util.SparseArray<android.view.View> r1 = r2.f30183a
            r1.remove(r0)
            c2.e r0 = r2.d(r3)
            c2.f r1 = r2.f30185c
            java.util.ArrayList<c2.e> r1 = r1.f36557v0
            r1.remove(r0)
            r0.H()
            java.util.ArrayList<androidx.constraintlayout.widget.b> r0 = r2.f30184b
            r0.remove(r3)
            r3 = 1
            r2.f30190h = r3
            return
    }

    public final void p(p048c2.e r2, androidx.constraintlayout.widget.ConstraintLayout.b r3, android.util.SparseArray<p048c2.e> r4, int r5, c2.d.a r6) {
            r1 = this;
            android.util.SparseArray<android.view.View> r1 = r1.f30183a
            java.lang.Object r1 = r1.get(r5)
            android.view.View r1 = (android.view.View) r1
            java.lang.Object r4 = r4.get(r5)
            c2.e r4 = (p048c2.e) r4
            if (r4 == 0) goto L50
            if (r1 == 0) goto L50
            android.view.ViewGroup$LayoutParams r5 = r1.getLayoutParams()
            boolean r5 = r5 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r5 == 0) goto L50
            r5 = 1
            r3.f30227c0 = r5
            c2.d$a r0 = c2.d.a.BASELINE
            if (r6 != r0) goto L2d
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r1 = (androidx.constraintlayout.widget.ConstraintLayout.b) r1
            r1.f30227c0 = r5
            c2.e r1 = r1.f30254q0
            r1.f36406F = r5
        L2d:
            c2.d r1 = r2.n(r0)
            c2.d r4 = r4.n(r6)
            int r6 = r3.f30199D
            int r3 = r3.f30198C
            r1.b(r4, r6, r3, r5)
            r2.f36406F = r5
            c2.d$a r1 = c2.d.a.TOP
            c2.d r1 = r2.n(r1)
            r1.j()
            c2.d$a r1 = c2.d.a.BOTTOM
            c2.d r1 = r2.n(r1)
            r1.j()
        L50:
            return
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
            r1 = this;
            r0 = 1
            r1.f30190h = r0
            super.requestLayout()
            return
    }

    public void setConstraintSet(androidx.constraintlayout.widget.c r1) {
            r0 = this;
            r0.f30192k = r1
            return
    }

    @Override // android.view.View
    public void setId(int r3) {
            r2 = this;
            int r0 = r2.getId()
            android.util.SparseArray<android.view.View> r1 = r2.f30183a
            r1.remove(r0)
            super.setId(r3)
            int r3 = r2.getId()
            r1.put(r3, r2)
            return
    }

    public void setMaxHeight(int r2) {
            r1 = this;
            int r0 = r1.f30189g
            if (r2 != r0) goto L5
            return
        L5:
            r1.f30189g = r2
            r1.requestLayout()
            return
    }

    public void setMaxWidth(int r2) {
            r1 = this;
            int r0 = r1.f30188f
            if (r2 != r0) goto L5
            return
        L5:
            r1.f30188f = r2
            r1.requestLayout()
            return
    }

    public void setMinHeight(int r2) {
            r1 = this;
            int r0 = r1.f30187e
            if (r2 != r0) goto L5
            return
        L5:
            r1.f30187e = r2
            r1.requestLayout()
            return
    }

    public void setMinWidth(int r2) {
            r1 = this;
            int r0 = r1.f30186d
            if (r2 != r0) goto L5
            return
        L5:
            r1.f30186d = r2
            r1.requestLayout()
            return
    }

    public void setOnConstraintsChanged(p134g2.b r1) {
            r0 = this;
            g2.a r0 = r0.l
            if (r0 == 0) goto L7
            r0.getClass()
        L7:
            return
    }

    public void setOptimizationLevel(int r1) {
            r0 = this;
            r0.f30191j = r1
            c2.f r0 = r0.f30185c
            r0.f36481I0 = r1
            r1 = 512(0x200, float:7.17E-43)
            boolean r0 = r0.f0(r1)
            V1.d.f23333q = r0
            return
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
            r0 = this;
            r0 = 0
            return r0
    }
}
