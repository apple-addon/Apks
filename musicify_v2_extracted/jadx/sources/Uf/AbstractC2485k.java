package Uf;

import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: Uf.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2485k<E> extends AbstractCollection<E> implements f0<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient a f22810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient b f22811b;

    /* JADX INFO: renamed from: Uf.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends g0.b<E> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<E> iterator() {
            AbstractC2482h abstractC2482h = (AbstractC2482h) AbstractC2485k.this;
            abstractC2482h.getClass();
            return new C2480f(abstractC2482h);
        }
    }

    /* JADX INFO: renamed from: Uf.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends g0.c<E> {
        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<f0.a<E>> iterator() {
            AbstractC2482h abstractC2482h = (AbstractC2482h) AbstractC2485k.this;
            abstractC2482h.getClass();
            return new C2481g(abstractC2482h);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return ((AbstractC2482h) AbstractC2485k.this).f22786c.f22795c;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(E e10) {
        ((AbstractC2482h) this).d(1, e10);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<? extends E> collection) {
        collection.getClass();
        if (collection instanceof f0) {
            f0 f0Var = (f0) collection;
            if (f0Var instanceof AbstractC2482h) {
                AbstractC2482h abstractC2482h = (AbstractC2482h) f0Var;
                if (!abstractC2482h.isEmpty()) {
                    int i10 = abstractC2482h.f22786c.f22795c == 0 ? -1 : 0;
                    while (i10 >= 0) {
                        i0<E> i0Var = abstractC2482h.f22786c;
                        F3.m.s(i10, i0Var.f22795c);
                        ((AbstractC2482h) this).d(abstractC2482h.f22786c.c(i10), i0Var.f22793a[i10]);
                        i10++;
                        if (i10 >= abstractC2482h.f22786c.f22795c) {
                            i10 = -1;
                        }
                    }
                    return true;
                }
            } else if (!f0Var.isEmpty()) {
                for (f0.a<E> aVar : f0Var.entrySet()) {
                    ((AbstractC2482h) this).d(aVar.getCount(), aVar.a());
                }
                return true;
            }
        } else if (!collection.isEmpty()) {
            return Q.a(this, collection.iterator());
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return ((AbstractC2482h) this).f22786c.b(obj) > 0;
    }

    @Override // Uf.f0
    public final Set<E> e0() {
        a aVar = this.f22810a;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        this.f22810a = aVar2;
        return aVar2;
    }

    @Override // Uf.f0
    public final Set<f0.a<E>> entrySet() {
        b bVar = this.f22811b;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.f22811b = bVar2;
        return bVar2;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        return g0.a(this, obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return ((AbstractSet) entrySet()).hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return ((AbstractCollection) entrySet()).isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        return ((AbstractC2482h) this).f(1, obj) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        if (collection instanceof f0) {
            collection = ((f0) collection).e0();
        }
        return v0.e((v0.c) e0(), collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        collection.getClass();
        if (collection instanceof f0) {
            collection = ((f0) collection).e0();
        }
        return ((v0.c) e0()).retainAll(collection);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }
}
