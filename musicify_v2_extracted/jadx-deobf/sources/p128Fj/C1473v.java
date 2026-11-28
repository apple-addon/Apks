package p128Fj;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Fj.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1473v<T> implements InterfaceC1460i<T>, InterfaceC1454c<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1460i<T> f4531a;

    /* JADX INFO: renamed from: b */
    public final int f4532b;

    /* JADX INFO: renamed from: Fj.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<T>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public int f4533a;

        /* JADX INFO: renamed from: b */
        public final Iterator<T> f4534b;

        public a(C1473v<T> c1473v) {
            this.f4533a = c1473v.f4532b;
            this.f4534b = c1473v.f4531a.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f4533a > 0 && this.f4534b.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            int i10 = this.f4533a;
            if (i10 == 0) {
                throw new NoSuchElementException();
            }
            this.f4533a = i10 - 1;
            return this.f4534b.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1473v(InterfaceC1460i<? extends T> interfaceC1460i, int i10) {
        this.f4531a = interfaceC1460i;
        this.f4532b = i10;
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
    }

    @Override // p128Fj.InterfaceC1454c
    /* JADX INFO: renamed from: a */
    public final InterfaceC1460i<T> mo2496a(int i10) {
        int i11 = this.f4532b;
        return i10 >= i11 ? C1455d.f4488a : new C1472u(this.f4531a, i10, i11);
    }

    @Override // p128Fj.InterfaceC1454c
    /* JADX INFO: renamed from: b */
    public final InterfaceC1460i<T> mo2497b(int i10) {
        return i10 >= this.f4532b ? this : new C1473v(this.f4531a, i10);
    }

    @Override // p128Fj.InterfaceC1460i
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
