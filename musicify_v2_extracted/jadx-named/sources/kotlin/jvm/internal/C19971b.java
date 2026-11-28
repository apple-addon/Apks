package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: kotlin.jvm.internal.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19971b<T> implements Iterator<T>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final T[] f64598a;

    /* JADX INFO: renamed from: b */
    public int f64599b;

    public C19971b(T[] array) {
        C19981l.m26525g(array, "array");
        this.f64598a = array;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f64599b < this.f64598a.length;
    }

    @Override // java.util.Iterator
    public final T next() {
        try {
            T[] tArr = this.f64598a;
            int i10 = this.f64599b;
            this.f64599b = i10 + 1;
            return tArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f64599b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
