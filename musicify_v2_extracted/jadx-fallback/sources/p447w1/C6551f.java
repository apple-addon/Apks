package p447w1;

/* JADX INFO: renamed from: w1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6551f extends O0.i.c implements p291o1.G0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f80134L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final boolean f80135M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p308oi.l<? super p447w1.L, kotlin.Unit> f80136Q;

    public C6551f(p308oi.l r1, boolean r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f80134L = r2
            r0.f80135M = r3
            r0.f80136Q = r1
            return
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L r1) {
            r0 = this;
            oi.l<? super w1.L, kotlin.Unit> r0 = r0.f80136Q
            r0.invoke(r1)
            return
    }

    @Override // p291o1.G0
    public final boolean T() {
            r0 = this;
            boolean r0 = r0.f80135M
            return r0
    }

    @Override // p291o1.G0
    public final boolean X1() {
            r0 = this;
            boolean r0 = r0.f80134L
            return r0
    }
}
