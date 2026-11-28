package F;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: F.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1097e<T> implements Iterator<T>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3613c;

    public AbstractC1097e(int i10) {
        this.f3611a = i10;
    }

    public abstract T a(int i10);

    public abstract void b(int i10);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3612b < this.f3611a;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        T tA = a(this.f3612b);
        this.f3612b++;
        this.f3613c = true;
        return tA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f3613c) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i10 = this.f3612b - 1;
        this.f3612b = i10;
        b(i10);
        this.f3611a--;
        this.f3613c = false;
    }
}
