package J4;

import C3.C1005x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H2 implements Zf.l<C1452q2.f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1452q2.e f8122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z3.F.a f8124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ G2 f8125d;

    public H2(G2 g10, C1452q2.e eVar, boolean z10, z3.F.a aVar) {
        this.f8125d = g10;
        this.f8122a = eVar;
        this.f8123b = z10;
        this.f8124c = aVar;
    }

    @Override // Zf.l
    public final void a(Throwable th2) {
        if (th2 instanceof UnsupportedOperationException) {
            C1005x.h("UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th2);
        } else {
            C1005x.e("Failure calling MediaSession.Callback.onPlaybackResumption(): " + th2.getMessage(), th2);
        }
        G2 g10 = this.f8125d;
        C3.d0.E(g10.f8095t);
        if (this.f8123b) {
            g10.w(this.f8122a, this.f8124c);
        }
    }

    @Override // Zf.l
    public final void onSuccess(C1452q2.f fVar) {
        z3.F.a aVar = this.f8124c;
        G2 g10 = this.f8125d;
        g10.getClass();
        k4.f(g10.f8095t, fVar);
        C3.d0.E(g10.f8095t);
        if (this.f8123b) {
            g10.w(this.f8122a, aVar);
        }
    }
}
