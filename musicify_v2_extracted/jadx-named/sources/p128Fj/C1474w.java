package p128Fj;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Fj.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1474w<T> implements InterfaceC1460i<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1460i<T> f4535a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<T, Boolean> f4536b;

    /* JADX INFO: renamed from: Fj.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<T>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final Iterator<T> f4537a;

        /* JADX INFO: renamed from: b */
        public int f4538b = -1;

        /* JADX INFO: renamed from: c */
        public T f4539c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C1474w<T> f4540d;

        public a(C1474w<T> c1474w) {
            this.f4540d = c1474w;
            this.f4537a = c1474w.f4535a.iterator();
        }

        /* JADX INFO: renamed from: a */
        public final void m2525a() {
            Iterator<T> it = this.f4537a;
            if (it.hasNext()) {
                T next = it.next();
                if (this.f4540d.f4536b.invoke(next).booleanValue()) {
                    this.f4538b = 1;
                    this.f4539c = next;
                    return;
                }
            }
            this.f4538b = 0;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f4538b == -1) {
                m2525a();
            }
            return this.f4538b == 1;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.f4538b == -1) {
                m2525a();
            }
            if (this.f4538b == 0) {
                throw new NoSuchElementException();
            }
            T t9 = this.f4539c;
            this.f4539c = null;
            this.f4538b = -1;
            return t9;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1474w(InterfaceC1460i<? extends T> sequence, InterfaceC21233l<? super T, Boolean> interfaceC21233l) {
        C19981l.m26525g(sequence, "sequence");
        this.f4535a = sequence;
        this.f4536b = interfaceC21233l;
    }

    @Override // p128Fj.InterfaceC1460i
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
