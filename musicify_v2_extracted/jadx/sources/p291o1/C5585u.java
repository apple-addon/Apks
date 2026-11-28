package p291o1;

import F.D;
import F.H;
import O0.i;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.jvm.internal.C5262f;
import kotlin.jvm.internal.l;
import p042bi.o;
import p242la.C5335f0;

/* JADX INFO: renamed from: o1.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5585u implements List<i.c>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H<Object> f66798a = new H<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f66799b = new D(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f66800c = -1;

    /* JADX INFO: renamed from: o1.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements List<i.c>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f66805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f66806b;

        public b(int i10, int i11) {
            this.f66805a = i10;
            this.f66806b = i11;
        }

        @Override // java.util.List
        public final /* bridge */ /* synthetic */ void add(int i10, i.c cVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public final boolean addAll(int i10, Collection<? extends i.c> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final /* bridge */ /* synthetic */ void addFirst(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final /* bridge */ /* synthetic */ void addLast(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object obj) {
            return (obj instanceof i.c) && indexOf((i.c) obj) != -1;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains((i.c) it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public final i.c get(int i10) {
            Object objB = C5585u.this.f66798a.b(i10 + this.f66805a);
            l.e(objB, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (i.c) objB;
        }

        @Override // java.util.List
        public final int indexOf(Object obj) {
            if (!(obj instanceof i.c)) {
                return -1;
            }
            i.c cVar = (i.c) obj;
            int i10 = this.f66805a;
            int i11 = this.f66806b;
            if (i10 <= i11) {
                int i12 = i10;
                while (!l.c(C5585u.this.f66798a.b(i12), cVar)) {
                    if (i12 != i11) {
                        i12++;
                    }
                }
                return i12 - i10;
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return size() == 0;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final Iterator<i.c> iterator() {
            int i10 = this.f66805a;
            return C5585u.this.new a(i10, i10, this.f66806b);
        }

        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            if (!(obj instanceof i.c)) {
                return -1;
            }
            i.c cVar = (i.c) obj;
            int i10 = this.f66806b;
            int i11 = this.f66805a;
            if (i11 <= i10) {
                while (!l.c(C5585u.this.f66798a.b(i10), cVar)) {
                    if (i10 != i11) {
                        i10--;
                    }
                }
                return i10 - i11;
            }
            return -1;
        }

        @Override // java.util.List
        public final ListIterator<i.c> listIterator() {
            int i10 = this.f66805a;
            return C5585u.this.new a(i10, i10, this.f66806b);
        }

        @Override // java.util.List
        public final /* bridge */ /* synthetic */ i.c remove(int i10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final /* bridge */ /* synthetic */ Object removeFirst() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final /* bridge */ /* synthetic */ Object removeLast() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public final void replaceAll(UnaryOperator<i.c> unaryOperator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public final /* bridge */ /* synthetic */ i.c set(int i10, i.c cVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
            return this.f66806b - this.f66805a;
        }

        @Override // java.util.List
        public final void sort(Comparator<? super i.c> comparator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public final List<i.c> subList(int i10, int i11) {
            int i12 = this.f66805a;
            return C5585u.this.new b(i10 + i12, i12 + i11);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray() {
            return C5262f.a(this);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ /* synthetic */ boolean add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final boolean addAll(Collection<? extends i.c> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public final ListIterator<i.c> listIterator(int i10) {
            int i11 = this.f66805a;
            int i12 = this.f66806b;
            return C5585u.this.new a(i10 + i11, i11, i12);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) C5262f.b(this, tArr);
        }
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i10, i.c cVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection<? extends i.c> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addFirst(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addLast(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f66800c = -1;
        this.f66798a.j();
        this.f66799b.f3662b = 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof i.c) && indexOf((i.c) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<?> collection) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((i.c) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final long d() {
        long jB = Ij.b.b(Float.POSITIVE_INFINITY, false, false);
        int i10 = this.f66800c + 1;
        int iS = o.s(this);
        if (i10 > iS) {
            return jB;
        }
        while (true) {
            D d10 = this.f66799b;
            if (i10 < 0) {
                d10.getClass();
                break;
            }
            if (i10 >= d10.f3662b) {
                break;
            }
            long j10 = d10.f3661a[i10];
            if (C5581p.a(j10, jB) < 0) {
                jB = j10;
            }
            if ((C5581p.b(jB) < 0.0f && C5581p.d(jB)) || i10 == iS) {
                return jB;
            }
            i10++;
        }
        E.a.m("Index must be between 0 and size");
        throw null;
    }

    public final void e(int i10, int i11) {
        if (i10 >= i11) {
            return;
        }
        this.f66798a.m(i10, i11);
        D d10 = this.f66799b;
        if (i10 >= 0) {
            int i12 = d10.f3662b;
            if (i10 <= i12 && i11 >= 0 && i11 <= i12) {
                if (i11 < i10) {
                    E.a.l("The end index must be < start index");
                    throw null;
                }
                if (i11 != i10) {
                    if (i11 < i12) {
                        long[] jArr = d10.f3661a;
                        C5335f0.j(jArr, jArr, i10, i11, i12);
                    }
                    d10.f3662b -= i11 - i10;
                    return;
                }
                return;
            }
        } else {
            d10.getClass();
        }
        E.a.m("Index must be between 0 and size");
        throw null;
    }

    @Override // java.util.List
    public final i.c get(int i10) {
        Object objB = this.f66798a.b(i10);
        l.e(objB, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (i.c) objB;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof i.c)) {
            return -1;
        }
        i.c cVar = (i.c) obj;
        int iS = o.s(this);
        if (iS >= 0) {
            int i10 = 0;
            while (!l.c(this.f66798a.b(i10), cVar)) {
                if (i10 != iS) {
                    i10++;
                }
            }
            return i10;
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f66798a.d();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<i.c> iterator() {
        return new a(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof i.c)) {
            return -1;
        }
        i.c cVar = (i.c) obj;
        for (int iS = o.s(this); -1 < iS; iS--) {
            if (l.c(this.f66798a.b(iS), cVar)) {
                return iS;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator<i.c> listIterator() {
        return new a(this, 0, 7);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ i.c remove(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeFirst() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeLast() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator<i.c> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ i.c set(int i10, i.c cVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f66798a.f3527b;
    }

    @Override // java.util.List
    public final void sort(Comparator<? super i.c> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List<i.c> subList(int i10, int i11) {
        return new b(i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return C5262f.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends i.c> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator<i.c> listIterator(int i10) {
        return new a(this, i10, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) C5262f.b(this, tArr);
    }

    /* JADX INFO: renamed from: o1.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements ListIterator<i.c>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f66801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f66802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f66803c;

        public a(C5585u c5585u, int i10, int i11) {
            this((i11 & 1) != 0 ? 0 : i10, 0, c5585u.f66798a.f3527b);
        }

        @Override // java.util.ListIterator
        public final /* bridge */ /* synthetic */ void add(i.c cVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f66801a < this.f66803c;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f66801a > this.f66802b;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            H<Object> h3 = C5585u.this.f66798a;
            int i10 = this.f66801a;
            this.f66801a = i10 + 1;
            Object objB = h3.b(i10);
            l.e(objB, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (i.c) objB;
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f66801a - this.f66802b;
        }

        @Override // java.util.ListIterator
        public final i.c previous() {
            H<Object> h3 = C5585u.this.f66798a;
            int i10 = this.f66801a - 1;
            this.f66801a = i10;
            Object objB = h3.b(i10);
            l.e(objB, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (i.c) objB;
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return (this.f66801a - this.f66802b) - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public final /* bridge */ /* synthetic */ void set(i.c cVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public a(int i10, int i11, int i12) {
            this.f66801a = i10;
            this.f66802b = i11;
            this.f66803c = i12;
        }
    }
}
