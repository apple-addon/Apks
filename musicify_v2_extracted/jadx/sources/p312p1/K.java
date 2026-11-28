package p312p1;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import p020ai.InterfaceC2824d;
import p411u1.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f67813a;

    public K(d dVar) {
        this.f67813a = dVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.f67813a.a();
    }

    @Override // android.content.ComponentCallbacks
    @InterfaceC2824d
    public final void onLowMemory() {
        this.f67813a.a();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        this.f67813a.a();
    }
}
