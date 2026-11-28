package p042bi;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p328pi.a;

/* JADX INFO: renamed from: bi.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3138b<T> implements Iterator<T>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f36236b;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f36235a;
        if (i10 == 0) {
            this.f36235a = 3;
            a();
            return this.f36235a == 1;
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public final T next() {
        int i10 = this.f36235a;
        if (i10 == 1) {
            this.f36235a = 0;
            return this.f36236b;
        }
        if (i10 != 2) {
            this.f36235a = 3;
            a();
            if (this.f36235a == 1) {
                this.f36235a = 0;
                return this.f36236b;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
