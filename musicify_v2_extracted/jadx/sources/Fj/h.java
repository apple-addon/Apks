package Fj;

import java.util.Iterator;
import p042bi.A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<T> implements i<A<? extends T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i<T> f4488a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<A<? extends T>>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<T> f4489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4490b;

        public a(h<T> hVar) {
            this.f4489a = hVar.f4488a.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f4489a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            int i10 = this.f4490b;
            this.f4490b = i10 + 1;
            if (i10 >= 0) {
                return new A(i10, this.f4489a.next());
            }
            p042bi.o.z();
            throw null;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(i<? extends T> iVar) {
        this.f4488a = iVar;
    }

    @Override // Fj.i
    public final Iterator<A<T>> iterator() {
        return new a(this);
    }
}
