package androidx.drawerlayout.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DrawerLayout extends android.view.ViewGroup implements H2.c {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final int[] f30771h0 = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final int[] f30772i0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f30773H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f30774L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f30775M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f30776Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public androidx.drawerlayout.widget.DrawerLayout.e f30777T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public java.util.ArrayList f30778U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f30779V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f30780W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f30781a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public android.graphics.drawable.Drawable f30782a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30783b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public android.view.WindowInsets f30784b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30785c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f30786c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f30787d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final java.util.ArrayList<android.view.View> f30788d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.graphics.Paint f30789e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public android.graphics.Rect f30790e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final H2.d f30791f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public android.graphics.Matrix f30792f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final H2.d f30793g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final androidx.drawerlayout.widget.DrawerLayout.a f30794g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.drawerlayout.widget.DrawerLayout.i f30795h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.drawerlayout.widget.DrawerLayout.i f30796j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f30797k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f30798x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f30799y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements p488y2.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.drawerlayout.widget.DrawerLayout f30800a;

        public a(androidx.drawerlayout.widget.DrawerLayout r1) {
                r0 = this;
                r0.<init>()
                r0.f30800a = r1
                return
        }

        @Override // p488y2.l
        public final boolean a(android.view.View r3) {
                r2 = this;
                androidx.drawerlayout.widget.DrawerLayout r2 = r2.f30800a
                boolean r0 = androidx.drawerlayout.widget.DrawerLayout.l(r3)
                if (r0 == 0) goto L14
                int r0 = r2.h(r3)
                r1 = 2
                if (r0 == r1) goto L14
                r0 = 1
                r2.c(r3, r0)
                return r0
            L14:
                r2 = 0
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.view.View.OnApplyWindowInsetsListener {
        @Override // android.view.View.OnApplyWindowInsetsListener
        public final android.view.WindowInsets onApplyWindowInsets(android.view.View r3, android.view.WindowInsets r4) {
                r2 = this;
                androidx.drawerlayout.widget.DrawerLayout r3 = (androidx.drawerlayout.widget.DrawerLayout) r3
                int r2 = r4.getSystemWindowInsetTop()
                r0 = 0
                r1 = 1
                if (r2 <= 0) goto Lc
                r2 = r1
                goto Ld
            Lc:
                r2 = r0
            Ld:
                r3.f30784b0 = r4
                r3.f30786c0 = r2
                if (r2 != 0) goto L1a
                android.graphics.drawable.Drawable r2 = r3.getBackground()
                if (r2 != 0) goto L1a
                r0 = r1
            L1a:
                r3.setWillNotDraw(r0)
                r3.requestLayout()
                android.view.WindowInsets r2 = r4.consumeSystemWindowInsets()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends p468x2.C6757a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.drawerlayout.widget.DrawerLayout f30801d;

        public c(androidx.drawerlayout.widget.DrawerLayout r1) {
                r0 = this;
                r0.f30801d = r1
                r0.<init>()
                android.graphics.Rect r0 = new android.graphics.Rect
                r0.<init>()
                return
        }

        @Override // p468x2.C6757a
        public final boolean a(android.view.View r3, android.view.accessibility.AccessibilityEvent r4) {
                r2 = this;
                int r0 = r4.getEventType()
                r1 = 32
                if (r0 != r1) goto L25
                r4.getText()
                androidx.drawerlayout.widget.DrawerLayout r2 = r2.f30801d
                android.view.View r3 = r2.g()
                if (r3 == 0) goto L23
                int r3 = r2.i(r3)
                r2.getClass()
                java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
                int r2 = r2.getLayoutDirection()
                android.view.Gravity.getAbsoluteGravity(r3, r2)
            L23:
                r2 = 1
                return r2
            L25:
                android.view.View$AccessibilityDelegate r2 = r2.f82839a
                boolean r2 = r2.dispatchPopulateAccessibilityEvent(r3, r4)
                return r2
        }

        @Override // p468x2.C6757a
        public final void c(android.view.View r1, android.view.accessibility.AccessibilityEvent r2) {
                r0 = this;
                super.c(r1, r2)
                java.lang.String r0 = "androidx.drawerlayout.widget.DrawerLayout"
                r2.setClassName(r0)
                return
        }

        @Override // p468x2.C6757a
        public final void d(android.view.View r2, p488y2.j r3) {
                r1 = this;
                int[] r0 = androidx.drawerlayout.widget.DrawerLayout.f30771h0
                android.view.View$AccessibilityDelegate r1 = r1.f82839a
                android.view.accessibility.AccessibilityNodeInfo r0 = r3.f84798a
                r1.onInitializeAccessibilityNodeInfo(r2, r0)
                java.lang.String r1 = "androidx.drawerlayout.widget.DrawerLayout"
                r3.h(r1)
                r1 = 0
                r0.setFocusable(r1)
                r0.setFocused(r1)
                y2.j$a r1 = y2.j.a.f84801e
                java.lang.Object r1 = r1.f84814a
                android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r1 = (android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction) r1
                r0.removeAction(r1)
                y2.j$a r1 = y2.j.a.f84802f
                java.lang.Object r1 = r1.f84814a
                android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r1 = (android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction) r1
                r0.removeAction(r1)
                return
        }

        @Override // p468x2.C6757a
        public final boolean f(android.view.ViewGroup r2, android.view.View r3, android.view.accessibility.AccessibilityEvent r4) {
                r1 = this;
                int[] r0 = androidx.drawerlayout.widget.DrawerLayout.f30771h0
                android.view.View$AccessibilityDelegate r1 = r1.f82839a
                boolean r1 = r1.onRequestSendAccessibilityEvent(r2, r3, r4)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p468x2.C6757a {
        @Override // p468x2.C6757a
        public final void d(android.view.View r3, p488y2.j r4) {
                r2 = this;
                android.view.View$AccessibilityDelegate r2 = r2.f82839a
                android.view.accessibility.AccessibilityNodeInfo r0 = r4.f84798a
                r2.onInitializeAccessibilityNodeInfo(r3, r0)
                int[] r2 = androidx.drawerlayout.widget.DrawerLayout.f30771h0
                java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
                int r2 = r3.getImportantForAccessibility()
                r1 = 4
                if (r2 == r1) goto L1a
                int r2 = r3.getImportantForAccessibility()
                r3 = 2
                if (r2 == r3) goto L1a
                return
            L1a:
                r2 = -1
                r4.f84799b = r2
                r2 = 0
                r0.setParent(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        void a(android.view.View r1);

        void b(android.view.View r1);

        void c(android.view.View r1, float r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends android.view.ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f30803b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f30804c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f30805d;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends G2.a {
        public static final android.os.Parcelable.Creator<androidx.drawerlayout.widget.DrawerLayout.g> CREATOR = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f30806c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f30807d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f30808e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f30809f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f30810g;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.ClassLoaderCreator<androidx.drawerlayout.widget.DrawerLayout.g> {
            @Override // android.os.Parcelable.Creator
            public final java.lang.Object createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    androidx.drawerlayout.widget.DrawerLayout$g r1 = new androidx.drawerlayout.widget.DrawerLayout$g
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final androidx.drawerlayout.widget.DrawerLayout.g createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                    r0 = this;
                    androidx.drawerlayout.widget.DrawerLayout$g r0 = new androidx.drawerlayout.widget.DrawerLayout$g
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final java.lang.Object[] newArray(int r1) {
                    r0 = this;
                    androidx.drawerlayout.widget.DrawerLayout$g[] r0 = new androidx.drawerlayout.widget.DrawerLayout.g[r1]
                    return r0
            }
        }

        static {
                androidx.drawerlayout.widget.DrawerLayout$g$a r0 = new androidx.drawerlayout.widget.DrawerLayout$g$a
                r0.<init>()
                androidx.drawerlayout.widget.DrawerLayout.g.CREATOR = r0
                return
        }

        public g(android.os.Parcel r1, java.lang.ClassLoader r2) {
                r0 = this;
                r0.<init>(r1, r2)
                r2 = 0
                r0.f30806c = r2
                int r2 = r1.readInt()
                r0.f30806c = r2
                int r2 = r1.readInt()
                r0.f30807d = r2
                int r2 = r1.readInt()
                r0.f30808e = r2
                int r2 = r1.readInt()
                r0.f30809f = r2
                int r1 = r1.readInt()
                r0.f30810g = r1
                return
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                int r2 = r0.f30806c
                r1.writeInt(r2)
                int r2 = r0.f30807d
                r1.writeInt(r2)
                int r2 = r0.f30808e
                r1.writeInt(r2)
                int r2 = r0.f30809f
                r1.writeInt(r2)
                int r0 = r0.f30810g
                r1.writeInt(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class h implements androidx.drawerlayout.widget.DrawerLayout.e {
        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void a(android.view.View r1) {
                r0 = this;
                return
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void b(android.view.View r1) {
                r0 = this;
                return
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void c(android.view.View r1, float r2) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class i extends H2.d.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f30811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public H2.d f30812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.drawerlayout.widget.DrawerLayout.i.a f30813c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.drawerlayout.widget.DrawerLayout f30814d;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ androidx.drawerlayout.widget.DrawerLayout.i f30815a;

            public a(androidx.drawerlayout.widget.DrawerLayout.i r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f30815a = r1
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r15 = this;
                    androidx.drawerlayout.widget.DrawerLayout$i r15 = r15.f30815a
                    H2.d r0 = r15.f30812b
                    int r0 = r0.f6044o
                    r1 = 3
                    r2 = 1
                    int r3 = r15.f30811a
                    r4 = 0
                    if (r3 != r1) goto Lf
                    r5 = r2
                    goto L10
                Lf:
                    r5 = r4
                L10:
                    androidx.drawerlayout.widget.DrawerLayout r6 = r15.f30814d
                    r7 = 5
                    if (r5 == 0) goto L24
                    android.view.View r8 = r6.e(r1)
                    if (r8 == 0) goto L21
                    int r9 = r8.getWidth()
                    int r9 = -r9
                    goto L22
                L21:
                    r9 = r4
                L22:
                    int r9 = r9 + r0
                    goto L2d
                L24:
                    android.view.View r8 = r6.e(r7)
                    int r9 = r6.getWidth()
                    int r9 = r9 - r0
                L2d:
                    if (r8 == 0) goto L8b
                    if (r5 == 0) goto L37
                    int r0 = r8.getLeft()
                    if (r0 < r9) goto L3f
                L37:
                    if (r5 != 0) goto L8b
                    int r0 = r8.getLeft()
                    if (r0 <= r9) goto L8b
                L3f:
                    int r0 = r6.h(r8)
                    if (r0 != 0) goto L8b
                    android.view.ViewGroup$LayoutParams r0 = r8.getLayoutParams()
                    androidx.drawerlayout.widget.DrawerLayout$f r0 = (androidx.drawerlayout.widget.DrawerLayout.f) r0
                    H2.d r15 = r15.f30812b
                    int r5 = r8.getTop()
                    r15.r(r8, r9, r5)
                    r0.f30804c = r2
                    r6.invalidate()
                    if (r3 != r1) goto L5c
                    r1 = r7
                L5c:
                    android.view.View r15 = r6.e(r1)
                    if (r15 == 0) goto L65
                    r6.c(r15, r2)
                L65:
                    boolean r15 = r6.f30776Q
                    if (r15 != 0) goto L8b
                    long r7 = android.os.SystemClock.uptimeMillis()
                    r11 = 3
                    r12 = 0
                    r13 = 0
                    r14 = 0
                    r9 = r7
                    android.view.MotionEvent r15 = android.view.MotionEvent.obtain(r7, r9, r11, r12, r13, r14)
                    int r0 = r6.getChildCount()
                L7a:
                    if (r4 >= r0) goto L86
                    android.view.View r1 = r6.getChildAt(r4)
                    r1.dispatchTouchEvent(r15)
                    int r4 = r4 + 1
                    goto L7a
                L86:
                    r15.recycle()
                    r6.f30776Q = r2
                L8b:
                    return
            }
        }

        public i(androidx.drawerlayout.widget.DrawerLayout r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f30814d = r1
                androidx.drawerlayout.widget.DrawerLayout$i$a r1 = new androidx.drawerlayout.widget.DrawerLayout$i$a
                r1.<init>(r0)
                r0.f30813c = r1
                r0.f30811a = r2
                return
        }

        @Override // H2.d.c
        public final int a(android.view.View r2, int r3) {
                r1 = this;
                androidx.drawerlayout.widget.DrawerLayout r1 = r1.f30814d
                r0 = 3
                boolean r0 = r1.b(r2, r0)
                if (r0 == 0) goto L18
                int r1 = r2.getWidth()
                int r1 = -r1
                r2 = 0
                int r2 = java.lang.Math.min(r3, r2)
                int r1 = java.lang.Math.max(r1, r2)
                return r1
            L18:
                int r1 = r1.getWidth()
                int r2 = r2.getWidth()
                int r2 = r1 - r2
                int r1 = java.lang.Math.min(r3, r1)
                int r1 = java.lang.Math.max(r2, r1)
                return r1
        }

        @Override // H2.d.c
        public final int b(android.view.View r1, int r2) {
                r0 = this;
                int r0 = r1.getTop()
                return r0
        }

        @Override // H2.d.c
        public final int c(android.view.View r1) {
                r0 = this;
                boolean r0 = androidx.drawerlayout.widget.DrawerLayout.m(r1)
                if (r0 == 0) goto Lb
                int r0 = r1.getWidth()
                return r0
            Lb:
                r0 = 0
                return r0
        }

        @Override // H2.d.c
        public final void e(int r3, int r4) {
                r2 = this;
                r0 = 1
                r3 = r3 & r0
                androidx.drawerlayout.widget.DrawerLayout r1 = r2.f30814d
                if (r3 != r0) goto Lc
                r3 = 3
                android.view.View r3 = r1.e(r3)
                goto L11
            Lc:
                r3 = 5
                android.view.View r3 = r1.e(r3)
            L11:
                if (r3 == 0) goto L1e
                int r0 = r1.h(r3)
                if (r0 != 0) goto L1e
                H2.d r2 = r2.f30812b
                r2.b(r3, r4)
            L1e:
                return
        }

        @Override // H2.d.c
        public final void f() {
                r3 = this;
                androidx.drawerlayout.widget.DrawerLayout$i$a r0 = r3.f30813c
                androidx.drawerlayout.widget.DrawerLayout r3 = r3.f30814d
                r1 = 160(0xa0, double:7.9E-322)
                r3.postDelayed(r0, r1)
                return
        }

        @Override // H2.d.c
        public final void g(android.view.View r1, int r2) {
                r0 = this;
                android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
                androidx.drawerlayout.widget.DrawerLayout$f r1 = (androidx.drawerlayout.widget.DrawerLayout.f) r1
                r2 = 0
                r1.f30804c = r2
                int r1 = r0.f30811a
                r2 = 3
                if (r1 != r2) goto Lf
                r2 = 5
            Lf:
                androidx.drawerlayout.widget.DrawerLayout r0 = r0.f30814d
                android.view.View r1 = r0.e(r2)
                if (r1 == 0) goto L1b
                r2 = 1
                r0.c(r1, r2)
            L1b:
                return
        }

        @Override // H2.d.c
        public final void h(int r2) {
                r1 = this;
                H2.d r0 = r1.f30812b
                android.view.View r0 = r0.f6049t
                androidx.drawerlayout.widget.DrawerLayout r1 = r1.f30814d
                r1.t(r0, r2)
                return
        }

        @Override // H2.d.c
        public final void i(android.view.View r2, int r3, int r4) {
                r1 = this;
                int r4 = r2.getWidth()
                androidx.drawerlayout.widget.DrawerLayout r1 = r1.f30814d
                r0 = 3
                boolean r0 = r1.b(r2, r0)
                if (r0 == 0) goto L12
                int r3 = r3 + r4
                float r3 = (float) r3
            Lf:
                float r4 = (float) r4
                float r3 = r3 / r4
                goto L19
            L12:
                int r0 = r1.getWidth()
                int r0 = r0 - r3
                float r3 = (float) r0
                goto Lf
            L19:
                r1.q(r2, r3)
                r4 = 0
                int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                if (r3 != 0) goto L23
                r3 = 4
                goto L24
            L23:
                r3 = 0
            L24:
                r2.setVisibility(r3)
                r1.invalidate()
                return
        }

        @Override // H2.d.c
        public final void j(android.view.View r7, float r8, float r9) {
                r6 = this;
                androidx.drawerlayout.widget.DrawerLayout r9 = r6.f30814d
                int[] r0 = androidx.drawerlayout.widget.DrawerLayout.f30771h0
                android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
                androidx.drawerlayout.widget.DrawerLayout$f r0 = (androidx.drawerlayout.widget.DrawerLayout.f) r0
                float r0 = r0.f30803b
                int r1 = r7.getWidth()
                r2 = 3
                boolean r2 = r9.b(r7, r2)
                r3 = 1056964608(0x3f000000, float:0.5)
                r4 = 0
                if (r2 == 0) goto L29
                int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                if (r8 > 0) goto L27
                if (r8 != 0) goto L25
                int r8 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                if (r8 <= 0) goto L25
                goto L27
            L25:
                int r8 = -r1
                goto L3e
            L27:
                r8 = 0
                goto L3e
            L29:
                int r2 = r9.getWidth()
                int r5 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                if (r5 < 0) goto L3c
                int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                if (r8 != 0) goto L3a
                int r8 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                if (r8 <= 0) goto L3a
                goto L3c
            L3a:
                r8 = r2
                goto L3e
            L3c:
                int r2 = r2 - r1
                goto L3a
            L3e:
                H2.d r6 = r6.f30812b
                int r7 = r7.getTop()
                r6.p(r8, r7)
                r9.invalidate()
                return
        }

        @Override // H2.d.c
        public final boolean k(android.view.View r2, int r3) {
                r1 = this;
                androidx.drawerlayout.widget.DrawerLayout r3 = r1.f30814d
                boolean r0 = androidx.drawerlayout.widget.DrawerLayout.m(r2)
                if (r0 == 0) goto L18
                int r1 = r1.f30811a
                boolean r1 = r3.b(r2, r1)
                if (r1 == 0) goto L18
                int r1 = r3.h(r2)
                if (r1 != 0) goto L18
                r1 = 1
                return r1
            L18:
                r1 = 0
                return r1
        }
    }

    static {
            r0 = 16843828(0x1010434, float:2.3696574E-38)
            int[] r0 = new int[]{r0}
            androidx.drawerlayout.widget.DrawerLayout.f30771h0 = r0
            r0 = 16842931(0x10100b3, float:2.369406E-38)
            int[] r0 = new int[]{r0}
            androidx.drawerlayout.widget.DrawerLayout.f30772i0 = r0
            return
    }

    public DrawerLayout(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public DrawerLayout(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969098(0x7f04020a, float:1.7546868E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public DrawerLayout(android.content.Context r8, android.util.AttributeSet r9, int r10) {
            r7 = this;
            r7.<init>(r8, r9, r10)
            androidx.drawerlayout.widget.DrawerLayout$d r0 = new androidx.drawerlayout.widget.DrawerLayout$d
            r0.<init>()
            r0 = -1728053248(0xffffffff99000000, float:-6.617445E-24)
            r7.f30785c = r0
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r7.f30789e = r0
            r0 = 1
            r7.f30798x = r0
            r1 = 3
            r7.f30799y = r1
            r7.f30773H = r1
            r7.f30774L = r1
            r7.f30775M = r1
            androidx.drawerlayout.widget.DrawerLayout$a r2 = new androidx.drawerlayout.widget.DrawerLayout$a
            r2.<init>(r7)
            r7.f30794g0 = r2
            r2 = 262144(0x40000, float:3.67342E-40)
            r7.setDescendantFocusability(r2)
            android.content.res.Resources r2 = r7.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            float r2 = r2.density
            r3 = 1115684864(0x42800000, float:64.0)
            float r3 = r3 * r2
            r4 = 1056964608(0x3f000000, float:0.5)
            float r3 = r3 + r4
            int r3 = (int) r3
            r7.f30783b = r3
            r3 = 1137180672(0x43c80000, float:400.0)
            float r2 = r2 * r3
            androidx.drawerlayout.widget.DrawerLayout$i r3 = new androidx.drawerlayout.widget.DrawerLayout$i
            r3.<init>(r7, r1)
            r7.f30795h = r3
            androidx.drawerlayout.widget.DrawerLayout$i r1 = new androidx.drawerlayout.widget.DrawerLayout$i
            r4 = 5
            r1.<init>(r7, r4)
            r7.f30796j = r1
            H2.d r4 = new H2.d
            android.content.Context r5 = r7.getContext()
            r4.<init>(r5, r7, r3)
            int r5 = r4.f6032b
            float r5 = (float) r5
            r6 = 1065353216(0x3f800000, float:1.0)
            float r5 = r5 * r6
            int r5 = (int) r5
            r4.f6032b = r5
            r7.f30791f = r4
            r4.f6046q = r0
            r4.f6043n = r2
            r3.f30812b = r4
            H2.d r3 = new H2.d
            android.content.Context r4 = r7.getContext()
            r3.<init>(r4, r7, r1)
            int r4 = r3.f6032b
            float r4 = (float) r4
            float r6 = r6 * r4
            int r4 = (int) r6
            r3.f6032b = r4
            r7.f30793g = r3
            r4 = 2
            r3.f6046q = r4
            r3.f6043n = r2
            r1.f30812b = r3
            r7.setFocusableInTouchMode(r0)
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            r7.setImportantForAccessibility(r0)
            androidx.drawerlayout.widget.DrawerLayout$c r0 = new androidx.drawerlayout.widget.DrawerLayout$c
            r0.<init>(r7)
            p468x2.E.k(r7, r0)
            r0 = 0
            r7.setMotionEventSplittingEnabled(r0)
            boolean r1 = r7.getFitsSystemWindows()
            if (r1 == 0) goto Lbf
            androidx.drawerlayout.widget.DrawerLayout$b r1 = new androidx.drawerlayout.widget.DrawerLayout$b
            r1.<init>()
            r7.setOnApplyWindowInsetsListener(r1)
            r1 = 1280(0x500, float:1.794E-42)
            r7.setSystemUiVisibility(r1)
            int[] r1 = androidx.drawerlayout.widget.DrawerLayout.f30771h0
            android.content.res.TypedArray r1 = r8.obtainStyledAttributes(r1)
            android.graphics.drawable.Drawable r2 = r1.getDrawable(r0)     // Catch: java.lang.Throwable -> Lba
            r7.f30782a0 = r2     // Catch: java.lang.Throwable -> Lba
            r1.recycle()
            goto Lbf
        Lba:
            r7 = move-exception
            r1.recycle()
            throw r7
        Lbf:
            int[] r1 = P2.a.f15283a
            android.content.res.TypedArray r8 = r8.obtainStyledAttributes(r9, r1, r10, r0)
            boolean r9 = r8.hasValue(r0)     // Catch: java.lang.Throwable -> Ld3
            if (r9 == 0) goto Ld5
            r9 = 0
            float r9 = r8.getDimension(r0, r9)     // Catch: java.lang.Throwable -> Ld3
            r7.f30781a = r9     // Catch: java.lang.Throwable -> Ld3
            goto Le2
        Ld3:
            r7 = move-exception
            goto Led
        Ld5:
            android.content.res.Resources r9 = r7.getResources()     // Catch: java.lang.Throwable -> Ld3
            r10 = 2131165408(0x7f0700e0, float:1.7945032E38)
            float r9 = r9.getDimension(r10)     // Catch: java.lang.Throwable -> Ld3
            r7.f30781a = r9     // Catch: java.lang.Throwable -> Ld3
        Le2:
            r8.recycle()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r7.f30788d0 = r8
            return
        Led:
            r8.recycle()
            throw r7
    }

    public static java.lang.String j(int r2) {
            r0 = r2 & 3
            r1 = 3
            if (r0 != r1) goto L8
            java.lang.String r2 = "LEFT"
            return r2
        L8:
            r0 = r2 & 5
            r1 = 5
            if (r0 != r1) goto L10
            java.lang.String r2 = "RIGHT"
            return r2
        L10:
            java.lang.String r2 = java.lang.Integer.toHexString(r2)
            return r2
    }

    public static boolean k(android.view.View r0) {
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r0 = (androidx.drawerlayout.widget.DrawerLayout.f) r0
            int r0 = r0.f30802a
            if (r0 != 0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public static boolean l(android.view.View r3) {
            boolean r0 = m(r3)
            if (r0 == 0) goto L15
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r3 = (androidx.drawerlayout.widget.DrawerLayout.f) r3
            int r3 = r3.f30805d
            r0 = 1
            r3 = r3 & r0
            if (r3 != r0) goto L13
            return r0
        L13:
            r3 = 0
            return r3
        L15:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "View "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = " is not a drawer"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static boolean m(android.view.View r2) {
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r0 = (androidx.drawerlayout.widget.DrawerLayout.f) r0
            int r0 = r0.f30802a
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            int r2 = r2.getLayoutDirection()
            int r2 = android.view.Gravity.getAbsoluteGravity(r0, r2)
            r0 = r2 & 3
            if (r0 == 0) goto L17
            goto L1b
        L17:
            r2 = r2 & 5
            if (r2 == 0) goto L1d
        L1b:
            r2 = 1
            return r2
        L1d:
            r2 = 0
            return r2
    }

    public final void a(androidx.drawerlayout.widget.DrawerLayout.e r2) {
            r1 = this;
            if (r2 != 0) goto L3
            return
        L3:
            java.util.ArrayList r0 = r1.f30778U
            if (r0 != 0) goto Le
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f30778U = r0
        Le:
            java.util.ArrayList r1 = r1.f30778U
            r1.add(r2)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(java.util.ArrayList<android.view.View> r8, int r9, int r10) {
            r7 = this;
            int r0 = r7.getDescendantFocusability()
            r1 = 393216(0x60000, float:5.51013E-40)
            if (r0 != r1) goto L9
            return
        L9:
            int r0 = r7.getChildCount()
            r1 = 0
            r2 = r1
            r3 = r2
        L10:
            java.util.ArrayList<android.view.View> r4 = r7.f30788d0
            if (r2 >= r0) goto L2f
            android.view.View r5 = r7.getChildAt(r2)
            boolean r6 = m(r5)
            if (r6 == 0) goto L29
            boolean r4 = l(r5)
            if (r4 == 0) goto L2c
            r5.addFocusables(r8, r9, r10)
            r3 = 1
            goto L2c
        L29:
            r4.add(r5)
        L2c:
            int r2 = r2 + 1
            goto L10
        L2f:
            if (r3 != 0) goto L49
            int r7 = r4.size()
        L35:
            if (r1 >= r7) goto L49
            java.lang.Object r0 = r4.get(r1)
            android.view.View r0 = (android.view.View) r0
            int r2 = r0.getVisibility()
            if (r2 != 0) goto L46
            r0.addFocusables(r8, r9, r10)
        L46:
            int r1 = r1 + 1
            goto L35
        L49:
            r4.clear()
            return
    }

    @Override // android.view.ViewGroup
    public final void addView(android.view.View r1, int r2, android.view.ViewGroup.LayoutParams r3) {
            r0 = this;
            super.addView(r1, r2, r3)
            android.view.View r0 = r0.f()
            if (r0 != 0) goto L17
            boolean r0 = m(r1)
            if (r0 == 0) goto L10
            goto L17
        L10:
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            r0 = 1
            r1.setImportantForAccessibility(r0)
            return
        L17:
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            r0 = 4
            r1.setImportantForAccessibility(r0)
            return
    }

    public final boolean b(android.view.View r1, int r2) {
            r0 = this;
            int r0 = r0.i(r1)
            r0 = r0 & r2
            if (r0 != r2) goto L9
            r0 = 1
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final void c(android.view.View r5, boolean r6) {
            r4 = this;
            boolean r0 = m(r5)
            if (r0 == 0) goto L6e
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r0 = (androidx.drawerlayout.widget.DrawerLayout.f) r0
            boolean r1 = r4.f30798x
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L17
            r0.f30803b = r3
            r0.f30805d = r2
            goto L6a
        L17:
            r1 = 4
            if (r6 == 0) goto L43
            int r6 = r0.f30805d
            r6 = r6 | r1
            r0.f30805d = r6
            r6 = 3
            boolean r6 = r4.b(r5, r6)
            if (r6 == 0) goto L35
            int r6 = r5.getWidth()
            int r6 = -r6
            int r0 = r5.getTop()
            H2.d r1 = r4.f30791f
            r1.r(r5, r6, r0)
            goto L6a
        L35:
            int r6 = r4.getWidth()
            int r0 = r5.getTop()
            H2.d r1 = r4.f30793g
            r1.r(r5, r6, r0)
            goto L6a
        L43:
            android.view.ViewGroup$LayoutParams r6 = r5.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r6 = (androidx.drawerlayout.widget.DrawerLayout.f) r6
            float r6 = r6.f30803b
            int r0 = r5.getWidth()
            float r0 = (float) r0
            float r6 = r6 * r0
            int r6 = (int) r6
            float r0 = r0 * r3
            int r0 = (int) r0
            int r0 = r0 - r6
            r6 = 3
            boolean r6 = r4.b(r5, r6)
            if (r6 == 0) goto L5d
            goto L5e
        L5d:
            int r0 = -r0
        L5e:
            r5.offsetLeftAndRight(r0)
            r4.q(r5, r3)
            r4.t(r5, r2)
            r5.setVisibility(r1)
        L6a:
            r4.invalidate()
            return
        L6e:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "View "
            r6.<init>(r0)
            r6.append(r5)
            java.lang.String r5 = " is not a sliding drawer"
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r4.<init>(r5)
            throw r4
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(android.view.ViewGroup.LayoutParams r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.drawerlayout.widget.DrawerLayout.f
            if (r0 == 0) goto Lc
            boolean r1 = super.checkLayoutParams(r2)
            if (r1 == 0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    @Override // H2.c
    public final void close() {
            r3 = this;
            r0 = 8388611(0x800003, float:1.1754948E-38)
            android.view.View r1 = r3.e(r0)
            if (r1 == 0) goto Le
            r0 = 1
            r3.c(r1, r0)
            return
        Le:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "No drawer view found with gravity "
            r1.<init>(r2)
            java.lang.String r0 = j(r0)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r3.<init>(r0)
            throw r3
    }

    @Override // android.view.View
    public final void computeScroll() {
            r4 = this;
            int r0 = r4.getChildCount()
            r1 = 0
            r2 = 0
        L6:
            if (r2 >= r0) goto L1b
            android.view.View r3 = r4.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r3 = (androidx.drawerlayout.widget.DrawerLayout.f) r3
            float r3 = r3.f30803b
            float r1 = java.lang.Math.max(r1, r3)
            int r2 = r2 + 1
            goto L6
        L1b:
            r4.f30787d = r1
            H2.d r0 = r4.f30791f
            boolean r0 = r0.g()
            H2.d r1 = r4.f30793g
            boolean r1 = r1.g()
            if (r0 != 0) goto L2f
            if (r1 == 0) goto L2e
            goto L2f
        L2e:
            return
        L2f:
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            r4.postInvalidateOnAnimation()
            return
    }

    public final void d(boolean r10) {
            r9 = this;
            int r0 = r9.getChildCount()
            r1 = 0
            r2 = r1
            r3 = r2
        L7:
            if (r2 >= r0) goto L4c
            android.view.View r4 = r9.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r5 = (androidx.drawerlayout.widget.DrawerLayout.f) r5
            boolean r6 = m(r4)
            if (r6 == 0) goto L49
            if (r10 == 0) goto L20
            boolean r6 = r5.f30804c
            if (r6 != 0) goto L20
            goto L49
        L20:
            int r6 = r4.getWidth()
            r7 = 3
            boolean r7 = r9.b(r4, r7)
            if (r7 == 0) goto L38
            int r6 = -r6
            int r7 = r4.getTop()
            H2.d r8 = r9.f30791f
            boolean r4 = r8.r(r4, r6, r7)
        L36:
            r3 = r3 | r4
            goto L47
        L38:
            int r6 = r9.getWidth()
            int r7 = r4.getTop()
            H2.d r8 = r9.f30793g
            boolean r4 = r8.r(r4, r6, r7)
            goto L36
        L47:
            r5.f30804c = r1
        L49:
            int r2 = r2 + 1
            goto L7
        L4c:
            androidx.drawerlayout.widget.DrawerLayout$i r10 = r9.f30795h
            androidx.drawerlayout.widget.DrawerLayout$i$a r0 = r10.f30813c
            androidx.drawerlayout.widget.DrawerLayout r10 = r10.f30814d
            r10.removeCallbacks(r0)
            androidx.drawerlayout.widget.DrawerLayout$i r10 = r9.f30796j
            androidx.drawerlayout.widget.DrawerLayout$i$a r0 = r10.f30813c
            androidx.drawerlayout.widget.DrawerLayout r10 = r10.f30814d
            r10.removeCallbacks(r0)
            if (r3 == 0) goto L63
            r9.invalidate()
        L63:
            return
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(android.view.MotionEvent r9) {
            r8 = this;
            int r0 = r9.getSource()
            r0 = r0 & 2
            if (r0 == 0) goto Lc5
            int r0 = r9.getAction()
            r1 = 10
            if (r0 == r1) goto Lc5
            float r0 = r8.f30787d
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L19
            goto Lc5
        L19:
            int r0 = r8.getChildCount()
            if (r0 == 0) goto Lc3
            float r1 = r9.getX()
            float r2 = r9.getY()
            r3 = 1
            int r0 = r0 - r3
        L29:
            if (r0 < 0) goto Lc3
            android.view.View r4 = r8.getChildAt(r0)
            android.graphics.Rect r5 = r8.f30790e0
            if (r5 != 0) goto L3a
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            r8.f30790e0 = r5
        L3a:
            android.graphics.Rect r5 = r8.f30790e0
            r4.getHitRect(r5)
            android.graphics.Rect r5 = r8.f30790e0
            int r6 = (int) r1
            int r7 = (int) r2
            boolean r5 = r5.contains(r6, r7)
            if (r5 == 0) goto Lbf
            boolean r5 = k(r4)
            if (r5 == 0) goto L50
            goto Lbf
        L50:
            android.graphics.Matrix r5 = r4.getMatrix()
            boolean r5 = r5.isIdentity()
            if (r5 != 0) goto L9c
            int r5 = r8.getScrollX()
            int r6 = r4.getLeft()
            int r5 = r5 - r6
            float r5 = (float) r5
            int r6 = r8.getScrollY()
            int r7 = r4.getTop()
            int r6 = r6 - r7
            float r6 = (float) r6
            android.view.MotionEvent r7 = android.view.MotionEvent.obtain(r9)
            r7.offsetLocation(r5, r6)
            android.graphics.Matrix r5 = r4.getMatrix()
            boolean r6 = r5.isIdentity()
            if (r6 != 0) goto L94
            android.graphics.Matrix r6 = r8.f30792f0
            if (r6 != 0) goto L8a
            android.graphics.Matrix r6 = new android.graphics.Matrix
            r6.<init>()
            r8.f30792f0 = r6
        L8a:
            android.graphics.Matrix r6 = r8.f30792f0
            r5.invert(r6)
            android.graphics.Matrix r5 = r8.f30792f0
            r7.transform(r5)
        L94:
            boolean r4 = r4.dispatchGenericMotionEvent(r7)
            r7.recycle()
            goto Lbc
        L9c:
            int r5 = r8.getScrollX()
            int r6 = r4.getLeft()
            int r5 = r5 - r6
            float r5 = (float) r5
            int r6 = r8.getScrollY()
            int r7 = r4.getTop()
            int r6 = r6 - r7
            float r6 = (float) r6
            r9.offsetLocation(r5, r6)
            boolean r4 = r4.dispatchGenericMotionEvent(r9)
            float r5 = -r5
            float r6 = -r6
            r9.offsetLocation(r5, r6)
        Lbc:
            if (r4 == 0) goto Lbf
            return r3
        Lbf:
            int r0 = r0 + (-1)
            goto L29
        Lc3:
            r8 = 0
            return r8
        Lc5:
            boolean r8 = super.dispatchGenericMotionEvent(r9)
            return r8
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(android.graphics.Canvas r12, android.view.View r13, long r14) {
            r11 = this;
            int r0 = r11.getHeight()
            boolean r1 = k(r13)
            int r2 = r11.getWidth()
            int r3 = r12.save()
            r4 = 0
            if (r1 == 0) goto L62
            int r5 = r11.getChildCount()
            r6 = r4
            r7 = r6
        L19:
            if (r6 >= r5) goto L5a
            android.view.View r8 = r11.getChildAt(r6)
            if (r8 == r13) goto L57
            int r9 = r8.getVisibility()
            if (r9 != 0) goto L57
            android.graphics.drawable.Drawable r9 = r8.getBackground()
            if (r9 == 0) goto L57
            int r9 = r9.getOpacity()
            r10 = -1
            if (r9 != r10) goto L57
            boolean r9 = m(r8)
            if (r9 == 0) goto L57
            int r9 = r8.getHeight()
            if (r9 >= r0) goto L41
            goto L57
        L41:
            r9 = 3
            boolean r9 = r11.b(r8, r9)
            if (r9 == 0) goto L50
            int r8 = r8.getRight()
            if (r8 <= r7) goto L57
            r7 = r8
            goto L57
        L50:
            int r8 = r8.getLeft()
            if (r8 >= r2) goto L57
            r2 = r8
        L57:
            int r6 = r6 + 1
            goto L19
        L5a:
            int r0 = r11.getHeight()
            r12.clipRect(r7, r4, r2, r0)
            r4 = r7
        L62:
            boolean r13 = super.drawChild(r12, r13, r14)
            r12.restoreToCount(r3)
            float r14 = r11.f30787d
            r15 = 0
            int r15 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            if (r15 <= 0) goto L94
            if (r1 == 0) goto L94
            int r15 = r11.f30785c
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r0 = r0 & r15
            int r0 = r0 >>> 24
            float r0 = (float) r0
            float r0 = r0 * r14
            int r14 = (int) r0
            int r14 = r14 << 24
            r0 = 16777215(0xffffff, float:2.3509886E-38)
            r15 = r15 & r0
            r14 = r14 | r15
            android.graphics.Paint r10 = r11.f30789e
            r10.setColor(r14)
            float r6 = (float) r4
            float r8 = (float) r2
            int r11 = r11.getHeight()
            float r9 = (float) r11
            r7 = 0
            r5 = r12
            r5.drawRect(r6, r7, r8, r9, r10)
        L94:
            return r13
    }

    public final android.view.View e(int r5) {
            r4 = this;
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            int r0 = r4.getLayoutDirection()
            int r5 = android.view.Gravity.getAbsoluteGravity(r5, r0)
            r5 = r5 & 7
            int r0 = r4.getChildCount()
            r1 = 0
        L11:
            if (r1 >= r0) goto L23
            android.view.View r2 = r4.getChildAt(r1)
            int r3 = r4.i(r2)
            r3 = r3 & 7
            if (r3 != r5) goto L20
            return r2
        L20:
            int r1 = r1 + 1
            goto L11
        L23:
            r4 = 0
            return r4
    }

    public final android.view.View f() {
            r5 = this;
            int r0 = r5.getChildCount()
            r1 = 0
        L5:
            if (r1 >= r0) goto L1b
            android.view.View r2 = r5.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r3 = (androidx.drawerlayout.widget.DrawerLayout.f) r3
            int r3 = r3.f30805d
            r4 = 1
            r3 = r3 & r4
            if (r3 != r4) goto L18
            return r2
        L18:
            int r1 = r1 + 1
            goto L5
        L1b:
            r5 = 0
            return r5
    }

    public final android.view.View g() {
            r5 = this;
            int r0 = r5.getChildCount()
            r1 = 0
        L5:
            if (r1 >= r0) goto L41
            android.view.View r2 = r5.getChildAt(r1)
            boolean r3 = m(r2)
            if (r3 == 0) goto L3e
            boolean r3 = m(r2)
            if (r3 == 0) goto L25
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r3 = (androidx.drawerlayout.widget.DrawerLayout.f) r3
            float r3 = r3.f30803b
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L3e
            return r2
        L25:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "View "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = " is not a drawer"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        L3e:
            int r1 = r1 + 1
            goto L5
        L41:
            r5 = 0
            return r5
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateDefaultLayoutParams() {
            r1 = this;
            androidx.drawerlayout.widget.DrawerLayout$f r1 = new androidx.drawerlayout.widget.DrawerLayout$f
            r0 = -1
            r1.<init>(r0, r0)
            r0 = 0
            r1.f30802a = r0
            return r1
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.util.AttributeSet r4) {
            r3 = this;
            androidx.drawerlayout.widget.DrawerLayout$f r0 = new androidx.drawerlayout.widget.DrawerLayout$f
            android.content.Context r3 = r3.getContext()
            r0.<init>(r3, r4)
            r1 = 0
            r0.f30802a = r1
            int[] r2 = androidx.drawerlayout.widget.DrawerLayout.f30772i0
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r2)
            int r4 = r3.getInt(r1, r1)
            r0.f30802a = r4
            r3.recycle()
            return r0
    }

    @Override // android.view.ViewGroup
    public final android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams r2) {
            r1 = this;
            boolean r1 = r2 instanceof androidx.drawerlayout.widget.DrawerLayout.f
            r0 = 0
            if (r1 == 0) goto L13
            androidx.drawerlayout.widget.DrawerLayout$f r1 = new androidx.drawerlayout.widget.DrawerLayout$f
            androidx.drawerlayout.widget.DrawerLayout$f r2 = (androidx.drawerlayout.widget.DrawerLayout.f) r2
            r1.<init>(r2)
            r1.f30802a = r0
            int r2 = r2.f30802a
            r1.f30802a = r2
            return r1
        L13:
            boolean r1 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r1 == 0) goto L21
            androidx.drawerlayout.widget.DrawerLayout$f r1 = new androidx.drawerlayout.widget.DrawerLayout$f
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            r1.<init>(r2)
            r1.f30802a = r0
            return r1
        L21:
            androidx.drawerlayout.widget.DrawerLayout$f r1 = new androidx.drawerlayout.widget.DrawerLayout$f
            r1.<init>(r2)
            r1.f30802a = r0
            return r1
    }

    public float getDrawerElevation() {
            r0 = this;
            float r0 = r0.f30781a
            return r0
    }

    public android.graphics.drawable.Drawable getStatusBarBackgroundDrawable() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f30782a0
            return r0
    }

    public final int h(android.view.View r4) {
            r3 = this;
            boolean r0 = m(r4)
            if (r0 == 0) goto L63
            android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r4 = (androidx.drawerlayout.widget.DrawerLayout.f) r4
            int r4 = r4.f30802a
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            int r0 = r3.getLayoutDirection()
            r1 = 3
            if (r4 == r1) goto L52
            r2 = 5
            if (r4 == r2) goto L43
            r2 = 8388611(0x800003, float:1.1754948E-38)
            if (r4 == r2) goto L34
            r2 = 8388613(0x800005, float:1.175495E-38)
            if (r4 == r2) goto L25
            goto L61
        L25:
            int r4 = r3.f30775M
            if (r4 == r1) goto L2a
            return r4
        L2a:
            if (r0 != 0) goto L2f
            int r3 = r3.f30773H
            goto L31
        L2f:
            int r3 = r3.f30799y
        L31:
            if (r3 == r1) goto L61
            return r3
        L34:
            int r4 = r3.f30774L
            if (r4 == r1) goto L39
            return r4
        L39:
            if (r0 != 0) goto L3e
            int r3 = r3.f30799y
            goto L40
        L3e:
            int r3 = r3.f30773H
        L40:
            if (r3 == r1) goto L61
            return r3
        L43:
            int r4 = r3.f30773H
            if (r4 == r1) goto L48
            return r4
        L48:
            if (r0 != 0) goto L4d
            int r3 = r3.f30775M
            goto L4f
        L4d:
            int r3 = r3.f30774L
        L4f:
            if (r3 == r1) goto L61
            return r3
        L52:
            int r4 = r3.f30799y
            if (r4 == r1) goto L57
            return r4
        L57:
            if (r0 != 0) goto L5c
            int r3 = r3.f30774L
            goto L5e
        L5c:
            int r3 = r3.f30775M
        L5e:
            if (r3 == r1) goto L61
            return r3
        L61:
            r3 = 0
            return r3
        L63:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "View "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = " is not a drawer"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
    }

    public final int i(android.view.View r2) {
            r1 = this;
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r2 = (androidx.drawerlayout.widget.DrawerLayout.f) r2
            int r2 = r2.f30802a
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            int r1 = r1.getLayoutDirection()
            int r1 = android.view.Gravity.getAbsoluteGravity(r2, r1)
            return r1
    }

    public final void n() {
            r3 = this;
            r0 = 8388611(0x800003, float:1.1754948E-38)
            android.view.View r1 = r3.e(r0)
            if (r1 == 0) goto Ld
            r3.o(r1)
            return
        Ld:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "No drawer view found with gravity "
            r1.<init>(r2)
            java.lang.String r0 = j(r0)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r3.<init>(r0)
            throw r3
    }

    public final void o(android.view.View r4) {
            r3 = this;
            boolean r0 = m(r4)
            if (r0 == 0) goto L4c
            android.view.ViewGroup$LayoutParams r0 = r4.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r0 = (androidx.drawerlayout.widget.DrawerLayout.f) r0
            boolean r1 = r3.f30798x
            if (r1 == 0) goto L1e
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.f30803b = r1
            r1 = 1
            r0.f30805d = r1
            r3.s(r4, r1)
            r3.r(r4)
            goto L48
        L1e:
            int r1 = r0.f30805d
            r1 = r1 | 2
            r0.f30805d = r1
            r0 = 3
            boolean r0 = r3.b(r4, r0)
            if (r0 == 0) goto L36
            H2.d r0 = r3.f30791f
            int r1 = r4.getTop()
            r2 = 0
            r0.r(r4, r2, r1)
            goto L48
        L36:
            int r0 = r3.getWidth()
            int r1 = r4.getWidth()
            int r0 = r0 - r1
            int r1 = r4.getTop()
            H2.d r2 = r3.f30793g
            r2.r(r4, r0, r1)
        L48:
            r3.invalidate()
            return
        L4c:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "View "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = " is not a sliding drawer"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r1 = this;
            super.onAttachedToWindow()
            r0 = 1
            r1.f30798x = r0
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r1 = this;
            super.onDetachedFromWindow()
            r0 = 1
            r1.f30798x = r0
            return
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r5) {
            r4 = this;
            super.onDraw(r5)
            boolean r0 = r4.f30786c0
            if (r0 == 0) goto L26
            android.graphics.drawable.Drawable r0 = r4.f30782a0
            if (r0 == 0) goto L26
            android.view.WindowInsets r0 = r4.f30784b0
            r1 = 0
            if (r0 == 0) goto L15
            int r0 = r0.getSystemWindowInsetTop()
            goto L16
        L15:
            r0 = r1
        L16:
            if (r0 <= 0) goto L26
            android.graphics.drawable.Drawable r2 = r4.f30782a0
            int r3 = r4.getWidth()
            r2.setBounds(r1, r1, r3, r0)
            android.graphics.drawable.Drawable r4 = r4.f30782a0
            r4.draw(r5)
        L26:
            return
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r9) {
            r8 = this;
            int r0 = r9.getActionMasked()
            H2.d r1 = r8.f30791f
            boolean r2 = r1.q(r9)
            H2.d r3 = r8.f30793g
            boolean r3 = r3.q(r9)
            r2 = r2 | r3
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L65
            if (r0 == r3) goto L5e
            r9 = 2
            if (r0 == r9) goto L1e
            r9 = 3
            if (r0 == r9) goto L5e
            goto L63
        L1e:
            float[] r9 = r1.f6034d
            int r9 = r9.length
            r0 = r4
        L22:
            if (r0 >= r9) goto L63
            int r5 = r1.f6041k
            int r6 = r3 << r0
            r5 = r5 & r6
            if (r5 == 0) goto L5b
            float[] r5 = r1.f6036f
            r5 = r5[r0]
            float[] r6 = r1.f6034d
            r6 = r6[r0]
            float r5 = r5 - r6
            float[] r6 = r1.f6037g
            r6 = r6[r0]
            float[] r7 = r1.f6035e
            r7 = r7[r0]
            float r6 = r6 - r7
            float r5 = r5 * r5
            float r6 = r6 * r6
            float r6 = r6 + r5
            int r5 = r1.f6032b
            int r5 = r5 * r5
            float r5 = (float) r5
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 <= 0) goto L5b
            androidx.drawerlayout.widget.DrawerLayout$i r9 = r8.f30795h
            androidx.drawerlayout.widget.DrawerLayout$i$a r0 = r9.f30813c
            androidx.drawerlayout.widget.DrawerLayout r9 = r9.f30814d
            r9.removeCallbacks(r0)
            androidx.drawerlayout.widget.DrawerLayout$i r9 = r8.f30796j
            androidx.drawerlayout.widget.DrawerLayout$i$a r0 = r9.f30813c
            androidx.drawerlayout.widget.DrawerLayout r9 = r9.f30814d
            r9.removeCallbacks(r0)
            goto L63
        L5b:
            int r0 = r0 + 1
            goto L22
        L5e:
            r8.d(r3)
            r8.f30776Q = r4
        L63:
            r9 = r4
            goto L8b
        L65:
            float r0 = r9.getX()
            float r9 = r9.getY()
            r8.f30779V = r0
            r8.f30780W = r9
            float r5 = r8.f30787d
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto L88
            int r0 = (int) r0
            int r9 = (int) r9
            android.view.View r9 = r1.h(r0, r9)
            if (r9 == 0) goto L88
            boolean r9 = k(r9)
            if (r9 == 0) goto L88
            r9 = r3
            goto L89
        L88:
            r9 = r4
        L89:
            r8.f30776Q = r4
        L8b:
            if (r2 != 0) goto Lae
            if (r9 != 0) goto Lae
            int r9 = r8.getChildCount()
            r0 = r4
        L94:
            if (r0 >= r9) goto La8
            android.view.View r1 = r8.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r1 = (androidx.drawerlayout.widget.DrawerLayout.f) r1
            boolean r1 = r1.f30804c
            if (r1 == 0) goto La5
            goto Lae
        La5:
            int r0 = r0 + 1
            goto L94
        La8:
            boolean r8 = r8.f30776Q
            if (r8 == 0) goto Lad
            goto Lae
        Lad:
            return r4
        Lae:
            return r3
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int r2, android.view.KeyEvent r3) {
            r1 = this;
            r0 = 4
            if (r2 != r0) goto Le
            android.view.View r0 = r1.g()
            if (r0 == 0) goto Le
            r3.startTracking()
            r1 = 1
            return r1
        Le:
            boolean r1 = super.onKeyDown(r2, r3)
            return r1
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int r2, android.view.KeyEvent r3) {
            r1 = this;
            r0 = 4
            if (r2 != r0) goto L18
            android.view.View r2 = r1.g()
            r3 = 0
            if (r2 == 0) goto L13
            int r0 = r1.h(r2)
            if (r0 != 0) goto L13
            r1.d(r3)
        L13:
            if (r2 == 0) goto L17
            r1 = 1
            return r1
        L17:
            return r3
        L18:
            boolean r1 = super.onKeyUp(r2, r3)
            return r1
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r17, int r18, int r19, int r20, int r21) {
            r16 = this;
            r0 = r16
            r1 = 1
            r0.l = r1
            int r2 = r20 - r18
            int r3 = r0.getChildCount()
            r4 = 0
            r5 = r4
        Ld:
            if (r5 >= r3) goto Lcc
            android.view.View r6 = r0.getChildAt(r5)
            int r7 = r6.getVisibility()
            r8 = 8
            if (r7 != r8) goto L1d
            goto Lc7
        L1d:
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r7 = (androidx.drawerlayout.widget.DrawerLayout.f) r7
            boolean r8 = k(r6)
            if (r8 == 0) goto L3e
            int r8 = r7.leftMargin
            int r9 = r7.topMargin
            int r10 = r6.getMeasuredWidth()
            int r10 = r10 + r8
            int r7 = r7.topMargin
            int r11 = r6.getMeasuredHeight()
            int r11 = r11 + r7
            r6.layout(r8, r9, r10, r11)
            goto Lc7
        L3e:
            int r8 = r6.getMeasuredWidth()
            int r9 = r6.getMeasuredHeight()
            r10 = 3
            boolean r10 = r0.b(r6, r10)
            if (r10 == 0) goto L59
            int r10 = -r8
            float r11 = (float) r8
            float r12 = r7.f30803b
            float r12 = r12 * r11
            int r12 = (int) r12
            int r10 = r10 + r12
            int r12 = r8 + r10
            float r12 = (float) r12
            float r12 = r12 / r11
            goto L65
        L59:
            float r10 = (float) r8
            float r11 = r7.f30803b
            float r11 = r11 * r10
            int r11 = (int) r11
            int r11 = r2 - r11
            int r12 = r2 - r11
            float r12 = (float) r12
            float r12 = r12 / r10
            r10 = r11
        L65:
            float r11 = r7.f30803b
            int r11 = (r12 > r11 ? 1 : (r12 == r11 ? 0 : -1))
            if (r11 == 0) goto L6d
            r11 = r1
            goto L6e
        L6d:
            r11 = r4
        L6e:
            int r13 = r7.f30802a
            r13 = r13 & 112(0x70, float:1.57E-43)
            r14 = 16
            if (r13 == r14) goto L95
            r14 = 80
            if (r13 == r14) goto L82
            int r13 = r7.topMargin
            int r8 = r8 + r10
            int r9 = r9 + r13
            r6.layout(r10, r13, r8, r9)
            goto Laf
        L82:
            int r9 = r21 - r19
            int r13 = r7.bottomMargin
            int r13 = r9 - r13
            int r14 = r6.getMeasuredHeight()
            int r13 = r13 - r14
            int r8 = r8 + r10
            int r14 = r7.bottomMargin
            int r9 = r9 - r14
            r6.layout(r10, r13, r8, r9)
            goto Laf
        L95:
            int r13 = r21 - r19
            int r14 = r13 - r9
            int r14 = r14 / 2
            int r15 = r7.topMargin
            if (r14 >= r15) goto La1
            r14 = r15
            goto Laa
        La1:
            int r15 = r14 + r9
            int r1 = r7.bottomMargin
            int r13 = r13 - r1
            if (r15 <= r13) goto Laa
            int r14 = r13 - r9
        Laa:
            int r8 = r8 + r10
            int r9 = r9 + r14
            r6.layout(r10, r14, r8, r9)
        Laf:
            if (r11 == 0) goto Lb4
            r0.q(r6, r12)
        Lb4:
            float r1 = r7.f30803b
            r7 = 0
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 <= 0) goto Lbd
            r1 = r4
            goto Lbe
        Lbd:
            r1 = 4
        Lbe:
            int r7 = r6.getVisibility()
            if (r7 == r1) goto Lc7
            r6.setVisibility(r1)
        Lc7:
            int r5 = r5 + 1
            r1 = 1
            goto Ld
        Lcc:
            android.view.WindowInsets r1 = r0.getRootWindowInsets()
            if (r1 == 0) goto Lf5
            r2 = 0
            x2.V r1 = p468x2.V.h(r2, r1)
            x2.V$k r1 = r1.f82818a
            n2.b r1 = r1.k()
            H2.d r2 = r0.f30791f
            int r3 = r2.f6045p
            int r5 = r1.f65670a
            int r3 = java.lang.Math.max(r3, r5)
            r2.f6044o = r3
            H2.d r2 = r0.f30793g
            int r3 = r2.f6045p
            int r1 = r1.f65672c
            int r1 = java.lang.Math.max(r3, r1)
            r2.f6044o = r1
        Lf5:
            r0.l = r4
            r0.f30798x = r4
            return
    }

    @Override // android.view.View
    @android.annotation.SuppressLint({"WrongConstant"})
    public final void onMeasure(int r19, int r20) {
            r18 = this;
            r0 = r18
            int r2 = android.view.View.MeasureSpec.getMode(r19)
            int r3 = android.view.View.MeasureSpec.getMode(r20)
            int r4 = android.view.View.MeasureSpec.getSize(r19)
            int r5 = android.view.View.MeasureSpec.getSize(r20)
            r6 = 1073741824(0x40000000, float:2.0)
            if (r2 != r6) goto L18
            if (r3 == r6) goto L26
        L18:
            boolean r7 = r0.isInEditMode()
            if (r7 == 0) goto L19b
            r7 = 300(0x12c, float:4.2E-43)
            if (r2 != 0) goto L23
            r4 = r7
        L23:
            if (r3 != 0) goto L26
            r5 = r7
        L26:
            r0.setMeasuredDimension(r4, r5)
            android.view.WindowInsets r2 = r0.f30784b0
            r3 = 0
            if (r2 == 0) goto L38
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            boolean r2 = r0.getFitsSystemWindows()
            if (r2 == 0) goto L38
            r2 = 1
            goto L39
        L38:
            r2 = r3
        L39:
            java.util.WeakHashMap<android.view.View, x2.Q> r7 = p468x2.E.f82782a
            int r7 = r0.getLayoutDirection()
            int r8 = r0.getChildCount()
            r9 = r3
            r10 = r9
            r11 = r10
        L46:
            if (r9 >= r8) goto L19a
            android.view.View r12 = r0.getChildAt(r9)
            int r13 = r12.getVisibility()
            r14 = 8
            if (r13 != r14) goto L58
            r17 = 1
            goto Lff
        L58:
            android.view.ViewGroup$LayoutParams r13 = r12.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r13 = (androidx.drawerlayout.widget.DrawerLayout.f) r13
            r14 = 3
            if (r2 == 0) goto Ldc
            int r15 = r13.f30802a
            int r15 = android.view.Gravity.getAbsoluteGravity(r15, r7)
            boolean r16 = r12.getFitsSystemWindows()
            r17 = 1
            r1 = 5
            if (r16 == 0) goto L9b
            android.view.WindowInsets r6 = r0.f30784b0
            if (r15 != r14) goto L85
            int r1 = r6.getSystemWindowInsetLeft()
            int r15 = r6.getSystemWindowInsetTop()
            int r14 = r6.getSystemWindowInsetBottom()
            android.view.WindowInsets r6 = r6.replaceSystemWindowInsets(r1, r15, r3, r14)
            goto L97
        L85:
            if (r15 != r1) goto L97
            int r1 = r6.getSystemWindowInsetTop()
            int r14 = r6.getSystemWindowInsetRight()
            int r15 = r6.getSystemWindowInsetBottom()
            android.view.WindowInsets r6 = r6.replaceSystemWindowInsets(r3, r1, r14, r15)
        L97:
            r12.dispatchApplyWindowInsets(r6)
            goto Lde
        L9b:
            android.view.WindowInsets r6 = r0.f30784b0
            r14 = 3
            if (r15 != r14) goto Lb1
            int r1 = r6.getSystemWindowInsetLeft()
            int r14 = r6.getSystemWindowInsetTop()
            int r15 = r6.getSystemWindowInsetBottom()
            android.view.WindowInsets r6 = r6.replaceSystemWindowInsets(r1, r14, r3, r15)
            goto Lc3
        Lb1:
            if (r15 != r1) goto Lc3
            int r1 = r6.getSystemWindowInsetTop()
            int r14 = r6.getSystemWindowInsetRight()
            int r15 = r6.getSystemWindowInsetBottom()
            android.view.WindowInsets r6 = r6.replaceSystemWindowInsets(r3, r1, r14, r15)
        Lc3:
            int r1 = r6.getSystemWindowInsetLeft()
            r13.leftMargin = r1
            int r1 = r6.getSystemWindowInsetTop()
            r13.topMargin = r1
            int r1 = r6.getSystemWindowInsetRight()
            r13.rightMargin = r1
            int r1 = r6.getSystemWindowInsetBottom()
            r13.bottomMargin = r1
            goto Lde
        Ldc:
            r17 = 1
        Lde:
            boolean r1 = k(r12)
            if (r1 == 0) goto L105
            int r1 = r13.leftMargin
            int r1 = r4 - r1
            int r6 = r13.rightMargin
            int r1 = r1 - r6
            r6 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r6)
            int r14 = r13.topMargin
            int r14 = r5 - r14
            int r13 = r13.bottomMargin
            int r14 = r14 - r13
            int r13 = android.view.View.MeasureSpec.makeMeasureSpec(r14, r6)
            r12.measure(r1, r13)
        Lff:
            r15 = r19
            r13 = r20
            goto L174
        L105:
            r6 = 1073741824(0x40000000, float:2.0)
            boolean r1 = m(r12)
            if (r1 == 0) goto L179
            float r1 = x2.E.d.d(r12)
            float r14 = r0.f30781a
            int r1 = (r1 > r14 ? 1 : (r1 == r14 ? 0 : -1))
            if (r1 == 0) goto L11a
            x2.E.d.k(r12, r14)
        L11a:
            int r1 = r0.i(r12)
            r1 = r1 & 7
            r14 = 3
            if (r1 != r14) goto L126
            r14 = r17
            goto L127
        L126:
            r14 = r3
        L127:
            if (r14 == 0) goto L12b
            if (r10 != 0) goto L130
        L12b:
            if (r14 != 0) goto L14d
            if (r11 != 0) goto L130
            goto L14d
        L130:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Child drawer has absolute gravity "
            r2.<init>(r3)
            java.lang.String r1 = j(r1)
            r2.append(r1)
            java.lang.String r1 = " but this DrawerLayout already has a drawer view along that edge"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L14d:
            if (r14 == 0) goto L152
            r10 = r17
            goto L154
        L152:
            r11 = r17
        L154:
            int r1 = r13.leftMargin
            int r14 = r0.f30783b
            int r14 = r14 + r1
            int r1 = r13.rightMargin
            int r14 = r14 + r1
            int r1 = r13.width
            r15 = r19
            int r1 = android.view.ViewGroup.getChildMeasureSpec(r15, r14, r1)
            int r14 = r13.topMargin
            int r3 = r13.bottomMargin
            int r14 = r14 + r3
            int r3 = r13.height
            r13 = r20
            int r3 = android.view.ViewGroup.getChildMeasureSpec(r13, r14, r3)
            r12.measure(r1, r3)
        L174:
            int r9 = r9 + 1
            r3 = 0
            goto L46
        L179:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Child "
            r1.<init>(r2)
            r1.append(r12)
            java.lang.String r2 = " at index "
            r1.append(r2)
            r1.append(r9)
            java.lang.String r2 = " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L19a:
            return
        L19b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "DrawerLayout must be measured with MeasureSpec.EXACTLY."
            r0.<init>(r1)
            throw r0
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(android.os.Parcelable r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.drawerlayout.widget.DrawerLayout.g
            if (r0 != 0) goto L8
            super.onRestoreInstanceState(r4)
            return
        L8:
            androidx.drawerlayout.widget.DrawerLayout$g r4 = (androidx.drawerlayout.widget.DrawerLayout.g) r4
            android.os.Parcelable r0 = r4.f4542a
            super.onRestoreInstanceState(r0)
            int r0 = r4.f30806c
            if (r0 == 0) goto L1c
            android.view.View r0 = r3.e(r0)
            if (r0 == 0) goto L1c
            r3.o(r0)
        L1c:
            int r0 = r4.f30807d
            r1 = 3
            if (r0 == r1) goto L24
            r3.p(r0, r1)
        L24:
            int r0 = r4.f30808e
            if (r0 == r1) goto L2c
            r2 = 5
            r3.p(r0, r2)
        L2c:
            int r0 = r4.f30809f
            if (r0 == r1) goto L36
            r2 = 8388611(0x800003, float:1.1754948E-38)
            r3.p(r0, r2)
        L36:
            int r4 = r4.f30810g
            if (r4 == r1) goto L40
            r0 = 8388613(0x800005, float:1.175495E-38)
            r3.p(r4, r0)
        L40:
            return
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int r1) {
            r0 = this;
            return
    }

    @Override // android.view.View
    public final android.os.Parcelable onSaveInstanceState() {
            r9 = this;
            android.os.Parcelable r0 = super.onSaveInstanceState()
            androidx.drawerlayout.widget.DrawerLayout$g r1 = new androidx.drawerlayout.widget.DrawerLayout$g
            r1.<init>(r0)
            r0 = 0
            r1.f30806c = r0
            int r2 = r9.getChildCount()
            r3 = r0
        L11:
            if (r3 >= r2) goto L36
            android.view.View r4 = r9.getChildAt(r3)
            android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r4 = (androidx.drawerlayout.widget.DrawerLayout.f) r4
            int r5 = r4.f30805d
            r6 = 1
            if (r5 != r6) goto L24
            r7 = r6
            goto L25
        L24:
            r7 = r0
        L25:
            r8 = 2
            if (r5 != r8) goto L29
            goto L2a
        L29:
            r6 = r0
        L2a:
            if (r7 != 0) goto L32
            if (r6 == 0) goto L2f
            goto L32
        L2f:
            int r3 = r3 + 1
            goto L11
        L32:
            int r0 = r4.f30802a
            r1.f30806c = r0
        L36:
            int r0 = r9.f30799y
            r1.f30807d = r0
            int r0 = r9.f30773H
            r1.f30808e = r0
            int r0 = r9.f30774L
            r1.f30809f = r0
            int r9 = r9.f30775M
            r1.f30810g = r9
            return r1
    }

    @Override // android.view.View
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
            r6 = this;
            H2.d r0 = r6.f30791f
            r0.j(r7)
            H2.d r1 = r6.f30793g
            r1.j(r7)
            int r1 = r7.getAction()
            r1 = r1 & 255(0xff, float:3.57E-43)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L59
            if (r1 == r3) goto L20
            r7 = 3
            if (r1 == r7) goto L1a
            return r3
        L1a:
            r6.d(r3)
            r6.f30776Q = r2
            return r3
        L20:
            float r1 = r7.getX()
            float r7 = r7.getY()
            int r4 = (int) r1
            int r5 = (int) r7
            android.view.View r4 = r0.h(r4, r5)
            if (r4 == 0) goto L54
            boolean r4 = k(r4)
            if (r4 == 0) goto L54
            float r4 = r6.f30779V
            float r1 = r1 - r4
            float r4 = r6.f30780W
            float r7 = r7 - r4
            int r0 = r0.f6032b
            float r1 = r1 * r1
            float r7 = r7 * r7
            float r7 = r7 + r1
            int r0 = r0 * r0
            float r0 = (float) r0
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 >= 0) goto L54
            android.view.View r7 = r6.f()
            if (r7 == 0) goto L54
            int r7 = r6.h(r7)
            r0 = 2
            if (r7 != r0) goto L55
        L54:
            r2 = r3
        L55:
            r6.d(r2)
            return r3
        L59:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f30779V = r0
            r6.f30780W = r7
            r6.f30776Q = r2
            return r3
    }

    public final void p(int r4, int r5) {
            r3 = this;
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            int r0 = r3.getLayoutDirection()
            int r0 = android.view.Gravity.getAbsoluteGravity(r5, r0)
            r1 = 3
            if (r5 == r1) goto L24
            r2 = 5
            if (r5 == r2) goto L21
            r2 = 8388611(0x800003, float:1.1754948E-38)
            if (r5 == r2) goto L1e
            r2 = 8388613(0x800005, float:1.175495E-38)
            if (r5 == r2) goto L1b
            goto L26
        L1b:
            r3.f30775M = r4
            goto L26
        L1e:
            r3.f30774L = r4
            goto L26
        L21:
            r3.f30773H = r4
            goto L26
        L24:
            r3.f30799y = r4
        L26:
            if (r4 == 0) goto L32
            if (r0 != r1) goto L2d
            H2.d r5 = r3.f30791f
            goto L2f
        L2d:
            H2.d r5 = r3.f30793g
        L2f:
            r5.a()
        L32:
            r5 = 1
            if (r4 == r5) goto L43
            r5 = 2
            if (r4 == r5) goto L39
            goto L4c
        L39:
            android.view.View r4 = r3.e(r0)
            if (r4 == 0) goto L4c
            r3.o(r4)
            return
        L43:
            android.view.View r4 = r3.e(r0)
            if (r4 == 0) goto L4c
            r3.c(r4, r5)
        L4c:
            return
    }

    public final void q(android.view.View r3, float r4) {
            r2 = this;
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r0 = (androidx.drawerlayout.widget.DrawerLayout.f) r0
            float r1 = r0.f30803b
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 != 0) goto Ld
            goto L29
        Ld:
            r0.f30803b = r4
            java.util.ArrayList r0 = r2.f30778U
            if (r0 == 0) goto L29
            int r0 = r0.size()
            int r0 = r0 + (-1)
        L19:
            if (r0 < 0) goto L29
            java.util.ArrayList r1 = r2.f30778U
            java.lang.Object r1 = r1.get(r0)
            androidx.drawerlayout.widget.DrawerLayout$e r1 = (androidx.drawerlayout.widget.DrawerLayout.e) r1
            r1.c(r3, r4)
            int r0 = r0 + (-1)
            goto L19
        L29:
            return
    }

    public final void r(android.view.View r4) {
            r3 = this;
            y2.j$a r0 = y2.j.a.f84809n
            int r1 = r0.a()
            p468x2.E.i(r4, r1)
            r1 = 0
            p468x2.E.f(r4, r1)
            boolean r1 = l(r4)
            if (r1 == 0) goto L1f
            int r1 = r3.h(r4)
            r2 = 2
            if (r1 == r2) goto L1f
            androidx.drawerlayout.widget.DrawerLayout$a r3 = r3.f30794g0
            p468x2.E.j(r4, r0, r3)
        L1f:
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean r1) {
            r0 = this;
            super.requestDisallowInterceptTouchEvent(r1)
            if (r1 == 0) goto L9
            r1 = 1
            r0.d(r1)
        L9:
            return
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
            r1 = this;
            boolean r0 = r1.l
            if (r0 != 0) goto L7
            super.requestLayout()
        L7:
            return
    }

    public final void s(android.view.View r6, boolean r7) {
            r5 = this;
            r0 = 1
            int r1 = r5.getChildCount()
            r2 = 0
        L6:
            if (r2 >= r1) goto L26
            android.view.View r3 = r5.getChildAt(r2)
            if (r7 != 0) goto L14
            boolean r4 = m(r3)
            if (r4 == 0) goto L18
        L14:
            if (r7 == 0) goto L1e
            if (r3 != r6) goto L1e
        L18:
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            r3.setImportantForAccessibility(r0)
            goto L24
        L1e:
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            r4 = 4
            r3.setImportantForAccessibility(r4)
        L24:
            int r2 = r2 + r0
            goto L6
        L26:
            return
    }

    public void setDrawerElevation(float r4) {
            r3 = this;
            r3.f30781a = r4
            r4 = 0
        L3:
            int r0 = r3.getChildCount()
            if (r4 >= r0) goto L1d
            android.view.View r0 = r3.getChildAt(r4)
            boolean r1 = m(r0)
            if (r1 == 0) goto L1a
            float r1 = r3.f30781a
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            x2.E.d.k(r0, r1)
        L1a:
            int r4 = r4 + 1
            goto L3
        L1d:
            return
    }

    @java.lang.Deprecated
    public void setDrawerListener(androidx.drawerlayout.widget.DrawerLayout.e r3) {
            r2 = this;
            androidx.drawerlayout.widget.DrawerLayout$e r0 = r2.f30777T
            if (r0 == 0) goto Lc
            java.util.ArrayList r1 = r2.f30778U
            if (r1 != 0) goto L9
            goto Lc
        L9:
            r1.remove(r0)
        Lc:
            if (r3 == 0) goto L11
            r2.a(r3)
        L11:
            r2.f30777T = r3
            return
    }

    public void setDrawerLockMode(int r2) {
            r1 = this;
            r0 = 3
            r1.p(r2, r0)
            r0 = 5
            r1.p(r2, r0)
            return
    }

    public void setScrimColor(int r1) {
            r0 = this;
            r0.f30785c = r1
            r0.invalidate()
            return
    }

    public void setStatusBarBackground(int r2) {
            r1 = this;
            if (r2 == 0) goto Lb
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = r0.getDrawable(r2)
            goto Lc
        Lb:
            r2 = 0
        Lc:
            r1.f30782a0 = r2
            r1.invalidate()
            return
    }

    public void setStatusBarBackground(android.graphics.drawable.Drawable r1) {
            r0 = this;
            r0.f30782a0 = r1
            r0.invalidate()
            return
    }

    public void setStatusBarBackgroundColor(int r2) {
            r1 = this;
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
            r0.<init>(r2)
            r1.f30782a0 = r0
            r1.invalidate()
            return
    }

    public final void t(android.view.View r6, int r7) {
            r5 = this;
            H2.d r0 = r5.f30791f
            int r0 = r0.f6031a
            H2.d r1 = r5.f30793g
            int r1 = r1.f6031a
            r2 = 0
            r3 = 1
            if (r0 == r3) goto L17
            if (r1 != r3) goto Lf
            goto L17
        Lf:
            r4 = 2
            if (r0 == r4) goto L18
            if (r1 != r4) goto L15
            goto L18
        L15:
            r4 = r2
            goto L18
        L17:
            r4 = r3
        L18:
            if (r6 == 0) goto La2
            if (r7 != 0) goto La2
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r7 = (androidx.drawerlayout.widget.DrawerLayout.f) r7
            float r7 = r7.f30803b
            r0 = 0
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            r1 = 32
            if (r0 != 0) goto L67
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r7 = (androidx.drawerlayout.widget.DrawerLayout.f) r7
            int r0 = r7.f30805d
            r0 = r0 & r3
            if (r0 != r3) goto La2
            r7.f30805d = r2
            java.util.ArrayList r7 = r5.f30778U
            if (r7 == 0) goto L51
            int r7 = r7.size()
            int r7 = r7 - r3
        L41:
            if (r7 < 0) goto L51
            java.util.ArrayList r0 = r5.f30778U
            java.lang.Object r0 = r0.get(r7)
            androidx.drawerlayout.widget.DrawerLayout$e r0 = (androidx.drawerlayout.widget.DrawerLayout.e) r0
            r0.b(r6)
            int r7 = r7 + (-1)
            goto L41
        L51:
            r5.s(r6, r2)
            r5.r(r6)
            boolean r6 = r5.hasWindowFocus()
            if (r6 == 0) goto La2
            android.view.View r6 = r5.getRootView()
            if (r6 == 0) goto La2
            r6.sendAccessibilityEvent(r1)
            goto La2
        L67:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 != 0) goto La2
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            androidx.drawerlayout.widget.DrawerLayout$f r7 = (androidx.drawerlayout.widget.DrawerLayout.f) r7
            int r0 = r7.f30805d
            r0 = r0 & r3
            if (r0 != 0) goto La2
            r7.f30805d = r3
            java.util.ArrayList r7 = r5.f30778U
            if (r7 == 0) goto L93
            int r7 = r7.size()
            int r7 = r7 - r3
        L83:
            if (r7 < 0) goto L93
            java.util.ArrayList r0 = r5.f30778U
            java.lang.Object r0 = r0.get(r7)
            androidx.drawerlayout.widget.DrawerLayout$e r0 = (androidx.drawerlayout.widget.DrawerLayout.e) r0
            r0.a(r6)
            int r7 = r7 + (-1)
            goto L83
        L93:
            r5.s(r6, r3)
            r5.r(r6)
            boolean r6 = r5.hasWindowFocus()
            if (r6 == 0) goto La2
            r5.sendAccessibilityEvent(r1)
        La2:
            int r6 = r5.f30797k
            if (r4 == r6) goto Lc1
            r5.f30797k = r4
            java.util.ArrayList r6 = r5.f30778U
            if (r6 == 0) goto Lc1
            int r6 = r6.size()
            int r6 = r6 - r3
        Lb1:
            if (r6 < 0) goto Lc1
            java.util.ArrayList r7 = r5.f30778U
            java.lang.Object r7 = r7.get(r6)
            androidx.drawerlayout.widget.DrawerLayout$e r7 = (androidx.drawerlayout.widget.DrawerLayout.e) r7
            r7.getClass()
            int r6 = r6 + (-1)
            goto Lb1
        Lc1:
            return
    }
}
