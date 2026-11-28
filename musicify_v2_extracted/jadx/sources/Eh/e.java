package Eh;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends AtomicReference<Ah.b> implements Ah.b {
    private static final long serialVersionUID = -754898800686245608L;

    public e(e eVar) {
        lazySet(eVar);
    }

    @Override // Ah.b
    public final void dispose() {
        b.a(this);
    }

    @Override // Ah.b
    public final boolean e() {
        return b.g(get());
    }
}
