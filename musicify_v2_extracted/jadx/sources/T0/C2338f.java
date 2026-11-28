package T0;

import kotlin.Unit;

/* JADX INFO: renamed from: T0.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2338f extends O0.i.c implements InterfaceC2342j {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p308oi.l<? super G, Unit> f20715L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public H f20716M;

    public C2338f() {
        throw null;
    }

    @Override // T0.InterfaceC2342j
    public final void d(H h3) {
        if (kotlin.jvm.internal.l.c(this.f20716M, h3)) {
            return;
        }
        this.f20716M = h3;
        this.f20715L.invoke(h3);
    }
}
