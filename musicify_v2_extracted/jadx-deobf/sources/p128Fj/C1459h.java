package p128Fj;

import bi.C10049A;
import bi.C10076o;
import java.util.Iterator;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Fj.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1459h<T> implements InterfaceC1460i<C10049A<? extends T>> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1460i<T> f4508a;

    /* JADX INFO: renamed from: Fj.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<C10049A<? extends T>>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final Iterator<T> f4509a;

        /* JADX INFO: renamed from: b */
        public int f4510b;

        public a(C1459h<T> c1459h) {
            this.f4509a = c1459h.f4508a.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f4509a.hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            int i10 = this.f4510b;
            this.f4510b = i10 + 1;
            if (i10 >= 0) {
                return new C10049A(i10, this.f4509a.next());
            }
            C10076o.m14396z();
            throw null;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1459h(InterfaceC1460i<? extends T> interfaceC1460i) {
        this.f4508a = interfaceC1460i;
    }

    @Override // p128Fj.InterfaceC1460i
    public final Iterator<C10049A<T>> iterator() {
        return new a(this);
    }
}
