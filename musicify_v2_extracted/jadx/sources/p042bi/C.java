package p042bi;

import java.util.Iterator;
import kotlin.jvm.internal.l;
import p328pi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C<T> implements Iterator<A<? extends T>>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator<T> f36212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36213b;

    /* JADX WARN: Multi-variable type inference failed */
    public C(Iterator<? extends T> iterator) {
        l.g(iterator, "iterator");
        this.f36212a = iterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f36212a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f36213b;
        this.f36213b = i10 + 1;
        if (i10 >= 0) {
            return new A(i10, this.f36212a.next());
        }
        o.z();
        throw null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
