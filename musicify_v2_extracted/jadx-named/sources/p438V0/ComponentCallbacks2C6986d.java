package p438V0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import kotlin.Unit;
import p108F.C1184K;
import p540a1.C8366a;
import p540a1.C8370e;
import p540a1.C8373h;

/* JADX INFO: renamed from: V0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C6986d implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6990f f23542a;

    public ComponentCallbacks2C6986d(C6990f c6990f) {
        this.f23542a = c6990f;
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        if (i10 >= 40) {
            C6990f c6990f = this.f23542a;
            C8366a c8366a = c6990f.f23553d;
            if (c8366a != null) {
                synchronized (c8366a) {
                    try {
                        C1184K<C8366a.a, C8370e> c1184k = c8366a.f29044c;
                        if (c1184k != null) {
                            c1184k.m2040g();
                        }
                        C1184K<C8366a.a, C8373h> c1184k2 = c8366a.f29045d;
                        if (c1184k2 != null) {
                            c1184k2.m2040g();
                        }
                        c8366a.f29046e = null;
                        Unit unit = Unit.f64582a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            c6990f.f23553d = null;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
