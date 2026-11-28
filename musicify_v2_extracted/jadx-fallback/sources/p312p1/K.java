package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K implements android.content.ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p411u1.d f67813a;

    public K(p411u1.d r1) {
            r0 = this;
            r0.<init>()
            r0.f67813a = r1
            return
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(android.content.res.Configuration r1) {
            r0 = this;
            u1.d r0 = r0.f67813a
            r0.a()
            return
    }

    @Override // android.content.ComponentCallbacks
    @p020ai.InterfaceC2824d
    public final void onLowMemory() {
            r0 = this;
            u1.d r0 = r0.f67813a
            r0.a()
            return
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int r1) {
            r0 = this;
            u1.d r0 = r0.f67813a
            r0.a()
            return
    }
}
