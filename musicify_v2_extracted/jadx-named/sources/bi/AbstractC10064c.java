package bi;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.C19981l;
import p000A.C0004e;
import p195J3.C2521r;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: bi.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10064c<E> extends AbstractC10062a<E> implements List<E> {

    /* JADX INFO: renamed from: bi.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m14340a(int i10, int i11, int i12) {
            if (i10 < 0 || i11 > i12) {
                StringBuilder sbM31d = C0004e.m31d("startIndex: ", i10, ", endIndex: ", i11, ", size: ");
                sbM31d.append(i12);
                throw new IndexOutOfBoundsException(sbM31d.toString());
            }
            if (i10 > i11) {
                throw new IllegalArgumentException(C2521r.m4025d(i10, i11, "startIndex: ", " > endIndex: "));
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m14341b(int i10, int i11, int i12) {
            if (i10 < 0 || i11 > i12) {
                StringBuilder sbM31d = C0004e.m31d("fromIndex: ", i10, ", toIndex: ", i11, ", size: ");
                sbM31d.append(i12);
                throw new IndexOutOfBoundsException(sbM31d.toString());
            }
            if (i10 > i11) {
                throw new IllegalArgumentException(C2521r.m4025d(i10, i11, "fromIndex: ", " > toIndex: "));
            }
        }
    }

    /* JADX INFO: renamed from: bi.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Iterator<E>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public int f36798a;

        public b() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f36798a < AbstractC10064c.this.mo822d();
        }

        @Override // java.util.Iterator
        public final E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f36798a;
            this.f36798a = i10 + 1;
            return AbstractC10064c.this.get(i10);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: bi.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends AbstractC10064c<E>.b implements ListIterator<E> {
        public c(int i10) {
            super();
            int iMo822d = AbstractC10064c.this.mo822d();
            if (i10 < 0 || i10 > iMo822d) {
                throw new IndexOutOfBoundsException(C2521r.m4025d(i10, iMo822d, "index: ", ", size: "));
            }
            this.f36798a = i10;
        }

        @Override // java.util.ListIterator
        public final void add(E e10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f36798a > 0;
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f36798a;
        }

        @Override // java.util.ListIterator
        public final E previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f36798a - 1;
            this.f36798a = i10;
            return AbstractC10064c.this.get(i10);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f36798a - 1;
        }

        @Override // java.util.ListIterator
        public final void set(E e10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: bi.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<E> extends AbstractC10064c<E> implements RandomAccess {

        /* JADX INFO: renamed from: a */
        public final AbstractC10064c<E> f36801a;

        /* JADX INFO: renamed from: b */
        public final int f36802b;

        /* JADX INFO: renamed from: c */
        public final int f36803c;

        /* JADX WARN: Multi-variable type inference failed */
        public d(AbstractC10064c<? extends E> abstractC10064c, int i10, int i11) {
            this.f36801a = abstractC10064c;
            this.f36802b = i10;
            a.m14341b(i10, i11, abstractC10064c.mo822d());
            this.f36803c = i11 - i10;
        }

        @Override // bi.AbstractC10062a
        /* JADX INFO: renamed from: d */
        public final int mo822d() {
            return this.f36803c;
        }

        @Override // java.util.List
        public final E get(int i10) {
            int i11 = this.f36803c;
            if (i10 < 0 || i10 >= i11) {
                throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "index: ", ", size: "));
            }
            return this.f36801a.get(this.f36802b + i10);
        }
    }

    @Override // java.util.List
    public final void add(int i10, E e10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        Collection other = (Collection) obj;
        C19981l.m26525g(other, "other");
        if (size() == other.size()) {
            Iterator<E> it = other.iterator();
            Iterator<E> it2 = iterator();
            while (it2.hasNext()) {
                if (!C19981l.m26521c(it2.next(), it.next())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        Iterator<E> it = iterator();
        int iHashCode = 1;
        while (it.hasNext()) {
            E next = it.next();
            iHashCode = (iHashCode * 31) + (next != null ? next.hashCode() : 0);
        }
        return iHashCode;
    }

    public int indexOf(Object obj) {
        Iterator<E> it = iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (C19981l.m26521c(it.next(), obj)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return new b();
    }

    public int lastIndexOf(Object obj) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (C19981l.m26521c(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    public ListIterator<E> listIterator() {
        return new c(0);
    }

    @Override // java.util.List
    public final E remove(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final E set(int i10, E e10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public List<E> subList(int i10, int i11) {
        return new d(this, i10, i11);
    }

    public ListIterator<E> listIterator(int i10) {
        return new c(i10);
    }
}
