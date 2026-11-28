package ai;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19975f;
import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: ai.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC20884b
public final class C8518A implements Collection<C8549z>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final long[] f29503a;

    /* JADX INFO: renamed from: ai.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<C8549z>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final long[] f29504a;

        /* JADX INFO: renamed from: b */
        public int f29505b;

        public a(long[] jArr) {
            this.f29504a = jArr;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f29505b < this.f29504a.length;
        }

        @Override // java.util.Iterator
        public final C8549z next() {
            int i10 = this.f29505b;
            long[] jArr = this.f29504a;
            if (i10 >= jArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f29505b));
            }
            this.f29505b = i10 + 1;
            return new C8549z(jArr[i10]);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(C8549z c8549z) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection<? extends C8549z> collection) {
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
        if (!(obj instanceof C8549z)) {
            return false;
        }
        long j10 = ((C8549z) obj).f29544a;
        long[] jArr = this.f29503a;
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
        C19981l.m26525g(elements, "elements");
        Collection<?> collection = elements;
        if (!collection.isEmpty()) {
            for (Object obj : collection) {
                if (obj instanceof C8549z) {
                    long j10 = ((C8549z) obj).f29544a;
                    long[] jArr = this.f29503a;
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
        if (obj instanceof C8518A) {
            return C19981l.m26521c(this.f29503a, ((C8518A) obj).f29503a);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return Arrays.hashCode(this.f29503a);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f29503a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<C8549z> iterator() {
        return new a(this.f29503a);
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
        return this.f29503a.length;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return C19975f.m26517a(this);
    }

    public final String toString() {
        return "ULongArray(storage=" + Arrays.toString(this.f29503a) + ')';
    }

    @Override // java.util.Collection
    public final <T> T[] toArray(T[] array) {
        C19981l.m26525g(array, "array");
        return (T[]) C19975f.m26518b(this, array);
    }
}
