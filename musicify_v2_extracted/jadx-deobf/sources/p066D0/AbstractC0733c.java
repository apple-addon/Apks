package p066D0;

import bi.AbstractC10064c;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p044C0.C0460a;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: D0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0733c<E> extends AbstractC10064c<E> implements List, Collection, InterfaceC21665a {
    @Override // bi.AbstractC10062a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // bi.AbstractC10062a, java.util.Collection, java.util.List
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

    /* JADX INFO: renamed from: e */
    public abstract AbstractC0733c mo1299e(int i10, Object obj);

    /* JADX INFO: renamed from: f */
    public abstract AbstractC0733c mo1300f(Object obj);

    /* JADX INFO: renamed from: g */
    public AbstractC0733c mo1301g(Collection<? extends E> collection) {
        C0738h c0738hMo1302q = mo1302q();
        c0738hMo1302q.addAll(collection);
        return c0738hMo1302q.m1341f();
    }

    @Override // bi.AbstractC10064c, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<E> iterator() {
        return listIterator(0);
    }

    @Override // bi.AbstractC10064c, java.util.List
    public final ListIterator<E> listIterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: q */
    public abstract C0738h mo1302q();

    /* JADX INFO: renamed from: s */
    public abstract AbstractC0733c mo1303s(C0732b c0732b);

    @Override // bi.AbstractC10064c, java.util.List
    public final List subList(int i10, int i11) {
        return new C0460a(this, i10, i11);
    }

    /* JADX INFO: renamed from: u */
    public abstract AbstractC0733c mo1304u(int i10);

    /* JADX INFO: renamed from: y */
    public abstract AbstractC0733c mo1305y(int i10, Object obj);
}
