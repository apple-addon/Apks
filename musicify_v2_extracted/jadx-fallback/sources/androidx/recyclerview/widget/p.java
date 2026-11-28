package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class p extends androidx.recyclerview.widget.RecyclerView.m implements androidx.recyclerview.widget.RecyclerView.p {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public android.graphics.Rect f33530A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f33531B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f33532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f33533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView.D f33534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f33535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f33536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f33537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f33538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f33539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f33540i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f33541j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f33542k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.recyclerview.widget.p.d f33543m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f33544n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f33545o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final java.util.ArrayList f33546p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f33547q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f33548r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final androidx.recyclerview.widget.p.a f33549s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public android.view.VelocityTracker f33550t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public java.util.ArrayList f33551u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public java.util.ArrayList f33552v;
    public android.view.View w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p468x2.C6762f f33553x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public androidx.recyclerview.widget.p.e f33554y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final androidx.recyclerview.widget.p.b f33555z;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.p f33556a;

        public a(androidx.recyclerview.widget.p r1) {
                r0 = this;
                r0.<init>()
                r0.f33556a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r14 = this;
                androidx.recyclerview.widget.p r0 = r14.f33556a
                androidx.recyclerview.widget.RecyclerView$D r1 = r0.f33534c
                if (r1 == 0) goto L120
                long r1 = java.lang.System.currentTimeMillis()
                long r3 = r0.f33531B
                r5 = -9223372036854775808
                int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r7 != 0) goto L16
                r3 = 0
            L14:
                r12 = r3
                goto L19
            L16:
                long r3 = r1 - r3
                goto L14
            L19:
                androidx.recyclerview.widget.RecyclerView r3 = r0.f33548r
                androidx.recyclerview.widget.RecyclerView$n r3 = r3.getLayoutManager()
                android.graphics.Rect r4 = r0.f33530A
                if (r4 != 0) goto L2a
                android.graphics.Rect r4 = new android.graphics.Rect
                r4.<init>()
                r0.f33530A = r4
            L2a:
                androidx.recyclerview.widget.RecyclerView$D r4 = r0.f33534c
                android.view.View r4 = r4.f33215a
                android.graphics.Rect r7 = r0.f33530A
                r3.q(r7, r4)
                boolean r4 = r3.r()
                r7 = 0
                r8 = 0
                if (r4 == 0) goto L7b
                float r4 = r0.f33541j
                float r9 = r0.f33539h
                float r4 = r4 + r9
                int r4 = (int) r4
                android.graphics.Rect r9 = r0.f33530A
                int r9 = r9.left
                int r9 = r4 - r9
                androidx.recyclerview.widget.RecyclerView r10 = r0.f33548r
                int r10 = r10.getPaddingLeft()
                int r9 = r9 - r10
                float r10 = r0.f33539h
                int r11 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
                if (r11 >= 0) goto L58
                if (r9 >= 0) goto L58
            L56:
                r10 = r9
                goto L7c
            L58:
                int r9 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
                if (r9 <= 0) goto L7b
                androidx.recyclerview.widget.RecyclerView$D r9 = r0.f33534c
                android.view.View r9 = r9.f33215a
                int r9 = r9.getWidth()
                int r9 = r9 + r4
                android.graphics.Rect r4 = r0.f33530A
                int r4 = r4.right
                int r9 = r9 + r4
                androidx.recyclerview.widget.RecyclerView r4 = r0.f33548r
                int r4 = r4.getWidth()
                androidx.recyclerview.widget.RecyclerView r10 = r0.f33548r
                int r10 = r10.getPaddingRight()
                int r4 = r4 - r10
                int r9 = r9 - r4
                if (r9 <= 0) goto L7b
                goto L56
            L7b:
                r10 = r7
            L7c:
                boolean r3 = r3.s()
                if (r3 == 0) goto Lc1
                float r3 = r0.f33542k
                float r4 = r0.f33540i
                float r3 = r3 + r4
                int r3 = (int) r3
                android.graphics.Rect r4 = r0.f33530A
                int r4 = r4.top
                int r4 = r3 - r4
                androidx.recyclerview.widget.RecyclerView r9 = r0.f33548r
                int r9 = r9.getPaddingTop()
                int r4 = r4 - r9
                float r9 = r0.f33540i
                int r11 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
                if (r11 >= 0) goto L9e
                if (r4 >= 0) goto L9e
                goto Lc2
            L9e:
                int r4 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
                if (r4 <= 0) goto Lc1
                androidx.recyclerview.widget.RecyclerView$D r4 = r0.f33534c
                android.view.View r4 = r4.f33215a
                int r4 = r4.getHeight()
                int r4 = r4 + r3
                android.graphics.Rect r3 = r0.f33530A
                int r3 = r3.bottom
                int r4 = r4 + r3
                androidx.recyclerview.widget.RecyclerView r3 = r0.f33548r
                int r3 = r3.getHeight()
                androidx.recyclerview.widget.RecyclerView r8 = r0.f33548r
                int r8 = r8.getPaddingBottom()
                int r3 = r3 - r8
                int r4 = r4 - r3
                if (r4 <= 0) goto Lc1
                goto Lc2
            Lc1:
                r4 = r7
            Lc2:
                if (r10 == 0) goto Lda
                androidx.recyclerview.widget.RecyclerView r8 = r0.f33548r
                androidx.recyclerview.widget.RecyclerView$D r3 = r0.f33534c
                android.view.View r3 = r3.f33215a
                int r9 = r3.getWidth()
                androidx.recyclerview.widget.RecyclerView r3 = r0.f33548r
                int r11 = r3.getWidth()
                androidx.recyclerview.widget.p$d r7 = r0.f33543m
                int r10 = r7.k(r8, r9, r10, r11, r12)
            Lda:
                r3 = r10
                if (r4 == 0) goto Lf5
                androidx.recyclerview.widget.RecyclerView r8 = r0.f33548r
                androidx.recyclerview.widget.RecyclerView$D r7 = r0.f33534c
                android.view.View r7 = r7.f33215a
                int r9 = r7.getHeight()
                androidx.recyclerview.widget.RecyclerView r7 = r0.f33548r
                int r11 = r7.getHeight()
                androidx.recyclerview.widget.p$d r7 = r0.f33543m
                r10 = r4
                int r4 = r7.k(r8, r9, r10, r11, r12)
                goto Lf6
            Lf5:
                r10 = r4
            Lf6:
                if (r3 != 0) goto Lfe
                if (r4 == 0) goto Lfb
                goto Lfe
            Lfb:
                r0.f33531B = r5
                return
            Lfe:
                long r7 = r0.f33531B
                int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                if (r5 != 0) goto L106
                r0.f33531B = r1
            L106:
                androidx.recyclerview.widget.RecyclerView r1 = r0.f33548r
                r1.scrollBy(r3, r4)
                androidx.recyclerview.widget.RecyclerView$D r1 = r0.f33534c
                if (r1 == 0) goto L112
                r0.q(r1)
            L112:
                androidx.recyclerview.widget.RecyclerView r1 = r0.f33548r
                androidx.recyclerview.widget.p$a r2 = r0.f33549s
                r1.removeCallbacks(r2)
                androidx.recyclerview.widget.RecyclerView r0 = r0.f33548r
                java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
                r0.postOnAnimation(r14)
            L120:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements androidx.recyclerview.widget.RecyclerView.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.p f33557a;

        public b(androidx.recyclerview.widget.p r1) {
                r0 = this;
                r0.<init>()
                r0.f33557a = r1
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void a(androidx.recyclerview.widget.RecyclerView r7, android.view.MotionEvent r8) {
                r6 = this;
                androidx.recyclerview.widget.p r6 = r6.f33557a
                x2.f r7 = r6.f33553x
                android.view.GestureDetector r7 = r7.f82864a
                r7.onTouchEvent(r8)
                android.view.VelocityTracker r7 = r6.f33550t
                if (r7 == 0) goto L10
                r7.addMovement(r8)
            L10:
                int r7 = r6.l
                r0 = -1
                if (r7 != r0) goto L16
                goto L74
            L16:
                int r7 = r8.getActionMasked()
                int r1 = r6.l
                int r1 = r8.findPointerIndex(r1)
                if (r1 < 0) goto L25
                r6.k(r7, r1, r8)
            L25:
                androidx.recyclerview.widget.RecyclerView$D r2 = r6.f33534c
                if (r2 != 0) goto L2a
                goto L74
            L2a:
                r3 = 0
                r4 = 1
                if (r7 == r4) goto L75
                r5 = 2
                if (r7 == r5) goto L5b
                r1 = 3
                if (r7 == r1) goto L53
                r0 = 6
                if (r7 == r0) goto L38
                goto L74
            L38:
                int r7 = r8.getActionIndex()
                int r0 = r8.getPointerId(r7)
                int r1 = r6.l
                if (r0 != r1) goto L74
                if (r7 != 0) goto L47
                r3 = r4
            L47:
                int r0 = r8.getPointerId(r3)
                r6.l = r0
                int r0 = r6.f33545o
                r6.u(r0, r7, r8)
                return
            L53:
                android.view.VelocityTracker r7 = r6.f33550t
                if (r7 == 0) goto L75
                r7.clear()
                goto L75
            L5b:
                if (r1 < 0) goto L74
                int r7 = r6.f33545o
                r6.u(r7, r1, r8)
                r6.q(r2)
                androidx.recyclerview.widget.RecyclerView r7 = r6.f33548r
                androidx.recyclerview.widget.p$a r8 = r6.f33549s
                r7.removeCallbacks(r8)
                r8.run()
                androidx.recyclerview.widget.RecyclerView r6 = r6.f33548r
                r6.invalidate()
            L74:
                return
            L75:
                r7 = 0
                r6.s(r7, r3)
                r6.l = r0
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final boolean c(androidx.recyclerview.widget.RecyclerView r8, android.view.MotionEvent r9) {
                r7 = this;
                androidx.recyclerview.widget.p r7 = r7.f33557a
                x2.f r8 = r7.f33553x
                android.view.GestureDetector r8 = r8.f82864a
                r8.onTouchEvent(r9)
                int r8 = r9.getActionMasked()
                r0 = 0
                r1 = 1
                r2 = 0
                if (r8 != 0) goto L8b
                int r8 = r9.getPointerId(r2)
                r7.l = r8
                float r8 = r9.getX()
                r7.f33535d = r8
                float r8 = r9.getY()
                r7.f33536e = r8
                android.view.VelocityTracker r8 = r7.f33550t
                if (r8 == 0) goto L2b
                r8.recycle()
            L2b:
                android.view.VelocityTracker r8 = android.view.VelocityTracker.obtain()
                r7.f33550t = r8
                androidx.recyclerview.widget.RecyclerView$D r8 = r7.f33534c
                if (r8 != 0) goto La5
                java.util.ArrayList r8 = r7.f33546p
                boolean r3 = r8.isEmpty()
                if (r3 == 0) goto L3e
                goto L5a
            L3e:
                android.view.View r3 = r7.n(r9)
                int r4 = r8.size()
                int r4 = r4 - r1
            L47:
                if (r4 < 0) goto L5a
                java.lang.Object r5 = r8.get(r4)
                androidx.recyclerview.widget.p$f r5 = (androidx.recyclerview.widget.p.f) r5
                androidx.recyclerview.widget.RecyclerView$D r6 = r5.f33570e
                android.view.View r6 = r6.f33215a
                if (r6 != r3) goto L57
                r0 = r5
                goto L5a
            L57:
                int r4 = r4 + (-1)
                goto L47
            L5a:
                if (r0 == 0) goto La5
                float r8 = r7.f33535d
                float r3 = r0.f33574j
                float r8 = r8 - r3
                r7.f33535d = r8
                float r8 = r7.f33536e
                float r3 = r0.f33575k
                float r8 = r8 - r3
                r7.f33536e = r8
                androidx.recyclerview.widget.RecyclerView$D r8 = r0.f33570e
                r7.m(r8, r1)
                java.util.ArrayList r3 = r7.f33532a
                android.view.View r4 = r8.f33215a
                boolean r3 = r3.remove(r4)
                if (r3 == 0) goto L80
                androidx.recyclerview.widget.p$d r3 = r7.f33543m
                androidx.recyclerview.widget.RecyclerView r4 = r7.f33548r
                r3.c(r4, r8)
            L80:
                int r0 = r0.f33571f
                r7.s(r8, r0)
                int r8 = r7.f33545o
                r7.u(r8, r2, r9)
                goto La5
            L8b:
                r3 = 3
                r4 = -1
                if (r8 == r3) goto La0
                if (r8 != r1) goto L92
                goto La0
            L92:
                int r0 = r7.l
                if (r0 == r4) goto La5
                int r0 = r9.findPointerIndex(r0)
                if (r0 < 0) goto La5
                r7.k(r8, r0, r9)
                goto La5
            La0:
                r7.l = r4
                r7.s(r0, r2)
            La5:
                android.view.VelocityTracker r8 = r7.f33550t
                if (r8 == 0) goto Lac
                r8.addMovement(r9)
            Lac:
                androidx.recyclerview.widget.RecyclerView$D r7 = r7.f33534c
                if (r7 == 0) goto Lb1
                return r1
            Lb1:
                return r2
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void e(boolean r2) {
                r1 = this;
                if (r2 != 0) goto L3
                return
            L3:
                r2 = 0
                r0 = 0
                androidx.recyclerview.widget.p r1 = r1.f33557a
                r1.s(r2, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends androidx.recyclerview.widget.p.f {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public final /* synthetic */ int f33558H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.D f33559L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.p f33560M;

        public c(androidx.recyclerview.widget.p r1, androidx.recyclerview.widget.RecyclerView.D r2, int r3, float r4, float r5, float r6, float r7, int r8, androidx.recyclerview.widget.RecyclerView.D r9) {
                r0 = this;
                r0.f33560M = r1
                r0.f33558H = r8
                r0.f33559L = r9
                r1 = r2
                r2 = r3
                r3 = r4
                r4 = r5
                r5 = r6
                r6 = r7
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return
        }

        @Override // androidx.recyclerview.widget.p.f, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r5) {
                r4 = this;
                super.onAnimationEnd(r5)
                boolean r5 = r4.l
                if (r5 == 0) goto L8
                goto L37
            L8:
                int r5 = r4.f33558H
                androidx.recyclerview.widget.RecyclerView$D r0 = r4.f33559L
                androidx.recyclerview.widget.p r1 = r4.f33560M
                if (r5 > 0) goto L18
                androidx.recyclerview.widget.p$d r4 = r1.f33543m
                androidx.recyclerview.widget.RecyclerView r5 = r1.f33548r
                r4.c(r5, r0)
                goto L2e
            L18:
                java.util.ArrayList r2 = r1.f33532a
                android.view.View r3 = r0.f33215a
                r2.add(r3)
                r2 = 1
                r4.f33573h = r2
                if (r5 <= 0) goto L2e
                androidx.recyclerview.widget.RecyclerView r2 = r1.f33548r
                androidx.recyclerview.widget.q r3 = new androidx.recyclerview.widget.q
                r3.<init>(r1, r4, r5)
                r2.post(r3)
            L2e:
                android.view.View r4 = r1.w
                android.view.View r5 = r0.f33215a
                if (r4 != r5) goto L37
                r1.r(r5)
            L37:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final androidx.recyclerview.widget.p.d.a f33561b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final androidx.recyclerview.widget.p.d.b f33562c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33563a;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.view.animation.Interpolator {
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float r1) {
                    r0 = this;
                    float r0 = r1 * r1
                    float r0 = r0 * r1
                    float r0 = r0 * r1
                    float r0 = r0 * r1
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class b implements android.view.animation.Interpolator {
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float r2) {
                    r1 = this;
                    r1 = 1065353216(0x3f800000, float:1.0)
                    float r2 = r2 - r1
                    float r0 = r2 * r2
                    float r0 = r0 * r2
                    float r0 = r0 * r2
                    float r0 = r0 * r2
                    float r0 = r0 + r1
                    return r0
            }
        }

        static {
                androidx.recyclerview.widget.p$d$a r0 = new androidx.recyclerview.widget.p$d$a
                r0.<init>()
                androidx.recyclerview.widget.p.d.f33561b = r0
                androidx.recyclerview.widget.p$d$b r0 = new androidx.recyclerview.widget.p$d$b
                r0.<init>()
                androidx.recyclerview.widget.p.d.f33562c = r0
                return
        }

        public d() {
                r1 = this;
                r1.<init>()
                r0 = -1
                r1.f33563a = r0
                return
        }

        public static int d(int r3, int r4) {
                r0 = 3158064(0x303030, float:4.42539E-39)
                r1 = r3 & r0
                if (r1 != 0) goto L8
                return r3
            L8:
                int r2 = ~r1
                r3 = r3 & r2
                if (r4 != 0) goto L10
                int r4 = r1 >> 2
            Le:
                r3 = r3 | r4
                return r3
            L10:
                int r4 = r1 >> 1
                r1 = -3158065(0xffffffffffcfcfcf, float:NaN)
                r1 = r1 & r4
                r3 = r3 | r1
                r4 = r4 & r0
                int r4 = r4 >> 2
                goto Le
        }

        public static int e(int r3, int r4) {
                r0 = 789516(0xc0c0c, float:1.106348E-39)
                r1 = r3 & r0
                if (r1 != 0) goto L8
                return r3
            L8:
                int r2 = ~r1
                r3 = r3 & r2
                if (r4 != 0) goto L10
                int r4 = r1 << 2
            Le:
                r3 = r3 | r4
                return r3
            L10:
                int r4 = r1 << 1
                r1 = -789517(0xfffffffffff3f3f3, float:NaN)
                r1 = r1 & r4
                r3 = r3 | r1
                r4 = r4 & r0
                int r4 = r4 << 2
                goto Le
        }

        public static int n(int r1, int r2) {
                r0 = r2 | r1
                int r2 = r2 << 8
                r2 = r2 | r0
                int r1 = r1 << 16
                r1 = r1 | r2
                return r1
        }

        public boolean a(androidx.recyclerview.widget.RecyclerView r1, androidx.recyclerview.widget.RecyclerView.D r2, androidx.recyclerview.widget.RecyclerView.D r3) {
                r0 = this;
                r0 = 1
                return r0
        }

        @android.annotation.SuppressLint({"UnknownNullness"})
        public androidx.recyclerview.widget.RecyclerView.D b(androidx.recyclerview.widget.RecyclerView.D r12, java.util.ArrayList r13, int r14, int r15) {
                r11 = this;
                android.view.View r11 = r12.f33215a
                int r11 = r11.getWidth()
                int r11 = r11 + r14
                android.view.View r12 = r12.f33215a
                int r0 = r12.getHeight()
                int r0 = r0 + r15
                int r1 = r12.getLeft()
                int r1 = r14 - r1
                int r2 = r12.getTop()
                int r2 = r15 - r2
                int r3 = r13.size()
                r4 = 0
                r5 = -1
                r6 = 0
            L21:
                if (r6 >= r3) goto La9
                java.lang.Object r7 = r13.get(r6)
                androidx.recyclerview.widget.RecyclerView$D r7 = (androidx.recyclerview.widget.RecyclerView.D) r7
                if (r1 <= 0) goto L48
                android.view.View r8 = r7.f33215a
                int r8 = r8.getRight()
                int r8 = r8 - r11
                if (r8 >= 0) goto L48
                android.view.View r9 = r7.f33215a
                int r9 = r9.getRight()
                int r10 = r12.getRight()
                if (r9 <= r10) goto L48
                int r8 = java.lang.Math.abs(r8)
                if (r8 <= r5) goto L48
                r4 = r7
                r5 = r8
            L48:
                if (r1 >= 0) goto L67
                android.view.View r8 = r7.f33215a
                int r8 = r8.getLeft()
                int r8 = r8 - r14
                if (r8 <= 0) goto L67
                android.view.View r9 = r7.f33215a
                int r9 = r9.getLeft()
                int r10 = r12.getLeft()
                if (r9 >= r10) goto L67
                int r8 = java.lang.Math.abs(r8)
                if (r8 <= r5) goto L67
                r4 = r7
                r5 = r8
            L67:
                if (r2 >= 0) goto L86
                android.view.View r8 = r7.f33215a
                int r8 = r8.getTop()
                int r8 = r8 - r15
                if (r8 <= 0) goto L86
                android.view.View r9 = r7.f33215a
                int r9 = r9.getTop()
                int r10 = r12.getTop()
                if (r9 >= r10) goto L86
                int r8 = java.lang.Math.abs(r8)
                if (r8 <= r5) goto L86
                r4 = r7
                r5 = r8
            L86:
                if (r2 <= 0) goto La5
                android.view.View r8 = r7.f33215a
                int r8 = r8.getBottom()
                int r8 = r8 - r0
                if (r8 >= 0) goto La5
                android.view.View r9 = r7.f33215a
                int r9 = r9.getBottom()
                int r10 = r12.getBottom()
                if (r9 <= r10) goto La5
                int r8 = java.lang.Math.abs(r8)
                if (r8 <= r5) goto La5
                r4 = r7
                r5 = r8
            La5:
                int r6 = r6 + 1
                goto L21
            La9:
                return r4
        }

        public void c(androidx.recyclerview.widget.RecyclerView r2, androidx.recyclerview.widget.RecyclerView.D r3) {
                r1 = this;
                android.view.View r1 = r3.f33215a
                r2 = 2131363496(0x7f0a06a8, float:1.8346802E38)
                java.lang.Object r3 = r1.getTag(r2)
                boolean r0 = r3 instanceof java.lang.Float
                if (r0 == 0) goto L18
                java.lang.Float r3 = (java.lang.Float) r3
                float r3 = r3.floatValue()
                java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
                x2.E.d.k(r1, r3)
            L18:
                r3 = 0
                r1.setTag(r2, r3)
                r2 = 0
                r1.setTranslationX(r2)
                r1.setTranslationY(r2)
                return
        }

        public void f(androidx.recyclerview.widget.RecyclerView.D r1) {
                r0 = this;
                return
        }

        public abstract int g(androidx.recyclerview.widget.RecyclerView r1, androidx.recyclerview.widget.RecyclerView.D r2);

        public float h(float r1) {
                r0 = this;
                return r1
        }

        public float i(androidx.recyclerview.widget.RecyclerView.D r1) {
                r0 = this;
                r0 = 1056964608(0x3f000000, float:0.5)
                return r0
        }

        public float j(float r1) {
                r0 = this;
                return r1
        }

        public int k(androidx.recyclerview.widget.RecyclerView r3, int r4, int r5, int r6, long r7) {
                r2 = this;
                int r6 = r2.f33563a
                r0 = -1
                if (r6 != r0) goto L12
                android.content.res.Resources r3 = r3.getResources()
                r6 = 2131165636(0x7f0701c4, float:1.7945495E38)
                int r3 = r3.getDimensionPixelSize(r6)
                r2.f33563a = r3
            L12:
                int r2 = r2.f33563a
                int r3 = java.lang.Math.abs(r5)
                float r6 = (float) r5
                float r6 = java.lang.Math.signum(r6)
                int r6 = (int) r6
                float r3 = (float) r3
                r1 = 1065353216(0x3f800000, float:1.0)
                float r3 = r3 * r1
                float r4 = (float) r4
                float r3 = r3 / r4
                float r3 = java.lang.Math.min(r1, r3)
                int r6 = r6 * r2
                float r2 = (float) r6
                androidx.recyclerview.widget.p$d$b r4 = androidx.recyclerview.widget.p.d.f33562c
                float r3 = r4.getInterpolation(r3)
                float r3 = r3 * r2
                int r2 = (int) r3
                r3 = 2000(0x7d0, double:9.88E-321)
                int r3 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
                if (r3 <= 0) goto L39
                goto L3e
            L39:
                float r3 = (float) r7
                r4 = 1157234688(0x44fa0000, float:2000.0)
                float r1 = r3 / r4
            L3e:
                float r2 = (float) r2
                androidx.recyclerview.widget.p$d$a r3 = androidx.recyclerview.widget.p.d.f33561b
                float r3 = r3.getInterpolation(r1)
                float r3 = r3 * r2
                int r2 = (int) r3
                if (r2 != 0) goto L4e
                if (r5 <= 0) goto L4d
                r2 = 1
                return r2
            L4d:
                return r0
            L4e:
                return r2
        }

        public boolean l() {
                r0 = this;
                boolean r0 = r0 instanceof p077d9.e
                r0 = r0 ^ 1
                return r0
        }

        public boolean m() {
                r0 = this;
                boolean r0 = r0 instanceof p077d9.e
                r0 = r0 ^ 1
                return r0
        }

        public void o(android.graphics.Canvas r4, androidx.recyclerview.widget.RecyclerView r5, androidx.recyclerview.widget.RecyclerView.D r6, float r7, float r8, int r9, boolean r10) {
                r3 = this;
                android.view.View r3 = r6.f33215a
                if (r10 == 0) goto L3d
                r4 = 2131363496(0x7f0a06a8, float:1.8346802E38)
                java.lang.Object r6 = r3.getTag(r4)
                if (r6 != 0) goto L3d
                java.util.WeakHashMap<android.view.View, x2.Q> r6 = p468x2.E.f82782a
                float r6 = x2.E.d.d(r3)
                java.lang.Float r6 = java.lang.Float.valueOf(r6)
                int r9 = r5.getChildCount()
                r10 = 0
                r0 = 0
            L1d:
                if (r0 >= r9) goto L34
                android.view.View r1 = r5.getChildAt(r0)
                if (r1 != r3) goto L26
                goto L31
            L26:
                java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
                float r1 = x2.E.d.d(r1)
                int r2 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
                if (r2 <= 0) goto L31
                r10 = r1
            L31:
                int r0 = r0 + 1
                goto L1d
            L34:
                r5 = 1065353216(0x3f800000, float:1.0)
                float r10 = r10 + r5
                x2.E.d.k(r3, r10)
                r3.setTag(r4, r6)
            L3d:
                r3.setTranslationX(r7)
                r3.setTranslationY(r8)
                return
        }

        public void p(android.graphics.Canvas r1, androidx.recyclerview.widget.RecyclerView r2, @android.annotation.SuppressLint({"UnknownNullness"}) androidx.recyclerview.widget.RecyclerView.D r3, float r4, int r5, boolean r6) {
                r0 = this;
                android.view.View r0 = r3.f33215a
                return
        }

        public abstract boolean q(androidx.recyclerview.widget.RecyclerView r1, androidx.recyclerview.widget.RecyclerView.D r2, androidx.recyclerview.widget.RecyclerView.D r3);

        public void r(androidx.recyclerview.widget.RecyclerView r1, androidx.recyclerview.widget.RecyclerView.D r2, int r3, androidx.recyclerview.widget.RecyclerView.D r4, int r5, int r6, int r7) {
                r0 = this;
                androidx.recyclerview.widget.RecyclerView$n r0 = r1.getLayoutManager()
                boolean r3 = r0 instanceof androidx.recyclerview.widget.p.g
                android.view.View r4 = r4.f33215a
                if (r3 == 0) goto L12
                androidx.recyclerview.widget.p$g r0 = (androidx.recyclerview.widget.p.g) r0
                android.view.View r1 = r2.f33215a
                r0.f(r1, r4)
                return
            L12:
                boolean r2 = r0.r()
                if (r2 == 0) goto L37
                int r2 = androidx.recyclerview.widget.RecyclerView.n.O(r4)
                int r3 = r1.getPaddingLeft()
                if (r2 > r3) goto L25
                r1.q0(r5)
            L25:
                int r2 = androidx.recyclerview.widget.RecyclerView.n.R(r4)
                int r3 = r1.getWidth()
                int r6 = r1.getPaddingRight()
                int r3 = r3 - r6
                if (r2 < r3) goto L37
                r1.q0(r5)
            L37:
                boolean r0 = r0.s()
                if (r0 == 0) goto L5c
                int r0 = androidx.recyclerview.widget.RecyclerView.n.S(r4)
                int r2 = r1.getPaddingTop()
                if (r0 > r2) goto L4a
                r1.q0(r5)
            L4a:
                int r0 = androidx.recyclerview.widget.RecyclerView.n.M(r4)
                int r2 = r1.getHeight()
                int r3 = r1.getPaddingBottom()
                int r2 = r2 - r3
                if (r0 < r2) goto L5c
                r1.q0(r5)
            L5c:
                return
        }

        public void s(androidx.recyclerview.widget.RecyclerView.D r1, int r2) {
                r0 = this;
                return
        }

        public abstract void t(androidx.recyclerview.widget.RecyclerView.D r1, int r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e extends android.view.GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f33564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.p f33565b;

        public e(androidx.recyclerview.widget.p r1) {
                r0 = this;
                r0.f33565b = r1
                r0.<init>()
                r1 = 1
                r0.f33564a = r1
                return
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(android.view.MotionEvent r1) {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(android.view.MotionEvent r5) {
                r4 = this;
                boolean r0 = r4.f33564a
                if (r0 != 0) goto L5
                goto L56
            L5:
                androidx.recyclerview.widget.p r4 = r4.f33565b
                android.view.View r0 = r4.n(r5)
                if (r0 == 0) goto L56
                androidx.recyclerview.widget.RecyclerView r1 = r4.f33548r
                androidx.recyclerview.widget.RecyclerView$D r0 = r1.N(r0)
                if (r0 == 0) goto L56
                androidx.recyclerview.widget.p$d r1 = r4.f33543m
                androidx.recyclerview.widget.RecyclerView r2 = r4.f33548r
                int r1 = r1.g(r2, r0)
                java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
                int r2 = r2.getLayoutDirection()
                int r1 = androidx.recyclerview.widget.p.d.d(r1, r2)
                r2 = 16711680(0xff0000, float:2.3418052E-38)
                r1 = r1 & r2
                if (r1 == 0) goto L56
                r1 = 0
                int r1 = r5.getPointerId(r1)
                int r2 = r4.l
                if (r1 != r2) goto L56
                int r1 = r5.findPointerIndex(r2)
                float r2 = r5.getX(r1)
                float r5 = r5.getY(r1)
                r4.f33535d = r2
                r4.f33536e = r5
                r5 = 0
                r4.f33540i = r5
                r4.f33539h = r5
                androidx.recyclerview.widget.p$d r5 = r4.f33543m
                boolean r5 = r5.m()
                if (r5 == 0) goto L56
                r5 = 2
                r4.s(r0, r5)
            L56:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f implements android.animation.Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f33566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f33567b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f33568c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f33569d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final androidx.recyclerview.widget.RecyclerView.D f33570e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f33571f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final android.animation.ValueAnimator f33572g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f33573h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f33574j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f33575k;
        public boolean l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f33576x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f33577y;

        public f(androidx.recyclerview.widget.RecyclerView.D r2, int r3, float r4, float r5, float r6, float r7) {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.l = r0
                r1.f33576x = r0
                r1.f33571f = r3
                r1.f33570e = r2
                r1.f33566a = r4
                r1.f33567b = r5
                r1.f33568c = r6
                r1.f33569d = r7
                r3 = 0
                r4 = 2
                float[] r4 = new float[r4]
                r4 = {x0034: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
                android.animation.ValueAnimator r4 = android.animation.ValueAnimator.ofFloat(r4)
                r1.f33572g = r4
                androidx.recyclerview.widget.r r5 = new androidx.recyclerview.widget.r
                r5.<init>(r1)
                r4.addUpdateListener(r5)
                android.view.View r2 = r2.f33215a
                r4.setTarget(r2)
                r4.addListener(r1)
                r1.f33577y = r3
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                r1 = 1065353216(0x3f800000, float:1.0)
                r0.f33577y = r1
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(android.animation.Animator r2) {
                r1 = this;
                boolean r2 = r1.f33576x
                r0 = 1
                if (r2 != 0) goto La
                androidx.recyclerview.widget.RecyclerView$D r2 = r1.f33570e
                r2.p(r0)
            La:
                r1.f33576x = r0
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(android.animation.Animator r1) {
                r0 = this;
                return
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(android.animation.Animator r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface g {
        void f(android.view.View r1, android.view.View r2);
    }

    public p(androidx.recyclerview.widget.p.d r3) {
            r2 = this;
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f33532a = r0
            r0 = 2
            float[] r0 = new float[r0]
            r2.f33533b = r0
            r0 = 0
            r2.f33534c = r0
            r1 = -1
            r2.l = r1
            r1 = 0
            r2.f33544n = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.f33546p = r1
            androidx.recyclerview.widget.p$a r1 = new androidx.recyclerview.widget.p$a
            r1.<init>(r2)
            r2.f33549s = r1
            r2.w = r0
            androidx.recyclerview.widget.p$b r0 = new androidx.recyclerview.widget.p$b
            r0.<init>(r2)
            r2.f33555z = r0
            r2.f33543m = r3
            return
    }

    public static boolean p(android.view.View r1, float r2, float r3, float r4, float r5) {
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 < 0) goto L1e
            int r0 = r1.getWidth()
            float r0 = (float) r0
            float r4 = r4 + r0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto L1e
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 < 0) goto L1e
            int r1 = r1.getHeight()
            float r1 = (float) r1
            float r5 = r5 + r1
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 > 0) goto L1e
            r1 = 1
            return r1
        L1e:
            r1 = 0
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void b(android.view.View r3) {
            r2 = this;
            r2.r(r3)
            androidx.recyclerview.widget.RecyclerView r0 = r2.f33548r
            androidx.recyclerview.widget.RecyclerView$D r3 = r0.N(r3)
            if (r3 != 0) goto Lc
            goto L2c
        Lc:
            androidx.recyclerview.widget.RecyclerView$D r0 = r2.f33534c
            r1 = 0
            if (r0 == 0) goto L18
            if (r3 != r0) goto L18
            r3 = 0
            r2.s(r3, r1)
            return
        L18:
            r2.m(r3, r1)
            java.util.ArrayList r0 = r2.f33532a
            android.view.View r1 = r3.f33215a
            boolean r0 = r0.remove(r1)
            if (r0 == 0) goto L2c
            androidx.recyclerview.widget.p$d r0 = r2.f33543m
            androidx.recyclerview.widget.RecyclerView r2 = r2.f33548r
            r0.c(r2, r3)
        L2c:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void d(android.view.View r1) {
            r0 = this;
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final void f(android.graphics.Rect r1, android.view.View r2, androidx.recyclerview.widget.RecyclerView r3, androidx.recyclerview.widget.RecyclerView.z r4) {
            r0 = this;
            r1.setEmpty()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final void g(android.graphics.Canvas r17, androidx.recyclerview.widget.RecyclerView r18, androidx.recyclerview.widget.RecyclerView.z r19) {
            r16 = this;
            r0 = r16
            androidx.recyclerview.widget.RecyclerView$D r1 = r0.f33534c
            r2 = 0
            if (r1 == 0) goto L14
            float[] r1 = r0.f33533b
            r0.o(r1)
            r3 = r1[r2]
            r4 = 1
            r1 = r1[r4]
            r8 = r1
            r9 = r3
            goto L17
        L14:
            r3 = 0
            r8 = r3
            r9 = r8
        L17:
            androidx.recyclerview.widget.RecyclerView$D r10 = r0.f33534c
            java.util.ArrayList r11 = r0.f33546p
            int r12 = r0.f33544n
            androidx.recyclerview.widget.p$d r0 = r0.f33543m
            r0.getClass()
            int r13 = r11.size()
            r14 = r2
        L27:
            if (r14 >= r13) goto L7d
            java.lang.Object r1 = r11.get(r14)
            androidx.recyclerview.widget.p$f r1 = (androidx.recyclerview.widget.p.f) r1
            float r2 = r1.f33566a
            float r3 = r1.f33568c
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            androidx.recyclerview.widget.RecyclerView$D r5 = r1.f33570e
            if (r4 != 0) goto L42
            android.view.View r2 = r5.f33215a
            float r2 = r2.getTranslationX()
            r1.f33574j = r2
            goto L4a
        L42:
            float r4 = r1.f33577y
            float r2 = I6.P.a(r3, r2, r4, r2)
            r1.f33574j = r2
        L4a:
            float r2 = r1.f33567b
            float r3 = r1.f33569d
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 != 0) goto L5b
            android.view.View r2 = r5.f33215a
            float r2 = r2.getTranslationY()
            r1.f33575k = r2
            goto L63
        L5b:
            float r4 = r1.f33577y
            float r2 = I6.P.a(r3, r2, r4, r2)
            r1.f33575k = r2
        L63:
            int r15 = r17.save()
            float r4 = r1.f33574j
            float r5 = r1.f33575k
            androidx.recyclerview.widget.RecyclerView$D r3 = r1.f33570e
            int r6 = r1.f33571f
            r7 = 0
            r1 = r17
            r2 = r18
            r0.o(r1, r2, r3, r4, r5, r6, r7)
            r1.restoreToCount(r15)
            int r14 = r14 + 1
            goto L27
        L7d:
            r1 = r17
            if (r10 == 0) goto L92
            int r11 = r1.save()
            r7 = 1
            r2 = r18
            r5 = r8
            r4 = r9
            r3 = r10
            r6 = r12
            r0.o(r1, r2, r3, r4, r5, r6, r7)
            r1.restoreToCount(r11)
        L92:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void h(android.graphics.Canvas r17, androidx.recyclerview.widget.RecyclerView r18) {
            r16 = this;
            r0 = r16
            androidx.recyclerview.widget.RecyclerView$D r1 = r0.f33534c
            r7 = 0
            r8 = 1
            if (r1 == 0) goto L13
            float[] r1 = r0.f33533b
            r0.o(r1)
            r2 = r1[r7]
            r1 = r1[r8]
        L11:
            r9 = r1
            goto L15
        L13:
            r1 = 0
            goto L11
        L15:
            androidx.recyclerview.widget.RecyclerView$D r10 = r0.f33534c
            java.util.ArrayList r11 = r0.f33546p
            int r12 = r0.f33544n
            androidx.recyclerview.widget.p$d r0 = r0.f33543m
            r0.getClass()
            int r13 = r11.size()
            r14 = r7
        L25:
            if (r14 >= r13) goto L45
            java.lang.Object r1 = r11.get(r14)
            androidx.recyclerview.widget.p$f r1 = (androidx.recyclerview.widget.p.f) r1
            int r15 = r17.save()
            androidx.recyclerview.widget.RecyclerView$D r3 = r1.f33570e
            float r4 = r1.f33575k
            int r5 = r1.f33571f
            r6 = 0
            r1 = r17
            r2 = r18
            r0.p(r1, r2, r3, r4, r5, r6)
            r1.restoreToCount(r15)
            int r14 = r14 + 1
            goto L25
        L45:
            r1 = r17
            if (r10 == 0) goto L59
            int r14 = r1.save()
            r6 = 1
            r2 = r18
            r4 = r9
            r3 = r10
            r5 = r12
            r0.p(r1, r2, r3, r4, r5, r6)
            r1.restoreToCount(r14)
        L59:
            int r13 = r13 - r8
        L5a:
            if (r13 < 0) goto L74
            java.lang.Object r0 = r11.get(r13)
            androidx.recyclerview.widget.p$f r0 = (androidx.recyclerview.widget.p.f) r0
            boolean r1 = r0.f33576x
            if (r1 == 0) goto L6e
            boolean r0 = r0.f33573h
            if (r0 != 0) goto L6e
            r11.remove(r13)
            goto L71
        L6e:
            if (r1 != 0) goto L71
            r7 = r8
        L71:
            int r13 = r13 + (-1)
            goto L5a
        L74:
            if (r7 == 0) goto L79
            r18.invalidate()
        L79:
            return
    }

    public final void i(androidx.recyclerview.widget.RecyclerView r7) {
            r6 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r6.f33548r
            if (r0 != r7) goto L6
            goto Laa
        L6:
            androidx.recyclerview.widget.p$b r1 = r6.f33555z
            if (r0 == 0) goto L5b
            r0.i0(r6)
            androidx.recyclerview.widget.RecyclerView r0 = r6.f33548r
            r0.k0(r1)
            androidx.recyclerview.widget.RecyclerView r0 = r6.f33548r
            java.util.ArrayList r0 = r0.f33185i0
            if (r0 != 0) goto L19
            goto L1c
        L19:
            r0.remove(r6)
        L1c:
            java.util.ArrayList r0 = r6.f33546p
            int r2 = r0.size()
            int r2 = r2 + (-1)
        L24:
            r3 = 0
            if (r2 < 0) goto L3e
            java.lang.Object r3 = r0.get(r3)
            androidx.recyclerview.widget.p$f r3 = (androidx.recyclerview.widget.p.f) r3
            android.animation.ValueAnimator r4 = r3.f33572g
            r4.cancel()
            androidx.recyclerview.widget.RecyclerView r4 = r6.f33548r
            androidx.recyclerview.widget.RecyclerView$D r3 = r3.f33570e
            androidx.recyclerview.widget.p$d r5 = r6.f33543m
            r5.c(r4, r3)
            int r2 = r2 + (-1)
            goto L24
        L3e:
            r0.clear()
            r0 = 0
            r6.w = r0
            android.view.VelocityTracker r2 = r6.f33550t
            if (r2 == 0) goto L4d
            r2.recycle()
            r6.f33550t = r0
        L4d:
            androidx.recyclerview.widget.p$e r2 = r6.f33554y
            if (r2 == 0) goto L55
            r2.f33564a = r3
            r6.f33554y = r0
        L55:
            x2.f r2 = r6.f33553x
            if (r2 == 0) goto L5b
            r6.f33553x = r0
        L5b:
            r6.f33548r = r7
            if (r7 == 0) goto Laa
            android.content.res.Resources r7 = r7.getResources()
            r0 = 2131165638(0x7f0701c6, float:1.7945499E38)
            float r0 = r7.getDimension(r0)
            r6.f33537f = r0
            r0 = 2131165637(0x7f0701c5, float:1.7945497E38)
            float r7 = r7.getDimension(r0)
            r6.f33538g = r7
            androidx.recyclerview.widget.RecyclerView r7 = r6.f33548r
            android.content.Context r7 = r7.getContext()
            android.view.ViewConfiguration r7 = android.view.ViewConfiguration.get(r7)
            int r7 = r7.getScaledTouchSlop()
            r6.f33547q = r7
            androidx.recyclerview.widget.RecyclerView r7 = r6.f33548r
            r7.g(r6)
            androidx.recyclerview.widget.RecyclerView r7 = r6.f33548r
            r7.i(r1)
            androidx.recyclerview.widget.RecyclerView r7 = r6.f33548r
            r7.h(r6)
            androidx.recyclerview.widget.p$e r7 = new androidx.recyclerview.widget.p$e
            r7.<init>(r6)
            r6.f33554y = r7
            x2.f r7 = new x2.f
            androidx.recyclerview.widget.RecyclerView r0 = r6.f33548r
            android.content.Context r0 = r0.getContext()
            androidx.recyclerview.widget.p$e r1 = r6.f33554y
            r7.<init>(r0, r1)
            r6.f33553x = r7
        Laa:
            return
    }

    public final int j(androidx.recyclerview.widget.RecyclerView.D r9, int r10) {
            r8 = this;
            r0 = r10 & 12
            if (r0 == 0) goto L73
            float r0 = r8.f33539h
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r2 = 4
            r3 = 8
            if (r0 <= 0) goto L10
            r0 = r3
            goto L11
        L10:
            r0 = r2
        L11:
            android.view.VelocityTracker r4 = r8.f33550t
            androidx.recyclerview.widget.p$d r5 = r8.f33543m
            if (r4 == 0) goto L59
            int r6 = r8.l
            r7 = -1
            if (r6 <= r7) goto L59
            float r6 = r8.f33538g
            float r6 = r5.j(r6)
            r7 = 1000(0x3e8, float:1.401E-42)
            r4.computeCurrentVelocity(r7, r6)
            android.view.VelocityTracker r4 = r8.f33550t
            int r6 = r8.l
            float r4 = r4.getXVelocity(r6)
            android.view.VelocityTracker r6 = r8.f33550t
            int r7 = r8.l
            float r6 = r6.getYVelocity(r7)
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 <= 0) goto L3c
            r2 = r3
        L3c:
            float r1 = java.lang.Math.abs(r4)
            r3 = r2 & r10
            if (r3 == 0) goto L59
            if (r0 != r2) goto L59
            float r3 = r8.f33537f
            float r3 = r5.h(r3)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 < 0) goto L59
            float r3 = java.lang.Math.abs(r6)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L59
            return r2
        L59:
            androidx.recyclerview.widget.RecyclerView r1 = r8.f33548r
            int r1 = r1.getWidth()
            float r1 = (float) r1
            float r9 = r5.i(r9)
            float r9 = r9 * r1
            r10 = r10 & r0
            if (r10 == 0) goto L73
            float r8 = r8.f33539h
            float r8 = java.lang.Math.abs(r8)
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 <= 0) goto L73
            return r0
        L73:
            r8 = 0
            return r8
    }

    public final void k(int r9, int r10, android.view.MotionEvent r11) {
            r8 = this;
            r0 = 1
            androidx.recyclerview.widget.RecyclerView$D r1 = r8.f33534c
            if (r1 != 0) goto Leb
            r1 = 2
            if (r9 != r1) goto Leb
            int r9 = r8.f33544n
            if (r9 == r1) goto Leb
            androidx.recyclerview.widget.p$d r9 = r8.f33543m
            boolean r2 = r9.l()
            if (r2 != 0) goto L16
            goto Leb
        L16:
            androidx.recyclerview.widget.RecyclerView r2 = r8.f33548r
            int r2 = r2.getScrollState()
            if (r2 != r0) goto L20
            goto Leb
        L20:
            androidx.recyclerview.widget.RecyclerView r2 = r8.f33548r
            androidx.recyclerview.widget.RecyclerView$n r2 = r2.getLayoutManager()
            int r3 = r8.l
            r4 = -1
            r5 = 0
            if (r3 != r4) goto L2d
            goto L76
        L2d:
            int r3 = r11.findPointerIndex(r3)
            float r4 = r11.getX(r3)
            float r6 = r8.f33535d
            float r4 = r4 - r6
            float r3 = r11.getY(r3)
            float r6 = r8.f33536e
            float r3 = r3 - r6
            float r4 = java.lang.Math.abs(r4)
            float r3 = java.lang.Math.abs(r3)
            int r6 = r8.f33547q
            float r6 = (float) r6
            int r7 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r7 >= 0) goto L53
            int r6 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r6 >= 0) goto L53
            goto L76
        L53:
            int r6 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r6 <= 0) goto L5e
            boolean r6 = r2.r()
            if (r6 == 0) goto L5e
            goto L76
        L5e:
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L69
            boolean r2 = r2.s()
            if (r2 == 0) goto L69
            goto L76
        L69:
            android.view.View r2 = r8.n(r11)
            if (r2 != 0) goto L70
            goto L76
        L70:
            androidx.recyclerview.widget.RecyclerView r3 = r8.f33548r
            androidx.recyclerview.widget.RecyclerView$D r5 = r3.N(r2)
        L76:
            if (r5 != 0) goto L7a
            goto Leb
        L7a:
            androidx.recyclerview.widget.RecyclerView r2 = r8.f33548r
            int r9 = r9.g(r2, r5)
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            int r2 = r2.getLayoutDirection()
            int r9 = androidx.recyclerview.widget.p.d.d(r9, r2)
            r2 = 65280(0xff00, float:9.1477E-41)
            r9 = r9 & r2
            int r9 = r9 >> 8
            if (r9 != 0) goto L93
            goto Leb
        L93:
            float r2 = r11.getX(r10)
            float r10 = r11.getY(r10)
            float r3 = r8.f33535d
            float r2 = r2 - r3
            float r3 = r8.f33536e
            float r10 = r10 - r3
            float r3 = java.lang.Math.abs(r2)
            float r4 = java.lang.Math.abs(r10)
            int r6 = r8.f33547q
            float r6 = (float) r6
            int r7 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r7 >= 0) goto Lb5
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 >= 0) goto Lb5
            goto Leb
        Lb5:
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            r4 = 0
            if (r3 <= 0) goto Lcc
            int r10 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r10 >= 0) goto Lc3
            r10 = r9 & 4
            if (r10 != 0) goto Lc3
            goto Leb
        Lc3:
            int r10 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r10 <= 0) goto Ldd
            r9 = r9 & 8
            if (r9 != 0) goto Ldd
            goto Leb
        Lcc:
            int r2 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r2 >= 0) goto Ld5
            r2 = r9 & 1
            if (r2 != 0) goto Ld5
            goto Leb
        Ld5:
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 <= 0) goto Ldd
            r9 = r9 & r1
            if (r9 != 0) goto Ldd
            goto Leb
        Ldd:
            r8.f33540i = r4
            r8.f33539h = r4
            r9 = 0
            int r9 = r11.getPointerId(r9)
            r8.l = r9
            r8.s(r5, r0)
        Leb:
            return
    }

    public final int l(androidx.recyclerview.widget.RecyclerView.D r9, int r10) {
            r8 = this;
            r0 = r10 & 3
            if (r0 == 0) goto L72
            float r0 = r8.f33540i
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r2 = 1
            r3 = 2
            if (r0 <= 0) goto Lf
            r0 = r3
            goto L10
        Lf:
            r0 = r2
        L10:
            android.view.VelocityTracker r4 = r8.f33550t
            androidx.recyclerview.widget.p$d r5 = r8.f33543m
            if (r4 == 0) goto L58
            int r6 = r8.l
            r7 = -1
            if (r6 <= r7) goto L58
            float r6 = r8.f33538g
            float r6 = r5.j(r6)
            r7 = 1000(0x3e8, float:1.401E-42)
            r4.computeCurrentVelocity(r7, r6)
            android.view.VelocityTracker r4 = r8.f33550t
            int r6 = r8.l
            float r4 = r4.getXVelocity(r6)
            android.view.VelocityTracker r6 = r8.f33550t
            int r7 = r8.l
            float r6 = r6.getYVelocity(r7)
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 <= 0) goto L3b
            r2 = r3
        L3b:
            float r1 = java.lang.Math.abs(r6)
            r3 = r2 & r10
            if (r3 == 0) goto L58
            if (r2 != r0) goto L58
            float r3 = r8.f33537f
            float r3 = r5.h(r3)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 < 0) goto L58
            float r3 = java.lang.Math.abs(r4)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L58
            return r2
        L58:
            androidx.recyclerview.widget.RecyclerView r1 = r8.f33548r
            int r1 = r1.getHeight()
            float r1 = (float) r1
            float r9 = r5.i(r9)
            float r9 = r9 * r1
            r10 = r10 & r0
            if (r10 == 0) goto L72
            float r8 = r8.f33540i
            float r8 = java.lang.Math.abs(r8)
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 <= 0) goto L72
            return r0
        L72:
            r8 = 0
            return r8
    }

    public final void m(androidx.recyclerview.widget.RecyclerView.D r4, boolean r5) {
            r3 = this;
            java.util.ArrayList r3 = r3.f33546p
            int r0 = r3.size()
            int r0 = r0 + (-1)
        L8:
            if (r0 < 0) goto L29
            java.lang.Object r1 = r3.get(r0)
            androidx.recyclerview.widget.p$f r1 = (androidx.recyclerview.widget.p.f) r1
            androidx.recyclerview.widget.RecyclerView$D r2 = r1.f33570e
            if (r2 != r4) goto L26
            boolean r4 = r1.l
            r4 = r4 | r5
            r1.l = r4
            boolean r4 = r1.f33576x
            if (r4 != 0) goto L22
            android.animation.ValueAnimator r4 = r1.f33572g
            r4.cancel()
        L22:
            r3.remove(r0)
            return
        L26:
            int r0 = r0 + (-1)
            goto L8
        L29:
            return
    }

    public final android.view.View n(android.view.MotionEvent r7) {
            r6 = this;
            float r0 = r7.getX()
            float r7 = r7.getY()
            androidx.recyclerview.widget.RecyclerView$D r1 = r6.f33534c
            if (r1 == 0) goto L1f
            float r2 = r6.f33541j
            float r3 = r6.f33539h
            float r2 = r2 + r3
            float r3 = r6.f33542k
            float r4 = r6.f33540i
            float r3 = r3 + r4
            android.view.View r1 = r1.f33215a
            boolean r2 = p(r1, r0, r7, r2, r3)
            if (r2 == 0) goto L1f
            return r1
        L1f:
            java.util.ArrayList r1 = r6.f33546p
            int r2 = r1.size()
            int r2 = r2 + (-1)
        L27:
            if (r2 < 0) goto L41
            java.lang.Object r3 = r1.get(r2)
            androidx.recyclerview.widget.p$f r3 = (androidx.recyclerview.widget.p.f) r3
            androidx.recyclerview.widget.RecyclerView$D r4 = r3.f33570e
            android.view.View r4 = r4.f33215a
            float r5 = r3.f33574j
            float r3 = r3.f33575k
            boolean r3 = p(r4, r0, r7, r5, r3)
            if (r3 == 0) goto L3e
            return r4
        L3e:
            int r2 = r2 + (-1)
            goto L27
        L41:
            androidx.recyclerview.widget.RecyclerView r6 = r6.f33548r
            android.view.View r6 = r6.E(r0, r7)
            return r6
    }

    public final void o(float[] r4) {
            r3 = this;
            int r0 = r3.f33545o
            r0 = r0 & 12
            r1 = 0
            if (r0 == 0) goto L19
            float r0 = r3.f33541j
            float r2 = r3.f33539h
            float r0 = r0 + r2
            androidx.recyclerview.widget.RecyclerView$D r2 = r3.f33534c
            android.view.View r2 = r2.f33215a
            int r2 = r2.getLeft()
            float r2 = (float) r2
            float r0 = r0 - r2
            r4[r1] = r0
            goto L23
        L19:
            androidx.recyclerview.widget.RecyclerView$D r0 = r3.f33534c
            android.view.View r0 = r0.f33215a
            float r0 = r0.getTranslationX()
            r4[r1] = r0
        L23:
            int r0 = r3.f33545o
            r0 = r0 & 3
            r1 = 1
            if (r0 == 0) goto L3c
            float r0 = r3.f33542k
            float r2 = r3.f33540i
            float r0 = r0 + r2
            androidx.recyclerview.widget.RecyclerView$D r3 = r3.f33534c
            android.view.View r3 = r3.f33215a
            int r3 = r3.getTop()
            float r3 = (float) r3
            float r0 = r0 - r3
            r4[r1] = r0
            return
        L3c:
            androidx.recyclerview.widget.RecyclerView$D r3 = r3.f33534c
            android.view.View r3 = r3.f33215a
            float r3 = r3.getTranslationY()
            r4[r1] = r3
            return
    }

    public final void q(androidx.recyclerview.widget.RecyclerView.D r24) {
            r23 = this;
            r0 = r23
            r2 = r24
            androidx.recyclerview.widget.RecyclerView r1 = r0.f33548r
            boolean r1 = r1.isLayoutRequested()
            if (r1 == 0) goto Le
            goto L179
        Le:
            int r1 = r0.f33544n
            r3 = 2
            if (r1 == r3) goto L15
            goto L179
        L15:
            androidx.recyclerview.widget.p$d r1 = r0.f33543m
            r1.f(r2)
            float r4 = r0.f33541j
            float r5 = r0.f33539h
            float r4 = r4 + r5
            int r6 = (int) r4
            float r4 = r0.f33542k
            float r5 = r0.f33540i
            float r4 = r4 + r5
            int r7 = (int) r4
            android.view.View r4 = r2.f33215a
            int r4 = r4.getTop()
            int r4 = r7 - r4
            int r4 = java.lang.Math.abs(r4)
            float r4 = (float) r4
            android.view.View r5 = r2.f33215a
            int r8 = r5.getHeight()
            float r8 = (float) r8
            r9 = 1056964608(0x3f000000, float:0.5)
            float r8 = r8 * r9
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 >= 0) goto L58
            int r4 = r5.getLeft()
            int r4 = r6 - r4
            int r4 = java.lang.Math.abs(r4)
            float r4 = (float) r4
            int r8 = r5.getWidth()
            float r8 = (float) r8
            float r8 = r8 * r9
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 >= 0) goto L58
            goto L179
        L58:
            java.util.ArrayList r4 = r0.f33551u
            if (r4 != 0) goto L6b
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r0.f33551u = r4
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r0.f33552v = r4
            goto L73
        L6b:
            r4.clear()
            java.util.ArrayList r4 = r0.f33552v
            r4.clear()
        L73:
            float r4 = r0.f33541j
            float r8 = r0.f33539h
            float r4 = r4 + r8
            int r4 = java.lang.Math.round(r4)
            float r8 = r0.f33542k
            float r9 = r0.f33540i
            float r8 = r8 + r9
            int r8 = java.lang.Math.round(r8)
            int r9 = r5.getWidth()
            int r9 = r9 + r4
            int r10 = r5.getHeight()
            int r10 = r10 + r8
            int r11 = r4 + r9
            int r11 = r11 / r3
            int r12 = r8 + r10
            int r12 = r12 / r3
            androidx.recyclerview.widget.RecyclerView r13 = r0.f33548r
            androidx.recyclerview.widget.RecyclerView$n r13 = r13.getLayoutManager()
            int r14 = r13.J()
            r16 = r3
            r3 = 0
        La2:
            if (r3 >= r14) goto L143
            android.view.View r15 = r13.I(r3)
            if (r15 != r5) goto Lb4
            r17 = r3
        Lac:
            r18 = r4
            r19 = r5
        Lb0:
            r20 = r8
            goto L139
        Lb4:
            r17 = r3
            int r3 = r15.getBottom()
            if (r3 < r8) goto Lac
            int r3 = r15.getTop()
            if (r3 > r10) goto Lac
            int r3 = r15.getRight()
            if (r3 < r4) goto Lac
            int r3 = r15.getLeft()
            if (r3 <= r9) goto Lcf
            goto Lac
        Lcf:
            androidx.recyclerview.widget.RecyclerView r3 = r0.f33548r
            androidx.recyclerview.widget.RecyclerView$D r3 = r3.N(r15)
            r18 = r4
            androidx.recyclerview.widget.RecyclerView r4 = r0.f33548r
            r19 = r5
            androidx.recyclerview.widget.RecyclerView$D r5 = r0.f33534c
            boolean r4 = r1.a(r4, r5, r3)
            if (r4 == 0) goto Lb0
            int r4 = r15.getLeft()
            int r5 = r15.getRight()
            int r5 = r5 + r4
            int r5 = r5 / 2
            int r4 = r11 - r5
            int r4 = java.lang.Math.abs(r4)
            int r5 = r15.getTop()
            int r15 = r15.getBottom()
            int r15 = r15 + r5
            int r15 = r15 / 2
            int r5 = r12 - r15
            int r5 = java.lang.Math.abs(r5)
            int r4 = r4 * r4
            int r5 = r5 * r5
            int r5 = r5 + r4
            java.util.ArrayList r4 = r0.f33551u
            int r4 = r4.size()
            r20 = r8
            r8 = 0
            r15 = 0
        L112:
            if (r15 >= r4) goto L12b
            r21 = r4
            java.util.ArrayList r4 = r0.f33552v
            java.lang.Object r4 = r4.get(r15)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            if (r5 <= r4) goto L12b
            int r8 = r8 + 1
            int r15 = r15 + 1
            r4 = r21
            goto L112
        L12b:
            java.util.ArrayList r4 = r0.f33551u
            r4.add(r8, r3)
            java.util.ArrayList r3 = r0.f33552v
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            r3.add(r8, r4)
        L139:
            int r3 = r17 + 1
            r4 = r18
            r5 = r19
            r8 = r20
            goto La2
        L143:
            java.util.ArrayList r3 = r0.f33551u
            int r4 = r3.size()
            if (r4 != 0) goto L14c
            goto L179
        L14c:
            androidx.recyclerview.widget.RecyclerView$D r4 = r1.b(r2, r3, r6, r7)
            if (r4 != 0) goto L15d
            java.util.ArrayList r1 = r0.f33551u
            r1.clear()
            java.util.ArrayList r0 = r0.f33552v
            r0.clear()
            return
        L15d:
            int r5 = r4.b()
            int r3 = r2.b()
            androidx.recyclerview.widget.RecyclerView r8 = r0.f33548r
            boolean r1 = r1.q(r8, r2, r4)
            if (r1 == 0) goto L179
            androidx.recyclerview.widget.p$d r1 = r0.f33543m
            androidx.recyclerview.widget.RecyclerView r0 = r0.f33548r
            r22 = r1
            r1 = r0
            r0 = r22
            r0.r(r1, r2, r3, r4, r5, r6, r7)
        L179:
            return
    }

    public final void r(android.view.View r2) {
            r1 = this;
            android.view.View r0 = r1.w
            if (r2 != r0) goto L7
            r2 = 0
            r1.w = r2
        L7:
            return
    }

    public final void s(androidx.recyclerview.widget.RecyclerView.D r22, int r23) {
            r21 = this;
            r1 = r21
            r10 = r22
            r11 = r23
            r12 = 8
            androidx.recyclerview.widget.RecyclerView$D r0 = r1.f33534c
            if (r10 != r0) goto L11
            int r0 = r1.f33544n
            if (r11 != r0) goto L11
            return
        L11:
            r2 = -9223372036854775808
            r1.f33531B = r2
            int r3 = r1.f33544n
            r13 = 1
            r1.m(r10, r13)
            r1.f33544n = r11
            r14 = 2
            if (r11 != r14) goto L2f
            if (r10 == 0) goto L27
            android.view.View r0 = r10.f33215a
            r1.w = r0
            goto L2f
        L27:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Must pass a ViewHolder when dragging"
            r0.<init>(r1)
            throw r0
        L2f:
            int r0 = r11 * 8
            int r0 = r0 + r12
            int r0 = r13 << r0
            int r15 = r0 + (-1)
            androidx.recyclerview.widget.RecyclerView$D r2 = r1.f33534c
            androidx.recyclerview.widget.p$d r0 = r1.f33543m
            if (r2 == 0) goto L15a
            android.view.View r5 = r2.f33215a
            android.view.ViewParent r6 = r5.getParent()
            r7 = 0
            if (r6 == 0) goto L148
            if (r3 != r14) goto L49
        L47:
            r8 = 0
            goto Laf
        L49:
            int r5 = r1.f33544n
            if (r5 != r14) goto L4e
            goto L47
        L4e:
            androidx.recyclerview.widget.RecyclerView r5 = r1.f33548r
            int r5 = r0.g(r5, r2)
            androidx.recyclerview.widget.RecyclerView r6 = r1.f33548r
            java.util.WeakHashMap<android.view.View, x2.Q> r8 = p468x2.E.f82782a
            int r6 = r6.getLayoutDirection()
            int r6 = androidx.recyclerview.widget.p.d.d(r5, r6)
            r8 = 65280(0xff00, float:9.1477E-41)
            r6 = r6 & r8
            int r6 = r6 >> r12
            if (r6 != 0) goto L68
            goto L47
        L68:
            r5 = r5 & r8
            int r5 = r5 >> r12
            float r8 = r1.f33539h
            float r8 = java.lang.Math.abs(r8)
            float r9 = r1.f33540i
            float r9 = java.lang.Math.abs(r9)
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 <= 0) goto L95
            int r8 = r1.j(r2, r6)
            if (r8 <= 0) goto L8e
            r5 = r5 & r8
            if (r5 != 0) goto Laf
            androidx.recyclerview.widget.RecyclerView r5 = r1.f33548r
            int r5 = r5.getLayoutDirection()
            int r8 = androidx.recyclerview.widget.p.d.e(r8, r5)
            goto Laf
        L8e:
            int r8 = r1.l(r2, r6)
            if (r8 <= 0) goto L47
            goto Laf
        L95:
            int r8 = r1.l(r2, r6)
            if (r8 <= 0) goto L9c
            goto Laf
        L9c:
            int r8 = r1.j(r2, r6)
            if (r8 <= 0) goto L47
            r5 = r5 & r8
            if (r5 != 0) goto Laf
            androidx.recyclerview.widget.RecyclerView r5 = r1.f33548r
            int r5 = r5.getLayoutDirection()
            int r8 = androidx.recyclerview.widget.p.d.e(r8, r5)
        Laf:
            android.view.VelocityTracker r5 = r1.f33550t
            if (r5 == 0) goto Lb8
            r5.recycle()
            r1.f33550t = r7
        Lb8:
            r5 = 4
            r6 = 0
            if (r8 == r13) goto Le3
            if (r8 == r14) goto Le3
            if (r8 == r5) goto Lcf
            if (r8 == r12) goto Lcf
            r9 = 16
            if (r8 == r9) goto Lcf
            r9 = 32
            if (r8 == r9) goto Lcf
            r4 = r7
            r16 = 0
            r7 = r6
            goto Lf8
        Lcf:
            float r9 = r1.f33539h
            float r9 = java.lang.Math.signum(r9)
            r16 = 0
            androidx.recyclerview.widget.RecyclerView r4 = r1.f33548r
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r9 = r9 * r4
            r4 = r7
            r7 = r6
            r6 = r9
            goto Lf8
        Le3:
            r16 = 0
            float r4 = r1.f33540i
            float r4 = java.lang.Math.signum(r4)
            androidx.recyclerview.widget.RecyclerView r9 = r1.f33548r
            int r9 = r9.getHeight()
            float r9 = (float) r9
            float r4 = r4 * r9
            r20 = r7
            r7 = r4
            r4 = r20
        Lf8:
            if (r3 != r14) goto Lfc
            r5 = r12
            goto Lff
        Lfc:
            if (r8 <= 0) goto Lff
            r5 = r14
        Lff:
            float[] r9 = r1.f33533b
            r1.o(r9)
            r17 = r4
            r4 = r9[r16]
            r9 = r9[r13]
            r18 = r0
            androidx.recyclerview.widget.p$c r0 = new androidx.recyclerview.widget.p$c
            r19 = r5
            r5 = r9
            r9 = r2
            r13 = r16
            r14 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            androidx.recyclerview.widget.RecyclerView r3 = r1.f33548r
            r18.getClass()
            androidx.recyclerview.widget.RecyclerView$k r3 = r3.getItemAnimator()
            if (r3 != 0) goto L12c
            if (r14 != r12) goto L129
            r3 = 200(0xc8, double:9.9E-322)
            goto L133
        L129:
            r3 = 250(0xfa, double:1.235E-321)
            goto L133
        L12c:
            if (r14 != r12) goto L131
            long r3 = r3.f33244e
            goto L133
        L131:
            long r3 = r3.f33243d
        L133:
            android.animation.ValueAnimator r5 = r0.f33572g
            r5.setDuration(r3)
            java.util.ArrayList r3 = r1.f33546p
            r3.add(r0)
            r2.p(r13)
            r5.start()
            r3 = r18
            r4 = 1
        L146:
            r0 = 0
            goto L157
        L148:
            r18 = r0
            r13 = 0
            r1.r(r5)
            androidx.recyclerview.widget.RecyclerView r0 = r1.f33548r
            r3 = r18
            r3.c(r0, r2)
            r4 = r13
            goto L146
        L157:
            r1.f33534c = r0
            goto L15d
        L15a:
            r3 = r0
            r13 = 0
            r4 = r13
        L15d:
            if (r10 == 0) goto L18e
            androidx.recyclerview.widget.RecyclerView r0 = r1.f33548r
            int r2 = r3.g(r0, r10)
            java.util.WeakHashMap<android.view.View, x2.Q> r5 = p468x2.E.f82782a
            int r0 = r0.getLayoutDirection()
            int r0 = androidx.recyclerview.widget.p.d.d(r2, r0)
            r0 = r0 & r15
            int r2 = r1.f33544n
            int r2 = r2 * r12
            int r0 = r0 >> r2
            r1.f33545o = r0
            android.view.View r0 = r10.f33215a
            int r2 = r0.getLeft()
            float r2 = (float) r2
            r1.f33541j = r2
            int r2 = r0.getTop()
            float r2 = (float) r2
            r1.f33542k = r2
            r1.f33534c = r10
            r2 = 2
            if (r11 != r2) goto L18e
            r0.performHapticFeedback(r13)
        L18e:
            androidx.recyclerview.widget.RecyclerView r0 = r1.f33548r
            android.view.ViewParent r0 = r0.getParent()
            if (r0 == 0) goto L19e
            androidx.recyclerview.widget.RecyclerView$D r2 = r1.f33534c
            if (r2 == 0) goto L19b
            r13 = 1
        L19b:
            r0.requestDisallowInterceptTouchEvent(r13)
        L19e:
            if (r4 != 0) goto L1a9
            androidx.recyclerview.widget.RecyclerView r0 = r1.f33548r
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            r2 = 1
            r0.f33256f = r2
        L1a9:
            androidx.recyclerview.widget.RecyclerView$D r0 = r1.f33534c
            int r2 = r1.f33544n
            r3.s(r0, r2)
            androidx.recyclerview.widget.RecyclerView r0 = r1.f33548r
            r0.invalidate()
            return
    }

    public final void t(androidx.recyclerview.widget.RecyclerView.D r4) {
            r3 = this;
            androidx.recyclerview.widget.p$d r0 = r3.f33543m
            androidx.recyclerview.widget.RecyclerView r1 = r3.f33548r
            int r0 = r0.g(r1, r4)
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            int r1 = r1.getLayoutDirection()
            int r0 = androidx.recyclerview.widget.p.d.d(r0, r1)
            r1 = 16711680(0xff0000, float:2.3418052E-38)
            r0 = r0 & r1
            if (r0 == 0) goto L38
            android.view.View r0 = r4.f33215a
            android.view.ViewParent r0 = r0.getParent()
            androidx.recyclerview.widget.RecyclerView r1 = r3.f33548r
            if (r0 == r1) goto L22
            return
        L22:
            android.view.VelocityTracker r0 = r3.f33550t
            if (r0 == 0) goto L29
            r0.recycle()
        L29:
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r3.f33550t = r0
            r0 = 0
            r3.f33540i = r0
            r3.f33539h = r0
            r0 = 2
            r3.s(r4, r0)
        L38:
            return
    }

    public final void u(int r2, int r3, android.view.MotionEvent r4) {
            r1 = this;
            float r0 = r4.getX(r3)
            float r3 = r4.getY(r3)
            float r4 = r1.f33535d
            float r0 = r0 - r4
            r1.f33539h = r0
            float r4 = r1.f33536e
            float r3 = r3 - r4
            r1.f33540i = r3
            r3 = r2 & 4
            r4 = 0
            if (r3 != 0) goto L1d
            float r3 = java.lang.Math.max(r4, r0)
            r1.f33539h = r3
        L1d:
            r3 = r2 & 8
            if (r3 != 0) goto L29
            float r3 = r1.f33539h
            float r3 = java.lang.Math.min(r4, r3)
            r1.f33539h = r3
        L29:
            r3 = r2 & 1
            if (r3 != 0) goto L35
            float r3 = r1.f33540i
            float r3 = java.lang.Math.max(r4, r3)
            r1.f33540i = r3
        L35:
            r2 = r2 & 2
            if (r2 != 0) goto L41
            float r2 = r1.f33540i
            float r2 = java.lang.Math.min(r4, r2)
            r1.f33540i = r2
        L41:
            return
    }
}
