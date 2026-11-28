package Fj;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g<T> implements i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.a<T> f4483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<T, T> f4484b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public T f4485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4486b = -2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ g<T> f4487c;

        public a(g<T> gVar) {
            this.f4487c = gVar;
        }

        public final void a() {
            T tInvoke;
            int i10 = this.f4486b;
            g<T> gVar = this.f4487c;
            if (i10 == -2) {
                tInvoke = gVar.f4483a.invoke();
            } else {
                p308oi.l<T, T> lVar = gVar.f4484b;
                T t9 = this.f4485a;
                kotlin.jvm.internal.l.d(t9);
                tInvoke = lVar.invoke(t9);
            }
            this.f4485a = tInvoke;
            this.f4486b = tInvoke == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f4486b < 0) {
                a();
            }
            return this.f4486b == 1;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.f4486b < 0) {
                a();
            }
            if (this.f4486b == 0) {
                throw new NoSuchElementException();
            }
            T t9 = this.f4485a;
            kotlin.jvm.internal.l.e(t9, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f4486b = -1;
            return t9;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(p308oi.a<? extends T> getInitialValue, p308oi.l<? super T, ? extends T> getNextValue) {
        kotlin.jvm.internal.l.g(getInitialValue, "getInitialValue");
        kotlin.jvm.internal.l.g(getNextValue, "getNextValue");
        this.f4483a = getInitialValue;
        this.f4484b = getNextValue;
    }

    @Override // Fj.i
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
