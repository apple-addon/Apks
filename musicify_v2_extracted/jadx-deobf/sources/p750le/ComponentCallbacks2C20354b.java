package p750le;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: le.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ComponentCallbacks2C20354b implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: e */
    public static final ComponentCallbacks2C20354b f66031e = new ComponentCallbacks2C20354b();

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f66032a = new AtomicBoolean();

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f66033b = new AtomicBoolean();

    /* JADX INFO: renamed from: c */
    public final ArrayList f66034c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public boolean f66035d = false;

    /* JADX INFO: renamed from: le.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo26421a(boolean z10);
    }

    /* JADX INFO: renamed from: a */
    public static void m26815a(Application application) {
        ComponentCallbacks2C20354b componentCallbacks2C20354b = f66031e;
        synchronized (componentCallbacks2C20354b) {
            try {
                if (!componentCallbacks2C20354b.f66035d) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C20354b);
                    application.registerComponentCallbacks(componentCallbacks2C20354b);
                    componentCallbacks2C20354b.f66035d = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m26816b(boolean z10) {
        synchronized (f66031e) {
            try {
                Iterator it = this.f66034c.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).mo26421a(z10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f66033b;
        boolean zCompareAndSet = this.f66032a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            m26816b(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.f66033b;
        boolean zCompareAndSet = this.f66032a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            m26816b(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        if (i10 == 20 && this.f66032a.compareAndSet(false, true)) {
            this.f66033b.set(true);
            m26816b(true);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
