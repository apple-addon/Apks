package O4;

import K.L0;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: renamed from: O4.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1808s implements androidx.lifecycle.C, g0, InterfaceC2919q, p218k5.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R4.e f14720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public G f14721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f14722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbstractC2922u.b f14723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final P f14724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f14725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f14726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final R4.c f14727h = new R4.c(this);

    /* JADX INFO: renamed from: O4.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static C1808s a(R4.e eVar, G destination, Bundle bundle, AbstractC2922u.b hostLifecycleState, P p8) {
            String string = UUID.randomUUID().toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            kotlin.jvm.internal.l.g(destination, "destination");
            kotlin.jvm.internal.l.g(hostLifecycleState, "hostLifecycleState");
            return new C1808s(eVar, destination, bundle, hostLifecycleState, p8, string, null);
        }
    }

    public C1808s(R4.e eVar, G g10, Bundle bundle, AbstractC2922u.b bVar, P p8, String str, Bundle bundle2) {
        this.f14720a = eVar;
        this.f14721b = g10;
        this.f14722c = bundle;
        this.f14723d = bVar;
        this.f14724e = p8;
        this.f14725f = str;
        this.f14726g = bundle2;
        p020ai.l.b(new L0(this, 1));
    }

    public final void a(AbstractC2922u.b value) {
        kotlin.jvm.internal.l.g(value, "value");
        R4.c cVar = this.f14727h;
        cVar.getClass();
        cVar.f16859k = value;
        cVar.b();
    }

    public final boolean equals(Object obj) {
        Set<String> setKeySet;
        if (obj != null && (obj instanceof C1808s)) {
            C1808s c1808s = (C1808s) obj;
            if (kotlin.jvm.internal.l.c(this.f14725f, c1808s.f14725f) && kotlin.jvm.internal.l.c(this.f14721b, c1808s.f14721b) && kotlin.jvm.internal.l.c(this.f14727h.f16858j, c1808s.f14727h.f16858j) && kotlin.jvm.internal.l.c(getSavedStateRegistry(), c1808s.getSavedStateRegistry())) {
                Bundle bundle = this.f14722c;
                Bundle bundle2 = c1808s.f14722c;
                if (kotlin.jvm.internal.l.c(bundle, bundle2)) {
                    return true;
                }
                if (bundle != null && (setKeySet = bundle.keySet()) != null) {
                    Set<String> set = setKeySet;
                    if ((set instanceof Collection) && set.isEmpty()) {
                        return true;
                    }
                    for (String str : set) {
                        if (!kotlin.jvm.internal.l.c(bundle.get(str), bundle2 != null ? bundle2.get(str) : null)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    @Override // androidx.lifecycle.InterfaceC2919q
    public final p374s3.a getDefaultViewModelCreationExtras() {
        Application application;
        R4.c cVar = this.f14727h;
        cVar.getClass();
        p374s3.d dVar = new p374s3.d((Object) null);
        androidx.lifecycle.U.b bVar = androidx.lifecycle.U.f31500a;
        LinkedHashMap linkedHashMap = dVar.f75176a;
        C1808s c1808s = cVar.f16849a;
        linkedHashMap.put(bVar, c1808s);
        linkedHashMap.put(androidx.lifecycle.U.f31501b, c1808s);
        Bundle bundleA = cVar.a();
        if (bundleA != null) {
            linkedHashMap.put(androidx.lifecycle.U.f31502c, bundleA);
        }
        R4.e eVar = this.f14720a;
        if (eVar != null) {
            Context applicationContext = eVar.f16866a.getApplicationContext();
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
            } else {
                application = null;
            }
        } else {
            application = null;
        }
        Application application2 = application != null ? application : null;
        if (application2 != null) {
            linkedHashMap.put(e0.a.f31553d, application2);
        }
        return dVar;
    }

    @Override // androidx.lifecycle.InterfaceC2919q
    public final e0.c getDefaultViewModelProviderFactory() {
        return this.f14727h.l;
    }

    @Override // androidx.lifecycle.C
    public final AbstractC2922u getLifecycle() {
        return this.f14727h.f16858j;
    }

    @Override // p218k5.e
    public final p218k5.c getSavedStateRegistry() {
        return this.f14727h.f16856h.f61877b;
    }

    @Override // androidx.lifecycle.g0
    public final f0 getViewModelStore() {
        R4.c cVar = this.f14727h;
        if (!cVar.f16857i) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (cVar.f16858j.f31431d == AbstractC2922u.b.DESTROYED) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
        }
        P p8 = cVar.f16853e;
        if (p8 != null) {
            return p8.getViewModelStore(cVar.f16854f);
        }
        throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
    }

    public final int hashCode() {
        Set<String> setKeySet;
        int iHashCode = this.f14721b.hashCode() + (this.f14725f.hashCode() * 31);
        Bundle bundle = this.f14722c;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i10 = iHashCode * 31;
                Object obj = bundle.get((String) it.next());
                iHashCode = i10 + (obj != null ? obj.hashCode() : 0);
            }
        }
        return getSavedStateRegistry().hashCode() + ((this.f14727h.f16858j.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return this.f14727h.toString();
    }
}
