package p434Uf;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;
import p000A.C0004e;
import p112F3.C1255m;
import p371Re.C5173M;
import p413Tf.InterfaceC6468j;

/* JADX INFO: renamed from: Uf.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C6814o<E> extends AbstractCollection<E> {

    /* JADX INFO: renamed from: a */
    public final Set f23138a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6468j<? super E> f23139b;

    public C6814o(Set set, InterfaceC6468j interfaceC6468j) {
        this.f23138a = set;
        this.f23139b = interfaceC6468j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(E e10) {
        C1255m.m2200n(this.f23139b.apply(e10));
        return this.f23138a.add(e10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            C1255m.m2200n(this.f23139b.apply(it.next()));
        }
        return this.f23138a.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        Set set = this.f23138a;
        boolean z10 = set instanceof RandomAccess;
        InterfaceC6468j<? super E> interfaceC6468j = this.f23139b;
        if (!z10 || !(set instanceof List)) {
            Iterator it = set.iterator();
            interfaceC6468j.getClass();
            while (it.hasNext()) {
                if (interfaceC6468j.apply((Object) it.next())) {
                    it.remove();
                }
            }
            return;
        }
        List list = (List) set;
        interfaceC6468j.getClass();
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            C0004e c0004e = (Object) list.get(i11);
            if (!interfaceC6468j.apply(c0004e)) {
                if (i11 > i10) {
                    try {
                        list.set(i10, c0004e);
                    } catch (IllegalArgumentException unused) {
                        C5173M.m7515h(list, interfaceC6468j, i10, i11);
                        return;
                    } catch (UnsupportedOperationException unused2) {
                        C5173M.m7515h(list, interfaceC6468j, i10, i11);
                        return;
                    }
                }
                i10++;
            }
        }
        list.subList(i10, list.size()).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        boolean zContains;
        Set set = this.f23138a;
        set.getClass();
        try {
            zContains = set.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            zContains = false;
        }
        if (zContains) {
            return this.f23139b.apply(obj);
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        Iterator it = this.f23138a.iterator();
        InterfaceC6468j<? super E> interfaceC6468j = this.f23139b;
        C1255m.m2207u(interfaceC6468j, "predicate");
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (interfaceC6468j.apply((Object) it.next())) {
                break;
            }
            i10++;
        }
        return true ^ (i10 != -1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<E> iterator() {
        Iterator<E> it = this.f23138a.iterator();
        it.getClass();
        InterfaceC6468j<? super E> interfaceC6468j = this.f23139b;
        interfaceC6468j.getClass();
        return new C6774N(it, interfaceC6468j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        return contains(obj) && this.f23138a.remove(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        Iterator<E> it = this.f23138a.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            E next = it.next();
            if (this.f23139b.apply(next) && collection.contains(next)) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        Iterator<E> it = this.f23138a.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            E next = it.next();
            if (this.f23139b.apply(next) && !collection.contains(next)) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        Iterator<E> it = this.f23138a.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (this.f23139b.apply(it.next())) {
                i10++;
            }
        }
        return i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        Iterator<E> it = iterator();
        ArrayList arrayList = new ArrayList();
        C6777Q.m9159a(arrayList, it);
        return arrayList.toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        Iterator<E> it = iterator();
        ArrayList arrayList = new ArrayList();
        C6777Q.m9159a(arrayList, it);
        return (T[]) arrayList.toArray(tArr);
    }
}
