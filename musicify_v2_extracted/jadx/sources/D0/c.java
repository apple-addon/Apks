package D0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p042bi.AbstractC3139c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<E> extends AbstractC3139c<E> implements List, Collection, p328pi.a {
    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean containsAll(Collection<?> collection) {
        Collection<?> collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract c e(int i10, Object obj);

    public abstract c f(Object obj);

    public c g(Collection<? extends E> collection) {
        h hVarQ = q();
        hVarQ.addAll(collection);
        return hVarQ.f();
    }

    @Override // p042bi.AbstractC3139c, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<E> iterator() {
        return listIterator(0);
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final ListIterator<E> listIterator() {
        return listIterator(0);
    }

    public abstract h q();

    public abstract c s(b bVar);

    @Override // p042bi.AbstractC3139c, java.util.List
    public final List subList(int i10, int i11) {
        return new C0.a(this, i10, i11);
    }

    public abstract c u(int i10);

    public abstract c y(int i10, Object obj);
}
