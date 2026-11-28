package p042bi;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J<T> extends AbstractC3139c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<T> f36217a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements ListIterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ListIterator<T> f36218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ J<T> f36219b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(J<? extends T> j10, int i10) {
            this.f36219b = j10;
            this.f36218a = j10.f36217a.listIterator(s.C(i10, j10));
        }

        @Override // java.util.ListIterator
        public final void add(T t9) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.f36218a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f36218a.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final T next() {
            return this.f36218a.previous();
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return o.s(this.f36219b) - this.f36218a.previousIndex();
        }

        @Override // java.util.ListIterator
        public final T previous() {
            return this.f36218a.next();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return o.s(this.f36219b) - this.f36218a.nextIndex();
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
    public J(List<? extends T> delegate) {
        l.g(delegate, "delegate");
        this.f36217a = delegate;
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
        return this.f36217a.size();
    }

    @Override // java.util.List
    public final T get(int i10) {
        return this.f36217a.get(s.B(i10, this));
    }

    @Override // p042bi.AbstractC3139c, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<T> iterator() {
        return new a(this, 0);
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final ListIterator<T> listIterator() {
        return new a(this, 0);
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final ListIterator<T> listIterator(int i10) {
        return new a(this, i10);
    }
}
