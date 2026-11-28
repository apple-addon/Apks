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
public final class D implements Collection<C>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short[] f29094a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<C>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final short[] f29095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f29096b;

        public a(short[] sArr) {
            this.f29095a = sArr;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f29096b < this.f29095a.length;
        }

        @Override // java.util.Iterator
        public final C next() {
            int i10 = this.f29096b;
            short[] sArr = this.f29095a;
            if (i10 >= sArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f29096b));
            }
            this.f29096b = i10 + 1;
            return new C(sArr[i10]);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(C c10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection<? extends C> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x001d A[RETURN] */
    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof C)) {
            return false;
        }
        short s10 = ((C) obj).f29093a;
        short[] sArr = this.f29094a;
        int length = sArr.length;
        int i10 = 0;
        while (i10 < length) {
            if (s10 == sArr[i10]) {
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
                if (obj instanceof C) {
                    short s10 = ((C) obj).f29093a;
                    short[] sArr = this.f29094a;
                    int length = sArr.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            i10 = -1;
                            break;
                        }
                        if (s10 == sArr[i10]) {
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
        if (obj instanceof D) {
            return l.c(this.f29094a, ((D) obj).f29094a);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return Arrays.hashCode(this.f29094a);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f29094a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<C> iterator() {
        return new a(this.f29094a);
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
        return this.f29094a.length;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return C5262f.a(this);
    }

    public final String toString() {
        return "UShortArray(storage=" + Arrays.toString(this.f29094a) + ')';
    }

    @Override // java.util.Collection
    public final <T> T[] toArray(T[] array) {
        l.g(array, "array");
        return (T[]) C5262f.b(this, array);
    }
}
