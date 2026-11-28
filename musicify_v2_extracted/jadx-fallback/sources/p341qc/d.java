package p341qc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.widget.nowplaying.NowPlayingWidget", f = "NowPlayingWidget.kt", l = {74}, m = "provideGlance")
public final class d extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f74170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p341qc.c f74171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f74172c;

    public d(p341qc.c r1, p150gi.c r2) {
            r0 = this;
            r0.f74171b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f74170a = r2
            int r2 = r1.f74172c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f74172c = r2
            qc.c r2 = r1.f74171b
            r0 = 0
            fi.a r1 = r2.e(r0, r0, r1)
            return r1
    }
}
