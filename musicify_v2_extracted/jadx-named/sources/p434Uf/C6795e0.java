package p434Uf;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Uf.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C6795e0<K, V1, V2> extends AbstractC6804j<K, V2> {

    /* JADX INFO: renamed from: e */
    public final InterfaceC6785Z<K, V1> f23067e;

    /* JADX INFO: renamed from: f */
    public final C6783X f23068f;

    /* JADX INFO: renamed from: Uf.e0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements C6784Y.b<K, Collection<V1>, Collection<V2>> {
        public a() {
        }

        @Override // p434Uf.C6784Y.b
        /* JADX INFO: renamed from: a */
        public final Object mo9161a(Object obj, Object obj2) {
            C6793d0 c6793d0 = (C6793d0) C6795e0.this;
            c6793d0.getClass();
            return C6778S.m9160a(new C6779T(c6793d0.f23068f, obj), (List) ((Collection) obj2));
        }
    }

    public C6795e0(InterfaceC6785Z interfaceC6785Z, C6783X c6783x) {
        interfaceC6785Z.getClass();
        this.f23067e = interfaceC6785Z;
        this.f23068f = c6783x;
    }

    @Override // p434Uf.InterfaceC6785Z
    public final void clear() {
        this.f23067e.clear();
    }

    @Override // p434Uf.AbstractC6804j
    /* JADX INFO: renamed from: e */
    public final Map<K, Collection<V2>> mo9141e() {
        return new C6784Y.e(this.f23067e.mo9139b(), new a());
    }

    @Override // p434Uf.AbstractC6804j
    /* JADX INFO: renamed from: f */
    public final Collection<Map.Entry<K, V2>> mo9142f() {
        return new AbstractC6804j.a();
    }

    @Override // p434Uf.AbstractC6804j
    /* JADX INFO: renamed from: g */
    public final Set<K> mo9143g() {
        return this.f23067e.keySet();
    }

    @Override // p434Uf.InterfaceC6785Z
    public Collection<V2> get(K k10) {
        throw null;
    }

    @Override // p434Uf.AbstractC6804j
    /* JADX INFO: renamed from: h */
    public final Iterator<Map.Entry<K, V2>> mo9144h() {
        return new C6775O(this.f23067e.mo9138a().iterator(), new C6781V(this.f23068f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p434Uf.AbstractC6804j, p434Uf.InterfaceC6785Z
    public final boolean remove(Object obj, Object obj2) {
        return get(obj).remove(obj2);
    }

    @Override // p434Uf.InterfaceC6785Z
    public final int size() {
        return this.f23067e.size();
    }
}
