package p312p1;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import p020ai.InterfaceC2824d;
import p411u1.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Configuration f67801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f67802b;

    public H(Configuration configuration, b bVar) {
        this.f67801a = configuration;
        this.f67802b = bVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.f67801a;
        int iUpdateFrom = configuration2.updateFrom(configuration);
        Iterator<Map.Entry<b.C0833b, WeakReference<b.a>>> it = this.f67802b.f76391a.entrySet().iterator();
        while (it.hasNext()) {
            b.a aVar = it.next().getValue().get();
            if (aVar == null || Configuration.needNewResources(iUpdateFrom, aVar.f76393b)) {
                it.remove();
            }
        }
        configuration2.setTo(configuration);
    }

    @Override // android.content.ComponentCallbacks
    @InterfaceC2824d
    public final void onLowMemory() {
        this.f67802b.f76391a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        this.f67802b.f76391a.clear();
    }
}
