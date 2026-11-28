package p128Fj;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Fj.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1457f<T, R, E> implements InterfaceC1460i<E> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1460i<T> f4496a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<T, R> f4497b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21233l<R, Iterator<E>> f4498c;

    /* JADX INFO: renamed from: Fj.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<E>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final Iterator<T> f4499a;

        /* JADX INFO: renamed from: b */
        public Iterator<? extends E> f4500b;

        /* JADX INFO: renamed from: c */
        public int f4501c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C1457f<T, R, E> f4502d;

        public a(C1457f<T, R, E> c1457f) {
            this.f4502d = c1457f;
            this.f4499a = c1457f.f4496a.iterator();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m2499a() {
            Iterator<? extends E> it;
            Iterator<? extends E> it2 = this.f4500b;
            if (it2 != null && it2.hasNext()) {
                this.f4501c = 1;
                return true;
            }
            do {
                Iterator<T> it3 = this.f4499a;
                if (!it3.hasNext()) {
                    this.f4501c = 2;
                    this.f4500b = null;
                    return false;
                }
                T next = it3.next();
                C1457f<T, R, E> c1457f = this.f4502d;
                it = (Iterator) c1457f.f4498c.invoke(c1457f.f4497b.invoke(next));
            } while (!it.hasNext());
            this.f4500b = it;
            this.f4501c = 1;
            return true;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f4501c;
            if (i10 == 1) {
                return true;
            }
            if (i10 == 2) {
                return false;
            }
            return m2499a();
        }

        @Override // java.util.Iterator
        public final E next() {
            int i10 = this.f4501c;
            if (i10 == 2) {
                throw new NoSuchElementException();
            }
            if (i10 == 0 && !m2499a()) {
                throw new NoSuchElementException();
            }
            this.f4501c = 0;
            Iterator<? extends E> it = this.f4500b;
            C19981l.m26522d(it);
            return it.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1457f(InterfaceC1460i<? extends T> sequence, InterfaceC21233l<? super T, ? extends R> transformer, InterfaceC21233l<? super R, ? extends Iterator<? extends E>> iterator) {
        C19981l.m26525g(sequence, "sequence");
        C19981l.m26525g(transformer, "transformer");
        C19981l.m26525g(iterator, "iterator");
        this.f4496a = sequence;
        this.f4497b = transformer;
        this.f4498c = iterator;
    }

    @Override // p128Fj.InterfaceC1460i
    public final Iterator<E> iterator() {
        return new a(this);
    }
}
