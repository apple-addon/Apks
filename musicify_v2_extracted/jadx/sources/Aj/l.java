package Aj;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p426uj.U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends AbstractC0945c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f523a = new l();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator, p328pi.a {
        @Override // java.util.Iterator
        public final boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // Aj.AbstractC0945c
    public final int d() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Aj.AbstractC0945c
    public final void e(int i10, U u9) {
        throw new IllegalStateException();
    }

    @Override // Aj.AbstractC0945c
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        return null;
    }

    @Override // Aj.AbstractC0945c, java.lang.Iterable
    public final Iterator iterator() {
        return new a();
    }
}
