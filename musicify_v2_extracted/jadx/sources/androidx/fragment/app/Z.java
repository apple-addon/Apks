package androidx.fragment.app;

import I.C1273x0;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.g0;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z implements InterfaceC2919q, p218k5.e, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ComponentCallbacksC2867o f31021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.f0 f31022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RunnableC2866n f31023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.lifecycle.e0.c f31024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.lifecycle.D f31025e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p218k5.d f31026f = null;

    public Z(ComponentCallbacksC2867o componentCallbacksC2867o, androidx.lifecycle.f0 f0Var, RunnableC2866n runnableC2866n) {
        this.f31021a = componentCallbacksC2867o;
        this.f31022b = f0Var;
        this.f31023c = runnableC2866n;
    }

    public final void a(AbstractC2922u.a aVar) {
        this.f31025e.g(aVar);
    }

    public final void b() {
        if (this.f31025e == null) {
            this.f31025e = new androidx.lifecycle.D(this);
            p256m5.b bVar = new p256m5.b(this, new C1273x0(this, 9));
            this.f31026f = new p218k5.d(bVar);
            bVar.a();
            this.f31023c.run();
        }
    }

    @Override // androidx.lifecycle.InterfaceC2919q
    public final p374s3.a getDefaultViewModelCreationExtras() {
        Application application;
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f31021a;
        Context applicationContext = componentCallbacksC2867o.requireContext().getApplicationContext();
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
        p374s3.d dVar = new p374s3.d((Object) null);
        LinkedHashMap linkedHashMap = dVar.f75176a;
        if (application != null) {
            linkedHashMap.put(androidx.lifecycle.e0.a.f31553d, application);
        }
        linkedHashMap.put(androidx.lifecycle.U.f31500a, componentCallbacksC2867o);
        linkedHashMap.put(androidx.lifecycle.U.f31501b, this);
        if (componentCallbacksC2867o.getArguments() != null) {
            linkedHashMap.put(androidx.lifecycle.U.f31502c, componentCallbacksC2867o.getArguments());
        }
        return dVar;
    }

    @Override // androidx.lifecycle.InterfaceC2919q
    public final androidx.lifecycle.e0.c getDefaultViewModelProviderFactory() {
        Application application;
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f31021a;
        androidx.lifecycle.e0.c defaultViewModelProviderFactory = componentCallbacksC2867o.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(componentCallbacksC2867o.mDefaultFactory)) {
            this.f31024d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f31024d == null) {
            Context applicationContext = componentCallbacksC2867o.requireContext().getApplicationContext();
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
            this.f31024d = new androidx.lifecycle.W(application, componentCallbacksC2867o, componentCallbacksC2867o.getArguments());
        }
        return this.f31024d;
    }

    @Override // androidx.lifecycle.C
    public final AbstractC2922u getLifecycle() {
        b();
        return this.f31025e;
    }

    @Override // p218k5.e
    public final p218k5.c getSavedStateRegistry() {
        b();
        return this.f31026f.f61877b;
    }

    @Override // androidx.lifecycle.g0
    public final androidx.lifecycle.f0 getViewModelStore() {
        b();
        return this.f31022b;
    }
}
