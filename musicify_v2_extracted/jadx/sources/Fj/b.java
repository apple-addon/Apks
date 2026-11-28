package Fj;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<T> implements i<T>, c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i<T> f4464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4465b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<T> f4466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4467b;

        public a(b<T> bVar) {
            this.f4466a = bVar.f4464a.iterator();
            this.f4467b = bVar.f4465b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            Iterator<T> it;
            while (true) {
                int i10 = this.f4467b;
                it = this.f4466a;
                if (i10 <= 0 || !it.hasNext()) {
                    break;
                }
                it.next();
                this.f4467b--;
            }
            return it.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            Iterator<T> it;
            while (true) {
                int i10 = this.f4467b;
                it = this.f4466a;
                if (i10 <= 0 || !it.hasNext()) {
                    break;
                }
                it.next();
                this.f4467b--;
            }
            return it.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(i<? extends T> iVar, int i10) {
        this.f4464a = iVar;
        this.f4465b = i10;
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
    }

    @Override // Fj.c
    public final i<T> a(int i10) {
        int i11 = this.f4465b + i10;
        return i11 < 0 ? new b(this, i10) : new b(this.f4464a, i11);
    }

    @Override // Fj.c
    public final i<T> b(int i10) {
        int i11 = this.f4465b;
        int i12 = i11 + i10;
        return i12 < 0 ? new v(this, i10) : new u(this.f4464a, i11, i12);
    }

    @Override // Fj.i
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
