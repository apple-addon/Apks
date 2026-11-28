package Fj;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u<T> implements i<T>, c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i<T> f4505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4507c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Iterator<T> f4508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ u<T> f4510c;

        public a(u<T> uVar) {
            this.f4510c = uVar;
            this.f4508a = uVar.f4505a.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            u<T> uVar;
            Iterator<T> it;
            while (true) {
                int i10 = this.f4509b;
                uVar = this.f4510c;
                int i11 = uVar.f4506b;
                it = this.f4508a;
                if (i10 >= i11 || !it.hasNext()) {
                    break;
                }
                it.next();
                this.f4509b++;
            }
            return this.f4509b < uVar.f4507c && it.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            u<T> uVar;
            Iterator<T> it;
            while (true) {
                int i10 = this.f4509b;
                uVar = this.f4510c;
                int i11 = uVar.f4506b;
                it = this.f4508a;
                if (i10 >= i11 || !it.hasNext()) {
                    break;
                }
                it.next();
                this.f4509b++;
            }
            int i12 = this.f4509b;
            if (i12 >= uVar.f4507c) {
                throw new NoSuchElementException();
            }
            this.f4509b = i12 + 1;
            return it.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public u(i<? extends T> iVar, int i10, int i11) {
        this.f4505a = iVar;
        this.f4506b = i10;
        this.f4507c = i11;
        if (i10 < 0) {
            throw new IllegalArgumentException(F9.c.a(i10, "startIndex should be non-negative, but is ").toString());
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(F9.c.a(i11, "endIndex should be non-negative, but is ").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(J3.r.d(i11, i10, "endIndex should be not less than startIndex, but was ", " < ").toString());
        }
    }

    @Override // Fj.c
    public final i<T> a(int i10) {
        int i11 = this.f4507c;
        int i12 = this.f4506b;
        if (i10 >= i11 - i12) {
            return d.f4468a;
        }
        return new u(this.f4505a, i12 + i10, i11);
    }

    @Override // Fj.c
    public final i<T> b(int i10) {
        int i11 = this.f4507c;
        int i12 = this.f4506b;
        if (i10 >= i11 - i12) {
            return this;
        }
        return new u(this.f4505a, i12, i10 + i12);
    }

    @Override // Fj.i
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
