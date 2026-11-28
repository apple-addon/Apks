package p808p1;

import ai.InterfaceC8527d;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import p888u1.C23397b;

/* JADX INFO: renamed from: p1.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C21391H implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Configuration f69485a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23397b f69486b;

    public ComponentCallbacks2C21391H(Configuration configuration, C23397b c23397b) {
        this.f69485a = configuration;
        this.f69486b = c23397b;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.f69485a;
        int iUpdateFrom = configuration2.updateFrom(configuration);
        Iterator<Map.Entry<C23397b.b, WeakReference<C23397b.a>>> it = this.f69486b.f78137a.entrySet().iterator();
        while (it.hasNext()) {
            C23397b.a aVar = it.next().getValue().get();
            if (aVar == null || Configuration.needNewResources(iUpdateFrom, aVar.f78139b)) {
                it.remove();
            }
        }
        configuration2.setTo(configuration);
    }

    @Override // android.content.ComponentCallbacks
    @InterfaceC8527d
    public final void onLowMemory() {
        this.f69486b.f78137a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        this.f69486b.f78137a.clear();
    }
}
