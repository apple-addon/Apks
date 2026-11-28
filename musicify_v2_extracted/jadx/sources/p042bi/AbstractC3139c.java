package p042bi;

import A.e;
import J3.r;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: bi.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3139c<E> extends AbstractC3137a<E> implements List<E> {

    /* JADX INFO: renamed from: bi.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static void a(int i10, int i11, int i12) {
            if (i10 < 0 || i11 > i12) {
                StringBuilder sbD = e.d("startIndex: ", i10, ", endIndex: ", i11, ", size: ");
                sbD.append(i12);
                throw new IndexOutOfBoundsException(sbD.toString());
            }
            if (i10 > i11) {
                throw new IllegalArgumentException(r.d(i10, i11, "startIndex: ", " > endIndex: "));
            }
        }

        public static void b(int i10, int i11, int i12) {
            if (i10 < 0 || i11 > i12) {
                StringBuilder sbD = e.d("fromIndex: ", i10, ", toIndex: ", i11, ", size: ");
                sbD.append(i12);
                throw new IndexOutOfBoundsException(sbD.toString());
            }
            if (i10 > i11) {
                throw new IllegalArgumentException(r.d(i10, i11, "fromIndex: ", " > toIndex: "));
            }
        }
    }

    /* JADX INFO: renamed from: bi.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Iterator<E>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36237a;

        public b() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f36237a < AbstractC3139c.this.d();
        }

        @Override // java.util.Iterator
        public final E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f36237a;
            this.f36237a = i10 + 1;
            return AbstractC3139c.this.get(i10);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: bi.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0433c extends AbstractC3139c<E>.b implements ListIterator<E> {
        public C0433c(int i10) {
            super();
            int iD = AbstractC3139c.this.d();
            if (i10 < 0 || i10 > iD) {
                throw new IndexOutOfBoundsException(r.d(i10, iD, "index: ", ", size: "));
            }
            this.f36237a = i10;
        }

        @Override // java.util.ListIterator
        public final void add(E e10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f36237a > 0;
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f36237a;
        }

        @Override // java.util.ListIterator
        public final E previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f36237a - 1;
            this.f36237a = i10;
            return AbstractC3139c.this.get(i10);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f36237a - 1;
        }

        @Override // java.util.ListIterator
        public final void set(E e10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: bi.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<E> extends AbstractC3139c<E> implements RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC3139c<E> f36240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f36241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f36242c;

        /* JADX WARN: Multi-variable type inference failed */
        public d(AbstractC3139c<? extends E> abstractC3139c, int i10, int i11) {
            this.f36240a = abstractC3139c;
            this.f36241b = i10;
            a.b(i10, i11, abstractC3139c.d());
            this.f36242c = i11 - i10;
        }

        @Override // p042bi.AbstractC3137a
        public final int d() {
            return this.f36242c;
        }

        @Override // java.util.List
        public final E get(int i10) {
            int i11 = this.f36242c;
            if (i10 < 0 || i10 >= i11) {
                throw new IndexOutOfBoundsException(r.d(i10, i11, "index: ", ", size: "));
            }
            return this.f36240a.get(this.f36241b + i10);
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
        l.g(other, "other");
        if (size() == other.size()) {
            Iterator<E> it = other.iterator();
            Iterator<E> it2 = iterator();
            while (it2.hasNext()) {
                if (!l.c(it2.next(), it.next())) {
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
            if (l.c(it.next(), obj)) {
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
            if (l.c(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    public ListIterator<E> listIterator() {
        return new C0433c(0);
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
        return new C0433c(i10);
    }
}
