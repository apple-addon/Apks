package Eh;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends AtomicReference<Dh.d> implements Ah.b {
    private static final long serialVersionUID = 5718521705281392066L;

    @Override // Ah.b
    public final void dispose() {
        Dh.d andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        try {
            andSet.cancel();
        } catch (Throwable th2) {
            Bh.b.j(th2);
            Vh.a.a(th2);
        }
    }

    @Override // Ah.b
    public final boolean e() {
        return get() == null;
    }
}
