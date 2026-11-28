package Uf;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class e0<K, V1, V2> extends AbstractC2484j<K, V2> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Z<K, V1> f22775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final X f22776f;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Y.b<K, Collection<V1>, Collection<V2>> {
        public a() {
        }

        @Override // Uf.Y.b
        public final Object a(Object obj, Object obj2) {
            d0 d0Var = (d0) e0.this;
            d0Var.getClass();
            return S.a(new T(d0Var.f22776f, obj), (List) ((Collection) obj2));
        }
    }

    public e0(Z z10, X x10) {
        z10.getClass();
        this.f22775e = z10;
        this.f22776f = x10;
    }

    @Override // Uf.Z
    public final void clear() {
        this.f22775e.clear();
    }

    @Override // Uf.AbstractC2484j
    public final Map<K, Collection<V2>> e() {
        return new Y.e(this.f22775e.b(), new a());
    }

    @Override // Uf.AbstractC2484j
    public final Collection<Map.Entry<K, V2>> f() {
        return new AbstractC2484j.a();
    }

    @Override // Uf.AbstractC2484j
    public final Set<K> g() {
        return this.f22775e.keySet();
    }

    @Override // Uf.Z
    public Collection<V2> get(K k10) {
        throw null;
    }

    @Override // Uf.AbstractC2484j
    public final Iterator<Map.Entry<K, V2>> h() {
        return new O(this.f22775e.a().iterator(), new V(this.f22776f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Uf.AbstractC2484j, Uf.Z
    public final boolean remove(Object obj, Object obj2) {
        return get(obj).remove(obj2);
    }

    @Override // Uf.Z
    public final int size() {
        return this.f22775e.size();
    }
}
