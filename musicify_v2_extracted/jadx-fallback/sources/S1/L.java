package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"ViewConstructor"})
public final class L extends p312p1.AbstractC5643a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final S1.L.a f18996i0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f18997H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final S1.P f18998L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final android.view.WindowManager f18999M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final android.view.WindowManager.LayoutParams f19000Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public S1.S f19001T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public O1.n f19002U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final p506z0.C0 f19003V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final p506z0.C0 f19004W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public O1.k f19005a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final p506z0.M f19006b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final android.graphics.Rect f19007c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final M0.t f19008d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public S1.C f19009e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final p506z0.C0 f19010f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f19011g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final int[] f19012h0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p308oi.a<kotlin.Unit> f19013k;
    public S1.T l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public java.lang.String f19014x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final android.view.View f19015y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<S1.L, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final S1.L.a f19016a = null;

        static {
                S1.L$a r0 = new S1.L$a
                r1 = 1
                r0.<init>(r1)
                S1.L.a.f19016a = r0
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(S1.L r1) {
                r0 = this;
                S1.L r1 = (S1.L) r1
                boolean r0 = r1.isAttachedToWindow()
                if (r0 == 0) goto Lb
                r1.o()
            Lb:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ S1.L f19017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f19018b;

        public b(S1.L r1, int r2) {
                r0 = this;
                r0.f19017a = r1
                r0.f19018b = r2
                r1 = 2
                r0.<init>(r1)
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r1, java.lang.Integer r2) {
                r0 = this;
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                java.lang.Number r2 = (java.lang.Number) r2
                r2.intValue()
                int r2 = r0.f19018b
                r2 = r2 | 1
                int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
                S1.L r0 = r0.f19017a
                r0.a(r1, r2)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19019a = null;

        static {
                O1.n[] r0 = O1.n.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                O1.n r1 = O1.n.Ltr     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                O1.n r1 = O1.n.Rtl     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                S1.L.c.f19019a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.E f19020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ S1.L f19021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ O1.k f19022c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f19023d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f19024e;

        public d(kotlin.jvm.internal.E r1, S1.L r2, O1.k r3, long r4, long r6) {
                r0 = this;
                r0.f19020a = r1
                r0.f19021b = r2
                r0.f19022c = r3
                r0.f19023d = r4
                r0.f19024e = r6
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r8 = this;
                S1.L r0 = r8.f19021b
                S1.S r1 = r0.getPositionProvider()
                O1.n r5 = r0.getParentLayoutDirection()
                long r3 = r8.f19023d
                long r6 = r8.f19024e
                O1.k r2 = r8.f19022c
                long r0 = r1.a(r2, r3, r5, r6)
                kotlin.jvm.internal.E r8 = r8.f19020a
                r8.f62968a = r0
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    static {
            S1.L$a r0 = S1.L.a.f19016a
            S1.L.f18996i0 = r0
            return
    }

    public L() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public L(p308oi.a r6, S1.T r7, java.lang.String r8, android.view.View r9, O1.c r10, S1.S r11, java.util.UUID r12, boolean r13) {
            r5 = this;
            S1.P r0 = new S1.P
            r0.<init>()
            android.content.Context r1 = r9.getContext()
            r2 = 6
            r3 = 0
            r4 = 0
            r5.<init>(r1, r3, r2, r4)
            r5.f19013k = r6
            r5.l = r7
            r5.f19014x = r8
            r5.f19015y = r9
            r5.f18997H = r13
            r5.f18998L = r0
            android.content.Context r6 = r9.getContext()
            java.lang.String r7 = "window"
            java.lang.Object r6 = r6.getSystemService(r7)
            java.lang.String r7 = "null cannot be cast to non-null type android.view.WindowManager"
            kotlin.jvm.internal.l.e(r6, r7)
            android.view.WindowManager r6 = (android.view.WindowManager) r6
            r5.f18999M = r6
            android.view.WindowManager$LayoutParams r6 = new android.view.WindowManager$LayoutParams
            r6.<init>()
            r7 = 8388659(0x800033, float:1.1755015E-38)
            r6.gravity = r7
            S1.T r7 = r5.l
            boolean r8 = S1.C2116k.b(r9)
            boolean r13 = r7.f19031b
            int r7 = r7.f19030a
            if (r13 == 0) goto L49
            if (r8 == 0) goto L49
            r7 = r7 | 8192(0x2000, float:1.148E-41)
            goto L4f
        L49:
            if (r13 == 0) goto L4f
            if (r8 != 0) goto L4f
            r7 = r7 & (-8193(0xffffffffffffdfff, float:NaN))
        L4f:
            r6.flags = r7
            r7 = 1002(0x3ea, float:1.404E-42)
            r6.type = r7
            android.os.IBinder r7 = r9.getApplicationWindowToken()
            r6.token = r7
            r7 = -2
            r6.width = r7
            r6.height = r7
            r7 = -3
            r6.format = r7
            android.content.Context r7 = r9.getContext()
            android.content.res.Resources r7 = r7.getResources()
            r8 = 2132018187(0x7f14040b, float:1.9674674E38)
            java.lang.String r7 = r7.getString(r8)
            r6.setTitle(r7)
            r5.f19000Q = r6
            r5.f19001T = r11
            O1.n r6 = O1.n.Ltr
            r5.f19002U = r6
            z0.C0 r6 = C4.f.h(r3)
            r5.f19003V = r6
            z0.C0 r6 = C4.f.h(r3)
            r5.f19004W = r6
            S1.M r6 = new S1.M
            r6.<init>(r5)
            z0.M r6 = C4.f.f(r6)
            r5.f19006b0 = r6
            r6 = 8
            float r6 = (float) r6
            android.graphics.Rect r7 = new android.graphics.Rect
            r7.<init>()
            r5.f19007c0 = r7
            M0.t r7 = new M0.t
            S1.O r8 = new S1.O
            r11 = 0
            r8.<init>(r5, r11)
            r7.<init>(r8)
            r5.f19008d0 = r7
            r7 = 16908290(0x1020002, float:2.3877235E-38)
            r5.setId(r7)
            androidx.lifecycle.C r7 = Jc.a.b(r9)
            Jc.a.e(r5, r7)
            androidx.lifecycle.g0 r7 = D1.v.d(r9)
            D1.v.k(r5, r7)
            k5.e r7 = W.K.d(r9)
            W.K.h(r5, r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Popup:"
            r7.<init>(r8)
            r7.append(r12)
            java.lang.String r7 = r7.toString()
            r8 = 2131362450(0x7f0a0292, float:1.834468E38)
            r5.setTag(r8, r7)
            r5.setClipChildren(r4)
            float r6 = r10.A1(r6)
            r5.setElevation(r6)
            S1.K r6 = new S1.K
            r6.<init>()
            r5.setOutlineProvider(r6)
            H0.h r6 = S1.F.f18973a
            z0.C0 r6 = C4.f.h(r6)
            r5.f19010f0 = r6
            r6 = 2
            int[] r6 = new int[r6]
            r5.f19012h0 = r6
            return
    }

    private final p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> getContent() {
            r0 = this;
            z0.C0 r0 = r0.f19010f0
            java.lang.Object r0 = r0.getValue()
            oi.p r0 = (p308oi.p) r0
            return r0
    }

    public static /* synthetic */ void getParams$ui$annotations() {
            return
    }

    private final p252m1.A getParentLayoutCoordinates() {
            r0 = this;
            z0.C0 r0 = r0.f19004W
            java.lang.Object r0 = r0.getValue()
            m1.A r0 = (p252m1.A) r0
            return r0
    }

    private final O1.k getVisibleDisplayBounds() {
            r4 = this;
            S1.P r0 = r4.f18998L
            r0.getClass()
            android.view.View r0 = r4.f19015y
            android.graphics.Rect r4 = r4.f19007c0
            r0.getWindowVisibleDisplayFrame(r4)
            z0.T r0 = S1.C2116k.f19054a
            O1.k r0 = new O1.k
            int r1 = r4.left
            int r2 = r4.top
            int r3 = r4.right
            int r4 = r4.bottom
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static final /* synthetic */ p252m1.A j(S1.L r0) {
            m1.A r0 = r0.getParentLayoutCoordinates()
            return r0
    }

    private final void setContent(p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r1) {
            r0 = this;
            z0.C0 r0 = r0.f19010f0
            r0.setValue(r1)
            return
    }

    private final void setParentLayoutCoordinates(p252m1.A r1) {
            r0 = this;
            z0.C0 r0 = r0.f19004W
            r0.setValue(r1)
            return
    }

    @Override // p312p1.AbstractC5643a
    public final void a(p506z0.InterfaceC6988n r6, int r7) {
            r5 = this;
            r0 = -857613600(0xffffffffcce1dae0, float:-1.1841306E8)
            z0.q r6 = r6.i(r0)
            boolean r0 = r6.C(r5)
            r1 = 2
            if (r0 == 0) goto L10
            r0 = 4
            goto L11
        L10:
            r0 = r1
        L11:
            r0 = r0 | r7
            r2 = r0 & 3
            r3 = 0
            r4 = 1
            if (r2 == r1) goto L1a
            r1 = r4
            goto L1b
        L1a:
            r1 = r3
        L1b:
            r0 = r0 & r4
            boolean r0 = r6.s(r0, r1)
            if (r0 == 0) goto L2e
            oi.p r0 = r5.getContent()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r0.invoke(r6, r1)
            goto L31
        L2e:
            r6.I()
        L31:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L3e
            S1.L$b r0 = new S1.L$b
            r0.<init>(r5, r7)
            r6.f85921d = r0
        L3e:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(android.view.KeyEvent r4) {
            r3 = this;
            S1.T r0 = r3.l
            boolean r0 = r0.f19032c
            if (r0 != 0) goto Lb
            boolean r3 = super.dispatchKeyEvent(r4)
            return r3
        Lb:
            int r0 = r4.getKeyCode()
            r1 = 4
            if (r0 == r1) goto L1a
            int r0 = r4.getKeyCode()
            r1 = 111(0x6f, float:1.56E-43)
            if (r0 != r1) goto L50
        L1a:
            android.view.KeyEvent$DispatcherState r0 = r3.getKeyDispatcherState()
            if (r0 != 0) goto L25
            boolean r3 = super.dispatchKeyEvent(r4)
            return r3
        L25:
            int r1 = r4.getAction()
            r2 = 1
            if (r1 != 0) goto L36
            int r1 = r4.getRepeatCount()
            if (r1 != 0) goto L36
            r0.startTracking(r4, r3)
            return r2
        L36:
            int r1 = r4.getAction()
            if (r1 != r2) goto L50
            boolean r0 = r0.isTracking(r4)
            if (r0 == 0) goto L50
            boolean r0 = r4.isCanceled()
            if (r0 != 0) goto L50
            oi.a<kotlin.Unit> r3 = r3.f19013k
            if (r3 == 0) goto L4f
            r3.invoke()
        L4f:
            return r2
        L50:
            boolean r3 = super.dispatchKeyEvent(r4)
            return r3
    }

    @Override // p312p1.AbstractC5643a
    public final void g(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            super.g(r1, r2, r3, r4, r5)
            S1.T r1 = r0.l
            r1.getClass()
            r1 = 0
            android.view.View r1 = r0.getChildAt(r1)
            if (r1 != 0) goto L10
            return
        L10:
            android.view.WindowManager$LayoutParams r2 = r0.f19000Q
            int r3 = r1.getMeasuredWidth()
            r2.width = r3
            int r1 = r1.getMeasuredHeight()
            r2.height = r1
            S1.P r1 = r0.f18998L
            r1.getClass()
            android.view.WindowManager r1 = r0.f18999M
            r1.updateViewLayout(r0, r2)
            return
    }

    public final boolean getCanCalculatePosition() {
            r0 = this;
            z0.M r0 = r0.f19006b0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final android.view.WindowManager.LayoutParams getParams$ui() {
            r0 = this;
            android.view.WindowManager$LayoutParams r0 = r0.f19000Q
            return r0
    }

    public final O1.n getParentLayoutDirection() {
            r0 = this;
            O1.n r0 = r0.f19002U
            return r0
    }

    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final O1.l m7getPopupContentSizebOM6tXw() {
            r0 = this;
            z0.C0 r0 = r0.f19003V
            java.lang.Object r0 = r0.getValue()
            O1.l r0 = (O1.l) r0
            return r0
    }

    public final S1.S getPositionProvider() {
            r0 = this;
            S1.S r0 = r0.f19001T
            return r0
    }

    @Override // p312p1.AbstractC5643a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
            r0 = this;
            boolean r0 = r0.f19011g0
            return r0
    }

    public p312p1.AbstractC5643a getSubCompositionView() {
            r0 = this;
            return r0
    }

    public final java.lang.String getTestTag() {
            r0 = this;
            java.lang.String r0 = r0.f19014x
            return r0
    }

    public /* bridge */ /* synthetic */ android.view.View getViewRoot() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p312p1.AbstractC5643a
    public final void h(int r2, int r3) {
            r1 = this;
            S1.T r2 = r1.l
            r2.getClass()
            O1.k r2 = r1.getVisibleDisplayBounds()
            int r3 = r2.d()
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r0)
            int r2 = r2.b()
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            super.h(r3, r2)
            return
    }

    public final void k(p506z0.AbstractC7007x r1, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r2) {
            r0 = this;
            r0.setParentCompositionContext(r1)
            r0.setContent(r2)
            r1 = 1
            r0.f19011g0 = r1
            return
    }

    public final void l(p308oi.a<kotlin.Unit> r2, S1.T r3, java.lang.String r4, O1.n r5) {
            r1 = this;
            r1.f19013k = r2
            r1.f19014x = r4
            S1.T r2 = r1.l
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto Ld
            goto L37
        Ld:
            r3.getClass()
            android.view.WindowManager$LayoutParams r2 = r1.f19000Q
            r1.l = r3
            android.view.View r4 = r1.f19015y
            boolean r4 = S1.C2116k.b(r4)
            boolean r0 = r3.f19031b
            int r3 = r3.f19030a
            if (r0 == 0) goto L25
            if (r4 == 0) goto L25
            r3 = r3 | 8192(0x2000, float:1.148E-41)
            goto L2b
        L25:
            if (r0 == 0) goto L2b
            if (r4 != 0) goto L2b
            r3 = r3 & (-8193(0xffffffffffffdfff, float:NaN))
        L2b:
            r2.flags = r3
            S1.P r3 = r1.f18998L
            r3.getClass()
            android.view.WindowManager r3 = r1.f18999M
            r3.updateViewLayout(r1, r2)
        L37:
            int[] r2 = S1.L.c.f19019a
            int r3 = r5.ordinal()
            r2 = r2[r3]
            r3 = 1
            if (r2 == r3) goto L4c
            r4 = 2
            if (r2 != r4) goto L46
            goto L4d
        L46:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L4c:
            r3 = 0
        L4d:
            super.setLayoutDirection(r3)
            return
    }

    public final void m() {
            r10 = this;
            m1.A r0 = r10.getParentLayoutCoordinates()
            if (r0 == 0) goto L4e
            boolean r1 = r0.b()
            if (r1 == 0) goto Ld
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 != 0) goto L11
            goto L4e
        L11:
            long r1 = r0.a()
            r3 = 0
            long r3 = r0.y(r3)
            r0 = 32
            long r5 = r3 >> r0
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            int r5 = java.lang.Math.round(r5)
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r6
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            int r3 = java.lang.Math.round(r3)
            long r4 = (long) r5
            long r4 = r4 << r0
            long r8 = (long) r3
            long r6 = r6 & r8
            long r3 = r4 | r6
            O1.k r0 = C3.C0984b.b(r3, r1)
            O1.k r1 = r10.f19005a0
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L4e
            r10.f19005a0 = r0
            r10.o()
        L4e:
            return
    }

    public final void n(p252m1.A r1) {
            r0 = this;
            r0.setParentLayoutCoordinates(r1)
            r0.m()
            return
    }

    public final void o() {
            r13 = this;
            O1.k r3 = r13.f19005a0
            if (r3 != 0) goto L6
            goto L92
        L6:
            O1.l r0 = r13.m7getPopupContentSizebOM6tXw()
            if (r0 == 0) goto L92
            O1.k r1 = r13.getVisibleDisplayBounds()
            int r2 = r1.d()
            int r1 = r1.b()
            long r4 = (long) r2
            r8 = 32
            long r4 = r4 << r8
            long r1 = (long) r1
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r9
            long r4 = r4 | r1
            kotlin.jvm.internal.E r1 = new kotlin.jvm.internal.E
            r1.<init>()
            r6 = 0
            r1.f62968a = r6
            r2 = r0
            S1.L$d r0 = new S1.L$d
            long r6 = r2.f14406a
            r2 = r13
            r0.<init>(r1, r2, r3, r4, r6)
            M0.t r13 = r2.f19008d0
            S1.L$a r3 = S1.L.f18996i0
            r13.c(r2, r3, r0)
            r13 = 2
            int[] r13 = new int[r13]
            android.view.View r0 = r2.f19015y
            r0.getLocationOnScreen(r13)
            android.view.WindowManager$LayoutParams r0 = r2.f19000Q
            r3 = 0
            boolean r6 = r2.f18997H
            if (r6 == 0) goto L58
            long r6 = r1.f62968a
            long r11 = r6 >> r8
            int r13 = (int) r11
            r0.x = r13
            long r6 = r6 & r9
            int r13 = (int) r6
            r0.y = r13
            goto L6a
        L58:
            long r6 = r1.f62968a
            long r11 = r6 >> r8
            int r1 = (int) r11
            r11 = r13[r3]
            int r1 = r1 - r11
            r0.x = r1
            long r6 = r6 & r9
            int r1 = (int) r6
            r6 = 1
            r13 = r13[r6]
            int r1 = r1 - r13
            r0.y = r1
        L6a:
            S1.T r13 = r2.l
            boolean r13 = r13.f19034e
            S1.P r1 = r2.f18998L
            if (r13 == 0) goto L8a
            long r6 = r4 >> r8
            int r13 = (int) r6
            long r4 = r4 & r9
            int r4 = (int) r4
            r1.getClass()
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>(r3, r3, r13, r4)
            android.graphics.Rect[] r13 = new android.graphics.Rect[]{r5}
            java.util.ArrayList r13 = p042bi.o.v(r13)
            r2.setSystemGestureExclusionRects(r13)
        L8a:
            r1.getClass()
            android.view.WindowManager r13 = r2.f18999M
            r13.updateViewLayout(r2, r0)
        L92:
            return
    }

    @Override // p312p1.AbstractC5643a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r2 = this;
            super.onAttachedToWindow()
            M0.t r0 = r2.f19008d0
            r0.d()
            S1.T r0 = r2.l
            boolean r0 = r0.f19032c
            if (r0 == 0) goto L27
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 >= r1) goto L15
            goto L27
        L15:
            S1.C r0 = r2.f19009e0
            if (r0 != 0) goto L22
            oi.a<kotlin.Unit> r0 = r2.f19013k
            S1.C r1 = new S1.C
            r1.<init>(r0)
            r2.f19009e0 = r1
        L22:
            S1.C r0 = r2.f19009e0
            S1.D.a(r2, r0)
        L27:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r2 = this;
            super.onDetachedFromWindow()
            M0.t r0 = r2.f19008d0
            J4.o3 r1 = r0.f11931h
            if (r1 == 0) goto Lc
            r1.dispose()
        Lc:
            r0.a()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L1a
            S1.C r0 = r2.f19009e0
            S1.D.b(r2, r0)
        L1a:
            r0 = 0
            r2.f19009e0 = r0
            return
    }

    @Override // android.view.View
    public final boolean onTouchEvent(android.view.MotionEvent r5) {
            r4 = this;
            S1.T r0 = r4.l
            boolean r0 = r0.f19033d
            if (r0 != 0) goto Lb
            boolean r4 = super.onTouchEvent(r5)
            return r4
        Lb:
            r0 = 1
            if (r5 == 0) goto L47
            int r1 = r5.getAction()
            if (r1 != 0) goto L47
            float r1 = r5.getX()
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L3f
            float r1 = r5.getX()
            int r3 = r4.getWidth()
            float r3 = (float) r3
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L3f
            float r1 = r5.getY()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L3f
            float r1 = r5.getY()
            int r2 = r4.getHeight()
            float r2 = (float) r2
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L47
        L3f:
            oi.a<kotlin.Unit> r4 = r4.f19013k
            if (r4 == 0) goto L57
            r4.invoke()
            return r0
        L47:
            if (r5 == 0) goto L58
            int r1 = r5.getAction()
            r2 = 4
            if (r1 != r2) goto L58
            oi.a<kotlin.Unit> r4 = r4.f19013k
            if (r4 == 0) goto L57
            r4.invoke()
        L57:
            return r0
        L58:
            boolean r4 = super.onTouchEvent(r5)
            return r4
    }

    @Override // android.view.View
    public void setLayoutDirection(int r1) {
            r0 = this;
            return
    }

    public final void setParentLayoutDirection(O1.n r1) {
            r0 = this;
            r0.f19002U = r1
            return
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m8setPopupContentSizefhxjrPA(O1.l r1) {
            r0 = this;
            z0.C0 r0 = r0.f19003V
            r0.setValue(r1)
            return
    }

    public final void setPositionProvider(S1.S r1) {
            r0 = this;
            r0.f19001T = r1
            return
    }

    public final void setTestTag(java.lang.String r1) {
            r0 = this;
            r0.f19014x = r1
            return
    }
}
