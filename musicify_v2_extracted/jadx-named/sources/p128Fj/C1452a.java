package p128Fj;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Fj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1452a<T> implements InterfaceC1460i<T> {

    /* JADX INFO: renamed from: a */
    public final AtomicReference<InterfaceC1460i<T>> f4483a;

    public C1452a(InterfaceC1460i<? extends T> interfaceC1460i) {
        this.f4483a = new AtomicReference<>(interfaceC1460i);
    }

    @Override // p128Fj.InterfaceC1460i
    public final Iterator<T> iterator() {
        InterfaceC1460i<T> andSet = this.f4483a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
