package Fj;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v<T> implements i<T>, c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i<T> f4511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4512b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Iterator<T> f4514b;

        public a(v<T> vVar) {
            this.f4513a = vVar.f4512b;
            this.f4514b = vVar.f4511a.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f4513a > 0 && this.f4514b.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            int i10 = this.f4513a;
            if (i10 == 0) {
                throw new NoSuchElementException();
            }
            this.f4513a = i10 - 1;
            return this.f4514b.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v(i<? extends T> iVar, int i10) {
        this.f4511a = iVar;
        this.f4512b = i10;
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
    }

    @Override // Fj.c
    public final i<T> a(int i10) {
        int i11 = this.f4512b;
        return i10 >= i11 ? d.f4468a : new u(this.f4511a, i10, i11);
    }

    @Override // Fj.c
    public final i<T> b(int i10) {
        return i10 >= this.f4512b ? this : new v(this.f4511a, i10);
    }

    @Override // Fj.i
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
