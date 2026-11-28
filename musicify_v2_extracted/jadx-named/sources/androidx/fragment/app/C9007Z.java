package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9134D;
import androidx.lifecycle.C9150U;
import androidx.lifecycle.C9152W;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import java.util.LinkedHashMap;
import p170I.C2162x0;
import p728k5.C19677c;
import p728k5.C19678d;
import p728k5.InterfaceC19679e;
import p761m5.C20577b;
import p865s3.AbstractC23015a;
import p865s3.C23018d;

/* JADX INFO: renamed from: androidx.fragment.app.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9007Z implements InterfaceC9183q, InterfaceC19679e, InterfaceC9169g0 {

    /* JADX INFO: renamed from: a */
    public final ComponentCallbacksC9028o f31482a;

    /* JADX INFO: renamed from: b */
    public final C9167f0 f31483b;

    /* JADX INFO: renamed from: c */
    public final RunnableC9027n f31484c;

    /* JADX INFO: renamed from: d */
    public C9165e0.c f31485d;

    /* JADX INFO: renamed from: e */
    public C9134D f31486e = null;

    /* JADX INFO: renamed from: f */
    public C19678d f31487f = null;

    public C9007Z(ComponentCallbacksC9028o componentCallbacksC9028o, C9167f0 c9167f0, RunnableC9027n runnableC9027n) {
        this.f31482a = componentCallbacksC9028o;
        this.f31483b = c9167f0;
        this.f31484c = runnableC9027n;
    }

    /* JADX INFO: renamed from: a */
    public final void m12294a(AbstractC9187u.a aVar) {
        this.f31486e.m12775g(aVar);
    }

    /* JADX INFO: renamed from: b */
    public final void m12295b() {
        if (this.f31486e == null) {
            this.f31486e = new C9134D(this);
            C20577b c20577b = new C20577b(this, new C2162x0(this, 9));
            this.f31487f = new C19678d(c20577b);
            c20577b.m27123a();
            this.f31484c.run();
        }
    }

    @Override // androidx.lifecycle.InterfaceC9183q
    public final AbstractC23015a getDefaultViewModelCreationExtras() {
        Application application;
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31482a;
        Context applicationContext = componentCallbacksC9028o.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        C23018d c23018d = new C23018d((Object) null);
        LinkedHashMap linkedHashMap = c23018d.f76902a;
        if (application != null) {
            linkedHashMap.put(C9165e0.a.f32018d, application);
        }
        linkedHashMap.put(C9150U.f31965a, componentCallbacksC9028o);
        linkedHashMap.put(C9150U.f31966b, this);
        if (componentCallbacksC9028o.getArguments() != null) {
            linkedHashMap.put(C9150U.f31967c, componentCallbacksC9028o.getArguments());
        }
        return c23018d;
    }

    @Override // androidx.lifecycle.InterfaceC9183q
    public final C9165e0.c getDefaultViewModelProviderFactory() {
        Application application;
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f31482a;
        C9165e0.c defaultViewModelProviderFactory = componentCallbacksC9028o.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(componentCallbacksC9028o.mDefaultFactory)) {
            this.f31485d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f31485d == null) {
            Context applicationContext = componentCallbacksC9028o.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            this.f31485d = new C9152W(application, componentCallbacksC9028o, componentCallbacksC9028o.getArguments());
        }
        return this.f31485d;
    }

    @Override // androidx.lifecycle.InterfaceC9131C
    public final AbstractC9187u getLifecycle() {
        m12295b();
        return this.f31486e;
    }

    @Override // p728k5.InterfaceC19679e
    public final C19677c getSavedStateRegistry() {
        m12295b();
        return this.f31487f.f63481b;
    }

    @Override // androidx.lifecycle.InterfaceC9169g0
    public final C9167f0 getViewModelStore() {
        m12295b();
        return this.f31483b;
    }
}
