package E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p020ai.InterfaceC2824d
public final class P implements E1.E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.View f3078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E1.r f3079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E1.V f3080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p308oi.l<? super java.util.List<? extends E1.InterfaceC1051j>, kotlin.Unit> f3082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p308oi.l<? super E1.C1057p, kotlin.Unit> f3083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public E1.L f3084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public E1.C1058q f3085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.ArrayList f3086i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.Object f3087j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.graphics.Rect f3088k;
    public final E1.C1047f l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final B0.c<E1.P.a> f3089m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public E1.O f3090n;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<E1.P.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ E1.P.a[] $VALUES = null;
        public static final E1.P.a HideKeyboard = null;
        public static final E1.P.a ShowKeyboard = null;
        public static final E1.P.a StartInput = null;
        public static final E1.P.a StopInput = null;

        static {
                E1.P$a r0 = new E1.P$a
                java.lang.String r1 = "StartInput"
                r2 = 0
                r0.<init>(r1, r2)
                E1.P.a.StartInput = r0
                E1.P$a r1 = new E1.P$a
                java.lang.String r2 = "StopInput"
                r3 = 1
                r1.<init>(r2, r3)
                E1.P.a.StopInput = r1
                E1.P$a r2 = new E1.P$a
                java.lang.String r3 = "ShowKeyboard"
                r4 = 2
                r2.<init>(r3, r4)
                E1.P.a.ShowKeyboard = r2
                E1.P$a r3 = new E1.P$a
                java.lang.String r4 = "HideKeyboard"
                r5 = 3
                r3.<init>(r4, r5)
                E1.P.a.HideKeyboard = r3
                E1.P$a[] r0 = new E1.P.a[]{r0, r1, r2, r3}
                E1.P.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                E1.P.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static E1.P.a valueOf(java.lang.String r1) {
                java.lang.Class<E1.P$a> r0 = E1.P.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                E1.P$a r1 = (E1.P.a) r1
                return r1
        }

        public static E1.P.a[] values() {
                E1.P$a[] r0 = E1.P.a.$VALUES
                java.lang.Object r0 = r0.clone()
                E1.P$a[] r0 = (E1.P.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3091a = null;

        static {
                E1.P$a[] r0 = E1.P.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                E1.P$a r1 = E1.P.a.StartInput     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                E1.P$a r1 = E1.P.a.StopInput     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                E1.P$a r1 = E1.P.a.ShowKeyboard     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                E1.P$a r1 = E1.P.a.HideKeyboard     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                E1.P.b.f3091a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<java.util.List<? extends E1.InterfaceC1051j>, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final E1.P.c f3092a = null;

        static {
                E1.P$c r0 = new E1.P$c
                r1 = 1
                r0.<init>(r1)
                E1.P.c.f3092a = r0
                return
        }

        @Override // p308oi.l
        public final /* bridge */ /* synthetic */ kotlin.Unit invoke(java.util.List<? extends E1.InterfaceC1051j> r1) {
                r0 = this;
                java.util.List r1 = (java.util.List) r1
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.l<E1.C1057p, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final E1.P.d f3093a = null;

        static {
                E1.P$d r0 = new E1.P$d
                r1 = 1
                r0.<init>(r1)
                E1.P.d.f3093a = r0
                return
        }

        @Override // p308oi.l
        public final /* synthetic */ kotlin.Unit invoke(E1.C1057p r1) {
                r0 = this;
                E1.p r1 = (E1.C1057p) r1
                int r0 = r1.f3146a
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public P(android.view.View r6, androidx.compose.ui.platform.a r7) {
            r5 = this;
            E1.r r0 = new E1.r
            r0.<init>(r6)
            android.view.Choreographer r1 = android.view.Choreographer.getInstance()
            E1.V r2 = new E1.V
            r3 = 0
            r2.<init>(r1, r3)
            r5.<init>()
            r5.f3078a = r6
            r5.f3079b = r0
            r5.f3080c = r2
            E1.T r6 = E1.T.f3097a
            r5.f3082e = r6
            E1.U r6 = E1.U.f3098a
            r5.f3083f = r6
            E1.L r6 = new E1.L
            long r1 = p507z1.W.f86327b
            r3 = 4
            java.lang.String r4 = ""
            r6.<init>(r3, r1, r4)
            r5.f3084g = r6
            E1.q r6 = E1.C1058q.f3147g
            r5.f3085h = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r5.f3086i = r6
            ai.m r6 = p020ai.m.NONE
            E1.Q r1 = new E1.Q
            r2 = 0
            r1.<init>(r5, r2)
            ai.k r6 = p020ai.l.a(r6, r1)
            r5.f3087j = r6
            E1.f r6 = new E1.f
            r6.<init>(r7, r0)
            r5.l = r6
            B0.c r6 = new B0.c
            r7 = 16
            E1.P$a[] r7 = new E1.P.a[r7]
            r0 = 0
            r6.<init>(r0, r7)
            r5.f3089m = r6
            return
    }

    @Override // E1.E
    public final void a() {
            r1 = this;
            E1.P$a r0 = E1.P.a.StartInput
            r1.i(r0)
            return
    }

    @Override // E1.E
    public final void b(E1.L r2, E1.B r3, p507z1.Q r4, p024b0.C3041s1 r5, U0.d r6, U0.d r7) {
            r1 = this;
            E1.f r1 = r1.l
            java.lang.Object r0 = r1.f3113c
            monitor-enter(r0)
            r1.f3120j = r2     // Catch: java.lang.Throwable -> L1a
            r1.l = r3     // Catch: java.lang.Throwable -> L1a
            r1.f3121k = r4     // Catch: java.lang.Throwable -> L1a
            r1.f3122m = r5     // Catch: java.lang.Throwable -> L1a
            r1.f3123n = r6     // Catch: java.lang.Throwable -> L1a
            r1.f3124o = r7     // Catch: java.lang.Throwable -> L1a
            boolean r2 = r1.f3115e     // Catch: java.lang.Throwable -> L1a
            if (r2 != 0) goto L1c
            boolean r2 = r1.f3114d     // Catch: java.lang.Throwable -> L1a
            if (r2 == 0) goto L1f
            goto L1c
        L1a:
            r1 = move-exception
            goto L23
        L1c:
            r1.a()     // Catch: java.lang.Throwable -> L1a
        L1f:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r0)
            return
        L23:
            monitor-exit(r0)
            throw r1
    }

    @Override // E1.E
    public final void c() {
            r1 = this;
            r0 = 0
            r1.f3081d = r0
            E1.P$c r0 = E1.P.c.f3092a
            r1.f3082e = r0
            E1.P$d r0 = E1.P.d.f3093a
            r1.f3083f = r0
            r0 = 0
            r1.f3088k = r0
            E1.P$a r0 = E1.P.a.StopInput
            r1.i(r0)
            return
    }

    @Override // E1.E
    public final void d(E1.L r10, E1.L r11) {
            r9 = this;
            r0 = 1
            E1.L r1 = r9.f3084g
            long r1 = r1.f3072b
            long r3 = r11.f3072b
            boolean r1 = p507z1.W.c(r1, r3)
            r2 = 0
            if (r1 == 0) goto L1d
            E1.L r1 = r9.f3084g
            z1.W r1 = r1.f3073c
            z1.W r3 = r11.f3073c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1b
            goto L1d
        L1b:
            r1 = r2
            goto L1e
        L1d:
            r1 = r0
        L1e:
            r9.f3084g = r11
            java.util.ArrayList r3 = r9.f3086i
            int r3 = r3.size()
            r4 = r2
        L27:
            if (r4 >= r3) goto L3d
            java.util.ArrayList r5 = r9.f3086i
            java.lang.Object r5 = r5.get(r4)
            java.lang.ref.WeakReference r5 = (java.lang.ref.WeakReference) r5
            java.lang.Object r5 = r5.get()
            E1.F r5 = (E1.F) r5
            if (r5 == 0) goto L3b
            r5.f3058d = r11
        L3b:
            int r4 = r4 + r0
            goto L27
        L3d:
            E1.f r3 = r9.l
            java.lang.Object r4 = r3.f3113c
            monitor-enter(r4)
            r5 = 0
            r3.f3120j = r5     // Catch: java.lang.Throwable -> L11f
            r3.l = r5     // Catch: java.lang.Throwable -> L11f
            r3.f3121k = r5     // Catch: java.lang.Throwable -> L11f
            E1.d r6 = E1.C1045d.f3109a     // Catch: java.lang.Throwable -> L11f
            r3.f3122m = r6     // Catch: java.lang.Throwable -> L11f
            r3.f3123n = r5     // Catch: java.lang.Throwable -> L11f
            r3.f3124o = r5     // Catch: java.lang.Throwable -> L11f
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L11f
            monitor-exit(r4)
            boolean r3 = kotlin.jvm.internal.l.c(r10, r11)
            r4 = -1
            if (r3 == 0) goto L89
            if (r1 == 0) goto L11e
            E1.r r10 = r9.f3079b
            long r0 = r11.f3072b
            int r0 = p507z1.W.g(r0)
            long r1 = r11.f3072b
            int r11 = p507z1.W.f(r1)
            E1.L r1 = r9.f3084g
            z1.W r1 = r1.f3073c
            if (r1 == 0) goto L78
            long r1 = r1.f86329a
            int r1 = p507z1.W.g(r1)
            goto L79
        L78:
            r1 = r4
        L79:
            E1.L r9 = r9.f3084g
            z1.W r9 = r9.f3073c
            if (r9 == 0) goto L85
            long r2 = r9.f86329a
            int r4 = p507z1.W.f(r2)
        L85:
            r10.a(r0, r11, r1, r4)
            return
        L89:
            if (r10 == 0) goto Lbd
            z1.c r1 = r10.f3071a
            java.lang.String r1 = r1.f86347b
            z1.c r3 = r11.f3071a
            java.lang.String r3 = r3.f86347b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto Lad
            long r5 = r10.f3072b
            long r7 = r11.f3072b
            boolean r1 = p507z1.W.c(r5, r7)
            if (r1 == 0) goto Lbd
            z1.W r10 = r10.f3073c
            z1.W r11 = r11.f3073c
            boolean r10 = kotlin.jvm.internal.l.c(r10, r11)
            if (r10 != 0) goto Lbd
        Lad:
            E1.r r9 = r9.f3079b
            java.lang.Object r10 = r9.f3155b
            java.lang.Object r10 = r10.getValue()
            android.view.inputmethod.InputMethodManager r10 = (android.view.inputmethod.InputMethodManager) r10
            android.view.View r9 = r9.f3154a
            r10.restartInput(r9)
            return
        Lbd:
            java.util.ArrayList r10 = r9.f3086i
            int r10 = r10.size()
        Lc3:
            if (r2 >= r10) goto L11e
            java.util.ArrayList r11 = r9.f3086i
            java.lang.Object r11 = r11.get(r2)
            java.lang.ref.WeakReference r11 = (java.lang.ref.WeakReference) r11
            java.lang.Object r11 = r11.get()
            E1.F r11 = (E1.F) r11
            if (r11 == 0) goto L11c
            E1.L r1 = r9.f3084g
            E1.r r3 = r9.f3079b
            boolean r5 = r11.f3062h
            if (r5 != 0) goto Lde
            goto L11c
        Lde:
            r11.f3058d = r1
            boolean r5 = r11.f3060f
            if (r5 == 0) goto Lf7
            int r11 = r11.f3059e
            android.view.inputmethod.ExtractedText r5 = E1.C1059s.g(r1)
            java.lang.Object r6 = r3.f3155b
            java.lang.Object r6 = r6.getValue()
            android.view.inputmethod.InputMethodManager r6 = (android.view.inputmethod.InputMethodManager) r6
            android.view.View r7 = r3.f3154a
            r6.updateExtractedText(r7, r11, r5)
        Lf7:
            z1.W r11 = r1.f3073c
            if (r11 == 0) goto L102
            long r5 = r11.f86329a
            int r11 = p507z1.W.g(r5)
            goto L103
        L102:
            r11 = r4
        L103:
            z1.W r5 = r1.f3073c
            if (r5 == 0) goto L10e
            long r5 = r5.f86329a
            int r5 = p507z1.W.f(r5)
            goto L10f
        L10e:
            r5 = r4
        L10f:
            long r6 = r1.f3072b
            int r1 = p507z1.W.g(r6)
            int r6 = p507z1.W.f(r6)
            r3.a(r1, r6, r11, r5)
        L11c:
            int r2 = r2 + r0
            goto Lc3
        L11e:
            return
        L11f:
            r9 = move-exception
            monitor-exit(r4)
            throw r9
    }

    @Override // E1.E
    public final void e() {
            r1 = this;
            E1.P$a r0 = E1.P.a.HideKeyboard
            r1.i(r0)
            return
    }

    @Override // E1.E
    public final void f() {
            r1 = this;
            E1.P$a r0 = E1.P.a.ShowKeyboard
            r1.i(r0)
            return
    }

    @Override // E1.E
    public final void g(E1.L r2, E1.C1058q r3, p024b0.C3038r1 r4, Ba.a0 r5) {
            r1 = this;
            r0 = 1
            r1.f3081d = r0
            r1.f3084g = r2
            r1.f3085h = r3
            r1.f3082e = r4
            r1.f3083f = r5
            E1.P$a r2 = E1.P.a.StartInput
            r1.i(r2)
            return
    }

    @Override // E1.E
    @p020ai.InterfaceC2824d
    public final void h(U0.d r5) {
            r4 = this;
            android.graphics.Rect r0 = new android.graphics.Rect
            float r1 = r5.f21745a
            int r1 = p347qi.a.b(r1)
            float r2 = r5.f21746b
            int r2 = p347qi.a.b(r2)
            float r3 = r5.f21747c
            int r3 = p347qi.a.b(r3)
            float r5 = r5.f21748d
            int r5 = p347qi.a.b(r5)
            r0.<init>(r1, r2, r3, r5)
            r4.f3088k = r0
            java.util.ArrayList r5 = r4.f3086i
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L35
            android.graphics.Rect r5 = r4.f3088k
            if (r5 == 0) goto L35
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>(r5)
            android.view.View r4 = r4.f3078a
            r4.requestRectangleOnScreen(r0)
        L35:
            return
    }

    public final void i(E1.P.a r2) {
            r1 = this;
            B0.c<E1.P$a> r0 = r1.f3089m
            r0.e(r2)
            E1.O r2 = r1.f3090n
            if (r2 != 0) goto L15
            E1.O r2 = new E1.O
            r2.<init>(r1)
            E1.V r0 = r1.f3080c
            r0.execute(r2)
            r1.f3090n = r2
        L15:
            return
    }
}
