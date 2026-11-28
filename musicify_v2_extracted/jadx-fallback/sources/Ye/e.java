package Ye;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends Ye.f<android.view.View> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.graphics.Rect f26964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.graphics.Rect f26965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26967f;

    public e() {
            r1 = this;
            r1.<init>()
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r1.f26964c = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r1.f26965d = r0
            r0 = 0
            r1.f26966e = r0
            return
    }

    public e(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f26964c = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f26965d = r1
            r1 = 0
            r0.f26966e = r1
            return
    }

    public abstract com.google.android.material.appbar.AppBarLayout A(java.util.List r1);

    public float B(android.view.View r1) {
            r0 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            return r0
    }

    public int C(android.view.View r1) {
            r0 = this;
            int r0 = r1.getMeasuredHeight()
            return r0
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean n(androidx.coordinatorlayout.widget.CoordinatorLayout r6, android.view.View r7, int r8, int r9, int r10) {
            r5 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            int r0 = r0.height
            r1 = -1
            if (r0 == r1) goto Lc
            r2 = -2
            if (r0 != r2) goto L61
        Lc:
            java.util.List r2 = r6.e(r7)
            com.google.android.material.appbar.AppBarLayout r2 = r5.A(r2)
            if (r2 == 0) goto L61
            int r10 = android.view.View.MeasureSpec.getSize(r10)
            if (r10 <= 0) goto L35
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            boolean r3 = r2.getFitsSystemWindows()
            if (r3 == 0) goto L39
            x2.V r3 = r6.getLastWindowInsets()
            if (r3 == 0) goto L39
            int r4 = r3.d()
            int r3 = r3.a()
            int r3 = r3 + r4
            int r10 = r10 + r3
            goto L39
        L35:
            int r10 = r6.getHeight()
        L39:
            int r3 = r5.C(r2)
            int r3 = r3 + r10
            int r10 = r2.getMeasuredHeight()
            boolean r5 = r5 instanceof com.google.android.material.search.SearchBar.ScrollingViewBehavior
            if (r5 == 0) goto L4c
            int r5 = -r10
            float r5 = (float) r5
            r7.setTranslationY(r5)
            goto L51
        L4c:
            r5 = 0
            r7.setTranslationY(r5)
            int r3 = r3 - r10
        L51:
            if (r0 != r1) goto L56
            r5 = 1073741824(0x40000000, float:2.0)
            goto L58
        L56:
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
        L58:
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r5)
            r6.r(r8, r9, r5, r7)
            r5 = 1
            return r5
        L61:
            r5 = 0
            return r5
    }

    @Override // Ye.f
    public final void z(androidx.coordinatorlayout.widget.CoordinatorLayout r15, android.view.View r16, int r17) {
            r14 = this;
            java.util.List r0 = r15.e(r16)
            com.google.android.material.appbar.AppBarLayout r0 = r14.A(r0)
            r1 = 0
            if (r0 == 0) goto La9
            android.view.ViewGroup$LayoutParams r2 = r16.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r2 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r2
            int r3 = r15.getPaddingLeft()
            int r4 = r2.leftMargin
            int r3 = r3 + r4
            int r4 = r0.getBottom()
            int r5 = r2.topMargin
            int r4 = r4 + r5
            int r5 = r15.getWidth()
            int r6 = r15.getPaddingRight()
            int r5 = r5 - r6
            int r6 = r2.rightMargin
            int r5 = r5 - r6
            int r6 = r15.getHeight()
            int r7 = r0.getBottom()
            int r7 = r7 + r6
            int r6 = r15.getPaddingBottom()
            int r7 = r7 - r6
            int r6 = r2.bottomMargin
            int r7 = r7 - r6
            android.graphics.Rect r11 = r14.f26964c
            r11.set(r3, r4, r5, r7)
            x2.V r3 = r15.getLastWindowInsets()
            if (r3 == 0) goto L67
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            boolean r15 = r15.getFitsSystemWindows()
            if (r15 == 0) goto L67
            boolean r15 = r16.getFitsSystemWindows()
            if (r15 != 0) goto L67
            int r15 = r11.left
            int r4 = r3.b()
            int r4 = r4 + r15
            r11.left = r4
            int r15 = r11.right
            int r3 = r3.c()
            int r15 = r15 - r3
            r11.right = r15
        L67:
            int r15 = r2.f30461c
            if (r15 != 0) goto L6e
            r15 = 8388659(0x800033, float:1.1755015E-38)
        L6e:
            r8 = r15
            int r9 = r16.getMeasuredWidth()
            int r10 = r16.getMeasuredHeight()
            android.graphics.Rect r12 = r14.f26965d
            r13 = r17
            android.view.Gravity.apply(r8, r9, r10, r11, r12, r13)
            int r15 = r14.f26967f
            if (r15 != 0) goto L83
            goto L90
        L83:
            float r15 = r14.B(r0)
            int r2 = r14.f26967f
            float r3 = (float) r2
            float r15 = r15 * r3
            int r15 = (int) r15
            int r1 = Bd.c.f(r15, r1, r2)
        L90:
            int r15 = r12.left
            int r2 = r12.top
            int r2 = r2 - r1
            int r3 = r12.right
            int r4 = r12.bottom
            int r4 = r4 - r1
            r5 = r16
            r5.layout(r15, r2, r3, r4)
            int r15 = r12.top
            int r0 = r0.getBottom()
            int r15 = r15 - r0
            r14.f26966e = r15
            return
        La9:
            r5 = r16
            r15.q(r16, r17)
            r14.f26966e = r1
            return
    }
}
