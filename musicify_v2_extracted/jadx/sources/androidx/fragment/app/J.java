package androidx.fragment.app;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J extends androidx.lifecycle.b0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f30938g = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f30942d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, ComponentCallbacksC2867o> f30939a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, J> f30940b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, androidx.lifecycle.f0> f30941c = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f30943e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30944f = false;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements androidx.lifecycle.e0.c {
        @Override // androidx.lifecycle.e0.c
        public final <T extends androidx.lifecycle.b0> T a(Class<T> cls) {
            return new J(true);
        }
    }

    public J(boolean z10) {
        this.f30942d = z10;
    }

    public final void a(ComponentCallbacksC2867o componentCallbacksC2867o) {
        if (this.f30944f) {
            G.M(2);
            return;
        }
        HashMap<String, ComponentCallbacksC2867o> map = this.f30939a;
        if (map.containsKey(componentCallbacksC2867o.mWho)) {
            return;
        }
        map.put(componentCallbacksC2867o.mWho, componentCallbacksC2867o);
        if (G.M(2)) {
            componentCallbacksC2867o.toString();
        }
    }

    public final void b(String str, boolean z10) {
        HashMap<String, J> map = this.f30940b;
        J j10 = map.get(str);
        if (j10 != null) {
            if (z10) {
                ArrayList<String> arrayList = new ArrayList();
                arrayList.addAll(j10.f30940b.keySet());
                for (String str2 : arrayList) {
                    G.M(3);
                    j10.b(str2, true);
                }
            }
            j10.onCleared();
            map.remove(str);
        }
        HashMap<String, androidx.lifecycle.f0> map2 = this.f30941c;
        androidx.lifecycle.f0 f0Var = map2.get(str);
        if (f0Var != null) {
            f0Var.a();
            map2.remove(str);
        }
    }

    public final void c(ComponentCallbacksC2867o componentCallbacksC2867o) {
        if (this.f30944f) {
            G.M(2);
        } else {
            if (this.f30939a.remove(componentCallbacksC2867o.mWho) == null || !G.M(2)) {
                return;
            }
            componentCallbacksC2867o.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && J.class == obj.getClass()) {
            J j10 = (J) obj;
            if (this.f30939a.equals(j10.f30939a) && this.f30940b.equals(j10.f30940b) && this.f30941c.equals(j10.f30941c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f30941c.hashCode() + ((this.f30940b.hashCode() + (this.f30939a.hashCode() * 31)) * 31);
    }

    @Override // androidx.lifecycle.b0
    public final void onCleared() {
        if (G.M(3)) {
            toString();
        }
        this.f30943e = true;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator<ComponentCallbacksC2867o> it = this.f30939a.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator<String> it2 = this.f30940b.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator<String> it3 = this.f30941c.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append(it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
