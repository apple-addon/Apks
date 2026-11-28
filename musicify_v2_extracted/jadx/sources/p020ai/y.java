package p020ai;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C5262f;
import kotlin.jvm.internal.l;
import p042bi.n;
import p287ni.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@b
public final class y implements Collection<x>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f29127a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<x>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f29128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f29129b;

        public a(int[] iArr) {
            this.f29128a = iArr;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f29129b < this.f29128a.length;
        }

        @Override // java.util.Iterator
        public final x next() {
            int i10 = this.f29129b;
            int[] iArr = this.f29128a;
            if (i10 >= iArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f29129b));
            }
            this.f29129b = i10 + 1;
            return new x(iArr[i10]);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(x xVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection<? extends x> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof x) {
            return n.M(((x) obj).f29126a, this.f29127a);
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection<?> elements) {
        l.g(elements, "elements");
        Collection<?> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!(obj instanceof x) || !n.M(((x) obj).f29126a, this.f29127a)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj instanceof y) {
            return l.c(this.f29127a, ((y) obj).f29127a);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return Arrays.hashCode(this.f29127a);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f29127a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<x> iterator() {
        return new a(this.f29127a);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f29127a.length;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return C5262f.a(this);
    }

    public final String toString() {
        return "UIntArray(storage=" + Arrays.toString(this.f29127a) + ')';
    }

    @Override // java.util.Collection
    public final <T> T[] toArray(T[] array) {
        l.g(array, "array");
        return (T[]) C5262f.b(this, array);
    }
}
