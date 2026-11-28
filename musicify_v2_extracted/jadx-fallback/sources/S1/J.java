package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J extends p089e.m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p308oi.a<kotlin.Unit> f18989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public S1.H f18990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.view.View f18991f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final S1.G f18992g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f18993h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends android.view.ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(android.view.View r2, android.graphics.Outline r3) {
                r1 = this;
                int r1 = r2.getWidth()
                int r2 = r2.getHeight()
                r0 = 0
                r3.setRect(r0, r0, r1, r2)
                r1 = 0
                r3.setAlpha(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<p089e.t, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ S1.J f18994a;

        public b(S1.J r1) {
                r0 = this;
                r0.f18994a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(p089e.t r1) {
                r0 = this;
                e.t r1 = (p089e.t) r1
                S1.J r0 = r0.f18994a
                S1.H r1 = r0.f18990e
                boolean r1 = r1.f18983a
                if (r1 == 0) goto Lf
                oi.a<kotlin.Unit> r0 = r0.f18989d
                r0.invoke()
            Lf:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18995a = null;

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
                S1.J.c.f18995a = r0
                return
        }
    }

    public J(p308oi.a<kotlin.Unit> r5, S1.H r6, android.view.View r7, O1.n r8, O1.c r9, java.util.UUID r10) {
            r4 = this;
            android.view.ContextThemeWrapper r0 = new android.view.ContextThemeWrapper
            android.content.Context r1 = r7.getContext()
            boolean r2 = r6.f18987e
            if (r2 == 0) goto Le
            r2 = 2132083113(0x7f1501a9, float:1.980636E38)
            goto L11
        Le:
            r2 = 2132083161(0x7f1501d9, float:1.9806456E38)
        L11:
            r0.<init>(r1, r2)
            r1 = 0
            r4.<init>(r0, r1)
            r4.f18989d = r5
            r4.f18990e = r6
            r4.f18991f = r7
            r5 = 8
            float r5 = (float) r5
            android.view.Window r6 = r4.getWindow()
            if (r6 == 0) goto Ld0
            r0 = 1
            r6.requestFeature(r0)
            r0 = 17170445(0x106000d, float:2.461195E-38)
            r6.setBackgroundDrawableResource(r0)
            S1.H r0 = r4.f18990e
            boolean r0 = r0.f18987e
            p468x2.T.a(r6, r0)
            r0 = 17
            r6.setGravity(r0)
            S1.H r0 = r4.f18990e
            boolean r0 = r0.f18987e
            if (r0 != 0) goto L5d
            r0 = 65792(0x10100, float:9.2194E-41)
            r6.addFlags(r0)
            android.view.WindowManager$LayoutParams r0 = r6.getAttributes()
            S1.A r2 = S1.A.f18968a
            r2.a(r0)
            S1.B r2 = S1.B.f18969a
            r2.b(r0, r1)
            r2.c(r0, r1)
            r6.setAttributes(r0)
        L5d:
            S1.G r0 = new S1.G
            android.content.Context r2 = r4.getContext()
            r0.<init>(r2, r6)
            S1.H r2 = r4.f18990e
            java.lang.String r2 = r2.f18988f
            r4.setTitle(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Dialog:"
            r2.<init>(r3)
            r2.append(r10)
            java.lang.String r10 = r2.toString()
            r2 = 2131362450(0x7f0a0292, float:1.834468E38)
            r0.setTag(r2, r10)
            r0.setClipChildren(r1)
            float r5 = r9.A1(r5)
            r0.setElevation(r5)
            S1.J$a r5 = new S1.J$a
            r5.<init>()
            r0.setOutlineProvider(r5)
            r4.f18992g = r0
            android.view.View r5 = r6.getDecorView()
            boolean r6 = r5 instanceof android.view.ViewGroup
            if (r6 == 0) goto La0
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            goto La1
        La0:
            r5 = 0
        La1:
            if (r5 == 0) goto La6
            c(r5)
        La6:
            r4.setContentView(r0)
            androidx.lifecycle.C r5 = Jc.a.b(r7)
            Jc.a.e(r0, r5)
            androidx.lifecycle.g0 r5 = D1.v.d(r7)
            D1.v.k(r0, r5)
            k5.e r5 = W.K.d(r7)
            W.K.h(r0, r5)
            oi.a<kotlin.Unit> r5 = r4.f18989d
            S1.H r6 = r4.f18990e
            r4.d(r5, r6, r8)
            e.y r5 = r4.f57035c
            S1.J$b r6 = new S1.J$b
            r6.<init>(r4)
            L0.a.f(r5, r4, r6)
            return
        Ld0:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Dialog has no window"
            r4.<init>(r5)
            throw r4
    }

    public static final void c(android.view.ViewGroup r4) {
            r0 = 0
            r4.setClipChildren(r0)
            boolean r1 = r4 instanceof S1.G
            if (r1 == 0) goto L9
            goto L23
        L9:
            int r1 = r4.getChildCount()
        Ld:
            if (r0 >= r1) goto L23
            android.view.View r2 = r4.getChildAt(r0)
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L1a
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            goto L1b
        L1a:
            r2 = 0
        L1b:
            if (r2 == 0) goto L20
            c(r2)
        L20:
            int r0 = r0 + 1
            goto Ld
        L23:
            return
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
            r0 = this;
            return
    }

    public final void d(p308oi.a<kotlin.Unit> r7, S1.H r8, O1.n r9) {
            r6 = this;
            r6.f18989d = r7
            r6.f18990e = r8
            S1.U r7 = r8.f18985c
            android.view.View r0 = r6.f18991f
            boolean r0 = S1.C2116k.b(r0)
            int[] r1 = S1.V.f19035a
            int r7 = r7.ordinal()
            r7 = r1[r7]
            r1 = 2
            r2 = 1
            r3 = 0
            if (r7 == r2) goto L27
            if (r7 == r1) goto L25
            r4 = 3
            if (r7 != r4) goto L1f
            goto L28
        L1f:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L25:
            r0 = r2
            goto L28
        L27:
            r0 = r3
        L28:
            android.view.Window r7 = r6.getWindow()
            kotlin.jvm.internal.l.d(r7)
            r4 = 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L35
            r0 = r4
            goto L37
        L35:
            r0 = -8193(0xffffffffffffdfff, float:NaN)
        L37:
            r7.setFlags(r0, r4)
            int[] r7 = S1.J.c.f18995a
            int r9 = r9.ordinal()
            r7 = r7[r9]
            if (r7 == r2) goto L4e
            if (r7 != r1) goto L48
            r7 = r2
            goto L4f
        L48:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L4e:
            r7 = r3
        L4f:
            S1.G r9 = r6.f18992g
            r9.setLayoutDirection(r7)
            boolean r7 = r9.f18975H
            boolean r0 = r8.f18987e
            boolean r1 = r8.f18986d
            if (r7 == 0) goto L67
            boolean r7 = r9.f18978x
            if (r1 != r7) goto L67
            boolean r7 = r9.f18979y
            if (r0 == r7) goto L65
            goto L67
        L65:
            r7 = r3
            goto L68
        L67:
            r7 = r2
        L68:
            r9.f18978x = r1
            r9.f18979y = r0
            if (r7 == 0) goto L87
            android.view.Window r7 = r9.f18977k
            android.view.WindowManager$LayoutParams r4 = r7.getAttributes()
            r5 = -2
            if (r1 == 0) goto L79
            r1 = r5
            goto L7a
        L79:
            r1 = -1
        L7a:
            int r4 = r4.width
            if (r1 != r4) goto L82
            boolean r4 = r9.f18975H
            if (r4 != 0) goto L87
        L82:
            r7.setLayout(r1, r5)
            r9.f18975H = r2
        L87:
            boolean r7 = r8.f18984b
            r6.setCanceledOnTouchOutside(r7)
            android.view.Window r6 = r6.getWindow()
            if (r6 == 0) goto La3
            if (r0 == 0) goto L95
            goto La0
        L95:
            int r7 = android.os.Build.VERSION.SDK_INT
            r8 = 31
            if (r7 >= r8) goto L9e
            r3 = 16
            goto La0
        L9e:
            r3 = 48
        La0:
            r6.setSoftInputMode(r3)
        La3:
            return
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int r2, android.view.KeyEvent r3) {
            r1 = this;
            S1.H r0 = r1.f18990e
            boolean r0 = r0.f18983a
            if (r0 == 0) goto L1d
            boolean r0 = r3.isTracking()
            if (r0 == 0) goto L1d
            boolean r0 = r3.isCanceled()
            if (r0 != 0) goto L1d
            r0 = 111(0x6f, float:1.56E-43)
            if (r2 != r0) goto L1d
            oi.a<kotlin.Unit> r1 = r1.f18989d
            r1.invoke()
            r1 = 1
            return r1
        L1d:
            boolean r1 = super.onKeyUp(r2, r3)
            return r1
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
            r9 = this;
            boolean r0 = super.onTouchEvent(r10)
            S1.H r1 = r9.f18990e
            boolean r1 = r1.f18984b
            r2 = 3
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L8b
            S1.G r1 = r9.f18992g
            r1.getClass()
            float r5 = r10.getX()
            boolean r6 = java.lang.Float.isInfinite(r5)
            if (r6 != 0) goto L6e
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L6e
            float r5 = r10.getY()
            boolean r6 = java.lang.Float.isInfinite(r5)
            if (r6 != 0) goto L6e
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L6e
            android.view.View r5 = r1.getChildAt(r3)
            if (r5 != 0) goto L39
            goto L6e
        L39:
            int r6 = r1.getLeft()
            int r7 = r5.getLeft()
            int r7 = r7 + r6
            int r6 = r5.getWidth()
            int r6 = r6 + r7
            int r1 = r1.getTop()
            int r8 = r5.getTop()
            int r8 = r8 + r1
            int r1 = r5.getHeight()
            int r1 = r1 + r8
            float r5 = r10.getX()
            int r5 = p347qi.a.b(r5)
            if (r7 > r5) goto L6e
            if (r5 > r6) goto L6e
            float r5 = r10.getY()
            int r5 = p347qi.a.b(r5)
            if (r8 > r5) goto L6e
            if (r5 > r1) goto L6e
            goto L8b
        L6e:
            int r10 = r10.getActionMasked()
            if (r10 == 0) goto L88
            if (r10 == r4) goto L7c
            if (r10 == r2) goto L79
            goto L95
        L79:
            r9.f18993h = r3
            return r0
        L7c:
            boolean r10 = r9.f18993h
            if (r10 == 0) goto L95
            oi.a<kotlin.Unit> r10 = r9.f18989d
            r10.invoke()
            r9.f18993h = r3
            return r4
        L88:
            r9.f18993h = r4
            return r4
        L8b:
            int r10 = r10.getActionMasked()
            if (r10 == 0) goto L96
            if (r10 == r4) goto L96
            if (r10 == r2) goto L96
        L95:
            return r0
        L96:
            r9.f18993h = r3
            return r0
    }
}
