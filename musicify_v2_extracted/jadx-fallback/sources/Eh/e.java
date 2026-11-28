package Eh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends java.util.concurrent.atomic.AtomicReference<Ah.b> implements Ah.b {
    private static final long serialVersionUID = -754898800686245608L;

    public e(Eh.e r1) {
            r0 = this;
            r0.<init>()
            r0.lazySet(r1)
            return
    }

    @Override // Ah.b
    public final void dispose() {
            r0 = this;
            Eh.b.a(r0)
            return
    }

    @Override // Ah.b
    public final boolean e() {
            r0 = this;
            java.lang.Object r0 = r0.get()
            Ah.b r0 = (Ah.b) r0
            boolean r0 = Eh.b.g(r0)
            return r0
    }
}
