package p105Eh;

import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p083Dh.InterfaceC0872d;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Eh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1100a extends AtomicReference<InterfaceC0872d> implements InterfaceC0136b {
    private static final long serialVersionUID = 5718521705281392066L;

    @Override // p017Ah.InterfaceC0136b
    public final void dispose() {
        InterfaceC0872d andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        try {
            andSet.cancel();
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            C7220a.m9702a(th2);
        }
    }

    @Override // p017Ah.InterfaceC0136b
    /* JADX INFO: renamed from: e */
    public final boolean mo318e() {
        return get() == null;
    }
}
