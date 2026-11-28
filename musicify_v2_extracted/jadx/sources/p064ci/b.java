package p064ci;

import J3.r;
import Ji.e;
import com.google.android.exoplayer2.util.Log;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.l;
import p042bi.AbstractC3139c;
import p042bi.AbstractC3143g;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<E> extends AbstractC3143g<E> implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f37301d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E[] f37302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f37304c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<E> extends AbstractC3143g<E> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public E[] f37305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f37306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f37307c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a<E> f37308d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final b<E> f37309e;

        /* JADX INFO: renamed from: ci.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0453a<E> implements ListIterator<E>, p328pi.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final a<E> f37310a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f37311b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f37312c = -1;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f37313d;

            public C0453a(a<E> aVar, int i10) {
                this.f37310a = aVar;
                this.f37311b = i10;
                this.f37313d = ((AbstractList) aVar).modCount;
            }

            public final void a() {
                if (((AbstractList) this.f37310a.f37309e).modCount != this.f37313d) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public final void add(E e10) {
                a();
                int i10 = this.f37311b;
                this.f37311b = i10 + 1;
                a<E> aVar = this.f37310a;
                aVar.add(i10, e10);
                this.f37312c = -1;
                this.f37313d = ((AbstractList) aVar).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final boolean hasNext() {
                return this.f37311b < this.f37310a.f37307c;
            }

            @Override // java.util.ListIterator
            public final boolean hasPrevious() {
                return this.f37311b > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final E next() {
                a();
                int i10 = this.f37311b;
                a<E> aVar = this.f37310a;
                if (i10 >= aVar.f37307c) {
                    throw new NoSuchElementException();
                }
                this.f37311b = i10 + 1;
                this.f37312c = i10;
                return aVar.f37305a[aVar.f37306b + i10];
            }

            @Override // java.util.ListIterator
            public final int nextIndex() {
                return this.f37311b;
            }

            @Override // java.util.ListIterator
            public final E previous() {
                a();
                int i10 = this.f37311b;
                if (i10 <= 0) {
                    throw new NoSuchElementException();
                }
                int i11 = i10 - 1;
                this.f37311b = i11;
                this.f37312c = i11;
                a<E> aVar = this.f37310a;
                return aVar.f37305a[aVar.f37306b + i11];
            }

            @Override // java.util.ListIterator
            public final int previousIndex() {
                return this.f37311b - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final void remove() {
                a();
                int i10 = this.f37312c;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                a<E> aVar = this.f37310a;
                aVar.e(i10);
                this.f37311b = this.f37312c;
                this.f37312c = -1;
                this.f37313d = ((AbstractList) aVar).modCount;
            }

            @Override // java.util.ListIterator
            public final void set(E e10) {
                a();
                int i10 = this.f37312c;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.f37310a.set(i10, e10);
            }
        }

        public a(E[] backing, int i10, int i11, a<E> aVar, b<E> root) {
            l.g(backing, "backing");
            l.g(root, "root");
            this.f37305a = backing;
            this.f37306b = i10;
            this.f37307c = i11;
            this.f37308d = aVar;
            this.f37309e = root;
            ((AbstractList) this).modCount = ((AbstractList) root).modCount;
        }

        private final Object writeReplace() throws NotSerializableException {
            if (this.f37309e.f37304c) {
                return new g(0, this);
            }
            throw new NotSerializableException("The list cannot be serialized while it is being built.");
        }

        public final void A(int i10, int i11) {
            if (i11 > 0) {
                ((AbstractList) this).modCount++;
            }
            a<E> aVar = this.f37308d;
            if (aVar != null) {
                aVar.A(i10, i11);
            } else {
                b bVar = b.f37301d;
                this.f37309e.A(i10, i11);
            }
            this.f37307c -= i11;
        }

        public final int B(int i10, int i11, Collection<? extends E> collection, boolean z10) {
            int iB;
            a<E> aVar = this.f37308d;
            if (aVar != null) {
                iB = aVar.B(i10, i11, collection, z10);
            } else {
                b bVar = b.f37301d;
                iB = this.f37309e.B(i10, i11, collection, z10);
            }
            if (iB > 0) {
                ((AbstractList) this).modCount++;
            }
            this.f37307c -= iB;
            return iB;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean add(E e10) {
            u();
            s();
            q(this.f37306b + this.f37307c, e10);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean addAll(Collection<? extends E> elements) {
            l.g(elements, "elements");
            u();
            s();
            int size = elements.size();
            g(this.f37306b + this.f37307c, elements, size);
            return size > 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
            u();
            s();
            A(this.f37306b, this.f37307c);
        }

        @Override // p042bi.AbstractC3143g
        public final int d() {
            s();
            return this.f37307c;
        }

        @Override // p042bi.AbstractC3143g
        public final E e(int i10) {
            u();
            s();
            int i11 = this.f37307c;
            if (i10 < 0 || i10 >= i11) {
                throw new IndexOutOfBoundsException(r.d(i10, i11, "index: ", ", size: "));
            }
            return y(this.f37306b + i10);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final boolean equals(Object obj) {
            s();
            if (obj == this) {
                return true;
            }
            if (obj instanceof List) {
                return e.c(this.f37305a, this.f37306b, this.f37307c, (List) obj);
            }
            return false;
        }

        public final void g(int i10, Collection<? extends E> collection, int i11) {
            ((AbstractList) this).modCount++;
            b<E> bVar = this.f37309e;
            a<E> aVar = this.f37308d;
            if (aVar != null) {
                aVar.g(i10, collection, i11);
            } else {
                b bVar2 = b.f37301d;
                bVar.g(i10, collection, i11);
            }
            this.f37305a = bVar.f37302a;
            this.f37307c += i11;
        }

        @Override // java.util.AbstractList, java.util.List
        public final E get(int i10) {
            s();
            int i11 = this.f37307c;
            if (i10 < 0 || i10 >= i11) {
                throw new IndexOutOfBoundsException(r.d(i10, i11, "index: ", ", size: "));
            }
            return this.f37305a[this.f37306b + i10];
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final int hashCode() {
            s();
            E[] eArr = this.f37305a;
            int i10 = this.f37307c;
            int iHashCode = 1;
            for (int i11 = 0; i11 < i10; i11++) {
                E e10 = eArr[this.f37306b + i11];
                iHashCode = (iHashCode * 31) + (e10 != null ? e10.hashCode() : 0);
            }
            return iHashCode;
        }

        @Override // java.util.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            s();
            for (int i10 = 0; i10 < this.f37307c; i10++) {
                if (l.c(this.f37305a[this.f37306b + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean isEmpty() {
            s();
            return this.f37307c == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public final Iterator<E> iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            s();
            for (int i10 = this.f37307c - 1; i10 >= 0; i10--) {
                if (l.c(this.f37305a[this.f37306b + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public final ListIterator<E> listIterator() {
            return listIterator(0);
        }

        public final void q(int i10, E e10) {
            ((AbstractList) this).modCount++;
            b<E> bVar = this.f37309e;
            a<E> aVar = this.f37308d;
            if (aVar != null) {
                aVar.q(i10, e10);
            } else {
                b bVar2 = b.f37301d;
                bVar.q(i10, e10);
            }
            this.f37305a = bVar.f37302a;
            this.f37307c++;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean remove(Object obj) {
            u();
            s();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                e(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean removeAll(Collection<?> elements) {
            l.g(elements, "elements");
            u();
            s();
            return B(this.f37306b, this.f37307c, elements, false) > 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean retainAll(Collection<?> elements) {
            l.g(elements, "elements");
            u();
            s();
            return B(this.f37306b, this.f37307c, elements, true) > 0;
        }

        public final void s() {
            if (((AbstractList) this.f37309e).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public final E set(int i10, E e10) {
            u();
            s();
            int i11 = this.f37307c;
            if (i10 < 0 || i10 >= i11) {
                throw new IndexOutOfBoundsException(r.d(i10, i11, "index: ", ", size: "));
            }
            E[] eArr = this.f37305a;
            int i12 = this.f37306b;
            E e11 = eArr[i12 + i10];
            eArr[i12 + i10] = e10;
            return e11;
        }

        @Override // java.util.AbstractList, java.util.List
        public final List<E> subList(int i10, int i11) {
            AbstractC3139c.a.b(i10, i11, this.f37307c);
            return new a(this.f37305a, this.f37306b + i10, i11 - i10, this, this.f37309e);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final <T> T[] toArray(T[] array) {
            l.g(array, "array");
            s();
            int length = array.length;
            int i10 = this.f37307c;
            int i11 = this.f37306b;
            if (length < i10) {
                T[] tArr = (T[]) Arrays.copyOfRange(this.f37305a, i11, i10 + i11, array.getClass());
                l.f(tArr, "copyOfRange(...)");
                return tArr;
            }
            C5335f0.g(0, i11, i10 + i11, this.f37305a, array);
            int i12 = this.f37307c;
            if (i12 < array.length) {
                array[i12] = null;
            }
            return array;
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            s();
            return e.d(this.f37305a, this.f37306b, this.f37307c, this);
        }

        public final void u() {
            if (this.f37309e.f37304c) {
                throw new UnsupportedOperationException();
            }
        }

        public final E y(int i10) {
            E eY;
            ((AbstractList) this).modCount++;
            a<E> aVar = this.f37308d;
            if (aVar != null) {
                eY = aVar.y(i10);
            } else {
                b bVar = b.f37301d;
                eY = this.f37309e.y(i10);
            }
            this.f37307c--;
            return eY;
        }

        @Override // java.util.AbstractList, java.util.List
        public final ListIterator<E> listIterator(int i10) {
            s();
            int i11 = this.f37307c;
            if (i10 < 0 || i10 > i11) {
                throw new IndexOutOfBoundsException(r.d(i10, i11, "index: ", ", size: "));
            }
            return new C0453a(this, i10);
        }

        @Override // java.util.AbstractList, java.util.List
        public final void add(int i10, E e10) {
            u();
            s();
            int i11 = this.f37307c;
            if (i10 >= 0 && i10 <= i11) {
                q(this.f37306b + i10, e10);
                return;
            }
            throw new IndexOutOfBoundsException(r.d(i10, i11, "index: ", ", size: "));
        }

        @Override // java.util.AbstractList, java.util.List
        public final boolean addAll(int i10, Collection<? extends E> elements) {
            l.g(elements, "elements");
            u();
            s();
            int i11 = this.f37307c;
            if (i10 >= 0 && i10 <= i11) {
                int size = elements.size();
                g(this.f37306b + i10, elements, size);
                return size > 0;
            }
            throw new IndexOutOfBoundsException(r.d(i10, i11, "index: ", ", size: "));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final Object[] toArray() {
            s();
            E[] eArr = this.f37305a;
            int i10 = this.f37307c;
            int i11 = this.f37306b;
            return C5335f0.n(eArr, i11, i10 + i11);
        }
    }

    /* JADX INFO: renamed from: ci.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0454b<E> implements ListIterator<E>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<E> f37314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37315b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f37316c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f37317d;

        public C0454b(b<E> bVar, int i10) {
            this.f37314a = bVar;
            this.f37315b = i10;
            this.f37317d = ((AbstractList) bVar).modCount;
        }

        public final void a() {
            if (((AbstractList) this.f37314a).modCount != this.f37317d) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public final void add(E e10) {
            a();
            int i10 = this.f37315b;
            this.f37315b = i10 + 1;
            b<E> bVar = this.f37314a;
            bVar.add(i10, e10);
            this.f37316c = -1;
            this.f37317d = ((AbstractList) bVar).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f37315b < this.f37314a.f37303b;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f37315b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final E next() {
            a();
            int i10 = this.f37315b;
            b<E> bVar = this.f37314a;
            if (i10 >= bVar.f37303b) {
                throw new NoSuchElementException();
            }
            this.f37315b = i10 + 1;
            this.f37316c = i10;
            return bVar.f37302a[i10];
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f37315b;
        }

        @Override // java.util.ListIterator
        public final E previous() {
            a();
            int i10 = this.f37315b;
            if (i10 <= 0) {
                throw new NoSuchElementException();
            }
            int i11 = i10 - 1;
            this.f37315b = i11;
            this.f37316c = i11;
            return this.f37314a.f37302a[i11];
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f37315b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            a();
            int i10 = this.f37316c;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            b<E> bVar = this.f37314a;
            bVar.e(i10);
            this.f37315b = this.f37316c;
            this.f37316c = -1;
            this.f37317d = ((AbstractList) bVar).modCount;
        }

        @Override // java.util.ListIterator
        public final void set(E e10) {
            a();
            int i10 = this.f37316c;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.f37314a.set(i10, e10);
        }
    }

    static {
        b bVar = new b(0);
        bVar.f37304c = true;
        f37301d = bVar;
    }

    public b(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.f37302a = (E[]) new Object[i10];
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.f37304c) {
            return new g(0, this);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    public final void A(int i10, int i11) {
        if (i11 > 0) {
            ((AbstractList) this).modCount++;
        }
        E[] eArr = this.f37302a;
        C5335f0.g(i10, i10 + i11, this.f37303b, eArr, eArr);
        E[] eArr2 = this.f37302a;
        int i12 = this.f37303b;
        e.g(eArr2, i12 - i11, i12);
        this.f37303b -= i11;
    }

    public final int B(int i10, int i11, Collection<? extends E> collection, boolean z10) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i10 + i12;
            if (collection.contains(this.f37302a[i14]) == z10) {
                E[] eArr = this.f37302a;
                i12++;
                eArr[i13 + i10] = eArr[i14];
                i13++;
            } else {
                i12++;
            }
        }
        int i15 = i11 - i13;
        E[] eArr2 = this.f37302a;
        C5335f0.g(i10 + i13, i11 + i10, this.f37303b, eArr2, eArr2);
        E[] eArr3 = this.f37302a;
        int i16 = this.f37303b;
        e.g(eArr3, i16 - i15, i16);
        if (i15 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f37303b -= i15;
        return i15;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e10) {
        s();
        int i10 = this.f37303b;
        ((AbstractList) this).modCount++;
        u(i10, 1);
        this.f37302a[i10] = e10;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends E> elements) {
        l.g(elements, "elements");
        s();
        int size = elements.size();
        g(this.f37303b, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        s();
        A(0, this.f37303b);
    }

    @Override // p042bi.AbstractC3143g
    public final int d() {
        return this.f37303b;
    }

    @Override // p042bi.AbstractC3143g
    public final E e(int i10) {
        s();
        int i11 = this.f37303b;
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(r.d(i10, i11, "index: ", ", size: "));
        }
        return y(i10);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            if (e.c(this.f37302a, 0, this.f37303b, (List) obj)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i10, Collection<? extends E> collection, int i11) {
        ((AbstractList) this).modCount++;
        u(i10, i11);
        Iterator<? extends E> it = collection.iterator();
        for (int i12 = 0; i12 < i11; i12++) {
            this.f37302a[i10 + i12] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        int i11 = this.f37303b;
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(r.d(i10, i11, "index: ", ", size: "));
        }
        return this.f37302a[i10];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        E[] eArr = this.f37302a;
        int i10 = this.f37303b;
        int iHashCode = 1;
        for (int i11 = 0; i11 < i10; i11++) {
            E e10 = eArr[i11];
            iHashCode = (iHashCode * 31) + (e10 != null ? e10.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i10 = 0; i10 < this.f37303b; i10++) {
            if (l.c(this.f37302a[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f37303b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<E> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i10 = this.f37303b - 1; i10 >= 0; i10--) {
            if (l.c(this.f37302a[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator() {
        return listIterator(0);
    }

    public final void q(int i10, E e10) {
        ((AbstractList) this).modCount++;
        u(i10, 1);
        this.f37302a[i10] = e10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        s();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            e(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection<?> elements) {
        l.g(elements, "elements");
        s();
        return B(0, this.f37303b, elements, false) > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection<?> elements) {
        l.g(elements, "elements");
        s();
        return B(0, this.f37303b, elements, true) > 0;
    }

    public final void s() {
        if (this.f37304c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i10, E e10) {
        s();
        int i11 = this.f37303b;
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(r.d(i10, i11, "index: ", ", size: "));
        }
        E[] eArr = this.f37302a;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        return e11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List<E> subList(int i10, int i11) {
        AbstractC3139c.a.b(i10, i11, this.f37303b);
        return new a(this.f37302a, i10, i11 - i10, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final <T> T[] toArray(T[] array) {
        l.g(array, "array");
        int length = array.length;
        int i10 = this.f37303b;
        if (length < i10) {
            T[] tArr = (T[]) Arrays.copyOfRange(this.f37302a, 0, i10, array.getClass());
            l.f(tArr, "copyOfRange(...)");
            return tArr;
        }
        C5335f0.g(0, 0, i10, this.f37302a, array);
        int i11 = this.f37303b;
        if (i11 < array.length) {
            array[i11] = null;
        }
        return array;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return e.d(this.f37302a, 0, this.f37303b, this);
    }

    public final void u(int i10, int i11) {
        int i12 = this.f37303b + i11;
        if (i12 < 0) {
            throw new OutOfMemoryError();
        }
        E[] eArr = this.f37302a;
        if (i12 > eArr.length) {
            int length = eArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 < 0) {
                i13 = i12;
            }
            if (i13 - 2147483639 > 0) {
                i13 = i12 > 2147483639 ? Log.LOG_LEVEL_OFF : 2147483639;
            }
            E[] eArr2 = (E[]) Arrays.copyOf(eArr, i13);
            l.f(eArr2, "copyOf(...)");
            this.f37302a = eArr2;
        }
        E[] eArr3 = this.f37302a;
        C5335f0.g(i10 + i11, i10, this.f37303b, eArr3, eArr3);
        this.f37303b += i11;
    }

    public final E y(int i10) {
        ((AbstractList) this).modCount++;
        E[] eArr = this.f37302a;
        E e10 = eArr[i10];
        C5335f0.g(i10, i10 + 1, this.f37303b, eArr, eArr);
        E[] eArr2 = this.f37302a;
        int i11 = this.f37303b - 1;
        l.g(eArr2, "<this>");
        eArr2[i11] = null;
        this.f37303b--;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator(int i10) {
        int i11 = this.f37303b;
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(r.d(i10, i11, "index: ", ", size: "));
        }
        return new C0454b(this, i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends E> elements) {
        l.g(elements, "elements");
        s();
        int i11 = this.f37303b;
        if (i10 >= 0 && i10 <= i11) {
            int size = elements.size();
            g(i10, elements, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(r.d(i10, i11, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, E e10) {
        s();
        int i11 = this.f37303b;
        if (i10 >= 0 && i10 <= i11) {
            ((AbstractList) this).modCount++;
            u(i10, 1);
            this.f37302a[i10] = e10;
            return;
        }
        throw new IndexOutOfBoundsException(r.d(i10, i11, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return C5335f0.n(this.f37302a, 0, this.f37303b);
    }
}
