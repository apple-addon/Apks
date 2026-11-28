package Uf;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Uf.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2484j<K, V> implements Z<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Collection<Map.Entry<K, V>> f22804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient Set<K> f22805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient Collection<V> f22806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient Map<K, Collection<V>> f22807d;

    /* JADX INFO: renamed from: Uf.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends c0<K, V> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<Map.Entry<K, V>> iterator() {
            return AbstractC2484j.this.h();
        }
    }

    /* JADX INFO: renamed from: Uf.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends AbstractC2484j<K, V>.a implements Set<Map.Entry<K, V>> {
        @Override // java.util.Collection, java.util.Set
        public final boolean equals(Object obj) {
            return v0.a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public final int hashCode() {
            return v0.c(this);
        }
    }

    /* JADX INFO: renamed from: Uf.j$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends AbstractCollection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AbstractC2479e f22809a;

        public c(AbstractC2479e abstractC2479e) {
            this.f22809a = abstractC2479e;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            this.f22809a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return this.f22809a.d(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            return new C2478d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return this.f22809a.f22743f;
        }
    }

    @Override // Uf.Z
    public Collection<Map.Entry<K, V>> a() {
        Collection<Map.Entry<K, V>> collection = this.f22804a;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<K, V>> collectionF = f();
        this.f22804a = collectionF;
        return collectionF;
    }

    @Override // Uf.Z
    public Map<K, Collection<V>> b() {
        Map<K, Collection<V>> map = this.f22807d;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mapE = e();
        this.f22807d = mapE;
        return mapE;
    }

    public final boolean c(Object obj, Object obj2) {
        Collection<V> collection = b().get(obj);
        return collection != null && collection.contains(obj2);
    }

    public boolean d(Object obj) {
        Iterator<Collection<V>> it = b().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public abstract Map<K, Collection<V>> e();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Z) {
            return b().equals(((Z) obj).b());
        }
        return false;
    }

    public abstract Collection<Map.Entry<K, V>> f();

    public abstract Set<K> g();

    public abstract Iterator<Map.Entry<K, V>> h();

    public final int hashCode() {
        return b().hashCode();
    }

    @Override // Uf.Z
    public Set<K> keySet() {
        Set<K> set = this.f22805b;
        if (set != null) {
            return set;
        }
        Set<K> setG = g();
        this.f22805b = setG;
        return setG;
    }

    @Override // Uf.Z
    public boolean remove(Object obj, Object obj2) {
        Collection<V> collection = b().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public final String toString() {
        return b().toString();
    }
}
