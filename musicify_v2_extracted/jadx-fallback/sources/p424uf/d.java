package p424uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d extends android.widget.FrameLayout implements androidx.appcompat.view.menu.k.a {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final int[] f76884l0 = null;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final uf.d.c f76885m0 = null;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final p424uf.d.C0839d f76886n0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final android.widget.ImageView f76887H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final android.view.ViewGroup f76888L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final android.widget.TextView f76889M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final android.widget.TextView f76890Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f76891T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f76892U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public androidx.appcompat.view.menu.h f76893V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public android.content.res.ColorStateList f76894W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f76895a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public android.graphics.drawable.Drawable f76896a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.content.res.ColorStateList f76897b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public android.graphics.drawable.Drawable f76898b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.graphics.drawable.Drawable f76899c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public android.animation.ValueAnimator f76900c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f76901d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public uf.d.c f76902d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f76903e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f76904e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f76905f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f76906f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f76907g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f76908g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f76909h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f76910h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f76911i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f76912j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f76913j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f76914k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public Ze.a f76915k0;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final android.widget.FrameLayout f76916x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final android.view.View f76917y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p424uf.d f76918a;

        public a(p424uf.d r1) {
                r0 = this;
                r0.<init>()
                r0.f76918a = r1
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                uf.d r0 = r0.f76918a
                android.widget.ImageView r1 = r0.f76887H
                int r2 = r1.getVisibility()
                if (r2 != 0) goto L1d
                Ze.a r0 = r0.f76915k0
                if (r0 == 0) goto L1d
                android.graphics.Rect r2 = new android.graphics.Rect
                r2.<init>()
                r1.getDrawingRect(r2)
                r0.setBounds(r2)
                r2 = 0
                r0.i(r1, r2)
            L1d:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f76919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p424uf.d f76920b;

        public b(p424uf.d r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f76920b = r1
                r0.f76919a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                int[] r0 = p424uf.d.f76884l0
                uf.d r0 = r1.f76920b
                int r1 = r1.f76919a
                r0.i(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        public float a(float r1, float r2) {
                r0 = this;
                r0 = 1065353216(0x3f800000, float:1.0)
                return r0
        }
    }

    /* JADX INFO: renamed from: uf.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0839d extends uf.d.c {
        @Override // uf.d.c
        public final float a(float r1, float r2) {
                r0 = this;
                r0 = 1053609165(0x3ecccccd, float:0.4)
                r2 = 1065353216(0x3f800000, float:1.0)
                float r0 = Xe.b.a(r0, r2, r1)
                return r0
        }
    }

    static {
            r0 = 16842912(0x10100a0, float:2.3694006E-38)
            int[] r0 = new int[]{r0}
            p424uf.d.f76884l0 = r0
            uf.d$c r0 = new uf.d$c
            r0.<init>()
            p424uf.d.f76885m0 = r0
            uf.d$d r0 = new uf.d$d
            r0.<init>()
            p424uf.d.f76886n0 = r0
            return
    }

    public d(android.content.Context r7) {
            r6 = this;
            r6.<init>(r7)
            r0 = 0
            r6.f76895a = r0
            r1 = -1
            r6.f76891T = r1
            r6.f76892U = r0
            uf.d$c r1 = p424uf.d.f76885m0
            r6.f76902d0 = r1
            r1 = 0
            r6.f76904e0 = r1
            r6.f76906f0 = r0
            r6.f76908g0 = r0
            r6.f76910h0 = r0
            r6.f76911i0 = r0
            r6.f76913j0 = r0
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            int r0 = r6.getItemLayoutResId()
            r1 = 1
            r7.inflate(r0, r6, r1)
            r7 = 2131363881(0x7f0a0829, float:1.8347583E38)
            android.view.View r7 = r6.findViewById(r7)
            android.widget.FrameLayout r7 = (android.widget.FrameLayout) r7
            r6.f76916x = r7
            r7 = 2131363880(0x7f0a0828, float:1.8347581E38)
            android.view.View r7 = r6.findViewById(r7)
            r6.f76917y = r7
            r7 = 2131363882(0x7f0a082a, float:1.8347585E38)
            android.view.View r7 = r6.findViewById(r7)
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r6.f76887H = r7
            r0 = 2131363883(0x7f0a082b, float:1.8347587E38)
            android.view.View r0 = r6.findViewById(r0)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r6.f76888L = r0
            r2 = 2131363885(0x7f0a082d, float:1.8347591E38)
            android.view.View r2 = r6.findViewById(r2)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r6.f76889M = r2
            r3 = 2131363884(0x7f0a082c, float:1.834759E38)
            android.view.View r3 = r6.findViewById(r3)
            android.widget.TextView r3 = (android.widget.TextView) r3
            r6.f76890Q = r3
            int r4 = r6.getItemBackgroundResId()
            r6.setBackgroundResource(r4)
            android.content.res.Resources r4 = r6.getResources()
            int r5 = r6.getItemDefaultMarginResId()
            int r4 = r4.getDimensionPixelSize(r5)
            r6.f76901d = r4
            int r0 = r0.getPaddingBottom()
            r6.f76903e = r0
            android.content.res.Resources r0 = r6.getResources()
            r4 = 2131166046(0x7f07035e, float:1.7946326E38)
            int r0 = r0.getDimensionPixelSize(r4)
            r6.f76905f = r0
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            r0 = 2
            r2.setImportantForAccessibility(r0)
            r3.setImportantForAccessibility(r0)
            r6.setFocusable(r1)
            float r0 = r2.getTextSize()
            float r1 = r3.getTextSize()
            r6.a(r0, r1)
            if (r7 == 0) goto Lb1
            uf.d$a r0 = new uf.d$a
            r0.<init>(r6)
            r7.addOnLayoutChangeListener(r0)
        Lb1:
            return
    }

    public static void f(android.widget.TextView r4, int r5) {
            r4.setTextAppearance(r5)
            android.content.Context r0 = r4.getContext()
            r1 = 0
            if (r5 != 0) goto Lb
            goto L1f
        Lb:
            int[] r2 = We.a.f25028X
            android.content.res.TypedArray r5 = r0.obtainStyledAttributes(r5, r2)
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            boolean r3 = r5.getValue(r1, r2)
            r5.recycle()
            if (r3 != 0) goto L21
        L1f:
            r5 = r1
            goto L4c
        L21:
            int r5 = r2.getComplexUnit()
            r3 = 2
            if (r5 != r3) goto L3e
            int r5 = r2.data
            float r5 = android.util.TypedValue.complexToFloat(r5)
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            float r5 = r5 * r0
            int r5 = java.lang.Math.round(r5)
            goto L4c
        L3e:
            int r5 = r2.data
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r5 = android.util.TypedValue.complexToDimensionPixelSize(r5, r0)
        L4c:
            if (r5 == 0) goto L52
            float r5 = (float) r5
            r4.setTextSize(r1, r5)
        L52:
            return
    }

    public static void g(android.view.View r0, float r1, float r2, int r3) {
            r0.setScaleX(r1)
            r0.setScaleY(r2)
            r0.setVisibility(r3)
            return
    }

    private android.view.View getIconOrContainer() {
            r1 = this;
            android.widget.FrameLayout r0 = r1.f76916x
            if (r0 == 0) goto L5
            return r0
        L5:
            android.widget.ImageView r1 = r1.f76887H
            return r1
    }

    private int getItemVisiblePosition() {
            r5 = this;
            android.view.ViewParent r0 = r5.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r5 = r0.indexOfChild(r5)
            r1 = 0
            r2 = r1
        Lc:
            if (r1 >= r5) goto L21
            android.view.View r3 = r0.getChildAt(r1)
            boolean r4 = r3 instanceof p424uf.d
            if (r4 == 0) goto L1e
            int r3 = r3.getVisibility()
            if (r3 != 0) goto L1e
            int r2 = r2 + 1
        L1e:
            int r1 = r1 + 1
            goto Lc
        L21:
            return r2
    }

    private int getSuggestedIconHeight() {
            r1 = this;
            android.view.View r0 = r1.getIconOrContainer()
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r0 = (android.widget.FrameLayout.LayoutParams) r0
            int r0 = r0.topMargin
            android.view.View r1 = r1.getIconOrContainer()
            int r1 = r1.getMeasuredHeight()
            int r1 = r1 + r0
            return r1
    }

    private int getSuggestedIconWidth() {
            r3 = this;
            Ze.a r0 = r3.f76915k0
            if (r0 != 0) goto L6
            r0 = 0
            goto L17
        L6:
            int r0 = r0.getMinimumWidth()
            Ze.a r1 = r3.f76915k0
            Ze.b r1 = r1.f28336e
            Ze.b$a r1 = r1.f28345b
            java.lang.Integer r1 = r1.f28364Y
            int r1 = r1.intValue()
            int r0 = r0 - r1
        L17:
            android.view.View r1 = r3.getIconOrContainer()
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            int r2 = r1.leftMargin
            int r2 = java.lang.Math.max(r0, r2)
            android.widget.ImageView r3 = r3.f76887H
            int r3 = r3.getMeasuredWidth()
            int r3 = r3 + r2
            int r1 = r1.rightMargin
            int r0 = java.lang.Math.max(r0, r1)
            int r0 = r0 + r3
            return r0
    }

    public static void h(android.view.View r1, int r2, int r3) {
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r0 = (android.widget.FrameLayout.LayoutParams) r0
            r0.topMargin = r2
            r0.bottomMargin = r2
            r0.gravity = r3
            r1.setLayoutParams(r0)
            return
    }

    public static void j(android.view.View r3, int r4) {
            int r0 = r3.getPaddingLeft()
            int r1 = r3.getPaddingTop()
            int r2 = r3.getPaddingRight()
            r3.setPadding(r0, r1, r2, r4)
            return
    }

    public final void a(float r3, float r4) {
            r2 = this;
            float r0 = r3 - r4
            r2.f76907g = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = r4 * r0
            float r1 = r1 / r3
            r2.f76909h = r1
            float r3 = r3 * r0
            float r3 = r3 / r4
            r2.f76912j = r3
            return
    }

    public final void b() {
            r1 = this;
            androidx.appcompat.view.menu.h r0 = r1.f76893V
            if (r0 == 0) goto Lb
            boolean r0 = r0.isChecked()
            r1.setChecked(r0)
        Lb:
            return
    }

    @Override // androidx.appcompat.view.menu.k.a
    public final void c(androidx.appcompat.view.menu.h r2) {
            r1 = this;
            r1.f76893V = r2
            boolean r0 = r2.isCheckable()
            r1.setCheckable(r0)
            boolean r0 = r2.isChecked()
            r1.setChecked(r0)
            boolean r0 = r2.isEnabled()
            r1.setEnabled(r0)
            android.graphics.drawable.Drawable r0 = r2.getIcon()
            r1.setIcon(r0)
            java.lang.CharSequence r0 = r2.f29461e
            r1.setTitle(r0)
            int r0 = r2.f29457a
            r1.setId(r0)
            java.lang.CharSequence r0 = r2.f29472q
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L35
            java.lang.CharSequence r0 = r2.f29472q
            r1.setContentDescription(r0)
        L35:
            java.lang.CharSequence r0 = r2.f29473r
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L40
            java.lang.CharSequence r0 = r2.f29473r
            goto L42
        L40:
            java.lang.CharSequence r0 = r2.f29461e
        L42:
            p330q.b0.a(r1, r0)
            boolean r2 = r2.isVisible()
            if (r2 == 0) goto L4d
            r2 = 0
            goto L4f
        L4d:
            r2 = 8
        L4f:
            r1.setVisibility(r2)
            r2 = 1
            r1.f76895a = r2
            return
    }

    public final void d() {
            r7 = this;
            android.graphics.drawable.Drawable r0 = r7.f76899c
            android.content.res.ColorStateList r1 = r7.f76897b
            android.widget.FrameLayout r2 = r7.f76916x
            r3 = 0
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L39
            android.graphics.drawable.Drawable r1 = r7.getActiveIndicatorDrawable()
            boolean r6 = r7.f76906f0
            if (r6 == 0) goto L2b
            android.graphics.drawable.Drawable r6 = r7.getActiveIndicatorDrawable()
            if (r6 == 0) goto L2b
            if (r2 == 0) goto L2b
            if (r1 == 0) goto L2b
            android.graphics.drawable.RippleDrawable r5 = new android.graphics.drawable.RippleDrawable
            android.content.res.ColorStateList r6 = r7.f76897b
            android.content.res.ColorStateList r6 = p500yf.a.c(r6)
            r5.<init>(r6, r4, r1)
            r4 = r5
            r5 = r3
            goto L39
        L2b:
            if (r0 != 0) goto L39
            android.content.res.ColorStateList r0 = r7.f76897b
            android.content.res.ColorStateList r0 = p500yf.a.a(r0)
            android.graphics.drawable.RippleDrawable r1 = new android.graphics.drawable.RippleDrawable
            r1.<init>(r0, r4, r4)
            r0 = r1
        L39:
            if (r2 == 0) goto L41
            r2.setPadding(r3, r3, r3, r3)
            r2.setForeground(r4)
        L41:
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            r7.setBackground(r0)
            r7.setDefaultFocusHighlightEnabled(r5)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(android.view.MotionEvent r3) {
            r2 = this;
            android.widget.FrameLayout r0 = r2.f76916x
            if (r0 == 0) goto Lb
            boolean r1 = r2.f76906f0
            if (r1 == 0) goto Lb
            r0.dispatchTouchEvent(r3)
        Lb:
            boolean r2 = super.dispatchTouchEvent(r3)
            return r2
    }

    public final void e(float r5, float r6) {
            r4 = this;
            android.view.View r0 = r4.f76917y
            if (r0 == 0) goto L34
            uf.d$c r1 = r4.f76902d0
            r1.getClass()
            r2 = 1053609165(0x3ecccccd, float:0.4)
            r3 = 1065353216(0x3f800000, float:1.0)
            float r2 = Xe.b.a(r2, r3, r5)
            r0.setScaleX(r2)
            float r1 = r1.a(r5, r6)
            r0.setScaleY(r1)
            r1 = 0
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 != 0) goto L25
            r2 = 1061997773(0x3f4ccccd, float:0.8)
            goto L26
        L25:
            r2 = r1
        L26:
            if (r6 != 0) goto L2a
            r6 = r3
            goto L2d
        L2a:
            r6 = 1045220557(0x3e4ccccd, float:0.2)
        L2d:
            float r6 = Xe.b.b(r1, r3, r2, r6, r5)
            r0.setAlpha(r6)
        L34:
            r4.f76904e0 = r5
            return
    }

    public android.graphics.drawable.Drawable getActiveIndicatorDrawable() {
            r0 = this;
            android.view.View r0 = r0.f76917y
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            android.graphics.drawable.Drawable r0 = r0.getBackground()
            return r0
    }

    public Ze.a getBadge() {
            r0 = this;
            Ze.a r0 = r0.f76915k0
            return r0
    }

    public int getItemBackgroundResId() {
            r0 = this;
            r0 = 2131232571(0x7f08073b, float:1.8081255E38)
            return r0
    }

    @Override // androidx.appcompat.view.menu.k.a
    public androidx.appcompat.view.menu.h getItemData() {
            r0 = this;
            androidx.appcompat.view.menu.h r0 = r0.f76893V
            return r0
    }

    public int getItemDefaultMarginResId() {
            r0 = this;
            r0 = 2131166361(0x7f070499, float:1.7946965E38)
            return r0
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
            r0 = this;
            int r0 = r0.f76891T
            return r0
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
            r4 = this;
            android.view.ViewGroup r0 = r4.f76888L
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            int r2 = r4.getSuggestedIconHeight()
            int r3 = r0.getVisibility()
            if (r3 != 0) goto L15
            int r4 = r4.f76905f
            goto L16
        L15:
            r4 = 0
        L16:
            int r2 = r2 + r4
            int r4 = r1.topMargin
            int r2 = r2 + r4
            int r4 = r0.getMeasuredHeight()
            int r4 = r4 + r2
            int r0 = r1.bottomMargin
            int r4 = r4 + r0
            return r4
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
            r3 = this;
            android.view.ViewGroup r0 = r3.f76888L
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            int r2 = r1.leftMargin
            int r0 = r0.getMeasuredWidth()
            int r0 = r0 + r2
            int r1 = r1.rightMargin
            int r0 = r0 + r1
            int r3 = r3.getSuggestedIconWidth()
            int r3 = java.lang.Math.max(r3, r0)
            return r3
    }

    public final void i(int r5) {
            r4 = this;
            android.view.View r0 = r4.f76917y
            if (r0 == 0) goto L2b
            if (r5 > 0) goto L7
            goto L2b
        L7:
            int r1 = r4.f76908g0
            int r2 = r4.f76913j0
            r3 = 2
            int r2 = r2 * r3
            int r5 = r5 - r2
            int r5 = java.lang.Math.min(r1, r5)
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            boolean r2 = r4.f76911i0
            if (r2 == 0) goto L22
            int r2 = r4.f76914k
            if (r2 != r3) goto L22
            r4 = r5
            goto L24
        L22:
            int r4 = r4.f76910h0
        L24:
            r1.height = r4
            r1.width = r5
            r0.setLayoutParams(r1)
        L2b:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int r2) {
            r1 = this;
            int r2 = r2 + 1
            int[] r2 = super.onCreateDrawableState(r2)
            androidx.appcompat.view.menu.h r0 = r1.f76893V
            if (r0 == 0) goto L1d
            boolean r0 = r0.isCheckable()
            if (r0 == 0) goto L1d
            androidx.appcompat.view.menu.h r1 = r1.f76893V
            boolean r1 = r1.isChecked()
            if (r1 == 0) goto L1d
            int[] r1 = p424uf.d.f76884l0
            android.view.View.mergeDrawableStates(r2, r1)
        L1d:
            return r2
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r8) {
            r7 = this;
            super.onInitializeAccessibilityNodeInfo(r8)
            Ze.a r0 = r7.f76915k0
            if (r0 == 0) goto L3a
            boolean r0 = r0.isVisible()
            if (r0 == 0) goto L3a
            androidx.appcompat.view.menu.h r0 = r7.f76893V
            java.lang.CharSequence r1 = r0.f29461e
            java.lang.CharSequence r0 = r0.f29472q
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L1d
            androidx.appcompat.view.menu.h r0 = r7.f76893V
            java.lang.CharSequence r1 = r0.f29472q
        L1d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            Ze.a r1 = r7.f76915k0
            java.lang.CharSequence r1 = r1.c()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.setContentDescription(r0)
        L3a:
            int r3 = r7.getItemVisiblePosition()
            boolean r6 = r7.isSelected()
            r2 = 1
            r4 = 1
            r1 = 0
            r5 = 0
            y2.j$e r0 = y2.j.e.a(r1, r2, r3, r4, r5, r6)
            android.view.accessibility.AccessibilityNodeInfo$CollectionItemInfo r0 = r0.f84819a
            r8.setCollectionItemInfo(r0)
            boolean r0 = r7.isSelected()
            if (r0 == 0) goto L62
            r0 = 0
            r8.setClickable(r0)
            y2.j$a r0 = y2.j.a.f84803g
            java.lang.Object r0 = r0.f84814a
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r0 = (android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction) r0
            r8.removeAction(r0)
        L62:
            android.content.res.Resources r7 = r7.getResources()
            r0 = 2132018624(0x7f1405c0, float:1.967556E38)
            java.lang.String r7 = r7.getString(r0)
            android.os.Bundle r8 = r8.getExtras()
            java.lang.String r0 = "AccessibilityNodeInfo.roleDescription"
            r8.putCharSequence(r0, r7)
            return
    }

    @Override // android.view.View
    public final void onSizeChanged(int r1, int r2, int r3, int r4) {
            r0 = this;
            super.onSizeChanged(r1, r2, r3, r4)
            uf.d$b r2 = new uf.d$b
            r2.<init>(r0, r1)
            r0.post(r2)
            return
    }

    public void setActiveIndicatorDrawable(android.graphics.drawable.Drawable r2) {
            r1 = this;
            android.view.View r0 = r1.f76917y
            if (r0 != 0) goto L5
            return
        L5:
            r0.setBackgroundDrawable(r2)
            r1.d()
            return
    }

    public void setActiveIndicatorEnabled(boolean r2) {
            r1 = this;
            r1.f76906f0 = r2
            r1.d()
            android.view.View r0 = r1.f76917y
            if (r0 == 0) goto L15
            if (r2 == 0) goto Ld
            r2 = 0
            goto Lf
        Ld:
            r2 = 8
        Lf:
            r0.setVisibility(r2)
            r1.requestLayout()
        L15:
            return
    }

    public void setActiveIndicatorHeight(int r1) {
            r0 = this;
            r0.f76910h0 = r1
            int r1 = r0.getWidth()
            r0.i(r1)
            return
    }

    public void setActiveIndicatorLabelPadding(int r2) {
            r1 = this;
            int r0 = r1.f76905f
            if (r0 == r2) goto L9
            r1.f76905f = r2
            r1.b()
        L9:
            return
    }

    public void setActiveIndicatorMarginHorizontal(int r1) {
            r0 = this;
            r0.f76913j0 = r1
            int r1 = r0.getWidth()
            r0.i(r1)
            return
    }

    public void setActiveIndicatorResizeable(boolean r1) {
            r0 = this;
            r0.f76911i0 = r1
            return
    }

    public void setActiveIndicatorWidth(int r1) {
            r0 = this;
            r0.f76908g0 = r1
            int r1 = r0.getWidth()
            r0.i(r1)
            return
    }

    public void setBadge(Ze.a r7) {
            r6 = this;
            Ze.a r0 = r6.f76915k0
            if (r0 != r7) goto L5
            goto L68
        L5:
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lb
            r3 = r2
            goto Lc
        Lb:
            r3 = r1
        Lc:
            r4 = 0
            android.widget.ImageView r5 = r6.f76887H
            if (r3 == 0) goto L37
            if (r5 == 0) goto L37
            if (r0 == 0) goto L37
            r6.setClipChildren(r2)
            r6.setClipToPadding(r2)
            Ze.a r0 = r6.f76915k0
            if (r0 != 0) goto L20
            goto L35
        L20:
            android.widget.FrameLayout r2 = r0.d()
            if (r2 == 0) goto L2e
            android.widget.FrameLayout r0 = r0.d()
            r0.setForeground(r4)
            goto L35
        L2e:
            android.view.ViewOverlay r2 = r5.getOverlay()
            r2.remove(r0)
        L35:
            r6.f76915k0 = r4
        L37:
            r6.f76915k0 = r7
            if (r5 == 0) goto L68
            if (r7 == 0) goto L68
            r6.setClipChildren(r1)
            r6.setClipToPadding(r1)
            Ze.a r6 = r6.f76915k0
            android.graphics.Rect r7 = new android.graphics.Rect
            r7.<init>()
            r5.getDrawingRect(r7)
            r6.setBounds(r7)
            r6.i(r5, r4)
            android.widget.FrameLayout r7 = r6.d()
            if (r7 == 0) goto L61
            android.widget.FrameLayout r7 = r6.d()
            r7.setForeground(r6)
            return
        L61:
            android.view.ViewOverlay r7 = r5.getOverlay()
            r7.add(r6)
        L68:
            return
    }

    public void setCheckable(boolean r1) {
            r0 = this;
            r0.refreshDrawableState()
            return
    }

    public void setChecked(boolean r13) {
            r12 = this;
            r0 = 1
            r1 = 0
            android.widget.TextView r2 = r12.f76890Q
            int r3 = r2.getWidth()
            r4 = 2
            int r3 = r3 / r4
            float r3 = (float) r3
            r2.setPivotX(r3)
            int r3 = r2.getBaseline()
            float r3 = (float) r3
            r2.setPivotY(r3)
            android.widget.TextView r3 = r12.f76889M
            int r5 = r3.getWidth()
            int r5 = r5 / r4
            float r5 = (float) r5
            r3.setPivotX(r5)
            int r5 = r3.getBaseline()
            float r5 = (float) r5
            r3.setPivotY(r5)
            r5 = 1065353216(0x3f800000, float:1.0)
            if (r13 == 0) goto L2f
            r6 = r5
            goto L30
        L2f:
            r6 = 0
        L30:
            boolean r7 = r12.f76906f0
            if (r7 == 0) goto L95
            boolean r7 = r12.f76895a
            if (r7 == 0) goto L95
            java.util.WeakHashMap<android.view.View, x2.Q> r7 = p468x2.E.f82782a
            boolean r7 = r12.isAttachedToWindow()
            if (r7 != 0) goto L41
            goto L95
        L41:
            android.animation.ValueAnimator r7 = r12.f76900c0
            if (r7 == 0) goto L4b
            r7.cancel()
            r7 = 0
            r12.f76900c0 = r7
        L4b:
            float r7 = r12.f76904e0
            float[] r8 = new float[r4]
            r8[r1] = r7
            r8[r0] = r6
            android.animation.ValueAnimator r7 = android.animation.ValueAnimator.ofFloat(r8)
            r12.f76900c0 = r7
            uf.e r8 = new uf.e
            r8.<init>(r12, r6)
            r7.addUpdateListener(r8)
            android.animation.ValueAnimator r6 = r12.f76900c0
            android.content.Context r7 = r12.getContext()
            o3.b r8 = Xe.b.f26356b
            r9 = 2130969620(0x7f040414, float:1.7547927E38)
            android.animation.TimeInterpolator r7 = p404tf.k.d(r7, r9, r8)
            r6.setInterpolator(r7)
            android.animation.ValueAnimator r6 = r12.f76900c0
            android.content.Context r7 = r12.getContext()
            android.content.res.Resources r8 = r12.getResources()
            r9 = 2131427401(0x7f0b0049, float:1.8476417E38)
            int r8 = r8.getInteger(r9)
            r9 = 2130969604(0x7f040404, float:1.7547895E38)
            int r7 = p404tf.k.c(r7, r9, r8)
            long r7 = (long) r7
            r6.setDuration(r7)
            android.animation.ValueAnimator r6 = r12.f76900c0
            r6.start()
            goto L98
        L95:
            r12.e(r6, r6)
        L98:
            int r6 = r12.f76914k
            r7 = -1
            r8 = 17
            r9 = 49
            android.view.ViewGroup r10 = r12.f76888L
            r11 = 4
            if (r6 == r7) goto L118
            if (r6 == 0) goto Lf1
            if (r6 == r0) goto Lbf
            if (r6 == r4) goto Lac
            goto L172
        Lac:
            android.view.View r0 = r12.getIconOrContainer()
            int r1 = r12.f76901d
            h(r0, r1, r8)
            r0 = 8
            r2.setVisibility(r0)
            r3.setVisibility(r0)
            goto L172
        Lbf:
            int r0 = r12.f76903e
            j(r10, r0)
            if (r13 == 0) goto Lde
            android.view.View r0 = r12.getIconOrContainer()
            int r4 = r12.f76901d
            float r4 = (float) r4
            float r6 = r12.f76907g
            float r4 = r4 + r6
            int r4 = (int) r4
            h(r0, r4, r9)
            g(r2, r5, r5, r1)
            float r0 = r12.f76909h
            g(r3, r0, r0, r11)
            goto L172
        Lde:
            android.view.View r0 = r12.getIconOrContainer()
            int r4 = r12.f76901d
            h(r0, r4, r9)
            float r0 = r12.f76912j
            g(r2, r0, r0, r11)
            g(r3, r5, r5, r1)
            goto L172
        Lf1:
            if (r13 == 0) goto L105
            android.view.View r0 = r12.getIconOrContainer()
            int r4 = r12.f76901d
            h(r0, r4, r9)
            int r0 = r12.f76903e
            j(r10, r0)
            r2.setVisibility(r1)
            goto L114
        L105:
            android.view.View r0 = r12.getIconOrContainer()
            int r4 = r12.f76901d
            h(r0, r4, r8)
            j(r10, r1)
            r2.setVisibility(r11)
        L114:
            r3.setVisibility(r11)
            goto L172
        L118:
            boolean r0 = r12.l
            if (r0 == 0) goto L143
            if (r13 == 0) goto L130
            android.view.View r0 = r12.getIconOrContainer()
            int r4 = r12.f76901d
            h(r0, r4, r9)
            int r0 = r12.f76903e
            j(r10, r0)
            r2.setVisibility(r1)
            goto L13f
        L130:
            android.view.View r0 = r12.getIconOrContainer()
            int r4 = r12.f76901d
            h(r0, r4, r8)
            j(r10, r1)
            r2.setVisibility(r11)
        L13f:
            r3.setVisibility(r11)
            goto L172
        L143:
            int r0 = r12.f76903e
            j(r10, r0)
            if (r13 == 0) goto L161
            android.view.View r0 = r12.getIconOrContainer()
            int r4 = r12.f76901d
            float r4 = (float) r4
            float r6 = r12.f76907g
            float r4 = r4 + r6
            int r4 = (int) r4
            h(r0, r4, r9)
            g(r2, r5, r5, r1)
            float r0 = r12.f76909h
            g(r3, r0, r0, r11)
            goto L172
        L161:
            android.view.View r0 = r12.getIconOrContainer()
            int r4 = r12.f76901d
            h(r0, r4, r9)
            float r0 = r12.f76912j
            g(r2, r0, r0, r11)
            g(r3, r5, r5, r1)
        L172:
            r12.refreshDrawableState()
            r12.setSelected(r13)
            return
    }

    @Override // android.view.View
    public void setEnabled(boolean r2) {
            r1 = this;
            super.setEnabled(r2)
            android.widget.TextView r0 = r1.f76889M
            r0.setEnabled(r2)
            android.widget.TextView r0 = r1.f76890Q
            r0.setEnabled(r2)
            android.widget.ImageView r0 = r1.f76887H
            r0.setEnabled(r2)
            if (r2 == 0) goto L24
            android.content.Context r2 = r1.getContext()
            r0 = 1002(0x3ea, float:1.404E-42)
            android.view.PointerIcon r2 = android.view.PointerIcon.getSystemIcon(r2, r0)
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            x2.E.f.a(r1, r2)
            return
        L24:
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            r2 = 0
            x2.E.f.a(r1, r2)
            return
    }

    public void setIcon(android.graphics.drawable.Drawable r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f76896a0
            if (r2 != r0) goto L5
            return
        L5:
            r1.f76896a0 = r2
            if (r2 == 0) goto L21
            android.graphics.drawable.Drawable$ConstantState r0 = r2.getConstantState()
            if (r0 != 0) goto L10
            goto L14
        L10:
            android.graphics.drawable.Drawable r2 = r0.newDrawable()
        L14:
            android.graphics.drawable.Drawable r2 = r2.mutate()
            r1.f76898b0 = r2
            android.content.res.ColorStateList r0 = r1.f76894W
            if (r0 == 0) goto L21
            r2.setTintList(r0)
        L21:
            android.widget.ImageView r1 = r1.f76887H
            r1.setImageDrawable(r2)
            return
    }

    public void setIconSize(int r2) {
            r1 = this;
            android.widget.ImageView r1 = r1.f76887H
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r0 = (android.widget.FrameLayout.LayoutParams) r0
            r0.width = r2
            r0.height = r2
            r1.setLayoutParams(r0)
            return
    }

    public void setIconTintList(android.content.res.ColorStateList r2) {
            r1 = this;
            r1.f76894W = r2
            androidx.appcompat.view.menu.h r0 = r1.f76893V
            if (r0 == 0) goto L12
            android.graphics.drawable.Drawable r0 = r1.f76898b0
            if (r0 == 0) goto L12
            r0.setTintList(r2)
            android.graphics.drawable.Drawable r1 = r1.f76898b0
            r1.invalidateSelf()
        L12:
            return
    }

    public void setItemBackground(int r2) {
            r1 = this;
            if (r2 != 0) goto L4
            r2 = 0
            goto Lc
        L4:
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = r0.getDrawable(r2)
        Lc:
            r1.setItemBackground(r2)
            return
    }

    public void setItemBackground(android.graphics.drawable.Drawable r2) {
            r1 = this;
            if (r2 == 0) goto L14
            android.graphics.drawable.Drawable$ConstantState r0 = r2.getConstantState()
            if (r0 == 0) goto L14
            android.graphics.drawable.Drawable$ConstantState r2 = r2.getConstantState()
            android.graphics.drawable.Drawable r2 = r2.newDrawable()
            android.graphics.drawable.Drawable r2 = r2.mutate()
        L14:
            r1.f76899c = r2
            r1.d()
            return
    }

    public void setItemPaddingBottom(int r2) {
            r1 = this;
            int r0 = r1.f76903e
            if (r0 == r2) goto L9
            r1.f76903e = r2
            r1.b()
        L9:
            return
    }

    public void setItemPaddingTop(int r2) {
            r1 = this;
            int r0 = r1.f76901d
            if (r0 == r2) goto L9
            r1.f76901d = r2
            r1.b()
        L9:
            return
    }

    public void setItemPosition(int r1) {
            r0 = this;
            r0.f76891T = r1
            return
    }

    public void setItemRippleColor(android.content.res.ColorStateList r1) {
            r0 = this;
            r0.f76897b = r1
            r0.d()
            return
    }

    public void setLabelVisibilityMode(int r2) {
            r1 = this;
            int r0 = r1.f76914k
            if (r0 == r2) goto L20
            r1.f76914k = r2
            boolean r0 = r1.f76911i0
            if (r0 == 0) goto L12
            r0 = 2
            if (r2 != r0) goto L12
            uf.d$d r2 = p424uf.d.f76886n0
            r1.f76902d0 = r2
            goto L16
        L12:
            uf.d$c r2 = p424uf.d.f76885m0
            r1.f76902d0 = r2
        L16:
            int r2 = r1.getWidth()
            r1.i(r2)
            r1.b()
        L20:
            return
    }

    public void setShifting(boolean r2) {
            r1 = this;
            boolean r0 = r1.l
            if (r0 == r2) goto L9
            r1.l = r2
            r1.b()
        L9:
            return
    }

    public void setTextAppearanceActive(int r2) {
            r1 = this;
            r1.f76892U = r2
            android.widget.TextView r0 = r1.f76890Q
            f(r0, r2)
            android.widget.TextView r2 = r1.f76889M
            float r2 = r2.getTextSize()
            float r0 = r0.getTextSize()
            r1.a(r2, r0)
            return
    }

    public void setTextAppearanceActiveBoldEnabled(boolean r2) {
            r1 = this;
            int r0 = r1.f76892U
            r1.setTextAppearanceActive(r0)
            android.widget.TextView r1 = r1.f76890Q
            android.graphics.Typeface r0 = r1.getTypeface()
            r1.setTypeface(r0, r2)
            return
    }

    public void setTextAppearanceInactive(int r2) {
            r1 = this;
            android.widget.TextView r0 = r1.f76889M
            f(r0, r2)
            float r2 = r0.getTextSize()
            android.widget.TextView r0 = r1.f76890Q
            float r0 = r0.getTextSize()
            r1.a(r2, r0)
            return
    }

    public void setTextColor(android.content.res.ColorStateList r2) {
            r1 = this;
            if (r2 == 0) goto Lc
            android.widget.TextView r0 = r1.f76889M
            r0.setTextColor(r2)
            android.widget.TextView r1 = r1.f76890Q
            r1.setTextColor(r2)
        Lc:
            return
    }

    public void setTitle(java.lang.CharSequence r2) {
            r1 = this;
            android.widget.TextView r0 = r1.f76889M
            r0.setText(r2)
            android.widget.TextView r0 = r1.f76890Q
            r0.setText(r2)
            androidx.appcompat.view.menu.h r0 = r1.f76893V
            if (r0 == 0) goto L16
            java.lang.CharSequence r0 = r0.f29472q
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L19
        L16:
            r1.setContentDescription(r2)
        L19:
            androidx.appcompat.view.menu.h r0 = r1.f76893V
            if (r0 == 0) goto L2a
            java.lang.CharSequence r0 = r0.f29473r
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L26
            goto L2a
        L26:
            androidx.appcompat.view.menu.h r2 = r1.f76893V
            java.lang.CharSequence r2 = r2.f29473r
        L2a:
            p330q.b0.a(r1, r2)
            return
    }
}
