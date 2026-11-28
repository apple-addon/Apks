package p439vc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lvc/h;", "Lmc/s;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h extends p263mc.AbstractC5499s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f77624c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f77625b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p439vc.h f77626a;

        public a(p439vc.h r1) {
                r0 = this;
                r0.f77626a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                vc.h r0 = r0.f77626a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p439vc.h f77627a;

        public b(p439vc.h r1) {
                r0 = this;
                r0.f77627a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                vc.h r0 = r0.f77627a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p439vc.h f77628a;

        public c(p439vc.h r1) {
                r0 = this;
                r0.f77628a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                vc.h r1 = r1.f77628a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public h() {
            r4 = this;
            r4.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel> r1 = com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel.class
            vi.d r0 = r0.b(r1)
            vc.h$a r1 = new vc.h$a
            r1.<init>(r4)
            vc.h$b r2 = new vc.h$b
            r2.<init>(r4)
            vc.h$c r3 = new vc.h$c
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.f77625b = r0
            return
    }

    @Override // p263mc.AbstractC5499s
    public final void g1(p506z0.InterfaceC6988n r10) {
            r9 = this;
            r0 = -1978929890(0xffffffff8a0bed1e, float:-6.737203E-33)
            r10.P(r0)
            r0 = 1028336139(0x3d4b2a0b, float:0.049600642)
            r10.P(r0)
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r0 = r9.k1()
            java.lang.String r0 = r0.getPreviewTitle()
            int r1 = r0.length()
            r2 = 0
            if (r1 != 0) goto L3c
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r0 = r9.k1()
            java.lang.Integer r0 = r0.getPreviewTitleRes()
            r1 = 1028337762(0x3d4b3062, float:0.04960669)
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
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r0 = r9.k1()
            java.util.List r7 = r0.getPreviewItems()
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r9 = r9.k1()
            java.lang.Integer r9 = r9.getPreviewErrorReason()
            r0 = 1028342498(0x3d4b42e2, float:0.04962433)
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
            p383sc.p.a(r3, r4, r5, r6, r7, r8)
            r8.J()
            return
    }

    @Override // p263mc.AbstractC5499s
    public final java.util.ArrayList h1(p506z0.InterfaceC6988n r11) {
            r10 = this;
            r0 = 608149874(0x243fa172, float:4.1553272E-17)
            r11.P(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = -1748803870(0xffffffff97c35ee2, float:-1.2625531E-24)
            r11.P(r1)
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r1 = r10.k1()
            java.util.List r1 = r1.getDataSourceOptions()
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L60
            r1 = 2132017641(0x7f1401e9, float:1.9673566E38)
            java.lang.String r3 = O1.q.s(r11, r1)
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r1 = r10.k1()
            java.lang.String r4 = r1.getDataSourceTitle()
            r1 = -1748794006(0xffffffff97c3856a, float:-1.2635258E-24)
            r11.P(r1)
            boolean r1 = r11.C(r10)
            java.lang.Object r2 = r11.A()
            if (r1 != 0) goto L44
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L4d
        L44:
            X8.t r2 = new X8.t
            r1 = 6
            r2.<init>(r10, r1)
            r11.t(r2)
        L4d:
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
        L60:
            r11.J()
            java.util.ArrayList r10 = r10.j1(r11)
            p042bi.s.D(r10, r0)
            r11.J()
            return r0
    }

    @Override // p263mc.AbstractC5499s
    public final com.apple.android.music.widget.WidgetConfigViewModel i1() {
            r0 = this;
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r0 = r0.k1()
            return r0
    }

    public final com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel k1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f77625b
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel r0 = (com.apple.android.music.widget.recommendations.RecommendationsWidgetConfigViewModel) r0
            return r0
    }
}
