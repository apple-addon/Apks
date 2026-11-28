package Uf;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: renamed from: Uf.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2479e<K, V> extends AbstractC2484j<K, V> implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient Map<K, Collection<V>> f22742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient int f22743f;

    /* JADX INFO: renamed from: Uf.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC2479e<K, V>.c<Map.Entry<K, V>> {
        @Override // Uf.AbstractC2479e.c
        public final Object a(Object obj, Object obj2) {
            return new D(obj, obj2);
        }
    }

    /* JADX INFO: renamed from: Uf.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends Y.g<K, Collection<V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final transient Map<K, Collection<V>> f22744c;

        /* JADX INFO: renamed from: Uf.e$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends Y.a<K, Collection<V>> {
            public a() {
            }

            @Override // Uf.Y.a, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean contains(Object obj) {
                Set<Map.Entry<K, Collection<V>>> setEntrySet = b.this.f22744c.entrySet();
                setEntrySet.getClass();
                try {
                    return setEntrySet.contains(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }

            @Override // Uf.Y.a
            public final Map<K, Collection<V>> d() {
                return b.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public final Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return b.this.new C0238b();
            }

            @Override // Uf.Y.a, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean remove(Object obj) {
                Collection<V> collectionRemove;
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                AbstractC2479e abstractC2479e = AbstractC2479e.this;
                Object key = entry.getKey();
                Map<K, Collection<V>> map = abstractC2479e.f22742e;
                map.getClass();
                try {
                    collectionRemove = map.remove(key);
                } catch (ClassCastException | NullPointerException unused) {
                    collectionRemove = null;
                }
                Collection<V> collection = collectionRemove;
                if (collection == null) {
                    return true;
                }
                int size = collection.size();
                collection.clear();
                abstractC2479e.f22743f -= size;
                return true;
            }
        }

        /* JADX INFO: renamed from: Uf.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0238b implements Iterator<Map.Entry<K, Collection<V>>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Iterator<Map.Entry<K, Collection<V>>> f22747a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Collection<V> f22748b;

            public C0238b() {
                this.f22747a = b.this.f22744c.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.f22747a.hasNext();
            }

            @Override // java.util.Iterator
            public final Object next() {
                Map.Entry<K, Collection<V>> next = this.f22747a.next();
                this.f22748b = next.getValue();
                return b.this.a(next);
            }

            @Override // java.util.Iterator
            public final void remove() {
                F3.m.x("no calls to next() since the last call to remove()", this.f22748b != null);
                this.f22747a.remove();
                b bVar = b.this;
                AbstractC2479e.this.f22743f -= this.f22748b.size();
                this.f22748b.clear();
                this.f22748b = null;
            }
        }

        public b(Map<K, Collection<V>> map) {
            this.f22744c = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final D a(Map.Entry entry) {
            Object key = entry.getKey();
            return new D(key, AbstractC2479e.this.l(key, (Collection) entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final void clear() {
            AbstractC2479e abstractC2479e = AbstractC2479e.this;
            if (this.f22744c == abstractC2479e.f22742e) {
                abstractC2479e.clear();
                return;
            }
            C0238b c0238b = new C0238b();
            while (c0238b.hasNext()) {
                c0238b.next();
                c0238b.remove();
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean containsKey(Object obj) {
            Map<K, Collection<V>> map = this.f22744c;
            map.getClass();
            try {
                return map.containsKey(obj);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean equals(Object obj) {
            return this == obj || this.f22744c.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Object get(Object obj) {
            Collection<V> collection;
            Map<K, Collection<V>> map = this.f22744c;
            map.getClass();
            try {
                collection = map.get(obj);
            } catch (ClassCastException | NullPointerException unused) {
                collection = null;
            }
            Collection<V> collection2 = collection;
            if (collection2 == null) {
                return null;
            }
            return AbstractC2479e.this.l(obj, collection2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final int hashCode() {
            return this.f22744c.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return AbstractC2479e.this.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Object remove(Object obj) {
            Collection<V> collectionRemove = this.f22744c.remove(obj);
            if (collectionRemove == null) {
                return null;
            }
            AbstractC2479e abstractC2479e = AbstractC2479e.this;
            Collection<V> collectionI = abstractC2479e.i();
            collectionI.addAll(collectionRemove);
            abstractC2479e.f22743f -= collectionRemove.size();
            collectionRemove.clear();
            return collectionI;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final int size() {
            return this.f22744c.size();
        }

        @Override // java.util.AbstractMap
        public final String toString() {
            return this.f22744c.toString();
        }
    }

    /* JADX INFO: renamed from: Uf.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public abstract class c<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<Map.Entry<K, Collection<V>>> f22750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public K f22751b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Collection<V> f22752c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Iterator<V> f22753d = Q.b.INSTANCE;

        public c() {
            this.f22750a = AbstractC2479e.this.f22742e.entrySet().iterator();
        }

        public abstract T a(K k10, V v9);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f22750a.hasNext() || this.f22753d.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!this.f22753d.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.f22750a.next();
                this.f22751b = next.getKey();
                Collection<V> value = next.getValue();
                this.f22752c = value;
                this.f22753d = value.iterator();
            }
            return a(this.f22751b, this.f22753d.next());
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f22753d.remove();
            Collection<V> collection = this.f22752c;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.f22750a.remove();
            }
            AbstractC2479e.this.f22743f--;
        }
    }

    /* JADX INFO: renamed from: Uf.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends Y.d<K, Collection<V>> {

        /* JADX INFO: renamed from: Uf.e$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Iterator<K> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Map.Entry<K, Collection<V>> f22756a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Iterator f22757b;

            public a(Iterator it) {
                this.f22757b = it;
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.f22757b.hasNext();
            }

            @Override // java.util.Iterator
            public final K next() {
                Map.Entry<K, Collection<V>> entry = (Map.Entry) this.f22757b.next();
                this.f22756a = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public final void remove() {
                F3.m.x("no calls to next() since the last call to remove()", this.f22756a != null);
                Collection<V> value = this.f22756a.getValue();
                this.f22757b.remove();
                d dVar = d.this;
                AbstractC2479e.this.f22743f -= value.size();
                value.clear();
                this.f22756a = null;
            }
        }

        public d(Map<K, Collection<V>> map) {
            super(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            Iterator<K> it = iterator();
            while (true) {
                a aVar = (a) it;
                if (!aVar.hasNext()) {
                    return;
                }
                aVar.next();
                aVar.remove();
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean containsAll(Collection<?> collection) {
            return this.f22729a.keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public final boolean equals(Object obj) {
            return this == obj || this.f22729a.keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public final int hashCode() {
            return this.f22729a.keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new a(this.f22729a.entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            int size;
            Collection collection = (Collection) this.f22729a.remove(obj);
            if (collection != null) {
                size = collection.size();
                collection.clear();
                AbstractC2479e.this.f22743f -= size;
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    /* JADX INFO: renamed from: Uf.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0239e extends AbstractC2479e<K, V>.h implements NavigableMap<K, Collection<V>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ b0 f22759g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0239e(b0 b0Var, NavigableMap navigableMap) {
            super(b0Var, navigableMap);
            this.f22759g = b0Var;
        }

        @Override // Uf.AbstractC2479e.h
        public final SortedSet b() {
            return new f(this.f22759g, d());
        }

        @Override // Uf.AbstractC2479e.h
        /* JADX INFO: renamed from: c */
        public final SortedSet keySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> ceilingEntry(K k10) {
            Map.Entry<K, Collection<V>> entryCeilingEntry = d().ceilingEntry(k10);
            if (entryCeilingEntry == null) {
                return null;
            }
            return a(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public final K ceilingKey(K k10) {
            return d().ceilingKey(k10);
        }

        @Override // java.util.NavigableMap
        public final NavigableSet<K> descendingKeySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public final NavigableMap<K, Collection<V>> descendingMap() {
            return new C0239e(this.f22759g, d().descendingMap());
        }

        public final D f(Iterator it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Collection collectionI = this.f22759g.i();
            collectionI.addAll((Collection) entry.getValue());
            it.remove();
            return new D(entry.getKey(), Collections.unmodifiableList((List) collectionI));
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> entryFirstEntry = d().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return a(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> floorEntry(K k10) {
            Map.Entry<K, Collection<V>> entryFloorEntry = d().floorEntry(k10);
            if (entryFloorEntry == null) {
                return null;
            }
            return a(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public final K floorKey(K k10) {
            return d().floorKey(k10);
        }

        @Override // Uf.AbstractC2479e.h
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final NavigableMap<K, Collection<V>> d() {
            return (NavigableMap) ((SortedMap) this.f22744c);
        }

        @Override // Uf.AbstractC2479e.h, java.util.SortedMap, java.util.NavigableMap
        public final SortedMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> higherEntry(K k10) {
            Map.Entry<K, Collection<V>> entryHigherEntry = d().higherEntry(k10);
            if (entryHigherEntry == null) {
                return null;
            }
            return a(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public final K higherKey(K k10) {
            return d().higherKey(k10);
        }

        @Override // Uf.AbstractC2479e.h, Uf.AbstractC2479e.b, java.util.AbstractMap, java.util.Map
        public final Set keySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> entryLastEntry = d().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return a(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> lowerEntry(K k10) {
            Map.Entry<K, Collection<V>> entryLowerEntry = d().lowerEntry(k10);
            if (entryLowerEntry == null) {
                return null;
            }
            return a(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public final K lowerKey(K k10) {
            return d().lowerKey(k10);
        }

        @Override // java.util.NavigableMap
        public final NavigableSet<K> navigableKeySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> pollFirstEntry() {
            return f(((b.a) entrySet()).iterator());
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> pollLastEntry() {
            return f(((b.a) ((Y.g) descendingMap()).entrySet()).iterator());
        }

        @Override // Uf.AbstractC2479e.h, java.util.SortedMap, java.util.NavigableMap
        public final SortedMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // Uf.AbstractC2479e.h, java.util.SortedMap, java.util.NavigableMap
        public final SortedMap tailMap(Object obj) {
            return tailMap(obj, true);
        }

        @Override // java.util.NavigableMap
        public final NavigableMap<K, Collection<V>> headMap(K k10, boolean z10) {
            return new C0239e(this.f22759g, d().headMap(k10, z10));
        }

        @Override // java.util.NavigableMap
        public final NavigableMap<K, Collection<V>> subMap(K k10, boolean z10, K k11, boolean z11) {
            return new C0239e(this.f22759g, d().subMap(k10, z10, k11, z11));
        }

        @Override // java.util.NavigableMap
        public final NavigableMap<K, Collection<V>> tailMap(K k10, boolean z10) {
            return new C0239e(this.f22759g, d().tailMap(k10, z10));
        }
    }

    /* JADX INFO: renamed from: Uf.e$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f extends AbstractC2479e<K, V>.i implements NavigableSet<K> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ b0 f22760d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(b0 b0Var, NavigableMap navigableMap) {
            super(b0Var, navigableMap);
            this.f22760d = b0Var;
        }

        @Override // java.util.NavigableSet
        public final K ceiling(K k10) {
            return d().ceilingKey(k10);
        }

        @Override // java.util.NavigableSet
        public final Iterator<K> descendingIterator() {
            return ((d) descendingSet()).iterator();
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<K> descendingSet() {
            return new f(this.f22760d, d().descendingMap());
        }

        @Override // Uf.AbstractC2479e.i
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public final NavigableMap<K, Collection<V>> d() {
            return (NavigableMap) ((SortedMap) this.f22729a);
        }

        @Override // java.util.NavigableSet
        public final K floor(K k10) {
            return d().floorKey(k10);
        }

        @Override // Uf.AbstractC2479e.i, java.util.SortedSet, java.util.NavigableSet
        public final SortedSet headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // java.util.NavigableSet
        public final K higher(K k10) {
            return d().higherKey(k10);
        }

        @Override // java.util.NavigableSet
        public final K lower(K k10) {
            return d().lowerKey(k10);
        }

        @Override // java.util.NavigableSet
        public final K pollFirst() {
            d.a aVar = (d.a) iterator();
            if (!aVar.hasNext()) {
                return null;
            }
            K k10 = (K) aVar.next();
            aVar.remove();
            return k10;
        }

        @Override // java.util.NavigableSet
        public final K pollLast() {
            Iterator<K> itDescendingIterator = descendingIterator();
            if (!itDescendingIterator.hasNext()) {
                return null;
            }
            K next = itDescendingIterator.next();
            itDescendingIterator.remove();
            return next;
        }

        @Override // Uf.AbstractC2479e.i, java.util.SortedSet, java.util.NavigableSet
        public final SortedSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // Uf.AbstractC2479e.i, java.util.SortedSet, java.util.NavigableSet
        public final SortedSet tailSet(Object obj) {
            return tailSet(obj, true);
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<K> headSet(K k10, boolean z10) {
            return new f(this.f22760d, d().headMap(k10, z10));
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<K> subSet(K k10, boolean z10, K k11, boolean z11) {
            return new f(this.f22760d, d().subMap(k10, z10, k11, z11));
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<K> tailSet(K k10, boolean z10) {
            return new f(this.f22760d, d().tailMap(k10, z10));
        }
    }

    /* JADX INFO: renamed from: Uf.e$g */
    /* JADX INFO: compiled from: MusicApp */
    public class g extends AbstractC2479e<K, V>.k implements RandomAccess {
    }

    /* JADX INFO: renamed from: Uf.e$h */
    /* JADX INFO: compiled from: MusicApp */
    public class h extends AbstractC2479e<K, V>.b implements SortedMap<K, Collection<V>> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public SortedSet<K> f22761e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ b0 f22762f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(b0 b0Var, SortedMap sortedMap) {
            super(sortedMap);
            this.f22762f = b0Var;
        }

        public SortedSet<K> b() {
            return new i(this.f22762f, d());
        }

        @Override // Uf.AbstractC2479e.b, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public SortedSet<K> keySet() {
            SortedSet<K> sortedSet = this.f22761e;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet<K> sortedSetB = b();
            this.f22761e = sortedSetB;
            return sortedSetB;
        }

        @Override // java.util.SortedMap
        public final Comparator<? super K> comparator() {
            return d().comparator();
        }

        public SortedMap<K, Collection<V>> d() {
            return (SortedMap) this.f22744c;
        }

        @Override // java.util.SortedMap
        public final K firstKey() {
            return d().firstKey();
        }

        public SortedMap<K, Collection<V>> headMap(K k10) {
            return new h(this.f22762f, d().headMap(k10));
        }

        @Override // java.util.SortedMap
        public final K lastKey() {
            return d().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(K k10, K k11) {
            return new h(this.f22762f, d().subMap(k10, k11));
        }

        public SortedMap<K, Collection<V>> tailMap(K k10) {
            return new h(this.f22762f, d().tailMap(k10));
        }
    }

    /* JADX INFO: renamed from: Uf.e$i */
    /* JADX INFO: compiled from: MusicApp */
    public class i extends AbstractC2479e<K, V>.d implements SortedSet<K> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b0 f22763c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(b0 b0Var, SortedMap sortedMap) {
            super(sortedMap);
            this.f22763c = b0Var;
        }

        @Override // java.util.SortedSet
        public final Comparator<? super K> comparator() {
            return d().comparator();
        }

        public SortedMap<K, Collection<V>> d() {
            return (SortedMap) this.f22729a;
        }

        @Override // java.util.SortedSet
        public final K first() {
            return d().firstKey();
        }

        public SortedSet<K> headSet(K k10) {
            return new i(this.f22763c, d().headMap(k10));
        }

        @Override // java.util.SortedSet
        public final K last() {
            return d().lastKey();
        }

        public SortedSet<K> subSet(K k10, K k11) {
            return new i(this.f22763c, d().subMap(k10, k11));
        }

        public SortedSet<K> tailSet(K k10) {
            return new i(this.f22763c, d().tailMap(k10));
        }
    }

    /* JADX INFO: renamed from: Uf.e$l */
    /* JADX INFO: compiled from: MusicApp */
    public class l extends AbstractC2479e<K, V>.j implements Set<V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ AbstractC2486l f22774f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(AbstractC2486l abstractC2486l, Object obj, Set set) {
            super(obj, set, null);
            this.f22774f = abstractC2486l;
        }

        @Override // Uf.AbstractC2479e.j, java.util.AbstractCollection, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zE = v0.e((Set) this.f22765b, collection);
            if (zE) {
                int size2 = this.f22765b.size();
                this.f22774f.f22743f += size2 - size;
                f();
            }
            return zE;
        }
    }

    public AbstractC2479e(Map<K, Collection<V>> map) {
        F3.m.n(map.isEmpty());
        this.f22742e = map;
    }

    @Override // Uf.Z
    public final void clear() {
        Iterator<Collection<V>> it = this.f22742e.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.f22742e.clear();
        this.f22743f = 0;
    }

    @Override // Uf.AbstractC2484j
    public Map<K, Collection<V>> e() {
        return new b(this.f22742e);
    }

    @Override // Uf.AbstractC2484j
    public final Collection<Map.Entry<K, V>> f() {
        return this instanceof s0 ? new AbstractC2484j.b() : new AbstractC2484j.a();
    }

    @Override // Uf.AbstractC2484j
    public Set<K> g() {
        return new d(this.f22742e);
    }

    @Override // Uf.Z
    public Collection<V> get(K k10) {
        Collection<V> collectionI = this.f22742e.get(k10);
        if (collectionI == null) {
            collectionI = i();
        }
        return l(k10, collectionI);
    }

    @Override // Uf.AbstractC2484j
    public final Iterator<Map.Entry<K, V>> h() {
        return new a();
    }

    public abstract Collection<V> i();

    public boolean j(K k10, V v9) {
        Collection<V> collection = this.f22742e.get(k10);
        if (collection != null) {
            if (!collection.add(v9)) {
                return false;
            }
            this.f22743f++;
            return true;
        }
        Collection<V> collectionI = i();
        if (!collectionI.add(v9)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f22743f++;
        this.f22742e.put(k10, collectionI);
        return true;
    }

    public final void k(Map<K, Collection<V>> map) {
        this.f22742e = map;
        this.f22743f = 0;
        for (Collection<V> collection : map.values()) {
            F3.m.n(!collection.isEmpty());
            this.f22743f = collection.size() + this.f22743f;
        }
    }

    public abstract Collection<V> l(K k10, Collection<V> collection);

    @Override // Uf.Z
    public final int size() {
        return this.f22743f;
    }

    /* JADX INFO: renamed from: Uf.e$k */
    /* JADX INFO: compiled from: MusicApp */
    public class k extends AbstractC2479e<K, V>.j implements List<V> {

        /* JADX INFO: renamed from: Uf.e$k$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC2479e<K, V>.j.a implements ListIterator<V> {
            public a() {
                super();
            }

            @Override // java.util.ListIterator
            public final void add(V v9) {
                k kVar = k.this;
                boolean zIsEmpty = kVar.isEmpty();
                b().add(v9);
                AbstractC2479e.this.f22743f++;
                if (zIsEmpty) {
                    kVar.d();
                }
            }

            public final ListIterator<V> b() {
                a();
                return (ListIterator) this.f22769a;
            }

            @Override // java.util.ListIterator
            public final boolean hasPrevious() {
                return b().hasPrevious();
            }

            @Override // java.util.ListIterator
            public final int nextIndex() {
                return b().nextIndex();
            }

            @Override // java.util.ListIterator
            public final V previous() {
                return b().previous();
            }

            @Override // java.util.ListIterator
            public final int previousIndex() {
                return b().previousIndex();
            }

            @Override // java.util.ListIterator
            public final void set(V v9) {
                b().set(v9);
            }

            public a(int i10) {
                super(k.this, ((List) k.this.f22765b).listIterator(i10));
            }
        }

        public k(Object obj, List list, k kVar) {
            super(obj, list, kVar);
        }

        @Override // java.util.List
        public final void add(int i10, V v9) {
            e();
            boolean zIsEmpty = this.f22765b.isEmpty();
            ((List) this.f22765b).add(i10, v9);
            AbstractC2479e.this.f22743f++;
            if (zIsEmpty) {
                d();
            }
        }

        @Override // java.util.List
        public final boolean addAll(int i10, Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = ((List) this.f22765b).addAll(i10, collection);
            if (zAddAll) {
                AbstractC2479e.this.f22743f += this.f22765b.size() - size;
                if (size == 0) {
                    d();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public final V get(int i10) {
            e();
            return (V) ((List) this.f22765b).get(i10);
        }

        @Override // java.util.List
        public final int indexOf(Object obj) {
            e();
            return ((List) this.f22765b).indexOf(obj);
        }

        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            e();
            return ((List) this.f22765b).lastIndexOf(obj);
        }

        @Override // java.util.List
        public final ListIterator<V> listIterator() {
            e();
            return new a();
        }

        @Override // java.util.List
        public final V remove(int i10) {
            e();
            V v9 = (V) ((List) this.f22765b).remove(i10);
            AbstractC2479e.this.f22743f--;
            f();
            return v9;
        }

        @Override // java.util.List
        public final V set(int i10, V v9) {
            e();
            return (V) ((List) this.f22765b).set(i10, v9);
        }

        @Override // java.util.List
        public final List<V> subList(int i10, int i11) {
            e();
            List listSubList = ((List) this.f22765b).subList(i10, i11);
            k kVar = this.f22766c;
            if (kVar == null) {
                kVar = this;
            }
            AbstractC2479e abstractC2479e = AbstractC2479e.this;
            abstractC2479e.getClass();
            boolean z10 = listSubList instanceof RandomAccess;
            K k10 = this.f22764a;
            return z10 ? new g(k10, listSubList, kVar) : new k(k10, listSubList, kVar);
        }

        @Override // java.util.List
        public final ListIterator<V> listIterator(int i10) {
            e();
            return new a(i10);
        }
    }

    /* JADX INFO: renamed from: Uf.e$j */
    /* JADX INFO: compiled from: MusicApp */
    public class j extends AbstractCollection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f22764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Collection<V> f22765b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final k f22766c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Collection<V> f22767d;

        /* JADX WARN: Multi-variable type inference failed */
        public j(Object obj, Collection collection, k kVar) {
            this.f22764a = obj;
            this.f22765b = collection;
            this.f22766c = kVar;
            this.f22767d = kVar == null ? null : kVar.f22765b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean add(V v9) {
            e();
            boolean zIsEmpty = this.f22765b.isEmpty();
            boolean zAdd = this.f22765b.add(v9);
            if (zAdd) {
                AbstractC2479e.this.f22743f++;
                if (zIsEmpty) {
                    d();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean addAll(Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.f22765b.addAll(collection);
            if (zAddAll) {
                AbstractC2479e.this.f22743f += this.f22765b.size() - size;
                if (size == 0) {
                    d();
                }
            }
            return zAddAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f22765b.clear();
            AbstractC2479e.this.f22743f -= size;
            f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            e();
            return this.f22765b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            e();
            return this.f22765b.containsAll(collection);
        }

        public final void d() {
            k kVar = this.f22766c;
            if (kVar != null) {
                kVar.d();
            } else {
                AbstractC2479e.this.f22742e.put(this.f22764a, this.f22765b);
            }
        }

        public final void e() {
            Collection<V> collection;
            k kVar = this.f22766c;
            if (kVar != null) {
                kVar.e();
                if (kVar.f22765b != this.f22767d) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f22765b.isEmpty() || (collection = AbstractC2479e.this.f22742e.get(this.f22764a)) == null) {
                    return;
                }
                this.f22765b = collection;
            }
        }

        @Override // java.util.Collection
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            e();
            return this.f22765b.equals(obj);
        }

        public final void f() {
            k kVar = this.f22766c;
            if (kVar != null) {
                kVar.f();
            } else if (this.f22765b.isEmpty()) {
                AbstractC2479e.this.f22742e.remove(this.f22764a);
            }
        }

        @Override // java.util.Collection
        public final int hashCode() {
            e();
            return this.f22765b.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            e();
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean remove(Object obj) {
            e();
            boolean zRemove = this.f22765b.remove(obj);
            if (zRemove) {
                AbstractC2479e.this.f22743f--;
                f();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.f22765b.removeAll(collection);
            if (zRemoveAll) {
                AbstractC2479e.this.f22743f += this.f22765b.size() - size;
                f();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            collection.getClass();
            int size = size();
            boolean zRetainAll = this.f22765b.retainAll(collection);
            if (zRetainAll) {
                AbstractC2479e.this.f22743f += this.f22765b.size() - size;
                f();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            e();
            return this.f22765b.size();
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            e();
            return this.f22765b.toString();
        }

        /* JADX INFO: renamed from: Uf.e$j$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Iterator<V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Iterator<V> f22769a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Collection<V> f22770b;

            public a() {
                Collection<V> collection = j.this.f22765b;
                this.f22770b = collection;
                this.f22769a = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
            }

            public final void a() {
                j jVar = j.this;
                jVar.e();
                if (jVar.f22765b != this.f22770b) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                a();
                return this.f22769a.hasNext();
            }

            @Override // java.util.Iterator
            public final V next() {
                a();
                return this.f22769a.next();
            }

            @Override // java.util.Iterator
            public final void remove() {
                this.f22769a.remove();
                j jVar = j.this;
                AbstractC2479e.this.f22743f--;
                jVar.f();
            }

            public a(k kVar, ListIterator listIterator) {
                j.this = kVar;
                this.f22770b = kVar.f22765b;
                this.f22769a = listIterator;
            }
        }
    }
}
