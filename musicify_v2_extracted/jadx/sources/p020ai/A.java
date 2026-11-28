package p020ai;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C5262f;
import kotlin.jvm.internal.l;
import p287ni.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@b
public final class A implements Collection<z>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f29089a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<z>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f29090a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f29091b;

        public a(long[] jArr) {
            this.f29090a = jArr;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f29091b < this.f29090a.length;
        }

        @Override // java.util.Iterator
        public final z next() {
            int i10 = this.f29091b;
            long[] jArr = this.f29090a;
            if (i10 >= jArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f29091b));
            }
            this.f29091b = i10 + 1;
            return new z(jArr[i10]);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(z zVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection<? extends z> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x001f A[RETURN] */
    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof z)) {
            return false;
        }
        long j10 = ((z) obj).f29130a;
        long[] jArr = this.f29089a;
        int length = jArr.length;
        int i10 = 0;
        while (i10 < length) {
            if (j10 == jArr[i10]) {
                if (i10 >= 0) {
                    return true;
                }
                return false;
            }
            i10++;
        }
        i10 = -1;
        if (i10 >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection<?> elements) {
        l.g(elements, "elements");
        Collection<?> collection = elements;
        if (!collection.isEmpty()) {
            for (Object obj : collection) {
                if (obj instanceof z) {
                    long j10 = ((z) obj).f29130a;
                    long[] jArr = this.f29089a;
                    int length = jArr.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            i10 = -1;
                            break;
                        }
                        if (j10 == jArr[i10]) {
                            break;
                        }
                        i10++;
                    }
                    if (i10 >= 0) {
                    }
                }
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj instanceof A) {
            return l.c(this.f29089a, ((A) obj).f29089a);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return Arrays.hashCode(this.f29089a);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f29089a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<z> iterator() {
        return new a(this.f29089a);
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
        return this.f29089a.length;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return C5262f.a(this);
    }

    public final String toString() {
        return "ULongArray(storage=" + Arrays.toString(this.f29089a) + ')';
    }

    @Override // java.util.Collection
    public final <T> T[] toArray(T[] array) {
        l.g(array, "array");
        return (T[]) C5262f.b(this, array);
    }
}
