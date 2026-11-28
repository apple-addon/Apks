package Je;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9333a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K f9335c;

    public G(K k10) {
        this.f9335c = k10;
        this.f9334b = k10.f();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9333a < this.f9334b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f9333a;
        if (i10 >= this.f9334b) {
            throw new NoSuchElementException();
        }
        this.f9333a = i10 + 1;
        return Byte.valueOf(this.f9335c.e(i10));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
