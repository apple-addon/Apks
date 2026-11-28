package bi;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: bi.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10063b<T> implements Iterator<T>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public int f36796a;

    /* JADX INFO: renamed from: b */
    public T f36797b;

    /* JADX INFO: renamed from: a */
    public abstract void mo334a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.f36796a;
        if (i10 == 0) {
            this.f36796a = 3;
            mo334a();
            return this.f36796a == 1;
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
        int i10 = this.f36796a;
        if (i10 == 1) {
            this.f36796a = 0;
            return this.f36797b;
        }
        if (i10 != 2) {
            this.f36796a = 3;
            mo334a();
            if (this.f36796a == 1) {
                this.f36796a = 0;
                return this.f36797b;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
