package p263mc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lmc/J;", "Lmc/v;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class J extends p263mc.AbstractC5502v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f65246b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f65247a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Sa.Q f65248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p263mc.J f65249b;

        public a(Sa.Q r1, p263mc.J r2) {
                r0 = this;
                r0.<init>()
                r0.f65248a = r1
                r0.f65249b = r2
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r2 = this;
                Sa.Q r0 = r2.f65248a
                java.io.Serializable r0 = r0.f19232a
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lb
                java.lang.String r0 = (java.lang.String) r0
                goto Lc
            Lb:
                r0 = 0
            Lc:
                if (r0 == 0) goto L1e
                mc.J r2 = r2.f65249b
                androidx.lifecycle.d0 r1 = r2.f65247a
                java.lang.Object r1 = r1.getValue()
                com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r1 = (com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel) r1
                r1.selectDataSource(r0)
                r2.d1()
            L1e:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.l<java.lang.Integer, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.M f65250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.List f65251b;

        public b(com.apple.android.music.library.fragments.M r1, java.util.List r2) {
                r0 = this;
                r0.<init>()
                r0.f65250a = r1
                r0.f65251b = r2
                return
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(java.lang.Integer r3) {
                r2 = this;
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
                java.util.List r1 = r2.f65251b
                java.lang.Object r3 = r1.get(r3)
                com.apple.android.music.library.fragments.M r2 = r2.f65250a
                java.lang.Object r2 = r2.invoke(r0, r3)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.l<java.lang.Integer, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List f65252a;

        public c(java.util.List r1) {
                r0 = this;
                r0.<init>()
                r0.f65252a = r1
                return
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(java.lang.Integer r1) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                java.util.List r0 = r0.f65252a
                r0.get(r1)
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List f65253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.List f65254b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p263mc.J f65255c;

        public d(java.util.List r1, java.util.List r2, p263mc.J r3) {
                r0 = this;
                r0.<init>()
                r0.f65253a = r1
                r0.f65254b = r2
                r0.f65255c = r3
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
                if (r8 == 0) goto Lcd
                java.util.List r8 = r7.f65253a
                java.lang.Object r8 = r8.get(r9)
                Sa.Q r8 = (Sa.Q) r8
                r10 = 1126289654(0x4321d0f6, float:161.81625)
                r4.P(r10)
                java.util.List r10 = r7.f65254b
                int r10 = p042bi.o.s(r10)
                if (r9 != r10) goto L5b
                r10 = r0
                goto L5c
            L5b:
                r10 = r6
            L5c:
                java.lang.String r2 = r8.f19233b
                mc.J r7 = r7.f65255c
                androidx.lifecycle.d0 r11 = r7.f65247a
                java.lang.Object r11 = r11.getValue()
                com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r11 = (com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel) r11
                java.lang.String r11 = r11.getDataSourceId()
                java.io.Serializable r1 = r8.f19232a
                boolean r5 = kotlin.jvm.internal.l.c(r1, r11)
                r11 = 867622774(0x33b6df76, float:8.515683E-8)
                r4.P(r11)
                boolean r11 = r4.C(r8)
                boolean r1 = r4.C(r7)
                r11 = r11 | r1
                java.lang.Object r1 = r4.A()
                if (r11 != 0) goto L8b
                z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
                if (r1 != r11) goto L93
            L8b:
                mc.J$a r1 = new mc.J$a
                r1.<init>(r8, r7)
                r4.t(r1)
            L93:
                r3 = r1
                oi.a r3 = (p308oi.a) r3
                r4.J()
                O0.i$a r7 = O0.i.a.f14365a
                if (r9 != 0) goto L9e
                goto L9f
            L9e:
                r0 = r6
            L9f:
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
                r7 = 867638330(0x33b71c3a, float:8.526736E-8)
                r4.P(r7)
                if (r10 != 0) goto Lc6
                p263mc.L.a(r4, r6)
            Lc6:
                r4.J()
                r4.J()
                goto Ld0
            Lcd:
                r4.I()
            Ld0:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p263mc.J f65256a;

        public e(p263mc.J r1) {
                r0 = this;
                r0.f65256a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                mc.J r0 = r0.f65256a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p263mc.J f65257a;

        public f(p263mc.J r1) {
                r0 = this;
                r0.f65257a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                mc.J r0 = r0.f65257a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p263mc.J f65258a;

        public g(p263mc.J r1) {
                r0 = this;
                r0.f65258a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                mc.J r1 = r1.f65258a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public J() {
            r4 = this;
            r4.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel> r1 = com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel.class
            vi.d r0 = r0.b(r1)
            mc.J$e r1 = new mc.J$e
            r1.<init>(r4)
            mc.J$f r2 = new mc.J$f
            r2.<init>(r4)
            mc.J$g r3 = new mc.J$g
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.f65247a = r0
            return
    }

    @Override // p263mc.AbstractC5502v
    public final void PageContent(p506z0.InterfaceC6988n r13, int r14) {
            r12 = this;
            r1 = 2069367475(0x7b580ab3, float:1.1217531E36)
            r13.P(r1)
            androidx.lifecycle.d0 r1 = r12.f65247a
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r1 = (com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel) r1
            java.util.List r1 = r1.getDataSourceOptions()
            r2 = 3
            r3 = 0
            U.L r2 = U.O.a(r3, r13, r2)
            O0.i$a r4 = O0.i.a.f14365a
            O0.i r4 = Bh.b.g(r4)
            Sb.v r5 = Sb.C2298v.f20504a
            r6 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r6 = E1.M.f(r13, r6)
            r5.getClass()
            r5 = 390(0x186, float:5.47E-43)
            S.T0 r3 = Sb.C2298v.e(r3, r6, r13, r5, r3)
            z0.E1 r5 = Rb.n.f17008c
            java.lang.Object r5 = r13.y(r5)
            bc.l r5 = (p036bc.l) r5
            float r5 = r5.f35817b
            r6 = 2
            S.T0 r5 = S.O0.a(r5, r6)
            S.T0 r3 = O2.j.j(r3, r5, r13)
            r5 = 664194323(0x2796cd13, float:4.1855705E-15)
            r13.P(r5)
            boolean r5 = r13.C(r1)
            boolean r6 = r13.C(r12)
            r5 = r5 | r6
            java.lang.Object r6 = r13.A()
            if (r5 != 0) goto L5c
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r5) goto L65
        L5c:
            com.apple.android.music.player.s r6 = new com.apple.android.music.player.s
            r5 = 2
            r6.<init>(r1, r5, r12)
            r13.t(r6)
        L65:
            r8 = r6
            oi.l r8 = (p308oi.l) r8
            r13.J()
            r6 = 0
            r7 = 0
            r1 = r2
            r2 = r3
            r3 = 0
            r0 = r4
            r4 = 0
            r5 = 0
            r10 = 6
            r11 = 504(0x1f8, float:7.06E-43)
            r9 = r13
            U.C2403c.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r13.J()
            return
    }
}
