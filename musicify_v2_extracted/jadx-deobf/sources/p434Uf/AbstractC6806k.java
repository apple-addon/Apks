package p434Uf;

import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p112F3.C1255m;

/* JADX INFO: renamed from: Uf.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6806k<E> extends AbstractCollection<E> implements InterfaceC6797f0<E> {

    /* JADX INFO: renamed from: a */
    public transient a f23102a;

    /* JADX INFO: renamed from: b */
    public transient b f23103b;

    /* JADX INFO: renamed from: Uf.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C6799g0.b<E> {
        public a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<E> iterator() {
            AbstractC6800h abstractC6800h = (AbstractC6800h) AbstractC6806k.this;
            abstractC6800h.getClass();
            return new C6796f(abstractC6800h);
        }
    }

    /* JADX INFO: renamed from: Uf.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends C6799g0.c<E> {
        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<InterfaceC6797f0.a<E>> iterator() {
            AbstractC6800h abstractC6800h = (AbstractC6800h) AbstractC6806k.this;
            abstractC6800h.getClass();
            return new C6798g(abstractC6800h);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return ((AbstractC6800h) AbstractC6806k.this).f23078c.f23087c;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(E e10) {
        ((AbstractC6800h) this).m9185d(1, e10);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<? extends E> collection) {
        collection.getClass();
        if (collection instanceof InterfaceC6797f0) {
            InterfaceC6797f0 interfaceC6797f0 = (InterfaceC6797f0) collection;
            if (interfaceC6797f0 instanceof AbstractC6800h) {
                AbstractC6800h abstractC6800h = (AbstractC6800h) interfaceC6797f0;
                if (!abstractC6800h.isEmpty()) {
                    int i10 = abstractC6800h.f23078c.f23087c == 0 ? -1 : 0;
                    while (i10 >= 0) {
                        C6803i0<E> c6803i0 = abstractC6800h.f23078c;
                        C1255m.m2205s(i10, c6803i0.f23087c);
                        ((AbstractC6800h) this).m9185d(abstractC6800h.f23078c.m9191c(i10), c6803i0.f23085a[i10]);
                        i10++;
                        if (i10 >= abstractC6800h.f23078c.f23087c) {
                            i10 = -1;
                        }
                    }
                    return true;
                }
            } else if (!interfaceC6797f0.isEmpty()) {
                for (InterfaceC6797f0.a<E> aVar : interfaceC6797f0.entrySet()) {
                    ((AbstractC6800h) this).m9185d(aVar.getCount(), aVar.mo9183a());
                }
                return true;
            }
        } else if (!collection.isEmpty()) {
            return C6777Q.m9159a(this, collection.iterator());
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return ((AbstractC6800h) this).f23078c.m9190b(obj) > 0;
    }

    @Override // p434Uf.InterfaceC6797f0
    /* JADX INFO: renamed from: e0 */
    public final Set<E> mo9145e0() {
        a aVar = this.f23102a;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a();
        this.f23102a = aVar2;
        return aVar2;
    }

    @Override // p434Uf.InterfaceC6797f0
    public final Set<InterfaceC6797f0.a<E>> entrySet() {
        b bVar = this.f23103b;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.f23103b = bVar2;
        return bVar2;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        return C6799g0.m9184a(this, obj);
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
        return ((AbstractC6800h) this).m9187f(1, obj) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        if (collection instanceof InterfaceC6797f0) {
            collection = ((InterfaceC6797f0) collection).mo9145e0();
        }
        return C6829v0.m9236e((C6829v0.c) mo9145e0(), collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        collection.getClass();
        if (collection instanceof InterfaceC6797f0) {
            collection = ((InterfaceC6797f0) collection).mo9145e0();
        }
        return ((C6829v0.c) mo9145e0()).retainAll(collection);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return entrySet().toString();
    }
}
