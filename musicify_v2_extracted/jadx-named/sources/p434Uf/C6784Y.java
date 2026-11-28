package p434Uf;

import com.google.android.exoplayer2.util.Log;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import la.C20236f0;
import p127Fi.C1443i;
import p434Uf.AbstractC6794e.b.a;

/* JADX INFO: renamed from: Uf.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6784Y {

    /* JADX INFO: renamed from: Uf.Y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<K, V> extends C6829v0.c<Map.Entry<K, V>> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            mo9163d().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            V v9;
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Map<K, V> mapMo9163d = mo9163d();
            mapMo9163d.getClass();
            try {
                v9 = mapMo9163d.get(key);
            } catch (ClassCastException | NullPointerException unused) {
                v9 = null;
            }
            if (C20236f0.m26736r(v9, entry.getValue())) {
                return v9 != null || mo9163d().containsKey(key);
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public abstract Map<K, V> mo9163d();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
            return mo9163d().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (contains(obj) && (obj instanceof Map.Entry)) {
                return mo9163d().keySet().remove(((Map.Entry) obj).getKey());
            }
            return false;
        }

        @Override // p434Uf.C6829v0.c, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean removeAll(Collection<?> collection) {
            try {
                collection.getClass();
                return C6829v0.m9236e(this, collection);
            } catch (UnsupportedOperationException unused) {
                Iterator<?> it = collection.iterator();
                boolean zRemove = false;
                while (it.hasNext()) {
                    zRemove |= remove(it.next());
                }
                return zRemove;
            }
        }

        @Override // p434Uf.C6829v0.c, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean retainAll(Collection<?> collection) {
            int i10;
            try {
                collection.getClass();
                return super.retainAll(collection);
            } catch (UnsupportedOperationException unused) {
                int size = collection.size();
                if (size < 3) {
                    C1443i.m2484d(size, "expectedSize");
                    i10 = size + 1;
                } else {
                    i10 = size < 1073741824 ? (int) ((size / 0.75f) + 1.0f) : Log.LOG_LEVEL_OFF;
                }
                HashSet hashSet = new HashSet(i10);
                for (Object obj : collection) {
                    if (contains(obj) && (obj instanceof Map.Entry)) {
                        hashSet.add(((Map.Entry) obj).getKey());
                    }
                }
                return mo9163d().keySet().retainAll(hashSet);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return mo9163d().size();
        }
    }

    /* JADX INFO: renamed from: Uf.Y$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<K, V1, V2> {
        /* JADX INFO: renamed from: a */
        V2 mo9161a(K k10, V1 v9);
    }

    /* JADX INFO: renamed from: Uf.Y$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<K, V> extends AbstractMap<K, V> {

        /* JADX INFO: renamed from: Uf.Y$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends a<K, V> {
            public a() {
            }

            @Override // p434Uf.C6784Y.a
            /* JADX INFO: renamed from: d */
            public final Map<K, V> mo9163d() {
                return c.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public final Iterator<Map.Entry<K, V>> iterator() {
                e eVar = (e) c.this;
                Iterator it = eVar.f23022a.entrySet().iterator();
                b<? super K, ? super V1, V2> bVar = eVar.f23023b;
                bVar.getClass();
                return new C6775O(it, new C6781V(bVar));
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Set<Map.Entry<K, V>> entrySet() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: Uf.Y$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d<K, V> extends C6829v0.c<K> {

        /* JADX INFO: renamed from: a */
        public final Map<K, V> f23021a;

        public d(Map<K, V> map) {
            map.getClass();
            this.f23021a = map;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return this.f23021a.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean isEmpty() {
            return this.f23021a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return this.f23021a.size();
        }
    }

    /* JADX INFO: renamed from: Uf.Y$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e<K, V1, V2> extends c<K, V2> {

        /* JADX INFO: renamed from: a */
        public final Map<K, V1> f23022a;

        /* JADX INFO: renamed from: b */
        public final b<? super K, ? super V1, V2> f23023b;

        public e(Map<K, V1> map, b<? super K, ? super V1, V2> bVar) {
            map.getClass();
            this.f23022a = map;
            this.f23023b = bVar;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final void clear() {
            this.f23022a.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean containsKey(Object obj) {
            return this.f23022a.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final V2 get(Object obj) {
            Map<K, V1> map = this.f23022a;
            V1 v9 = map.get(obj);
            if (v9 != null || map.containsKey(obj)) {
                return this.f23023b.mo9161a(obj, v9);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Set<K> keySet() {
            return this.f23022a.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final V2 remove(Object obj) {
            Map<K, V1> map = this.f23022a;
            if (!map.containsKey(obj)) {
                return null;
            }
            return this.f23023b.mo9161a(obj, map.remove(obj));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final int size() {
            return this.f23022a.size();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Collection<V2> values() {
            return new f(this);
        }
    }

    /* JADX INFO: renamed from: Uf.Y$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f<K, V> extends AbstractCollection<V> {

        /* JADX INFO: renamed from: a */
        public final AbstractMap f23024a;

        public f(AbstractMap abstractMap) {
            this.f23024a = abstractMap;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            this.f23024a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            return this.f23024a.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            return this.f23024a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            return new C6782W(this.f23024a.entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                AbstractMap abstractMap = this.f23024a;
                for (Map.Entry<K, V> entry : abstractMap.entrySet()) {
                    if (C20236f0.m26736r(obj, entry.getValue())) {
                        abstractMap.remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            try {
                collection.getClass();
                return super.removeAll(collection);
            } catch (UnsupportedOperationException unused) {
                HashSet hashSet = new HashSet();
                AbstractMap abstractMap = this.f23024a;
                for (Map.Entry<K, V> entry : abstractMap.entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSet.add(entry.getKey());
                    }
                }
                return abstractMap.keySet().removeAll(hashSet);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            try {
                collection.getClass();
                return super.retainAll(collection);
            } catch (UnsupportedOperationException unused) {
                HashSet hashSet = new HashSet();
                AbstractMap abstractMap = this.f23024a;
                for (Map.Entry<K, V> entry : abstractMap.entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSet.add(entry.getKey());
                    }
                }
                return abstractMap.keySet().retainAll(hashSet);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return this.f23024a.size();
        }
    }

    /* JADX INFO: renamed from: Uf.Y$g */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class g<K, V> extends AbstractMap<K, V> {

        /* JADX INFO: renamed from: a */
        public transient AbstractC6794e.b.a f23025a;

        /* JADX INFO: renamed from: b */
        public transient f f23026b;

        @Override // java.util.AbstractMap, java.util.Map
        public final Set<Map.Entry<K, V>> entrySet() {
            AbstractC6794e.b.a aVar = this.f23025a;
            if (aVar != null) {
                return aVar;
            }
            AbstractC6794e.b.a aVar2 = ((AbstractC6794e.b) this).new a();
            this.f23025a = aVar2;
            return aVar2;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Collection<V> values() {
            f fVar = this.f23026b;
            if (fVar != null) {
                return fVar;
            }
            f fVar2 = new f(this);
            this.f23026b = fVar2;
            return fVar2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m9162a(Object obj, Map map) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }
}
