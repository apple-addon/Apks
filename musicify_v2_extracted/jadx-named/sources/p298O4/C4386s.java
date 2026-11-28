package p298O4;

import ai.C8535l;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9150U;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.C19981l;
import p212K.C2964L0;
import p361R4.C5006c;
import p361R4.C5008e;
import p728k5.C19677c;
import p728k5.InterfaceC19679e;
import p865s3.AbstractC23015a;
import p865s3.C23018d;

/* JADX INFO: renamed from: O4.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4386s implements InterfaceC9131C, InterfaceC9169g0, InterfaceC9183q, InterfaceC19679e {

    /* JADX INFO: renamed from: a */
    public final C5008e f14908a;

    /* JADX INFO: renamed from: b */
    public C4350G f14909b;

    /* JADX INFO: renamed from: c */
    public final Bundle f14910c;

    /* JADX INFO: renamed from: d */
    public AbstractC9187u.b f14911d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC4359P f14912e;

    /* JADX INFO: renamed from: f */
    public final String f14913f;

    /* JADX INFO: renamed from: g */
    public final Bundle f14914g;

    /* JADX INFO: renamed from: h */
    public final C5006c f14915h = new C5006c(this);

    /* JADX INFO: renamed from: O4.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C4386s m6715a(C5008e c5008e, C4350G destination, Bundle bundle, AbstractC9187u.b hostLifecycleState, InterfaceC4359P interfaceC4359P) {
            String string = UUID.randomUUID().toString();
            C19981l.m26524f(string, "toString(...)");
            C19981l.m26525g(destination, "destination");
            C19981l.m26525g(hostLifecycleState, "hostLifecycleState");
            return new C4386s(c5008e, destination, bundle, hostLifecycleState, interfaceC4359P, string, null);
        }
    }

    public C4386s(C5008e c5008e, C4350G c4350g, Bundle bundle, AbstractC9187u.b bVar, InterfaceC4359P interfaceC4359P, String str, Bundle bundle2) {
        this.f14908a = c5008e;
        this.f14909b = c4350g;
        this.f14910c = bundle;
        this.f14911d = bVar;
        this.f14912e = interfaceC4359P;
        this.f14913f = str;
        this.f14914g = bundle2;
        C8535l.m11031b(new C2964L0(this, 1));
    }

    /* JADX INFO: renamed from: a */
    public final void m6714a(AbstractC9187u.b value) {
        C19981l.m26525g(value, "value");
        C5006c c5006c = this.f14915h;
        c5006c.getClass();
        c5006c.f17072k = value;
        c5006c.m7300b();
    }

    public final boolean equals(Object obj) {
        Set<String> setKeySet;
        if (obj != null && (obj instanceof C4386s)) {
            C4386s c4386s = (C4386s) obj;
            if (C19981l.m26521c(this.f14913f, c4386s.f14913f) && C19981l.m26521c(this.f14909b, c4386s.f14909b) && C19981l.m26521c(this.f14915h.f17071j, c4386s.f14915h.f17071j) && C19981l.m26521c(getSavedStateRegistry(), c4386s.getSavedStateRegistry())) {
                Bundle bundle = this.f14910c;
                Bundle bundle2 = c4386s.f14910c;
                if (C19981l.m26521c(bundle, bundle2)) {
                    return true;
                }
                if (bundle != null && (setKeySet = bundle.keySet()) != null) {
                    Set<String> set = setKeySet;
                    if ((set instanceof Collection) && set.isEmpty()) {
                        return true;
                    }
                    for (String str : set) {
                        if (!C19981l.m26521c(bundle.get(str), bundle2 != null ? bundle2.get(str) : null)) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0035  */
    @Override // androidx.lifecycle.InterfaceC9183q
    public final AbstractC23015a getDefaultViewModelCreationExtras() {
        Application application;
        C5006c c5006c = this.f14915h;
        c5006c.getClass();
        C23018d c23018d = new C23018d((Object) null);
        C9150U.b bVar = C9150U.f31965a;
        LinkedHashMap linkedHashMap = c23018d.f76902a;
        C4386s c4386s = c5006c.f17062a;
        linkedHashMap.put(bVar, c4386s);
        linkedHashMap.put(C9150U.f31966b, c4386s);
        Bundle bundleM7299a = c5006c.m7299a();
        if (bundleM7299a != null) {
            linkedHashMap.put(C9150U.f31967c, bundleM7299a);
        }
        C5008e c5008e = this.f14908a;
        if (c5008e != null) {
            Context applicationContext = c5008e.f17080a.getApplicationContext();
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
            linkedHashMap.put(C9165e0.a.f32018d, application2);
        }
        return c23018d;
    }

    @Override // androidx.lifecycle.InterfaceC9183q
    public final C9165e0.c getDefaultViewModelProviderFactory() {
        return this.f14915h.f17073l;
    }

    @Override // androidx.lifecycle.InterfaceC9131C
    public final AbstractC9187u getLifecycle() {
        return this.f14915h.f17071j;
    }

    @Override // p728k5.InterfaceC19679e
    public final C19677c getSavedStateRegistry() {
        return this.f14915h.f17069h.f63481b;
    }

    @Override // androidx.lifecycle.InterfaceC9169g0
    public final C9167f0 getViewModelStore() {
        C5006c c5006c = this.f14915h;
        if (!c5006c.f17070i) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (c5006c.f17071j.f31896d == AbstractC9187u.b.DESTROYED) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
        }
        InterfaceC4359P interfaceC4359P = c5006c.f17066e;
        if (interfaceC4359P != null) {
            return interfaceC4359P.getViewModelStore(c5006c.f17067f);
        }
        throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
    }

    public final int hashCode() {
        Set<String> setKeySet;
        int iHashCode = this.f14909b.hashCode() + (this.f14913f.hashCode() * 31);
        Bundle bundle = this.f14910c;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i10 = iHashCode * 31;
                Object obj = bundle.get((String) it.next());
                iHashCode = i10 + (obj != null ? obj.hashCode() : 0);
            }
        }
        return getSavedStateRegistry().hashCode() + ((this.f14915h.f17071j.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return this.f14915h.toString();
    }
}
