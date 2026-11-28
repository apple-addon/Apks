package p808p1;

import ai.InterfaceC8527d;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import p888u1.C23399d;

/* JADX INFO: renamed from: p1.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C21397K implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23399d f69497a;

    public ComponentCallbacks2C21397K(C23399d c23399d) {
        this.f69497a = c23399d;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.f69497a.m29692a();
    }

    @Override // android.content.ComponentCallbacks
    @InterfaceC8527d
    public final void onLowMemory() {
        this.f69497a.m29692a();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        this.f69497a.m29692a();
    }
}
