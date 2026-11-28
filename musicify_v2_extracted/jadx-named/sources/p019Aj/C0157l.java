package p019Aj;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p819pi.InterfaceC21665a;
import p903uj.AbstractC23559U;

/* JADX INFO: renamed from: Aj.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0157l extends AbstractC0148c {

    /* JADX INFO: renamed from: a */
    public static final C0157l f495a = new C0157l();

    /* JADX INFO: renamed from: Aj.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Iterator, InterfaceC21665a {
        @Override // java.util.Iterator
        public final boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public final Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // p019Aj.AbstractC0148c
    /* JADX INFO: renamed from: d */
    public final int mo332d() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p019Aj.AbstractC0148c
    /* JADX INFO: renamed from: e */
    public final void mo333e(int i10, AbstractC23559U abstractC23559U) {
        throw new IllegalStateException();
    }

    @Override // p019Aj.AbstractC0148c
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        return null;
    }

    @Override // p019Aj.AbstractC0148c, java.lang.Iterable
    public final Iterator iterator() {
        return new a();
    }
}
