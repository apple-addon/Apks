package p128Fj;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p118F9.C1357c;
import p195J3.C2521r;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Fj.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1472u<T> implements InterfaceC1460i<T>, InterfaceC1454c<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1460i<T> f4525a;

    /* JADX INFO: renamed from: b */
    public final int f4526b;

    /* JADX INFO: renamed from: c */
    public final int f4527c;

    /* JADX INFO: renamed from: Fj.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<T>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final Iterator<T> f4528a;

        /* JADX INFO: renamed from: b */
        public int f4529b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C1472u<T> f4530c;

        public a(C1472u<T> c1472u) {
            this.f4530c = c1472u;
            this.f4528a = c1472u.f4525a.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            C1472u<T> c1472u;
            Iterator<T> it;
            while (true) {
                int i10 = this.f4529b;
                c1472u = this.f4530c;
                int i11 = c1472u.f4526b;
                it = this.f4528a;
                if (i10 >= i11 || !it.hasNext()) {
                    break;
                }
                it.next();
                this.f4529b++;
            }
            return this.f4529b < c1472u.f4527c && it.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            C1472u<T> c1472u;
            Iterator<T> it;
            while (true) {
                int i10 = this.f4529b;
                c1472u = this.f4530c;
                int i11 = c1472u.f4526b;
                it = this.f4528a;
                if (i10 >= i11 || !it.hasNext()) {
                    break;
                }
                it.next();
                this.f4529b++;
            }
            int i12 = this.f4529b;
            if (i12 >= c1472u.f4527c) {
                throw new NoSuchElementException();
            }
            this.f4529b = i12 + 1;
            return it.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1472u(InterfaceC1460i<? extends T> interfaceC1460i, int i10, int i11) {
        this.f4525a = interfaceC1460i;
        this.f4526b = i10;
        this.f4527c = i11;
        if (i10 < 0) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "startIndex should be non-negative, but is ").toString());
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(C1357c.m2282a(i11, "endIndex should be non-negative, but is ").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(C2521r.m4025d(i11, i10, "endIndex should be not less than startIndex, but was ", " < ").toString());
        }
    }

    @Override // p128Fj.InterfaceC1454c
    /* JADX INFO: renamed from: a */
    public final InterfaceC1460i<T> mo2496a(int i10) {
        int i11 = this.f4527c;
        int i12 = this.f4526b;
        if (i10 >= i11 - i12) {
            return C1455d.f4488a;
        }
        return new C1472u(this.f4525a, i12 + i10, i11);
    }

    @Override // p128Fj.InterfaceC1454c
    /* JADX INFO: renamed from: b */
    public final InterfaceC1460i<T> mo2497b(int i10) {
        int i11 = this.f4527c;
        int i12 = this.f4526b;
        if (i10 >= i11 - i12) {
            return this;
        }
        return new C1472u(this.f4525a, i12, i10 + i12);
    }

    @Override // p128Fj.InterfaceC1460i
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
