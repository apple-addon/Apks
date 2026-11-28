package Aj;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p426uj.U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r<T> extends AbstractC0945c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f531b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f532a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ r<T> f533b;

        public a(r<T> rVar) {
            this.f533b = rVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f532a;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!this.f532a) {
                throw new NoSuchElementException();
            }
            this.f532a = false;
            return (T) this.f533b.f530a;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public r(int i10, U u9) {
        this.f530a = u9;
        this.f531b = i10;
    }

    @Override // Aj.AbstractC0945c
    public final int d() {
        return 1;
    }

    @Override // Aj.AbstractC0945c
    public final void e(int i10, U u9) {
        throw new IllegalStateException();
    }

    @Override // Aj.AbstractC0945c
    public final T get(int i10) {
        if (i10 == this.f531b) {
            return (T) this.f530a;
        }
        return null;
    }

    @Override // Aj.AbstractC0945c, java.lang.Iterable
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
