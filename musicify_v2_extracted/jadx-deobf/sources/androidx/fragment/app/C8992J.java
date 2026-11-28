package androidx.fragment.app;

import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.fragment.app.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8992J extends AbstractC9159b0 {

    /* JADX INFO: renamed from: g */
    public static final a f31397g = new a();

    /* JADX INFO: renamed from: d */
    public final boolean f31401d;

    /* JADX INFO: renamed from: a */
    public final HashMap<String, ComponentCallbacksC9028o> f31398a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    public final HashMap<String, C8992J> f31399b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    public final HashMap<String, C9167f0> f31400c = new HashMap<>();

    /* JADX INFO: renamed from: e */
    public boolean f31402e = false;

    /* JADX INFO: renamed from: f */
    public boolean f31403f = false;

    /* JADX INFO: renamed from: androidx.fragment.app.J$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements C9165e0.c {
        @Override // androidx.lifecycle.C9165e0.c
        /* JADX INFO: renamed from: a */
        public final <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
            return new C8992J(true);
        }
    }

    public C8992J(boolean z10) {
        this.f31401d = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m12231a(ComponentCallbacksC9028o componentCallbacksC9028o) {
        if (this.f31403f) {
            AbstractC8989G.m12151M(2);
            return;
        }
        HashMap<String, ComponentCallbacksC9028o> map = this.f31398a;
        if (map.containsKey(componentCallbacksC9028o.mWho)) {
            return;
        }
        map.put(componentCallbacksC9028o.mWho, componentCallbacksC9028o);
        if (AbstractC8989G.m12151M(2)) {
            componentCallbacksC9028o.toString();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m12232b(String str, boolean z10) {
        HashMap<String, C8992J> map = this.f31399b;
        C8992J c8992j = map.get(str);
        if (c8992j != null) {
            if (z10) {
                ArrayList<String> arrayList = new ArrayList();
                arrayList.addAll(c8992j.f31399b.keySet());
                for (String str2 : arrayList) {
                    AbstractC8989G.m12151M(3);
                    c8992j.m12232b(str2, true);
                }
            }
            c8992j.onCleared();
            map.remove(str);
        }
        HashMap<String, C9167f0> map2 = this.f31400c;
        C9167f0 c9167f0 = map2.get(str);
        if (c9167f0 != null) {
            c9167f0.m12816a();
            map2.remove(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m12233c(ComponentCallbacksC9028o componentCallbacksC9028o) {
        if (this.f31403f) {
            AbstractC8989G.m12151M(2);
        } else {
            if (this.f31398a.remove(componentCallbacksC9028o.mWho) == null || !AbstractC8989G.m12151M(2)) {
                return;
            }
            componentCallbacksC9028o.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8992J.class == obj.getClass()) {
            C8992J c8992j = (C8992J) obj;
            if (this.f31398a.equals(c8992j.f31398a) && this.f31399b.equals(c8992j.f31399b) && this.f31400c.equals(c8992j.f31400c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f31400c.hashCode() + ((this.f31399b.hashCode() + (this.f31398a.hashCode() * 31)) * 31);
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public final void onCleared() {
        if (AbstractC8989G.m12151M(3)) {
            toString();
        }
        this.f31402e = true;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator<ComponentCallbacksC9028o> it = this.f31398a.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator<String> it2 = this.f31399b.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator<String> it3 = this.f31400c.keySet().iterator();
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
