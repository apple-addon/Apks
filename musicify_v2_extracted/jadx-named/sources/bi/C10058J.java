package bi;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: bi.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10058J<T> extends AbstractC10064c<T> {

    /* JADX INFO: renamed from: a */
    public final List<T> f36778a;

    /* JADX INFO: renamed from: bi.J$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements ListIterator<T>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final ListIterator<T> f36779a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C10058J<T> f36780b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C10058J<? extends T> c10058j, int i10) {
            this.f36780b = c10058j;
            this.f36779a = c10058j.f36778a.listIterator(C10080s.m14399C(i10, c10058j));
        }

        @Override // java.util.ListIterator
        public final void add(T t9) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f36779a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f36779a.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
            return this.f36779a.previous();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return C10076o.m14389s(this.f36780b) - this.f36779a.previousIndex();
        }

        @Override // java.util.ListIterator
        public final T previous() {
            return this.f36779a.next();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return C10076o.m14389s(this.f36780b) - this.f36779a.nextIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public final void set(T t9) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C10058J(List<? extends T> delegate) {
        C19981l.m26525g(delegate, "delegate");
        this.f36778a = delegate;
    }

    @Override // bi.AbstractC10062a
    /* JADX INFO: renamed from: d */
    public final int mo822d() {
        return this.f36778a.size();
    }

    @Override // java.util.List
    public final T get(int i10) {
        return this.f36778a.get(C10080s.m14398B(i10, this));
    }

    @Override // bi.AbstractC10064c, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<T> iterator() {
        return new a(this, 0);
    }

    @Override // bi.AbstractC10064c, java.util.List
    public final ListIterator<T> listIterator() {
        return new a(this, 0);
    }

    @Override // bi.AbstractC10064c, java.util.List
    public final ListIterator<T> listIterator(int i10) {
        return new a(this, i10);
    }
}
