package M0;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.internal.C5262f;
import kotlin.jvm.internal.D;
import p506z0.K0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z<T> implements List<T>, p328pi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q<T> f11957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11960d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements ListIterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ D f11961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ z<T> f11962b;

        public a(D d10, z<T> zVar) {
            this.f11961a = d10;
            this.f11962b = zVar;
        }

        @Override // java.util.ListIterator
        public final void add(Object obj) {
            throw new IllegalStateException("Cannot modify a state list through an iterator");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f11961a.f62967a < this.f11962b.f11960d - 1;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f11961a.f62967a >= 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
            D d10 = this.f11961a;
            int i10 = d10.f62967a + 1;
            z<T> zVar = this.f11962b;
            r.a(i10, zVar.f11960d);
            d10.f62967a = i10;
            return zVar.get(i10);
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f11961a.f62967a + 1;
        }

        @Override // java.util.ListIterator
        public final T previous() {
            D d10 = this.f11961a;
            int i10 = d10.f62967a;
            z<T> zVar = this.f11962b;
            r.a(i10, zVar.f11960d);
            d10.f62967a = i10 - 1;
            return zVar.get(i10);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f11961a.f62967a;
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

    public z(q<T> qVar, int i10, int i11) {
        this.f11957a = qVar;
        this.f11958b = i10;
        this.f11959c = r.d(qVar);
        this.f11960d = i11 - i10;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(T t9) {
        d();
        int i10 = this.f11958b + this.f11960d;
        q<T> qVar = this.f11957a;
        qVar.add(i10, t9);
        this.f11960d++;
        this.f11959c = r.d(qVar);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends T> collection) {
        return addAll(this.f11960d, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.f11960d > 0) {
            d();
            int i10 = this.f11960d;
            int i11 = this.f11958b;
            q<T> qVar = this.f11957a;
            qVar.f(i11, i10 + i11);
            this.f11960d = 0;
            this.f11959c = r.d(qVar);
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

    public final void d() {
        if (r.d(this.f11957a) != this.f11959c) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List
    public final T get(int i10) {
        d();
        r.a(i10, this.f11960d);
        return this.f11957a.get(this.f11958b + i10);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        d();
        int i10 = this.f11960d;
        int i11 = this.f11958b;
        Iterator<Integer> it = p425ui.j.n(i11, i10 + i11).iterator();
        while (it.hasNext()) {
            int iA = ((p042bi.D) it).a();
            if (kotlin.jvm.internal.l.c(obj, this.f11957a.get(iA))) {
                return iA - i11;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f11960d == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<T> iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        d();
        int i10 = this.f11960d;
        int i11 = this.f11958b;
        for (int i12 = (i10 + i11) - 1; i12 >= i11; i12--) {
            if (kotlin.jvm.internal.l.c(obj, this.f11957a.get(i12))) {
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
        D0.c cVar;
        g gVarJ;
        boolean zB;
        d();
        q<T> qVar = this.f11957a;
        int i11 = this.f11958b;
        int i12 = this.f11960d + i11;
        int size = qVar.size();
        do {
            synchronized (r.f11921a) {
                v vVar = qVar.f11920a;
                kotlin.jvm.internal.l.e(vVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                v vVar2 = (v) n.h(vVar);
                i10 = vVar2.f11952d;
                cVar = vVar2.f11951c;
                Unit unit = Unit.f62964a;
            }
            kotlin.jvm.internal.l.d(cVar);
            D0.h hVarQ = cVar.q();
            hVarQ.subList(i11, i12).retainAll(collection);
            D0.c cVarF = hVarQ.f();
            if (kotlin.jvm.internal.l.c(cVarF, cVar)) {
                break;
            }
            v vVar3 = qVar.f11920a;
            kotlin.jvm.internal.l.e(vVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f11908c) {
                gVarJ = n.j();
                zB = r.b((v) n.w(vVar3, qVar, gVarJ), i10, cVarF, true);
            }
            n.n(gVarJ, qVar);
        } while (!zB);
        int size2 = size - qVar.size();
        if (size2 > 0) {
            this.f11959c = r.d(this.f11957a);
            this.f11960d -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final T set(int i10, T t9) {
        r.a(i10, this.f11960d);
        d();
        int i11 = i10 + this.f11958b;
        q<T> qVar = this.f11957a;
        T t10 = qVar.set(i11, t9);
        this.f11959c = r.d(qVar);
        return t10;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f11960d;
    }

    @Override // java.util.List
    public final List<T> subList(int i10, int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= this.f11960d)) {
            K0.a("fromIndex or toIndex are out of bounds");
        }
        d();
        int i12 = this.f11958b;
        return new z(this.f11957a, i10 + i12, i11 + i12);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return C5262f.a(this);
    }

    @Override // java.util.List
    public final ListIterator<T> listIterator(int i10) {
        d();
        D d10 = new D();
        d10.f62967a = i10 - 1;
        return new a(d10, this);
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) C5262f.b(this, tArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection<? extends T> collection) {
        d();
        int i11 = i10 + this.f11958b;
        q<T> qVar = this.f11957a;
        boolean zAddAll = qVar.addAll(i11, collection);
        if (zAddAll) {
            this.f11960d = collection.size() + this.f11960d;
            this.f11959c = r.d(qVar);
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final T remove(int i10) {
        d();
        int i11 = this.f11958b + i10;
        q<T> qVar = this.f11957a;
        T tRemove = qVar.remove(i11);
        this.f11960d--;
        this.f11959c = r.d(qVar);
        return tRemove;
    }

    @Override // java.util.List
    public final void add(int i10, T t9) {
        d();
        int i11 = this.f11958b + i10;
        q<T> qVar = this.f11957a;
        qVar.add(i11, t9);
        this.f11960d++;
        this.f11959c = r.d(qVar);
    }
}
