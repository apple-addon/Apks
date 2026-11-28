package Fj;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<T> implements i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i<T> f4469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.l<T, Boolean> f4471c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<T> f4472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4473b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f4474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ e<T> f4475d;

        public a(e<T> eVar) {
            this.f4475d = eVar;
            this.f4472a = eVar.f4469a.iterator();
        }

        public final void a() {
            T next;
            e<T> eVar;
            do {
                Iterator<T> it = this.f4472a;
                if (!it.hasNext()) {
                    this.f4473b = 0;
                    return;
                } else {
                    next = it.next();
                    eVar = this.f4475d;
                }
            } while (eVar.f4471c.invoke(next).booleanValue() != eVar.f4470b);
            this.f4474c = next;
            this.f4473b = 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f4473b == -1) {
                a();
            }
            return this.f4473b == 1;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.f4473b == -1) {
                a();
            }
            if (this.f4473b == 0) {
                throw new NoSuchElementException();
            }
            T t9 = this.f4474c;
            this.f4474c = null;
            this.f4473b = -1;
            return t9;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(i<? extends T> sequence, boolean z10, p308oi.l<? super T, Boolean> predicate) {
        kotlin.jvm.internal.l.g(sequence, "sequence");
        kotlin.jvm.internal.l.g(predicate, "predicate");
        this.f4469a = sequence;
        this.f4470b = z10;
        this.f4471c = predicate;
    }

    @Override // Fj.i
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
