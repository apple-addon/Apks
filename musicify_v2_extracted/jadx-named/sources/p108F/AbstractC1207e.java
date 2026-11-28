package p108F;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: F.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1207e<T> implements Iterator<T>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public int f3621a;

    /* JADX INFO: renamed from: b */
    public int f3622b;

    /* JADX INFO: renamed from: c */
    public boolean f3623c;

    public AbstractC1207e(int i10) {
        this.f3621a = i10;
    }

    /* JADX INFO: renamed from: a */
    public abstract T mo2087a(int i10);

    /* JADX INFO: renamed from: b */
    public abstract void mo2088b(int i10);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3622b < this.f3621a;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        T tMo2087a = mo2087a(this.f3622b);
        this.f3622b++;
        this.f3623c = true;
        return tMo2087a;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f3623c) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i10 = this.f3622b - 1;
        this.f3622b = i10;
        mo2088b(i10);
        this.f3621a--;
        this.f3623c = false;
    }
}
