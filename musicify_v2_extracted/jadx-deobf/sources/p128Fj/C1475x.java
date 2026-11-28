package p128Fj;

import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Fj.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1475x<T, R> implements InterfaceC1460i<R> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1460i<T> f4541a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<T, R> f4542b;

    /* JADX INFO: renamed from: Fj.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<R>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final Iterator<T> f4543a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C1475x<T, R> f4544b;

        public a(C1475x<T, R> c1475x) {
            this.f4544b = c1475x;
            this.f4543a = c1475x.f4541a.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f4543a.hasNext();
        }

        @Override // java.util.Iterator
        public final R next() {
            return (R) this.f4544b.f4542b.invoke(this.f4543a.next());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1475x(InterfaceC1460i<? extends T> sequence, InterfaceC21233l<? super T, ? extends R> transformer) {
        C19981l.m26525g(sequence, "sequence");
        C19981l.m26525g(transformer, "transformer");
        this.f4541a = sequence;
        this.f4542b = transformer;
    }

    @Override // p128Fj.InterfaceC1460i
    public final Iterator<R> iterator() {
        return new a(this);
    }
}
