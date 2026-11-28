package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: kotlin.jvm.internal.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5258b<T> implements Iterator<T>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T[] f62980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f62981b;

    public C5258b(T[] array) {
        l.g(array, "array");
        this.f62980a = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f62981b < this.f62980a.length;
    }

    @Override // java.util.Iterator
    public final T next() {
        try {
            T[] tArr = this.f62980a;
            int i10 = this.f62981b;
            this.f62981b = i10 + 1;
            return tArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f62981b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
