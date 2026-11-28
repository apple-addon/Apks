package ai;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19975f;
import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: ai.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC20884b
public final class C8521D implements Collection<C8520C>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final short[] f29508a;

    /* JADX INFO: renamed from: ai.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<C8520C>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final short[] f29509a;

        /* JADX INFO: renamed from: b */
        public int f29510b;

        public a(short[] sArr) {
            this.f29509a = sArr;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f29510b < this.f29509a.length;
        }

        @Override // java.util.Iterator
        public final C8520C next() {
            int i10 = this.f29510b;
            short[] sArr = this.f29509a;
            if (i10 >= sArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f29510b));
            }
            this.f29510b = i10 + 1;
            return new C8520C(sArr[i10]);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(C8520C c8520c) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection<? extends C8520C> collection) {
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
        if (!(obj instanceof C8520C)) {
            return false;
        }
        short s10 = ((C8520C) obj).f29507a;
        short[] sArr = this.f29508a;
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
        C19981l.m26525g(elements, "elements");
        Collection<?> collection = elements;
        if (!collection.isEmpty()) {
            for (Object obj : collection) {
                if (obj instanceof C8520C) {
                    short s10 = ((C8520C) obj).f29507a;
                    short[] sArr = this.f29508a;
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
        if (obj instanceof C8521D) {
            return C19981l.m26521c(this.f29508a, ((C8521D) obj).f29508a);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return Arrays.hashCode(this.f29508a);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f29508a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<C8520C> iterator() {
        return new a(this.f29508a);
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
        return this.f29508a.length;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return C19975f.m26517a(this);
    }

    public final String toString() {
        return "UShortArray(storage=" + Arrays.toString(this.f29508a) + ')';
    }

    @Override // java.util.Collection
    public final <T> T[] toArray(T[] array) {
        C19981l.m26525g(array, "array");
        return (T[]) C19975f.m26518b(this, array);
    }
}
