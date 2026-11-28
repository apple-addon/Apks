package M9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final M9.p f12358a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.Set<java.lang.Integer> f12359b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String f12360c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f12361d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f12362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pj.c f12363f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pj.c f12364g = null;

    static {
            M9.p r0 = new M9.p
            r0.<init>()
            M9.p.f12358a = r0
            r0 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 2131364611(0x7f0a0b03, float:1.8349064E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 2131364613(0x7f0a0b05, float:1.8349068E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4 = 2131364614(0x7f0a0b06, float:1.834907E38)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Integer[] r0 = new java.lang.Integer[]{r0, r1, r2, r3, r4}
            java.util.Set r0 = p042bi.n.q0(r0)
            M9.p.f12359b = r0
            java.lang.Class<O4.Q> r0 = O4.Q.class
            java.lang.String r1 = r0.getName()
            java.lang.String r2 = ".ARG_KEY_DOCUMENT_TITLE"
            java.lang.String r1 = r1.concat(r2)
            M9.p.f12360c = r1
            java.lang.String r0 = r0.getName()
            java.lang.String r1 = ".ARG_KEY_BOTTOM_TAB"
            java.lang.String r0 = r0.concat(r1)
            M9.p.f12361d = r0
            r0 = -1
            r1 = 0
            r2 = 6
            Pj.c r3 = Pj.k.a(r0, r2, r1)
            M9.p.f12363f = r3
            Pj.c r0 = Pj.k.a(r0, r2, r1)
            M9.p.f12364g = r0
            return
    }

    public static final void a(android.content.Context r2, int r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 6
            r1 = 0
            d(r2, r3, r1, r0)
            return
    }

    public static final void b(android.content.Context r1, int r2, android.os.Bundle r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 4
            d(r1, r2, r3, r0)
            return
    }

    public static final void c(android.content.Context r12, int r13, android.os.Bundle r14, boolean r15) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r12, r0)
            boolean r0 = r12 instanceof android.app.Activity
            r1 = 0
            if (r0 == 0) goto Lb
            goto L17
        Lb:
            boolean r0 = r12 instanceof android.view.ContextThemeWrapper
            if (r0 == 0) goto L16
            android.view.ContextThemeWrapper r12 = (android.view.ContextThemeWrapper) r12
            android.content.Context r12 = r12.getBaseContext()
            goto L17
        L16:
            r12 = r1
        L17:
            boolean r0 = r12 instanceof com.apple.android.music.common.MainActivity
            if (r0 == 0) goto L4e
            android.app.Activity r12 = (android.app.Activity) r12
            O4.w r12 = com.apple.android.music.library3.librarypin.q.i(r12)
            R4.m r0 = r12.f14735b
            O4.H r0 = r0.g()
            O4.q r0 = r0.f(r13)
            if (r0 == 0) goto L2f
            r0 = 1
            goto L30
        L2f:
            r0 = 0
        L30:
            M9.p r2 = M9.p.f12358a
            r2.getClass()
            int r13 = m(r12, r13, r14)
            if (r0 != 0) goto L4a
            O4.L r2 = new O4.L
            r6 = 0
            r7 = 0
            r4 = 0
            r5 = -1
            r8 = r5
            r9 = r5
            r10 = r5
            r11 = r5
            r3 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            goto L4b
        L4a:
            r2 = r1
        L4b:
            r12.e(r13, r14, r2, r1)
        L4e:
            return
    }

    public static /* synthetic */ void d(android.content.Context r0, int r1, android.os.Bundle r2, int r3) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r3 = 1
            c(r0, r1, r2, r3)
            return
    }

    public static O4.C1812w e(android.content.Context r1, boolean r2) {
            androidx.navigation.fragment.NavHostFragment r0 = g(r1)
            if (r0 == 0) goto Le
            O4.J r0 = r0.d1()
            if (r0 != 0) goto Ld
            goto Le
        Ld:
            return r0
        Le:
            r0 = 0
            if (r2 == 0) goto L35
            boolean r2 = r1 instanceof androidx.fragment.app.ActivityC2871t
            if (r2 == 0) goto L1c
            android.app.Activity r1 = (android.app.Activity) r1
            O4.w r1 = com.apple.android.music.library3.librarypin.q.i(r1)
            return r1
        L1c:
            boolean r2 = r1 instanceof android.view.ContextThemeWrapper
            if (r2 == 0) goto L35
            android.view.ContextThemeWrapper r1 = (android.view.ContextThemeWrapper) r1
            android.content.Context r1 = r1.getBaseContext()
            boolean r2 = r1 instanceof androidx.fragment.app.ActivityC2871t
            if (r2 == 0) goto L2d
            androidx.fragment.app.t r1 = (androidx.fragment.app.ActivityC2871t) r1
            goto L2e
        L2d:
            r1 = r0
        L2e:
            if (r1 == 0) goto L35
            O4.w r1 = com.apple.android.music.library3.librarypin.q.i(r1)
            return r1
        L35:
            return r0
    }

    public static O4.C1812w f(android.view.View r3, boolean r4) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            android.content.Context r0 = r3.getContext()
            boolean r1 = r3.isAttachedToWindow()
            if (r1 == 0) goto L38
            O4.w r3 = O4.Q.a(r3)     // Catch: java.lang.IllegalStateException -> L30
            R4.m r1 = r3.f14735b     // Catch: java.lang.IllegalStateException -> L30
            O4.H r1 = r1.g()     // Catch: java.lang.IllegalStateException -> L30
            R4.q r1 = r1.f14644g     // Catch: java.lang.IllegalStateException -> L30
            int r1 = r1.f16926c     // Catch: java.lang.IllegalStateException -> L30
            r2 = 2131361954(0x7f0a00a2, float:1.8343675E38)
            if (r1 == r2) goto L23
            return r3
        L23:
            M9.p r3 = M9.p.f12358a     // Catch: java.lang.IllegalStateException -> L30
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.IllegalStateException -> L30
            r3.getClass()     // Catch: java.lang.IllegalStateException -> L30
            O4.w r3 = e(r0, r4)     // Catch: java.lang.IllegalStateException -> L30
            return r3
        L30:
            kotlin.jvm.internal.l.d(r0)
            O4.w r3 = e(r0, r4)
            return r3
        L38:
            kotlin.jvm.internal.l.d(r0)
            O4.w r3 = e(r0, r4)
            return r3
    }

    public static final androidx.navigation.fragment.NavHostFragment g(android.content.Context r3) {
            boolean r0 = r3 instanceof androidx.fragment.app.ActivityC2871t
            M9.p r1 = M9.p.f12358a
            if (r0 == 0) goto L10
            androidx.fragment.app.t r3 = (androidx.fragment.app.ActivityC2871t) r3
            r1.getClass()
            androidx.navigation.fragment.NavHostFragment r3 = h(r3)
            return r3
        L10:
            boolean r0 = r3 instanceof android.view.ContextThemeWrapper
            r2 = 0
            if (r0 == 0) goto L2d
            android.view.ContextThemeWrapper r3 = (android.view.ContextThemeWrapper) r3
            android.content.Context r3 = r3.getBaseContext()
            boolean r0 = r3 instanceof androidx.fragment.app.ActivityC2871t
            if (r0 == 0) goto L22
            androidx.fragment.app.t r3 = (androidx.fragment.app.ActivityC2871t) r3
            goto L23
        L22:
            r3 = r2
        L23:
            if (r3 == 0) goto L2d
            r1.getClass()
            androidx.navigation.fragment.NavHostFragment r3 = h(r3)
            return r3
        L2d:
            return r2
    }

    public static androidx.navigation.fragment.NavHostFragment h(androidx.fragment.app.ActivityC2871t r2) {
            androidx.fragment.app.o r2 = i(r2)
            r0 = 0
            if (r2 == 0) goto L10
            androidx.fragment.app.G r2 = r2.getChildFragmentManager()
            if (r2 == 0) goto L10
            androidx.fragment.app.o r2 = r2.f30903y
            goto L11
        L10:
            r2 = r0
        L11:
            if (r2 == 0) goto L21
            androidx.fragment.app.G r2 = r2.getChildFragmentManager()
            if (r2 == 0) goto L21
            r1 = 2131363892(0x7f0a0834, float:1.8347606E38)
            androidx.fragment.app.o r2 = r2.D(r1)
            goto L22
        L21:
            r2 = r0
        L22:
            boolean r1 = r2 instanceof androidx.navigation.fragment.NavHostFragment
            if (r1 == 0) goto L29
            androidx.navigation.fragment.NavHostFragment r2 = (androidx.navigation.fragment.NavHostFragment) r2
            return r2
        L29:
            return r0
    }

    public static androidx.fragment.app.ComponentCallbacksC2867o i(androidx.fragment.app.ActivityC2871t r1) {
            androidx.fragment.app.H r1 = r1.M()
            r0 = 2131363878(0x7f0a0826, float:1.8347577E38)
            androidx.fragment.app.o r1 = r1.D(r0)
            if (r1 == 0) goto L16
            androidx.fragment.app.G r1 = r1.getChildFragmentManager()
            if (r1 == 0) goto L16
            androidx.fragment.app.o r1 = r1.f30903y
            return r1
        L16:
            r1 = 0
            return r1
    }

    public static final androidx.fragment.app.ComponentCallbacksC2867o j(android.content.Context r0) {
            androidx.navigation.fragment.NavHostFragment r0 = g(r0)
            if (r0 == 0) goto Lf
            androidx.fragment.app.G r0 = r0.getChildFragmentManager()
            if (r0 == 0) goto Lf
            androidx.fragment.app.o r0 = r0.f30903y
            return r0
        Lf:
            r0 = 0
            return r0
    }

    public static final boolean k(android.content.Context r1) {
            androidx.navigation.fragment.NavHostFragment r1 = g(r1)
            if (r1 == 0) goto L1c
            androidx.fragment.app.o r1 = r1.getParentFragment()
        La:
            if (r1 == 0) goto L15
            boolean r0 = r1 instanceof com.apple.android.music.common.fragment.NavHostContainerFragment
            if (r0 != 0) goto L15
            androidx.fragment.app.o r1 = r1.getParentFragment()
            goto La
        L15:
            com.apple.android.music.common.fragment.NavHostContainerFragment r1 = (com.apple.android.music.common.fragment.NavHostContainerFragment) r1
            if (r1 == 0) goto L1c
            com.apple.android.music.common.z r1 = r1.f41508b
            goto L1d
        L1c:
            r1 = 0
        L1d:
            com.apple.android.music.common.z r0 = com.apple.android.music.common.EnumC3570z.LIBRARY
            if (r1 != r0) goto L23
            r1 = 1
            return r1
        L23:
            r1 = 0
            return r1
    }

    public static final void l() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.String r1 = "accessibility"
            java.lang.Object r0 = r0.getSystemService(r1)
            boolean r1 = r0 instanceof android.view.accessibility.AccessibilityManager
            if (r1 == 0) goto L13
            android.view.accessibility.AccessibilityManager r0 = (android.view.accessibility.AccessibilityManager) r0
            goto L14
        L13:
            r0 = 0
        L14:
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L1f
            boolean r0 = r0.isTouchExplorationEnabled()
            if (r0 != r2) goto L1f
            r1 = r2
        L1f:
            r0 = r1 ^ 1
            M9.p.f12362e = r0
            return
    }

    public static int m(O4.C1812w r4, int r5, android.os.Bundle r6) {
            if (r6 == 0) goto La6
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r6)
            r1 = 1
            if (r0 != r1) goto La6
            java.lang.String r0 = "playActivityFeatureName"
            r6.getString(r0)
            R4.m r0 = r4.f14735b
            O4.H r0 = r0.g()
            O4.G r0 = r0.y(r5)
            android.content.Context r4 = r4.f14734a
            android.content.res.Resources r1 = r4.getResources()
            java.lang.String r1 = r1.getResourceName(r5)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unable to find navigation node for nav id: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.util.Objects.requireNonNull(r0, r1)
            boolean r1 = r0 instanceof androidx.navigation.fragment.FragmentNavigator.a
            java.lang.String r2 = "No concrete class found: "
            if (r1 == 0) goto L54
            androidx.navigation.fragment.FragmentNavigator$a r0 = (androidx.navigation.fragment.FragmentNavigator.a) r0
            java.lang.String r4 = r0.u()
            java.lang.Class r5 = java.lang.Class.forName(r4)     // Catch: java.lang.ClassNotFoundException -> L4a
            r0 = 2131361895(0x7f0a0067, float:1.8343555E38)
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.a(r6, r5)     // Catch: java.lang.ClassNotFoundException -> L4a
            return r0
        L4a:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r2.concat(r4)
            r5.<init>(r4)
            throw r5
        L54:
            boolean r1 = r0 instanceof androidx.navigation.fragment.b.a
            if (r1 == 0) goto La6
            java.lang.Class<com.apple.android.music.collection.fragment.DialogHostFragment> r1 = com.apple.android.music.collection.fragment.DialogHostFragment.class
            java.lang.String r1 = r1.getName()
            androidx.navigation.fragment.b$a r0 = (androidx.navigation.fragment.b.a) r0
            java.lang.String r3 = r0.u()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L9b
            java.lang.CharSequence r0 = r0.f14635d
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r5)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Unable to find class name label for nav id: "
            r1.<init>(r3)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            java.util.Objects.requireNonNull(r0, r4)
            java.lang.String r4 = r0.toString()
            java.lang.Class r0 = java.lang.Class.forName(r4)     // Catch: java.lang.ClassNotFoundException -> L91
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.a(r6, r0)     // Catch: java.lang.ClassNotFoundException -> L91
            return r5
        L91:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = A.b.e(r2, r4)
            r5.<init>(r4)
            throw r5
        L9b:
            r0.u()
            java.lang.Throwable r4 = new java.lang.Throwable
            r4.<init>()
            r4.fillInStackTrace()
        La6:
            return r5
    }

    public static final void n(O4.C1812w r1, int r2, android.os.Bundle r3, O4.L r4, O4.S.a r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            M9.p r0 = M9.p.f12358a
            r0.getClass()
            int r2 = m(r1, r2, r3)
            r1.e(r2, r3, r4, r5)
            return
    }

    @p020ai.InterfaceC2824d
    public static final void o(android.view.View r1, int r2, android.os.Bundle r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            M9.p r0 = M9.p.f12358a
            r0.getClass()
            r0 = 1
            O4.w r0 = f(r1, r0)
            if (r0 == 0) goto L16
            r1 = 0
            n(r0, r2, r3, r1, r1)
            return
        L16:
            android.content.Context r2 = r1.getContext()
            r1.toString()
            java.util.Objects.toString(r2)
            java.lang.Throwable r1 = new java.lang.Throwable
            r1.<init>()
            r1.fillInStackTrace()
            return
    }

    public static /* synthetic */ void p(O4.C1812w r2, int r3, android.os.Bundle r4, O4.L r5, M9.n.a r6, int r7) {
            r0 = r7 & 2
            r1 = 0
            if (r0 == 0) goto L6
            r4 = r1
        L6:
            r0 = r7 & 4
            if (r0 == 0) goto Lb
            r5 = r1
        Lb:
            r7 = r7 & 8
            if (r7 == 0) goto L10
            r6 = r1
        L10:
            n(r2, r3, r4, r5, r6)
            return
    }
}
