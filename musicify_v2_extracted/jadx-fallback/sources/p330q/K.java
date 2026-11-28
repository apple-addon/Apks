package p330q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class K implements p310p.f {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public q.K.d f68704H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public android.view.View f68705L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public android.widget.AdapterView.OnItemClickListener f68706M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public android.widget.AdapterView.OnItemSelectedListener f68707Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final q.K.g f68708T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final q.K.f f68709U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final q.K.e f68710V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final q.K.c f68711W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final android.os.Handler f68712X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final android.graphics.Rect f68713Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public android.graphics.Rect f68714Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f68715a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f68716a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.widget.ListAdapter f68717b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final p330q.C5738q f68718b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p330q.G f68719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f68720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f68722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f68723g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f68724h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f68725j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f68726k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f68727x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f68728y;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static int a(android.widget.PopupWindow r0, android.view.View r1, int r2, boolean r3) {
                int r0 = r0.getMaxAvailableHeight(r1, r2, r3)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static void a(android.widget.PopupWindow r0, android.graphics.Rect r1) {
                r0.setEpicenterBounds(r1)
                return
        }

        public static void b(android.widget.PopupWindow r0, boolean r1) {
                r0.setIsClippedToScreen(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p330q.K f68729a;

        public c(p330q.K r1) {
                r0 = this;
                r0.<init>()
                r0.f68729a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                q.K r1 = r1.f68729a
                q.G r1 = r1.f68719c
                if (r1 == 0) goto Ld
                r0 = 1
                r1.setListSelectionHidden(r0)
                r1.requestLayout()
            Ld:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends android.database.DataSetObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p330q.K f68730a;

        public d(p330q.K r1) {
                r0 = this;
                r0.f68730a = r1
                r0.<init>()
                return
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
                r1 = this;
                q.K r1 = r1.f68730a
                q.q r0 = r1.f68718b0
                boolean r0 = r0.isShowing()
                if (r0 == 0) goto Ld
                r1.a()
            Ld:
                return
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
                r0 = this;
                q.K r0 = r0.f68730a
                r0.dismiss()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements android.widget.AbsListView.OnScrollListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p330q.K f68731a;

        public e(p330q.K r1) {
                r0 = this;
                r0.<init>()
                r0.f68731a = r1
                return
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(android.widget.AbsListView r1, int r2, int r3, int r4) {
                r0 = this;
                return
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(android.widget.AbsListView r1, int r2) {
                r0 = this;
                r1 = 1
                if (r2 != r1) goto L21
                q.K r0 = r0.f68731a
                q.q r1 = r0.f68718b0
                int r1 = r1.getInputMethodMode()
                r2 = 2
                if (r1 != r2) goto Lf
                return
            Lf:
                q.q r1 = r0.f68718b0
                android.view.View r1 = r1.getContentView()
                if (r1 == 0) goto L21
                android.os.Handler r1 = r0.f68712X
                q.K$g r0 = r0.f68708T
                r1.removeCallbacks(r0)
                r0.run()
            L21:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements android.view.View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p330q.K f68732a;

        public f(p330q.K r1) {
                r0 = this;
                r0.<init>()
                r0.f68732a = r1
                return
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(android.view.View r3, android.view.MotionEvent r4) {
                r2 = this;
                int r3 = r4.getAction()
                float r0 = r4.getX()
                int r0 = (int) r0
                float r4 = r4.getY()
                int r4 = (int) r4
                q.K r2 = r2.f68732a
                if (r3 != 0) goto L3a
                q.q r1 = r2.f68718b0
                if (r1 == 0) goto L3a
                boolean r1 = r1.isShowing()
                if (r1 == 0) goto L3a
                if (r0 < 0) goto L3a
                q.q r1 = r2.f68718b0
                int r1 = r1.getWidth()
                if (r0 >= r1) goto L3a
                if (r4 < 0) goto L3a
                q.q r0 = r2.f68718b0
                int r0 = r0.getHeight()
                if (r4 >= r0) goto L3a
                android.os.Handler r3 = r2.f68712X
                q.K$g r2 = r2.f68708T
                r0 = 250(0xfa, double:1.235E-321)
                r3.postDelayed(r2, r0)
                goto L44
            L3a:
                r4 = 1
                if (r3 != r4) goto L44
                android.os.Handler r3 = r2.f68712X
                q.K$g r2 = r2.f68708T
                r3.removeCallbacks(r2)
            L44:
                r2 = 0
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p330q.K f68733a;

        public g(p330q.K r1) {
                r0 = this;
                r0.<init>()
                r0.f68733a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                q.K r2 = r2.f68733a
                q.G r0 = r2.f68719c
                if (r0 == 0) goto L2d
                boolean r0 = r0.isAttachedToWindow()
                if (r0 == 0) goto L2d
                q.G r0 = r2.f68719c
                int r0 = r0.getCount()
                q.G r1 = r2.f68719c
                int r1 = r1.getChildCount()
                if (r0 <= r1) goto L2d
                q.G r0 = r2.f68719c
                int r0 = r0.getChildCount()
                int r1 = r2.f68728y
                if (r0 > r1) goto L2d
                q.q r0 = r2.f68718b0
                r1 = 2
                r0.setInputMethodMode(r1)
                r2.a()
            L2d:
                return
        }
    }

    public K(android.content.Context r5, android.util.AttributeSet r6, int r7) {
            r4 = this;
            r4.<init>()
            r0 = -2
            r4.f68720d = r0
            r4.f68721e = r0
            r0 = 1002(0x3ea, float:1.404E-42)
            r4.f68724h = r0
            r0 = 0
            r4.f68727x = r0
            r1 = 2147483647(0x7fffffff, float:NaN)
            r4.f68728y = r1
            q.K$g r1 = new q.K$g
            r1.<init>(r4)
            r4.f68708T = r1
            q.K$f r1 = new q.K$f
            r1.<init>(r4)
            r4.f68709U = r1
            q.K$e r1 = new q.K$e
            r1.<init>(r4)
            r4.f68710V = r1
            q.K$c r1 = new q.K$c
            r1.<init>(r4)
            r4.f68711W = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r4.f68713Y = r1
            r4.f68715a = r5
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r2 = r5.getMainLooper()
            r1.<init>(r2)
            r4.f68712X = r1
            int[] r1 = p191j.a.f59958p
            android.content.res.TypedArray r1 = r5.obtainStyledAttributes(r6, r1, r7, r0)
            int r2 = r1.getDimensionPixelOffset(r0, r0)
            r4.f68722f = r2
            r2 = 1
            int r3 = r1.getDimensionPixelOffset(r2, r0)
            r4.f68723g = r3
            if (r3 == 0) goto L5b
            r4.f68725j = r2
        L5b:
            r1.recycle()
            q.q r1 = new q.q
            r1.<init>(r5, r6, r7, r0)
            int[] r3 = p191j.a.f59962t
            android.content.res.TypedArray r6 = r5.obtainStyledAttributes(r6, r3, r7, r0)
            r7 = 2
            boolean r3 = r6.hasValue(r7)
            if (r3 == 0) goto L77
            boolean r7 = r6.getBoolean(r7, r0)
            r1.setOverlapAnchor(r7)
        L77:
            boolean r7 = r6.hasValue(r0)
            if (r7 == 0) goto L88
            int r7 = r6.getResourceId(r0, r0)
            if (r7 == 0) goto L88
            android.graphics.drawable.Drawable r5 = Bj.a.f(r5, r7)
            goto L8c
        L88:
            android.graphics.drawable.Drawable r5 = r6.getDrawable(r0)
        L8c:
            r1.setBackgroundDrawable(r5)
            r6.recycle()
            r4.f68718b0 = r1
            r1.setInputMethodMode(r2)
            return
    }

    @Override // p310p.f
    public final void a() {
            r13 = this;
            q.G r0 = r13.f68719c
            q.q r1 = r13.f68718b0
            android.content.Context r2 = r13.f68715a
            r3 = 1
            if (r0 != 0) goto L48
            boolean r0 = r13.f68716a0
            r0 = r0 ^ r3
            q.G r0 = r13.q(r2, r0)
            r13.f68719c = r0
            android.widget.ListAdapter r4 = r13.f68717b
            r0.setAdapter(r4)
            q.G r0 = r13.f68719c
            android.widget.AdapterView$OnItemClickListener r4 = r13.f68706M
            r0.setOnItemClickListener(r4)
            q.G r0 = r13.f68719c
            r0.setFocusable(r3)
            q.G r0 = r13.f68719c
            r0.setFocusableInTouchMode(r3)
            q.G r0 = r13.f68719c
            q.J r4 = new q.J
            r4.<init>(r13)
            r0.setOnItemSelectedListener(r4)
            q.G r0 = r13.f68719c
            q.K$e r4 = r13.f68710V
            r0.setOnScrollListener(r4)
            android.widget.AdapterView$OnItemSelectedListener r0 = r13.f68707Q
            if (r0 == 0) goto L42
            q.G r4 = r13.f68719c
            r4.setOnItemSelectedListener(r0)
        L42:
            q.G r0 = r13.f68719c
            r1.setContentView(r0)
            goto L4e
        L48:
            android.view.View r0 = r1.getContentView()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
        L4e:
            android.graphics.drawable.Drawable r0 = r1.getBackground()
            r4 = 0
            android.graphics.Rect r5 = r13.f68713Y
            if (r0 == 0) goto L67
            r0.getPadding(r5)
            int r0 = r5.top
            int r6 = r5.bottom
            int r6 = r6 + r0
            boolean r7 = r13.f68725j
            if (r7 != 0) goto L6b
            int r0 = -r0
            r13.f68723g = r0
            goto L6b
        L67:
            r5.setEmpty()
            r6 = r4
        L6b:
            int r0 = r1.getInputMethodMode()
            r7 = 2
            if (r0 != r7) goto L74
            r0 = r3
            goto L75
        L74:
            r0 = r4
        L75:
            android.view.View r8 = r13.f68705L
            int r9 = r13.f68723g
            int r0 = q.K.a.a(r1, r8, r9, r0)
            int r8 = r13.f68720d
            r9 = -2
            r10 = -1
            if (r8 != r10) goto L85
            int r0 = r0 + r6
            goto Ld6
        L85:
            int r11 = r13.f68721e
            if (r11 == r9) goto La7
            r12 = 1073741824(0x40000000, float:2.0)
            if (r11 == r10) goto L92
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r11, r12)
            goto Lbd
        L92:
            android.content.res.Resources r2 = r2.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            int r2 = r2.widthPixels
            int r11 = r5.left
            int r5 = r5.right
            int r11 = r11 + r5
            int r2 = r2 - r11
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r12)
            goto Lbd
        La7:
            android.content.res.Resources r2 = r2.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            int r2 = r2.widthPixels
            int r11 = r5.left
            int r5 = r5.right
            int r11 = r11 + r5
            int r2 = r2 - r11
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r5)
        Lbd:
            q.G r5 = r13.f68719c
            int r0 = r5.a(r2, r0)
            if (r0 <= 0) goto Ld4
            q.G r2 = r13.f68719c
            int r2 = r2.getPaddingTop()
            q.G r5 = r13.f68719c
            int r5 = r5.getPaddingBottom()
            int r5 = r5 + r2
            int r5 = r5 + r6
            goto Ld5
        Ld4:
            r5 = r4
        Ld5:
            int r0 = r0 + r5
        Ld6:
            q.q r2 = r13.f68718b0
            int r2 = r2.getInputMethodMode()
            if (r2 != r7) goto Le0
            r2 = r3
            goto Le1
        Le0:
            r2 = r4
        Le1:
            int r5 = r13.f68724h
            r1.setWindowLayoutType(r5)
            boolean r5 = r1.isShowing()
            if (r5 == 0) goto L13f
            android.view.View r5 = r13.f68705L
            boolean r5 = r5.isAttachedToWindow()
            if (r5 != 0) goto Lf6
            goto L1a4
        Lf6:
            int r5 = r13.f68721e
            if (r5 != r10) goto Lfc
            r5 = r10
            goto L104
        Lfc:
            if (r5 != r9) goto L104
            android.view.View r5 = r13.f68705L
            int r5 = r5.getWidth()
        L104:
            if (r8 != r10) goto L127
            if (r2 == 0) goto L10a
            r8 = r0
            goto L10b
        L10a:
            r8 = r10
        L10b:
            if (r2 == 0) goto L11b
            int r0 = r13.f68721e
            if (r0 != r10) goto L113
            r0 = r10
            goto L114
        L113:
            r0 = r4
        L114:
            r1.setWidth(r0)
            r1.setHeight(r4)
            goto L12a
        L11b:
            int r0 = r13.f68721e
            if (r0 != r10) goto L120
            r4 = r10
        L120:
            r1.setWidth(r4)
            r1.setHeight(r10)
            goto L12a
        L127:
            if (r8 != r9) goto L12a
            r8 = r0
        L12a:
            r1.setOutsideTouchable(r3)
            android.view.View r2 = r13.f68705L
            int r3 = r13.f68722f
            int r4 = r13.f68723g
            if (r5 >= 0) goto L136
            r5 = r10
        L136:
            if (r8 >= 0) goto L13a
            r6 = r10
            goto L13b
        L13a:
            r6 = r8
        L13b:
            r1.update(r2, r3, r4, r5, r6)
            return
        L13f:
            int r2 = r13.f68721e
            if (r2 != r10) goto L145
            r2 = r10
            goto L14d
        L145:
            if (r2 != r9) goto L14d
            android.view.View r2 = r13.f68705L
            int r2 = r2.getWidth()
        L14d:
            if (r8 != r10) goto L151
            r8 = r10
            goto L154
        L151:
            if (r8 != r9) goto L154
            r8 = r0
        L154:
            r1.setWidth(r2)
            r1.setHeight(r8)
            q.K.b.b(r1, r3)
            r1.setOutsideTouchable(r3)
            q.K$f r0 = r13.f68709U
            r1.setTouchInterceptor(r0)
            boolean r0 = r13.l
            if (r0 == 0) goto L16e
            boolean r0 = r13.f68726k
            r1.setOverlapAnchor(r0)
        L16e:
            android.graphics.Rect r0 = r13.f68714Z
            q.K.b.a(r1, r0)
            android.view.View r0 = r13.f68705L
            int r2 = r13.f68722f
            int r4 = r13.f68723g
            int r5 = r13.f68727x
            r1.showAsDropDown(r0, r2, r4, r5)
            q.G r0 = r13.f68719c
            r0.setSelection(r10)
            boolean r0 = r13.f68716a0
            if (r0 == 0) goto L18f
            q.G r0 = r13.f68719c
            boolean r0 = r0.isInTouchMode()
            if (r0 == 0) goto L199
        L18f:
            q.G r0 = r13.f68719c
            if (r0 == 0) goto L199
            r0.setListSelectionHidden(r3)
            r0.requestLayout()
        L199:
            boolean r0 = r13.f68716a0
            if (r0 != 0) goto L1a4
            android.os.Handler r0 = r13.f68712X
            q.K$c r13 = r13.f68711W
            r0.post(r13)
        L1a4:
            return
    }

    @Override // p310p.f
    public final boolean b() {
            r0 = this;
            q.q r0 = r0.f68718b0
            boolean r0 = r0.isShowing()
            return r0
    }

    public final int c() {
            r0 = this;
            int r0 = r0.f68722f
            return r0
    }

    @Override // p310p.f
    public final void dismiss() {
            r2 = this;
            q.q r0 = r2.f68718b0
            r0.dismiss()
            r1 = 0
            r0.setContentView(r1)
            r2.f68719c = r1
            android.os.Handler r0 = r2.f68712X
            q.K$g r2 = r2.f68708T
            r0.removeCallbacks(r2)
            return
    }

    public final void e(int r1) {
            r0 = this;
            r0.f68722f = r1
            return
    }

    public final android.graphics.drawable.Drawable g() {
            r0 = this;
            q.q r0 = r0.f68718b0
            android.graphics.drawable.Drawable r0 = r0.getBackground()
            return r0
    }

    public final void i(int r1) {
            r0 = this;
            r0.f68723g = r1
            r1 = 1
            r0.f68725j = r1
            return
    }

    public final int l() {
            r1 = this;
            boolean r0 = r1.f68725j
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            int r1 = r1.f68723g
            return r1
    }

    public void n(android.widget.ListAdapter r3) {
            r2 = this;
            q.K$d r0 = r2.f68704H
            if (r0 != 0) goto Lc
            q.K$d r0 = new q.K$d
            r0.<init>(r2)
            r2.f68704H = r0
            goto L13
        Lc:
            android.widget.ListAdapter r1 = r2.f68717b
            if (r1 == 0) goto L13
            r1.unregisterDataSetObserver(r0)
        L13:
            r2.f68717b = r3
            if (r3 == 0) goto L1c
            q.K$d r0 = r2.f68704H
            r3.registerDataSetObserver(r0)
        L1c:
            q.G r3 = r2.f68719c
            if (r3 == 0) goto L25
            android.widget.ListAdapter r2 = r2.f68717b
            r3.setAdapter(r2)
        L25:
            return
    }

    @Override // p310p.f
    public final p330q.G o() {
            r0 = this;
            q.G r0 = r0.f68719c
            return r0
    }

    public final void p(android.graphics.drawable.Drawable r1) {
            r0 = this;
            q.q r0 = r0.f68718b0
            r0.setBackgroundDrawable(r1)
            return
    }

    public p330q.G q(android.content.Context r1, boolean r2) {
            r0 = this;
            q.G r0 = new q.G
            r0.<init>(r1, r2)
            return r0
    }

    public final void r(int r3) {
            r2 = this;
            q.q r0 = r2.f68718b0
            android.graphics.drawable.Drawable r0 = r0.getBackground()
            if (r0 == 0) goto L16
            android.graphics.Rect r1 = r2.f68713Y
            r0.getPadding(r1)
            int r0 = r1.left
            int r1 = r1.right
            int r0 = r0 + r1
            int r0 = r0 + r3
            r2.f68721e = r0
            return
        L16:
            r2.f68721e = r3
            return
    }
}
