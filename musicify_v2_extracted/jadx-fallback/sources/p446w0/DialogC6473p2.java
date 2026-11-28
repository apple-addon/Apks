package p446w0;

/* JADX INFO: renamed from: w0.p2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class DialogC6473p2 extends p089e.m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p308oi.a<kotlin.Unit> f79589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p446w0.O2 f79590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f79591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.view.View f79592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p446w0.C6466o2 f79593h;

    /* JADX INFO: renamed from: w0.p2$a */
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

    /* JADX INFO: renamed from: w0.p2$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p089e.t {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Nj.G f79594d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final I.C1231c<java.lang.Float, I.C1255o> f79595e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final O.C1760l f79596f;

        /* JADX INFO: renamed from: w0.p2$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.material3.ModalBottomSheetDialogWrapper$PredictiveBackOnBackPressedCallback$handleOnBackCancelled$1", f = "ModalBottomSheet.android.kt", l = {638}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f79597a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p446w0.DialogC6473p2.b f79598b;

            public a(p446w0.DialogC6473p2.b r1, kotlin.coroutines.Continuation<? super p446w0.DialogC6473p2.b.a> r2) {
                    r0 = this;
                    r0.f79598b = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    w0.p2$b$a r1 = new w0.p2$b$a
                    w0.p2$b r0 = r0.f79598b
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    w0.p2$b$a r0 = (p446w0.DialogC6473p2.b.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                    r9 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r9.f79597a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r10)
                    goto L30
                Ld:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r10)
                    throw r9
                L15:
                    p020ai.r.b(r10)
                    w0.p2$b r10 = r9.f79598b
                    I.c<java.lang.Float, I.o> r3 = r10.f79595e
                    java.lang.Float r4 = new java.lang.Float
                    r10 = 0
                    r4.<init>(r10)
                    r9.f79597a = r2
                    r6 = 0
                    r8 = 14
                    r5 = 0
                    r7 = r9
                    java.lang.Object r9 = I.C1231c.c(r3, r4, r5, r6, r7, r8)
                    if (r9 != r0) goto L30
                    return r0
                L30:
                    kotlin.Unit r9 = kotlin.Unit.f62964a
                    return r9
            }
        }

        /* JADX INFO: renamed from: w0.p2$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.material3.ModalBottomSheetDialogWrapper$PredictiveBackOnBackPressedCallback$handleOnBackProgressed$1", f = "ModalBottomSheet.android.kt", l = {627}, m = "invokeSuspend")
        public static final class C0859b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f79599a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p446w0.DialogC6473p2.b f79600b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p089e.C4946b f79601c;

            public C0859b(p446w0.DialogC6473p2.b r1, p089e.C4946b r2, kotlin.coroutines.Continuation<? super p446w0.DialogC6473p2.b.C0859b> r3) {
                    r0 = this;
                    r0.f79600b = r1
                    r0.f79601c = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    w0.p2$b$b r2 = new w0.p2$b$b
                    w0.p2$b r0 = r1.f79600b
                    e.b r1 = r1.f79601c
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    w0.p2$b$b r0 = (p446w0.DialogC6473p2.b.C0859b) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r4.f79599a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r5)
                    goto L34
                Ld:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L15:
                    p020ai.r.b(r5)
                    w0.p2$b r5 = r4.f79600b
                    I.c<java.lang.Float, I.o> r5 = r5.f79595e
                    e.b r1 = r4.f79601c
                    float r1 = r1.f56990c
                    I.w r3 = p466x0.C6753w.f82722a
                    float r1 = r3.a(r1)
                    java.lang.Float r3 = new java.lang.Float
                    r3.<init>(r1)
                    r4.f79599a = r2
                    java.lang.Object r4 = r5.e(r3, r4)
                    if (r4 != r0) goto L34
                    return r0
                L34:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        /* JADX INFO: renamed from: w0.p2$b$c */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.material3.ModalBottomSheetDialogWrapper$PredictiveBackOnBackPressedCallback$handleOnBackStarted$1", f = "ModalBottomSheet.android.kt", l = {620}, m = "invokeSuspend")
        public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f79602a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p446w0.DialogC6473p2.b f79603b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p089e.C4946b f79604c;

            public c(p446w0.DialogC6473p2.b r1, p089e.C4946b r2, kotlin.coroutines.Continuation<? super p446w0.DialogC6473p2.b.c> r3) {
                    r0 = this;
                    r0.f79603b = r1
                    r0.f79604c = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    w0.p2$b$c r2 = new w0.p2$b$c
                    w0.p2$b r0 = r1.f79603b
                    e.b r1 = r1.f79604c
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    w0.p2$b$c r0 = (p446w0.DialogC6473p2.b.c) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r4.f79602a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    p020ai.r.b(r5)
                    goto L34
                Ld:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L15:
                    p020ai.r.b(r5)
                    w0.p2$b r5 = r4.f79603b
                    I.c<java.lang.Float, I.o> r5 = r5.f79595e
                    e.b r1 = r4.f79604c
                    float r1 = r1.f56990c
                    I.w r3 = p466x0.C6753w.f82722a
                    float r1 = r3.a(r1)
                    java.lang.Float r3 = new java.lang.Float
                    r3.<init>(r1)
                    r4.f79602a = r2
                    java.lang.Object r4 = r5.e(r3, r4)
                    if (r4 != r0) goto L34
                    return r0
                L34:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public b(boolean r1, Nj.G r2, I.C1231c r3, O.C1760l r4) {
                r0 = this;
                r0.<init>(r1)
                r0.f79594d = r2
                r0.f79595e = r3
                r0.f79596f = r4
                return
        }

        @Override // p089e.t
        public final void a() {
                r3 = this;
                w0.p2$b$a r0 = new w0.p2$b$a
                r1 = 0
                r0.<init>(r3, r1)
                r2 = 3
                Nj.G r3 = r3.f79594d
                Nj.C1699g.c(r3, r1, r1, r0, r2)
                return
        }

        @Override // p089e.t
        public final void b() {
                r0 = this;
                O.l r0 = r0.f79596f
                r0.invoke()
                return
        }

        @Override // p089e.t
        public final void c(p089e.C4946b r3) {
                r2 = this;
                w0.p2$b$b r0 = new w0.p2$b$b
                r1 = 0
                r0.<init>(r2, r3, r1)
                r3 = 3
                Nj.G r2 = r2.f79594d
                Nj.C1699g.c(r2, r1, r1, r0, r3)
                return
        }

        @Override // p089e.t
        public final void d(p089e.C4946b r3) {
                r2 = this;
                w0.p2$b$c r0 = new w0.p2$b$c
                r1 = 0
                r0.<init>(r2, r3, r1)
                r3 = 3
                Nj.G r2 = r2.f79594d
                Nj.C1699g.c(r2, r1, r1, r0, r3)
                return
        }
    }

    /* JADX INFO: renamed from: w0.p2$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f79605a = null;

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
                p446w0.DialogC6473p2.c.f79605a = r0
                return
        }
    }

    public DialogC6473p2() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public DialogC6473p2(p308oi.a r13, p446w0.O2 r14, long r15, android.view.View r17, O1.n r18, O1.c r19, java.util.UUID r20, I.C1231c r21, Nj.G r22) {
            r12 = this;
            android.view.ContextThemeWrapper r0 = new android.view.ContextThemeWrapper
            android.content.Context r1 = r17.getContext()
            r2 = 2132083118(0x7f1501ae, float:1.980637E38)
            r0.<init>(r1, r2)
            r1 = 0
            r12.<init>(r0, r1)
            r12.f79589d = r13
            r12.f79590e = r14
            r13 = r15
            r12.f79591f = r13
            r13 = r17
            r12.f79592g = r13
            r14 = 8
            float r0 = (float) r14
            android.view.Window r2 = r12.getWindow()
            if (r2 == 0) goto L123
            r3 = 1
            r2.requestFeature(r3)
            r4 = 17170445(0x106000d, float:2.461195E-38)
            r2.setBackgroundDrawableResource(r4)
            p468x2.T.a(r2, r1)
            w0.o2 r4 = new w0.o2
            android.content.Context r5 = r12.getContext()
            r4.<init>(r5, r2)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Dialog:"
            r5.<init>(r6)
            r6 = r20
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r6 = 2131362450(0x7f0a0292, float:1.834468E38)
            r4.setTag(r6, r5)
            r4.setClipChildren(r1)
            r5 = r19
            float r0 = r5.A1(r0)
            r4.setElevation(r0)
            w0.p2$a r0 = new w0.p2$a
            r0.<init>()
            r4.setOutlineProvider(r0)
            r12.f79593h = r4
            r12.setContentView(r4)
            androidx.lifecycle.C r0 = Jc.a.b(r13)
            Jc.a.e(r4, r0)
            androidx.lifecycle.g0 r0 = D1.v.d(r13)
            D1.v.k(r4, r0)
            k5.e r13 = W.K.d(r13)
            W.K.h(r4, r13)
            oi.a<kotlin.Unit> r6 = r12.f79589d
            w0.O2 r7 = r12.f79590e
            long r8 = r12.f79591f
            r5 = r12
            r10 = r18
            r5.c(r6, r7, r8, r10)
            android.view.View r13 = r2.getDecorView()
            x2.v r0 = new x2.v
            r0.<init>(r13)
            int r13 = android.os.Build.VERSION.SDK_INT
            r4 = 35
            if (r13 < r4) goto L9f
            x2.W$c r13 = new x2.W$c
            r13.<init>(r2, r0)
            goto La4
        L9f:
            x2.W$a r13 = new x2.W$a
            r13.<init>(r2, r0)
        La4:
            w0.O2 r0 = r12.f79590e
            r0.getClass()
            long r6 = r12.f79591f
            long r8 = V0.C2558y.f23310h
            boolean r0 = V0.C2558y.c(r6, r8)
            r10 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            if (r0 != 0) goto Lc0
            float r0 = F3.m.D(r6)
            double r6 = (double) r0
            int r0 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r0 > 0) goto Lc0
            r0 = r3
            goto Lc1
        Lc0:
            r0 = r1
        Lc1:
            android.view.Window r2 = r13.f82837c
            android.view.WindowInsetsController r4 = r13.f82835a
            r6 = 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto Ld2
            if (r2 == 0) goto Lce
            r13.d(r6)
        Lce:
            r4.setSystemBarsAppearance(r14, r14)
            goto Lda
        Ld2:
            if (r2 == 0) goto Ld7
            r13.e(r6)
        Ld7:
            r4.setSystemBarsAppearance(r1, r14)
        Lda:
            w0.O2 r14 = r12.f79590e
            r14.getClass()
            long r6 = r12.f79591f
            boolean r14 = V0.C2558y.c(r6, r8)
            if (r14 != 0) goto Lf1
            float r14 = F3.m.D(r6)
            double r6 = (double) r14
            int r14 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r14 > 0) goto Lf1
            goto Lf2
        Lf1:
            r3 = r1
        Lf2:
            android.view.Window r14 = r13.f82837c
            r0 = 16
            if (r3 == 0) goto L101
            if (r14 == 0) goto Lfd
            r13.d(r0)
        Lfd:
            r4.setSystemBarsAppearance(r0, r0)
            goto L109
        L101:
            if (r14 == 0) goto L106
            r13.e(r0)
        L106:
            r4.setSystemBarsAppearance(r1, r0)
        L109:
            e.y r13 = r12.f57035c
            w0.p2$b r14 = new w0.p2$b
            w0.O2 r0 = r12.f79590e
            boolean r0 = r0.f78446b
            O.l r1 = new O.l
            r2 = 9
            r1.<init>(r12, r2)
            r2 = r21
            r3 = r22
            r14.<init>(r0, r3, r2, r1)
            r13.a(r12, r14)
            return
        L123:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "Dialog has no window"
            r12.<init>(r13)
            throw r12
    }

    public final void c(p308oi.a<kotlin.Unit> r4, p446w0.O2 r5, long r6, O1.n r8) {
            r3 = this;
            r3.f79589d = r4
            r3.f79590e = r5
            r3.f79591f = r6
            S1.U r4 = r5.f78445a
            android.view.View r5 = r3.f79592g
            android.view.View r5 = r5.getRootView()
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            boolean r6 = r5 instanceof android.view.WindowManager.LayoutParams
            if (r6 == 0) goto L19
            android.view.WindowManager$LayoutParams r5 = (android.view.WindowManager.LayoutParams) r5
            goto L1a
        L19:
            r5 = 0
        L1a:
            r6 = 0
            r7 = 1
            r0 = 8192(0x2000, float:1.148E-41)
            if (r5 == 0) goto L27
            int r5 = r5.flags
            r5 = r5 & r0
            if (r5 == 0) goto L27
            r5 = r7
            goto L28
        L27:
            r5 = r6
        L28:
            int[] r1 = p466x0.C6754x.f82727a
            int r4 = r4.ordinal()
            r4 = r1[r4]
            r1 = 2
            if (r4 == r7) goto L41
            if (r4 == r1) goto L3f
            r2 = 3
            if (r4 != r2) goto L39
            goto L42
        L39:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L3f:
            r5 = r7
            goto L42
        L41:
            r5 = r6
        L42:
            android.view.Window r4 = r3.getWindow()
            kotlin.jvm.internal.l.d(r4)
            if (r5 == 0) goto L4d
            r5 = r0
            goto L4f
        L4d:
            r5 = -8193(0xffffffffffffdfff, float:NaN)
        L4f:
            r4.setFlags(r5, r0)
            int[] r4 = p446w0.DialogC6473p2.c.f79605a
            int r5 = r8.ordinal()
            r4 = r4[r5]
            if (r4 == r7) goto L66
            if (r4 != r1) goto L60
            r6 = r7
            goto L66
        L60:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L66:
            w0.o2 r4 = r3.f79593h
            r4.setLayoutDirection(r6)
            android.view.Window r4 = r3.getWindow()
            if (r4 == 0) goto L75
            r5 = -1
            r4.setLayout(r5, r5)
        L75:
            android.view.Window r3 = r3.getWindow()
            if (r3 == 0) goto L80
            r4 = 48
            r3.setSoftInputMode(r4)
        L80:
            return
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
            r0 = this;
            return
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(android.view.MotionEvent r1) {
            r0 = this;
            boolean r1 = super.onTouchEvent(r1)
            if (r1 == 0) goto Lb
            oi.a<kotlin.Unit> r0 = r0.f79589d
            r0.invoke()
        Lb:
            return r1
    }
}
