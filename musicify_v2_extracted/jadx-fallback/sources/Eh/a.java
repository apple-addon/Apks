package Eh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends java.util.concurrent.atomic.AtomicReference<Dh.d> implements Ah.b {
    private static final long serialVersionUID = 5718521705281392066L;

    @Override // Ah.b
    public final void dispose() {
            r1 = this;
            java.lang.Object r0 = r1.get()
            if (r0 == 0) goto L1a
            r0 = 0
            java.lang.Object r1 = r1.getAndSet(r0)
            Dh.d r1 = (Dh.d) r1
            if (r1 == 0) goto L1a
            r1.cancel()     // Catch: java.lang.Throwable -> L13
            return
        L13:
            r1 = move-exception
            Bh.b.j(r1)
            Vh.a.a(r1)
        L1a:
            return
    }

    @Override // Ah.b
    public final boolean e() {
            r0 = this;
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }
}
