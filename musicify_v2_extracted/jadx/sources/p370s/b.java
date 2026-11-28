package p370s;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c<K, V> f75153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c<K, V> f75154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakHashMap<f<K, V>, Boolean> f75155c = new WeakHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f75156d = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> extends e<K, V> {
        @Override // s.b.e
        public final c<K, V> b(c<K, V> cVar) {
            return cVar.f75160d;
        }

        @Override // s.b.e
        public final c<K, V> c(c<K, V> cVar) {
            return cVar.f75159c;
        }
    }

    /* JADX INFO: renamed from: s.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0821b<K, V> extends e<K, V> {
        @Override // s.b.e
        public final c<K, V> b(c<K, V> cVar) {
            return cVar.f75159c;
        }

        @Override // s.b.e
        public final c<K, V> c(c<K, V> cVar) {
            return cVar.f75160d;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f75157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final V f75158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c<K, V> f75159c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c<K, V> f75160d;

        public c(K k10, V v9) {
            this.f75157a = k10;
            this.f75158b = v9;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f75157a.equals(cVar.f75157a) && this.f75158b.equals(cVar.f75158b);
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f75157a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f75158b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            return this.f75158b.hashCode() ^ this.f75157a.hashCode();
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v9) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public final String toString() {
            return this.f75157a + "=" + this.f75158b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c<K, V> f75161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f75162b = true;

        public d() {
        }

        @Override // s.b.f
        public final void a(c<K, V> cVar) {
            c<K, V> cVar2 = this.f75161a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f75160d;
                this.f75161a = cVar3;
                this.f75162b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f75162b) {
                return b.this.f75153a != null;
            }
            c<K, V> cVar = this.f75161a;
            return (cVar == null || cVar.f75159c == null) ? false : true;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.f75162b) {
                this.f75162b = false;
                this.f75161a = b.this.f75153a;
            } else {
                c<K, V> cVar = this.f75161a;
                this.f75161a = cVar != null ? cVar.f75159c : null;
            }
            return this.f75161a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e<K, V> extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c<K, V> f75164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c<K, V> f75165b;

        public e(c<K, V> cVar, c<K, V> cVar2) {
            this.f75164a = cVar2;
            this.f75165b = cVar;
        }

        @Override // s.b.f
        public final void a(c<K, V> cVar) {
            c<K, V> cVarC = null;
            if (this.f75164a == cVar && cVar == this.f75165b) {
                this.f75165b = null;
                this.f75164a = null;
            }
            c<K, V> cVar2 = this.f75164a;
            if (cVar2 == cVar) {
                this.f75164a = b(cVar2);
            }
            c<K, V> cVar3 = this.f75165b;
            if (cVar3 == cVar) {
                c<K, V> cVar4 = this.f75164a;
                if (cVar3 != cVar4 && cVar4 != null) {
                    cVarC = c(cVar3);
                }
                this.f75165b = cVarC;
            }
        }

        public abstract c<K, V> b(c<K, V> cVar);

        public abstract c<K, V> c(c<K, V> cVar);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f75165b != null;
        }

        @Override // java.util.Iterator
        public final Object next() {
            c<K, V> cVar = this.f75165b;
            c<K, V> cVar2 = this.f75164a;
            this.f75165b = (cVar == cVar2 || cVar2 == null) ? null : c(cVar);
            return cVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class f<K, V> {
        public abstract void a(c<K, V> cVar);
    }

    public c<K, V> d(K k10) {
        c<K, V> cVar = this.f75153a;
        while (cVar != null && !cVar.f75157a.equals(k10)) {
            cVar = cVar.f75159c;
        }
        return cVar;
    }

    public V e(K k10, V v9) {
        c<K, V> cVarD = d(k10);
        if (cVarD != null) {
            return cVarD.f75158b;
        }
        c<K, V> cVar = new c<>(k10, v9);
        this.f75156d++;
        c<K, V> cVar2 = this.f75154b;
        if (cVar2 == null) {
            this.f75153a = cVar;
            this.f75154b = cVar;
            return null;
        }
        cVar2.f75159c = cVar;
        cVar.f75160d = cVar2;
        this.f75154b = cVar;
        return null;
    }

    public final boolean equals(Object obj) {
        e eVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f75156d != bVar.f75156d) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
        while (true) {
            eVar = (e) it;
            if (!eVar.hasNext()) {
                break;
            }
            e eVar2 = (e) it2;
            if (!eVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) eVar.next();
            Object next = eVar2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (eVar.hasNext() || ((e) it2).hasNext()) ? false : true;
    }

    public V f(K k10) {
        c<K, V> cVarD = d(k10);
        if (cVarD == null) {
            return null;
        }
        this.f75156d--;
        WeakHashMap<f<K, V>, Boolean> weakHashMap = this.f75155c;
        if (!weakHashMap.isEmpty()) {
            Iterator<f<K, V>> it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(cVarD);
            }
        }
        c<K, V> cVar = cVarD.f75160d;
        if (cVar != null) {
            cVar.f75159c = cVarD.f75159c;
        } else {
            this.f75153a = cVarD.f75159c;
        }
        c<K, V> cVar2 = cVarD.f75159c;
        if (cVar2 != null) {
            cVar2.f75160d = cVar;
        } else {
            this.f75154b = cVar;
        }
        cVarD.f75159c = null;
        cVarD.f75160d = null;
        return cVarD.f75158b;
    }

    public final int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) eVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f75153a, this.f75154b);
        this.f75155c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                sb2.append("]");
                return sb2.toString();
            }
            sb2.append(((Map.Entry) eVar.next()).toString());
            if (eVar.hasNext()) {
                sb2.append(", ");
            }
        }
    }
}
