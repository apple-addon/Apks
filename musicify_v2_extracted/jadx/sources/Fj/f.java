package Fj;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f<T, R, E> implements i<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i<T> f4476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<T, R> f4477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.l<R, Iterator<E>> f4478c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<E>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<T> f4479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Iterator<? extends E> f4480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4481c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ f<T, R, E> f4482d;

        public a(f<T, R, E> fVar) {
            this.f4482d = fVar;
            this.f4479a = fVar.f4476a.iterator();
        }

        public final boolean a() {
            Iterator<? extends E> it;
            Iterator<? extends E> it2 = this.f4480b;
            if (it2 != null && it2.hasNext()) {
                this.f4481c = 1;
                return true;
            }
            do {
                Iterator<T> it3 = this.f4479a;
                if (!it3.hasNext()) {
                    this.f4481c = 2;
                    this.f4480b = null;
                    return false;
                }
                T next = it3.next();
                f<T, R, E> fVar = this.f4482d;
                it = (Iterator) fVar.f4478c.invoke(fVar.f4477b.invoke(next));
            } while (!it.hasNext());
            this.f4480b = it;
            this.f4481c = 1;
            return true;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            int i10 = this.f4481c;
            if (i10 == 1) {
                return true;
            }
            if (i10 == 2) {
                return false;
            }
            return a();
        }

        @Override // java.util.Iterator
        public final E next() {
            int i10 = this.f4481c;
            if (i10 == 2) {
                throw new NoSuchElementException();
            }
            if (i10 == 0 && !a()) {
                throw new NoSuchElementException();
            }
            this.f4481c = 0;
            Iterator<? extends E> it = this.f4480b;
            kotlin.jvm.internal.l.d(it);
            return it.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(i<? extends T> sequence, p308oi.l<? super T, ? extends R> transformer, p308oi.l<? super R, ? extends Iterator<? extends E>> iterator) {
        kotlin.jvm.internal.l.g(sequence, "sequence");
        kotlin.jvm.internal.l.g(transformer, "transformer");
        kotlin.jvm.internal.l.g(iterator, "iterator");
        this.f4476a = sequence;
        this.f4477b = transformer;
        this.f4478c = iterator;
    }

    @Override // Fj.i
    public final Iterator<E> iterator() {
        return new a(this);
    }
}
