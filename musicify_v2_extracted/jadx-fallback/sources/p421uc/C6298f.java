package p421uc;

/* JADX INFO: renamed from: uc.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Luc/f;", "Lmc/s;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C6298f extends p263mc.AbstractC5499s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f76601b;

    /* JADX INFO: renamed from: uc.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p421uc.C6298f f76602a;

        public a(p421uc.C6298f r1) {
                r0 = this;
                r0.f76602a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                uc.f r0 = r0.f76602a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: renamed from: uc.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p421uc.C6298f f76603a;

        public b(p421uc.C6298f r1) {
                r0 = this;
                r0.f76603a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                uc.f r0 = r0.f76603a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: renamed from: uc.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p421uc.C6298f f76604a;

        public c(p421uc.C6298f r1) {
                r0 = this;
                r0.f76604a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                uc.f r1 = r1.f76604a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public C6298f() {
            r4 = this;
            r4.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel> r1 = com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel.class
            vi.d r0 = r0.b(r1)
            uc.f$a r1 = new uc.f$a
            r1.<init>(r4)
            uc.f$b r2 = new uc.f$b
            r2.<init>(r4)
            uc.f$c r3 = new uc.f$c
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.f76601b = r0
            return
    }

    @Override // p263mc.AbstractC5499s
    public final void g1(p506z0.InterfaceC6988n r12) {
            r11 = this;
            r0 = -491302805(0xffffffffe2b7506b, float:-1.6907744E21)
            r12.P(r0)
            com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel r0 = r11.k1()
            java.lang.String r2 = r0.getPreviewHeaderTitle()
            com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel r0 = r11.k1()
            java.lang.String r3 = r0.getPreviewHeaderSubtitle()
            com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel r0 = r11.k1()
            java.lang.String r4 = r0.getPreviewHeaderArtworkUrl()
            com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel r0 = r11.k1()
            int r7 = r0.getPreviewHeaderPlaceholderRes()
            com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel r0 = r11.k1()
            java.util.List r5 = r0.getPreviewListItems()
            r0 = 2132017659(0x7f1401fb, float:1.9673603E38)
            java.lang.String r6 = O1.q.s(r12, r0)
            com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel r11 = r11.k1()
            java.lang.Integer r11 = r11.getPreviewErrorReason()
            r0 = 1367752762(0x5186403a, float:7.2075395E10)
            r12.P(r0)
            if (r11 != 0) goto L48
            r11 = 0
        L46:
            r8 = r11
            goto L51
        L48:
            int r11 = r11.intValue()
            java.lang.String r11 = O1.q.s(r12, r11)
            goto L46
        L51:
            r12.J()
            r10 = 0
            r1 = 0
            r9 = r12
            p383sc.n.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r9.J()
            return
    }

    @Override // p263mc.AbstractC5499s
    public final com.apple.android.music.widget.WidgetConfigViewModel i1() {
            r0 = this;
            com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel r0 = r0.k1()
            return r0
    }

    public final com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel k1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f76601b
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel r0 = (com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetConfigViewModel) r0
            return r0
    }
}
