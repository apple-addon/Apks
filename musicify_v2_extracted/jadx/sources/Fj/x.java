package Fj;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x<T, R> implements i<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i<T> f4521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<T, R> f4522b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<R>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<T> f4523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ x<T, R> f4524b;

        public a(x<T, R> xVar) {
            this.f4524b = xVar;
            this.f4523a = xVar.f4521a.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f4523a.hasNext();
        }

        @Override // java.util.Iterator
        public final R next() {
            return (R) this.f4524b.f4522b.invoke(this.f4523a.next());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x(i<? extends T> sequence, p308oi.l<? super T, ? extends R> transformer) {
        kotlin.jvm.internal.l.g(sequence, "sequence");
        kotlin.jvm.internal.l.g(transformer, "transformer");
        this.f4521a = sequence;
        this.f4522b = transformer;
    }

    @Override // Fj.i
    public final Iterator<R> iterator() {
        return new a(this);
    }
}
