package V0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import kotlin.Unit;

/* JADX INFO: renamed from: V0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C2538d implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2540f f23241a;

    public ComponentCallbacks2C2538d(C2540f c2540f) {
        this.f23241a = c2540f;
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        if (i10 >= 40) {
            C2540f c2540f = this.f23241a;
            p004a1.a aVar = c2540f.f23252d;
            if (aVar != null) {
                synchronized (aVar) {
                    try {
                        F.K<p004a1.a.C0327a, p004a1.e> k10 = aVar.f28636c;
                        if (k10 != null) {
                            k10.g();
                        }
                        F.K<p004a1.a.C0327a, p004a1.h> k11 = aVar.f28637d;
                        if (k11 != null) {
                            k11.g();
                        }
                        aVar.f28638e = null;
                        Unit unit = Unit.f62964a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            c2540f.f23252d = null;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
