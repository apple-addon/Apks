package p468x2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"PrivateConstructorForUtilityClass"})
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static java.util.WeakHashMap<android.view.View, p468x2.Q> f82782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f82783b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p468x2.A f82784c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x2.E.a f82785d = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements android.view.ViewTreeObserver.OnGlobalLayoutListener, android.view.View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.WeakHashMap<android.view.View, java.lang.Boolean> f82786a;

        public a() {
                r1 = this;
                r1.<init>()
                java.util.WeakHashMap r0 = new java.util.WeakHashMap
                r0.<init>()
                r1.f82786a = r0
                return
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
                r0 = this;
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(android.view.View r1) {
                r0 = this;
                android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
                r1.addOnGlobalLayoutListener(r0)
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(android.view.View r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f82787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Class<T> f82788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f82789c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f82790d;

        public b(int r1, java.lang.Class<T> r2, int r3, int r4) {
                r0 = this;
                r0.<init>()
                r0.f82787a = r1
                r0.f82788b = r2
                r0.f82790d = r3
                r0.f82789c = r4
                return
        }

        public abstract T a(android.view.View r1);

        public abstract void b(android.view.View r1, T r2);

        public final void c(android.view.View r5, T r6) {
                r4 = this;
                r0 = 0
                int r1 = r4.f82787a
                int r2 = r4.f82789c
                int r3 = android.os.Build.VERSION.SDK_INT
                if (r3 < r2) goto Ld
                r4.b(r5, r6)
                return
            Ld:
                int r3 = android.os.Build.VERSION.SDK_INT
                if (r3 < r2) goto L16
                java.lang.Object r2 = r4.a(r5)
                goto L24
            L16:
                java.lang.Object r2 = r5.getTag(r1)
                java.lang.Class<T> r3 = r4.f82788b
                boolean r3 = r3.isInstance(r2)
                if (r3 == 0) goto L23
                goto L24
            L23:
                r2 = r0
            L24:
                boolean r2 = r4.d(r2, r6)
                if (r2 == 0) goto L53
                java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
                android.view.View$AccessibilityDelegate r2 = x2.E.i.a(r5)
                if (r2 != 0) goto L33
                goto L41
            L33:
                boolean r0 = r2 instanceof p468x2.C6757a.C0881a
                if (r0 == 0) goto L3c
                x2.a$a r2 = (p468x2.C6757a.C0881a) r2
                x2.a r0 = r2.f82841a
                goto L41
            L3c:
                x2.a r0 = new x2.a
                r0.<init>(r2)
            L41:
                if (r0 != 0) goto L48
                x2.a r0 = new x2.a
                r0.<init>()
            L48:
                p468x2.E.k(r5, r0)
                r5.setTag(r1, r6)
                int r4 = r4.f82790d
                p468x2.E.f(r5, r4)
            L53:
                return
        }

        public abstract boolean d(T r1, T r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        public static android.view.WindowInsets a(android.view.View r0, android.view.WindowInsets r1) {
                android.view.WindowInsets r0 = r0.onApplyWindowInsets(r1)
                return r0
        }

        public static void b(android.view.View r0) {
                r0.requestApplyInsets()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.view.View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ android.view.View f82791a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p468x2.InterfaceC6773q f82792b;

            public a(android.view.View r1, p468x2.InterfaceC6773q r2) {
                    r0 = this;
                    r0.f82791a = r1
                    r0.f82792b = r2
                    r0.<init>()
                    return
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public android.view.WindowInsets onApplyWindowInsets(android.view.View r1, android.view.WindowInsets r2) {
                    r0 = this;
                    x2.V r2 = p468x2.V.h(r1, r2)
                    x2.q r0 = r0.f82792b
                    x2.V r0 = r0.f(r1, r2)
                    android.view.WindowInsets r0 = r0.g()
                    return r0
            }
        }

        public static p468x2.V a(android.view.View r1, p468x2.V r2, android.graphics.Rect r3) {
                android.view.WindowInsets r0 = r2.g()
                if (r0 == 0) goto Lf
                android.view.WindowInsets r2 = r1.computeSystemWindowInsets(r0, r3)
                x2.V r1 = p468x2.V.h(r1, r2)
                return r1
            Lf:
                r3.setEmpty()
                return r2
        }

        public static android.content.res.ColorStateList b(android.view.View r0) {
                android.content.res.ColorStateList r0 = r0.getBackgroundTintList()
                return r0
        }

        public static android.graphics.PorterDuff.Mode c(android.view.View r0) {
                android.graphics.PorterDuff$Mode r0 = r0.getBackgroundTintMode()
                return r0
        }

        public static float d(android.view.View r0) {
                float r0 = r0.getElevation()
                return r0
        }

        public static java.lang.String e(android.view.View r0) {
                java.lang.String r0 = r0.getTransitionName()
                return r0
        }

        public static float f(android.view.View r0) {
                float r0 = r0.getTranslationZ()
                return r0
        }

        public static float g(android.view.View r0) {
                float r0 = r0.getZ()
                return r0
        }

        public static boolean h(android.view.View r0) {
                boolean r0 = r0.isNestedScrollingEnabled()
                return r0
        }

        public static void i(android.view.View r0, android.content.res.ColorStateList r1) {
                r0.setBackgroundTintList(r1)
                return
        }

        public static void j(android.view.View r0, android.graphics.PorterDuff.Mode r1) {
                r0.setBackgroundTintMode(r1)
                return
        }

        public static void k(android.view.View r0, float r1) {
                r0.setElevation(r1)
                return
        }

        public static void l(android.view.View r0, boolean r1) {
                r0.setNestedScrollingEnabled(r1)
                return
        }

        public static void m(android.view.View r1, p468x2.InterfaceC6773q r2) {
                if (r2 == 0) goto L8
                x2.E$d$a r0 = new x2.E$d$a
                r0.<init>(r1, r2)
                goto L9
            L8:
                r0 = 0
            L9:
                r2 = 2131364514(0x7f0a0aa2, float:1.8348867E38)
                java.lang.Object r2 = r1.getTag(r2)
                if (r2 == 0) goto L13
                return
            L13:
                if (r0 == 0) goto L19
                r1.setOnApplyWindowInsetsListener(r0)
                return
            L19:
                r2 = 2131364524(0x7f0a0aac, float:1.8348887E38)
                java.lang.Object r2 = r1.getTag(r2)
                android.view.View$OnApplyWindowInsetsListener r2 = (android.view.View.OnApplyWindowInsetsListener) r2
                r1.setOnApplyWindowInsetsListener(r2)
                return
        }

        public static void n(android.view.View r0, java.lang.String r1) {
                r0.setTransitionName(r1)
                return
        }

        public static void o(android.view.View r0, float r1) {
                r0.setTranslationZ(r1)
                return
        }

        public static void p(android.view.View r0) {
                r0.stopNestedScroll()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e {
        public static p468x2.V a(android.view.View r2) {
                android.view.WindowInsets r0 = r2.getRootWindowInsets()
                r1 = 0
                if (r0 != 0) goto L8
                return r1
            L8:
                x2.V r0 = p468x2.V.h(r1, r0)
                x2.V$k r1 = r0.f82818a
                r1.t(r0)
                android.view.View r2 = r2.getRootView()
                r1.d(r2)
                return r0
        }

        public static void b(android.view.View r0, int r1, int r2) {
                r0.setScrollIndicators(r1, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f {
        public static void a(android.view.View r0, android.view.PointerIcon r1) {
                r0.setPointerIcon(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g {
        public static int a(android.view.View r0) {
                int r0 = r0.getImportantForAutofill()
                return r0
        }

        public static void b(android.view.View r0, int r1) {
                r0.setImportantForAutofill(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h {
        public static java.lang.CharSequence a(android.view.View r0) {
                java.lang.CharSequence r0 = r0.getAccessibilityPaneTitle()
                return r0
        }

        public static boolean b(android.view.View r0) {
                boolean r0 = r0.isAccessibilityHeading()
                return r0
        }

        public static boolean c(android.view.View r0) {
                boolean r0 = r0.isScreenReaderFocusable()
                return r0
        }

        public static void d(android.view.View r0, boolean r1) {
                r0.setAccessibilityHeading(r1)
                return
        }

        public static void e(android.view.View r0, java.lang.CharSequence r1) {
                r0.setAccessibilityPaneTitle(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class i {
        public static android.view.View.AccessibilityDelegate a(android.view.View r0) {
                android.view.View$AccessibilityDelegate r0 = r0.getAccessibilityDelegate()
                return r0
        }

        public static void b(android.view.View r0, android.content.Context r1, int[] r2, android.util.AttributeSet r3, android.content.res.TypedArray r4, int r5, int r6) {
                r0.saveAttributeDataForStyleable(r1, r2, r3, r4, r5, r6)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class j {
        public static android.view.WindowInsets a(android.view.View r0, android.view.WindowInsets r1) {
                android.view.WindowInsets r0 = r0.dispatchApplyWindowInsets(r1)
                return r0
        }

        public static java.lang.CharSequence b(android.view.View r0) {
                java.lang.CharSequence r0 = r0.getStateDescription()
                return r0
        }

        public static p468x2.W c(android.view.View r1) {
                android.view.WindowInsetsController r1 = r1.getWindowInsetsController()
                if (r1 == 0) goto Lc
                x2.W r0 = new x2.W
                r0.<init>(r1)
                return r0
            Lc:
                r1 = 0
                return r1
        }

        public static void d(android.view.View r0, java.lang.CharSequence r1) {
                r0.setStateDescription(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k {
        public static java.lang.String[] a(android.view.View r0) {
                java.lang.String[] r0 = r0.getReceiveContentMimeTypes()
                return r0
        }

        public static p468x2.C6759c b(android.view.View r1, p468x2.C6759c r2) {
                x2.c$e r0 = r2.f82842a
                android.view.ContentInfo r0 = r0.b()
                java.util.Objects.requireNonNull(r0)
                android.view.ContentInfo r1 = r1.performReceiveContent(r0)
                if (r1 != 0) goto L11
                r1 = 0
                return r1
            L11:
                if (r1 != r0) goto L14
                return r2
            L14:
                x2.c r2 = new x2.c
                x2.c$d r0 = new x2.c$d
                r0.<init>(r1)
                r2.<init>(r0)
                return r2
        }
    }

    static {
            r0 = 32
            int[] r0 = new int[r0]
            r0 = {x0018: FILL_ARRAY_DATA , data: [2131361835, 2131361836, 2131361847, 2131361858, 2131361861, 2131361862, 2131361863, 2131361864, 2131361865, 2131361866, 2131361837, 2131361838, 2131361839, 2131361840, 2131361841, 2131361842, 2131361843, 2131361844, 2131361845, 2131361846, 2131361848, 2131361849, 2131361850, 2131361851, 2131361852, 2131361853, 2131361854, 2131361855, 2131361856, 2131361857, 2131361859, 2131361860} // fill-array
            p468x2.E.f82783b = r0
            x2.A r0 = new x2.A
            r0.<init>()
            p468x2.E.f82784c = r0
            x2.E$a r0 = new x2.E$a
            r0.<init>()
            p468x2.E.f82785d = r0
            return
    }

    public static void a(android.view.ViewGroup r1, android.view.View r2) {
            android.view.ViewGroupOverlay r0 = r1.getOverlay()
            r0.add(r2)
            android.view.ViewParent r2 = r2.getParent()
            android.view.View r2 = (android.view.View) r2
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 2131364702(0x7f0a0b5e, float:1.8349249E38)
            r2.setTag(r0, r1)
            return
    }

    @java.lang.Deprecated
    public static p468x2.Q b(android.view.View r2) {
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            if (r0 != 0) goto Lb
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            p468x2.E.f82782a = r0
        Lb:
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            java.lang.Object r0 = r0.get(r2)
            x2.Q r0 = (p468x2.Q) r0
            if (r0 != 0) goto L1f
            x2.Q r0 = new x2.Q
            r0.<init>(r2)
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            r1.put(r2, r0)
        L1f:
            return r0
    }

    public static p468x2.V c(android.view.View r2, p468x2.V r3) {
            android.view.WindowInsets r0 = r3.g()
            if (r0 == 0) goto L15
            android.view.WindowInsets r1 = x2.E.j.a(r2, r0)
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L15
            x2.V r2 = p468x2.V.h(r2, r1)
            return r2
        L15:
            return r3
    }

    public static java.util.ArrayList d(android.view.View r2) {
            r0 = 2131364510(0x7f0a0a9e, float:1.834886E38)
            java.lang.Object r1 = r2.getTag(r0)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            if (r1 != 0) goto L13
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.setTag(r0, r1)
        L13:
            return r1
    }

    public static java.lang.String[] e(p330q.C5732k r2) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto Lb
            java.lang.String[] r2 = x2.E.k.a(r2)
            return r2
        Lb:
            r0 = 2131364517(0x7f0a0aa5, float:1.8348873E38)
            java.lang.Object r2 = r2.getTag(r0)
            java.lang.String[] r2 = (java.lang.String[]) r2
            return r2
    }

    public static void f(android.view.View r5, int r6) {
            android.content.Context r0 = r5.getContext()
            java.lang.String r1 = "accessibility"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.view.accessibility.AccessibilityManager r0 = (android.view.accessibility.AccessibilityManager) r0
            boolean r1 = r0.isEnabled()
            if (r1 != 0) goto L13
            goto L6d
        L13:
            java.lang.CharSequence r1 = x2.E.h.a(r5)
            r2 = 1
            if (r1 == 0) goto L28
            boolean r1 = r5.isShown()
            if (r1 == 0) goto L28
            int r1 = r5.getWindowVisibility()
            if (r1 != 0) goto L28
            r1 = r2
            goto L29
        L28:
            r1 = 0
        L29:
            int r3 = r5.getAccessibilityLiveRegion()
            r4 = 32
            if (r3 != 0) goto L6e
            if (r1 == 0) goto L34
            goto L6e
        L34:
            if (r6 != r4) goto L58
            android.view.accessibility.AccessibilityEvent r1 = android.view.accessibility.AccessibilityEvent.obtain()
            r5.onInitializeAccessibilityEvent(r1)
            r1.setEventType(r4)
            r1.setContentChangeTypes(r6)
            r1.setSource(r5)
            r5.onPopulateAccessibilityEvent(r1)
            java.util.List r6 = r1.getText()
            java.lang.CharSequence r5 = x2.E.h.a(r5)
            r6.add(r5)
            r0.sendAccessibilityEvent(r1)
            return
        L58:
            android.view.ViewParent r0 = r5.getParent()
            if (r0 == 0) goto L6d
            android.view.ViewParent r0 = r5.getParent()
            r0.notifySubtreeAccessibilityStateChanged(r5, r5, r6)     // Catch: java.lang.AbstractMethodError -> L66
            return
        L66:
            android.view.ViewParent r5 = r5.getParent()
            r5.getClass()
        L6d:
            return
        L6e:
            android.view.accessibility.AccessibilityEvent r0 = android.view.accessibility.AccessibilityEvent.obtain()
            if (r1 == 0) goto L75
            goto L77
        L75:
            r4 = 2048(0x800, float:2.87E-42)
        L77:
            r0.setEventType(r4)
            r0.setContentChangeTypes(r6)
            if (r1 == 0) goto L93
            java.util.List r6 = r0.getText()
            java.lang.CharSequence r1 = x2.E.h.a(r5)
            r6.add(r1)
            int r6 = r5.getImportantForAccessibility()
            if (r6 != 0) goto L93
            r5.setImportantForAccessibility(r2)
        L93:
            r5.sendAccessibilityEventUnchecked(r0)
            return
    }

    public static p468x2.V g(android.view.View r2, p468x2.V r3) {
            android.view.WindowInsets r0 = r3.g()
            if (r0 == 0) goto L15
            android.view.WindowInsets r1 = x2.E.c.a(r2, r0)
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L15
            x2.V r2 = p468x2.V.h(r2, r1)
            return r2
        L15:
            return r3
    }

    public static p468x2.C6759c h(android.view.View r2, p468x2.C6759c r3) {
            java.lang.String r0 = "ViewCompat"
            r1 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            if (r0 == 0) goto L12
            java.util.Objects.toString(r3)
            r2.getClass()
            r2.getId()
        L12:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L1d
            x2.c r2 = x2.E.k.b(r2, r3)
            return r2
        L1d:
            r0 = 2131364516(0x7f0a0aa4, float:1.8348871E38)
            java.lang.Object r0 = r2.getTag(r0)
            x2.r r0 = (p468x2.r) r0
            x2.A r1 = p468x2.E.f82784c
            if (r0 == 0) goto L3e
            x2.c r3 = r0.a(r2, r3)
            if (r3 != 0) goto L32
            r2 = 0
            return r2
        L32:
            boolean r0 = r2 instanceof p468x2.InterfaceC6774s
            if (r0 == 0) goto L39
            r1 = r2
            x2.s r1 = (p468x2.InterfaceC6774s) r1
        L39:
            x2.c r2 = r1.a(r3)
            return r2
        L3e:
            boolean r0 = r2 instanceof p468x2.InterfaceC6774s
            if (r0 == 0) goto L45
            r1 = r2
            x2.s r1 = (p468x2.InterfaceC6774s) r1
        L45:
            x2.c r2 = r1.a(r3)
            return r2
    }

    public static void i(android.view.View r2, int r3) {
            java.util.ArrayList r2 = d(r2)
            r0 = 0
        L5:
            int r1 = r2.size()
            if (r0 >= r1) goto L1e
            java.lang.Object r1 = r2.get(r0)
            y2.j$a r1 = (y2.j.a) r1
            int r1 = r1.a()
            if (r1 != r3) goto L1b
            r2.remove(r0)
            return
        L1b:
            int r0 = r0 + 1
            goto L5
        L1e:
            return
    }

    public static void j(android.view.View r7, y2.j.a r8, p488y2.l r9) {
            r0 = 0
            if (r9 != 0) goto Le
            int r8 = r8.a()
            i(r7, r8)
            f(r7, r0)
            return
        Le:
            y2.j$a r1 = new y2.j$a
            int r3 = r8.f84815b
            java.lang.Class<? extends y2.l$a> r6 = r8.f84816c
            r2 = 0
            r4 = 0
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            android.view.View$AccessibilityDelegate r8 = x2.E.i.a(r7)
            if (r8 != 0) goto L22
            r8 = 0
            goto L31
        L22:
            boolean r9 = r8 instanceof p468x2.C6757a.C0881a
            if (r9 == 0) goto L2b
            x2.a$a r8 = (p468x2.C6757a.C0881a) r8
            x2.a r8 = r8.f82841a
            goto L31
        L2b:
            x2.a r9 = new x2.a
            r9.<init>(r8)
            r8 = r9
        L31:
            if (r8 != 0) goto L38
            x2.a r8 = new x2.a
            r8.<init>()
        L38:
            k(r7, r8)
            int r8 = r1.a()
            i(r7, r8)
            java.util.ArrayList r8 = d(r7)
            r8.add(r1)
            f(r7, r0)
            return
    }

    public static void k(android.view.View r1, p468x2.C6757a r2) {
            if (r2 != 0) goto Lf
            android.view.View$AccessibilityDelegate r0 = x2.E.i.a(r1)
            boolean r0 = r0 instanceof p468x2.C6757a.C0881a
            if (r0 == 0) goto Lf
            x2.a r2 = new x2.a
            r2.<init>()
        Lf:
            int r0 = r1.getImportantForAccessibility()
            if (r0 != 0) goto L19
            r0 = 1
            r1.setImportantForAccessibility(r0)
        L19:
            if (r2 != 0) goto L1d
            r2 = 0
            goto L1f
        L1d:
            x2.a$a r2 = r2.f82840b
        L1f:
            r1.setAccessibilityDelegate(r2)
            return
    }

    public static void l(android.view.View r5, java.lang.CharSequence r6) {
            x2.B r0 = new x2.B
            r1 = 2131364513(0x7f0a0aa1, float:1.8348865E38)
            java.lang.Class<java.lang.CharSequence> r2 = java.lang.CharSequence.class
            r3 = 8
            r4 = 28
            r0.<init>(r1, r2, r3, r4)
            r0.c(r5, r6)
            x2.E$a r0 = p468x2.E.f82785d
            if (r6 == 0) goto L3e
            java.util.WeakHashMap<android.view.View, java.lang.Boolean> r6 = r0.f82786a
            boolean r1 = r5.isShown()
            if (r1 == 0) goto L25
            int r1 = r5.getWindowVisibility()
            if (r1 != 0) goto L25
            r1 = 1
            goto L26
        L25:
            r1 = 0
        L26:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r6.put(r5, r1)
            r5.addOnAttachStateChangeListener(r0)
            boolean r6 = r5.isAttachedToWindow()
            if (r6 == 0) goto L3d
            android.view.ViewTreeObserver r5 = r5.getViewTreeObserver()
            r5.addOnGlobalLayoutListener(r0)
        L3d:
            return
        L3e:
            java.util.WeakHashMap<android.view.View, java.lang.Boolean> r6 = r0.f82786a
            r6.remove(r5)
            r5.removeOnAttachStateChangeListener(r0)
            android.view.ViewTreeObserver r5 = r5.getViewTreeObserver()
            r5.removeOnGlobalLayoutListener(r0)
            return
    }

    public static void m(android.view.View r1, x2.U.b r2) {
            if (r2 == 0) goto L8
            x2.U$c$a r0 = new x2.U$c$a
            r0.<init>(r2)
            goto L9
        L8:
            r0 = 0
        L9:
            r1.setWindowInsetsAnimationCallback(r0)
            return
    }
}
