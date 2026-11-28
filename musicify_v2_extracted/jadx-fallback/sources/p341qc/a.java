package p341qc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lqc/a;", "Lmc/s;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a extends p263mc.AbstractC5499s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f74160b;

    /* JADX INFO: renamed from: qc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0814a extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p341qc.a f74161a;

        public C0814a(p341qc.a r1) {
                r0 = this;
                r0.f74161a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                qc.a r0 = r0.f74161a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p341qc.a f74162a;

        public b(p341qc.a r1) {
                r0 = this;
                r0.f74162a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                qc.a r0 = r0.f74162a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p341qc.a f74163a;

        public c(p341qc.a r1) {
                r0 = this;
                r0.f74163a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                qc.a r1 = r1.f74163a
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
            java.lang.Class<com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel> r1 = com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel.class
            vi.d r0 = r0.b(r1)
            qc.a$a r1 = new qc.a$a
            r1.<init>(r4)
            qc.a$b r2 = new qc.a$b
            r2.<init>(r4)
            qc.a$c r3 = new qc.a$c
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.f74160b = r0
            return
    }

    @Override // p263mc.AbstractC5499s
    public final void g1(p506z0.InterfaceC6988n r8) {
            r7 = this;
            r0 = 1038086926(0x3ddff30e, float:0.10935031)
            r8.P(r0)
            androidx.lifecycle.d0 r7 = r7.f74160b
            java.lang.Object r0 = r7.getValue()
            com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel r0 = (com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel) r0
            java.lang.String r1 = r0.getPreviewTitle()
            java.lang.Object r0 = r7.getValue()
            com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel r0 = (com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel) r0
            java.lang.String r2 = r0.getPreviewSubtitle()
            java.lang.Object r7 = r7.getValue()
            com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel r7 = (com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel) r7
            java.lang.String r3 = r7.getPreviewArtworkUrl()
            r6 = 0
            r4 = 0
            r5 = r8
            p383sc.j.a(r1, r2, r3, r4, r5, r6)
            r5.J()
            return
    }

    @Override // p263mc.AbstractC5499s
    public final com.apple.android.music.widget.WidgetConfigViewModel i1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f74160b
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel r0 = (com.apple.android.music.widget.nowplaying.AppleMusicWidgetConfigViewModel) r0
            return r0
    }
}
