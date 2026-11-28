package p128Fj;

import java.util.Iterator;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Fj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1453b<T> implements InterfaceC1460i<T>, InterfaceC1454c<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1460i<T> f4484a;

    /* JADX INFO: renamed from: b */
    public final int f4485b;

    /* JADX INFO: renamed from: Fj.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<T>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final Iterator<T> f4486a;

        /* JADX INFO: renamed from: b */
        public int f4487b;

        public a(C1453b<T> c1453b) {
            this.f4486a = c1453b.f4484a.iterator();
            this.f4487b = c1453b.f4485b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            Iterator<T> it;
            while (true) {
                int i10 = this.f4487b;
                it = this.f4486a;
                if (i10 <= 0 || !it.hasNext()) {
                    break;
                }
                it.next();
                this.f4487b--;
            }
            return it.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            Iterator<T> it;
            while (true) {
                int i10 = this.f4487b;
                it = this.f4486a;
                if (i10 <= 0 || !it.hasNext()) {
                    break;
                }
                it.next();
                this.f4487b--;
            }
            return it.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1453b(InterfaceC1460i<? extends T> interfaceC1460i, int i10) {
        this.f4484a = interfaceC1460i;
        this.f4485b = i10;
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
    }

    @Override // p128Fj.InterfaceC1454c
    /* JADX INFO: renamed from: a */
    public final InterfaceC1460i<T> mo2496a(int i10) {
        int i11 = this.f4485b + i10;
        return i11 < 0 ? new C1453b(this, i10) : new C1453b(this.f4484a, i11);
    }

    @Override // p128Fj.InterfaceC1454c
    /* JADX INFO: renamed from: b */
    public final InterfaceC1460i<T> mo2497b(int i10) {
        int i11 = this.f4485b;
        int i12 = i11 + i10;
        return i12 < 0 ? new C1473v(this, i10) : new C1472u(this.f4484a, i11, i12);
    }

    @Override // p128Fj.InterfaceC1460i
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
