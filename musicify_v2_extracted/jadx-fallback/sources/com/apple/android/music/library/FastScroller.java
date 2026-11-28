package com.apple.android.music.library;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class FastScroller extends android.widget.LinearLayout {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static boolean f43640H = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.view.View f43641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.view.View f43642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.view.View f43643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f43644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.library.FastScroller.d f43645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f43646f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.Vector<N6.k> f43647g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.HashMap f43648h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.view.GestureDetector f43649j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.String f43650k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f43651x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p120f9.b f43652y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.FastScroller f43653a;

        public a(com.apple.android.music.library.FastScroller r1) {
                r0 = this;
                r0.<init>()
                r0.f43653a = r1
                return
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(android.view.View r1, android.view.MotionEvent r2) {
                r0 = this;
                com.apple.android.music.library.FastScroller r0 = r0.f43653a
                android.view.GestureDetector r0 = r0.f43649j
                boolean r0 = r0.onTouchEvent(r2)
                if (r0 != 0) goto L14
                int r1 = r2.getAction()
                r2 = 1
                if (r1 != r2) goto L14
                r1 = 0
                com.apple.android.music.library.FastScroller.f43640H = r1
            L14:
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.view.View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.FastScroller f43654a;

        public b(com.apple.android.music.library.FastScroller r1) {
                r0 = this;
                r0.<init>()
                r0.f43654a = r1
                return
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(android.view.View r2, android.view.MotionEvent r3) {
                r1 = this;
                int r2 = r3.getActionMasked()
                r0 = 0
                if (r2 == 0) goto L8
                goto L25
            L8:
                r2 = 1
                com.apple.android.music.library.FastScroller.f43640H = r2
                r3.getY()
                com.apple.android.music.library.FastScroller r1 = r1.f43654a
                r1.getClass()
                com.apple.android.music.library.FastScroller.c(r1)
                android.view.View r3 = r1.f43643c
                int r3 = r3.getVisibility()
                if (r3 == 0) goto L23
                android.view.View r3 = r1.f43643c
                r3.setVisibility(r0)
            L23:
                r1.l = r2
            L25:
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends android.view.GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.FastScroller f43655a;

        public c(com.apple.android.music.library.FastScroller r1) {
                r0 = this;
                r0.f43655a = r1
                r0.<init>()
                return
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(android.view.MotionEvent r1, android.view.MotionEvent r2, float r3, float r4) {
                r0 = this;
                com.apple.android.music.library.FastScroller r0 = r0.f43655a
                r0.getClass()
                float r1 = r2.getY()
                com.apple.android.music.library.FastScroller.a(r0, r1)
                float r1 = r2.getY()
                com.apple.android.music.library.FastScroller.b(r0, r1)
                com.apple.android.music.library.FastScroller.c(r0)
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends androidx.recyclerview.widget.RecyclerView.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.recyclerview.widget.RecyclerView f43656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.apple.android.music.library.FastScroller f43657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f43658c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final android.os.Handler f43659d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f43660e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final com.apple.android.music.library.FastScroller.d.a f43661f;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.library.FastScroller.d f43662a;

            public a(com.apple.android.music.library.FastScroller.d r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f43662a = r1
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r2 = this;
                    com.apple.android.music.library.FastScroller$d r0 = r2.f43662a
                    android.os.Handler r1 = r0.f43659d
                    r1.removeCallbacks(r2)
                    com.apple.android.music.library.FastScroller r2 = r0.f43657b
                    r0 = 8
                    r2.setVisibility(r0)
                    return
            }
        }

        public d(androidx.recyclerview.widget.RecyclerView r2, com.apple.android.music.library.FastScroller r3) {
                r1 = this;
                r1.<init>()
                android.os.Handler r0 = new android.os.Handler
                r0.<init>()
                r1.f43659d = r0
                r0 = 0
                r1.f43660e = r0
                com.apple.android.music.library.FastScroller$d$a r0 = new com.apple.android.music.library.FastScroller$d$a
                r0.<init>(r1)
                r1.f43661f = r0
                r1.f43656a = r2
                r1.f43657b = r3
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void a(androidx.recyclerview.widget.RecyclerView r4, int r5) {
                r3 = this;
                r4 = 1
                r3.f43660e = r4
                com.apple.android.music.library.FastScroller$d$a r4 = r3.f43661f
                android.os.Handler r0 = r3.f43659d
                if (r5 != 0) goto Lf
                r1 = 1200(0x4b0, double:5.93E-321)
                r0.postDelayed(r4, r1)
                return
            Lf:
                r0.removeCallbacks(r4)
                com.apple.android.music.library.FastScroller r3 = r3.f43657b
                boolean r4 = r3.isActivated()
                if (r4 == 0) goto L1e
                r4 = 0
                r3.setVisibility(r4)
            L1e:
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void c(androidx.recyclerview.widget.RecyclerView r4, int r5, int r6) {
                r3 = this;
                com.apple.android.music.library.FastScroller r4 = r3.f43657b
                boolean r5 = r4.f43651x
                if (r5 != 0) goto L64
                boolean r5 = r3.f43660e
                if (r5 != 0) goto Lb
                goto L64
            Lb:
                boolean r5 = r4.isActivated()
                r6 = 0
                if (r5 == 0) goto L15
                r4.setVisibility(r6)
            L15:
                android.view.View r5 = r4.getScrollBase()
                r5.setVisibility(r6)
                android.view.View r5 = r4.getBubble()
                r5.setVisibility(r6)
                androidx.recyclerview.widget.RecyclerView r5 = r3.f43656a
                android.view.View r0 = r5.getChildAt(r6)
                int r0 = androidx.recyclerview.widget.RecyclerView.M(r0)
                int r1 = r5.getChildCount()
                int r1 = r1 + r0
                androidx.recyclerview.widget.RecyclerView$f r5 = r5.getAdapter()
                int r5 = r5.d()
                if (r0 != 0) goto L3e
                r0 = r6
                goto L43
            L3e:
                int r2 = r5 + (-1)
                if (r1 != r2) goto L43
                r0 = r2
            L43:
                float r0 = (float) r0
                float r5 = (float) r5
                float r0 = r0 / r5
                boolean r5 = com.apple.android.music.library.FastScroller.f43640H
                if (r5 != 0) goto L5a
                int r3 = r3.f43658c
                float r3 = (float) r3
                float r3 = r3 * r0
                com.apple.android.music.library.FastScroller.a(r4, r3)
                android.view.View r3 = r4.getScrollBase()
                r4 = 4
                r3.setVisibility(r4)
                return
            L5a:
                com.apple.android.music.library.FastScroller.c(r4)
                android.view.View r3 = r4.getScrollBase()
                r3.setVisibility(r6)
            L64:
                return
        }
    }

    public FastScroller(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r0.f43648h = r2
            r2 = 0
            r0.f43651x = r2
            r0.f(r1)
            return
    }

    public FastScroller(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r0.f43648h = r2
            r2 = 0
            r0.f43651x = r2
            r0.f(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void a(com.apple.android.music.library.FastScroller r0, float r1) {
            r0.setPosition(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void b(com.apple.android.music.library.FastScroller r0, float r1) {
            r0.setRecyclerViewPosition(r1)
            return
    }

    public static void c(com.apple.android.music.library.FastScroller r9) {
            r0 = 0
            r1 = 2
            java.util.Vector<N6.k> r2 = r9.f43647g
            if (r2 == 0) goto L77
            int r2 = r2.size()
            if (r2 <= 0) goto L77
            android.view.View r2 = r9.f43642b
            int r2 = r2.getVisibility()
            if (r2 == 0) goto L77
            android.animation.AnimatorSet r2 = new android.animation.AnimatorSet
            r2.<init>()
            android.view.View r3 = r9.f43642b
            int r4 = r3.getWidth()
            float r4 = (float) r4
            r3.setPivotX(r4)
            android.view.View r3 = r9.f43642b
            int r4 = r3.getHeight()
            float r4 = (float) r4
            r3.setPivotY(r4)
            android.view.View r3 = r9.f43642b
            r3.setVisibility(r0)
            android.view.View r3 = r9.f43642b
            float[] r4 = new float[r1]
            r4 = {x0078: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            java.lang.String r5 = "scaleX"
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r3, r5, r4)
            r4 = 100
            android.animation.ObjectAnimator r3 = r3.setDuration(r4)
            android.view.View r6 = r9.f43642b
            java.lang.String r7 = "scaleY"
            float[] r8 = new float[r1]
            r8 = {x0080: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofFloat(r6, r7, r8)
            android.animation.ObjectAnimator r6 = r6.setDuration(r4)
            android.view.View r9 = r9.f43642b
            java.lang.String r7 = "alpha"
            float[] r8 = new float[r1]
            r8 = {x0088: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ObjectAnimator r9 = android.animation.ObjectAnimator.ofFloat(r9, r7, r8)
            android.animation.ObjectAnimator r9 = r9.setDuration(r4)
            r4 = 3
            android.animation.Animator[] r4 = new android.animation.Animator[r4]
            r4[r0] = r3
            r0 = 1
            r4[r0] = r6
            r4[r1] = r9
            r2.playTogether(r4)
            r2.start()
        L77:
            return
    }

    private void setPosition(float r5) {
            r4 = this;
            int r0 = r4.f43646f
            if (r0 == 0) goto L8e
            float r0 = (float) r0
            float r5 = r5 / r0
            android.view.View r0 = r4.f43641a
            int r0 = r0.getHeight()
            android.view.View r1 = r4.f43641a
            r2 = 0
            r1.setVisibility(r2)
            int r1 = r4.f43646f
            int r1 = r1 - r0
            float r0 = (float) r1
            float r0 = r0 * r5
            int r0 = (int) r0
            int r0 = java.lang.Math.max(r2, r0)
            int r0 = java.lang.Math.min(r0, r1)
            float r0 = (float) r0
            android.view.View r1 = r4.f43641a
            r1.setY(r0)
            android.view.View r0 = r4.f43642b
            int r0 = r0.getHeight()
            android.view.View r1 = r4.f43642b
            int r3 = r4.f43646f
            int r3 = r3 - r0
            float r0 = (float) r3
            float r0 = r0 * r5
            int r0 = (int) r0
            int r0 = java.lang.Math.max(r2, r0)
            int r0 = java.lang.Math.min(r0, r3)
            float r0 = (float) r0
            r1.setY(r0)
            boolean r0 = com.apple.android.music.library.FastScroller.f43640H
            r1 = 4
            if (r0 != 0) goto L4a
            android.view.View r0 = r4.f43642b
            r0.setVisibility(r1)
        L4a:
            java.util.Vector<N6.k> r0 = r4.f43647g
            if (r0 == 0) goto L89
            int r0 = r0.size()
            if (r0 <= 0) goto L89
            boolean r0 = com.apple.android.music.library.FastScroller.f43640H
            if (r0 == 0) goto L8e
            java.util.Vector<N6.k> r0 = r4.f43647g
            if (r0 != 0) goto L5e
            r5 = r2
            goto L68
        L5e:
            int r0 = r0.size()
            int r0 = r0 + (-1)
            int r5 = r4.e(r5, r2, r0)
        L68:
            java.util.Vector<N6.k> r0 = r4.f43647g
            java.lang.Object r5 = r0.get(r5)
            N6.k r5 = (N6.k) r5
            java.lang.String r5 = r5.f13203a
            java.lang.String r0 = r4.f43650k
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L83
            r4.f43650k = r5
            android.view.View r0 = r4.f43642b
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0.setText(r5)
        L83:
            android.view.View r4 = r4.f43642b
            r4.setVisibility(r2)
            return
        L89:
            android.view.View r4 = r4.f43642b
            r4.setVisibility(r1)
        L8e:
            return
    }

    private void setRecyclerViewPosition(float r5) {
            r4 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r4.f43644d
            if (r0 == 0) goto L48
            androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
            int r0 = r0.d()
            android.view.View r1 = r4.f43641a
            float r1 = r1.getY()
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 > 0) goto L18
            goto L35
        L18:
            android.view.View r1 = r4.f43641a
            float r1 = r1.getY()
            android.view.View r2 = r4.f43641a
            int r2 = r2.getHeight()
            float r2 = (float) r2
            float r1 = r1 + r2
            int r2 = r4.f43646f
            int r3 = r2 + (-5)
            float r3 = (float) r3
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto L32
            r2 = 1065353216(0x3f800000, float:1.0)
            goto L35
        L32:
            float r1 = (float) r2
            float r2 = r5 / r1
        L35:
            int r5 = r0 + (-1)
            float r0 = (float) r0
            float r2 = r2 * r0
            int r0 = (int) r2
            r1 = 0
            int r0 = java.lang.Math.max(r1, r0)
            int r5 = java.lang.Math.min(r0, r5)
            androidx.recyclerview.widget.RecyclerView r4 = r4.f43644d
            r4.q0(r5)
        L48:
            return
    }

    public final void d() {
            r7 = this;
            f9.b r0 = r7.f43652y
            if (r0 != 0) goto L5
            goto L3a
        L5:
            int r0 = r0.getItemCount()
            r1 = 0
        La:
            java.util.Vector<N6.k> r2 = r7.f43647g
            int r2 = r2.size()
            if (r1 >= r2) goto L3a
            java.util.Vector<N6.k> r2 = r7.f43647g
            java.lang.Object r2 = r2.get(r1)
            N6.k r2 = (N6.k) r2
            java.util.Vector<N6.k> r3 = r7.f43647g
            java.lang.Object r3 = r3.get(r1)
            N6.k r3 = (N6.k) r3
            long r3 = r3.f13204b
            long r5 = r2.f13205c
            long r3 = r3 + r5
            float r2 = (float) r3
            float r3 = (float) r0
            float r2 = r2 / r3
            java.util.HashMap r3 = r7.f43648h
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r3.put(r4, r2)
            int r1 = r1 + 1
            goto La
        L3a:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(android.view.MotionEvent r5) {
            r4 = this;
            int r0 = r5.getAction()
            r1 = 3
            r2 = 1
            if (r0 == r1) goto L67
            int r0 = r5.getAction()
            if (r0 != r2) goto Lf
            goto L67
        Lf:
            int r0 = r5.getAction()
            r1 = 2
            if (r0 != r1) goto L20
            boolean r0 = r4.l
            if (r0 == 0) goto L20
            android.view.View r4 = r4.f43643c
            r4.dispatchTouchEvent(r5)
            return r2
        L20:
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131034134(0x7f050016, float:1.7678777E38)
            boolean r0 = r0.getBoolean(r1)
            int r1 = r5.getAction()
            if (r1 != 0) goto L62
            if (r0 != 0) goto L47
            float r1 = r5.getX()
            android.view.View r3 = r4.f43641a
            float r3 = r3.getX()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L57
        L47:
            if (r0 == 0) goto L62
            float r0 = r5.getX()
            android.view.View r1 = r4.f43641a
            float r1 = r1.getX()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L62
        L57:
            android.view.View r0 = r4.f43643c
            r0.dispatchTouchEvent(r5)
            android.view.View r4 = r4.f43641a
            r4.dispatchTouchEvent(r5)
            return r2
        L62:
            boolean r4 = super.dispatchTouchEvent(r5)
            return r4
        L67:
            android.view.View r5 = r4.f43642b
            r0 = 4
            r5.setVisibility(r0)
            r5 = 0
            r4.l = r5
            com.apple.android.music.library.FastScroller.f43640H = r5
            return r2
    }

    public final int e(float r7, int r8, int r9) {
            r6 = this;
            int r0 = r9 - r8
            java.util.HashMap r1 = r6.f43648h
            r2 = 1
            if (r0 > r2) goto L1b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r8)
            java.lang.Object r6 = r1.get(r6)
            java.lang.Float r6 = (java.lang.Float) r6
            float r6 = r6.floatValue()
            int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r6 >= 0) goto L1a
            return r8
        L1a:
            return r9
        L1b:
            int r0 = r8 + r9
            double r2 = (double) r0
            r4 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r2 = r2 / r4
            double r2 = java.lang.Math.ceil(r2)
            int r0 = (int) r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.Object r1 = r1.get(r2)
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 >= 0) goto L3d
            int r6 = r6.e(r7, r8, r0)
            return r6
        L3d:
            int r6 = r6.e(r7, r0, r9)
            return r6
    }

    public final void f(android.content.Context r3) {
            r2 = this;
            r0 = 1
            r2.setActivated(r0)
            r0 = 0
            r2.setOrientation(r0)
            r2.setClipChildren(r0)
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r3)
            r1 = 2131558956(0x7f0d022c, float:1.8743242E38)
            r0.inflate(r1, r2)
            r0 = 2131362774(0x7f0a03d6, float:1.8345338E38)
            android.view.View r0 = r2.findViewById(r0)
            r2.f43641a = r0
            r0 = 2131362775(0x7f0a03d7, float:1.834534E38)
            android.view.View r0 = r2.findViewById(r0)
            r2.f43642b = r0
            r0 = 2131364206(0x7f0a096e, float:1.8348243E38)
            android.view.View r0 = r2.findViewById(r0)
            r2.f43643c = r0
            android.view.GestureDetector r0 = new android.view.GestureDetector
            com.apple.android.music.library.FastScroller$c r1 = new com.apple.android.music.library.FastScroller$c
            r1.<init>(r2)
            r0.<init>(r3, r1)
            r2.f43649j = r0
            android.view.View r3 = r2.f43643c
            com.apple.android.music.library.FastScroller$a r0 = new com.apple.android.music.library.FastScroller$a
            r0.<init>(r2)
            r3.setOnTouchListener(r0)
            android.view.View r3 = r2.f43641a
            com.apple.android.music.library.FastScroller$b r0 = new com.apple.android.music.library.FastScroller$b
            r0.<init>(r2)
            r3.setOnTouchListener(r0)
            return
    }

    public android.view.View getBubble() {
            r0 = this;
            android.view.View r0 = r0.f43641a
            return r0
    }

    public android.view.View getHandle() {
            r0 = this;
            android.view.View r0 = r0.f43642b
            return r0
    }

    public android.view.View getScrollBase() {
            r0 = this;
            android.view.View r0 = r0.f43643c
            return r0
    }

    public com.apple.android.music.library.FastScroller.d getScrollListener() {
            r0 = this;
            com.apple.android.music.library.FastScroller$d r0 = r0.f43645e
            return r0
    }

    @Override // android.view.View
    public final void onSizeChanged(int r1, int r2, int r3, int r4) {
            r0 = this;
            super.onSizeChanged(r1, r2, r3, r4)
            r0.f43646f = r2
            com.apple.android.music.library.FastScroller$d r0 = r0.f43645e
            if (r0 == 0) goto Lb
            r0.f43658c = r2
        Lb:
            return
    }

    public void setDataSource(p120f9.b r1) {
            r0 = this;
            r0.f43652y = r1
            if (r1 == 0) goto L10
            com.apple.android.medialibrary.results.l r1 = r1.f58023c
            if (r1 == 0) goto Ld
            java.util.Vector r1 = r1.n()
            goto Le
        Ld:
            r1 = 0
        Le:
            r0.f43647g = r1
        L10:
            java.util.Vector<N6.k> r1 = r0.f43647g
            if (r1 == 0) goto L1d
            int r1 = r1.size()
            if (r1 <= 0) goto L1d
            r0.d()
        L1d:
            return
    }

    public void setRecyclerView(androidx.recyclerview.widget.RecyclerView r1) {
            r0 = this;
            r0.f43644d = r1
            return
    }

    public void setScrollListener(com.apple.android.music.library.FastScroller.d r1) {
            r0 = this;
            r0.f43645e = r1
            return
    }

    public void setSectionsData(java.util.Vector<N6.k> r1) {
            r0 = this;
            r0.f43647g = r1
            if (r1 == 0) goto Ld
            int r1 = r1.size()
            if (r1 <= 0) goto Ld
            r0.d()
        Ld:
            return
    }
}
