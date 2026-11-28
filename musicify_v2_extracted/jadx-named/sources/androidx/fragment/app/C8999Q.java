package androidx.fragment.app;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: androidx.fragment.app.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8999Q {

    /* JADX INFO: renamed from: a */
    public final ArrayList<ComponentCallbacksC9028o> f31435a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public final HashMap<String, C8997O> f31436b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    public final HashMap<String, Bundle> f31437c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    public C8992J f31438d;

    /* JADX INFO: renamed from: a */
    public final void m12257a(ComponentCallbacksC9028o componentCallbacksC9028o) {
        if (this.f31435a.contains(componentCallbacksC9028o)) {
            throw new IllegalStateException("Fragment already added: " + componentCallbacksC9028o);
        }
        synchronized (this.f31435a) {
            this.f31435a.add(componentCallbacksC9028o);
        }
        componentCallbacksC9028o.mAdded = true;
    }

    /* JADX INFO: renamed from: b */
    public final ComponentCallbacksC9028o m12258b(String str) {
        C8997O c8997o = this.f31436b.get(str);
        if (c8997o != null) {
            return c8997o.f31424c;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final ComponentCallbacksC9028o m12259c(String str) {
        ComponentCallbacksC9028o componentCallbacksC9028oFindFragmentByWho;
        for (C8997O c8997o : this.f31436b.values()) {
            if (c8997o != null && (componentCallbacksC9028oFindFragmentByWho = c8997o.f31424c.findFragmentByWho(str)) != null) {
                return componentCallbacksC9028oFindFragmentByWho;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList m12260d() {
        ArrayList arrayList = new ArrayList();
        for (C8997O c8997o : this.f31436b.values()) {
            if (c8997o != null) {
                arrayList.add(c8997o);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList m12261e() {
        ArrayList arrayList = new ArrayList();
        for (C8997O c8997o : this.f31436b.values()) {
            if (c8997o != null) {
                arrayList.add(c8997o.f31424c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final List<ComponentCallbacksC9028o> m12262f() {
        ArrayList arrayList;
        if (this.f31435a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f31435a) {
            arrayList = new ArrayList(this.f31435a);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public final void m12263g(C8997O c8997o) {
        ComponentCallbacksC9028o componentCallbacksC9028o = c8997o.f31424c;
        String str = componentCallbacksC9028o.mWho;
        HashMap<String, C8997O> map = this.f31436b;
        if (map.get(str) != null) {
            return;
        }
        map.put(componentCallbacksC9028o.mWho, c8997o);
        if (componentCallbacksC9028o.mRetainInstanceChangedWhileDetached) {
            if (componentCallbacksC9028o.mRetainInstance) {
                this.f31438d.m12231a(componentCallbacksC9028o);
            } else {
                this.f31438d.m12233c(componentCallbacksC9028o);
            }
            componentCallbacksC9028o.mRetainInstanceChangedWhileDetached = false;
        }
        if (AbstractC8989G.m12151M(2)) {
            componentCallbacksC9028o.toString();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m12264h(C8997O c8997o) {
        ComponentCallbacksC9028o componentCallbacksC9028o = c8997o.f31424c;
        if (componentCallbacksC9028o.mRetainInstance) {
            this.f31438d.m12233c(componentCallbacksC9028o);
        }
        HashMap<String, C8997O> map = this.f31436b;
        if (map.get(componentCallbacksC9028o.mWho) == c8997o && map.put(componentCallbacksC9028o.mWho, null) != null && AbstractC8989G.m12151M(2)) {
            componentCallbacksC9028o.toString();
        }
    }

    /* JADX INFO: renamed from: i */
    public final Bundle m12265i(String str, Bundle bundle) {
        HashMap<String, Bundle> map = this.f31437c;
        return bundle != null ? map.put(str, bundle) : map.remove(str);
    }
}
