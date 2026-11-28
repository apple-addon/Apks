package p253M0;

import bi.AbstractC10052D;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.internal.C19962D;
import kotlin.jvm.internal.C19975f;
import kotlin.jvm.internal.C19981l;
import p066D0.AbstractC0733c;
import p066D0.C0738h;
import p819pi.InterfaceC21665a;
import p819pi.InterfaceC21667c;
import p902ui.C23539j;
import p984z0.C25535K0;

/* JADX INFO: renamed from: M0.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3593z<T> implements List<T>, InterfaceC21667c {

    /* JADX INFO: renamed from: a */
    public final C3584q<T> f12098a;

    /* JADX INFO: renamed from: b */
    public final int f12099b;

    /* JADX INFO: renamed from: c */
    public int f12100c;

    /* JADX INFO: renamed from: d */
    public int f12101d;

    /* JADX INFO: renamed from: M0.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements ListIterator<T>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19962D f12102a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C3593z<T> f12103b;

        public a(C19962D c19962d, C3593z<T> c3593z) {
            this.f12102a = c19962d;
            this.f12103b = c3593z;
        }

        @Override // java.util.ListIterator
        public final void add(Object obj) {
            throw new IllegalStateException("Cannot modify a state list through an iterator");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f12102a.f64585a < this.f12103b.f12101d - 1;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f12102a.f64585a >= 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
            C19962D c19962d = this.f12102a;
            int i10 = c19962d.f64585a + 1;
            C3593z<T> c3593z = this.f12103b;
            C3585r.m5556a(i10, c3593z.f12101d);
            c19962d.f64585a = i10;
            return c3593z.get(i10);
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f12102a.f64585a + 1;
        }

        @Override // java.util.ListIterator
        public final T previous() {
            C19962D c19962d = this.f12102a;
            int i10 = c19962d.f64585a;
            C3593z<T> c3593z = this.f12103b;
            C3585r.m5556a(i10, c3593z.f12101d);
            c19962d.f64585a = i10 - 1;
            return c3593z.get(i10);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f12102a.f64585a;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            throw new IllegalStateException("Cannot modify a state list through an iterator");
        }

        @Override // java.util.ListIterator
        public final void set(Object obj) {
            throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    public C3593z(C3584q<T> c3584q, int i10, int i11) {
        this.f12098a = c3584q;
        this.f12099b = i10;
        this.f12100c = C3585r.m5559d(c3584q);
        this.f12101d = i11 - i10;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(T t9) {
        m5577d();
        int i10 = this.f12099b + this.f12101d;
        C3584q<T> c3584q = this.f12098a;
        c3584q.add(i10, t9);
        this.f12101d++;
        this.f12100c = C3585r.m5559d(c3584q);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends T> collection) {
        return addAll(this.f12101d, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.f12101d > 0) {
            m5577d();
            int i10 = this.f12101d;
            int i11 = this.f12099b;
            C3584q<T> c3584q = this.f12098a;
            c3584q.m5554f(i11, i10 + i11);
            this.f12101d = 0;
            this.f12100c = C3585r.m5559d(c3584q);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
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

    /* JADX INFO: renamed from: d */
    public final void m5577d() {
        if (C3585r.m5559d(this.f12098a) != this.f12100c) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List
    public final T get(int i10) {
        m5577d();
        C3585r.m5556a(i10, this.f12101d);
        return this.f12098a.get(this.f12099b + i10);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        m5577d();
        int i10 = this.f12101d;
        int i11 = this.f12099b;
        Iterator<Integer> it = C23539j.m29866n(i11, i10 + i11).iterator();
        while (it.hasNext()) {
            int iMo2110a = ((AbstractC10052D) it).mo2110a();
            if (C19981l.m26521c(obj, this.f12098a.get(iMo2110a))) {
                return iMo2110a - i11;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f12101d == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        m5577d();
        int i10 = this.f12101d;
        int i11 = this.f12099b;
        for (int i12 = (i10 + i11) - 1; i12 >= i11; i12--) {
            if (C19981l.m26521c(obj, this.f12098a.get(i12))) {
                return i12 - i11;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (true) {
            boolean z10 = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z10) {
                    z10 = true;
                }
            }
            return z10;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        int i10;
        AbstractC0733c abstractC0733c;
        AbstractC3574g abstractC3574gM5537j;
        boolean zM5557b;
        m5577d();
        C3584q<T> c3584q = this.f12098a;
        int i11 = this.f12099b;
        int i12 = this.f12101d + i11;
        int size = c3584q.size();
        do {
            synchronized (C3585r.f12061a) {
                C3589v c3589v = c3584q.f12060a;
                C19981l.m26523e(c3589v, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C3589v c3589v2 = (C3589v) C3581n.m5535h(c3589v);
                i10 = c3589v2.f12093d;
                abstractC0733c = c3589v2.f12092c;
                Unit unit = Unit.f64582a;
            }
            C19981l.m26522d(abstractC0733c);
            C0738h c0738hMo1302q = abstractC0733c.mo1302q();
            c0738hMo1302q.subList(i11, i12).retainAll(collection);
            AbstractC0733c abstractC0733cM1341f = c0738hMo1302q.m1341f();
            if (C19981l.m26521c(abstractC0733cM1341f, abstractC0733c)) {
                break;
            }
            C3589v c3589v3 = c3584q.f12060a;
            C19981l.m26523e(c3589v3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (C3581n.f12048c) {
                abstractC3574gM5537j = C3581n.m5537j();
                zM5557b = C3585r.m5557b((C3589v) C3581n.m5550w(c3589v3, c3584q, abstractC3574gM5537j), i10, abstractC0733cM1341f, true);
            }
            C3581n.m5541n(abstractC3574gM5537j, c3584q);
        } while (!zM5557b);
        int size2 = size - c3584q.size();
        if (size2 > 0) {
            this.f12100c = C3585r.m5559d(this.f12098a);
            this.f12101d -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final T set(int i10, T t9) {
        C3585r.m5556a(i10, this.f12101d);
        m5577d();
        int i11 = i10 + this.f12099b;
        C3584q<T> c3584q = this.f12098a;
        T t10 = c3584q.set(i11, t9);
        this.f12100c = C3585r.m5559d(c3584q);
        return t10;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f12101d;
    }

    @Override // java.util.List
    public final List<T> subList(int i10, int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= this.f12101d)) {
            C25535K0.m31694a("fromIndex or toIndex are out of bounds");
        }
        m5577d();
        int i12 = this.f12099b;
        return new C3593z(this.f12098a, i10 + i12, i11 + i12);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return C19975f.m26517a(this);
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator(int i10) {
        m5577d();
        C19962D c19962d = new C19962D();
        c19962d.f64585a = i10 - 1;
        return new a(c19962d, this);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) C19975f.m26518b(this, tArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection<? extends T> collection) {
        m5577d();
        int i11 = i10 + this.f12099b;
        C3584q<T> c3584q = this.f12098a;
        boolean zAddAll = c3584q.addAll(i11, collection);
        if (zAddAll) {
            this.f12101d = collection.size() + this.f12101d;
            this.f12100c = C3585r.m5559d(c3584q);
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final T remove(int i10) {
        m5577d();
        int i11 = this.f12099b + i10;
        C3584q<T> c3584q = this.f12098a;
        T tRemove = c3584q.remove(i11);
        this.f12101d--;
        this.f12100c = C3585r.m5559d(c3584q);
        return tRemove;
    }

    @Override // java.util.List
    public final void add(int i10, T t9) {
        m5577d();
        int i11 = this.f12099b + i10;
        C3584q<T> c3584q = this.f12098a;
        c3584q.add(i11, t9);
        this.f12101d++;
        this.f12100c = C3585r.m5559d(c3584q);
    }
}
