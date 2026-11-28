package p401tc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltc/e;", "Lmc/s;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e extends p263mc.AbstractC5499s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f76231b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p401tc.e f76232a;

        public a(p401tc.e r1) {
                r0 = this;
                r0.f76232a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                tc.e r0 = r0.f76232a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p401tc.e f76233a;

        public b(p401tc.e r1) {
                r0 = this;
                r0.f76233a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                tc.e r0 = r0.f76233a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p401tc.e f76234a;

        public c(p401tc.e r1) {
                r0 = this;
                r0.f76234a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                tc.e r1 = r1.f76234a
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
            java.lang.Class<com.apple.android.music.widget.radio.RadioWidgetConfigViewModel> r1 = com.apple.android.music.widget.radio.RadioWidgetConfigViewModel.class
            vi.d r0 = r0.b(r1)
            tc.e$a r1 = new tc.e$a
            r1.<init>(r4)
            tc.e$b r2 = new tc.e$b
            r2.<init>(r4)
            tc.e$c r3 = new tc.e$c
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.f76231b = r0
            return
    }

    @Override // p263mc.AbstractC5499s
    public final void g1(p506z0.InterfaceC6988n r10) {
            r9 = this;
            r0 = 1887805693(0x7085a0fd, float:3.3084903E29)
            r10.P(r0)
            r0 = 711340105(0x2a663049, float:2.0444856E-13)
            r10.P(r0)
            androidx.lifecycle.d0 r9 = r9.f76231b
            java.lang.Object r0 = r9.getValue()
            com.apple.android.music.widget.radio.RadioWidgetConfigViewModel r0 = (com.apple.android.music.widget.radio.RadioWidgetConfigViewModel) r0
            java.lang.String r0 = r0.getPreviewTitle()
            int r1 = r0.length()
            r2 = 0
            if (r1 != 0) goto L42
            java.lang.Object r0 = r9.getValue()
            com.apple.android.music.widget.radio.RadioWidgetConfigViewModel r0 = (com.apple.android.music.widget.radio.RadioWidgetConfigViewModel) r0
            java.lang.Integer r0 = r0.getPreviewTitleRes()
            r1 = 711341728(0x2a6636a0, float:2.0447056E-13)
            r10.P(r1)
            if (r0 != 0) goto L33
            r0 = r2
            goto L3b
        L33:
            int r0 = r0.intValue()
            java.lang.String r0 = O1.q.s(r10, r0)
        L3b:
            r10.J()
            if (r0 != 0) goto L42
            java.lang.String r0 = ""
        L42:
            r5 = r0
            r10.J()
            java.lang.Object r0 = r9.getValue()
            com.apple.android.music.widget.radio.RadioWidgetConfigViewModel r0 = (com.apple.android.music.widget.radio.RadioWidgetConfigViewModel) r0
            java.util.List r7 = r0.getPreviewItems()
            java.lang.Object r9 = r9.getValue()
            com.apple.android.music.widget.radio.RadioWidgetConfigViewModel r9 = (com.apple.android.music.widget.radio.RadioWidgetConfigViewModel) r9
            java.lang.Integer r9 = r9.getPreviewErrorReason()
            r0 = 711346464(0x2a664920, float:2.0453474E-13)
            r10.P(r0)
            if (r9 != 0) goto L64
        L62:
            r6 = r2
            goto L6d
        L64:
            int r9 = r9.intValue()
            java.lang.String r2 = O1.q.s(r10, r9)
            goto L62
        L6d:
            r10.J()
            r3 = 0
            r4 = 0
            r8 = r10
            p383sc.g.a(r3, r4, r5, r6, r7, r8)
            r8.J()
            return
    }

    @Override // p263mc.AbstractC5499s
    public final com.apple.android.music.widget.WidgetConfigViewModel i1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f76231b
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.widget.radio.RadioWidgetConfigViewModel r0 = (com.apple.android.music.widget.radio.RadioWidgetConfigViewModel) r0
            return r0
    }
}
