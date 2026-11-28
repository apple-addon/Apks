package p088dk;

import fk.C4980x;
import java.util.Iterator;
import p328pi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Iterator<String>, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4980x f56973b;

    public g(C4980x c4980x) {
        this.f56973b = c4980x;
        this.f56972a = c4980x.f58299c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f56972a > 0;
    }

    @Override // java.util.Iterator
    public final String next() {
        C4980x c4980x = this.f56973b;
        int i10 = this.f56972a;
        this.f56972a = i10 - 1;
        return c4980x.f58301e[c4980x.f58299c - i10];
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
