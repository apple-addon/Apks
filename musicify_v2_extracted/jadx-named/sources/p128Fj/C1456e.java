package p128Fj;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Fj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1456e<T> implements InterfaceC1460i<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1460i<T> f4489a;

    /* JADX INFO: renamed from: b */
    public final boolean f4490b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21233l<T, Boolean> f4491c;

    /* JADX INFO: renamed from: Fj.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<T>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final Iterator<T> f4492a;

        /* JADX INFO: renamed from: b */
        public int f4493b = -1;

        /* JADX INFO: renamed from: c */
        public T f4494c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C1456e<T> f4495d;

        public a(C1456e<T> c1456e) {
            this.f4495d = c1456e;
            this.f4492a = c1456e.f4489a.iterator();
        }

        /* JADX INFO: renamed from: a */
        public final void m2498a() {
            T next;
            C1456e<T> c1456e;
            do {
                Iterator<T> it = this.f4492a;
                if (!it.hasNext()) {
                    this.f4493b = 0;
                    return;
                } else {
                    next = it.next();
                    c1456e = this.f4495d;
                }
            } while (c1456e.f4491c.invoke(next).booleanValue() != c1456e.f4490b);
            this.f4494c = next;
            this.f4493b = 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f4493b == -1) {
                m2498a();
            }
            return this.f4493b == 1;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.f4493b == -1) {
                m2498a();
            }
            if (this.f4493b == 0) {
                throw new NoSuchElementException();
            }
            T t9 = this.f4494c;
            this.f4494c = null;
            this.f4493b = -1;
            return t9;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1456e(InterfaceC1460i<? extends T> sequence, boolean z10, InterfaceC21233l<? super T, Boolean> predicate) {
        C19981l.m26525g(sequence, "sequence");
        C19981l.m26525g(predicate, "predicate");
        this.f4489a = sequence;
        this.f4490b = z10;
        this.f4491c = predicate;
    }

    @Override // p128Fj.InterfaceC1460i
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
