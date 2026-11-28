package p017Ah;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Ah.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0138d<T> extends AtomicReference<T> implements InterfaceC0136b {
    private static final long serialVersionUID = 6537757548749041217L;

    @Override // p017Ah.InterfaceC0136b
    public final void dispose() {
        T andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        ((Runnable) andSet).run();
    }

    @Override // p017Ah.InterfaceC0136b
    /* JADX INFO: renamed from: e */
    public final boolean mo318e() {
        return get() == null;
    }
}
