package ai;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19975f;
import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: ai.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC20884b
public final class C8546w implements Collection<C8545v>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final byte[] f29537a;

    /* JADX INFO: renamed from: ai.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<C8545v>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final byte[] f29538a;

        /* JADX INFO: renamed from: b */
        public int f29539b;

        public a(byte[] bArr) {
            this.f29538a = bArr;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f29539b < this.f29538a.length;
        }

        @Override // java.util.Iterator
        public final C8545v next() {
            int i10 = this.f29539b;
            byte[] bArr = this.f29538a;
            if (i10 >= bArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f29539b));
            }
            this.f29539b = i10 + 1;
            return new C8545v(bArr[i10]);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(C8545v c8545v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection<? extends C8545v> collection) {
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
        if (!(obj instanceof C8545v)) {
            return false;
        }
        byte b10 = ((C8545v) obj).f29536a;
        byte[] bArr = this.f29537a;
        int length = bArr.length;
        int i10 = 0;
        while (i10 < length) {
            if (b10 == bArr[i10]) {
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
                if (obj instanceof C8545v) {
                    byte b10 = ((C8545v) obj).f29536a;
                    byte[] bArr = this.f29537a;
                    int length = bArr.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            i10 = -1;
                            break;
                        }
                        if (b10 == bArr[i10]) {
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
        if (obj instanceof C8546w) {
            return C19981l.m26521c(this.f29537a, ((C8546w) obj).f29537a);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return Arrays.hashCode(this.f29537a);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f29537a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<C8545v> iterator() {
        return new a(this.f29537a);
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
        return this.f29537a.length;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return C19975f.m26517a(this);
    }

    public final String toString() {
        return "UByteArray(storage=" + Arrays.toString(this.f29537a) + ')';
    }

    @Override // java.util.Collection
    public final <T> T[] toArray(T[] array) {
        C19981l.m26525g(array, "array");
        return (T[]) C19975f.m26518b(this, array);
    }
}
