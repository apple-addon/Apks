package ci;

import bi.AbstractC10064c;
import bi.AbstractC10068g;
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
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p195J3.C2521r;
import p210Ji.C2933e;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: ci.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10359b<E> extends AbstractC10068g<E> implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: d */
    public static final C10359b f37883d;

    /* JADX INFO: renamed from: a */
    public E[] f37884a;

    /* JADX INFO: renamed from: b */
    public int f37885b;

    /* JADX INFO: renamed from: c */
    public boolean f37886c;

    /* JADX INFO: renamed from: ci.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<E> extends AbstractC10068g<E> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: a */
        public E[] f37887a;

        /* JADX INFO: renamed from: b */
        public final int f37888b;

        /* JADX INFO: renamed from: c */
        public int f37889c;

        /* JADX INFO: renamed from: d */
        public final a<E> f37890d;

        /* JADX INFO: renamed from: e */
        public final C10359b<E> f37891e;

        /* JADX INFO: renamed from: ci.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26137a<E> implements ListIterator<E>, InterfaceC21665a {

            /* JADX INFO: renamed from: a */
            public final a<E> f37892a;

            /* JADX INFO: renamed from: b */
            public int f37893b;

            /* JADX INFO: renamed from: c */
            public int f37894c = -1;

            /* JADX INFO: renamed from: d */
            public int f37895d;

            public C26137a(a<E> aVar, int i10) {
                this.f37892a = aVar;
                this.f37893b = i10;
                this.f37895d = ((AbstractList) aVar).modCount;
            }

            /* JADX INFO: renamed from: a */
            public final void m14839a() {
                if (((AbstractList) this.f37892a.f37891e).modCount != this.f37895d) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public final void add(E e10) {
                m14839a();
                int i10 = this.f37893b;
                this.f37893b = i10 + 1;
                a<E> aVar = this.f37892a;
                aVar.add(i10, e10);
                this.f37894c = -1;
                this.f37895d = ((AbstractList) aVar).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final boolean hasNext() {
                return this.f37893b < this.f37892a.f37889c;
            }

            @Override // java.util.ListIterator
            public final boolean hasPrevious() {
                return this.f37893b > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final E next() {
                m14839a();
                int i10 = this.f37893b;
                a<E> aVar = this.f37892a;
                if (i10 >= aVar.f37889c) {
                    throw new NoSuchElementException();
                }
                this.f37893b = i10 + 1;
                this.f37894c = i10;
                return aVar.f37887a[aVar.f37888b + i10];
            }

            @Override // java.util.ListIterator
            public final int nextIndex() {
                return this.f37893b;
            }

            @Override // java.util.ListIterator
            public final E previous() {
                m14839a();
                int i10 = this.f37893b;
                if (i10 <= 0) {
                    throw new NoSuchElementException();
                }
                int i11 = i10 - 1;
                this.f37893b = i11;
                this.f37894c = i11;
                a<E> aVar = this.f37892a;
                return aVar.f37887a[aVar.f37888b + i11];
            }

            @Override // java.util.ListIterator
            public final int previousIndex() {
                return this.f37893b - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public final void remove() {
                m14839a();
                int i10 = this.f37894c;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                a<E> aVar = this.f37892a;
                aVar.mo1340e(i10);
                this.f37893b = this.f37894c;
                this.f37894c = -1;
                this.f37895d = ((AbstractList) aVar).modCount;
            }

            @Override // java.util.ListIterator
            public final void set(E e10) {
                m14839a();
                int i10 = this.f37894c;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.f37892a.set(i10, e10);
            }
        }

        public a(E[] backing, int i10, int i11, a<E> aVar, C10359b<E> root) {
            C19981l.m26525g(backing, "backing");
            C19981l.m26525g(root, "root");
            this.f37887a = backing;
            this.f37888b = i10;
            this.f37889c = i11;
            this.f37890d = aVar;
            this.f37891e = root;
            ((AbstractList) this).modCount = ((AbstractList) root).modCount;
        }

        private final Object writeReplace() throws NotSerializableException {
            if (this.f37891e.f37886c) {
                return new C10364g(0, this);
            }
            throw new NotSerializableException("The list cannot be serialized while it is being built.");
        }

        /* JADX INFO: renamed from: A */
        public final void m14832A(int i10, int i11) {
            if (i11 > 0) {
                ((AbstractList) this).modCount++;
            }
            a<E> aVar = this.f37890d;
            if (aVar != null) {
                aVar.m14832A(i10, i11);
            } else {
                C10359b c10359b = C10359b.f37883d;
                this.f37891e.m14824A(i10, i11);
            }
            this.f37889c -= i11;
        }

        /* JADX INFO: renamed from: B */
        public final int m14833B(int i10, int i11, Collection<? extends E> collection, boolean z10) {
            int iM14825B;
            a<E> aVar = this.f37890d;
            if (aVar != null) {
                iM14825B = aVar.m14833B(i10, i11, collection, z10);
            } else {
                C10359b c10359b = C10359b.f37883d;
                iM14825B = this.f37891e.m14825B(i10, i11, collection, z10);
            }
            if (iM14825B > 0) {
                ((AbstractList) this).modCount++;
            }
            this.f37889c -= iM14825B;
            return iM14825B;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean add(E e10) {
            m14837u();
            m14836s();
            m14835q(this.f37888b + this.f37889c, e10);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean addAll(Collection<? extends E> elements) {
            C19981l.m26525g(elements, "elements");
            m14837u();
            m14836s();
            int size = elements.size();
            m14834g(this.f37888b + this.f37889c, elements, size);
            return size > 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
            m14837u();
            m14836s();
            m14832A(this.f37888b, this.f37889c);
        }

        @Override // bi.AbstractC10068g
        /* JADX INFO: renamed from: d */
        public final int mo1339d() {
            m14836s();
            return this.f37889c;
        }

        @Override // bi.AbstractC10068g
        /* JADX INFO: renamed from: e */
        public final E mo1340e(int i10) {
            m14837u();
            m14836s();
            int i11 = this.f37889c;
            if (i10 < 0 || i10 >= i11) {
                throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "index: ", ", size: "));
            }
            return m14838y(this.f37888b + i10);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final boolean equals(Object obj) {
            m14836s();
            if (obj == this) {
                return true;
            }
            if (obj instanceof List) {
                return C2933e.m4757c(this.f37887a, this.f37888b, this.f37889c, (List) obj);
            }
            return false;
        }

        /* JADX INFO: renamed from: g */
        public final void m14834g(int i10, Collection<? extends E> collection, int i11) {
            ((AbstractList) this).modCount++;
            C10359b<E> c10359b = this.f37891e;
            a<E> aVar = this.f37890d;
            if (aVar != null) {
                aVar.m14834g(i10, collection, i11);
            } else {
                C10359b c10359b2 = C10359b.f37883d;
                c10359b.m14826g(i10, collection, i11);
            }
            this.f37887a = c10359b.f37884a;
            this.f37889c += i11;
        }

        @Override // java.util.AbstractList, java.util.List
        public final E get(int i10) {
            m14836s();
            int i11 = this.f37889c;
            if (i10 < 0 || i10 >= i11) {
                throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "index: ", ", size: "));
            }
            return this.f37887a[this.f37888b + i10];
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final int hashCode() {
            m14836s();
            E[] eArr = this.f37887a;
            int i10 = this.f37889c;
            int iHashCode = 1;
            for (int i11 = 0; i11 < i10; i11++) {
                E e10 = eArr[this.f37888b + i11];
                iHashCode = (iHashCode * 31) + (e10 != null ? e10.hashCode() : 0);
            }
            return iHashCode;
        }

        @Override // java.util.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            m14836s();
            for (int i10 = 0; i10 < this.f37889c; i10++) {
                if (C19981l.m26521c(this.f37887a[this.f37888b + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean isEmpty() {
            m14836s();
            return this.f37889c == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public final Iterator<E> iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            m14836s();
            for (int i10 = this.f37889c - 1; i10 >= 0; i10--) {
                if (C19981l.m26521c(this.f37887a[this.f37888b + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public final ListIterator<E> listIterator() {
            return listIterator(0);
        }

        /* JADX INFO: renamed from: q */
        public final void m14835q(int i10, E e10) {
            ((AbstractList) this).modCount++;
            C10359b<E> c10359b = this.f37891e;
            a<E> aVar = this.f37890d;
            if (aVar != null) {
                aVar.m14835q(i10, e10);
            } else {
                C10359b c10359b2 = C10359b.f37883d;
                c10359b.m14827q(i10, e10);
            }
            this.f37887a = c10359b.f37884a;
            this.f37889c++;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean remove(Object obj) {
            m14837u();
            m14836s();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                mo1340e(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean removeAll(Collection<?> elements) {
            C19981l.m26525g(elements, "elements");
            m14837u();
            m14836s();
            return m14833B(this.f37888b, this.f37889c, elements, false) > 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean retainAll(Collection<?> elements) {
            C19981l.m26525g(elements, "elements");
            m14837u();
            m14836s();
            return m14833B(this.f37888b, this.f37889c, elements, true) > 0;
        }

        /* JADX INFO: renamed from: s */
        public final void m14836s() {
            if (((AbstractList) this.f37891e).modCount != ((AbstractList) this).modCount) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.AbstractList, java.util.List
        public final E set(int i10, E e10) {
            m14837u();
            m14836s();
            int i11 = this.f37889c;
            if (i10 < 0 || i10 >= i11) {
                throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "index: ", ", size: "));
            }
            E[] eArr = this.f37887a;
            int i12 = this.f37888b;
            E e11 = eArr[i12 + i10];
            eArr[i12 + i10] = e10;
            return e11;
        }

        @Override // java.util.AbstractList, java.util.List
        public final List<E> subList(int i10, int i11) {
            AbstractC10064c.a.m14341b(i10, i11, this.f37889c);
            return new a(this.f37887a, this.f37888b + i10, i11 - i10, this, this.f37891e);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final <T> T[] toArray(T[] array) {
            C19981l.m26525g(array, "array");
            m14836s();
            int length = array.length;
            int i10 = this.f37889c;
            int i11 = this.f37888b;
            if (length < i10) {
                T[] tArr = (T[]) Arrays.copyOfRange(this.f37887a, i11, i10 + i11, array.getClass());
                C19981l.m26524f(tArr, "copyOfRange(...)");
                return tArr;
            }
            C20236f0.m26725g(0, i11, i10 + i11, this.f37887a, array);
            int i12 = this.f37889c;
            if (i12 < array.length) {
                array[i12] = null;
            }
            return array;
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            m14836s();
            return C2933e.m4758d(this.f37887a, this.f37888b, this.f37889c, this);
        }

        /* JADX INFO: renamed from: u */
        public final void m14837u() {
            if (this.f37891e.f37886c) {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: renamed from: y */
        public final E m14838y(int i10) {
            E eM14830y;
            ((AbstractList) this).modCount++;
            a<E> aVar = this.f37890d;
            if (aVar != null) {
                eM14830y = aVar.m14838y(i10);
            } else {
                C10359b c10359b = C10359b.f37883d;
                eM14830y = this.f37891e.m14830y(i10);
            }
            this.f37889c--;
            return eM14830y;
        }

        @Override // java.util.AbstractList, java.util.List
        public final ListIterator<E> listIterator(int i10) {
            m14836s();
            int i11 = this.f37889c;
            if (i10 < 0 || i10 > i11) {
                throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "index: ", ", size: "));
            }
            return new C26137a(this, i10);
        }

        @Override // java.util.AbstractList, java.util.List
        public final void add(int i10, E e10) {
            m14837u();
            m14836s();
            int i11 = this.f37889c;
            if (i10 >= 0 && i10 <= i11) {
                m14835q(this.f37888b + i10, e10);
                return;
            }
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "index: ", ", size: "));
        }

        @Override // java.util.AbstractList, java.util.List
        public final boolean addAll(int i10, Collection<? extends E> elements) {
            C19981l.m26525g(elements, "elements");
            m14837u();
            m14836s();
            int i11 = this.f37889c;
            if (i10 >= 0 && i10 <= i11) {
                int size = elements.size();
                m14834g(this.f37888b + i10, elements, size);
                return size > 0;
            }
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "index: ", ", size: "));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final Object[] toArray() {
            m14836s();
            E[] eArr = this.f37887a;
            int i10 = this.f37889c;
            int i11 = this.f37888b;
            return C20236f0.m26732n(eArr, i11, i10 + i11);
        }
    }

    /* JADX INFO: renamed from: ci.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<E> implements ListIterator<E>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final C10359b<E> f37896a;

        /* JADX INFO: renamed from: b */
        public int f37897b;

        /* JADX INFO: renamed from: c */
        public int f37898c = -1;

        /* JADX INFO: renamed from: d */
        public int f37899d;

        public b(C10359b<E> c10359b, int i10) {
            this.f37896a = c10359b;
            this.f37897b = i10;
            this.f37899d = ((AbstractList) c10359b).modCount;
        }

        /* JADX INFO: renamed from: a */
        public final void m14840a() {
            if (((AbstractList) this.f37896a).modCount != this.f37899d) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public final void add(E e10) {
            m14840a();
            int i10 = this.f37897b;
            this.f37897b = i10 + 1;
            C10359b<E> c10359b = this.f37896a;
            c10359b.add(i10, e10);
            this.f37898c = -1;
            this.f37899d = ((AbstractList) c10359b).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f37897b < this.f37896a.f37885b;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f37897b > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final E next() {
            m14840a();
            int i10 = this.f37897b;
            C10359b<E> c10359b = this.f37896a;
            if (i10 >= c10359b.f37885b) {
                throw new NoSuchElementException();
            }
            this.f37897b = i10 + 1;
            this.f37898c = i10;
            return c10359b.f37884a[i10];
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f37897b;
        }

        @Override // java.util.ListIterator
        public final E previous() {
            m14840a();
            int i10 = this.f37897b;
            if (i10 <= 0) {
                throw new NoSuchElementException();
            }
            int i11 = i10 - 1;
            this.f37897b = i11;
            this.f37898c = i11;
            return this.f37896a.f37884a[i11];
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f37897b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            m14840a();
            int i10 = this.f37898c;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            C10359b<E> c10359b = this.f37896a;
            c10359b.mo1340e(i10);
            this.f37897b = this.f37898c;
            this.f37898c = -1;
            this.f37899d = ((AbstractList) c10359b).modCount;
        }

        @Override // java.util.ListIterator
        public final void set(E e10) {
            m14840a();
            int i10 = this.f37898c;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.f37896a.set(i10, e10);
        }
    }

    static {
        C10359b c10359b = new C10359b(0);
        c10359b.f37886c = true;
        f37883d = c10359b;
    }

    public C10359b(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.f37884a = (E[]) new Object[i10];
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.f37886c) {
            return new C10364g(0, this);
        }
        throw new NotSerializableException("The list cannot be serialized while it is being built.");
    }

    /* JADX INFO: renamed from: A */
    public final void m14824A(int i10, int i11) {
        if (i11 > 0) {
            ((AbstractList) this).modCount++;
        }
        E[] eArr = this.f37884a;
        C20236f0.m26725g(i10, i10 + i11, this.f37885b, eArr, eArr);
        E[] eArr2 = this.f37884a;
        int i12 = this.f37885b;
        C2933e.m4761g(eArr2, i12 - i11, i12);
        this.f37885b -= i11;
    }

    /* JADX INFO: renamed from: B */
    public final int m14825B(int i10, int i11, Collection<? extends E> collection, boolean z10) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i10 + i12;
            if (collection.contains(this.f37884a[i14]) == z10) {
                E[] eArr = this.f37884a;
                i12++;
                eArr[i13 + i10] = eArr[i14];
                i13++;
            } else {
                i12++;
            }
        }
        int i15 = i11 - i13;
        E[] eArr2 = this.f37884a;
        C20236f0.m26725g(i10 + i13, i11 + i10, this.f37885b, eArr2, eArr2);
        E[] eArr3 = this.f37884a;
        int i16 = this.f37885b;
        C2933e.m4761g(eArr3, i16 - i15, i16);
        if (i15 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f37885b -= i15;
        return i15;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e10) {
        m14828s();
        int i10 = this.f37885b;
        ((AbstractList) this).modCount++;
        m14829u(i10, 1);
        this.f37884a[i10] = e10;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends E> elements) {
        C19981l.m26525g(elements, "elements");
        m14828s();
        int size = elements.size();
        m14826g(this.f37885b, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m14828s();
        m14824A(0, this.f37885b);
    }

    @Override // bi.AbstractC10068g
    /* JADX INFO: renamed from: d */
    public final int mo1339d() {
        return this.f37885b;
    }

    @Override // bi.AbstractC10068g
    /* JADX INFO: renamed from: e */
    public final E mo1340e(int i10) {
        m14828s();
        int i11 = this.f37885b;
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "index: ", ", size: "));
        }
        return m14830y(i10);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            if (C2933e.m4757c(this.f37884a, 0, this.f37885b, (List) obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m14826g(int i10, Collection<? extends E> collection, int i11) {
        ((AbstractList) this).modCount++;
        m14829u(i10, i11);
        Iterator<? extends E> it = collection.iterator();
        for (int i12 = 0; i12 < i11; i12++) {
            this.f37884a[i10 + i12] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        int i11 = this.f37885b;
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "index: ", ", size: "));
        }
        return this.f37884a[i10];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        E[] eArr = this.f37884a;
        int i10 = this.f37885b;
        int iHashCode = 1;
        for (int i11 = 0; i11 < i10; i11++) {
            E e10 = eArr[i11];
            iHashCode = (iHashCode * 31) + (e10 != null ? e10.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i10 = 0; i10 < this.f37885b; i10++) {
            if (C19981l.m26521c(this.f37884a[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f37885b == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<E> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i10 = this.f37885b - 1; i10 >= 0; i10--) {
            if (C19981l.m26521c(this.f37884a[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator() {
        return listIterator(0);
    }

    /* JADX INFO: renamed from: q */
    public final void m14827q(int i10, E e10) {
        ((AbstractList) this).modCount++;
        m14829u(i10, 1);
        this.f37884a[i10] = e10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m14828s();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            mo1340e(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection<?> elements) {
        C19981l.m26525g(elements, "elements");
        m14828s();
        return m14825B(0, this.f37885b, elements, false) > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection<?> elements) {
        C19981l.m26525g(elements, "elements");
        m14828s();
        return m14825B(0, this.f37885b, elements, true) > 0;
    }

    /* JADX INFO: renamed from: s */
    public final void m14828s() {
        if (this.f37886c) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i10, E e10) {
        m14828s();
        int i11 = this.f37885b;
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "index: ", ", size: "));
        }
        E[] eArr = this.f37884a;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        return e11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List<E> subList(int i10, int i11) {
        AbstractC10064c.a.m14341b(i10, i11, this.f37885b);
        return new a(this.f37884a, i10, i11 - i10, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final <T> T[] toArray(T[] array) {
        C19981l.m26525g(array, "array");
        int length = array.length;
        int i10 = this.f37885b;
        if (length < i10) {
            T[] tArr = (T[]) Arrays.copyOfRange(this.f37884a, 0, i10, array.getClass());
            C19981l.m26524f(tArr, "copyOfRange(...)");
            return tArr;
        }
        C20236f0.m26725g(0, 0, i10, this.f37884a, array);
        int i11 = this.f37885b;
        if (i11 < array.length) {
            array[i11] = null;
        }
        return array;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return C2933e.m4758d(this.f37884a, 0, this.f37885b, this);
    }

    /* JADX INFO: renamed from: u */
    public final void m14829u(int i10, int i11) {
        int i12 = this.f37885b + i11;
        if (i12 < 0) {
            throw new OutOfMemoryError();
        }
        E[] eArr = this.f37884a;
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
            C19981l.m26524f(eArr2, "copyOf(...)");
            this.f37884a = eArr2;
        }
        E[] eArr3 = this.f37884a;
        C20236f0.m26725g(i10 + i11, i10, this.f37885b, eArr3, eArr3);
        this.f37885b += i11;
    }

    /* JADX INFO: renamed from: y */
    public final E m14830y(int i10) {
        ((AbstractList) this).modCount++;
        E[] eArr = this.f37884a;
        E e10 = eArr[i10];
        C20236f0.m26725g(i10, i10 + 1, this.f37885b, eArr, eArr);
        E[] eArr2 = this.f37884a;
        int i11 = this.f37885b - 1;
        C19981l.m26525g(eArr2, "<this>");
        eArr2[i11] = null;
        this.f37885b--;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator(int i10) {
        int i11 = this.f37885b;
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "index: ", ", size: "));
        }
        return new b(this, i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends E> elements) {
        C19981l.m26525g(elements, "elements");
        m14828s();
        int i11 = this.f37885b;
        if (i10 >= 0 && i10 <= i11) {
            int size = elements.size();
            m14826g(i10, elements, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, E e10) {
        m14828s();
        int i11 = this.f37885b;
        if (i10 >= 0 && i10 <= i11) {
            ((AbstractList) this).modCount++;
            m14829u(i10, 1);
            this.f37884a[i10] = e10;
            return;
        }
        throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return C20236f0.m26732n(this.f37884a, 0, this.f37885b);
    }
}
