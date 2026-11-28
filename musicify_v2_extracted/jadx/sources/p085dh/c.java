package p085dh;

import java.util.Iterator;
import kotlin.jvm.internal.l;
import p328pi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<E> implements Iterator<E>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterator<E> f56886a;

    /* JADX WARN: Multi-variable type inference failed */
    public c(Iterator<? extends E> delegate) {
        l.g(delegate, "delegate");
        this.f56886a = delegate;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f56886a.hasNext();
    }

    @Override // java.util.Iterator
    public final E next() {
        return this.f56886a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
