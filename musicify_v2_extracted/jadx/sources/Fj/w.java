package Fj;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w<T> implements i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i<T> f4515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<T, Boolean> f4516b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<T> f4517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4518b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f4519c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ w<T> f4520d;

        public a(w<T> wVar) {
            this.f4520d = wVar;
            this.f4517a = wVar.f4515a.iterator();
        }

        public final void a() {
            Iterator<T> it = this.f4517a;
            if (it.hasNext()) {
                T next = it.next();
                if (this.f4520d.f4516b.invoke(next).booleanValue()) {
                    this.f4518b = 1;
                    this.f4519c = next;
                    return;
                }
            }
            this.f4518b = 0;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f4518b == -1) {
                a();
            }
            return this.f4518b == 1;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.f4518b == -1) {
                a();
            }
            if (this.f4518b == 0) {
                throw new NoSuchElementException();
            }
            T t9 = this.f4519c;
            this.f4519c = null;
            this.f4518b = -1;
            return t9;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w(i<? extends T> sequence, p308oi.l<? super T, Boolean> lVar) {
        kotlin.jvm.internal.l.g(sequence, "sequence");
        this.f4515a = sequence;
        this.f4516b = lVar;
    }

    @Override // Fj.i
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
