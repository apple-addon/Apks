package androidx.core.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends android.widget.FrameLayout implements p468x2.InterfaceC6771o, p468x2.InterfaceC6768l {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final float f30502h0 = 0.0f;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final androidx.core.widget.NestedScrollView.a f30503i0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final int[] f30504j0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f30505H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f30506L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final int f30507M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int f30508Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final int f30509T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f30510U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int[] f30511V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final int[] f30512W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f30513a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f30514a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f30515b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f30516b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.graphics.Rect f30517c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public androidx.core.widget.NestedScrollView.e f30518c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.widget.OverScroller f30519d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final p468x2.C6772p f30520d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.widget.EdgeEffect f30521e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final p468x2.C6769m f30522e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.widget.EdgeEffect f30523f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f30524f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p468x2.C6776u f30525g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final p468x2.C6760d f30526g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f30527h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f30528j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f30529k;
    public android.view.View l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f30530x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public android.view.VelocityTracker f30531y;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p468x2.C6757a {
        @Override // p468x2.C6757a
        public final void c(android.view.View r1, android.view.accessibility.AccessibilityEvent r2) {
                r0 = this;
                super.c(r1, r2)
                androidx.core.widget.NestedScrollView r1 = (androidx.core.widget.NestedScrollView) r1
                java.lang.Class<android.widget.ScrollView> r0 = android.widget.ScrollView.class
                java.lang.String r0 = r0.getName()
                r2.setClassName(r0)
                int r0 = r1.getScrollRange()
                if (r0 <= 0) goto L16
                r0 = 1
                goto L17
            L16:
                r0 = 0
            L17:
                r2.setScrollable(r0)
                int r0 = r1.getScrollX()
                r2.setScrollX(r0)
                int r0 = r1.getScrollY()
                r2.setScrollY(r0)
                int r0 = r1.getScrollX()
                r2.setMaxScrollX(r0)
                int r0 = r1.getScrollRange()
                r2.setMaxScrollY(r0)
                return
        }

        @Override // p468x2.C6757a
        public final void d(android.view.View r2, p488y2.j r3) {
                r1 = this;
                android.view.View$AccessibilityDelegate r1 = r1.f82839a
                android.view.accessibility.AccessibilityNodeInfo r0 = r3.f84798a
                r1.onInitializeAccessibilityNodeInfo(r2, r0)
                androidx.core.widget.NestedScrollView r2 = (androidx.core.widget.NestedScrollView) r2
                java.lang.Class<android.widget.ScrollView> r1 = android.widget.ScrollView.class
                java.lang.String r1 = r1.getName()
                r3.h(r1)
                boolean r1 = r2.isEnabled()
                if (r1 == 0) goto L42
                int r1 = r2.getScrollRange()
                if (r1 <= 0) goto L42
                r0 = 1
                r3.k(r0)
                int r0 = r2.getScrollY()
                if (r0 <= 0) goto L32
                y2.j$a r0 = y2.j.a.f84807k
                r3.b(r0)
                y2.j$a r0 = y2.j.a.f84810o
                r3.b(r0)
            L32:
                int r2 = r2.getScrollY()
                if (r2 >= r1) goto L42
                y2.j$a r1 = y2.j.a.f84806j
                r3.b(r1)
                y2.j$a r1 = y2.j.a.f84812q
                r3.b(r1)
            L42:
                return
        }

        @Override // p468x2.C6757a
        public final boolean g(android.view.View r4, int r5, android.os.Bundle r6) {
                r3 = this;
                boolean r3 = super.g(r4, r5, r6)
                r6 = 1
                if (r3 == 0) goto L8
                return r6
            L8:
                androidx.core.widget.NestedScrollView r4 = (androidx.core.widget.NestedScrollView) r4
                boolean r3 = r4.isEnabled()
                r0 = 0
                if (r3 != 0) goto L13
                goto L95
            L13:
                int r3 = r4.getHeight()
                android.graphics.Rect r1 = new android.graphics.Rect
                r1.<init>()
                android.graphics.Matrix r2 = r4.getMatrix()
                boolean r2 = r2.isIdentity()
                if (r2 == 0) goto L30
                boolean r2 = r4.getGlobalVisibleRect(r1)
                if (r2 == 0) goto L30
                int r3 = r1.height()
            L30:
                r1 = 4096(0x1000, float:5.74E-42)
                if (r5 == r1) goto L6a
                r1 = 8192(0x2000, float:1.148E-41)
                if (r5 == r1) goto L43
                r1 = 16908344(0x1020038, float:2.3877386E-38)
                if (r5 == r1) goto L43
                r1 = 16908346(0x102003a, float:2.3877392E-38)
                if (r5 == r1) goto L6a
                goto L95
            L43:
                int r5 = r4.getPaddingBottom()
                int r3 = r3 - r5
                int r5 = r4.getPaddingTop()
                int r3 = r3 - r5
                int r5 = r4.getScrollY()
                int r5 = r5 - r3
                int r3 = java.lang.Math.max(r5, r0)
                int r5 = r4.getScrollY()
                if (r3 == r5) goto L95
                int r5 = r4.getScrollX()
                int r0 = r0 - r5
                int r5 = r4.getScrollY()
                int r3 = r3 - r5
                r4.u(r0, r3, r6)
                return r6
            L6a:
                int r5 = r4.getPaddingBottom()
                int r3 = r3 - r5
                int r5 = r4.getPaddingTop()
                int r3 = r3 - r5
                int r5 = r4.getScrollY()
                int r5 = r5 + r3
                int r3 = r4.getScrollRange()
                int r3 = java.lang.Math.min(r5, r3)
                int r5 = r4.getScrollY()
                if (r3 == r5) goto L95
                int r5 = r4.getScrollX()
                int r0 = r0 - r5
                int r5 = r4.getScrollY()
                int r3 = r3 - r5
                r4.u(r0, r3, r6)
                return r6
            L95:
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static void a(androidx.core.widget.NestedScrollView r0, float r1) {
                r0.setFrameContentVelocity(r1)     // Catch: java.lang.LinkageError -> L3
            L3:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.core.widget.NestedScrollView f30532a;

        public c(androidx.core.widget.NestedScrollView r1) {
                r0 = this;
                r0.<init>()
                r0.f30532a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends android.view.View.BaseSavedState {
        public static final android.os.Parcelable.Creator<androidx.core.widget.NestedScrollView.e> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30533a;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.Creator<androidx.core.widget.NestedScrollView.e> {
            @Override // android.os.Parcelable.Creator
            public final androidx.core.widget.NestedScrollView.e createFromParcel(android.os.Parcel r1) {
                    r0 = this;
                    androidx.core.widget.NestedScrollView$e r0 = new androidx.core.widget.NestedScrollView$e
                    r0.<init>(r1)
                    int r1 = r1.readInt()
                    r0.f30533a = r1
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final androidx.core.widget.NestedScrollView.e[] newArray(int r1) {
                    r0 = this;
                    androidx.core.widget.NestedScrollView$e[] r0 = new androidx.core.widget.NestedScrollView.e[r1]
                    return r0
            }
        }

        static {
                androidx.core.widget.NestedScrollView$e$a r0 = new androidx.core.widget.NestedScrollView$e$a
                r0.<init>()
                androidx.core.widget.NestedScrollView.e.CREATOR = r0
                return
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "HorizontalScrollView.SavedState{"
                r0.<init>(r1)
                int r1 = java.lang.System.identityHashCode(r2)
                java.lang.String r1 = java.lang.Integer.toHexString(r1)
                r0.append(r1)
                java.lang.String r1 = " scrollPosition="
                r0.append(r1)
                int r2 = r2.f30533a
                java.lang.String r1 = "}"
                java.lang.String r2 = G8.m.b(r2, r1, r0)
                return r2
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                int r0 = r0.f30533a
                r1.writeInt(r0)
                return
        }
    }

    static {
            r0 = 4605200834963974390(0x3fe8f5c28f5c28f6, double:0.78)
            double r0 = java.lang.Math.log(r0)
            r2 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
            double r2 = java.lang.Math.log(r2)
            double r0 = r0 / r2
            float r0 = (float) r0
            androidx.core.widget.NestedScrollView.f30502h0 = r0
            androidx.core.widget.NestedScrollView$a r0 = new androidx.core.widget.NestedScrollView$a
            r0.<init>()
            androidx.core.widget.NestedScrollView.f30503i0 = r0
            r0 = 16843130(0x101017a, float:2.3694617E-38)
            int[] r0 = new int[]{r0}
            androidx.core.widget.NestedScrollView.f30504j0 = r0
            return
    }

    public NestedScrollView(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public NestedScrollView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969654(0x7f040436, float:1.7547996E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public NestedScrollView(android.content.Context r6, android.util.AttributeSet r7, int r8) {
            r5 = this;
            r5.<init>(r6, r7, r8)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r5.f30517c = r0
            r0 = 1
            r5.f30528j = r0
            r1 = 0
            r5.f30529k = r1
            r2 = 0
            r5.l = r2
            r5.f30530x = r1
            r5.f30506L = r0
            r2 = -1
            r5.f30510U = r2
            r2 = 2
            int[] r3 = new int[r2]
            r5.f30511V = r3
            int[] r2 = new int[r2]
            r5.f30512W = r2
            androidx.core.widget.NestedScrollView$c r2 = new androidx.core.widget.NestedScrollView$c
            r2.<init>(r5)
            x2.d r3 = new x2.d
            android.content.Context r4 = r5.getContext()
            r3.<init>(r4, r2)
            r5.f30526g0 = r3
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 31
            if (r2 < r3) goto L3e
            android.widget.EdgeEffect r4 = B2.b.C0011b.a(r6, r7)
            goto L43
        L3e:
            android.widget.EdgeEffect r4 = new android.widget.EdgeEffect
            r4.<init>(r6)
        L43:
            r5.f30521e = r4
            if (r2 < r3) goto L4c
            android.widget.EdgeEffect r2 = B2.b.C0011b.a(r6, r7)
            goto L51
        L4c:
            android.widget.EdgeEffect r2 = new android.widget.EdgeEffect
            r2.<init>(r6)
        L51:
            r5.f30523f = r2
            android.content.res.Resources r2 = r6.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            float r2 = r2.density
            r3 = 1126170624(0x43200000, float:160.0)
            float r2 = r2 * r3
            r3 = 1136724797(0x43c10b3d, float:386.0878)
            float r2 = r2 * r3
            r3 = 1062668861(0x3f570a3d, float:0.84)
            float r2 = r2 * r3
            r5.f30513a = r2
            android.widget.OverScroller r2 = new android.widget.OverScroller
            android.content.Context r3 = r5.getContext()
            r2.<init>(r3)
            r5.f30519d = r2
            r5.setFocusable(r0)
            r2 = 262144(0x40000, float:3.67342E-40)
            r5.setDescendantFocusability(r2)
            r5.setWillNotDraw(r1)
            android.content.Context r2 = r5.getContext()
            android.view.ViewConfiguration r2 = android.view.ViewConfiguration.get(r2)
            int r3 = r2.getScaledTouchSlop()
            r5.f30507M = r3
            int r3 = r2.getScaledMinimumFlingVelocity()
            r5.f30508Q = r3
            int r2 = r2.getScaledMaximumFlingVelocity()
            r5.f30509T = r2
            int[] r2 = androidx.core.widget.NestedScrollView.f30504j0
            android.content.res.TypedArray r6 = r6.obtainStyledAttributes(r7, r2, r8, r1)
            boolean r7 = r6.getBoolean(r1, r1)
            r5.setFillViewport(r7)
            r6.recycle()
            x2.p r6 = new x2.p
            r6.<init>()
            r5.f30520d0 = r6
            x2.m r6 = new x2.m
            r6.<init>(r5)
            r5.f30522e0 = r6
            r5.setNestedScrollingEnabled(r0)
            androidx.core.widget.NestedScrollView$a r6 = androidx.core.widget.NestedScrollView.f30503i0
            p468x2.E.k(r5, r6)
            return
    }

    public static boolean f(android.view.View r1, androidx.core.widget.NestedScrollView r2) {
            if (r1 != r2) goto L3
            goto L13
        L3:
            android.view.ViewParent r1 = r1.getParent()
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L15
            android.view.View r1 = (android.view.View) r1
            boolean r1 = f(r1, r2)
            if (r1 == 0) goto L15
        L13:
            r1 = 1
            return r1
        L15:
            r1 = 0
            return r1
    }

    private p468x2.C6776u getScrollFeedbackProvider() {
            r1 = this;
            x2.u r0 = r1.f30525g
            if (r0 != 0) goto Lb
            x2.u r0 = new x2.u
            r0.<init>(r1)
            r1.f30525g = r0
        Lb:
            x2.u r1 = r1.f30525g
            return r1
    }

    public final boolean a(int r11) {
            r10 = this;
            android.view.View r1 = r10.findFocus()
            if (r1 != r10) goto L7
            r1 = 0
        L7:
            r7 = r1
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            android.view.View r8 = r1.findNextFocus(r10, r7, r11)
            int r1 = r10.getMaxScrollAmount()
            r9 = 0
            if (r8 == 0) goto L3a
            int r2 = r10.getHeight()
            boolean r2 = r10.g(r8, r1, r2)
            if (r2 == 0) goto L3a
            android.graphics.Rect r1 = r10.f30517c
            r8.getDrawingRect(r1)
            r10.offsetDescendantRectToMyCoords(r8, r1)
            int r1 = r10.b(r1)
            r5 = 1
            r6 = 1
            r2 = -1
            r3 = 0
            r4 = 0
            r0 = r10
            r0.s(r1, r2, r3, r4, r5, r6)
            r8.requestFocus(r11)
            goto L87
        L3a:
            r2 = 33
            r3 = 130(0x82, float:1.82E-43)
            if (r11 != r2) goto L4b
            int r2 = r10.getScrollY()
            if (r2 >= r1) goto L4b
            int r1 = r10.getScrollY()
            goto L77
        L4b:
            if (r11 != r3) goto L77
            int r2 = r10.getChildCount()
            if (r2 <= 0) goto L77
            android.view.View r2 = r10.getChildAt(r9)
            android.view.ViewGroup$LayoutParams r4 = r2.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r4 = (android.widget.FrameLayout.LayoutParams) r4
            int r2 = r2.getBottom()
            int r4 = r4.bottomMargin
            int r2 = r2 + r4
            int r4 = r10.getScrollY()
            int r5 = r10.getHeight()
            int r5 = r5 + r4
            int r4 = r10.getPaddingBottom()
            int r5 = r5 - r4
            int r2 = r2 - r5
            int r1 = java.lang.Math.min(r2, r1)
        L77:
            if (r1 != 0) goto L7a
            return r9
        L7a:
            if (r11 != r3) goto L7d
            goto L7e
        L7d:
            int r1 = -r1
        L7e:
            r5 = 1
            r6 = 1
            r2 = -1
            r3 = 0
            r4 = 0
            r0 = r10
            r0.s(r1, r2, r3, r4, r5, r6)
        L87:
            r1 = 1
            if (r7 == 0) goto La9
            boolean r2 = r7.isFocused()
            if (r2 == 0) goto La9
            int r2 = r10.getHeight()
            boolean r2 = r10.g(r7, r9, r2)
            if (r2 != 0) goto La9
            int r2 = r10.getDescendantFocusability()
            r3 = 131072(0x20000, float:1.83671E-40)
            r10.setDescendantFocusability(r3)
            r10.requestFocus()
            r10.setDescendantFocusability(r2)
        La9:
            return r1
    }

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r2) {
            r1 = this;
            int r0 = r1.getChildCount()
            if (r0 > 0) goto La
            super.addView(r2)
            return
        La:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "ScrollView can host only one direct child"
            r1.<init>(r2)
            throw r1
    }

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r2, int r3) {
            r1 = this;
            int r0 = r1.getChildCount()
            if (r0 > 0) goto La
            super.addView(r2, r3)
            return
        La:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "ScrollView can host only one direct child"
            r1.<init>(r2)
            throw r1
    }

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r2, int r3, android.view.ViewGroup.LayoutParams r4) {
            r1 = this;
            int r0 = r1.getChildCount()
            if (r0 > 0) goto La
            super.addView(r2, r3, r4)
            return
        La:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "ScrollView can host only one direct child"
            r1.<init>(r2)
            throw r1
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(android.view.View r2, android.view.ViewGroup.LayoutParams r3) {
            r1 = this;
            int r0 = r1.getChildCount()
            if (r0 > 0) goto La
            super.addView(r2, r3)
            return
        La:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "ScrollView can host only one direct child"
            r1.<init>(r2)
            throw r1
    }

    public final int b(android.graphics.Rect r11) {
            r10 = this;
            int r0 = r10.getChildCount()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r0 = r10.getHeight()
            int r2 = r10.getScrollY()
            int r3 = r2 + r0
            int r4 = r10.getVerticalFadingEdgeLength()
            int r5 = r11.top
            if (r5 <= 0) goto L1b
            int r2 = r2 + r4
        L1b:
            android.view.View r5 = r10.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r6 = r5.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r6 = (android.widget.FrameLayout.LayoutParams) r6
            int r7 = r11.bottom
            int r8 = r5.getHeight()
            int r9 = r6.topMargin
            int r8 = r8 + r9
            int r9 = r6.bottomMargin
            int r8 = r8 + r9
            if (r7 >= r8) goto L36
            int r4 = r3 - r4
            goto L37
        L36:
            r4 = r3
        L37:
            int r7 = r11.bottom
            if (r7 <= r4) goto L59
            int r8 = r11.top
            if (r8 <= r2) goto L59
            int r10 = r11.height()
            if (r10 <= r0) goto L49
            int r10 = r11.top
            int r10 = r10 - r2
            goto L4c
        L49:
            int r10 = r11.bottom
            int r10 = r10 - r4
        L4c:
            int r11 = r5.getBottom()
            int r0 = r6.bottomMargin
            int r11 = r11 + r0
            int r11 = r11 - r3
            int r10 = java.lang.Math.min(r10, r11)
            return r10
        L59:
            int r3 = r11.top
            if (r3 >= r2) goto L78
            if (r7 >= r4) goto L78
            int r3 = r11.height()
            if (r3 <= r0) goto L6a
            int r11 = r11.bottom
            int r4 = r4 - r11
            int r1 = r1 - r4
            goto L6e
        L6a:
            int r11 = r11.top
            int r2 = r2 - r11
            int r1 = r1 - r2
        L6e:
            int r10 = r10.getScrollY()
            int r10 = -r10
            int r10 = java.lang.Math.max(r1, r10)
            return r10
        L78:
            return r1
    }

    public final boolean c(android.view.KeyEvent r6) {
            r5 = this;
            android.graphics.Rect r0 = r5.f30517c
            r0.setEmpty()
            int r0 = r5.getChildCount()
            r1 = 0
            r2 = 130(0x82, float:1.82E-43)
            if (r0 <= 0) goto L98
            android.view.View r0 = r5.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r3 = (android.widget.FrameLayout.LayoutParams) r3
            int r0 = r0.getHeight()
            int r4 = r3.topMargin
            int r0 = r0 + r4
            int r3 = r3.bottomMargin
            int r0 = r0 + r3
            int r3 = r5.getHeight()
            int r4 = r5.getPaddingTop()
            int r3 = r3 - r4
            int r4 = r5.getPaddingBottom()
            int r3 = r3 - r4
            if (r0 <= r3) goto L98
            int r0 = r6.getAction()
            if (r0 != 0) goto Lc0
            int r0 = r6.getKeyCode()
            r3 = 19
            r4 = 33
            if (r0 == r3) goto L88
            r3 = 20
            if (r0 == r3) goto L78
            r3 = 62
            if (r0 == r3) goto L6d
            r6 = 92
            if (r0 == r6) goto L68
            r6 = 93
            if (r0 == r6) goto L63
            r6 = 122(0x7a, float:1.71E-43)
            if (r0 == r6) goto L5f
            r6 = 123(0x7b, float:1.72E-43)
            if (r0 == r6) goto L5b
            goto Lc0
        L5b:
            r5.q(r2)
            return r1
        L5f:
            r5.q(r4)
            return r1
        L63:
            boolean r5 = r5.e(r2)
            return r5
        L68:
            boolean r5 = r5.e(r4)
            return r5
        L6d:
            boolean r6 = r6.isShiftPressed()
            if (r6 == 0) goto L74
            r2 = r4
        L74:
            r5.q(r2)
            return r1
        L78:
            boolean r6 = r6.isAltPressed()
            if (r6 == 0) goto L83
            boolean r5 = r5.e(r2)
            return r5
        L83:
            boolean r5 = r5.a(r2)
            return r5
        L88:
            boolean r6 = r6.isAltPressed()
            if (r6 == 0) goto L93
            boolean r5 = r5.e(r4)
            return r5
        L93:
            boolean r5 = r5.a(r4)
            return r5
        L98:
            boolean r0 = r5.isFocused()
            if (r0 == 0) goto Lc0
            int r6 = r6.getKeyCode()
            r0 = 4
            if (r6 == r0) goto Lc0
            android.view.View r6 = r5.findFocus()
            if (r6 != r5) goto Lac
            r6 = 0
        Lac:
            android.view.FocusFinder r0 = android.view.FocusFinder.getInstance()
            android.view.View r6 = r0.findNextFocus(r5, r6, r2)
            if (r6 == 0) goto Lc0
            if (r6 == r5) goto Lc0
            boolean r5 = r6.requestFocus(r2)
            if (r5 == 0) goto Lc0
            r5 = 1
            return r5
        Lc0:
            return r1
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
            r0 = this;
            int r0 = super.computeHorizontalScrollExtent()
            return r0
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
            r0 = this;
            int r0 = super.computeHorizontalScrollOffset()
            return r0
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
            r0 = this;
            int r0 = super.computeHorizontalScrollRange()
            return r0
    }

    @Override // android.view.View
    public final void computeScroll() {
            r17 = this;
            r0 = r17
            android.widget.OverScroller r1 = r0.f30519d
            boolean r1 = r1.isFinished()
            if (r1 == 0) goto Lb
            return
        Lb:
            android.widget.OverScroller r1 = r0.f30519d
            r1.computeScrollOffset()
            android.widget.OverScroller r1 = r0.f30519d
            int r1 = r1.getCurrY()
            int r2 = r0.f30516b0
            int r2 = r1 - r2
            int r3 = r0.getHeight()
            android.widget.EdgeEffect r4 = r0.f30523f
            android.widget.EdgeEffect r5 = r0.f30521e
            r6 = 1056964608(0x3f000000, float:0.5)
            r7 = 0
            r8 = 1082130432(0x40800000, float:4.0)
            if (r2 <= 0) goto L4a
            float r9 = B2.b.a(r5)
            int r9 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r9 == 0) goto L4a
            int r7 = -r2
            float r7 = (float) r7
            float r7 = r7 * r8
            float r9 = (float) r3
            float r7 = r7 / r9
            int r3 = -r3
            float r3 = (float) r3
            float r3 = r3 / r8
            float r6 = B2.b.b(r5, r7, r6)
            float r6 = r6 * r3
            int r3 = java.lang.Math.round(r6)
            if (r3 == r2) goto L47
            r5.finish()
        L47:
            int r2 = r2 - r3
        L48:
            r8 = r2
            goto L68
        L4a:
            if (r2 >= 0) goto L48
            float r9 = B2.b.a(r4)
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 == 0) goto L48
            float r7 = (float) r2
            float r7 = r7 * r8
            float r3 = (float) r3
            float r7 = r7 / r3
            float r3 = r3 / r8
            float r6 = B2.b.b(r4, r7, r6)
            float r6 = r6 * r3
            int r3 = java.lang.Math.round(r6)
            if (r3 == r2) goto L47
            r4.finish()
            goto L47
        L68:
            r0.f30516b0 = r1
            int[] r10 = r0.f30512W
            r1 = 1
            r2 = 0
            r10[r1] = r2
            r11 = 0
            x2.m r6 = r0.f30522e0
            r7 = 0
            r9 = 1
            r6.c(r7, r8, r9, r10, r11)
            r16 = r10
            r3 = r16[r1]
            int r8 = r8 - r3
            int r3 = r0.getScrollRange()
            int r6 = android.os.Build.VERSION.SDK_INT
            r7 = 35
            if (r6 < r7) goto L94
            android.widget.OverScroller r6 = r0.f30519d
            float r6 = r6.getCurrVelocity()
            float r6 = java.lang.Math.abs(r6)
            androidx.core.widget.NestedScrollView.b.a(r0, r6)
        L94:
            if (r8 == 0) goto Lb9
            int r6 = r0.getScrollY()
            int r7 = r0.getScrollX()
            r0.p(r8, r7, r6, r3)
            int r7 = r0.getScrollY()
            int r11 = r7 - r6
            int r13 = r8 - r11
            r16[r1] = r2
            r10 = 0
            r12 = 0
            x2.m r9 = r0.f30522e0
            int[] r14 = r0.f30511V
            r15 = 1
            r9.d(r10, r11, r12, r13, r14, r15, r16)
            r2 = r16[r1]
            int r8 = r13 - r2
        Lb9:
            if (r8 == 0) goto Lf0
            int r2 = r0.getOverScrollMode()
            if (r2 == 0) goto Lc5
            if (r2 != r1) goto Le8
            if (r3 <= 0) goto Le8
        Lc5:
            if (r8 >= 0) goto Ld8
            boolean r2 = r5.isFinished()
            if (r2 == 0) goto Le8
            android.widget.OverScroller r2 = r0.f30519d
            float r2 = r2.getCurrVelocity()
            int r2 = (int) r2
            r5.onAbsorb(r2)
            goto Le8
        Ld8:
            boolean r2 = r4.isFinished()
            if (r2 == 0) goto Le8
            android.widget.OverScroller r2 = r0.f30519d
            float r2 = r2.getCurrVelocity()
            int r2 = (int) r2
            r4.onAbsorb(r2)
        Le8:
            android.widget.OverScroller r2 = r0.f30519d
            r2.abortAnimation()
            r0.w(r1)
        Lf0:
            android.widget.OverScroller r2 = r0.f30519d
            boolean r2 = r2.isFinished()
            if (r2 != 0) goto Lfc
            r0.postInvalidateOnAnimation()
            return
        Lfc:
            r0.w(r1)
            return
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
            r0 = this;
            int r0 = super.computeVerticalScrollExtent()
            return r0
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
            r1 = this;
            r0 = 0
            int r1 = super.computeVerticalScrollOffset()
            int r1 = java.lang.Math.max(r0, r1)
            return r1
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
            r4 = this;
            int r0 = r4.getChildCount()
            int r1 = r4.getHeight()
            int r2 = r4.getPaddingBottom()
            int r1 = r1 - r2
            int r2 = r4.getPaddingTop()
            int r1 = r1 - r2
            if (r0 != 0) goto L15
            return r1
        L15:
            r0 = 0
            android.view.View r2 = r4.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r3 = (android.widget.FrameLayout.LayoutParams) r3
            int r2 = r2.getBottom()
            int r3 = r3.bottomMargin
            int r2 = r2 + r3
            int r4 = r4.getScrollY()
            int r1 = r2 - r1
            int r0 = java.lang.Math.max(r0, r1)
            if (r4 >= 0) goto L35
            int r2 = r2 - r4
            return r2
        L35:
            if (r4 <= r0) goto L3a
            int r4 = r4 - r0
            int r4 = r4 + r2
            return r4
        L3a:
            return r2
    }

    public final void d(int r13) {
            r12 = this;
            int r0 = r12.getChildCount()
            if (r0 <= 0) goto L41
            android.widget.OverScroller r1 = r12.f30519d
            int r2 = r12.getScrollX()
            int r3 = r12.getScrollY()
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r9 = 2147483647(0x7fffffff, float:NaN)
            r4 = 0
            r6 = 0
            r7 = 0
            r10 = 0
            r11 = 0
            r5 = r13
            r1.fling(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r13 = 2
            x2.m r0 = r12.f30522e0
            r1 = 1
            r0.h(r13, r1)
            int r13 = r12.getScrollY()
            r12.f30516b0 = r13
            r12.postInvalidateOnAnimation()
            int r13 = android.os.Build.VERSION.SDK_INT
            r0 = 35
            if (r13 < r0) goto L41
            android.widget.OverScroller r13 = r12.f30519d
            float r13 = r13.getCurrVelocity()
            float r13 = java.lang.Math.abs(r13)
            androidx.core.widget.NestedScrollView.b.a(r12, r13)
        L41:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(android.view.KeyEvent r2) {
            r1 = this;
            boolean r0 = super.dispatchKeyEvent(r2)
            if (r0 != 0) goto Lf
            boolean r1 = r1.c(r2)
            if (r1 == 0) goto Ld
            goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float r1, float r2, boolean r3) {
            r0 = this;
            x2.m r0 = r0.f30522e0
            boolean r0 = r0.a(r1, r2, r3)
            return r0
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float r1, float r2) {
            r0 = this;
            x2.m r0 = r0.f30522e0
            boolean r0 = r0.b(r1, r2)
            return r0
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int r7, int r8, int[] r9, int[] r10) {
            r6 = this;
            x2.m r0 = r6.f30522e0
            r3 = 0
            r1 = r7
            r2 = r8
            r4 = r9
            r5 = r10
            boolean r6 = r0.c(r1, r2, r3, r4, r5)
            return r6
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int r9, int r10, int r11, int r12, int[] r13) {
            r8 = this;
            r6 = 0
            r7 = 0
            x2.m r0 = r8.f30522e0
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            boolean r8 = r0.d(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    @Override // android.view.View
    public final void draw(android.graphics.Canvas r11) {
            r10 = this;
            super.draw(r11)
            int r0 = r10.getScrollY()
            android.widget.EdgeEffect r1 = r10.f30521e
            boolean r2 = r1.isFinished()
            r3 = 0
            if (r2 != 0) goto L5f
            int r2 = r11.save()
            int r4 = r10.getWidth()
            int r5 = r10.getHeight()
            int r6 = java.lang.Math.min(r3, r0)
            boolean r7 = r10.getClipToPadding()
            if (r7 == 0) goto L35
            int r7 = r10.getPaddingLeft()
            int r8 = r10.getPaddingRight()
            int r8 = r8 + r7
            int r4 = r4 - r8
            int r7 = r10.getPaddingLeft()
            goto L36
        L35:
            r7 = r3
        L36:
            boolean r8 = r10.getClipToPadding()
            if (r8 == 0) goto L4b
            int r8 = r10.getPaddingTop()
            int r9 = r10.getPaddingBottom()
            int r9 = r9 + r8
            int r5 = r5 - r9
            int r8 = r10.getPaddingTop()
            int r6 = r6 + r8
        L4b:
            float r7 = (float) r7
            float r6 = (float) r6
            r11.translate(r7, r6)
            r1.setSize(r4, r5)
            boolean r1 = r1.draw(r11)
            if (r1 == 0) goto L5c
            r10.postInvalidateOnAnimation()
        L5c:
            r11.restoreToCount(r2)
        L5f:
            android.widget.EdgeEffect r1 = r10.f30523f
            boolean r2 = r1.isFinished()
            if (r2 != 0) goto Lc1
            int r2 = r11.save()
            int r4 = r10.getWidth()
            int r5 = r10.getHeight()
            int r6 = r10.getScrollRange()
            int r0 = java.lang.Math.max(r6, r0)
            int r0 = r0 + r5
            boolean r6 = r10.getClipToPadding()
            if (r6 == 0) goto L90
            int r3 = r10.getPaddingLeft()
            int r6 = r10.getPaddingRight()
            int r6 = r6 + r3
            int r4 = r4 - r6
            int r3 = r10.getPaddingLeft()
        L90:
            boolean r6 = r10.getClipToPadding()
            if (r6 == 0) goto La5
            int r6 = r10.getPaddingTop()
            int r7 = r10.getPaddingBottom()
            int r7 = r7 + r6
            int r5 = r5 - r7
            int r6 = r10.getPaddingBottom()
            int r0 = r0 - r6
        La5:
            int r3 = r3 - r4
            float r3 = (float) r3
            float r0 = (float) r0
            r11.translate(r3, r0)
            float r0 = (float) r4
            r3 = 0
            r6 = 1127481344(0x43340000, float:180.0)
            r11.rotate(r6, r0, r3)
            r1.setSize(r4, r5)
            boolean r0 = r1.draw(r11)
            if (r0 == 0) goto Lbe
            r10.postInvalidateOnAnimation()
        Lbe:
            r11.restoreToCount(r2)
        Lc1:
            return
    }

    public final boolean e(int r6) {
            r5 = this;
            r0 = 130(0x82, float:1.82E-43)
            r1 = 0
            r2 = 1
            if (r6 != r0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            int r3 = r5.getHeight()
            android.graphics.Rect r4 = r5.f30517c
            r4.top = r1
            r4.bottom = r3
            if (r0 == 0) goto L37
            int r0 = r5.getChildCount()
            if (r0 <= 0) goto L37
            int r0 = r0 - r2
            android.view.View r0 = r5.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            int r0 = r0.getBottom()
            int r1 = r1.bottomMargin
            int r0 = r0 + r1
            int r1 = r5.getPaddingBottom()
            int r1 = r1 + r0
            r4.bottom = r1
            int r1 = r1 - r3
            r4.top = r1
        L37:
            int r0 = r4.top
            int r1 = r4.bottom
            boolean r5 = r5.r(r6, r0, r1)
            return r5
    }

    public final boolean g(android.view.View r3, int r4, int r5) {
            r2 = this;
            android.graphics.Rect r0 = r2.f30517c
            r3.getDrawingRect(r0)
            r2.offsetDescendantRectToMyCoords(r3, r0)
            int r3 = r0.bottom
            int r3 = r3 + r4
            int r1 = r2.getScrollY()
            if (r3 < r1) goto L1d
            int r3 = r0.top
            int r3 = r3 - r4
            int r2 = r2.getScrollY()
            int r2 = r2 + r5
            if (r3 > r2) goto L1d
            r2 = 1
            return r2
        L1d:
            r2 = 0
            return r2
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
            r5 = this;
            int r0 = r5.getChildCount()
            if (r0 != 0) goto L8
            r5 = 0
            return r5
        L8:
            r0 = 0
            android.view.View r0 = r5.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            int r2 = r5.getVerticalFadingEdgeLength()
            int r3 = r5.getHeight()
            int r4 = r5.getPaddingBottom()
            int r3 = r3 - r4
            int r0 = r0.getBottom()
            int r1 = r1.bottomMargin
            int r0 = r0 + r1
            int r5 = r5.getScrollY()
            int r0 = r0 - r5
            int r0 = r0 - r3
            if (r0 >= r2) goto L33
            float r5 = (float) r0
            float r0 = (float) r2
            float r5 = r5 / r0
            return r5
        L33:
            r5 = 1065353216(0x3f800000, float:1.0)
            return r5
    }

    public int getMaxScrollAmount() {
            r1 = this;
            int r1 = r1.getHeight()
            float r1 = (float) r1
            r0 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 * r0
            int r1 = (int) r1
            return r1
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
            r1 = this;
            x2.p r1 = r1.f30520d0
            int r0 = r1.f82877a
            int r1 = r1.f82878b
            r1 = r1 | r0
            return r1
    }

    public int getScrollRange() {
            r4 = this;
            int r0 = r4.getChildCount()
            r1 = 0
            if (r0 <= 0) goto L2f
            android.view.View r0 = r4.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r2 = (android.widget.FrameLayout.LayoutParams) r2
            int r0 = r0.getHeight()
            int r3 = r2.topMargin
            int r0 = r0 + r3
            int r2 = r2.bottomMargin
            int r0 = r0 + r2
            int r2 = r4.getHeight()
            int r3 = r4.getPaddingTop()
            int r2 = r2 - r3
            int r4 = r4.getPaddingBottom()
            int r2 = r2 - r4
            int r0 = r0 - r2
            int r4 = java.lang.Math.max(r1, r0)
            return r4
        L2f:
            return r1
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
            r1 = this;
            int r0 = r1.getChildCount()
            if (r0 != 0) goto L8
            r1 = 0
            return r1
        L8:
            int r0 = r1.getVerticalFadingEdgeLength()
            int r1 = r1.getScrollY()
            if (r1 >= r0) goto L16
            float r1 = (float) r1
            float r0 = (float) r0
            float r1 = r1 / r0
            return r1
        L16:
            r1 = 1065353216(0x3f800000, float:1.0)
            return r1
    }

    public float getVerticalScrollFactorCompat() {
            r5 = this;
            float r0 = r5.f30524f0
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L35
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            android.content.Context r1 = r5.getContext()
            android.content.res.Resources$Theme r2 = r1.getTheme()
            r3 = 16842829(0x101004d, float:2.3693774E-38)
            r4 = 1
            boolean r2 = r2.resolveAttribute(r3, r0, r4)
            if (r2 == 0) goto L2d
            android.content.res.Resources r1 = r1.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r0 = r0.getDimension(r1)
            r5.f30524f0 = r0
            goto L35
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Expected theme to define listPreferredItemHeight."
            r5.<init>(r0)
            throw r5
        L35:
            float r5 = r5.f30524f0
            return r5
    }

    public final void h(int r11, int r12, int[] r13) {
            r10 = this;
            int r0 = r10.getScrollY()
            r1 = 0
            r10.scrollBy(r1, r11)
            int r1 = r10.getScrollY()
            int r4 = r1 - r0
            if (r13 == 0) goto L16
            r0 = 1
            r1 = r13[r0]
            int r1 = r1 + r4
            r13[r0] = r1
        L16:
            int r6 = r11 - r4
            r7 = 0
            x2.m r2 = r10.f30522e0
            r3 = 0
            r5 = 0
            r8 = r12
            r9 = r13
            r2.d(r3, r4, r5, r6, r7, r8, r9)
            return
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
            r1 = this;
            x2.m r1 = r1.f30522e0
            r0 = 0
            boolean r1 = r1.f(r0)
            return r1
    }

    @Override // p468x2.InterfaceC6770n
    public final void i(android.view.View r1, android.view.View r2, int r3, int r4) {
            r0 = this;
            r1 = 1
            x2.p r2 = r0.f30520d0
            if (r4 != r1) goto L8
            r2.f82878b = r3
            goto La
        L8:
            r2.f82877a = r3
        La:
            r1 = 2
            x2.m r0 = r0.f30522e0
            r0.h(r1, r4)
            return
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
            r0 = this;
            x2.m r0 = r0.f30522e0
            boolean r0 = r0.f82875d
            return r0
    }

    @Override // p468x2.InterfaceC6770n
    public final void j(android.view.View r3, int r4) {
            r2 = this;
            x2.p r3 = r2.f30520d0
            r0 = 1
            r1 = 0
            if (r4 != r0) goto L9
            r3.f82878b = r1
            goto Lb
        L9:
            r3.f82877a = r1
        Lb:
            r2.w(r4)
            return
    }

    @Override // p468x2.InterfaceC6770n
    public final void k(android.view.View r1, int r2, int r3, int[] r4, int r5) {
            r0 = this;
            r1 = r2
            r2 = r3
            r3 = r5
            r5 = 0
            x2.m r0 = r0.f30522e0
            r0.c(r1, r2, r3, r4, r5)
            return
    }

    public final void l(android.view.MotionEvent r4) {
            r3 = this;
            int r0 = r4.getActionIndex()
            int r1 = r4.getPointerId(r0)
            int r2 = r3.f30510U
            if (r1 != r2) goto L25
            if (r0 != 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            float r1 = r4.getY(r0)
            int r1 = (int) r1
            r3.f30527h = r1
            int r4 = r4.getPointerId(r0)
            r3.f30510U = r4
            android.view.VelocityTracker r3 = r3.f30531y
            if (r3 == 0) goto L25
            r3.clear()
        L25:
            return
    }

    @Override // p468x2.InterfaceC6771o
    public final void m(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int[] r7) {
            r0 = this;
            r0.h(r5, r6, r7)
            return
    }

    @Override // android.view.ViewGroup
    public final void measureChild(android.view.View r2, int r3, int r4) {
            r1 = this;
            android.view.ViewGroup$LayoutParams r4 = r2.getLayoutParams()
            int r0 = r1.getPaddingLeft()
            int r1 = r1.getPaddingRight()
            int r1 = r1 + r0
            int r4 = r4.width
            int r1 = android.view.ViewGroup.getChildMeasureSpec(r3, r1, r4)
            r3 = 0
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)
            r2.measure(r1, r3)
            return
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(android.view.View r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            android.view.ViewGroup$LayoutParams r4 = r1.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r4 = (android.view.ViewGroup.MarginLayoutParams) r4
            int r5 = r0.getPaddingLeft()
            int r0 = r0.getPaddingRight()
            int r0 = r0 + r5
            int r5 = r4.leftMargin
            int r0 = r0 + r5
            int r5 = r4.rightMargin
            int r0 = r0 + r5
            int r0 = r0 + r3
            int r3 = r4.width
            int r0 = android.view.ViewGroup.getChildMeasureSpec(r2, r0, r3)
            int r2 = r4.topMargin
            int r3 = r4.bottomMargin
            int r2 = r2 + r3
            r3 = 0
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r3)
            r1.measure(r0, r2)
            return
    }

    @Override // p468x2.InterfaceC6770n
    public final void n(android.view.View r1, int r2, int r3, int r4, int r5, int r6) {
            r0 = this;
            r1 = 0
            r0.h(r5, r6, r1)
            return
    }

    @Override // p468x2.InterfaceC6770n
    public final boolean o(android.view.View r1, android.view.View r2, int r3, int r4) {
            r0 = this;
            r0 = r3 & 2
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r1 = this;
            super.onAttachedToWindow()
            r0 = 0
            r1.f30529k = r0
            return
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(android.view.MotionEvent r29) {
            r28 = this;
            r0 = r28
            r3 = r29
            int r1 = r3.getAction()
            r2 = 8
            if (r1 != r2) goto L34c
            boolean r1 = r0.f30530x
            if (r1 != 0) goto L34c
            int r1 = r3.getSource()
            r10 = 2
            r1 = r1 & r10
            if (r1 != r10) goto L1a
            r1 = 1
            goto L1b
        L1a:
            r1 = 0
        L1b:
            r11 = 0
            r12 = 4194304(0x400000, float:5.877472E-39)
            r13 = 26
            if (r1 == 0) goto L33
            r1 = 9
            float r2 = r3.getAxisValue(r1)
            float r4 = r3.getX()
            int r4 = (int) r4
            r27 = r2
            r2 = r1
            r1 = r27
            goto L4a
        L33:
            int r1 = r3.getSource()
            r1 = r1 & r12
            if (r1 != r12) goto L47
            float r2 = r3.getAxisValue(r13)
            int r1 = r0.getWidth()
            int r4 = r1 / 2
            r1 = r2
            r2 = r13
            goto L4a
        L47:
            r1 = r11
            r2 = 0
            r4 = 0
        L4a:
            int r5 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r5 == 0) goto L34c
            float r5 = r0.getVerticalScrollFactorCompat()
            float r5 = r5 * r1
            int r1 = (int) r5
            int r5 = r3.getSource()
            r6 = 8194(0x2002, float:1.1482E-41)
            r5 = r5 & r6
            if (r5 != r6) goto L5f
            r6 = 1
            goto L60
        L5f:
            r6 = 0
        L60:
            int r1 = -r1
            r5 = 1
            r0.s(r1, r2, r3, r4, r5, r6)
            if (r2 == 0) goto L322
            x2.d r0 = r0.f30526g0
            r0.getClass()
            int r1 = r3.getSource()
            int r4 = r3.getDeviceId()
            int r5 = r0.f82860f
            int[] r6 = r0.f82862h
            r15 = 34
            if (r5 != r1) goto L8e
            int r5 = r0.f82861g
            if (r5 != r4) goto L8e
            int r5 = r0.f82859e
            if (r5 == r2) goto L85
            goto L8e
        L85:
            r9 = 0
            r16 = 1
            r18 = 20
            r20 = 0
            goto L13a
        L8e:
            android.content.Context r5 = r0.f82855a
            r16 = 1
            android.view.ViewConfiguration r8 = android.view.ViewConfiguration.get(r5)
            int r10 = r3.getDeviceId()
            r18 = 20
            int r7 = r3.getSource()
            int r11 = android.os.Build.VERSION.SDK_INT
            r20 = 0
            java.lang.String r9 = "android"
            java.lang.String r14 = "dimen"
            r13 = -1
            if (r11 < r15) goto Lb0
            int r7 = p468x2.F.b(r8, r10, r2, r7)
            goto Le4
        Lb0:
            android.view.InputDevice r10 = android.view.InputDevice.getDevice(r10)
            if (r10 == 0) goto Le1
            android.view.InputDevice$MotionRange r10 = r10.getMotionRange(r2, r7)
            if (r10 == 0) goto Le1
            android.content.res.Resources r10 = r5.getResources()
            if (r7 != r12) goto Lcd
            r7 = 26
            if (r2 != r7) goto Lcd
            java.lang.String r7 = "config_viewMinRotaryEncoderFlingVelocity"
            int r7 = r10.getIdentifier(r7, r14, r9)
            goto Lce
        Lcd:
            r7 = r13
        Lce:
            java.util.Objects.requireNonNull(r8)
            if (r7 == r13) goto Ldc
            if (r7 == 0) goto Le1
            int r7 = r10.getDimensionPixelSize(r7)
            if (r7 >= 0) goto Le4
            goto Le1
        Ldc:
            int r7 = r8.getScaledMinimumFlingVelocity()
            goto Le4
        Le1:
            r7 = 2147483647(0x7fffffff, float:NaN)
        Le4:
            r6[r20] = r7
            int r7 = r3.getDeviceId()
            int r10 = r3.getSource()
            if (r11 < r15) goto Lf5
            int r5 = p468x2.F.a(r8, r7, r2, r10)
            goto L130
        Lf5:
            android.view.InputDevice r7 = android.view.InputDevice.getDevice(r7)
            if (r7 == 0) goto L104
            android.view.InputDevice$MotionRange r7 = r7.getMotionRange(r2, r10)
            if (r7 == 0) goto L104
            r7 = r16
            goto L106
        L104:
            r7 = r20
        L106:
            r11 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r7 != 0) goto L10c
        L10a:
            r5 = r11
            goto L130
        L10c:
            android.content.res.Resources r5 = r5.getResources()
            if (r10 != r12) goto L11d
            r7 = 26
            if (r2 != r7) goto L11d
            java.lang.String r7 = "config_viewMaxRotaryEncoderFlingVelocity"
            int r7 = r5.getIdentifier(r7, r14, r9)
            goto L11e
        L11d:
            r7 = r13
        L11e:
            java.util.Objects.requireNonNull(r8)
            if (r7 == r13) goto L12c
            if (r7 == 0) goto L10a
            int r5 = r5.getDimensionPixelSize(r7)
            if (r5 >= 0) goto L130
            goto L10a
        L12c:
            int r5 = r8.getScaledMaximumFlingVelocity()
        L130:
            r6[r16] = r5
            r0.f82860f = r1
            r0.f82861g = r4
            r0.f82859e = r2
            r9 = r16
        L13a:
            r1 = r6[r20]
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r1 != r4) goto L14c
            android.view.VelocityTracker r1 = r0.f82857c
            if (r1 == 0) goto L34b
            r1.recycle()
            r1 = 0
            r0.f82857c = r1
            return r16
        L14c:
            android.view.VelocityTracker r1 = r0.f82857c
            if (r1 != 0) goto L156
            android.view.VelocityTracker r1 = android.view.VelocityTracker.obtain()
            r0.f82857c = r1
        L156:
            android.view.VelocityTracker r1 = r0.f82857c
            java.util.Map<android.view.VelocityTracker, x2.z> r4 = p468x2.y.f82892a
            r1.addMovement(r3)
            int r4 = android.os.Build.VERSION.SDK_INT
            if (r4 < r15) goto L162
            goto L1be
        L162:
            int r4 = r3.getSource()
            if (r4 != r12) goto L1be
            java.util.Map<android.view.VelocityTracker, x2.z> r4 = p468x2.y.f82892a
            boolean r5 = r4.containsKey(r1)
            if (r5 != 0) goto L178
            x2.z r5 = new x2.z
            r5.<init>()
            r4.put(r1, r5)
        L178:
            java.lang.Object r4 = r4.get(r1)
            x2.z r4 = (p468x2.z) r4
            r4.getClass()
            long r7 = r3.getEventTime()
            int r5 = r4.f82896d
            long[] r10 = r4.f82894b
            if (r5 == 0) goto L19e
            int r5 = r4.f82897e
            r11 = r10[r5]
            long r11 = r7 - r11
            r13 = 40
            int r5 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r5 <= 0) goto L19e
            r5 = r20
            r4.f82896d = r5
            r5 = 0
            r4.f82895c = r5
        L19e:
            int r5 = r4.f82897e
            int r5 = r5 + 1
            int r5 = r5 % 20
            r4.f82897e = r5
            int r11 = r4.f82896d
            r12 = r18
            if (r11 == r12) goto L1b0
            int r11 = r11 + 1
            r4.f82896d = r11
        L1b0:
            r11 = 26
            float r3 = r3.getAxisValue(r11)
            float[] r11 = r4.f82893a
            r11[r5] = r3
            int r3 = r4.f82897e
            r10[r3] = r7
        L1be:
            r3 = 1000(0x3e8, float:1.401E-42)
            r4 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r1.computeCurrentVelocity(r3, r4)
            java.util.Map<android.view.VelocityTracker, x2.z> r5 = p468x2.y.f82892a
            java.lang.Object r5 = r5.get(r1)
            x2.z r5 = (p468x2.z) r5
            if (r5 == 0) goto L2c5
            int r7 = r5.f82896d
            r8 = 2
            if (r7 >= r8) goto L1db
        L1d5:
            r28 = r4
            r4 = r3
            r3 = 0
            goto L2a0
        L1db:
            int r8 = r5.f82897e
            r18 = 20
            int r10 = r8 + 20
            int r7 = r7 + (-1)
            int r10 = r10 - r7
            int r10 = r10 % 20
            long[] r7 = r5.f82894b
            r11 = r7[r8]
        L1ea:
            r13 = r7[r10]
            long r21 = r11 - r13
            r23 = 100
            int r8 = (r21 > r23 ? 1 : (r21 == r23 ? 0 : -1))
            if (r8 <= 0) goto L201
            int r8 = r5.f82896d
            int r8 = r8 + (-1)
            r5.f82896d = r8
            int r10 = r10 + 1
            r18 = 20
            int r10 = r10 % 20
            goto L1ea
        L201:
            r18 = 20
            int r8 = r5.f82896d
            r11 = 2
            if (r8 >= r11) goto L209
            goto L1d5
        L209:
            float[] r12 = r5.f82893a
            if (r8 != r11) goto L224
            int r10 = r10 + 1
            int r10 = r10 % 20
            r7 = r7[r10]
            int r11 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r11 != 0) goto L218
            goto L1d5
        L218:
            r10 = r12[r10]
            long r7 = r7 - r13
            float r7 = (float) r7
            float r7 = r10 / r7
            r28 = r4
            r4 = r3
            r3 = r7
            goto L2a0
        L224:
            r8 = 0
            r11 = 0
            r13 = 0
        L227:
            int r14 = r5.f82896d
            int r14 = r14 + (-1)
            r17 = 1073741824(0x40000000, float:2.0)
            r21 = 1065353216(0x3f800000, float:1.0)
            r22 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r11 >= r14) goto L286
            int r14 = r11 + r10
            r18 = 20
            int r23 = r14 % 20
            r23 = r7[r23]
            int r14 = r14 + 1
            int r14 = r14 % 20
            r25 = r7[r14]
            int r25 = (r25 > r23 ? 1 : (r25 == r23 ? 0 : -1))
            if (r25 != 0) goto L24a
            r28 = r4
            r4 = r16
            goto L27e
        L24a:
            int r13 = r13 + 1
            r19 = 0
            int r25 = (r8 > r19 ? 1 : (r8 == r19 ? 0 : -1))
            if (r25 >= 0) goto L254
            r21 = r22
        L254:
            float r22 = java.lang.Math.abs(r8)
            r28 = r4
            float r4 = r22 * r17
            double r3 = (double) r4
            double r3 = java.lang.Math.sqrt(r3)
            float r3 = (float) r3
            float r21 = r21 * r3
            r3 = r12[r14]
            r25 = r7[r14]
            r14 = r3
            long r3 = r25 - r23
            float r3 = (float) r3
            float r3 = r14 / r3
            float r4 = r3 - r21
            float r3 = java.lang.Math.abs(r3)
            float r3 = r3 * r4
            float r3 = r3 + r8
            r4 = r16
            if (r13 != r4) goto L27d
            r8 = 1056964608(0x3f000000, float:0.5)
            float r3 = r3 * r8
        L27d:
            r8 = r3
        L27e:
            int r11 = r11 + r4
            r16 = r4
            r3 = 1000(0x3e8, float:1.401E-42)
            r4 = r28
            goto L227
        L286:
            r28 = r4
            r19 = 0
            int r3 = (r8 > r19 ? 1 : (r8 == r19 ? 0 : -1))
            if (r3 >= 0) goto L290
            r21 = r22
        L290:
            float r3 = java.lang.Math.abs(r8)
            float r3 = r3 * r17
            double r3 = (double) r3
            double r3 = java.lang.Math.sqrt(r3)
            float r3 = (float) r3
            float r3 = r3 * r21
            r4 = 1000(0x3e8, float:1.401E-42)
        L2a0:
            float r4 = (float) r4
            float r3 = r3 * r4
            r5.f82895c = r3
            float r4 = java.lang.Math.abs(r28)
            float r4 = -r4
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L2b5
            float r3 = java.lang.Math.abs(r28)
            float r3 = -r3
            r5.f82895c = r3
            goto L2c5
        L2b5:
            float r3 = r5.f82895c
            float r4 = java.lang.Math.abs(r28)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L2c5
            float r3 = java.lang.Math.abs(r28)
            r5.f82895c = r3
        L2c5:
            int r3 = android.os.Build.VERSION.SDK_INT
            if (r3 < r15) goto L2ce
            float r1 = x2.y.a.a(r1, r2)
            goto L2f0
        L2ce:
            if (r2 != 0) goto L2d5
            float r1 = r1.getXVelocity()
            goto L2f0
        L2d5:
            r4 = 1
            if (r2 != r4) goto L2dd
            float r1 = r1.getYVelocity()
            goto L2f0
        L2dd:
            java.util.Map<android.view.VelocityTracker, x2.z> r3 = p468x2.y.f82892a
            java.lang.Object r1 = r3.get(r1)
            x2.z r1 = (p468x2.z) r1
            if (r1 == 0) goto L2ef
            r7 = 26
            if (r2 == r7) goto L2ec
            goto L2ef
        L2ec:
            float r1 = r1.f82895c
            goto L2f0
        L2ef:
            r1 = 0
        L2f0:
            androidx.core.widget.NestedScrollView$c r2 = r0.f82856b
            androidx.core.widget.NestedScrollView r2 = r2.f30532a
            float r3 = r2.getVerticalScrollFactorCompat()
            float r3 = -r3
            float r1 = r1 * r3
            float r3 = java.lang.Math.signum(r1)
            if (r9 != 0) goto L310
            float r4 = r0.f82858d
            float r4 = java.lang.Math.signum(r4)
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 == 0) goto L315
            r19 = 0
            int r3 = (r3 > r19 ? 1 : (r3 == r19 ? 0 : -1))
            if (r3 == 0) goto L315
        L310:
            android.widget.OverScroller r3 = r2.f30519d
            r3.abortAnimation()
        L315:
            float r3 = java.lang.Math.abs(r1)
            r20 = 0
            r4 = r6[r20]
            float r4 = (float) r4
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L325
        L322:
            r16 = 1
            goto L34b
        L325:
            r16 = 1
            r3 = r6[r16]
            int r4 = -r3
            float r4 = (float) r4
            float r3 = (float) r3
            float r1 = java.lang.Math.min(r1, r3)
            float r1 = java.lang.Math.max(r4, r1)
            r19 = 0
            int r3 = (r1 > r19 ? 1 : (r1 == r19 ? 0 : -1))
            if (r3 != 0) goto L33d
            r11 = r19
            goto L347
        L33d:
            android.widget.OverScroller r3 = r2.f30519d
            r3.abortAnimation()
            int r3 = (int) r1
            r2.d(r3)
            r11 = r1
        L347:
            r0.f82858d = r11
            r16 = 1
        L34b:
            return r16
        L34c:
            r20 = 0
            return r20
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r13) {
            r12 = this;
            int r0 = r13.getAction()
            r1 = 1
            r2 = 2
            if (r0 != r2) goto Ld
            boolean r3 = r12.f30530x
            if (r3 == 0) goto Ld
            return r1
        Ld:
            r0 = r0 & 255(0xff, float:3.57E-43)
            r3 = 0
            r4 = 0
            if (r0 == 0) goto L97
            r5 = -1
            if (r0 == r1) goto L6b
            if (r0 == r2) goto L25
            r1 = 3
            if (r0 == r1) goto L6b
            r1 = 6
            if (r0 == r1) goto L20
            goto L11c
        L20:
            r12.l(r13)
            goto L11c
        L25:
            int r0 = r12.f30510U
            if (r0 != r5) goto L2b
            goto L11c
        L2b:
            int r0 = r13.findPointerIndex(r0)
            if (r0 != r5) goto L33
            goto L11c
        L33:
            float r0 = r13.getY(r0)
            int r0 = (int) r0
            int r3 = r12.f30527h
            int r3 = r0 - r3
            int r3 = java.lang.Math.abs(r3)
            int r5 = r12.f30507M
            if (r3 <= r5) goto L11c
            int r3 = r12.getNestedScrollAxes()
            r2 = r2 & r3
            if (r2 != 0) goto L11c
            r12.f30530x = r1
            r12.f30527h = r0
            android.view.VelocityTracker r0 = r12.f30531y
            if (r0 != 0) goto L59
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r12.f30531y = r0
        L59:
            android.view.VelocityTracker r0 = r12.f30531y
            r0.addMovement(r13)
            r12.f30514a0 = r4
            android.view.ViewParent r13 = r12.getParent()
            if (r13 == 0) goto L11c
            r13.requestDisallowInterceptTouchEvent(r1)
            goto L11c
        L6b:
            r12.f30530x = r4
            r12.f30510U = r5
            android.view.VelocityTracker r13 = r12.f30531y
            if (r13 == 0) goto L78
            r13.recycle()
            r12.f30531y = r3
        L78:
            android.widget.OverScroller r5 = r12.f30519d
            int r6 = r12.getScrollX()
            int r7 = r12.getScrollY()
            int r11 = r12.getScrollRange()
            r8 = 0
            r9 = 0
            r10 = 0
            boolean r13 = r5.springBack(r6, r7, r8, r9, r10, r11)
            if (r13 == 0) goto L92
            r12.postInvalidateOnAnimation()
        L92:
            r12.w(r4)
            goto L11c
        L97:
            float r0 = r13.getY()
            int r0 = (int) r0
            float r5 = r13.getX()
            int r5 = (int) r5
            int r6 = r12.getChildCount()
            if (r6 <= 0) goto L101
            int r6 = r12.getScrollY()
            android.view.View r7 = r12.getChildAt(r4)
            int r8 = r7.getTop()
            int r8 = r8 - r6
            if (r0 < r8) goto L101
            int r8 = r7.getBottom()
            int r8 = r8 - r6
            if (r0 >= r8) goto L101
            int r6 = r7.getLeft()
            if (r5 < r6) goto L101
            int r6 = r7.getRight()
            if (r5 >= r6) goto L101
            r12.f30527h = r0
            int r0 = r13.getPointerId(r4)
            r12.f30510U = r0
            android.view.VelocityTracker r0 = r12.f30531y
            if (r0 != 0) goto Ldc
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r12.f30531y = r0
            goto Ldf
        Ldc:
            r0.clear()
        Ldf:
            android.view.VelocityTracker r0 = r12.f30531y
            r0.addMovement(r13)
            android.widget.OverScroller r0 = r12.f30519d
            r0.computeScrollOffset()
            boolean r13 = r12.v(r13)
            if (r13 != 0) goto Lf9
            android.widget.OverScroller r13 = r12.f30519d
            boolean r13 = r13.isFinished()
            if (r13 != 0) goto Lf8
            goto Lf9
        Lf8:
            r1 = r4
        Lf9:
            r12.f30530x = r1
            x2.m r13 = r12.f30522e0
            r13.h(r2, r4)
            goto L11c
        L101:
            boolean r13 = r12.v(r13)
            if (r13 != 0) goto L111
            android.widget.OverScroller r13 = r12.f30519d
            boolean r13 = r13.isFinished()
            if (r13 != 0) goto L110
            goto L111
        L110:
            r1 = r4
        L111:
            r12.f30530x = r1
            android.view.VelocityTracker r13 = r12.f30531y
            if (r13 == 0) goto L11c
            r13.recycle()
            r12.f30531y = r3
        L11c:
            boolean r12 = r12.f30530x
            return r12
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
            r1 = this;
            super.onLayout(r2, r3, r4, r5, r6)
            r2 = 0
            r1.f30528j = r2
            android.view.View r3 = r1.l
            if (r3 == 0) goto L23
            boolean r3 = f(r3, r1)
            if (r3 == 0) goto L23
            android.view.View r3 = r1.l
            android.graphics.Rect r5 = r1.f30517c
            r3.getDrawingRect(r5)
            r1.offsetDescendantRectToMyCoords(r3, r5)
            int r3 = r1.b(r5)
            if (r3 == 0) goto L23
            r1.scrollBy(r2, r3)
        L23:
            r3 = 0
            r1.l = r3
            boolean r5 = r1.f30529k
            if (r5 != 0) goto L7c
            androidx.core.widget.NestedScrollView$e r5 = r1.f30518c0
            if (r5 == 0) goto L3b
            int r5 = r1.getScrollX()
            androidx.core.widget.NestedScrollView$e r0 = r1.f30518c0
            int r0 = r0.f30533a
            r1.scrollTo(r5, r0)
            r1.f30518c0 = r3
        L3b:
            int r3 = r1.getChildCount()
            if (r3 <= 0) goto L56
            android.view.View r3 = r1.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r5 = r3.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r5 = (android.widget.FrameLayout.LayoutParams) r5
            int r3 = r3.getMeasuredHeight()
            int r0 = r5.topMargin
            int r3 = r3 + r0
            int r5 = r5.bottomMargin
            int r3 = r3 + r5
            goto L57
        L56:
            r3 = r2
        L57:
            int r6 = r6 - r4
            int r4 = r1.getPaddingTop()
            int r6 = r6 - r4
            int r4 = r1.getPaddingBottom()
            int r6 = r6 - r4
            int r4 = r1.getScrollY()
            if (r6 >= r3) goto L73
            if (r4 >= 0) goto L6b
            goto L73
        L6b:
            int r2 = r6 + r4
            if (r2 <= r3) goto L72
            int r2 = r3 - r6
            goto L73
        L72:
            r2 = r4
        L73:
            if (r2 == r4) goto L7c
            int r3 = r1.getScrollX()
            r1.scrollTo(r3, r2)
        L7c:
            int r2 = r1.getScrollX()
            int r3 = r1.getScrollY()
            r1.scrollTo(r2, r3)
            r2 = 1
            r1.f30529k = r2
            return
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r5, int r6) {
            r4 = this;
            super.onMeasure(r5, r6)
            boolean r0 = r4.f30505H
            if (r0 != 0) goto L8
            goto L58
        L8:
            int r6 = android.view.View.MeasureSpec.getMode(r6)
            if (r6 != 0) goto Lf
            goto L58
        Lf:
            int r6 = r4.getChildCount()
            if (r6 <= 0) goto L58
            r6 = 0
            android.view.View r6 = r4.getChildAt(r6)
            android.view.ViewGroup$LayoutParams r0 = r6.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r0 = (android.widget.FrameLayout.LayoutParams) r0
            int r1 = r6.getMeasuredHeight()
            int r2 = r4.getMeasuredHeight()
            int r3 = r4.getPaddingTop()
            int r2 = r2 - r3
            int r3 = r4.getPaddingBottom()
            int r2 = r2 - r3
            int r3 = r0.topMargin
            int r2 = r2 - r3
            int r3 = r0.bottomMargin
            int r2 = r2 - r3
            if (r1 >= r2) goto L58
            int r1 = r4.getPaddingLeft()
            int r4 = r4.getPaddingRight()
            int r4 = r4 + r1
            int r1 = r0.leftMargin
            int r4 = r4 + r1
            int r1 = r0.rightMargin
            int r4 = r4 + r1
            int r0 = r0.width
            int r4 = android.view.ViewGroup.getChildMeasureSpec(r5, r4, r0)
            r5 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r5)
            r6.measure(r4, r5)
        L58:
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(android.view.View r1, float r2, float r3, boolean r4) {
            r0 = this;
            if (r4 != 0) goto Lc
            r1 = 0
            r2 = 1
            r0.dispatchNestedFling(r1, r3, r2)
            int r1 = (int) r3
            r0.d(r1)
            return r2
        Lc:
            r0 = 0
            return r0
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(android.view.View r1, float r2, float r3) {
            r0 = this;
            x2.m r0 = r0.f30522e0
            boolean r0 = r0.b(r2, r3)
            return r0
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(android.view.View r7, int r8, int r9, int[] r10) {
            r6 = this;
            r5 = 0
            x2.m r0 = r6.f30522e0
            r3 = 0
            r1 = r8
            r2 = r9
            r4 = r10
            r0.c(r1, r2, r3, r4, r5)
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(android.view.View r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            r1 = 0
            r2 = 0
            r0.h(r5, r1, r2)
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(android.view.View r2, android.view.View r3, int r4) {
            r1 = this;
            r0 = 0
            r1.i(r2, r3, r4, r0)
            return
    }

    @Override // android.view.View
    public final void onOverScrolled(int r1, int r2, boolean r3, boolean r4) {
            r0 = this;
            super.scrollTo(r1, r2)
            return
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int r4, android.graphics.Rect r5) {
            r3 = this;
            r0 = 2
            if (r4 != r0) goto L6
            r4 = 130(0x82, float:1.82E-43)
            goto Lb
        L6:
            r0 = 1
            if (r4 != r0) goto Lb
            r4 = 33
        Lb:
            if (r5 != 0) goto L17
            android.view.FocusFinder r0 = android.view.FocusFinder.getInstance()
            r1 = 0
            android.view.View r0 = r0.findNextFocus(r3, r1, r4)
            goto L1f
        L17:
            android.view.FocusFinder r0 = android.view.FocusFinder.getInstance()
            android.view.View r0 = r0.findNextFocusFromRect(r3, r5, r4)
        L1f:
            r1 = 0
            if (r0 != 0) goto L23
            goto L2d
        L23:
            int r2 = r3.getHeight()
            boolean r3 = r3.g(r0, r1, r2)
            if (r3 != 0) goto L2e
        L2d:
            return r1
        L2e:
            boolean r3 = r0.requestFocus(r4, r5)
            return r3
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(android.os.Parcelable r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.core.widget.NestedScrollView.e
            if (r0 != 0) goto L8
            super.onRestoreInstanceState(r2)
            return
        L8:
            androidx.core.widget.NestedScrollView$e r2 = (androidx.core.widget.NestedScrollView.e) r2
            android.os.Parcelable r0 = r2.getSuperState()
            super.onRestoreInstanceState(r0)
            r1.f30518c0 = r2
            r1.requestLayout()
            return
    }

    @Override // android.view.View
    public final android.os.Parcelable onSaveInstanceState() {
            r2 = this;
            android.os.Parcelable r0 = super.onSaveInstanceState()
            androidx.core.widget.NestedScrollView$e r1 = new androidx.core.widget.NestedScrollView$e
            r1.<init>(r0)
            int r2 = r2.getScrollY()
            r1.f30533a = r2
            return r1
    }

    @Override // android.view.View
    public final void onScrollChanged(int r1, int r2, int r3, int r4) {
            r0 = this;
            super.onScrollChanged(r1, r2, r3, r4)
            return
    }

    @Override // android.view.View
    public final void onSizeChanged(int r1, int r2, int r3, int r4) {
            r0 = this;
            super.onSizeChanged(r1, r2, r3, r4)
            android.view.View r1 = r0.findFocus()
            if (r1 == 0) goto L2c
            if (r0 != r1) goto Lc
            goto L2c
        Lc:
            r2 = 0
            boolean r3 = r0.g(r1, r2, r4)
            if (r3 == 0) goto L2c
            android.graphics.Rect r3 = r0.f30517c
            r1.getDrawingRect(r3)
            r0.offsetDescendantRectToMyCoords(r1, r3)
            int r1 = r0.b(r3)
            if (r1 == 0) goto L2c
            boolean r3 = r0.f30506L
            if (r3 == 0) goto L29
            r0.u(r2, r1, r2)
            return
        L29:
            r0.scrollBy(r2, r1)
        L2c:
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(android.view.View r2, android.view.View r3, int r4) {
            r1 = this;
            r0 = 0
            boolean r1 = r1.o(r2, r3, r4, r0)
            return r1
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(android.view.View r2) {
            r1 = this;
            r0 = 0
            r1.j(r2, r0)
            return
    }

    @Override // android.view.View
    public final boolean onTouchEvent(android.view.MotionEvent r21) {
            r20 = this;
            r0 = r20
            r3 = r21
            android.view.VelocityTracker r1 = r0.f30531y
            if (r1 != 0) goto Le
            android.view.VelocityTracker r1 = android.view.VelocityTracker.obtain()
            r0.f30531y = r1
        Le:
            int r1 = r3.getActionMasked()
            r2 = 0
            if (r1 != 0) goto L17
            r0.f30514a0 = r2
        L17:
            android.view.MotionEvent r7 = android.view.MotionEvent.obtain(r3)
            int r4 = r0.f30514a0
            float r4 = (float) r4
            r5 = 0
            r7.offsetLocation(r5, r4)
            x2.m r4 = r0.f30522e0
            r8 = 1
            r6 = 2
            if (r1 == 0) goto L1d7
            android.widget.EdgeEffect r9 = r0.f30523f
            android.widget.EdgeEffect r10 = r0.f30521e
            r11 = 0
            r12 = -1
            if (r1 == r8) goto L149
            if (r1 == r6) goto La5
            r4 = 3
            if (r1 == r4) goto L62
            r2 = 5
            if (r1 == r2) goto L4f
            r2 = 6
            if (r1 == r2) goto L3d
            goto L20b
        L3d:
            r20.l(r21)
            int r1 = r0.f30510U
            int r1 = r3.findPointerIndex(r1)
            float r1 = r3.getY(r1)
            int r1 = (int) r1
            r0.f30527h = r1
            goto L20b
        L4f:
            int r1 = r3.getActionIndex()
            float r2 = r3.getY(r1)
            int r2 = (int) r2
            r0.f30527h = r2
            int r1 = r3.getPointerId(r1)
            r0.f30510U = r1
            goto L20b
        L62:
            boolean r1 = r0.f30530x
            if (r1 == 0) goto L89
            int r1 = r0.getChildCount()
            if (r1 <= 0) goto L89
            android.widget.OverScroller r13 = r0.f30519d
            int r14 = r0.getScrollX()
            int r15 = r0.getScrollY()
            int r19 = r0.getScrollRange()
            r16 = 0
            r17 = 0
            r18 = 0
            boolean r1 = r13.springBack(r14, r15, r16, r17, r18, r19)
            if (r1 == 0) goto L89
            r0.postInvalidateOnAnimation()
        L89:
            r0.f30510U = r12
            r0.f30530x = r2
            android.view.VelocityTracker r1 = r0.f30531y
            if (r1 == 0) goto L96
            r1.recycle()
            r0.f30531y = r11
        L96:
            r0.w(r2)
            android.widget.EdgeEffect r1 = r0.f30521e
            r1.onRelease()
            android.widget.EdgeEffect r1 = r0.f30523f
            r1.onRelease()
            goto L20b
        La5:
            int r1 = r0.f30510U
            int r1 = r3.findPointerIndex(r1)
            if (r1 != r12) goto Laf
            goto L20b
        Laf:
            float r2 = r3.getY(r1)
            int r11 = (int) r2
            int r2 = r0.f30527h
            int r2 = r2 - r11
            float r4 = r3.getX(r1)
            int r6 = r0.getWidth()
            float r6 = (float) r6
            float r4 = r4 / r6
            float r6 = (float) r2
            int r12 = r0.getHeight()
            float r12 = (float) r12
            float r6 = r6 / r12
            float r12 = B2.b.a(r10)
            int r12 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r12 == 0) goto Le3
            float r6 = -r6
            float r4 = B2.b.b(r10, r6, r4)
            float r4 = -r4
            float r6 = B2.b.a(r10)
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 != 0) goto Le1
            r10.onRelease()
        Le1:
            r5 = r4
            goto Lfe
        Le3:
            float r10 = B2.b.a(r9)
            int r10 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r10 == 0) goto Lfe
            r10 = 1065353216(0x3f800000, float:1.0)
            float r10 = r10 - r4
            float r4 = B2.b.b(r9, r6, r10)
            float r6 = B2.b.a(r9)
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 != 0) goto Le1
            r9.onRelease()
            goto Le1
        Lfe:
            int r4 = r0.getHeight()
            float r4 = (float) r4
            float r5 = r5 * r4
            int r4 = java.lang.Math.round(r5)
            if (r4 == 0) goto L10d
            r0.invalidate()
        L10d:
            int r2 = r2 - r4
            boolean r4 = r0.f30530x
            if (r4 != 0) goto L12e
            int r4 = java.lang.Math.abs(r2)
            int r5 = r0.f30507M
            if (r4 <= r5) goto L12e
            android.view.ViewParent r4 = r0.getParent()
            if (r4 == 0) goto L123
            r4.requestDisallowInterceptTouchEvent(r8)
        L123:
            r0.f30530x = r8
            if (r2 <= 0) goto L12b
            int r4 = r0.f30507M
            int r2 = r2 - r4
            goto L12e
        L12b:
            int r4 = r0.f30507M
            int r2 = r2 + r4
        L12e:
            boolean r4 = r0.f30530x
            if (r4 == 0) goto L20b
            float r1 = r3.getX(r1)
            int r4 = (int) r1
            r6 = 0
            r1 = r2
            r2 = 1
            r5 = 0
            int r1 = r0.s(r1, r2, r3, r4, r5, r6)
            int r11 = r11 - r1
            r0.f30527h = r11
            int r2 = r0.f30514a0
            int r2 = r2 + r1
            r0.f30514a0 = r2
            goto L20b
        L149:
            android.view.VelocityTracker r1 = r0.f30531y
            int r3 = r0.f30509T
            float r3 = (float) r3
            r6 = 1000(0x3e8, float:1.401E-42)
            r1.computeCurrentVelocity(r6, r3)
            int r3 = r0.f30510U
            float r1 = r1.getYVelocity(r3)
            int r1 = (int) r1
            int r3 = java.lang.Math.abs(r1)
            int r6 = r0.f30508Q
            if (r3 < r6) goto L19f
            float r3 = B2.b.a(r10)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L179
            boolean r3 = r0.t(r10, r1)
            if (r3 == 0) goto L174
            r10.onAbsorb(r1)
            goto L1bc
        L174:
            int r1 = -r1
            r0.d(r1)
            goto L1bc
        L179:
            float r3 = B2.b.a(r9)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L190
            int r1 = -r1
            boolean r3 = r0.t(r9, r1)
            if (r3 == 0) goto L18c
            r9.onAbsorb(r1)
            goto L1bc
        L18c:
            r0.d(r1)
            goto L1bc
        L190:
            int r1 = -r1
            float r3 = (float) r1
            boolean r4 = r4.b(r5, r3)
            if (r4 != 0) goto L1bc
            r0.dispatchNestedFling(r5, r3, r8)
            r0.d(r1)
            goto L1bc
        L19f:
            android.widget.OverScroller r13 = r0.f30519d
            int r14 = r0.getScrollX()
            int r15 = r0.getScrollY()
            int r19 = r0.getScrollRange()
            r16 = 0
            r17 = 0
            r18 = 0
            boolean r1 = r13.springBack(r14, r15, r16, r17, r18, r19)
            if (r1 == 0) goto L1bc
            r0.postInvalidateOnAnimation()
        L1bc:
            r0.f30510U = r12
            r0.f30530x = r2
            android.view.VelocityTracker r1 = r0.f30531y
            if (r1 == 0) goto L1c9
            r1.recycle()
            r0.f30531y = r11
        L1c9:
            r0.w(r2)
            android.widget.EdgeEffect r1 = r0.f30521e
            r1.onRelease()
            android.widget.EdgeEffect r1 = r0.f30523f
            r1.onRelease()
            goto L20b
        L1d7:
            int r1 = r0.getChildCount()
            if (r1 != 0) goto L1de
            return r2
        L1de:
            boolean r1 = r0.f30530x
            if (r1 == 0) goto L1eb
            android.view.ViewParent r1 = r0.getParent()
            if (r1 == 0) goto L1eb
            r1.requestDisallowInterceptTouchEvent(r8)
        L1eb:
            android.widget.OverScroller r1 = r0.f30519d
            boolean r1 = r1.isFinished()
            if (r1 != 0) goto L1fb
            android.widget.OverScroller r1 = r0.f30519d
            r1.abortAnimation()
            r0.w(r8)
        L1fb:
            float r1 = r3.getY()
            int r1 = (int) r1
            int r3 = r3.getPointerId(r2)
            r0.f30527h = r1
            r0.f30510U = r3
            r4.h(r6, r2)
        L20b:
            android.view.VelocityTracker r0 = r0.f30531y
            if (r0 == 0) goto L212
            r0.addMovement(r7)
        L212:
            r7.recycle()
            return r8
    }

    public final boolean p(int r10, int r11, int r12, int r13) {
            r9 = this;
            int r0 = r9.getOverScrollMode()
            super.computeHorizontalScrollRange()
            super.computeHorizontalScrollExtent()
            r9.computeVerticalScrollRange()
            super.computeVerticalScrollExtent()
            r1 = 1
            int r12 = r12 + r10
            r10 = 0
            if (r11 <= 0) goto L18
        L15:
            r3 = r10
            r11 = r1
            goto L1d
        L18:
            if (r11 >= 0) goto L1b
            goto L15
        L1b:
            r3 = r11
            r11 = r10
        L1d:
            if (r12 <= r13) goto L22
            r4 = r13
        L20:
            r12 = r1
            goto L28
        L22:
            if (r12 >= 0) goto L26
            r4 = r10
            goto L20
        L26:
            r4 = r12
            r12 = r10
        L28:
            if (r12 == 0) goto L3e
            x2.m r13 = r9.f30522e0
            boolean r13 = r13.f(r1)
            if (r13 != 0) goto L3e
            android.widget.OverScroller r2 = r9.f30519d
            int r8 = r9.getScrollRange()
            r5 = 0
            r6 = 0
            r7 = 0
            r2.springBack(r3, r4, r5, r6, r7, r8)
        L3e:
            super.scrollTo(r3, r4)
            if (r11 != 0) goto L47
            if (r12 == 0) goto L46
            goto L47
        L46:
            return r10
        L47:
            return r1
    }

    public final void q(int r6) {
            r5 = this;
            r0 = 130(0x82, float:1.82E-43)
            r1 = 0
            r2 = 1
            if (r6 != r0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            int r3 = r5.getHeight()
            android.graphics.Rect r4 = r5.f30517c
            if (r0 == 0) goto L3e
            int r0 = r5.getScrollY()
            int r0 = r0 + r3
            r4.top = r0
            int r0 = r5.getChildCount()
            if (r0 <= 0) goto L49
            int r0 = r0 - r2
            android.view.View r0 = r5.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            int r0 = r0.getBottom()
            int r1 = r1.bottomMargin
            int r0 = r0 + r1
            int r1 = r5.getPaddingBottom()
            int r1 = r1 + r0
            int r0 = r4.top
            int r0 = r0 + r3
            if (r0 <= r1) goto L49
            int r1 = r1 - r3
            r4.top = r1
            goto L49
        L3e:
            int r0 = r5.getScrollY()
            int r0 = r0 - r3
            r4.top = r0
            if (r0 >= 0) goto L49
            r4.top = r1
        L49:
            int r0 = r4.top
            int r3 = r3 + r0
            r4.bottom = r3
            r5.r(r6, r0, r3)
            return
    }

    public final boolean r(int r19, int r20, int r21) {
            r18 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            int r3 = r18.getHeight()
            int r4 = r18.getScrollY()
            int r3 = r3 + r4
            r5 = 33
            if (r0 != r5) goto L15
            r5 = 1
            goto L16
        L15:
            r5 = 0
        L16:
            r8 = 2
            r9 = r18
            java.util.ArrayList r8 = r9.getFocusables(r8)
            int r10 = r8.size()
            r11 = 0
            r12 = 0
            r13 = 0
        L24:
            if (r12 >= r10) goto L6c
            java.lang.Object r14 = r8.get(r12)
            android.view.View r14 = (android.view.View) r14
            int r15 = r14.getTop()
            int r6 = r14.getBottom()
            if (r1 >= r6) goto L69
            if (r15 >= r2) goto L69
            if (r1 >= r15) goto L3f
            if (r6 >= r2) goto L3f
            r17 = 1
            goto L41
        L3f:
            r17 = 0
        L41:
            if (r11 != 0) goto L47
            r11 = r14
            r13 = r17
            goto L69
        L47:
            if (r5 == 0) goto L4f
            int r7 = r11.getTop()
            if (r15 < r7) goto L57
        L4f:
            if (r5 != 0) goto L59
            int r7 = r11.getBottom()
            if (r6 <= r7) goto L59
        L57:
            r6 = 1
            goto L5a
        L59:
            r6 = 0
        L5a:
            if (r13 == 0) goto L61
            if (r17 == 0) goto L69
            if (r6 == 0) goto L69
            goto L68
        L61:
            if (r17 == 0) goto L66
            r11 = r14
            r13 = 1
            goto L69
        L66:
            if (r6 == 0) goto L69
        L68:
            r11 = r14
        L69:
            int r12 = r12 + 1
            goto L24
        L6c:
            if (r11 != 0) goto L70
            r6 = r9
            goto L71
        L70:
            r6 = r11
        L71:
            if (r1 < r4) goto L78
            if (r2 > r3) goto L78
            r16 = 0
            goto L8a
        L78:
            if (r5 == 0) goto L7d
            int r1 = r1 - r4
        L7b:
            r10 = r1
            goto L80
        L7d:
            int r1 = r2 - r3
            goto L7b
        L80:
            r14 = 1
            r15 = 1
            r11 = -1
            r12 = 0
            r13 = 0
            r9.s(r10, r11, r12, r13, r14, r15)
            r16 = 1
        L8a:
            android.view.View r1 = r18.findFocus()
            if (r6 == r1) goto L93
            r6.requestFocus(r0)
        L93:
            return r16
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(android.view.View r3, android.view.View r4) {
            r2 = this;
            boolean r0 = r2.f30528j
            if (r0 != 0) goto L17
            android.graphics.Rect r0 = r2.f30517c
            r4.getDrawingRect(r0)
            r2.offsetDescendantRectToMyCoords(r4, r0)
            int r0 = r2.b(r0)
            if (r0 == 0) goto L19
            r1 = 0
            r2.scrollBy(r1, r0)
            goto L19
        L17:
            r2.l = r4
        L19:
            super.requestChildFocus(r3, r4)
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(android.view.View r3, android.graphics.Rect r4, boolean r5) {
            r2 = this;
            int r0 = r3.getLeft()
            int r1 = r3.getScrollX()
            int r0 = r0 - r1
            int r1 = r3.getTop()
            int r3 = r3.getScrollY()
            int r1 = r1 - r3
            r4.offset(r0, r1)
            int r3 = r2.b(r4)
            r4 = 0
            if (r3 == 0) goto L1e
            r0 = 1
            goto L1f
        L1e:
            r0 = r4
        L1f:
            if (r0 == 0) goto L2a
            if (r5 == 0) goto L27
            r2.scrollBy(r4, r3)
            return r0
        L27:
            r2.u(r4, r3, r4)
        L2a:
            return r0
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean r2) {
            r1 = this;
            if (r2 == 0) goto Lc
            android.view.VelocityTracker r0 = r1.f30531y
            if (r0 == 0) goto Lc
            r0.recycle()
            r0 = 0
            r1.f30531y = r0
        Lc:
            super.requestDisallowInterceptTouchEvent(r2)
            return
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
            r1 = this;
            r0 = 1
            r1.f30528j = r0
            super.requestLayout()
            return
    }

    public final int s(int r21, int r22, android.view.MotionEvent r23, int r24, int r25, boolean r26) {
            r20 = this;
            r0 = r20
            r1 = r22
            r2 = r24
            r9 = r25
            x2.m r10 = r0.f30522e0
            r11 = 1
            if (r9 != r11) goto L11
            r3 = 2
            r10.h(r3, r9)
        L11:
            int[] r7 = r0.f30512W
            int[] r8 = r0.f30511V
            x2.m r3 = r0.f30522e0
            r4 = 0
            r5 = r21
            r6 = r9
            boolean r3 = r3.c(r4, r5, r6, r7, r8)
            r12 = 0
            int[] r4 = r0.f30512W
            int[] r13 = r0.f30511V
            if (r3 == 0) goto L2f
            r3 = r4[r11]
            int r3 = r21 - r3
            r5 = r13[r11]
            r14 = r3
            r15 = r5
            goto L32
        L2f:
            r14 = r21
            r15 = r12
        L32:
            int r3 = r0.getScrollY()
            int r5 = r0.getScrollRange()
            int r6 = r0.getOverScrollMode()
            if (r6 == 0) goto L48
            if (r6 != r11) goto L4d
            int r6 = r0.getScrollRange()
            if (r6 <= 0) goto L4d
        L48:
            if (r26 != 0) goto L4d
            r16 = r11
            goto L4f
        L4d:
            r16 = r12
        L4f:
            boolean r6 = r0.p(r14, r12, r3, r5)
            if (r6 == 0) goto L5e
            boolean r6 = r10.f(r9)
            if (r6 != 0) goto L5e
            r17 = r11
            goto L60
        L5e:
            r17 = r12
        L60:
            int r6 = r0.getScrollY()
            int r6 = r6 - r3
            if (r23 == 0) goto L7a
            if (r6 == 0) goto L7a
            x2.u r7 = r0.getScrollFeedbackProvider()
            int r8 = r23.getDeviceId()
            int r10 = r23.getSource()
            x2.u$c r7 = r7.f82882a
            r7.b(r8, r10, r1, r6)
        L7a:
            int r7 = r14 - r6
            r4[r11] = r12
            r10 = r4
            r4 = 0
            r8 = r5
            r5 = r6
            r6 = 0
            r18 = r3
            x2.m r3 = r0.f30522e0
            r19 = r8
            int[] r8 = r0.f30511V
            r12 = r19
            r3.d(r4, r5, r6, r7, r8, r9, r10)
            r3 = r13[r11]
            int r15 = r15 + r3
            r3 = r10[r11]
            int r14 = r14 - r3
            int r3 = r18 + r14
            android.widget.EdgeEffect r4 = r0.f30523f
            android.widget.EdgeEffect r5 = r0.f30521e
            if (r3 >= 0) goto Ld0
            if (r16 == 0) goto Lce
            int r3 = -r14
            float r3 = (float) r3
            int r6 = r0.getHeight()
            float r6 = (float) r6
            float r3 = r3 / r6
            float r2 = (float) r2
            int r6 = r0.getWidth()
            float r6 = (float) r6
            float r2 = r2 / r6
            B2.b.b(r5, r3, r2)
            if (r23 == 0) goto Lc5
            x2.u r2 = r0.getScrollFeedbackProvider()
            int r3 = r23.getDeviceId()
            int r6 = r23.getSource()
            x2.u$c r2 = r2.f82882a
            r2.a(r3, r6, r1, r11)
        Lc5:
            boolean r1 = r4.isFinished()
            if (r1 != 0) goto Lce
            r4.onRelease()
        Lce:
            r7 = 0
            goto L107
        Ld0:
            if (r3 <= r12) goto Lce
            if (r16 == 0) goto Lce
            float r3 = (float) r14
            int r6 = r0.getHeight()
            float r6 = (float) r6
            float r3 = r3 / r6
            float r2 = (float) r2
            int r6 = r0.getWidth()
            float r6 = (float) r6
            float r2 = r2 / r6
            r6 = 1065353216(0x3f800000, float:1.0)
            float r6 = r6 - r2
            B2.b.b(r4, r3, r6)
            if (r23 == 0) goto Lfd
            x2.u r2 = r0.getScrollFeedbackProvider()
            int r3 = r23.getDeviceId()
            int r6 = r23.getSource()
            x2.u$c r2 = r2.f82882a
            r7 = 0
            r2.a(r3, r6, r1, r7)
            goto Lfe
        Lfd:
            r7 = 0
        Lfe:
            boolean r1 = r5.isFinished()
            if (r1 != 0) goto L107
            r5.onRelease()
        L107:
            boolean r1 = r5.isFinished()
            if (r1 == 0) goto L117
            boolean r1 = r4.isFinished()
            if (r1 != 0) goto L114
            goto L117
        L114:
            r12 = r17
            goto L11b
        L117:
            r0.postInvalidateOnAnimation()
            r12 = r7
        L11b:
            if (r12 == 0) goto L126
            if (r9 != 0) goto L126
            android.view.VelocityTracker r1 = r0.f30531y
            if (r1 == 0) goto L126
            r1.clear()
        L126:
            if (r9 != r11) goto L131
            r0.w(r9)
            r5.onRelease()
            r4.onRelease()
        L131:
            return r15
    }

    @Override // android.view.View
    public final void scrollTo(int r8, int r9) {
            r7 = this;
            int r0 = r7.getChildCount()
            if (r0 <= 0) goto L6a
            r0 = 0
            android.view.View r1 = r7.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r2 = (android.widget.FrameLayout.LayoutParams) r2
            int r3 = r7.getWidth()
            int r4 = r7.getPaddingLeft()
            int r3 = r3 - r4
            int r4 = r7.getPaddingRight()
            int r3 = r3 - r4
            int r4 = r1.getWidth()
            int r5 = r2.leftMargin
            int r4 = r4 + r5
            int r5 = r2.rightMargin
            int r4 = r4 + r5
            int r5 = r7.getHeight()
            int r6 = r7.getPaddingTop()
            int r5 = r5 - r6
            int r6 = r7.getPaddingBottom()
            int r5 = r5 - r6
            int r1 = r1.getHeight()
            int r6 = r2.topMargin
            int r1 = r1 + r6
            int r2 = r2.bottomMargin
            int r1 = r1 + r2
            if (r3 >= r4) goto L4d
            if (r8 >= 0) goto L46
            goto L4d
        L46:
            int r2 = r3 + r8
            if (r2 <= r4) goto L4e
            int r8 = r4 - r3
            goto L4e
        L4d:
            r8 = r0
        L4e:
            if (r5 >= r1) goto L5a
            if (r9 >= 0) goto L53
            goto L5a
        L53:
            int r0 = r5 + r9
            if (r0 <= r1) goto L5b
            int r9 = r1 - r5
            goto L5b
        L5a:
            r9 = r0
        L5b:
            int r0 = r7.getScrollX()
            if (r8 != r0) goto L67
            int r0 = r7.getScrollY()
            if (r9 == r0) goto L6a
        L67:
            super.scrollTo(r8, r9)
        L6a:
            return
    }

    public void setFillViewport(boolean r2) {
            r1 = this;
            boolean r0 = r1.f30505H
            if (r2 == r0) goto L9
            r1.f30505H = r2
            r1.requestLayout()
        L9:
            return
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean r1) {
            r0 = this;
            x2.m r0 = r0.f30522e0
            r0.g(r1)
            return
    }

    public void setOnScrollChangeListener(androidx.core.widget.NestedScrollView.d r1) {
            r0 = this;
            return
    }

    public void setSmoothScrollingEnabled(boolean r1) {
            r0 = this;
            r0.f30506L = r1
            return
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int r2) {
            r1 = this;
            x2.m r1 = r1.f30522e0
            r0 = 0
            boolean r1 = r1.h(r2, r0)
            return r1
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
            r1 = this;
            r0 = 0
            r1.w(r0)
            return
    }

    public final boolean t(android.widget.EdgeEffect r10, int r11) {
            r9 = this;
            r0 = 1
            if (r11 <= 0) goto L4
            return r0
        L4:
            float r10 = B2.b.a(r10)
            int r1 = r9.getHeight()
            float r1 = (float) r1
            float r10 = r10 * r1
            int r11 = -r11
            int r11 = java.lang.Math.abs(r11)
            float r11 = (float) r11
            r1 = 1051931443(0x3eb33333, float:0.35)
            float r11 = r11 * r1
            float r9 = r9.f30513a
            r1 = 1014350479(0x3c75c28f, float:0.015)
            float r9 = r9 * r1
            float r11 = r11 / r9
            double r1 = (double) r11
            double r1 = java.lang.Math.log(r1)
            float r11 = androidx.core.widget.NestedScrollView.f30502h0
            double r3 = (double) r11
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r5 = r3 - r5
            double r7 = (double) r9
            double r3 = r3 / r5
            double r3 = r3 * r1
            double r1 = java.lang.Math.exp(r3)
            double r1 = r1 * r7
            float r9 = (float) r1
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 >= 0) goto L39
            return r0
        L39:
            r9 = 0
            return r9
    }

    public final void u(int r10, int r11, boolean r12) {
            r9 = this;
            int r0 = r9.getChildCount()
            if (r0 != 0) goto L7
            return
        L7:
            long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
            long r2 = r9.f30515b
            long r0 = r0 - r2
            r2 = 250(0xfa, double:1.235E-321)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 <= 0) goto L6e
            r10 = 0
            android.view.View r0 = r9.getChildAt(r10)
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r2 = (android.widget.FrameLayout.LayoutParams) r2
            int r0 = r0.getHeight()
            int r3 = r2.topMargin
            int r0 = r0 + r3
            int r2 = r2.bottomMargin
            int r0 = r0 + r2
            int r2 = r9.getHeight()
            int r3 = r9.getPaddingTop()
            int r2 = r2 - r3
            int r3 = r9.getPaddingBottom()
            int r2 = r2 - r3
            int r5 = r9.getScrollY()
            int r0 = r0 - r2
            int r0 = java.lang.Math.max(r10, r0)
            int r11 = r11 + r5
            int r11 = java.lang.Math.min(r11, r0)
            int r10 = java.lang.Math.max(r10, r11)
            int r7 = r10 - r5
            android.widget.OverScroller r3 = r9.f30519d
            int r4 = r9.getScrollX()
            r6 = 0
            r8 = 250(0xfa, float:3.5E-43)
            r3.startScroll(r4, r5, r6, r7, r8)
            if (r12 == 0) goto L61
            r10 = 2
            x2.m r11 = r9.f30522e0
            r11.h(r10, r1)
            goto L64
        L61:
            r9.w(r1)
        L64:
            int r10 = r9.getScrollY()
            r9.f30516b0 = r10
            r9.postInvalidateOnAnimation()
            goto L81
        L6e:
            android.widget.OverScroller r12 = r9.f30519d
            boolean r12 = r12.isFinished()
            if (r12 != 0) goto L7e
            android.widget.OverScroller r12 = r9.f30519d
            r12.abortAnimation()
            r9.w(r1)
        L7e:
            r9.scrollBy(r10, r11)
        L81:
            long r10 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
            r9.f30515b = r10
            return
    }

    public final boolean v(android.view.MotionEvent r6) {
            r5 = this;
            android.widget.EdgeEffect r0 = r5.f30521e
            float r1 = B2.b.a(r0)
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 1
            if (r1 == 0) goto L1b
            float r1 = r6.getX()
            int r4 = r5.getWidth()
            float r4 = (float) r4
            float r1 = r1 / r4
            B2.b.b(r0, r2, r1)
            r0 = r3
            goto L1c
        L1b:
            r0 = 0
        L1c:
            android.widget.EdgeEffect r1 = r5.f30523f
            float r4 = B2.b.a(r1)
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L37
            float r6 = r6.getX()
            int r5 = r5.getWidth()
            float r5 = (float) r5
            float r6 = r6 / r5
            r5 = 1065353216(0x3f800000, float:1.0)
            float r5 = r5 - r6
            B2.b.b(r1, r2, r5)
            return r3
        L37:
            return r0
    }

    public final void w(int r1) {
            r0 = this;
            x2.m r0 = r0.f30522e0
            r0.i(r1)
            return
    }
}
