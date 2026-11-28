package bi;

import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: bi.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10051C<T> implements Iterator<C10049A<? extends T>>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final Iterator<T> f36773a;

    /* JADX INFO: renamed from: b */
    public int f36774b;

    /* JADX WARN: Multi-variable type inference failed */
    public C10051C(Iterator<? extends T> iterator) {
        C19981l.m26525g(iterator, "iterator");
        this.f36773a = iterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f36773a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f36774b;
        this.f36774b = i10 + 1;
        if (i10 >= 0) {
            return new C10049A(i10, this.f36773a.next());
        }
        C10076o.m14396z();
        throw null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
