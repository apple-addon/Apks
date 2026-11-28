package p105Eh;

import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;

/* JADX INFO: renamed from: Eh.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1104e extends AtomicReference<InterfaceC0136b> implements InterfaceC0136b {
    private static final long serialVersionUID = -754898800686245608L;

    public C1104e(C1104e c1104e) {
        lazySet(c1104e);
    }

    @Override // p017Ah.InterfaceC0136b
    public final void dispose() {
        EnumC1101b.m1809a(this);
    }

    @Override // p017Ah.InterfaceC0136b
    /* JADX INFO: renamed from: e */
    public final boolean mo318e() {
        return EnumC1101b.m1810g(get());
    }
}
