package p434Uf;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedSet;
import p112F3.C1255m;
import p413Tf.C6469k;
import p413Tf.InterfaceC6468j;

/* JADX INFO: renamed from: Uf.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6829v0 {

    /* JADX INFO: renamed from: Uf.v0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<E> extends C6814o<E> implements Set<E> {
        public a() {
            throw null;
        }

        @Override // java.util.Collection, java.util.Set
        public final boolean equals(Object obj) {
            return C6829v0.m9232a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public final int hashCode() {
            return C6829v0.m9234c(this);
        }
    }

    /* JADX INFO: renamed from: Uf.v0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<E> extends a<E> implements SortedSet<E> {
        @Override // java.util.SortedSet
        public final Comparator<? super E> comparator() {
            return ((SortedSet) this.f23138a).comparator();
        }

        @Override // java.util.SortedSet
        public final E first() {
            Iterator<E> it = this.f23138a.iterator();
            it.getClass();
            InterfaceC6468j<? super E> interfaceC6468j = this.f23139b;
            interfaceC6468j.getClass();
            while (it.hasNext()) {
                E next = it.next();
                if (interfaceC6468j.apply(next)) {
                    return next;
                }
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.SortedSet
        public final SortedSet<E> headSet(E e10) {
            return new b(((SortedSet) this.f23138a).headSet(e10), this.f23139b);
        }

        @Override // java.util.SortedSet
        public final E last() {
            SortedSet sortedSetHeadSet = (SortedSet) this.f23138a;
            while (true) {
                E e10 = (Object) sortedSetHeadSet.last();
                if (this.f23139b.apply(e10)) {
                    return e10;
                }
                sortedSetHeadSet = sortedSetHeadSet.headSet(e10);
            }
        }

        @Override // java.util.SortedSet
        public final SortedSet<E> subSet(E e10, E e11) {
            return new b(((SortedSet) this.f23138a).subSet(e10, e11), this.f23139b);
        }

        @Override // java.util.SortedSet
        public final SortedSet<E> tailSet(E e10) {
            return new b(((SortedSet) this.f23138a).tailSet(e10), this.f23139b);
        }
    }

    /* JADX INFO: renamed from: Uf.v0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<E> extends AbstractSet<E> {
        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return C6829v0.m9236e(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            collection.getClass();
            return super.retainAll(collection);
        }
    }

    /* JADX INFO: renamed from: Uf.v0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d<E> extends AbstractSet<E> {
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean add(E e10) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m9232a(Set<?> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            return set.size() == set2.size() && set.containsAll(set2);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static a m9233b(Set set, InterfaceC6468j interfaceC6468j) {
        if (!(set instanceof SortedSet)) {
            if (!(set instanceof a)) {
                set.getClass();
                return new a(set, interfaceC6468j);
            }
            a aVar = (a) set;
            InterfaceC6468j interfaceC6468j2 = aVar.f23139b;
            interfaceC6468j2.getClass();
            return new a(aVar.f23138a, new C6469k(Arrays.asList(interfaceC6468j2, interfaceC6468j)));
        }
        Set set2 = (SortedSet) set;
        if (!(set2 instanceof a)) {
            set2.getClass();
            return new b(set2, interfaceC6468j);
        }
        a aVar2 = (a) set2;
        InterfaceC6468j interfaceC6468j3 = aVar2.f23139b;
        interfaceC6468j3.getClass();
        return new b((SortedSet) aVar2.f23138a, new C6469k(Arrays.asList(interfaceC6468j3, interfaceC6468j)));
    }

    /* JADX INFO: renamed from: c */
    public static int m9234c(Set<?> set) {
        Iterator<?> it = set.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i10 = ~(~(i10 + (next != null ? next.hashCode() : 0)));
        }
        return i10;
    }

    /* JADX INFO: renamed from: d */
    public static C6827u0 m9235d(AbstractC6772L abstractC6772L, AbstractC6772L abstractC6772L2) {
        C1255m.m2207u(abstractC6772L, "set1");
        C1255m.m2207u(abstractC6772L2, "set2");
        return new C6827u0(abstractC6772L, abstractC6772L2);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m9236e(Set<?> set, Collection<?> collection) {
        collection.getClass();
        if (collection instanceof InterfaceC6797f0) {
            collection = ((InterfaceC6797f0) collection).mo9145e0();
        }
        boolean zRemove = false;
        if (!(collection instanceof Set) || collection.size() <= set.size()) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                zRemove |= set.remove(it.next());
            }
            return zRemove;
        }
        Iterator<?> it2 = set.iterator();
        collection.getClass();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                zRemove = true;
            }
        }
        return zRemove;
    }
}
