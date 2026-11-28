package Yb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LYb/e;", "Lcom/google/android/material/bottomsheet/c;", "LN8/q;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class e extends com.google.android.material.bottomsheet.c implements N8.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N8.d f26924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f26925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p020ai.t f26926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f26927d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Yb.e f26928a;

        public a(Yb.e r1) {
                r0 = this;
                r0.<init>()
                r0.f26928a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r4 = r4 & 3
                r0 = 2
                if (r4 != r0) goto L18
                boolean r4 = r3.j()
                if (r4 != 0) goto L14
                goto L18
            L14:
                r3.I()
                goto L2d
            L18:
                Yb.d r4 = new Yb.d
                Yb.e r2 = r2.f26928a
                r4.<init>(r2)
                r2 = -1642548227(0xffffffff9e18b3fd, float:-8.084034E-21)
                r0 = 1
                H0.h r2 = H0.i.c(r2, r0, r4, r3)
                r4 = 48
                r1 = 0
                p036bc.e.b(r1, r2, r3, r4, r0)
            L2d:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    public e() {
            r2 = this;
            r2.<init>()
            N8.d r0 = new N8.d
            r0.<init>()
            r2.f26924a = r0
            r0 = 1
            r2.f26925b = r0
            Yb.a r0 = new Yb.a
            r1 = 0
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f26926c = r0
            return
    }

    public static android.os.Bundle f1(Yb.e r2) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r2.getClass()
            java.lang.String r2 = r2.getMetricPageContext()
            if (r2 == 0) goto L13
            java.lang.String r1 = "pageContext"
            r0.putString(r1, r2)
        L13:
            return r0
    }

    public abstract void d1(p506z0.InterfaceC6988n r1);

    public final void e1() {
            r4 = this;
            long r0 = java.lang.System.currentTimeMillis()
            ai.t r2 = r4.f26926c
            java.lang.Object r3 = r2.getValue()
            com.apple.android.music.figarometrics.events.PageRenderEvent r3 = (com.apple.android.music.figarometrics.events.PageRenderEvent) r3
            r3.setPrimaryDataResponseEndTime(r0)
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.figarometrics.events.PageRenderEvent r2 = (com.apple.android.music.figarometrics.events.PageRenderEvent) r2
            r2.setPageEndTime(r0)
            boolean r0 = r4.f26927d
            if (r0 != 0) goto L27
            boolean r0 = r4.f26925b
            if (r0 == 0) goto L27
            r0 = 1
            r4.f26927d = r0
            r0 = 0
            com.apple.android.music.metrics.c.i(r4, r0)
        L27:
            return
    }

    @Override // N8.q
    public final N8.d getMetricImpressionLogger() {
            r0 = this;
            N8.d r0 = r0.f26924a
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPage() {
            r2 = this;
            java.lang.String r0 = r2.getMetricPageType()
            if (r0 != 0) goto L7
            goto Ld
        L7:
            java.lang.String r2 = r2.getMetricPageId()
            if (r2 != 0) goto Lf
        Ld:
            r2 = 0
            return r2
        Lf:
            java.lang.String r1 = "_"
            java.lang.String r2 = J3.C1334e.a(r0, r1, r2)
            return r2
    }

    @Override // N8.q
    public final java.lang.String getMetricPageContext() {
            r1 = this;
            android.os.Bundle r1 = r1.getArguments()
            if (r1 == 0) goto Ld
            java.lang.String r0 = "pageContext"
            java.lang.String r1 = r1.getString(r0)
            return r1
        Ld:
            r1 = 0
            return r1
    }

    @Override // N8.q
    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public java.lang.String getMetricPageId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPageSearchTerm() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public java.lang.String getMetricPageType() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final java.lang.String getMetricPageUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final java.lang.String getRefApp() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final java.lang.String getRefUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
            r0 = this;
            r0 = 2132082718(0x7f15001e, float:1.9805558E38)
            return r0
    }

    @Override // N8.q
    public final boolean isMetricEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // N8.q
    public final boolean isPageReadyForMetric() {
            r0 = this;
            boolean r0 = r0.f26925b
            return r0
    }

    @Override // com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public android.app.Dialog onCreateDialog(android.os.Bundle r3) {
            r2 = this;
            android.app.Dialog r3 = super.onCreateDialog(r3)
            java.lang.String r0 = "onCreateDialog(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            boolean r0 = r3 instanceof com.google.android.material.bottomsheet.b
            if (r0 == 0) goto L11
            r0 = r3
            com.google.android.material.bottomsheet.b r0 = (com.google.android.material.bottomsheet.b) r0
            goto L12
        L11:
            r0 = 0
        L12:
            if (r0 == 0) goto L26
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r1 = r0.f54440f
            if (r1 != 0) goto L1b
            r0.e()
        L1b:
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r0 = r0.f54440f
            if (r0 == 0) goto L26
            r1 = 3
            r0.M(r1)
            r1 = 1
            r0.f54407l0 = r1
        L26:
            Yb.b r0 = new Yb.b
            r0.<init>(r2)
            r3.setOnKeyListener(r0)
            return r3
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r4 = "inflater"
            kotlin.jvm.internal.l.g(r3, r4)
            androidx.compose.ui.platform.ComposeView r3 = new androidx.compose.ui.platform.ComposeView
            android.content.Context r4 = r2.requireContext()
            java.lang.String r5 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            r5 = 0
            r0 = 0
            r1 = 6
            r3.<init>(r4, r5, r1, r0)
            p1.i1$c r4 = p1.i1.c.f67935a
            r3.setViewCompositionStrategy(r4)
            Yb.e$a r4 = new Yb.e$a
            r4.<init>(r2)
            H0.h r2 = new H0.h
            r5 = 1500038607(0x5968c5cf, float:4.0949805E15)
            r0 = 1
            r2.<init>(r5, r4, r0)
            r3.setContent(r2)
            return r3
    }
}
