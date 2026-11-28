package p108F;

import java.util.Iterator;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: F.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1210f0 implements Iterator<Object>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public int f3631a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1204c0<Object> f3632b;

    public C1210f0(C1204c0<Object> c1204c0) {
        this.f3632b = c1204c0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3631a < this.f3632b.m2107h();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f3631a;
        this.f3631a = i10 + 1;
        return this.f3632b.m2108i(i10);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
