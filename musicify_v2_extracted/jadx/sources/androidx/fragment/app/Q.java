package androidx.fragment.app;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<ComponentCallbacksC2867o> f30975a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, O> f30976b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, Bundle> f30977c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public J f30978d;

    public final void a(ComponentCallbacksC2867o componentCallbacksC2867o) {
        if (this.f30975a.contains(componentCallbacksC2867o)) {
            throw new IllegalStateException("Fragment already added: " + componentCallbacksC2867o);
        }
        synchronized (this.f30975a) {
            this.f30975a.add(componentCallbacksC2867o);
        }
        componentCallbacksC2867o.mAdded = true;
    }

    public final ComponentCallbacksC2867o b(String str) {
        O o10 = this.f30976b.get(str);
        if (o10 != null) {
            return o10.f30964c;
        }
        return null;
    }

    public final ComponentCallbacksC2867o c(String str) {
        ComponentCallbacksC2867o componentCallbacksC2867oFindFragmentByWho;
        for (O o10 : this.f30976b.values()) {
            if (o10 != null && (componentCallbacksC2867oFindFragmentByWho = o10.f30964c.findFragmentByWho(str)) != null) {
                return componentCallbacksC2867oFindFragmentByWho;
            }
        }
        return null;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        for (O o10 : this.f30976b.values()) {
            if (o10 != null) {
                arrayList.add(o10);
            }
        }
        return arrayList;
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (O o10 : this.f30976b.values()) {
            if (o10 != null) {
                arrayList.add(o10.f30964c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List<ComponentCallbacksC2867o> f() {
        ArrayList arrayList;
        if (this.f30975a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f30975a) {
            arrayList = new ArrayList(this.f30975a);
        }
        return arrayList;
    }

    public final void g(O o10) {
        ComponentCallbacksC2867o componentCallbacksC2867o = o10.f30964c;
        String str = componentCallbacksC2867o.mWho;
        HashMap<String, O> map = this.f30976b;
        if (map.get(str) != null) {
            return;
        }
        map.put(componentCallbacksC2867o.mWho, o10);
        if (componentCallbacksC2867o.mRetainInstanceChangedWhileDetached) {
            if (componentCallbacksC2867o.mRetainInstance) {
                this.f30978d.a(componentCallbacksC2867o);
            } else {
                this.f30978d.c(componentCallbacksC2867o);
            }
            componentCallbacksC2867o.mRetainInstanceChangedWhileDetached = false;
        }
        if (G.M(2)) {
            componentCallbacksC2867o.toString();
        }
    }

    public final void h(O o10) {
        ComponentCallbacksC2867o componentCallbacksC2867o = o10.f30964c;
        if (componentCallbacksC2867o.mRetainInstance) {
            this.f30978d.c(componentCallbacksC2867o);
        }
        HashMap<String, O> map = this.f30976b;
        if (map.get(componentCallbacksC2867o.mWho) == o10 && map.put(componentCallbacksC2867o.mWho, null) != null && G.M(2)) {
            componentCallbacksC2867o.toString();
        }
    }

    public final Bundle i(String str, Bundle bundle) {
        HashMap<String, Bundle> map = this.f30977c;
        return bundle != null ? map.put(str, bundle) : map.remove(str);
    }
}
