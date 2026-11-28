package p786o1;

import bi.C10076o;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.jvm.internal.C19975f;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p087E.C0911a;
import p108F.C1177D;
import p108F.C1181H;
import p190Ij.C2430b;
import p294O0.InterfaceC4280i;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: o1.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21028u implements List<InterfaceC4280i.c>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final C1181H<Object> f68472a = new C1181H<>(16);

    /* JADX INFO: renamed from: b */
    public final C1177D f68473b = new C1177D(16);

    /* JADX INFO: renamed from: c */
    public int f68474c = -1;

    /* JADX INFO: renamed from: o1.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements List<InterfaceC4280i.c>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final int f68479a;

        /* JADX INFO: renamed from: b */
        public final int f68480b;

        public b(int i10, int i11) {
            this.f68479a = i10;
            this.f68480b = i11;
        }

        @Override // java.util.List
        public final /* bridge */ /* synthetic */ void add(int i10, InterfaceC4280i.c cVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public final boolean addAll(int i10, Collection<? extends InterfaceC4280i.c> collection) {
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
            return (obj instanceof InterfaceC4280i.c) && indexOf((InterfaceC4280i.c) obj) != -1;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains((InterfaceC4280i.c) it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List
        public final InterfaceC4280i.c get(int i10) {
            Object objM2061b = C21028u.this.f68472a.m2061b(i10 + this.f68479a);
            C19981l.m26523e(objM2061b, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (InterfaceC4280i.c) objM2061b;
        }

        @Override // java.util.List
        public final int indexOf(Object obj) {
            if (!(obj instanceof InterfaceC4280i.c)) {
                return -1;
            }
            InterfaceC4280i.c cVar = (InterfaceC4280i.c) obj;
            int i10 = this.f68479a;
            int i11 = this.f68480b;
            if (i10 <= i11) {
                int i12 = i10;
                while (!C19981l.m26521c(C21028u.this.f68472a.m2061b(i12), cVar)) {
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
        public final Iterator<InterfaceC4280i.c> iterator() {
            int i10 = this.f68479a;
            return C21028u.this.new a(i10, i10, this.f68480b);
        }

        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            if (!(obj instanceof InterfaceC4280i.c)) {
                return -1;
            }
            InterfaceC4280i.c cVar = (InterfaceC4280i.c) obj;
            int i10 = this.f68480b;
            int i11 = this.f68479a;
            if (i11 <= i10) {
                while (!C19981l.m26521c(C21028u.this.f68472a.m2061b(i10), cVar)) {
                    if (i10 != i11) {
                        i10--;
                    }
                }
                return i10 - i11;
            }
            return -1;
        }

        @Override // java.util.List
        public final ListIterator<InterfaceC4280i.c> listIterator() {
            int i10 = this.f68479a;
            return C21028u.this.new a(i10, i10, this.f68480b);
        }

        @Override // java.util.List
        public final /* bridge */ /* synthetic */ InterfaceC4280i.c remove(int i10) {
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
        public final void replaceAll(UnaryOperator<InterfaceC4280i.c> unaryOperator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public final /* bridge */ /* synthetic */ InterfaceC4280i.c set(int i10, InterfaceC4280i.c cVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final int size() {
            return this.f68480b - this.f68479a;
        }

        @Override // java.util.List
        public final void sort(Comparator<? super InterfaceC4280i.c> comparator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public final List<InterfaceC4280i.c> subList(int i10, int i11) {
            int i12 = this.f68479a;
            return C21028u.this.new b(i10 + i12, i12 + i11);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray() {
            return C19975f.m26517a(this);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ /* synthetic */ boolean add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final boolean addAll(Collection<? extends InterfaceC4280i.c> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public final ListIterator<InterfaceC4280i.c> listIterator(int i10) {
            int i11 = this.f68479a;
            int i12 = this.f68480b;
            return C21028u.this.new a(i10 + i11, i11, i12);
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) C19975f.m26518b(this, tArr);
        }
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i10, InterfaceC4280i.c cVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection<? extends InterfaceC4280i.c> collection) {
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
        this.f68474c = -1;
        this.f68472a.m2027j();
        this.f68473b.f3672b = 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof InterfaceC4280i.c) && indexOf((InterfaceC4280i.c) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<?> collection) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((InterfaceC4280i.c) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final long m27796d() {
        long jM3828b = C2430b.m3828b(Float.POSITIVE_INFINITY, false, false);
        int i10 = this.f68474c + 1;
        int iM14389s = C10076o.m14389s(this);
        if (i10 > iM14389s) {
            return jM3828b;
        }
        while (true) {
            C1177D c1177d = this.f68473b;
            if (i10 < 0) {
                c1177d.getClass();
                break;
            }
            if (i10 >= c1177d.f3672b) {
                break;
            }
            long j10 = c1177d.f3671a[i10];
            if (C21018p.m27780a(j10, jM3828b) < 0) {
                jM3828b = j10;
            }
            if ((C21018p.m27781b(jM3828b) < 0.0f && C21018p.m27783d(jM3828b)) || i10 == iM14389s) {
                return jM3828b;
            }
            i10++;
        }
        C0911a.m1580m("Index must be between 0 and size");
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public final void m27797e(int i10, int i11) {
        if (i10 >= i11) {
            return;
        }
        this.f68472a.m2030m(i10, i11);
        C1177D c1177d = this.f68473b;
        if (i10 >= 0) {
            int i12 = c1177d.f3672b;
            if (i10 <= i12 && i11 >= 0 && i11 <= i12) {
                if (i11 < i10) {
                    C0911a.m1579l("The end index must be < start index");
                    throw null;
                }
                if (i11 != i10) {
                    if (i11 < i12) {
                        long[] jArr = c1177d.f3671a;
                        C20236f0.m26728j(jArr, jArr, i10, i11, i12);
                    }
                    c1177d.f3672b -= i11 - i10;
                    return;
                }
                return;
            }
        } else {
            c1177d.getClass();
        }
        C0911a.m1580m("Index must be between 0 and size");
        throw null;
    }

    @Override // java.util.List
    public final InterfaceC4280i.c get(int i10) {
        Object objM2061b = this.f68472a.m2061b(i10);
        C19981l.m26523e(objM2061b, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (InterfaceC4280i.c) objM2061b;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof InterfaceC4280i.c)) {
            return -1;
        }
        InterfaceC4280i.c cVar = (InterfaceC4280i.c) obj;
        int iM14389s = C10076o.m14389s(this);
        if (iM14389s >= 0) {
            int i10 = 0;
            while (!C19981l.m26521c(this.f68472a.m2061b(i10), cVar)) {
                if (i10 != iM14389s) {
                    i10++;
                }
            }
            return i10;
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f68472a.m2063d();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<InterfaceC4280i.c> iterator() {
        return new a(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof InterfaceC4280i.c)) {
            return -1;
        }
        InterfaceC4280i.c cVar = (InterfaceC4280i.c) obj;
        for (int iM14389s = C10076o.m14389s(this); -1 < iM14389s; iM14389s--) {
            if (C19981l.m26521c(this.f68472a.m2061b(iM14389s), cVar)) {
                return iM14389s;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator<InterfaceC4280i.c> listIterator() {
        return new a(this, 0, 7);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ InterfaceC4280i.c remove(int i10) {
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
    public final void replaceAll(UnaryOperator<InterfaceC4280i.c> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ InterfaceC4280i.c set(int i10, InterfaceC4280i.c cVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f68472a.f3537b;
    }

    @Override // java.util.List
    public final void sort(Comparator<? super InterfaceC4280i.c> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List<InterfaceC4280i.c> subList(int i10, int i11) {
        return new b(i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return C19975f.m26517a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends InterfaceC4280i.c> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator<InterfaceC4280i.c> listIterator(int i10) {
        return new a(this, i10, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) C19975f.m26518b(this, tArr);
    }

    /* JADX INFO: renamed from: o1.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements ListIterator<InterfaceC4280i.c>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public int f68475a;

        /* JADX INFO: renamed from: b */
        public final int f68476b;

        /* JADX INFO: renamed from: c */
        public final int f68477c;

        public a(C21028u c21028u, int i10, int i11) {
            this((i11 & 1) != 0 ? 0 : i10, 0, c21028u.f68472a.f3537b);
        }

        @Override // java.util.ListIterator
        public final /* bridge */ /* synthetic */ void add(InterfaceC4280i.c cVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f68475a < this.f68477c;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f68475a > this.f68476b;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final Object next() {
            C1181H<Object> c1181h = C21028u.this.f68472a;
            int i10 = this.f68475a;
            this.f68475a = i10 + 1;
            Object objM2061b = c1181h.m2061b(i10);
            C19981l.m26523e(objM2061b, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (InterfaceC4280i.c) objM2061b;
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f68475a - this.f68476b;
        }

        @Override // java.util.ListIterator
        public final InterfaceC4280i.c previous() {
            C1181H<Object> c1181h = C21028u.this.f68472a;
            int i10 = this.f68475a - 1;
            this.f68475a = i10;
            Object objM2061b = c1181h.m2061b(i10);
            C19981l.m26523e(objM2061b, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (InterfaceC4280i.c) objM2061b;
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return (this.f68475a - this.f68476b) - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public final /* bridge */ /* synthetic */ void set(InterfaceC4280i.c cVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public a(int i10, int i11, int i12) {
            this.f68475a = i10;
            this.f68476b = i11;
            this.f68477c = i12;
        }
    }
}
