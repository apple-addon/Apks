package Fj;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> implements i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<i<T>> f4463a;

    public a(i<? extends T> iVar) {
        this.f4463a = new AtomicReference<>(iVar);
    }

    @Override // Fj.i
    public final Iterator<T> iterator() {
        i<T> andSet = this.f4463a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
