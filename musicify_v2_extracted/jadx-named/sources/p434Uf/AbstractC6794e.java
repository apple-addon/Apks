package p434Uf;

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
import p112F3.C1255m;

/* JADX INFO: renamed from: Uf.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6794e<K, V> extends AbstractC6804j<K, V> implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;

    /* JADX INFO: renamed from: e */
    public transient Map<K, Collection<V>> f23034e;

    /* JADX INFO: renamed from: f */
    public transient int f23035f;

    /* JADX INFO: renamed from: Uf.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC6794e<K, V>.c<Map.Entry<K, V>> {
        @Override // p434Uf.AbstractC6794e.c
        /* JADX INFO: renamed from: a */
        public final Object mo9165a(Object obj, Object obj2) {
            return new C6764D(obj, obj2);
        }
    }

    /* JADX INFO: renamed from: Uf.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends C6784Y.g<K, Collection<V>> {

        /* JADX INFO: renamed from: c */
        public final transient Map<K, Collection<V>> f23036c;

        /* JADX INFO: renamed from: Uf.e$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends C6784Y.a<K, Collection<V>> {
            public a() {
            }

            @Override // p434Uf.C6784Y.a, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean contains(Object obj) {
                Set<Map.Entry<K, Collection<V>>> setEntrySet = b.this.f23036c.entrySet();
                setEntrySet.getClass();
                try {
                    return setEntrySet.contains(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }

            @Override // p434Uf.C6784Y.a
            /* JADX INFO: renamed from: d */
            public final Map<K, Collection<V>> mo9163d() {
                return b.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public final Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return b.this.new C26043b();
            }

            @Override // p434Uf.C6784Y.a, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean remove(Object obj) {
                Collection<V> collectionRemove;
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                AbstractC6794e abstractC6794e = AbstractC6794e.this;
                Object key = entry.getKey();
                Map<K, Collection<V>> map = abstractC6794e.f23034e;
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
                abstractC6794e.f23035f -= size;
                return true;
            }
        }

        /* JADX INFO: renamed from: Uf.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C26043b implements Iterator<Map.Entry<K, Collection<V>>> {

            /* JADX INFO: renamed from: a */
            public final Iterator<Map.Entry<K, Collection<V>>> f23039a;

            /* JADX INFO: renamed from: b */
            public Collection<V> f23040b;

            public C26043b() {
                this.f23039a = b.this.f23036c.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.f23039a.hasNext();
            }

            @Override // java.util.Iterator
            public final Object next() {
                Map.Entry<K, Collection<V>> next = this.f23039a.next();
                this.f23040b = next.getValue();
                return b.this.m9168a(next);
            }

            @Override // java.util.Iterator
            public final void remove() {
                C1255m.m2210x("no calls to next() since the last call to remove()", this.f23040b != null);
                this.f23039a.remove();
                b bVar = b.this;
                AbstractC6794e.this.f23035f -= this.f23040b.size();
                this.f23040b.clear();
                this.f23040b = null;
            }
        }

        public b(Map<K, Collection<V>> map) {
            this.f23036c = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final C6764D m9168a(Map.Entry entry) {
            Object key = entry.getKey();
            return new C6764D(key, AbstractC6794e.this.mo9164l(key, (Collection) entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final void clear() {
            AbstractC6794e abstractC6794e = AbstractC6794e.this;
            if (this.f23036c == abstractC6794e.f23034e) {
                abstractC6794e.clear();
                return;
            }
            C26043b c26043b = new C26043b();
            while (c26043b.hasNext()) {
                c26043b.next();
                c26043b.remove();
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean containsKey(Object obj) {
            Map<K, Collection<V>> map = this.f23036c;
            map.getClass();
            try {
                return map.containsKey(obj);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean equals(Object obj) {
            return this == obj || this.f23036c.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Object get(Object obj) {
            Collection<V> collection;
            Map<K, Collection<V>> map = this.f23036c;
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
            return AbstractC6794e.this.mo9164l(obj, collection2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final int hashCode() {
            return this.f23036c.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return AbstractC6794e.this.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Object remove(Object obj) {
            Collection<V> collectionRemove = this.f23036c.remove(obj);
            if (collectionRemove == null) {
                return null;
            }
            AbstractC6794e abstractC6794e = AbstractC6794e.this;
            Collection<V> collectionMo9092i = abstractC6794e.mo9092i();
            collectionMo9092i.addAll(collectionRemove);
            abstractC6794e.f23035f -= collectionRemove.size();
            collectionRemove.clear();
            return collectionMo9092i;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final int size() {
            return this.f23036c.size();
        }

        @Override // java.util.AbstractMap
        public final String toString() {
            return this.f23036c.toString();
        }
    }

    /* JADX INFO: renamed from: Uf.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public abstract class c<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a */
        public final Iterator<Map.Entry<K, Collection<V>>> f23042a;

        /* JADX INFO: renamed from: b */
        public K f23043b = null;

        /* JADX INFO: renamed from: c */
        public Collection<V> f23044c = null;

        /* JADX INFO: renamed from: d */
        public Iterator<V> f23045d = C6777Q.b.INSTANCE;

        public c() {
            this.f23042a = AbstractC6794e.this.f23034e.entrySet().iterator();
        }

        /* JADX INFO: renamed from: a */
        public abstract T mo9165a(K k10, V v9);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f23042a.hasNext() || this.f23045d.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!this.f23045d.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.f23042a.next();
                this.f23043b = next.getKey();
                Collection<V> value = next.getValue();
                this.f23044c = value;
                this.f23045d = value.iterator();
            }
            return mo9165a(this.f23043b, this.f23045d.next());
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f23045d.remove();
            Collection<V> collection = this.f23044c;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.f23042a.remove();
            }
            AbstractC6794e.this.f23035f--;
        }
    }

    /* JADX INFO: renamed from: Uf.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends C6784Y.d<K, Collection<V>> {

        /* JADX INFO: renamed from: Uf.e$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Iterator<K> {

            /* JADX INFO: renamed from: a */
            public Map.Entry<K, Collection<V>> f23048a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Iterator f23049b;

            public a(Iterator it) {
                this.f23049b = it;
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.f23049b.hasNext();
            }

            @Override // java.util.Iterator
            public final K next() {
                Map.Entry<K, Collection<V>> entry = (Map.Entry) this.f23049b.next();
                this.f23048a = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public final void remove() {
                C1255m.m2210x("no calls to next() since the last call to remove()", this.f23048a != null);
                Collection<V> value = this.f23048a.getValue();
                this.f23049b.remove();
                d dVar = d.this;
                AbstractC6794e.this.f23035f -= value.size();
                value.clear();
                this.f23048a = null;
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
            return this.f23021a.keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public final boolean equals(Object obj) {
            return this == obj || this.f23021a.keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public final int hashCode() {
            return this.f23021a.keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new a(this.f23021a.entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            int size;
            Collection collection = (Collection) this.f23021a.remove(obj);
            if (collection != null) {
                size = collection.size();
                collection.clear();
                AbstractC6794e.this.f23035f -= size;
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    /* JADX INFO: renamed from: Uf.e$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e extends AbstractC6794e<K, V>.h implements NavigableMap<K, Collection<V>> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C6789b0 f23051g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C6789b0 c6789b0, NavigableMap navigableMap) {
            super(c6789b0, navigableMap);
            this.f23051g = c6789b0;
        }

        @Override // p434Uf.AbstractC6794e.h
        /* JADX INFO: renamed from: b */
        public final SortedSet mo9169b() {
            return new f(this.f23051g, mo9171d());
        }

        @Override // p434Uf.AbstractC6794e.h
        /* JADX INFO: renamed from: c */
        public final SortedSet keySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> ceilingEntry(K k10) {
            Map.Entry<K, Collection<V>> entryCeilingEntry = mo9171d().ceilingEntry(k10);
            if (entryCeilingEntry == null) {
                return null;
            }
            return m9168a(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public final K ceilingKey(K k10) {
            return mo9171d().ceilingKey(k10);
        }

        @Override // java.util.NavigableMap
        public final NavigableSet<K> descendingKeySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public final NavigableMap<K, Collection<V>> descendingMap() {
            return new e(this.f23051g, mo9171d().descendingMap());
        }

        /* JADX INFO: renamed from: f */
        public final C6764D m9172f(Iterator it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Collection collectionMo9092i = this.f23051g.mo9092i();
            collectionMo9092i.addAll((Collection) entry.getValue());
            it.remove();
            return new C6764D(entry.getKey(), Collections.unmodifiableList((List) collectionMo9092i));
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> entryFirstEntry = mo9171d().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return m9168a(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> floorEntry(K k10) {
            Map.Entry<K, Collection<V>> entryFloorEntry = mo9171d().floorEntry(k10);
            if (entryFloorEntry == null) {
                return null;
            }
            return m9168a(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public final K floorKey(K k10) {
            return mo9171d().floorKey(k10);
        }

        @Override // p434Uf.AbstractC6794e.h
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final NavigableMap<K, Collection<V>> mo9171d() {
            return (NavigableMap) ((SortedMap) this.f23036c);
        }

        @Override // p434Uf.AbstractC6794e.h, java.util.SortedMap, java.util.NavigableMap
        public final SortedMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> higherEntry(K k10) {
            Map.Entry<K, Collection<V>> entryHigherEntry = mo9171d().higherEntry(k10);
            if (entryHigherEntry == null) {
                return null;
            }
            return m9168a(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public final K higherKey(K k10) {
            return mo9171d().higherKey(k10);
        }

        @Override // p434Uf.AbstractC6794e.h, p434Uf.AbstractC6794e.b, java.util.AbstractMap, java.util.Map
        public final Set keySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> entryLastEntry = mo9171d().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return m9168a(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> lowerEntry(K k10) {
            Map.Entry<K, Collection<V>> entryLowerEntry = mo9171d().lowerEntry(k10);
            if (entryLowerEntry == null) {
                return null;
            }
            return m9168a(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public final K lowerKey(K k10) {
            return mo9171d().lowerKey(k10);
        }

        @Override // java.util.NavigableMap
        public final NavigableSet<K> navigableKeySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> pollFirstEntry() {
            return m9172f(((b.a) entrySet()).iterator());
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, Collection<V>> pollLastEntry() {
            return m9172f(((b.a) ((C6784Y.g) descendingMap()).entrySet()).iterator());
        }

        @Override // p434Uf.AbstractC6794e.h, java.util.SortedMap, java.util.NavigableMap
        public final SortedMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // p434Uf.AbstractC6794e.h, java.util.SortedMap, java.util.NavigableMap
        public final SortedMap tailMap(Object obj) {
            return tailMap(obj, true);
        }

        @Override // java.util.NavigableMap
        public final NavigableMap<K, Collection<V>> headMap(K k10, boolean z10) {
            return new e(this.f23051g, mo9171d().headMap(k10, z10));
        }

        @Override // java.util.NavigableMap
        public final NavigableMap<K, Collection<V>> subMap(K k10, boolean z10, K k11, boolean z11) {
            return new e(this.f23051g, mo9171d().subMap(k10, z10, k11, z11));
        }

        @Override // java.util.NavigableMap
        public final NavigableMap<K, Collection<V>> tailMap(K k10, boolean z10) {
            return new e(this.f23051g, mo9171d().tailMap(k10, z10));
        }
    }

    /* JADX INFO: renamed from: Uf.e$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f extends AbstractC6794e<K, V>.i implements NavigableSet<K> {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C6789b0 f23052d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C6789b0 c6789b0, NavigableMap navigableMap) {
            super(c6789b0, navigableMap);
            this.f23052d = c6789b0;
        }

        @Override // java.util.NavigableSet
        public final K ceiling(K k10) {
            return mo9174d().ceilingKey(k10);
        }

        @Override // java.util.NavigableSet
        public final Iterator<K> descendingIterator() {
            return ((d) descendingSet()).iterator();
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<K> descendingSet() {
            return new f(this.f23052d, mo9174d().descendingMap());
        }

        @Override // p434Uf.AbstractC6794e.i
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public final NavigableMap<K, Collection<V>> mo9174d() {
            return (NavigableMap) ((SortedMap) this.f23021a);
        }

        @Override // java.util.NavigableSet
        public final K floor(K k10) {
            return mo9174d().floorKey(k10);
        }

        @Override // p434Uf.AbstractC6794e.i, java.util.SortedSet, java.util.NavigableSet
        public final SortedSet headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // java.util.NavigableSet
        public final K higher(K k10) {
            return mo9174d().higherKey(k10);
        }

        @Override // java.util.NavigableSet
        public final K lower(K k10) {
            return mo9174d().lowerKey(k10);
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

        @Override // p434Uf.AbstractC6794e.i, java.util.SortedSet, java.util.NavigableSet
        public final SortedSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // p434Uf.AbstractC6794e.i, java.util.SortedSet, java.util.NavigableSet
        public final SortedSet tailSet(Object obj) {
            return tailSet(obj, true);
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<K> headSet(K k10, boolean z10) {
            return new f(this.f23052d, mo9174d().headMap(k10, z10));
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<K> subSet(K k10, boolean z10, K k11, boolean z11) {
            return new f(this.f23052d, mo9174d().subMap(k10, z10, k11, z11));
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<K> tailSet(K k10, boolean z10) {
            return new f(this.f23052d, mo9174d().tailMap(k10, z10));
        }
    }

    /* JADX INFO: renamed from: Uf.e$g */
    /* JADX INFO: compiled from: MusicApp */
    public class g extends AbstractC6794e<K, V>.k implements RandomAccess {
    }

    /* JADX INFO: renamed from: Uf.e$h */
    /* JADX INFO: compiled from: MusicApp */
    public class h extends AbstractC6794e<K, V>.b implements SortedMap<K, Collection<V>> {

        /* JADX INFO: renamed from: e */
        public SortedSet<K> f23053e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C6789b0 f23054f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C6789b0 c6789b0, SortedMap sortedMap) {
            super(sortedMap);
            this.f23054f = c6789b0;
        }

        /* JADX INFO: renamed from: b */
        public SortedSet<K> mo9169b() {
            return new i(this.f23054f, mo9171d());
        }

        @Override // p434Uf.AbstractC6794e.b, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public SortedSet<K> keySet() {
            SortedSet<K> sortedSet = this.f23053e;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet<K> sortedSetMo9169b = mo9169b();
            this.f23053e = sortedSetMo9169b;
            return sortedSetMo9169b;
        }

        @Override // java.util.SortedMap
        public final Comparator<? super K> comparator() {
            return mo9171d().comparator();
        }

        /* JADX INFO: renamed from: d */
        public SortedMap<K, Collection<V>> mo9171d() {
            return (SortedMap) this.f23036c;
        }

        @Override // java.util.SortedMap
        public final K firstKey() {
            return mo9171d().firstKey();
        }

        public SortedMap<K, Collection<V>> headMap(K k10) {
            return new h(this.f23054f, mo9171d().headMap(k10));
        }

        @Override // java.util.SortedMap
        public final K lastKey() {
            return mo9171d().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(K k10, K k11) {
            return new h(this.f23054f, mo9171d().subMap(k10, k11));
        }

        public SortedMap<K, Collection<V>> tailMap(K k10) {
            return new h(this.f23054f, mo9171d().tailMap(k10));
        }
    }

    /* JADX INFO: renamed from: Uf.e$i */
    /* JADX INFO: compiled from: MusicApp */
    public class i extends AbstractC6794e<K, V>.d implements SortedSet<K> {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C6789b0 f23055c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C6789b0 c6789b0, SortedMap sortedMap) {
            super(sortedMap);
            this.f23055c = c6789b0;
        }

        @Override // java.util.SortedSet
        public final Comparator<? super K> comparator() {
            return mo9174d().comparator();
        }

        /* JADX INFO: renamed from: d */
        public SortedMap<K, Collection<V>> mo9174d() {
            return (SortedMap) this.f23021a;
        }

        @Override // java.util.SortedSet
        public final K first() {
            return mo9174d().firstKey();
        }

        public SortedSet<K> headSet(K k10) {
            return new i(this.f23055c, mo9174d().headMap(k10));
        }

        @Override // java.util.SortedSet
        public final K last() {
            return mo9174d().lastKey();
        }

        public SortedSet<K> subSet(K k10, K k11) {
            return new i(this.f23055c, mo9174d().subMap(k10, k11));
        }

        public SortedSet<K> tailSet(K k10) {
            return new i(this.f23055c, mo9174d().tailMap(k10));
        }
    }

    /* JADX INFO: renamed from: Uf.e$l */
    /* JADX INFO: compiled from: MusicApp */
    public class l extends AbstractC6794e<K, V>.j implements Set<V> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC6808l f23066f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(AbstractC6808l abstractC6808l, Object obj, Set set) {
            super(obj, set, null);
            this.f23066f = abstractC6808l;
        }

        @Override // p434Uf.AbstractC6794e.j, java.util.AbstractCollection, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zM9236e = C6829v0.m9236e((Set) this.f23057b, collection);
            if (zM9236e) {
                int size2 = this.f23057b.size();
                this.f23066f.f23035f += size2 - size;
                m9178f();
            }
            return zM9236e;
        }
    }

    public AbstractC6794e(Map<K, Collection<V>> map) {
        C1255m.m2200n(map.isEmpty());
        this.f23034e = map;
    }

    @Override // p434Uf.InterfaceC6785Z
    public final void clear() {
        Iterator<Collection<V>> it = this.f23034e.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.f23034e.clear();
        this.f23035f = 0;
    }

    @Override // p434Uf.AbstractC6804j
    /* JADX INFO: renamed from: e */
    public Map<K, Collection<V>> mo9141e() {
        return new b(this.f23034e);
    }

    @Override // p434Uf.AbstractC6804j
    /* JADX INFO: renamed from: f */
    public final Collection<Map.Entry<K, V>> mo9142f() {
        return this instanceof InterfaceC6823s0 ? new AbstractC6804j.b() : new AbstractC6804j.a();
    }

    @Override // p434Uf.AbstractC6804j
    /* JADX INFO: renamed from: g */
    public Set<K> mo9143g() {
        return new d(this.f23034e);
    }

    @Override // p434Uf.InterfaceC6785Z
    public Collection<V> get(K k10) {
        Collection<V> collectionMo9092i = this.f23034e.get(k10);
        if (collectionMo9092i == null) {
            collectionMo9092i = mo9092i();
        }
        return mo9164l(k10, collectionMo9092i);
    }

    @Override // p434Uf.AbstractC6804j
    /* JADX INFO: renamed from: h */
    public final Iterator<Map.Entry<K, V>> mo9144h() {
        return new a();
    }

    /* JADX INFO: renamed from: i */
    public abstract Collection<V> mo9092i();

    /* JADX INFO: renamed from: j */
    public boolean m9166j(K k10, V v9) {
        Collection<V> collection = this.f23034e.get(k10);
        if (collection != null) {
            if (!collection.add(v9)) {
                return false;
            }
            this.f23035f++;
            return true;
        }
        Collection<V> collectionMo9092i = mo9092i();
        if (!collectionMo9092i.add(v9)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f23035f++;
        this.f23034e.put(k10, collectionMo9092i);
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final void m9167k(Map<K, Collection<V>> map) {
        this.f23034e = map;
        this.f23035f = 0;
        for (Collection<V> collection : map.values()) {
            C1255m.m2200n(!collection.isEmpty());
            this.f23035f = collection.size() + this.f23035f;
        }
    }

    /* JADX INFO: renamed from: l */
    public abstract Collection<V> mo9164l(K k10, Collection<V> collection);

    @Override // p434Uf.InterfaceC6785Z
    public final int size() {
        return this.f23035f;
    }

    /* JADX INFO: renamed from: Uf.e$k */
    /* JADX INFO: compiled from: MusicApp */
    public class k extends AbstractC6794e<K, V>.j implements List<V> {

        /* JADX INFO: renamed from: Uf.e$k$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AbstractC6794e<K, V>.j.a implements ListIterator<V> {
            public a() {
                super();
            }

            @Override // java.util.ListIterator
            public final void add(V v9) {
                k kVar = k.this;
                boolean zIsEmpty = kVar.isEmpty();
                m9180b().add(v9);
                AbstractC6794e.this.f23035f++;
                if (zIsEmpty) {
                    kVar.m9176d();
                }
            }

            /* JADX INFO: renamed from: b */
            public final ListIterator<V> m9180b() {
                m9179a();
                return (ListIterator) this.f23061a;
            }

            @Override // java.util.ListIterator
            public final boolean hasPrevious() {
                return m9180b().hasPrevious();
            }

            @Override // java.util.ListIterator
            public final int nextIndex() {
                return m9180b().nextIndex();
            }

            @Override // java.util.ListIterator
            public final V previous() {
                return m9180b().previous();
            }

            @Override // java.util.ListIterator
            public final int previousIndex() {
                return m9180b().previousIndex();
            }

            @Override // java.util.ListIterator
            public final void set(V v9) {
                m9180b().set(v9);
            }

            public a(int i10) {
                super(k.this, ((List) k.this.f23057b).listIterator(i10));
            }
        }

        public k(Object obj, List list, k kVar) {
            super(obj, list, kVar);
        }

        @Override // java.util.List
        public final void add(int i10, V v9) {
            m9177e();
            boolean zIsEmpty = this.f23057b.isEmpty();
            ((List) this.f23057b).add(i10, v9);
            AbstractC6794e.this.f23035f++;
            if (zIsEmpty) {
                m9176d();
            }
        }

        @Override // java.util.List
        public final boolean addAll(int i10, Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = ((List) this.f23057b).addAll(i10, collection);
            if (zAddAll) {
                AbstractC6794e.this.f23035f += this.f23057b.size() - size;
                if (size == 0) {
                    m9176d();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public final V get(int i10) {
            m9177e();
            return (V) ((List) this.f23057b).get(i10);
        }

        @Override // java.util.List
        public final int indexOf(Object obj) {
            m9177e();
            return ((List) this.f23057b).indexOf(obj);
        }

        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            m9177e();
            return ((List) this.f23057b).lastIndexOf(obj);
        }

        @Override // java.util.List
        public final ListIterator<V> listIterator() {
            m9177e();
            return new a();
        }

        @Override // java.util.List
        public final V remove(int i10) {
            m9177e();
            V v9 = (V) ((List) this.f23057b).remove(i10);
            AbstractC6794e.this.f23035f--;
            m9178f();
            return v9;
        }

        @Override // java.util.List
        public final V set(int i10, V v9) {
            m9177e();
            return (V) ((List) this.f23057b).set(i10, v9);
        }

        @Override // java.util.List
        public final List<V> subList(int i10, int i11) {
            m9177e();
            List listSubList = ((List) this.f23057b).subList(i10, i11);
            k kVar = this.f23058c;
            if (kVar == null) {
                kVar = this;
            }
            AbstractC6794e abstractC6794e = AbstractC6794e.this;
            abstractC6794e.getClass();
            boolean z10 = listSubList instanceof RandomAccess;
            K k10 = this.f23056a;
            return z10 ? new g(k10, listSubList, kVar) : new k(k10, listSubList, kVar);
        }

        @Override // java.util.List
        public final ListIterator<V> listIterator(int i10) {
            m9177e();
            return new a(i10);
        }
    }

    /* JADX INFO: renamed from: Uf.e$j */
    /* JADX INFO: compiled from: MusicApp */
    public class j extends AbstractCollection<V> {

        /* JADX INFO: renamed from: a */
        public final K f23056a;

        /* JADX INFO: renamed from: b */
        public Collection<V> f23057b;

        /* JADX INFO: renamed from: c */
        public final k f23058c;

        /* JADX INFO: renamed from: d */
        public final Collection<V> f23059d;

        /* JADX WARN: Multi-variable type inference failed */
        public j(Object obj, Collection collection, k kVar) {
            this.f23056a = obj;
            this.f23057b = collection;
            this.f23058c = kVar;
            this.f23059d = kVar == null ? null : kVar.f23057b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean add(V v9) {
            m9177e();
            boolean zIsEmpty = this.f23057b.isEmpty();
            boolean zAdd = this.f23057b.add(v9);
            if (zAdd) {
                AbstractC6794e.this.f23035f++;
                if (zIsEmpty) {
                    m9176d();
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
            boolean zAddAll = this.f23057b.addAll(collection);
            if (zAddAll) {
                AbstractC6794e.this.f23035f += this.f23057b.size() - size;
                if (size == 0) {
                    m9176d();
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
            this.f23057b.clear();
            AbstractC6794e.this.f23035f -= size;
            m9178f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            m9177e();
            return this.f23057b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            m9177e();
            return this.f23057b.containsAll(collection);
        }

        /* JADX INFO: renamed from: d */
        public final void m9176d() {
            k kVar = this.f23058c;
            if (kVar != null) {
                kVar.m9176d();
            } else {
                AbstractC6794e.this.f23034e.put(this.f23056a, this.f23057b);
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m9177e() {
            Collection<V> collection;
            k kVar = this.f23058c;
            if (kVar != null) {
                kVar.m9177e();
                if (kVar.f23057b != this.f23059d) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f23057b.isEmpty() || (collection = AbstractC6794e.this.f23034e.get(this.f23056a)) == null) {
                    return;
                }
                this.f23057b = collection;
            }
        }

        @Override // java.util.Collection
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            m9177e();
            return this.f23057b.equals(obj);
        }

        /* JADX INFO: renamed from: f */
        public final void m9178f() {
            k kVar = this.f23058c;
            if (kVar != null) {
                kVar.m9178f();
            } else if (this.f23057b.isEmpty()) {
                AbstractC6794e.this.f23034e.remove(this.f23056a);
            }
        }

        @Override // java.util.Collection
        public final int hashCode() {
            m9177e();
            return this.f23057b.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            m9177e();
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean remove(Object obj) {
            m9177e();
            boolean zRemove = this.f23057b.remove(obj);
            if (zRemove) {
                AbstractC6794e.this.f23035f--;
                m9178f();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.f23057b.removeAll(collection);
            if (zRemoveAll) {
                AbstractC6794e.this.f23035f += this.f23057b.size() - size;
                m9178f();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            collection.getClass();
            int size = size();
            boolean zRetainAll = this.f23057b.retainAll(collection);
            if (zRetainAll) {
                AbstractC6794e.this.f23035f += this.f23057b.size() - size;
                m9178f();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            m9177e();
            return this.f23057b.size();
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            m9177e();
            return this.f23057b.toString();
        }

        /* JADX INFO: renamed from: Uf.e$j$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Iterator<V> {

            /* JADX INFO: renamed from: a */
            public final Iterator<V> f23061a;

            /* JADX INFO: renamed from: b */
            public final Collection<V> f23062b;

            public a() {
                Collection<V> collection = j.this.f23057b;
                this.f23062b = collection;
                this.f23061a = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
            }

            /* JADX INFO: renamed from: a */
            public final void m9179a() {
                j jVar = j.this;
                jVar.m9177e();
                if (jVar.f23057b != this.f23062b) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                m9179a();
                return this.f23061a.hasNext();
            }

            @Override // java.util.Iterator
            public final V next() {
                m9179a();
                return this.f23061a.next();
            }

            @Override // java.util.Iterator
            public final void remove() {
                this.f23061a.remove();
                j jVar = j.this;
                AbstractC6794e.this.f23035f--;
                jVar.m9178f();
            }

            public a(k kVar, ListIterator listIterator) {
                j.this = kVar;
                this.f23062b = kVar.f23057b;
                this.f23061a = listIterator;
            }
        }
    }
}
