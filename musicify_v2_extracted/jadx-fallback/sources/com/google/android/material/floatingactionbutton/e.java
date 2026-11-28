package com.google.android.material.floatingactionbutton;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final p293o3.a f54812C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int f54813D = 0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int f54814E = 0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final int f54815F = 0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final int f54816G = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final int[] f54817H = null;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final int[] f54818I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final int[] f54819J = null;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final int[] f54820K = null;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final int[] f54821L = null;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final int[] f54822M = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final android.graphics.Matrix f54823A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public p344qf.e f54824B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bf.j f54825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bf.g f54826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.graphics.drawable.Drawable f54827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p344qf.b f54828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.graphics.drawable.LayerDrawable f54829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f54830f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f54831g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f54832h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f54833i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f54834j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f54835k;
    public android.animation.Animator l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Xe.h f54836m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Xe.h f54837n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f54838o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f54839p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f54840q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f54841r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public java.util.ArrayList<android.animation.Animator.AnimatorListener> f54842s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public java.util.ArrayList<android.animation.Animator.AnimatorListener> f54843t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public java.util.ArrayList<com.google.android.material.floatingactionbutton.e.f> f54844u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final com.google.android.material.floatingactionbutton.FloatingActionButton f54845v;
    public final com.google.android.material.floatingactionbutton.FloatingActionButton.b w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final android.graphics.Rect f54846x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final android.graphics.RectF f54847y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final android.graphics.RectF f54848z;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Xe.g {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.floatingactionbutton.e f54849d;

        public a(com.google.android.material.floatingactionbutton.e r1) {
                r0 = this;
                r0.f54849d = r1
                r0.<init>()
                return
        }

        @Override // android.animation.TypeEvaluator
        public final android.graphics.Matrix evaluate(float r4, android.graphics.Matrix r5, android.graphics.Matrix r6) {
                r3 = this;
                android.graphics.Matrix r5 = (android.graphics.Matrix) r5
                android.graphics.Matrix r6 = (android.graphics.Matrix) r6
                com.google.android.material.floatingactionbutton.e r0 = r3.f54849d
                r0.f54839p = r4
                float[] r0 = r3.f26364a
                r5.getValues(r0)
                float[] r5 = r3.f26365b
                r6.getValues(r5)
                r6 = 0
            L13:
                r1 = 9
                if (r6 >= r1) goto L24
                r1 = r5[r6]
                r2 = r0[r6]
                float r1 = I6.P.a(r1, r2, r4, r2)
                r5[r6] = r1
                int r6 = r6 + 1
                goto L13
            L24:
                android.graphics.Matrix r3 = r3.f26366c
                r3.setValues(r5)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.animation.ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f54850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f54851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f54852c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f54853d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ float f54854e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f54855f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ float f54856g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ android.graphics.Matrix f54857h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.floatingactionbutton.e f54858j;

        public b(com.google.android.material.floatingactionbutton.e r1, float r2, float r3, float r4, float r5, float r6, float r7, float r8, android.graphics.Matrix r9) {
                r0 = this;
                r0.<init>()
                r0.f54858j = r1
                r0.f54850a = r2
                r0.f54851b = r3
                r0.f54852c = r4
                r0.f54853d = r5
                r0.f54854e = r6
                r0.f54855f = r7
                r0.f54856g = r8
                r0.f54857h = r9
                return
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(android.animation.ValueAnimator r7) {
                r6 = this;
                java.lang.Object r7 = r7.getAnimatedValue()
                java.lang.Float r7 = (java.lang.Float) r7
                float r7 = r7.floatValue()
                com.google.android.material.floatingactionbutton.e r0 = r6.f54858j
                com.google.android.material.floatingactionbutton.FloatingActionButton r1 = r0.f54845v
                r2 = 0
                r3 = 1045220557(0x3e4ccccd, float:0.2)
                float r4 = r6.f54850a
                float r5 = r6.f54851b
                float r2 = Xe.b.b(r4, r5, r2, r3, r7)
                r1.setAlpha(r2)
                com.google.android.material.floatingactionbutton.FloatingActionButton r1 = r0.f54845v
                float r2 = r6.f54852c
                float r3 = r6.f54853d
                float r2 = Xe.b.a(r2, r3, r7)
                r1.setScaleX(r2)
                com.google.android.material.floatingactionbutton.FloatingActionButton r1 = r0.f54845v
                float r2 = r6.f54854e
                float r2 = Xe.b.a(r2, r3, r7)
                r1.setScaleY(r2)
                float r1 = r6.f54855f
                float r2 = r6.f54856g
                float r3 = Xe.b.a(r1, r2, r7)
                r0.f54839p = r3
                float r7 = Xe.b.a(r1, r2, r7)
                android.graphics.Matrix r6 = r6.f54857h
                r0.a(r7, r6)
                com.google.android.material.floatingactionbutton.FloatingActionButton r7 = r0.f54845v
                r7.setImageMatrix(r6)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends com.google.android.material.floatingactionbutton.e.h {
        @Override // com.google.android.material.floatingactionbutton.e.h
        public final float a() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends com.google.android.material.floatingactionbutton.e.h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p344qf.f f54859e;

        public d(p344qf.f r1) {
                r0 = this;
                r0.f54859e = r1
                r0.<init>(r1)
                return
        }

        @Override // com.google.android.material.floatingactionbutton.e.h
        public final float a() {
                r1 = this;
                qf.f r1 = r1.f54859e
                float r0 = r1.f54832h
                float r1 = r1.f54833i
                float r0 = r0 + r1
                return r0
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0636e extends com.google.android.material.floatingactionbutton.e.h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p344qf.f f54860e;

        public C0636e(p344qf.f r1) {
                r0 = this;
                r0.f54860e = r1
                r0.<init>(r1)
                return
        }

        @Override // com.google.android.material.floatingactionbutton.e.h
        public final float a() {
                r1 = this;
                qf.f r1 = r1.f54860e
                float r0 = r1.f54832h
                float r1 = r1.f54834j
                float r0 = r0 + r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g extends com.google.android.material.floatingactionbutton.e.h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p344qf.f f54861e;

        public g(p344qf.f r1) {
                r0 = this;
                r0.f54861e = r1
                r0.<init>(r1)
                return
        }

        @Override // com.google.android.material.floatingactionbutton.e.h
        public final float a() {
                r0 = this;
                qf.f r0 = r0.f54861e
                float r0 = r0.f54832h
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public abstract class h extends android.animation.AnimatorListenerAdapter implements android.animation.ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f54862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f54863b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f54864c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p344qf.f f54865d;

        public h(p344qf.f r1) {
                r0 = this;
                r0.f54865d = r1
                r0.<init>()
                return
        }

        public abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r2) {
                r1 = this;
                float r2 = r1.f54864c
                int r2 = (int) r2
                float r2 = (float) r2
                qf.f r0 = r1.f54865d
                Bf.g r0 = r0.f54826b
                if (r0 == 0) goto Ld
                r0.l(r2)
            Ld:
                r2 = 0
                r1.f54862a = r2
                return
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(android.animation.ValueAnimator r3) {
                r2 = this;
                boolean r0 = r2.f54862a
                qf.f r1 = r2.f54865d
                if (r0 != 0) goto L1b
                Bf.g r0 = r1.f54826b
                if (r0 != 0) goto Lc
                r0 = 0
                goto L10
            Lc:
                Bf.g$b r0 = r0.f1316a
                float r0 = r0.f1340m
            L10:
                r2.f54863b = r0
                float r0 = r2.a()
                r2.f54864c = r0
                r0 = 1
                r2.f54862a = r0
            L1b:
                float r0 = r2.f54863b
                float r2 = r2.f54864c
                float r2 = r2 - r0
                float r3 = r3.getAnimatedFraction()
                float r3 = r3 * r2
                float r3 = r3 + r0
                int r2 = (int) r3
                float r2 = (float) r2
                Bf.g r3 = r1.f54826b
                if (r3 == 0) goto L2f
                r3.l(r2)
            L2f:
                return
        }
    }

    static {
            o3.a r0 = Xe.b.f26357c
            com.google.android.material.floatingactionbutton.e.f54812C = r0
            r0 = 2130969604(0x7f040404, float:1.7547895E38)
            com.google.android.material.floatingactionbutton.e.f54813D = r0
            r0 = 2130969620(0x7f040414, float:1.7547927E38)
            com.google.android.material.floatingactionbutton.e.f54814E = r0
            r0 = 2130969607(0x7f040407, float:1.75479E38)
            com.google.android.material.floatingactionbutton.e.f54815F = r0
            r0 = 2130969618(0x7f040412, float:1.7547923E38)
            com.google.android.material.floatingactionbutton.e.f54816G = r0
            r0 = 16842919(0x10100a7, float:2.3694026E-38)
            r1 = 16842910(0x101009e, float:2.3694E-38)
            int[] r0 = new int[]{r0, r1}
            com.google.android.material.floatingactionbutton.e.f54817H = r0
            r0 = 16843623(0x1010367, float:2.3696E-38)
            r2 = 16842908(0x101009c, float:2.3693995E-38)
            int[] r3 = new int[]{r0, r2, r1}
            com.google.android.material.floatingactionbutton.e.f54818I = r3
            int[] r2 = new int[]{r2, r1}
            com.google.android.material.floatingactionbutton.e.f54819J = r2
            int[] r0 = new int[]{r0, r1}
            com.google.android.material.floatingactionbutton.e.f54820K = r0
            int[] r0 = new int[]{r1}
            com.google.android.material.floatingactionbutton.e.f54821L = r0
            r0 = 0
            int[] r0 = new int[r0]
            com.google.android.material.floatingactionbutton.e.f54822M = r0
            return
    }

    public e(com.google.android.material.floatingactionbutton.FloatingActionButton r4, com.google.android.material.floatingactionbutton.FloatingActionButton.b r5) {
            r3 = this;
            r3.<init>()
            r0 = 1
            r3.f54831g = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            r3.f54839p = r0
            r0 = 0
            r3.f54841r = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r3.f54846x = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r3.f54847y = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r3.f54848z = r0
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r3.f54823A = r0
            r3.f54845v = r4
            r3.w = r5
            rf.s r5 = new rf.s
            r5.<init>()
            com.google.android.material.floatingactionbutton.e$e r0 = new com.google.android.material.floatingactionbutton.e$e
            r1 = r3
            qf.f r1 = (p344qf.f) r1
            r0.<init>(r1)
            android.animation.ValueAnimator r0 = d(r0)
            int[] r2 = com.google.android.material.floatingactionbutton.e.f54817H
            r5.a(r2, r0)
            com.google.android.material.floatingactionbutton.e$d r0 = new com.google.android.material.floatingactionbutton.e$d
            r0.<init>(r1)
            android.animation.ValueAnimator r0 = d(r0)
            int[] r2 = com.google.android.material.floatingactionbutton.e.f54818I
            r5.a(r2, r0)
            com.google.android.material.floatingactionbutton.e$d r0 = new com.google.android.material.floatingactionbutton.e$d
            r0.<init>(r1)
            android.animation.ValueAnimator r0 = d(r0)
            int[] r2 = com.google.android.material.floatingactionbutton.e.f54819J
            r5.a(r2, r0)
            com.google.android.material.floatingactionbutton.e$d r0 = new com.google.android.material.floatingactionbutton.e$d
            r0.<init>(r1)
            android.animation.ValueAnimator r0 = d(r0)
            int[] r2 = com.google.android.material.floatingactionbutton.e.f54820K
            r5.a(r2, r0)
            com.google.android.material.floatingactionbutton.e$g r0 = new com.google.android.material.floatingactionbutton.e$g
            r0.<init>(r1)
            android.animation.ValueAnimator r0 = d(r0)
            int[] r2 = com.google.android.material.floatingactionbutton.e.f54821L
            r5.a(r2, r0)
            com.google.android.material.floatingactionbutton.e$c r0 = new com.google.android.material.floatingactionbutton.e$c
            r0.<init>(r1)
            android.animation.ValueAnimator r0 = d(r0)
            int[] r1 = com.google.android.material.floatingactionbutton.e.f54822M
            r5.a(r1, r0)
            float r4 = r4.getRotation()
            r3.f54838o = r4
            return
    }

    public static android.animation.ValueAnimator d(com.google.android.material.floatingactionbutton.e.h r3) {
            android.animation.ValueAnimator r0 = new android.animation.ValueAnimator
            r0.<init>()
            o3.a r1 = com.google.android.material.floatingactionbutton.e.f54812C
            r0.setInterpolator(r1)
            r1 = 100
            r0.setDuration(r1)
            r0.addListener(r3)
            r0.addUpdateListener(r3)
            r3 = 2
            float[] r3 = new float[r3]
            r3 = {x0020: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            r0.setFloatValues(r3)
            return r0
    }

    public final void a(float r6, android.graphics.Matrix r7) {
            r5 = this;
            r7.reset()
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = r5.f54845v
            android.graphics.drawable.Drawable r0 = r0.getDrawable()
            if (r0 == 0) goto L35
            int r1 = r5.f54840q
            if (r1 == 0) goto L35
            android.graphics.RectF r1 = r5.f54847y
            android.graphics.RectF r2 = r5.f54848z
            int r3 = r0.getIntrinsicWidth()
            float r3 = (float) r3
            int r0 = r0.getIntrinsicHeight()
            float r0 = (float) r0
            r4 = 0
            r1.set(r4, r4, r3, r0)
            int r0 = r5.f54840q
            float r0 = (float) r0
            r2.set(r4, r4, r0, r0)
            android.graphics.Matrix$ScaleToFit r0 = android.graphics.Matrix.ScaleToFit.CENTER
            r7.setRectToRect(r1, r2, r0)
            int r5 = r5.f54840q
            float r5 = (float) r5
            r0 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r0
            r7.postScale(r6, r6, r5, r5)
        L35:
            return
    }

    public final android.animation.AnimatorSet b(Xe.h r7, float r8, float r9, float r10) {
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.util.Property r1 = android.view.View.ALPHA
            r2 = 1
            float[] r3 = new float[r2]
            r4 = 0
            r3[r4] = r8
            com.google.android.material.floatingactionbutton.FloatingActionButton r8 = r6.f54845v
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r8, r1, r3)
            java.lang.String r3 = "opacity"
            Xe.i r3 = r7.f(r3)
            r3.a(r1)
            r0.add(r1)
            android.util.Property r1 = android.view.View.SCALE_X
            float[] r3 = new float[r2]
            r3[r4] = r9
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r8, r1, r3)
            java.lang.String r3 = "scale"
            Xe.i r5 = r7.f(r3)
            r5.a(r1)
            r0.add(r1)
            android.util.Property r1 = android.view.View.SCALE_Y
            float[] r2 = new float[r2]
            r2[r4] = r9
            android.animation.ObjectAnimator r9 = android.animation.ObjectAnimator.ofFloat(r8, r1, r2)
            Xe.i r1 = r7.f(r3)
            r1.a(r9)
            r0.add(r9)
            android.graphics.Matrix r9 = r6.f54823A
            r6.a(r10, r9)
            Xe.f r10 = new Xe.f
            r10.<init>()
            com.google.android.material.floatingactionbutton.e$a r1 = new com.google.android.material.floatingactionbutton.e$a
            r1.<init>(r6)
            android.graphics.Matrix r6 = new android.graphics.Matrix
            r6.<init>(r9)
            android.graphics.Matrix[] r6 = new android.graphics.Matrix[]{r6}
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofObject(r8, r10, r1, r6)
            java.lang.String r8 = "iconScale"
            Xe.i r7 = r7.f(r8)
            r7.a(r6)
            r0.add(r6)
            android.animation.AnimatorSet r6 = new android.animation.AnimatorSet
            r6.<init>()
            N5.b0.i(r6, r0)
            return r6
    }

    public final android.animation.AnimatorSet c(float r15, float r16, float r17, int r18, int r19) {
            r14 = this;
            android.animation.AnimatorSet r0 = new android.animation.AnimatorSet
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 2
            float[] r2 = new float[r2]
            r2 = {x006c: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r2 = android.animation.ValueAnimator.ofFloat(r2)
            com.google.android.material.floatingactionbutton.FloatingActionButton r3 = r14.f54845v
            float r6 = r3.getAlpha()
            float r8 = r3.getScaleX()
            float r10 = r3.getScaleY()
            float r11 = r14.f54839p
            android.graphics.Matrix r13 = new android.graphics.Matrix
            android.graphics.Matrix r4 = r14.f54823A
            r13.<init>(r4)
            com.google.android.material.floatingactionbutton.e$b r4 = new com.google.android.material.floatingactionbutton.e$b
            r5 = r14
            r7 = r15
            r9 = r16
            r12 = r17
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r2.addUpdateListener(r4)
            r1.add(r2)
            N5.b0.i(r0, r1)
            android.content.Context r14 = r3.getContext()
            android.content.Context r15 = r3.getContext()
            android.content.res.Resources r15 = r15.getResources()
            r1 = 2131427401(0x7f0b0049, float:1.8476417E38)
            int r15 = r15.getInteger(r1)
            r1 = r18
            int r14 = p404tf.k.c(r14, r1, r15)
            long r14 = (long) r14
            r0.setDuration(r14)
            android.content.Context r14 = r3.getContext()
            o3.b r15 = Xe.b.f26356b
            r1 = r19
            android.animation.TimeInterpolator r14 = p404tf.k.d(r14, r1, r15)
            r0.setInterpolator(r14)
            return r0
    }

    public float e() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public void f(android.graphics.Rect r5) {
            r4 = this;
            boolean r0 = r4.f54830f
            r1 = 0
            if (r0 == 0) goto L14
            int r0 = r4.f54835k
            com.google.android.material.floatingactionbutton.FloatingActionButton r2 = r4.f54845v
            int r2 = r2.getSizeDimension()
            int r0 = r0 - r2
            int r0 = r0 / 2
            int r1 = java.lang.Math.max(r0, r1)
        L14:
            boolean r0 = r4.f54831g
            if (r0 == 0) goto L20
            float r0 = r4.e()
            float r4 = r4.f54834j
            float r0 = r0 + r4
            goto L21
        L20:
            r0 = 0
        L21:
            double r2 = (double) r0
            double r2 = java.lang.Math.ceil(r2)
            int r4 = (int) r2
            int r4 = java.lang.Math.max(r1, r4)
            r2 = 1069547520(0x3fc00000, float:1.5)
            float r0 = r0 * r2
            double r2 = (double) r0
            double r2 = java.lang.Math.ceil(r2)
            int r0 = (int) r2
            int r0 = java.lang.Math.max(r1, r0)
            r5.set(r4, r0, r4, r0)
            return
    }

    public void g(android.content.res.ColorStateList r1, android.graphics.PorterDuff.Mode r2, android.content.res.ColorStateList r3, int r4) {
            r0 = this;
            r0 = 0
            throw r0
    }

    public void h() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public void i() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public void j(int[] r1) {
            r0 = this;
            r0 = 0
            throw r0
    }

    public void k(float r1, float r2, float r3) {
            r0 = this;
            r0 = 0
            throw r0
    }

    public final void l() {
            r1 = this;
            java.util.ArrayList<com.google.android.material.floatingactionbutton.e$f> r1 = r1.f54844u
            if (r1 == 0) goto L18
            java.util.Iterator r1 = r1.iterator()
        L8:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L18
            java.lang.Object r0 = r1.next()
            com.google.android.material.floatingactionbutton.e$f r0 = (com.google.android.material.floatingactionbutton.e.f) r0
            r0.a()
            goto L8
        L18:
            return
    }

    public void m(android.content.res.ColorStateList r1) {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f54827c
            if (r0 == 0) goto Lb
            android.content.res.ColorStateList r1 = p500yf.a.c(r1)
            r0.setTintList(r1)
        Lb:
            return
    }

    public final void n(Bf.j r3) {
            r2 = this;
            r2.f54825a = r3
            Bf.g r0 = r2.f54826b
            if (r0 == 0) goto L9
            r0.setShapeAppearanceModel(r3)
        L9:
            android.graphics.drawable.Drawable r0 = r2.f54827c
            boolean r1 = r0 instanceof Bf.n
            if (r1 == 0) goto L14
            Bf.n r0 = (Bf.n) r0
            r0.setShapeAppearanceModel(r3)
        L14:
            qf.b r2 = r2.f54828d
            if (r2 == 0) goto L1d
            r2.f74315o = r3
            r2.invalidateSelf()
        L1d:
            return
    }

    public boolean o() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public void p() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public final void q() {
            r9 = this;
            android.graphics.Rect r0 = r9.f54846x
            r9.f(r0)
            android.graphics.drawable.LayerDrawable r1 = r9.f54829e
            java.lang.String r2 = "Didn't initialize content background"
            p133g1.c.f(r1, r2)
            boolean r1 = r9.o()
            com.google.android.material.floatingactionbutton.FloatingActionButton$b r2 = r9.w
            if (r1 == 0) goto L29
            android.graphics.drawable.InsetDrawable r3 = new android.graphics.drawable.InsetDrawable
            android.graphics.drawable.LayerDrawable r4 = r9.f54829e
            int r5 = r0.left
            int r6 = r0.top
            int r7 = r0.right
            int r8 = r0.bottom
            r3.<init>(r4, r5, r6, r7, r8)
            com.google.android.material.floatingactionbutton.FloatingActionButton r9 = r2.f54801a
            com.google.android.material.floatingactionbutton.FloatingActionButton.c(r9, r3)
            goto L36
        L29:
            android.graphics.drawable.LayerDrawable r9 = r9.f54829e
            if (r9 == 0) goto L33
            com.google.android.material.floatingactionbutton.FloatingActionButton r1 = r2.f54801a
            com.google.android.material.floatingactionbutton.FloatingActionButton.c(r1, r9)
            goto L36
        L33:
            r2.getClass()
        L36:
            int r9 = r0.left
            int r1 = r0.top
            int r3 = r0.right
            int r0 = r0.bottom
            com.google.android.material.floatingactionbutton.FloatingActionButton r2 = r2.f54801a
            android.graphics.Rect r4 = r2.f54797x
            r4.set(r9, r1, r3, r0)
            int r4 = r2.f54795j
            int r9 = r9 + r4
            int r1 = r1 + r4
            int r3 = r3 + r4
            int r0 = r0 + r4
            r2.setPadding(r9, r1, r3, r0)
            return
    }
}
