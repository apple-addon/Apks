package p861s;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: s.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C23004b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a */
    public c<K, V> f76879a;

    /* JADX INFO: renamed from: b */
    public c<K, V> f76880b;

    /* JADX INFO: renamed from: c */
    public final WeakHashMap<f<K, V>, Boolean> f76881c = new WeakHashMap<>();

    /* JADX INFO: renamed from: d */
    public int f76882d = 0;

    /* JADX INFO: renamed from: s.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> extends e<K, V> {
        @Override // p861s.C23004b.e
        /* JADX INFO: renamed from: b */
        public final c<K, V> mo29342b(c<K, V> cVar) {
            return cVar.f76886d;
        }

        @Override // p861s.C23004b.e
        /* JADX INFO: renamed from: c */
        public final c<K, V> mo29343c(c<K, V> cVar) {
            return cVar.f76885c;
        }
    }

    /* JADX INFO: renamed from: s.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<K, V> extends e<K, V> {
        @Override // p861s.C23004b.e
        /* JADX INFO: renamed from: b */
        public final c<K, V> mo29342b(c<K, V> cVar) {
            return cVar.f76885c;
        }

        @Override // p861s.C23004b.e
        /* JADX INFO: renamed from: c */
        public final c<K, V> mo29343c(c<K, V> cVar) {
            return cVar.f76886d;
        }
    }

    /* JADX INFO: renamed from: s.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a */
        public final K f76883a;

        /* JADX INFO: renamed from: b */
        public final V f76884b;

        /* JADX INFO: renamed from: c */
        public c<K, V> f76885c;

        /* JADX INFO: renamed from: d */
        public c<K, V> f76886d;

        public c(K k10, V v9) {
            this.f76883a = k10;
            this.f76884b = v9;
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
            return this.f76883a.equals(cVar.f76883a) && this.f76884b.equals(cVar.f76884b);
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.f76883a;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.f76884b;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            return this.f76884b.hashCode() ^ this.f76883a.hashCode();
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v9) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public final String toString() {
            return this.f76883a + "=" + this.f76884b;
        }
    }

    /* JADX INFO: renamed from: s.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public c<K, V> f76887a;

        /* JADX INFO: renamed from: b */
        public boolean f76888b = true;

        public d() {
        }

        @Override // p861s.C23004b.f
        /* JADX INFO: renamed from: a */
        public final void mo29344a(c<K, V> cVar) {
            c<K, V> cVar2 = this.f76887a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f76886d;
                this.f76887a = cVar3;
                this.f76888b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f76888b) {
                return C23004b.this.f76879a != null;
            }
            c<K, V> cVar = this.f76887a;
            return (cVar == null || cVar.f76885c == null) ? false : true;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.f76888b) {
                this.f76888b = false;
                this.f76887a = C23004b.this.f76879a;
            } else {
                c<K, V> cVar = this.f76887a;
                this.f76887a = cVar != null ? cVar.f76885c : null;
            }
            return this.f76887a;
        }
    }

    /* JADX INFO: renamed from: s.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e<K, V> extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a */
        public c<K, V> f76890a;

        /* JADX INFO: renamed from: b */
        public c<K, V> f76891b;

        public e(c<K, V> cVar, c<K, V> cVar2) {
            this.f76890a = cVar2;
            this.f76891b = cVar;
        }

        @Override // p861s.C23004b.f
        /* JADX INFO: renamed from: a */
        public final void mo29344a(c<K, V> cVar) {
            c<K, V> cVarMo29343c = null;
            if (this.f76890a == cVar && cVar == this.f76891b) {
                this.f76891b = null;
                this.f76890a = null;
            }
            c<K, V> cVar2 = this.f76890a;
            if (cVar2 == cVar) {
                this.f76890a = mo29342b(cVar2);
            }
            c<K, V> cVar3 = this.f76891b;
            if (cVar3 == cVar) {
                c<K, V> cVar4 = this.f76890a;
                if (cVar3 != cVar4 && cVar4 != null) {
                    cVarMo29343c = mo29343c(cVar3);
                }
                this.f76891b = cVarMo29343c;
            }
        }

        /* JADX INFO: renamed from: b */
        public abstract c<K, V> mo29342b(c<K, V> cVar);

        /* JADX INFO: renamed from: c */
        public abstract c<K, V> mo29343c(c<K, V> cVar);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f76891b != null;
        }

        @Override // java.util.Iterator
        public final Object next() {
            c<K, V> cVar = this.f76891b;
            c<K, V> cVar2 = this.f76890a;
            this.f76891b = (cVar == cVar2 || cVar2 == null) ? null : mo29343c(cVar);
            return cVar;
        }
    }

    /* JADX INFO: renamed from: s.b$f */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class f<K, V> {
        /* JADX INFO: renamed from: a */
        public abstract void mo29344a(c<K, V> cVar);
    }

    /* JADX INFO: renamed from: d */
    public c<K, V> mo29339d(K k10) {
        c<K, V> cVar = this.f76879a;
        while (cVar != null && !cVar.f76883a.equals(k10)) {
            cVar = cVar.f76885c;
        }
        return cVar;
    }

    /* JADX INFO: renamed from: e */
    public V mo29340e(K k10, V v9) {
        c<K, V> cVarMo29339d = mo29339d(k10);
        if (cVarMo29339d != null) {
            return cVarMo29339d.f76884b;
        }
        c<K, V> cVar = new c<>(k10, v9);
        this.f76882d++;
        c<K, V> cVar2 = this.f76880b;
        if (cVar2 == null) {
            this.f76879a = cVar;
            this.f76880b = cVar;
            return null;
        }
        cVar2.f76885c = cVar;
        cVar.f76886d = cVar2;
        this.f76880b = cVar;
        return null;
    }

    public final boolean equals(Object obj) {
        e eVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C23004b)) {
            return false;
        }
        C23004b c23004b = (C23004b) obj;
        if (this.f76882d != c23004b.f76882d) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = c23004b.iterator();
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

    /* JADX INFO: renamed from: f */
    public V mo29341f(K k10) {
        c<K, V> cVarMo29339d = mo29339d(k10);
        if (cVarMo29339d == null) {
            return null;
        }
        this.f76882d--;
        WeakHashMap<f<K, V>, Boolean> weakHashMap = this.f76881c;
        if (!weakHashMap.isEmpty()) {
            Iterator<f<K, V>> it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                it.next().mo29344a(cVarMo29339d);
            }
        }
        c<K, V> cVar = cVarMo29339d.f76886d;
        if (cVar != null) {
            cVar.f76885c = cVarMo29339d.f76885c;
        } else {
            this.f76879a = cVarMo29339d.f76885c;
        }
        c<K, V> cVar2 = cVarMo29339d.f76885c;
        if (cVar2 != null) {
            cVar2.f76886d = cVar;
        } else {
            this.f76880b = cVar;
        }
        cVarMo29339d.f76885c = null;
        cVarMo29339d.f76886d = null;
        return cVarMo29339d.f76884b;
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
        a aVar = new a(this.f76879a, this.f76880b);
        this.f76881c.put(aVar, Boolean.FALSE);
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
