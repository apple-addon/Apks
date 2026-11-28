package com.apple.android.music.widget.charts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/widget/charts/a;", "Lmc/v;", "<init>", "()V", "g", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a extends p263mc.AbstractC5502v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f51624b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f51625a;

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.charts.ChartsWidgetDataSourceFragment$PageContent$1$1", f = "ChartsWidgetDataSourceFragment.kt", l = {}, m = "invokeSuspend")
    public static final class C0622a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U.L f51626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ T0.InterfaceC2347o f51627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p312p1.InterfaceC5645a1 f51628c;

        public C0622a(U.L r1, T0.InterfaceC2347o r2, p312p1.InterfaceC5645a1 r3, kotlin.coroutines.Continuation<? super com.apple.android.music.widget.charts.a.C0622a> r4) {
                r0 = this;
                r0.f51626a = r1
                r0.f51627b = r2
                r0.f51628c = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.widget.charts.a$a r3 = new com.apple.android.music.widget.charts.a$a
                T0.o r0 = r2.f51627b
                p1.a1 r1 = r2.f51628c
                U.L r2 = r2.f51626a
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.widget.charts.a$a r0 = (com.apple.android.music.widget.charts.a.C0622a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                U.L r2 = r1.f51626a
                O.D r2 = r2.f21611i
                boolean r2 = r2.b()
                if (r2 == 0) goto L1c
                r2 = 0
                T0.o r0 = r1.f51627b
                r0.x(r2)
                p1.a1 r1 = r1.f51628c
                if (r1 == 0) goto L1c
                r1.b()
            L1c:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.a f51629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.charts.a f51630b;

        public b(com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.a r1, com.apple.android.music.widget.charts.a r2) {
                r0 = this;
                r0.<init>()
                r0.f51629a = r1
                r0.f51630b = r2
                return
        }

        @Override // p308oi.r
        public final kotlin.Unit invoke(U.InterfaceC2404d r1, java.lang.Integer r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r0 = this;
                U.d r1 = (U.InterfaceC2404d) r1
                java.lang.Number r2 = (java.lang.Number) r2
                r2.intValue()
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r2 = r4.intValue()
                java.lang.String r4 = "$this$stickyHeader"
                kotlin.jvm.internal.l.g(r1, r4)
                r1 = r2 & 129(0x81, float:1.81E-43)
                r2 = 128(0x80, float:1.8E-43)
                if (r1 != r2) goto L25
                boolean r1 = r3.j()
                if (r1 != 0) goto L21
                goto L25
            L21:
                r3.I()
                goto L4c
            L25:
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$a r1 = r0.f51629a
                java.lang.Integer r2 = r1.f51590b
                r4 = 429345143(0x19974977, float:1.5642706E-23)
                r3.P(r4)
                if (r2 != 0) goto L33
                r2 = 0
                goto L3b
            L33:
                int r2 = r2.intValue()
                java.lang.String r2 = O1.q.s(r3, r2)
            L3b:
                r3.J()
                if (r2 != 0) goto L46
                java.lang.String r2 = r1.f51589a
                if (r2 != 0) goto L46
                java.lang.String r2 = ""
            L46:
                com.apple.android.music.widget.charts.a r0 = r0.f51630b
                r1 = 0
                r0.f1(r2, r3, r1)
            L4c:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Sa.Q f51631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.charts.a f51632b;

        public c(Sa.Q r1, com.apple.android.music.widget.charts.a r2) {
                r0 = this;
                r0.<init>()
                r0.f51631a = r1
                r0.f51632b = r2
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r2 = this;
                Sa.Q r0 = r2.f51631a
                java.io.Serializable r0 = r0.f19232a
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lb
                java.lang.String r0 = (java.lang.String) r0
                goto Lc
            Lb:
                r0 = 0
            Lc:
                if (r0 == 0) goto L1a
                com.apple.android.music.widget.charts.a r2 = r2.f51632b
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r1 = r2.g1()
                r1.selectDataSource(r0)
                r2.d1()
            L1a:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.l<java.lang.Integer, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.controls.j f51633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f51634b;

        public d(com.apple.mediaservices.amsuikit.pageview.controls.j r1, java.util.ArrayList r2) {
                r0 = this;
                r0.<init>()
                r0.f51633a = r1
                r0.f51634b = r2
                return
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(java.lang.Integer r3) {
                r2 = this;
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
                java.util.ArrayList r1 = r2.f51634b
                java.lang.Object r3 = r1.get(r3)
                com.apple.mediaservices.amsuikit.pageview.controls.j r2 = r2.f51633a
                java.lang.Object r2 = r2.invoke(r0, r3)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.l<java.lang.Integer, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f51635a;

        public e(java.util.ArrayList r1) {
                r0 = this;
                r0.<init>()
                r0.f51635a = r1
                return
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(java.lang.Integer r1) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                java.util.ArrayList r0 = r0.f51635a
                r0.get(r1)
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f51636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.a f51637b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.charts.a f51638c;

        public f(java.util.ArrayList r1, com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.a r2, com.apple.android.music.widget.charts.a r3) {
                r0 = this;
                r0.<init>()
                r0.f51636a = r1
                r0.f51637b = r2
                r0.f51638c = r3
                return
        }

        @Override // p308oi.r
        public final kotlin.Unit invoke(U.InterfaceC2404d r8, java.lang.Integer r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r7 = this;
                U.d r8 = (U.InterfaceC2404d) r8
                java.lang.Number r9 = (java.lang.Number) r9
                int r9 = r9.intValue()
                r4 = r10
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r11 = (java.lang.Number) r11
                int r10 = r11.intValue()
                r11 = r10 & 6
                if (r11 != 0) goto L20
                boolean r8 = r4.O(r8)
                if (r8 == 0) goto L1d
                r8 = 4
                goto L1e
            L1d:
                r8 = 2
            L1e:
                r8 = r8 | r10
                goto L21
            L20:
                r8 = r10
            L21:
                r10 = r10 & 48
                if (r10 != 0) goto L31
                boolean r10 = r4.e(r9)
                if (r10 == 0) goto L2e
                r10 = 32
                goto L30
            L2e:
                r10 = 16
            L30:
                r8 = r8 | r10
            L31:
                r10 = r8 & 147(0x93, float:2.06E-43)
                r11 = 146(0x92, float:2.05E-43)
                r0 = 1
                r6 = 0
                if (r10 == r11) goto L3b
                r10 = r0
                goto L3c
            L3b:
                r10 = r6
            L3c:
                r8 = r8 & r0
                boolean r8 = r4.s(r8, r10)
                if (r8 == 0) goto Lcb
                java.util.ArrayList r8 = r7.f51636a
                java.lang.Object r8 = r8.get(r9)
                Sa.Q r8 = (Sa.Q) r8
                r10 = 425211894(0x195837f6, float:1.11782395E-23)
                r4.P(r10)
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$a r10 = r7.f51637b
                java.util.ArrayList r10 = r10.f51591c
                int r10 = p042bi.o.s(r10)
                if (r9 != r10) goto L5d
                r10 = r0
                goto L5e
            L5d:
                r10 = r6
            L5e:
                java.lang.String r2 = r8.f19233b
                com.apple.android.music.widget.charts.a r7 = r7.f51638c
                com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r11 = r7.g1()
                java.lang.String r11 = r11.getDataSourcePlaylistId()
                java.io.Serializable r1 = r8.f19232a
                boolean r5 = kotlin.jvm.internal.l.c(r1, r11)
                r11 = 429366736(0x19979dd0, float:1.5676774E-23)
                r4.P(r11)
                boolean r11 = r4.C(r8)
                boolean r1 = r4.C(r7)
                r11 = r11 | r1
                java.lang.Object r1 = r4.A()
                if (r11 != 0) goto L89
                z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
                if (r1 != r11) goto L91
            L89:
                com.apple.android.music.widget.charts.a$c r1 = new com.apple.android.music.widget.charts.a$c
                r1.<init>(r8, r7)
                r4.t(r1)
            L91:
                r3 = r1
                oi.a r3 = (p308oi.a) r3
                r4.J()
                O0.i$a r7 = O0.i.a.f14365a
                if (r9 != 0) goto L9c
                goto L9d
            L9c:
                r0 = r6
            L9d:
                V0.f0 r8 = p263mc.L.d(r0, r10, r4)
                O0.i r7 = Kf.f.f(r7, r8)
                z0.E1 r8 = Rb.n.f17009d
                java.lang.Object r8 = r4.y(r8)
                bc.a r8 = (p036bc.a) r8
                long r8 = r8.f35659q
                V0.a0$a r11 = V0.a0.f23213a
                O0.i r1 = K.C1565w.b(r7, r8, r11)
                r0 = 0
                p263mc.L.c(r0, r1, r2, r3, r4, r5)
                r7 = 429384828(0x1997e47c, float:1.5705318E-23)
                r4.P(r7)
                if (r10 != 0) goto Lc4
                p263mc.L.a(r4, r6)
            Lc4:
                r4.J()
                r4.J()
                goto Lce
            Lcb:
                r4.I()
            Lce:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final float f51639a = 0.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final float f51640b = 0.0f;

        static {
                r0 = 12
                float r0 = (float) r0
                com.apple.android.music.widget.charts.a.g.f51639a = r0
                r0 = 8
                float r0 = (float) r0
                com.apple.android.music.widget.charts.a.g.f51640b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.charts.a f51641a;

        public h(com.apple.android.music.widget.charts.a r1) {
                r0 = this;
                r0.f51641a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.widget.charts.a r0 = r0.f51641a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.charts.a f51642a;

        public i(com.apple.android.music.widget.charts.a r1) {
                r0 = this;
                r0.f51642a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.widget.charts.a r0 = r0.f51642a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.widget.charts.a f51643a;

        public j(com.apple.android.music.widget.charts.a r1) {
                r0 = this;
                r0.f51643a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.widget.charts.a r1 = r1.f51643a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public a() {
            r4 = this;
            r4.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel> r1 = com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.widget.charts.a$h r1 = new com.apple.android.music.widget.charts.a$h
            r1.<init>(r4)
            com.apple.android.music.widget.charts.a$i r2 = new com.apple.android.music.widget.charts.a$i
            r2.<init>(r4)
            com.apple.android.music.widget.charts.a$j r3 = new com.apple.android.music.widget.charts.a$j
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.f51625a = r0
            return
    }

    @Override // p263mc.AbstractC5502v
    public final void PageContent(p506z0.InterfaceC6988n r23, int r24) {
            r22 = this;
            r0 = r22
            r4 = r23
            r1 = -889724048(0xffffffffcaf7e370, float:-8122808.0)
            r4.P(r1)
            r1 = 3
            r7 = 0
            U.L r8 = U.O.a(r7, r4, r1)
            z0.E1 r1 = Rb.n.f17008c
            java.lang.Object r1 = r4.y(r1)
            bc.l r1 = (p036bc.l) r1
            float r10 = r1.f35817b
            Sb.v r1 = Sb.C2298v.f20504a
            r1.getClass()
            r1 = 0
            r2 = 390(0x186, float:5.47E-43)
            r15 = 2
            S.T0 r1 = Sb.C2298v.e(r7, r1, r4, r2, r15)
            z0.E1 r2 = p312p1.C5675o0.f67967i
            java.lang.Object r2 = r4.y(r2)
            T0.o r2 = (T0.InterfaceC2347o) r2
            z0.E1 r3 = p312p1.C5675o0.f67973p
            java.lang.Object r3 = r4.y(r3)
            p1.a1 r3 = (p312p1.InterfaceC5645a1) r3
            O.D r5 = r8.f21611i
            boolean r5 = r5.b()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r6 = -637546778(0xffffffffd9ffcee6, float:-9.000451E15)
            r4.P(r6)
            boolean r6 = r4.O(r8)
            boolean r9 = r4.C(r2)
            r6 = r6 | r9
            boolean r9 = r4.O(r3)
            r6 = r6 | r9
            java.lang.Object r9 = r4.A()
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            r12 = 0
            if (r6 != 0) goto L60
            if (r9 != r11) goto L68
        L60:
            com.apple.android.music.widget.charts.a$a r9 = new com.apple.android.music.widget.charts.a$a
            r9.<init>(r8, r2, r3, r12)
            r4.t(r9)
        L68:
            oi.p r9 = (p308oi.p) r9
            r4.J()
            p506z0.V.g(r5, r9, r4)
            O0.i$a r9 = O0.i.a.f14365a
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.d(r9, r2)
            S.e$l r5 = S.C2057e.f18733c
            O0.e$a r6 = O0.c.a.f14350m
            S.z r13 = S.C2099x.a(r5, r6, r4, r7)
            long r16 = r4.m()
            int r14 = java.lang.Long.hashCode(r16)
            z0.J0 r2 = r4.q()
            O0.i r3 = O0.h.c(r3, r4)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r17 = r4.k()
            if (r17 == 0) goto L1ce
            r4.G()
            boolean r17 = r4.g()
            if (r17 == 0) goto Laa
            r4.H(r15)
            goto Lad
        Laa:
            r4.r()
        Lad:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r13, r7, r4)
            o1.g$a$e r13 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r13, r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r14)
            o1.g$a$b r14 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r2, r14)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r2)
            r18 = r13
            o1.g$a$d r13 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r13, r4)
            float r1 = r1.f18671c
            r3 = r13
            r13 = 0
            r19 = r14
            r14 = 8
            r20 = r12
            r12 = r10
            r21 = r11
            r11 = r1
            r1 = r19
            r19 = r8
            r8 = r3
            r3 = r18
            r18 = r21
            O0.i r9 = S.O0.j(r9, r10, r11, r12, r13, r14)
            r11 = r10
            r10 = 0
            S.z r5 = S.C2099x.a(r5, r6, r4, r10)
            long r12 = r4.m()
            int r6 = java.lang.Long.hashCode(r12)
            z0.J0 r10 = r4.q()
            O0.i r9 = O0.h.c(r9, r4)
            z0.c r12 = r4.k()
            if (r12 == 0) goto L1ca
            r4.G()
            boolean r12 = r4.g()
            if (r12 == 0) goto L110
            r4.H(r15)
            goto L113
        L110:
            r4.r()
        L113:
            p506z0.H1.c(r5, r7, r4)
            p506z0.H1.c(r10, r3, r4)
            F9.k.e(r6, r4, r1, r4, r2)
            p506z0.H1.c(r9, r8, r4)
            Ba.C r1 = Ba.C.f988a
            r2 = 2132017639(0x7f1401e7, float:1.9673562E38)
            java.lang.String r2 = O1.q.s(r4, r2)
            r6 = 2
            r3 = 0
            r5 = 384(0x180, float:5.38E-43)
            r7 = r18
            r8 = 1065353216(0x3f800000, float:1.0)
            r1.d(r2, r3, r4, r5, r6)
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r1 = r0.g1()
            java.lang.String r1 = r1.getSearchQuery()
            r2 = 319516357(0x130b6ec5, float:1.759888E-27)
            r4.P(r2)
            boolean r2 = r4.C(r0)
            java.lang.Object r3 = r4.A()
            if (r2 != 0) goto L14d
            if (r3 != r7) goto L157
        L14d:
            R4.i r3 = new R4.i
            r2 = 13
            r3.<init>(r0, r2)
            r4.t(r3)
        L157:
            oi.l r3 = (p308oi.l) r3
            r4.J()
            r10 = 0
            r0.e1(r1, r3, r4, r10)
            r4.u()
            double r1 = (double) r8
            r5 = 0
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 <= 0) goto L16b
            goto L170
        L16b:
            java.lang.String r1 = "invalid weight; must be greater than zero"
            T.a.a(r1)
        L170:
            S.x0 r1 = new S.x0
            r2 = 1
            r1.<init>(r8, r2)
            O0.i r1 = Bh.b.g(r1)
            r2 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r2 = E1.M.f(r4, r2)
            r3 = 48
            r10 = 0
            S.T0 r2 = Sb.C2298v.d(r2, r4, r3, r10)
            r3 = 2
            S.T0 r3 = S.O0.a(r11, r3)
            S.T0 r2 = O2.j.j(r2, r3, r4)
            r3 = 59971222(0x3931696, float:8.645069E-37)
            r4.P(r3)
            boolean r3 = r4.C(r0)
            java.lang.Object r5 = r4.A()
            if (r3 != 0) goto L1a3
            if (r5 != r7) goto L1ad
        L1a3:
            L0.g r5 = new L0.g
            r3 = 9
            r5.<init>(r0, r3)
            r4.t(r5)
        L1ad:
            r8 = r5
            oi.l r8 = (p308oi.l) r8
            r4.J()
            r6 = 0
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r10 = 0
            r11 = 504(0x1f8, float:7.06E-43)
            r9 = r23
            r0 = r1
            r1 = r19
            U.C2403c.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r23.u()
            r23.J()
            return
        L1ca:
            Nj.K.g()
            throw r20
        L1ce:
            r20 = r12
            Nj.K.g()
            throw r20
    }

    public final void e1(java.lang.String r35, p308oi.l<? super java.lang.String, kotlin.Unit> r36, p506z0.InterfaceC6988n r37, int r38) {
            r34 = this;
            r0 = r35
            r1 = r36
            r2 = 297399930(0x11b9f67a, float:2.9339756E-28)
            r3 = r37
            z0.q r15 = r3.i(r2)
            r2 = 6
            r3 = r38 & 6
            if (r3 != 0) goto L1e
            boolean r3 = r15.O(r0)
            if (r3 == 0) goto L1a
            r3 = 4
            goto L1b
        L1a:
            r3 = 2
        L1b:
            r3 = r38 | r3
            goto L20
        L1e:
            r3 = r38
        L20:
            r4 = r38 & 48
            if (r4 != 0) goto L30
            boolean r4 = r15.C(r1)
            if (r4 == 0) goto L2d
            r4 = 32
            goto L2f
        L2d:
            r4 = 16
        L2f:
            r3 = r3 | r4
        L30:
            r28 = r3
            r3 = r28 & 19
            r4 = 18
            if (r3 != r4) goto L45
            boolean r3 = r15.j()
            if (r3 != 0) goto L3f
            goto L45
        L3f:
            r15.I()
            r8 = r15
            goto L2a6
        L45:
            z0.E1 r3 = p312p1.C5675o0.f67973p
            java.lang.Object r3 = r15.y(r3)
            r11 = r3
            p1.a1 r11 = (p312p1.InterfaceC5645a1) r11
            r3 = 2132019406(0x7f1408ce, float:1.9677146E38)
            java.lang.String r12 = O1.q.s(r15, r3)
            O0.i$a r13 = O0.i.a.f14365a
            r14 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r13, r14)
            r4 = 2131166477(0x7f07050d, float:1.79472E38)
            float r4 = E1.M.f(r15, r4)
            r5 = 0
            r6 = 1
            O0.i r3 = S.O0.h(r3, r5, r4, r6)
            r4 = 2131165400(0x7f0700d8, float:1.7945016E38)
            float r4 = E1.M.f(r15, r4)
            a0.g r4 = p003a0.h.a(r4)
            O0.i r3 = Kf.f.f(r3, r4)
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r5 = r15.y(r4)
            bc.a r5 = (p036bc.a) r5
            long r7 = r5.f35659q
            V0.a0$a r5 = V0.a0.f23213a
            O0.i r3 = K.C1565w.b(r3, r7, r5)
            r5 = 2131166597(0x7f070585, float:1.7947444E38)
            float r5 = E1.M.f(r15, r5)
            float r7 = com.apple.android.music.widget.charts.a.g.f51639a
            O0.i r3 = S.O0.g(r3, r5, r7)
            O0.e r5 = O0.c.a.f14339a
            r7 = 0
            m1.a0 r8 = S.C2076l.d(r5, r7)
            long r9 = r15.f86140T
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r15.T()
            O0.i r3 = O0.h.c(r3, r15)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            o1.E$a r14 = p291o1.InterfaceC5563g.a.f66767b
            r15.G()
            boolean r6 = r15.f86139S
            if (r6 == 0) goto Lbd
            r15.H(r14)
            goto Lc0
        Lbd:
            r15.r()
        Lc0:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r8, r6, r15)
            o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r10, r8, r15)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            o1.g$a$b r10 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r15, r9, r10)
            o1.g$a$a r9 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r15, r9)
            r17 = r5
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r5, r15)
            O0.e$b r3 = O0.c.a.f14349k
            S.e$k r18 = S.C2057e.f18731a
            float r18 = com.apple.android.music.widget.charts.a.g.f51640b
            S.e$j r7 = S.C2057e.g(r18)
            r2 = 54
            S.a1 r2 = S.Y0.a(r7, r3, r15, r2)
            long r0 = r15.f86140T
            int r0 = java.lang.Long.hashCode(r0)
            z0.J0 r1 = r15.T()
            O0.i r3 = O0.h.c(r13, r15)
            r15.G()
            boolean r7 = r15.f86139S
            if (r7 == 0) goto L108
            r15.H(r14)
            goto L10b
        L108:
            r15.r()
        L10b:
            p506z0.H1.c(r2, r6, r15)
            p506z0.H1.c(r1, r8, r15)
            J3.C1366x.f(r0, r15, r10, r15, r9)
            p506z0.H1.c(r3, r5, r15)
            r0 = 2131232310(0x7f080636, float:1.8080726E38)
            r1 = 6
            Z0.c r3 = p411u1.c.a(r0, r15, r1)
            java.lang.Object r0 = r15.y(r4)
            bc.a r0 = (p036bc.a) r0
            long r0 = r0.f35614A
            r2 = r4
            r4 = 0
            r7 = r5
            r5 = 0
            r18 = r9
            r9 = 56
            r20 = r10
            r10 = 4
            r29 = r6
            r33 = r7
            r30 = r8
            r8 = r15
            r32 = r18
            r31 = r20
            r15 = 0
            r6 = r0
            r1 = r17
            r0 = 1
            p446w0.R1.b(r3, r4, r5, r6, r8, r9, r10)
            r3 = 1065353216(0x3f800000, float:1.0)
            double r4 = (double) r3
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L14f
            goto L154
        L14f:
            java.lang.String r4 = "invalid weight; must be greater than zero"
            T.a.a(r4)
        L154:
            S.x0 r4 = new S.x0
            r4.<init>(r3, r0)
            m1.a0 r1 = S.C2076l.d(r1, r15)
            long r5 = r8.f86140T
            int r5 = java.lang.Long.hashCode(r5)
            z0.J0 r6 = r8.T()
            O0.i r4 = O0.h.c(r4, r8)
            r8.G()
            boolean r7 = r8.f86139S
            if (r7 == 0) goto L178
            r8.H(r14)
        L175:
            r7 = r29
            goto L17c
        L178:
            r8.r()
            goto L175
        L17c:
            p506z0.H1.c(r1, r7, r8)
            r1 = r30
            p506z0.H1.c(r6, r1, r8)
            r1 = r31
            r6 = r32
            J3.C1366x.f(r5, r8, r1, r8, r6)
            r7 = r33
            p506z0.H1.c(r4, r7, r8)
            r1 = -1128069277(0xffffffffbcc30763, float:-0.023807233)
            r8.P(r1)
            int r1 = r35.length()
            if (r1 != 0) goto L1f7
            z0.E1 r1 = Rb.n.f17010e
            java.lang.Object r1 = r8.y(r1)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.l
            z1.X r23 = r1.d(r8)
            java.lang.Object r1 = r8.y(r2)
            bc.a r1 = (p036bc.a) r1
            long r5 = r1.f35614A
            r22 = 0
            r25 = 0
            r4 = 0
            r24 = r8
            r7 = 0
            r9 = 0
            r10 = 0
            r1 = r11
            r11 = 0
            r16 = r3
            r3 = r12
            r14 = r13
            r12 = 0
            r17 = r14
            r14 = 0
            r19 = r15
            r15 = 0
            r20 = r16
            r18 = r17
            r16 = 0
            r21 = r18
            r18 = 0
            r26 = r19
            r19 = 0
            r27 = r20
            r20 = 0
            r29 = r21
            r21 = 0
            r30 = r26
            r26 = 0
            r31 = r27
            r27 = 131066(0x1fffa, float:1.83663E-40)
            r0 = r30
            r30 = r1
            r1 = r0
            r0 = r29
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r8 = r24
            goto L1fb
        L1f7:
            r30 = r11
            r0 = r13
            r1 = r15
        L1fb:
            r8.Y(r1)
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.e(r0, r3)
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r3 = r8.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.l
            z1.X r9 = r3.d(r8)
            java.lang.Object r3 = r8.y(r2)
            bc.a r3 = (p036bc.a) r3
            long r10 = r3.f35667z
            r23 = 0
            r24 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r25 = 16777214(0xfffffe, float:2.3509884E-38)
            z1.X r4 = p507z1.X.a(r9, r10, r12, r14, r15, r16, r18, r19, r20, r22, r23, r24, r25)
            V0.i0 r13 = new V0.i0
            java.lang.Object r2 = r8.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r2 = r2.f35623J
            r13.<init>(r2)
            b0.T0 r5 = new b0.T0
            r2 = 119(0x77, float:1.67E-43)
            r3 = 3
            r5.<init>(r1, r1, r3, r2)
            r2 = -1128038779(0xffffffffbcc37e85, float:-0.02386404)
            r8.P(r2)
            r3 = r30
            boolean r2 = r8.O(r3)
            java.lang.Object r6 = r8.A()
            if (r2 != 0) goto L25e
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r2) goto L268
        L25e:
            R4.j r6 = new R4.j
            r2 = 9
            r6.<init>(r3, r2)
            r8.t(r6)
        L268:
            r18 = r6
            oi.l r18 = (p308oi.l) r18
            r8.Y(r1)
            b0.S0 r14 = new b0.S0
            r19 = 0
            r20 = 47
            r15 = 0
            r16 = 0
            r17 = 0
            r14.<init>(r15, r16, r17, r18, r19, r20)
            r1 = r28 & 14
            r2 = 102236544(0x6180180, float:2.8589125E-35)
            r1 = r1 | r2
            r2 = r28 & 112(0x70, float:1.57E-43)
            r16 = r1 | r2
            r12 = 0
            r6 = r14
            r14 = 0
            r3 = 0
            r7 = 1
            r24 = r8
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r17 = 0
            r18 = 48664(0xbe18, float:6.8193E-41)
            r1 = r36
            r2 = r0
            r15 = r24
            r0 = r35
            p024b0.J.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r8 = r15
            r2 = 1
            F9.k.g(r8, r2, r2, r2)
        L2a6:
            z0.S0 r2 = r8.a0()
            if (r2 == 0) goto L2b7
            nc.f r3 = new nc.f
            r4 = r34
            r5 = r38
            r3.<init>(r4, r0, r1, r5)
            r2.f85921d = r3
        L2b7:
            return
    }

    public final void f1(java.lang.String r29, p506z0.InterfaceC6988n r30, int r31) {
            r28 = this;
            r0 = r29
            r1 = r31
            r2 = 876526087(0x343eba07, float:1.7762805E-7)
            r3 = r30
            z0.q r2 = r3.i(r2)
            boolean r3 = r2.O(r0)
            r4 = 2
            if (r3 == 0) goto L16
            r3 = 4
            goto L17
        L16:
            r3 = r4
        L17:
            r3 = r3 | r1
            r3 = r3 & 3
            if (r3 != r4) goto L2a
            boolean r3 = r2.j()
            if (r3 != 0) goto L23
            goto L2a
        L23:
            r2.I()
            r24 = r2
            goto La0
        L2a:
            O0.i$a r3 = O0.i.a.f14365a
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r3, r4)
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r5 = r2.y(r4)
            bc.a r5 = (p036bc.a) r5
            long r5 = r5.f35658p
            V0.a0$a r7 = V0.a0.f23213a
            O0.i r3 = K.C1565w.b(r3, r5, r7)
            r5 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r5 = E1.M.f(r2, r5)
            r6 = 2131166477(0x7f07050d, float:1.79472E38)
            float r6 = E1.M.f(r2, r6)
            O0.i r3 = S.O0.g(r3, r5, r6)
            java.util.Locale r5 = java.util.Locale.getDefault()
            java.lang.String r6 = "getDefault(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            java.lang.String r5 = r0.toUpperCase(r5)
            java.lang.String r6 = "toUpperCase(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            z0.E1 r6 = Rb.n.f17010e
            java.lang.Object r6 = r2.y(r6)
            bc.g r6 = (p036bc.g) r6
            g8.a r6 = r6.f35716t
            z1.X r23 = r6.d(r2)
            java.lang.Object r4 = r2.y(r4)
            bc.a r4 = (p036bc.a) r4
            long r6 = r4.f35614A
            r22 = 0
            r25 = 0
            r4 = r3
            r3 = r5
            r5 = r6
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r26 = 0
            r27 = 131064(0x1fff8, float:1.8366E-40)
            r24 = r2
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
        La0:
            z0.S0 r2 = r24.a0()
            if (r2 == 0) goto Lb0
            Ta.b0 r3 = new Ta.b0
            r4 = 3
            r5 = r28
            r3.<init>(r1, r4, r5, r0)
            r2.f85921d = r3
        Lb0:
            return
    }

    public final com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel g1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f51625a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r0 = (com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel) r0
            return r0
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r1) {
            r0 = this;
            super.onCreate(r1)
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r1 = r0.g1()
            r1.loadChartSections()
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r0 = r0.g1()
            r0.resetSearch()
            return
    }
}
