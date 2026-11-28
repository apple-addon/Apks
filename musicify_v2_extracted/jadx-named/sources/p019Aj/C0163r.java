package p019Aj;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p819pi.InterfaceC21665a;
import p903uj.AbstractC23559U;

/* JADX INFO: renamed from: Aj.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0163r<T> extends AbstractC0148c<T> {

    /* JADX INFO: renamed from: a */
    public final AbstractC23559U f502a;

    /* JADX INFO: renamed from: b */
    public final int f503b;

    /* JADX INFO: renamed from: Aj.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator<T>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public boolean f504a = true;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C0163r<T> f505b;

        public a(C0163r<T> c0163r) {
            this.f505b = c0163r;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f504a;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!this.f504a) {
                throw new NoSuchElementException();
            }
            this.f504a = false;
            return (T) this.f505b.f502a;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C0163r(int i10, AbstractC23559U abstractC23559U) {
        this.f502a = abstractC23559U;
        this.f503b = i10;
    }

    @Override // p019Aj.AbstractC0148c
    /* JADX INFO: renamed from: d */
    public final int mo332d() {
        return 1;
    }

    @Override // p019Aj.AbstractC0148c
    /* JADX INFO: renamed from: e */
    public final void mo333e(int i10, AbstractC23559U abstractC23559U) {
        throw new IllegalStateException();
    }

    @Override // p019Aj.AbstractC0148c
    public final T get(int i10) {
        if (i10 == this.f503b) {
            return (T) this.f502a;
        }
        return null;
    }

    @Override // p019Aj.AbstractC0148c, java.lang.Iterable
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
