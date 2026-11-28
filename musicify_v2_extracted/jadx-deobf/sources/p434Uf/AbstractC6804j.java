package p434Uf;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Uf.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6804j<K, V> implements InterfaceC6785Z<K, V> {

    /* JADX INFO: renamed from: a */
    public transient Collection<Map.Entry<K, V>> f23096a;

    /* JADX INFO: renamed from: b */
    public transient Set<K> f23097b;

    /* JADX INFO: renamed from: c */
    public transient Collection<V> f23098c;

    /* JADX INFO: renamed from: d */
    public transient Map<K, Collection<V>> f23099d;

    /* JADX INFO: renamed from: Uf.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC6791c0<K, V> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<Map.Entry<K, V>> iterator() {
            return AbstractC6804j.this.mo9144h();
        }
    }

    /* JADX INFO: renamed from: Uf.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends AbstractC6804j<K, V>.a implements Set<Map.Entry<K, V>> {
        @Override // java.util.Collection, java.util.Set
        public final boolean equals(Object obj) {
            return C6829v0.m9232a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public final int hashCode() {
            return C6829v0.m9234c(this);
        }
    }

    /* JADX INFO: renamed from: Uf.j$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends AbstractCollection<V> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC6794e f23101a;

        public c(AbstractC6794e abstractC6794e) {
            this.f23101a = abstractC6794e;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            this.f23101a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return this.f23101a.mo9140d(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            return new C6792d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return this.f23101a.f23035f;
        }
    }

    @Override // p434Uf.InterfaceC6785Z
    /* JADX INFO: renamed from: a */
    public Collection<Map.Entry<K, V>> mo9138a() {
        Collection<Map.Entry<K, V>> collection = this.f23096a;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<K, V>> collectionMo9142f = mo9142f();
        this.f23096a = collectionMo9142f;
        return collectionMo9142f;
    }

    @Override // p434Uf.InterfaceC6785Z
    /* JADX INFO: renamed from: b */
    public Map<K, Collection<V>> mo9139b() {
        Map<K, Collection<V>> map = this.f23099d;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mapMo9141e = mo9141e();
        this.f23099d = mapMo9141e;
        return mapMo9141e;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m9198c(Object obj, Object obj2) {
        Collection<V> collection = mo9139b().get(obj);
        return collection != null && collection.contains(obj2);
    }

    /* JADX INFO: renamed from: d */
    public boolean mo9140d(Object obj) {
        Iterator<Collection<V>> it = mo9139b().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public abstract Map<K, Collection<V>> mo9141e();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC6785Z) {
            return mo9139b().equals(((InterfaceC6785Z) obj).mo9139b());
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract Collection<Map.Entry<K, V>> mo9142f();

    /* JADX INFO: renamed from: g */
    public abstract Set<K> mo9143g();

    /* JADX INFO: renamed from: h */
    public abstract Iterator<Map.Entry<K, V>> mo9144h();

    public final int hashCode() {
        return mo9139b().hashCode();
    }

    @Override // p434Uf.InterfaceC6785Z
    public Set<K> keySet() {
        Set<K> set = this.f23097b;
        if (set != null) {
            return set;
        }
        Set<K> setMo9143g = mo9143g();
        this.f23097b = setMo9143g;
        return setMo9143g;
    }

    @Override // p434Uf.InterfaceC6785Z
    public boolean remove(Object obj, Object obj2) {
        Collection<V> collection = mo9139b().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public final String toString() {
        return mo9139b().toString();
    }
}
