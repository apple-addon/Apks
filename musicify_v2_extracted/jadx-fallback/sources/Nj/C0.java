package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0 extends p108ei.a implements Nj.InterfaceC1721r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Nj.C0 f13560a = null;

    static {
            Nj.C0 r0 = new Nj.C0
            Nj.r0$a r1 = Nj.InterfaceC1721r0.a.f13653a
            r0.<init>(r1)
            Nj.C0.f13560a = r0
            return
    }

    @Override // Nj.InterfaceC1721r0
    @p020ai.InterfaceC2824d
    public final Nj.InterfaceC1688a0 G(p308oi.l<? super java.lang.Throwable, kotlin.Unit> r1) {
            r0 = this;
            Nj.D0 r0 = Nj.D0.f13562a
            return r0
    }

    @Override // Nj.InterfaceC1721r0
    @p020ai.InterfaceC2824d
    public final java.lang.Object L(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "This job is always active"
            r0.<init>(r1)
            throw r0
    }

    @Override // Nj.InterfaceC1721r0
    @p020ai.InterfaceC2824d
    public final Nj.InterfaceC1688a0 S(boolean r1, boolean r2, Nj.C1729v0 r3) {
            r0 = this;
            Nj.D0 r0 = Nj.D0.f13562a
            return r0
    }

    @Override // Nj.InterfaceC1721r0
    @p020ai.InterfaceC2824d
    public final void a(java.util.concurrent.CancellationException r1) {
            r0 = this;
            return
    }

    @Override // Nj.InterfaceC1721r0
    public final boolean e0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Nj.InterfaceC1721r0
    @p020ai.InterfaceC2824d
    public final java.util.concurrent.CancellationException i() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "This job is always active"
            r1.<init>(r0)
            throw r1
    }

    @Override // Nj.InterfaceC1721r0
    public final boolean isActive() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // Nj.InterfaceC1721r0
    @p020ai.InterfaceC2824d
    public final Nj.InterfaceC1717p p(Nj.C1733x0 r1) {
            r0 = this;
            Nj.D0 r0 = Nj.D0.f13562a
            return r0
    }

    @Override // Nj.InterfaceC1721r0
    @p020ai.InterfaceC2824d
    public final boolean start() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "NonCancellable"
            return r0
    }

    @Override // Nj.InterfaceC1721r0
    public final boolean z() {
            r0 = this;
            r0 = 0
            return r0
    }
}
