package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8978A {

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArrayList<a> f31305a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b */
    public final AbstractC8989G f31306b;

    /* JADX INFO: renamed from: androidx.fragment.app.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final AbstractC8989G.m f31307a;

        /* JADX INFO: renamed from: b */
        public final boolean f31308b;

        public a(AbstractC8989G.m mVar, boolean z10) {
            this.f31307a = mVar;
            this.f31308b = z10;
        }
    }

    public C8978A(AbstractC8989G abstractC8989G) {
        this.f31306b = abstractC8989G;
    }

    /* JADX INFO: renamed from: a */
    public final void m12132a(ComponentCallbacksC9028o componentCallbacksC9028o, Bundle bundle, boolean z10) {
        ComponentCallbacksC9028o componentCallbacksC9028o2 = this.f31306b.f31361x;
        if (componentCallbacksC9028o2 != null) {
            componentCallbacksC9028o2.getParentFragmentManager().f31351n.m12132a(componentCallbacksC9028o, bundle, true);
        }
        for (a aVar : this.f31305a) {
            if (!z10 || aVar.f31308b) {
                aVar.f31307a.mo12222a(componentCallbacksC9028o);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m12133b(ComponentCallbacksC9028o componentCallbacksC9028o, boolean z10) {
        AbstractC8989G abstractC8989G = this.f31306b;
        ActivityC9033t activityC9033t = abstractC8989G.f31359v.f31623b;
        ComponentCallbacksC9028o componentCallbacksC9028o2 = abstractC8989G.f31361x;
        if (componentCallbacksC9028o2 != null) {
            componentCallbacksC9028o2.getParentFragmentManager().f31351n.m12133b(componentCallbacksC9028o, true);
        }
        for (a aVar : this.f31305a) {
            if (!z10 || aVar.f31308b) {
                aVar.f31307a.getClass();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m12134c(ComponentCallbacksC9028o componentCallbacksC9028o, Bundle bundle, boolean z10) {
        ComponentCallbacksC9028o componentCallbacksC9028o2 = this.f31306b.f31361x;
        if (componentCallbacksC9028o2 != null) {
            componentCallbacksC9028o2.getParentFragmentManager().f31351n.m12134c(componentCallbacksC9028o, bundle, true);
        }
        for (a aVar : this.f31305a) {
            if (!z10 || aVar.f31308b) {
                aVar.f31307a.mo12223b(componentCallbacksC9028o);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m12135d(ComponentCallbacksC9028o componentCallbacksC9028o, boolean z10) {
        ComponentCallbacksC9028o componentCallbacksC9028o2 = this.f31306b.f31361x;
        if (componentCallbacksC9028o2 != null) {
            componentCallbacksC9028o2.getParentFragmentManager().f31351n.m12135d(componentCallbacksC9028o, true);
        }
        for (a aVar : this.f31305a) {
            if (!z10 || aVar.f31308b) {
                aVar.f31307a.mo12224c(componentCallbacksC9028o);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m12136e(ComponentCallbacksC9028o componentCallbacksC9028o, boolean z10) {
        ComponentCallbacksC9028o componentCallbacksC9028o2 = this.f31306b.f31361x;
        if (componentCallbacksC9028o2 != null) {
            componentCallbacksC9028o2.getParentFragmentManager().f31351n.m12136e(componentCallbacksC9028o, true);
        }
        for (a aVar : this.f31305a) {
            if (!z10 || aVar.f31308b) {
                aVar.f31307a.getClass();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m12137f(ComponentCallbacksC9028o componentCallbacksC9028o, boolean z10) {
        ComponentCallbacksC9028o componentCallbacksC9028o2 = this.f31306b.f31361x;
        if (componentCallbacksC9028o2 != null) {
            componentCallbacksC9028o2.getParentFragmentManager().f31351n.m12137f(componentCallbacksC9028o, true);
        }
        for (a aVar : this.f31305a) {
            if (!z10 || aVar.f31308b) {
                aVar.f31307a.getClass();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m12138g(ComponentCallbacksC9028o componentCallbacksC9028o, boolean z10) {
        AbstractC8989G abstractC8989G = this.f31306b;
        ActivityC9033t activityC9033t = abstractC8989G.f31359v.f31623b;
        ComponentCallbacksC9028o componentCallbacksC9028o2 = abstractC8989G.f31361x;
        if (componentCallbacksC9028o2 != null) {
            componentCallbacksC9028o2.getParentFragmentManager().f31351n.m12138g(componentCallbacksC9028o, true);
        }
        for (a aVar : this.f31305a) {
            if (!z10 || aVar.f31308b) {
                aVar.f31307a.getClass();
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m12139h(boolean z10) {
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31306b.f31361x;
        if (componentCallbacksC9028o != null) {
            componentCallbacksC9028o.getParentFragmentManager().f31351n.m12139h(true);
        }
        for (a aVar : this.f31305a) {
            if (!z10 || aVar.f31308b) {
                aVar.f31307a.getClass();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m12140i(ComponentCallbacksC9028o componentCallbacksC9028o, boolean z10) {
        ComponentCallbacksC9028o componentCallbacksC9028o2 = this.f31306b.f31361x;
        if (componentCallbacksC9028o2 != null) {
            componentCallbacksC9028o2.getParentFragmentManager().f31351n.m12140i(componentCallbacksC9028o, true);
        }
        for (a aVar : this.f31305a) {
            if (!z10 || aVar.f31308b) {
                aVar.f31307a.getClass();
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m12141j(ComponentCallbacksC9028o componentCallbacksC9028o, Bundle bundle, boolean z10) {
        ComponentCallbacksC9028o componentCallbacksC9028o2 = this.f31306b.f31361x;
        if (componentCallbacksC9028o2 != null) {
            componentCallbacksC9028o2.getParentFragmentManager().f31351n.m12141j(componentCallbacksC9028o, bundle, true);
        }
        for (a aVar : this.f31305a) {
            if (!z10 || aVar.f31308b) {
                aVar.f31307a.mo12225d(componentCallbacksC9028o, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m12142k(ComponentCallbacksC9028o componentCallbacksC9028o, boolean z10) {
        ComponentCallbacksC9028o componentCallbacksC9028o2 = this.f31306b.f31361x;
        if (componentCallbacksC9028o2 != null) {
            componentCallbacksC9028o2.getParentFragmentManager().f31351n.m12142k(componentCallbacksC9028o, true);
        }
        for (a aVar : this.f31305a) {
            if (!z10 || aVar.f31308b) {
                aVar.f31307a.mo7031e(componentCallbacksC9028o);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m12143l(ComponentCallbacksC9028o componentCallbacksC9028o, boolean z10) {
        ComponentCallbacksC9028o componentCallbacksC9028o2 = this.f31306b.f31361x;
        if (componentCallbacksC9028o2 != null) {
            componentCallbacksC9028o2.getParentFragmentManager().f31351n.m12143l(componentCallbacksC9028o, true);
        }
        for (a aVar : this.f31305a) {
            if (!z10 || aVar.f31308b) {
                aVar.f31307a.mo12226f(componentCallbacksC9028o);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m12144m(ComponentCallbacksC9028o componentCallbacksC9028o, View view, Bundle bundle, boolean z10) {
        AbstractC8989G abstractC8989G = this.f31306b;
        ComponentCallbacksC9028o componentCallbacksC9028o2 = abstractC8989G.f31361x;
        if (componentCallbacksC9028o2 != null) {
            componentCallbacksC9028o2.getParentFragmentManager().f31351n.m12144m(componentCallbacksC9028o, view, bundle, true);
        }
        for (a aVar : this.f31305a) {
            if (!z10 || aVar.f31308b) {
                aVar.f31307a.mo214g(abstractC8989G, componentCallbacksC9028o, view, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m12145n(ComponentCallbacksC9028o componentCallbacksC9028o, boolean z10) {
        ComponentCallbacksC9028o componentCallbacksC9028o2 = this.f31306b.f31361x;
        if (componentCallbacksC9028o2 != null) {
            componentCallbacksC9028o2.getParentFragmentManager().f31351n.m12145n(componentCallbacksC9028o, true);
        }
        for (a aVar : this.f31305a) {
            if (!z10 || aVar.f31308b) {
                aVar.f31307a.mo12227h(componentCallbacksC9028o);
            }
        }
    }
}
