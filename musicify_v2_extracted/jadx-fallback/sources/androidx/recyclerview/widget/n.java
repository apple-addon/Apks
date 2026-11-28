package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends androidx.recyclerview.widget.RecyclerView.m implements androidx.recyclerview.widget.RecyclerView.r {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f33482C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int[] f33483D = null;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f33484A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final androidx.recyclerview.widget.n.a f33485B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.graphics.drawable.StateListDrawable f33488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f33489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f33490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f33491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.graphics.drawable.StateListDrawable f33492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f33493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f33494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f33495j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f33496k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f33497m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f33498n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f33499o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f33500p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f33501q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f33502r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final androidx.recyclerview.widget.RecyclerView f33503s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f33504t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f33505u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f33506v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f33507x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int[] f33508y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final android.animation.ValueAnimator f33509z;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.n f33510a;

        public a(androidx.recyclerview.widget.n r1) {
                r0 = this;
                r0.<init>()
                r0.f33510a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r4 = this;
                r0 = 2
                r1 = 1
                androidx.recyclerview.widget.n r4 = r4.f33510a
                int r2 = r4.f33484A
                android.animation.ValueAnimator r3 = r4.f33509z
                if (r2 == r1) goto Ld
                if (r2 == r0) goto L10
                return
            Ld:
                r3.cancel()
            L10:
                r2 = 3
                r4.f33484A = r2
                java.lang.Object r4 = r3.getAnimatedValue()
                java.lang.Float r4 = (java.lang.Float) r4
                float r4 = r4.floatValue()
                float[] r0 = new float[r0]
                r2 = 0
                r0[r2] = r4
                r4 = 0
                r0[r1] = r4
                r3.setFloatValues(r0)
                r4 = 500(0x1f4, float:7.0E-43)
                long r0 = (long) r4
                r3.setDuration(r0)
                r3.start()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends androidx.recyclerview.widget.RecyclerView.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.n f33511a;

        public b(androidx.recyclerview.widget.n r1) {
                r0 = this;
                r0.f33511a = r1
                r0.<init>()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void c(androidx.recyclerview.widget.RecyclerView r8, int r9, int r10) {
                r7 = this;
                int r9 = r8.computeHorizontalScrollOffset()
                int r8 = r8.computeVerticalScrollOffset()
                androidx.recyclerview.widget.n r7 = r7.f33511a
                androidx.recyclerview.widget.RecyclerView r10 = r7.f33503s
                int r10 = r10.computeVerticalScrollRange()
                int r0 = r7.f33502r
                int r1 = r10 - r0
                int r2 = r7.f33486a
                r3 = 0
                r4 = 1
                if (r1 <= 0) goto L1e
                if (r0 < r2) goto L1e
                r1 = r4
                goto L1f
            L1e:
                r1 = r3
            L1f:
                r7.f33504t = r1
                androidx.recyclerview.widget.RecyclerView r1 = r7.f33503s
                int r1 = r1.computeHorizontalScrollRange()
                int r5 = r7.f33501q
                int r6 = r1 - r5
                if (r6 <= 0) goto L31
                if (r5 < r2) goto L31
                r2 = r4
                goto L32
            L31:
                r2 = r3
            L32:
                r7.f33505u = r2
                boolean r6 = r7.f33504t
                if (r6 != 0) goto L42
                if (r2 != 0) goto L42
                int r8 = r7.f33506v
                if (r8 == 0) goto L79
                r7.l(r3)
                return
            L42:
                r2 = 1073741824(0x40000000, float:2.0)
                if (r6 == 0) goto L5a
                float r8 = (float) r8
                float r3 = (float) r0
                float r6 = r3 / r2
                float r6 = r6 + r8
                float r6 = r6 * r3
                float r8 = (float) r10
                float r6 = r6 / r8
                int r8 = (int) r6
                r7.l = r8
                int r8 = r0 * r0
                int r8 = r8 / r10
                int r8 = java.lang.Math.min(r0, r8)
                r7.f33496k = r8
            L5a:
                boolean r8 = r7.f33505u
                if (r8 == 0) goto L72
                float r8 = (float) r9
                float r9 = (float) r5
                float r10 = r9 / r2
                float r10 = r10 + r8
                float r10 = r10 * r9
                float r8 = (float) r1
                float r10 = r10 / r8
                int r8 = (int) r10
                r7.f33499o = r8
                int r8 = r5 * r5
                int r8 = r8 / r1
                int r8 = java.lang.Math.min(r5, r8)
                r7.f33498n = r8
            L72:
                int r8 = r7.f33506v
                if (r8 == 0) goto L7a
                if (r8 != r4) goto L79
                goto L7a
            L79:
                return
            L7a:
                r7.l(r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.n f33513b;

        public c(androidx.recyclerview.widget.n r1) {
                r0 = this;
                r0.f33513b = r1
                r0.<init>()
                r1 = 0
                r0.f33512a = r1
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                r1 = 1
                r0.f33512a = r1
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r3) {
                r2 = this;
                boolean r3 = r2.f33512a
                r0 = 0
                if (r3 == 0) goto L8
                r2.f33512a = r0
                return
            L8:
                androidx.recyclerview.widget.n r2 = r2.f33513b
                android.animation.ValueAnimator r3 = r2.f33509z
                java.lang.Object r3 = r3.getAnimatedValue()
                java.lang.Float r3 = (java.lang.Float) r3
                float r3 = r3.floatValue()
                r1 = 0
                int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r3 != 0) goto L21
                r2.f33484A = r0
                r2.l(r0)
                return
            L21:
                r3 = 2
                r2.f33484A = r3
                androidx.recyclerview.widget.RecyclerView r2 = r2.f33503s
                r2.invalidate()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements android.animation.ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.n f33514a;

        public d(androidx.recyclerview.widget.n r1) {
                r0 = this;
                r0.<init>()
                r0.f33514a = r1
                return
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(android.animation.ValueAnimator r2) {
                r1 = this;
                java.lang.Object r2 = r2.getAnimatedValue()
                java.lang.Float r2 = (java.lang.Float) r2
                float r2 = r2.floatValue()
                r0 = 1132396544(0x437f0000, float:255.0)
                float r2 = r2 * r0
                int r2 = (int) r2
                androidx.recyclerview.widget.n r1 = r1.f33514a
                android.graphics.drawable.StateListDrawable r0 = r1.f33488c
                r0.setAlpha(r2)
                android.graphics.drawable.Drawable r0 = r1.f33489d
                r0.setAlpha(r2)
                androidx.recyclerview.widget.RecyclerView r1 = r1.f33503s
                r1.invalidate()
                return
        }
    }

    static {
            r0 = 16842919(0x10100a7, float:2.3694026E-38)
            int[] r0 = new int[]{r0}
            androidx.recyclerview.widget.n.f33482C = r0
            r0 = 0
            int[] r0 = new int[r0]
            androidx.recyclerview.widget.n.f33483D = r0
            return
    }

    public n(androidx.recyclerview.widget.RecyclerView r5, android.graphics.drawable.StateListDrawable r6, android.graphics.drawable.Drawable r7, android.graphics.drawable.StateListDrawable r8, android.graphics.drawable.Drawable r9, int r10, int r11, int r12) {
            r4 = this;
            r4.<init>()
            r0 = 0
            r4.f33501q = r0
            r4.f33502r = r0
            r4.f33504t = r0
            r4.f33505u = r0
            r4.f33506v = r0
            r4.w = r0
            r1 = 2
            int[] r2 = new int[r1]
            r4.f33507x = r2
            int[] r2 = new int[r1]
            r4.f33508y = r2
            float[] r1 = new float[r1]
            r1 = {x00a8: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r1 = android.animation.ValueAnimator.ofFloat(r1)
            r4.f33509z = r1
            r4.f33484A = r0
            androidx.recyclerview.widget.n$a r0 = new androidx.recyclerview.widget.n$a
            r0.<init>(r4)
            r4.f33485B = r0
            androidx.recyclerview.widget.n$b r2 = new androidx.recyclerview.widget.n$b
            r2.<init>(r4)
            r4.f33488c = r6
            r4.f33489d = r7
            r4.f33492g = r8
            r4.f33493h = r9
            int r3 = r6.getIntrinsicWidth()
            int r3 = java.lang.Math.max(r10, r3)
            r4.f33490e = r3
            int r3 = r7.getIntrinsicWidth()
            int r3 = java.lang.Math.max(r10, r3)
            r4.f33491f = r3
            int r8 = r8.getIntrinsicWidth()
            int r8 = java.lang.Math.max(r10, r8)
            r4.f33494i = r8
            int r8 = r9.getIntrinsicWidth()
            int r8 = java.lang.Math.max(r10, r8)
            r4.f33495j = r8
            r4.f33486a = r11
            r4.f33487b = r12
            r8 = 255(0xff, float:3.57E-43)
            r6.setAlpha(r8)
            r7.setAlpha(r8)
            androidx.recyclerview.widget.n$c r6 = new androidx.recyclerview.widget.n$c
            r6.<init>(r4)
            r1.addListener(r6)
            androidx.recyclerview.widget.n$d r6 = new androidx.recyclerview.widget.n$d
            r6.<init>(r4)
            r1.addUpdateListener(r6)
            androidx.recyclerview.widget.RecyclerView r6 = r4.f33503s
            if (r6 != r5) goto L83
            return
        L83:
            if (r6 == 0) goto L97
            r6.i0(r4)
            androidx.recyclerview.widget.RecyclerView r6 = r4.f33503s
            r6.k0(r4)
            androidx.recyclerview.widget.RecyclerView r6 = r4.f33503s
            r6.l0(r2)
            androidx.recyclerview.widget.RecyclerView r6 = r4.f33503s
            r6.removeCallbacks(r0)
        L97:
            r4.f33503s = r5
            r5.g(r4)
            androidx.recyclerview.widget.RecyclerView r5 = r4.f33503s
            r5.i(r4)
            androidx.recyclerview.widget.RecyclerView r4 = r4.f33503s
            r4.j(r2)
            return
    }

    public static int k(float r2, float r3, int[] r4, int r5, int r6, int r7) {
            r0 = 1
            r0 = r4[r0]
            r1 = 0
            r4 = r4[r1]
            int r0 = r0 - r4
            if (r0 != 0) goto La
            goto L17
        La:
            float r3 = r3 - r2
            float r2 = (float) r0
            float r3 = r3 / r2
            int r5 = r5 - r7
            float r2 = (float) r5
            float r3 = r3 * r2
            int r2 = (int) r3
            int r6 = r6 + r2
            if (r6 >= r5) goto L17
            if (r6 < 0) goto L17
            return r2
        L17:
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final void a(androidx.recyclerview.widget.RecyclerView r12, android.view.MotionEvent r13) {
            r11 = this;
            int r12 = r11.f33506v
            if (r12 != 0) goto L6
            goto Lf8
        L6:
            int r12 = r13.getAction()
            r0 = 2
            r1 = 1
            if (r12 != 0) goto L47
            float r12 = r13.getX()
            float r2 = r13.getY()
            boolean r12 = r11.j(r12, r2)
            float r2 = r13.getX()
            float r3 = r13.getY()
            boolean r2 = r11.i(r2, r3)
            if (r12 != 0) goto L2a
            if (r2 == 0) goto Lf8
        L2a:
            if (r2 == 0) goto L37
            r11.w = r1
            float r12 = r13.getX()
            int r12 = (int) r12
            float r12 = (float) r12
            r11.f33500p = r12
            goto L43
        L37:
            if (r12 == 0) goto L43
            r11.w = r0
            float r12 = r13.getY()
            int r12 = (int) r12
            float r12 = (float) r12
            r11.f33497m = r12
        L43:
            r11.l(r0)
            return
        L47:
            int r12 = r13.getAction()
            r2 = 0
            if (r12 != r1) goto L5d
            int r12 = r11.f33506v
            if (r12 != r0) goto L5d
            r12 = 0
            r11.f33497m = r12
            r11.f33500p = r12
            r11.l(r1)
            r11.w = r2
            return
        L5d:
            int r12 = r13.getAction()
            if (r12 != r0) goto Lf8
            int r12 = r11.f33506v
            if (r12 != r0) goto Lf8
            r11.m()
            int r12 = r11.w
            r3 = 1073741824(0x40000000, float:2.0)
            int r4 = r11.f33487b
            if (r12 != r1) goto Lb3
            float r12 = r13.getX()
            int[] r7 = r11.f33508y
            r7[r2] = r4
            int r5 = r11.f33501q
            int r5 = r5 - r4
            r7[r1] = r5
            float r6 = (float) r4
            float r5 = (float) r5
            float r12 = java.lang.Math.min(r5, r12)
            float r6 = java.lang.Math.max(r6, r12)
            int r12 = r11.f33499o
            float r12 = (float) r12
            float r12 = r12 - r6
            float r12 = java.lang.Math.abs(r12)
            int r12 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r12 >= 0) goto L96
            goto Lb3
        L96:
            float r5 = r11.f33500p
            androidx.recyclerview.widget.RecyclerView r12 = r11.f33503s
            int r8 = r12.computeHorizontalScrollRange()
            androidx.recyclerview.widget.RecyclerView r12 = r11.f33503s
            int r9 = r12.computeHorizontalScrollOffset()
            int r10 = r11.f33501q
            int r12 = k(r5, r6, r7, r8, r9, r10)
            if (r12 == 0) goto Lb1
            androidx.recyclerview.widget.RecyclerView r5 = r11.f33503s
            r5.scrollBy(r12, r2)
        Lb1:
            r11.f33500p = r6
        Lb3:
            int r12 = r11.w
            if (r12 != r0) goto Lf8
            float r12 = r13.getY()
            int[] r7 = r11.f33507x
            r7[r2] = r4
            int r13 = r11.f33502r
            int r13 = r13 - r4
            r7[r1] = r13
            float r0 = (float) r4
            float r13 = (float) r13
            float r12 = java.lang.Math.min(r13, r12)
            float r6 = java.lang.Math.max(r0, r12)
            int r12 = r11.l
            float r12 = (float) r12
            float r12 = r12 - r6
            float r12 = java.lang.Math.abs(r12)
            int r12 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r12 >= 0) goto Ldb
            goto Lf8
        Ldb:
            float r5 = r11.f33497m
            androidx.recyclerview.widget.RecyclerView r12 = r11.f33503s
            int r8 = r12.computeVerticalScrollRange()
            androidx.recyclerview.widget.RecyclerView r12 = r11.f33503s
            int r9 = r12.computeVerticalScrollOffset()
            int r10 = r11.f33502r
            int r12 = k(r5, r6, r7, r8, r9, r10)
            if (r12 == 0) goto Lf6
            androidx.recyclerview.widget.RecyclerView r13 = r11.f33503s
            r13.scrollBy(r2, r12)
        Lf6:
            r11.f33497m = r6
        Lf8:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final boolean c(androidx.recyclerview.widget.RecyclerView r5, android.view.MotionEvent r6) {
            r4 = this;
            int r5 = r4.f33506v
            r0 = 2
            r1 = 1
            if (r5 != r1) goto L45
            float r5 = r6.getX()
            float r2 = r6.getY()
            boolean r5 = r4.j(r5, r2)
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r2 = r4.i(r2, r3)
            int r3 = r6.getAction()
            if (r3 != 0) goto L48
            if (r5 != 0) goto L28
            if (r2 == 0) goto L48
        L28:
            if (r2 == 0) goto L35
            r4.w = r1
            float r5 = r6.getX()
            int r5 = (int) r5
            float r5 = (float) r5
            r4.f33500p = r5
            goto L41
        L35:
            if (r5 == 0) goto L41
            r4.w = r0
            float r5 = r6.getY()
            int r5 = (int) r5
            float r5 = (float) r5
            r4.f33497m = r5
        L41:
            r4.l(r0)
            return r1
        L45:
            if (r5 != r0) goto L48
            return r1
        L48:
            r4 = 0
            return r4
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final void e(boolean r1) {
            r0 = this;
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void h(android.graphics.Canvas r10, androidx.recyclerview.widget.RecyclerView r11) {
            r9 = this;
            int r11 = r9.f33501q
            androidx.recyclerview.widget.RecyclerView r0 = r9.f33503s
            int r1 = r0.getWidth()
            r2 = 0
            if (r11 != r1) goto La7
            int r11 = r9.f33502r
            int r1 = r0.getHeight()
            if (r11 == r1) goto L15
            goto La7
        L15:
            int r11 = r9.f33484A
            if (r11 == 0) goto La6
            boolean r11 = r9.f33504t
            r1 = 0
            if (r11 == 0) goto L73
            int r11 = r9.f33501q
            int r3 = r9.f33490e
            int r11 = r11 - r3
            int r4 = r9.l
            int r5 = r9.f33496k
            int r6 = r5 / 2
            int r4 = r4 - r6
            android.graphics.drawable.StateListDrawable r6 = r9.f33488c
            r6.setBounds(r2, r2, r3, r5)
            int r5 = r9.f33502r
            int r7 = r9.f33491f
            android.graphics.drawable.Drawable r8 = r9.f33489d
            r8.setBounds(r2, r2, r7, r5)
            java.util.WeakHashMap<android.view.View, x2.Q> r5 = p468x2.E.f82782a
            int r0 = r0.getLayoutDirection()
            r5 = 1
            if (r0 != r5) goto L5e
            r8.draw(r10)
            float r11 = (float) r3
            float r0 = (float) r4
            r10.translate(r11, r0)
            r11 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 1065353216(0x3f800000, float:1.0)
            r10.scale(r11, r0)
            r6.draw(r10)
            r10.scale(r11, r0)
            int r11 = -r3
            float r11 = (float) r11
            int r0 = -r4
            float r0 = (float) r0
            r10.translate(r11, r0)
            goto L73
        L5e:
            float r0 = (float) r11
            r10.translate(r0, r1)
            r8.draw(r10)
            float r0 = (float) r4
            r10.translate(r1, r0)
            r6.draw(r10)
            int r11 = -r11
            float r11 = (float) r11
            int r0 = -r4
            float r0 = (float) r0
            r10.translate(r11, r0)
        L73:
            boolean r11 = r9.f33505u
            if (r11 == 0) goto La6
            int r11 = r9.f33502r
            int r0 = r9.f33494i
            int r11 = r11 - r0
            int r3 = r9.f33499o
            int r4 = r9.f33498n
            int r5 = r4 / 2
            int r3 = r3 - r5
            android.graphics.drawable.StateListDrawable r5 = r9.f33492g
            r5.setBounds(r2, r2, r4, r0)
            int r0 = r9.f33501q
            int r4 = r9.f33495j
            android.graphics.drawable.Drawable r9 = r9.f33493h
            r9.setBounds(r2, r2, r0, r4)
            float r0 = (float) r11
            r10.translate(r1, r0)
            r9.draw(r10)
            float r9 = (float) r3
            r10.translate(r9, r1)
            r5.draw(r10)
            int r9 = -r3
            float r9 = (float) r9
            int r11 = -r11
            float r11 = (float) r11
            r10.translate(r9, r11)
        La6:
            return
        La7:
            int r10 = r0.getWidth()
            r9.f33501q = r10
            int r10 = r0.getHeight()
            r9.f33502r = r10
            r9.l(r2)
            return
    }

    public final boolean i(float r3, float r4) {
            r2 = this;
            int r0 = r2.f33502r
            int r1 = r2.f33494i
            int r0 = r0 - r1
            float r0 = (float) r0
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 < 0) goto L21
            int r4 = r2.f33499o
            int r2 = r2.f33498n
            int r0 = r2 / 2
            int r0 = r4 - r0
            float r0 = (float) r0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 < 0) goto L21
            int r2 = r2 / 2
            int r2 = r2 + r4
            float r2 = (float) r2
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 > 0) goto L21
            r2 = 1
            return r2
        L21:
            r2 = 0
            return r2
    }

    public final boolean j(float r5, float r6) {
            r4 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r4.f33503s
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            int r0 = r0.getLayoutDirection()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto Le
            r0 = r2
            goto Lf
        Le:
            r0 = r1
        Lf:
            int r3 = r4.f33490e
            if (r0 == 0) goto L19
            float r0 = (float) r3
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 > 0) goto L35
            goto L21
        L19:
            int r0 = r4.f33501q
            int r0 = r0 - r3
            float r0 = (float) r0
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 < 0) goto L35
        L21:
            int r5 = r4.l
            int r4 = r4.f33496k
            int r4 = r4 / 2
            int r0 = r5 - r4
            float r0 = (float) r0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 < 0) goto L35
            int r4 = r4 + r5
            float r4 = (float) r4
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 > 0) goto L35
            return r2
        L35:
            return r1
    }

    public final void l(int r5) {
            r4 = this;
            androidx.recyclerview.widget.n$a r0 = r4.f33485B
            android.graphics.drawable.StateListDrawable r1 = r4.f33488c
            r2 = 2
            if (r5 != r2) goto L15
            int r3 = r4.f33506v
            if (r3 == r2) goto L15
            int[] r3 = androidx.recyclerview.widget.n.f33482C
            r1.setState(r3)
            androidx.recyclerview.widget.RecyclerView r3 = r4.f33503s
            r3.removeCallbacks(r0)
        L15:
            if (r5 != 0) goto L1d
            androidx.recyclerview.widget.RecyclerView r3 = r4.f33503s
            r3.invalidate()
            goto L20
        L1d:
            r4.m()
        L20:
            int r3 = r4.f33506v
            if (r3 != r2) goto L39
            if (r5 == r2) goto L39
            int[] r2 = androidx.recyclerview.widget.n.f33483D
            r1.setState(r2)
            androidx.recyclerview.widget.RecyclerView r1 = r4.f33503s
            r1.removeCallbacks(r0)
            androidx.recyclerview.widget.RecyclerView r1 = r4.f33503s
            r2 = 1200(0x4b0, float:1.682E-42)
            long r2 = (long) r2
            r1.postDelayed(r0, r2)
            goto L49
        L39:
            r1 = 1
            if (r5 != r1) goto L49
            androidx.recyclerview.widget.RecyclerView r1 = r4.f33503s
            r1.removeCallbacks(r0)
            androidx.recyclerview.widget.RecyclerView r1 = r4.f33503s
            r2 = 1500(0x5dc, float:2.102E-42)
            long r2 = (long) r2
            r1.postDelayed(r0, r2)
        L49:
            r4.f33506v = r5
            return
    }

    public final void m() {
            r4 = this;
            r0 = 1
            int r1 = r4.f33484A
            android.animation.ValueAnimator r2 = r4.f33509z
            if (r1 == 0) goto Le
            r3 = 3
            if (r1 == r3) goto Lb
            return
        Lb:
            r2.cancel()
        Le:
            r4.f33484A = r0
            java.lang.Object r4 = r2.getAnimatedValue()
            java.lang.Float r4 = (java.lang.Float) r4
            float r4 = r4.floatValue()
            r1 = 2
            float[] r1 = new float[r1]
            r3 = 0
            r1[r3] = r4
            r4 = 1065353216(0x3f800000, float:1.0)
            r1[r0] = r4
            r2.setFloatValues(r1)
            r0 = 500(0x1f4, double:2.47E-321)
            r2.setDuration(r0)
            r0 = 0
            r2.setStartDelay(r0)
            r2.start()
            return
    }
}
