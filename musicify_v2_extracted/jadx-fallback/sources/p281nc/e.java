package p281nc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnc/e;", "Lmc/s;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e extends p263mc.AbstractC5499s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f65820c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f65821b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p281nc.e f65822a;

        public a(p281nc.e r1) {
                r0 = this;
                r0.f65822a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                nc.e r0 = r0.f65822a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p281nc.e f65823a;

        public b(p281nc.e r1) {
                r0 = this;
                r0.f65823a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                nc.e r0 = r0.f65823a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p281nc.e f65824a;

        public c(p281nc.e r1) {
                r0 = this;
                r0.f65824a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                nc.e r1 = r1.f65824a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public e() {
            r4 = this;
            r4.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel> r1 = com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel.class
            vi.d r0 = r0.b(r1)
            nc.e$a r1 = new nc.e$a
            r1.<init>(r4)
            nc.e$b r2 = new nc.e$b
            r2.<init>(r4)
            nc.e$c r3 = new nc.e$c
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.f65821b = r0
            return
    }

    @Override // p263mc.AbstractC5499s
    public final void g1(p506z0.InterfaceC6988n r10) {
            r9 = this;
            r0 = 934041693(0x37ac585d, float:2.0545145E-5)
            r10.P(r0)
            r0 = 2101052483(0x7d3b8443, float:1.5578274E37)
            r10.P(r0)
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r0 = r9.k1()
            java.lang.String r0 = r0.getPreviewTitle()
            int r1 = r0.length()
            r2 = 0
            if (r1 != 0) goto L3c
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r0 = r9.k1()
            java.lang.Integer r0 = r0.getPreviewTitleRes()
            r1 = 2101054106(0x7d3b8a9a, float:1.5580331E37)
            r10.P(r1)
            if (r0 != 0) goto L2d
            r0 = r2
            goto L35
        L2d:
            int r0 = r0.intValue()
            java.lang.String r0 = O1.q.s(r10, r0)
        L35:
            r10.J()
            if (r0 != 0) goto L3c
            java.lang.String r0 = ""
        L3c:
            r5 = r0
            r10.J()
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r0 = r9.k1()
            java.util.List r7 = r0.getPreviewItems()
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r9 = r9.k1()
            java.lang.Integer r9 = r9.getPreviewErrorReason()
            r0 = 2101058842(0x7d3b9d1a, float:1.5586335E37)
            r10.P(r0)
            if (r9 != 0) goto L5a
        L58:
            r6 = r2
            goto L63
        L5a:
            int r9 = r9.intValue()
            java.lang.String r2 = O1.q.s(r10, r9)
            goto L58
        L63:
            r10.J()
            r3 = 0
            r4 = 0
            r8 = r10
            p383sc.c.a(r3, r4, r5, r6, r7, r8)
            r8.J()
            return
    }

    @Override // p263mc.AbstractC5499s
    public final java.util.ArrayList h1(p506z0.InterfaceC6988n r11) {
            r10 = this;
            r0 = 2116806793(0x7e2be889, float:5.7126345E37)
            r11.P(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 2132017639(0x7f1401e7, float:1.9673562E38)
            java.lang.String r3 = O1.q.s(r11, r1)
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r1 = r10.k1()
            java.lang.String r4 = r1.getDataSourceTitle()
            r1 = 1440762866(0x55e04bf2, float:3.0827098E13)
            r11.P(r1)
            boolean r1 = r11.C(r10)
            java.lang.Object r2 = r11.A()
            if (r1 != 0) goto L2e
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L38
        L2e:
            G5.d r2 = new G5.d
            r1 = 10
            r2.<init>(r10, r1)
            r11.t(r2)
        L38:
            r8 = r2
            oi.a r8 = (p308oi.a) r8
            r11.J()
            com.apple.android.music.settings2.model.b$b$b r2 = new com.apple.android.music.settings2.model.b$b$b
            r7 = 0
            r9 = 378(0x17a, float:5.3E-43)
            r5 = 0
            r6 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r0.add(r2)
            java.util.ArrayList r10 = r10.j1(r11)
            p042bi.s.D(r10, r0)
            r11.J()
            return r0
    }

    @Override // p263mc.AbstractC5499s
    public final com.apple.android.music.widget.WidgetConfigViewModel i1() {
            r0 = this;
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r0 = r0.k1()
            return r0
    }

    public final com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel k1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f65821b
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel r0 = (com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel) r0
            return r0
    }
}
