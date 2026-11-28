package Re;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E implements Iterator<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator<String> f17233a;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17233a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.f17233a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
