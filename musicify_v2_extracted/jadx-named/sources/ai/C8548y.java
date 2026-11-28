package ai;

import bi.C10075n;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19975f;
import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: ai.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC20884b
public final class C8548y implements Collection<C8547x>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final int[] f29541a;

    /* JADX INFO: renamed from: ai.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<C8547x>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final int[] f29542a;

        /* JADX INFO: renamed from: b */
        public int f29543b;

        public a(int[] iArr) {
            this.f29542a = iArr;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f29543b < this.f29542a.length;
        }

        @Override // java.util.Iterator
        public final C8547x next() {
            int i10 = this.f29543b;
            int[] iArr = this.f29542a;
            if (i10 >= iArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f29543b));
            }
            this.f29543b = i10 + 1;
            return new C8547x(iArr[i10]);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(C8547x c8547x) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection<? extends C8547x> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof C8547x) {
            return C10075n.m14353M(((C8547x) obj).f29540a, this.f29541a);
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection<?> elements) {
        C19981l.m26525g(elements, "elements");
        Collection<?> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        for (Object obj : collection) {
            if (!(obj instanceof C8547x) || !C10075n.m14353M(((C8547x) obj).f29540a, this.f29541a)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj instanceof C8548y) {
            return C19981l.m26521c(this.f29541a, ((C8548y) obj).f29541a);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return Arrays.hashCode(this.f29541a);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f29541a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator<C8547x> iterator() {
        return new a(this.f29541a);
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
        return this.f29541a.length;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return C19975f.m26517a(this);
    }

    public final String toString() {
        return "UIntArray(storage=" + Arrays.toString(this.f29541a) + ')';
    }

    @Override // java.util.Collection
    public final <T> T[] toArray(T[] array) {
        C19981l.m26525g(array, "array");
        return (T[]) C19975f.m26518b(this, array);
    }
}
