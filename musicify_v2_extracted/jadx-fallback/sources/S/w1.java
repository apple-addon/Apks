package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w1 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final java.util.WeakHashMap<android.view.View, S.w1> f18866x = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S.C2048b f18867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S.C2048b f18868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final S.C2048b f18869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final S.C2048b f18870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final S.C2048b f18871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final S.C2048b f18872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final S.C2048b f18873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final S.C2048b f18874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final S.C2048b f18875i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final S.q1 f18876j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p506z0.C0 f18877k;
    public final S.k1 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final S.k1 f18878m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final S.q1 f18879n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final S.q1 f18880o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final S.q1 f18881p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final S.q1 f18882q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final S.q1 f18883r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final S.q1 f18884s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final S.q1 f18885t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f18886u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f18887v;
    public final S.RunnableC2070i0 w;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static final S.C2048b a(int r1, java.lang.String r2) {
                java.util.WeakHashMap<android.view.View, S.w1> r0 = S.w1.f18866x
                S.b r0 = new S.b
                r0.<init>(r1, r2)
                return r0
        }

        public static final S.q1 b(int r2, java.lang.String r3) {
                java.util.WeakHashMap<android.view.View, S.w1> r2 = S.w1.f18866x
                S.q1 r2 = new S.q1
                S.n0 r0 = new S.n0
                r1 = 0
                r0.<init>(r1, r1, r1, r1)
                r2.<init>(r0, r3)
                return r2
        }

        public static S.w1 c(p506z0.InterfaceC6988n r4) {
                z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29976f
                java.lang.Object r0 = r4.y(r0)
                android.view.View r0 = (android.view.View) r0
                S.w1 r1 = d(r0)
                boolean r2 = r4.C(r1)
                boolean r3 = r4.C(r0)
                r2 = r2 | r3
                java.lang.Object r3 = r4.A()
                if (r2 != 0) goto L1f
                z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
                if (r3 != r2) goto L28
            L1f:
                S.u1 r3 = new S.u1
                r2 = 0
                r3.<init>(r1, r2, r0)
                r4.t(r3)
            L28:
                oi.l r3 = (p308oi.l) r3
                p506z0.V.c(r1, r3, r4)
                return r1
        }

        public static S.w1 d(android.view.View r2) {
                java.util.WeakHashMap<android.view.View, S.w1> r0 = S.w1.f18866x
                monitor-enter(r0)
                java.lang.Object r1 = r0.get(r2)     // Catch: java.lang.Throwable -> L12
                if (r1 != 0) goto L14
                S.w1 r1 = new S.w1     // Catch: java.lang.Throwable -> L12
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L12
                r0.put(r2, r1)     // Catch: java.lang.Throwable -> L12
                goto L14
            L12:
                r2 = move-exception
                goto L18
            L14:
                S.w1 r1 = (S.w1) r1     // Catch: java.lang.Throwable -> L12
                monitor-exit(r0)
                return r1
            L18:
                monitor-exit(r0)
                throw r2
        }
    }

    static {
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            S.w1.f18866x = r0
            return
    }

    public w1(android.view.View r17) {
            r16 = this;
            r0 = r16
            r0.<init>()
            java.lang.String r1 = "captionBar"
            r2 = 4
            S.b r1 = S.w1.a.a(r2, r1)
            r0.f18867a = r1
            java.lang.String r3 = "displayCutout"
            r4 = 128(0x80, float:1.8E-43)
            S.b r3 = S.w1.a.a(r4, r3)
            r0.f18868b = r3
            java.lang.String r5 = "ime"
            r6 = 8
            S.b r5 = S.w1.a.a(r6, r5)
            r0.f18869c = r5
            java.lang.String r7 = "mandatorySystemGestures"
            r8 = 32
            S.b r7 = S.w1.a.a(r8, r7)
            r0.f18870d = r7
            java.lang.String r9 = "navigationBars"
            r10 = 2
            S.b r9 = S.w1.a.a(r10, r9)
            r0.f18871e = r9
            java.lang.String r11 = "statusBars"
            r12 = 1
            S.b r11 = S.w1.a.a(r12, r11)
            r0.f18872f = r11
            java.lang.String r13 = "systemBars"
            r14 = 519(0x207, float:7.27E-43)
            S.b r13 = S.w1.a.a(r14, r13)
            r0.f18873g = r13
            java.lang.String r15 = "systemGestures"
            r8 = 16
            S.b r15 = S.w1.a.a(r8, r15)
            r0.f18874h = r15
            java.lang.String r8 = "tappableElement"
            r6 = 64
            S.b r8 = S.w1.a.a(r6, r8)
            r0.f18875i = r8
            S.q1 r4 = new S.q1
            S.n0 r6 = new S.n0
            r14 = 0
            r6.<init>(r14, r14, r14, r14)
            java.lang.String r14 = "waterfall"
            r4.<init>(r6, r14)
            r0.f18876j = r4
            r6 = 0
            z0.C0 r14 = C4.f.h(r6)
            r0.f18877k = r14
            S.k1 r14 = new S.k1
            r14.<init>(r13, r5)
            S.k1 r6 = new S.k1
            r6.<init>(r14, r3)
            r0.l = r6
            S.k1 r14 = new S.k1
            r14.<init>(r8, r7)
            S.k1 r12 = new S.k1
            r12.<init>(r14, r15)
            S.k1 r14 = new S.k1
            r14.<init>(r12, r4)
            S.k1 r4 = new S.k1
            r4.<init>(r6, r14)
            r0.f18878m = r4
            java.lang.String r4 = "captionBarIgnoringVisibility"
            S.q1 r4 = S.w1.a.b(r2, r4)
            r0.f18879n = r4
            java.lang.String r4 = "navigationBarsIgnoringVisibility"
            S.q1 r4 = S.w1.a.b(r10, r4)
            r0.f18880o = r4
            java.lang.String r4 = "statusBarsIgnoringVisibility"
            r6 = 1
            S.q1 r4 = S.w1.a.b(r6, r4)
            r0.f18881p = r4
            java.lang.String r4 = "systemBarsIgnoringVisibility"
            r6 = 519(0x207, float:7.27E-43)
            S.q1 r4 = S.w1.a.b(r6, r4)
            r0.f18882q = r4
            java.lang.String r4 = "tappableElementIgnoringVisibility"
            r6 = 64
            S.q1 r4 = S.w1.a.b(r6, r4)
            r0.f18883r = r4
            S.q1 r4 = new S.q1
            S.n0 r6 = new S.n0
            r12 = 0
            r6.<init>(r12, r12, r12, r12)
            java.lang.String r14 = "imeAnimationTarget"
            r4.<init>(r6, r14)
            r0.f18884s = r4
            S.q1 r4 = new S.q1
            S.n0 r6 = new S.n0
            r6.<init>(r12, r12, r12, r12)
            java.lang.String r14 = "imeAnimationSource"
            r4.<init>(r6, r14)
            r0.f18885t = r4
            android.view.ViewParent r4 = r17.getParent()
            boolean r6 = r4 instanceof android.view.View
            if (r6 == 0) goto Le9
            android.view.View r4 = (android.view.View) r4
            goto Lea
        Le9:
            r4 = 0
        Lea:
            if (r4 == 0) goto Lf4
            r6 = 2131362468(0x7f0a02a4, float:1.8344717E38)
            java.lang.Object r4 = r4.getTag(r6)
            goto Lf5
        Lf4:
            r4 = 0
        Lf5:
            boolean r6 = r4 instanceof java.lang.Boolean
            if (r6 == 0) goto Lfd
            r6 = r4
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            goto Lfe
        Lfd:
            r6 = 0
        Lfe:
            if (r6 == 0) goto L105
            boolean r14 = r6.booleanValue()
            goto L106
        L105:
            r14 = r12
        L106:
            r0.f18886u = r14
            S.i0 r4 = new S.i0
            r4.<init>(r0)
            r0.w = r4
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            x2.V r0 = x2.E.e.a(r17)
            if (r0 == 0) goto L165
            x2.V$k r0 = r0.f82818a
            boolean r2 = r0.q(r2)
            r1.f(r2)
            r1 = 128(0x80, float:1.8E-43)
            boolean r1 = r0.q(r1)
            r3.f(r1)
            r1 = 8
            boolean r1 = r0.q(r1)
            r5.f(r1)
            r1 = 32
            boolean r1 = r0.q(r1)
            r7.f(r1)
            boolean r1 = r0.q(r10)
            r9.f(r1)
            r6 = 1
            boolean r1 = r0.q(r6)
            r11.f(r1)
            r6 = 519(0x207, float:7.27E-43)
            boolean r1 = r0.q(r6)
            r13.f(r1)
            r1 = 16
            boolean r1 = r0.q(r1)
            r15.f(r1)
            r6 = 64
            boolean r0 = r0.q(r6)
            r8.f(r0)
        L165:
            return
    }

    public static void b(S.w1 r5, p468x2.V r6) {
            S.b r0 = r5.f18867a
            r1 = 0
            r0.g(r6, r1)
            S.b r0 = r5.f18869c
            r0.g(r6, r1)
            S.b r0 = r5.f18868b
            r0.g(r6, r1)
            S.b r0 = r5.f18871e
            r0.g(r6, r1)
            S.b r0 = r5.f18872f
            r0.g(r6, r1)
            S.b r0 = r5.f18873g
            r0.g(r6, r1)
            S.b r0 = r5.f18874h
            r0.g(r6, r1)
            S.b r0 = r5.f18875i
            r0.g(r6, r1)
            S.b r0 = r5.f18870d
            r0.g(r6, r1)
            S.q1 r0 = r5.f18879n
            x2.V$k r2 = r6.f82818a
            r3 = 4
            n2.b r2 = r2.h(r3)
            S.n0 r2 = S.C1.a(r2)
            r0.f(r2)
            S.q1 r0 = r5.f18880o
            x2.V$k r2 = r6.f82818a
            r3 = 2
            n2.b r2 = r2.h(r3)
            S.n0 r2 = S.C1.a(r2)
            r0.f(r2)
            S.q1 r0 = r5.f18881p
            x2.V$k r2 = r6.f82818a
            r3 = 1
            n2.b r2 = r2.h(r3)
            S.n0 r2 = S.C1.a(r2)
            r0.f(r2)
            S.q1 r0 = r5.f18882q
            x2.V$k r2 = r6.f82818a
            r4 = 519(0x207, float:7.27E-43)
            n2.b r2 = r2.h(r4)
            S.n0 r2 = S.C1.a(r2)
            r0.f(r2)
            S.q1 r0 = r5.f18883r
            x2.V$k r2 = r6.f82818a
            r4 = 64
            n2.b r2 = r2.h(r4)
            S.n0 r2 = S.C1.a(r2)
            r0.f(r2)
            x2.V$k r6 = r6.f82818a
            x2.e r6 = r6.f()
            S.q1 r0 = r5.f18876j
            if (r6 == 0) goto L95
            android.view.DisplayCutout r2 = r6.f82863a
            android.graphics.Insets r2 = r2.getWaterfallInsets()
            n2.b r2 = p272n2.b.b(r2)
            goto L97
        L95:
            n2.b r2 = p272n2.b.f65669e
        L97:
            S.n0 r2 = S.C1.a(r2)
            r0.f(r2)
            r0 = 0
            if (r6 == 0) goto Lb6
            int r2 = android.os.Build.VERSION.SDK_INT
            r4 = 31
            if (r2 < r4) goto Lae
            android.view.DisplayCutout r6 = r6.f82863a
            android.graphics.Path r6 = p468x2.C6761e.a.a(r6)
            goto Laf
        Lae:
            r6 = r0
        Laf:
            if (r6 == 0) goto Lb6
            V0.k r0 = new V0.k
            r0.<init>(r6)
        Lb6:
            z0.C0 r5 = r5.f18877k
            r5.setValue(r0)
            java.lang.Object r5 = M0.n.f11908c
            monitor-enter(r5)
            M0.a r6 = M0.n.f11915j     // Catch: java.lang.Throwable -> Lcc
            F.L<M0.w> r6 = r6.f11869h     // Catch: java.lang.Throwable -> Lcc
            if (r6 == 0) goto Lce
            boolean r6 = r6.c()     // Catch: java.lang.Throwable -> Lcc
            if (r6 != r3) goto Lce
            r1 = r3
            goto Lce
        Lcc:
            r6 = move-exception
            goto Ld5
        Lce:
            monitor-exit(r5)
            if (r1 == 0) goto Ld4
            M0.n.a()
        Ld4:
            return
        Ld5:
            monitor-exit(r5)
            throw r6
    }

    public final void a(android.view.View r3) {
            r2 = this;
            int r0 = r2.f18887v
            if (r0 != 0) goto L1a
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            S.i0 r0 = r2.w
            x2.E.d.m(r3, r0)
            boolean r1 = r3.isAttachedToWindow()
            if (r1 == 0) goto L14
            r3.requestApplyInsets()
        L14:
            r3.addOnAttachStateChangeListener(r0)
            p468x2.E.m(r3, r0)
        L1a:
            int r3 = r2.f18887v
            int r3 = r3 + 1
            r2.f18887v = r3
            return
    }
}
