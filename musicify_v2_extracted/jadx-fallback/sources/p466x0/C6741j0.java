package p466x0;

/* JADX INFO: renamed from: x0.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6741j0 extends O0.i.c implements p291o1.L0, p291o1.G0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p466x0.C6756z f82619L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f82620M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final p466x0.l0 f82621Q;

    public C6741j0(p466x0.C6756z r1) {
            r0 = this;
            r0.<init>()
            r0.f82619L = r1
            x0.l0 r1 = p466x0.l0.f82631a
            r0.f82621Q = r1
            return
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L r2) {
            r1 = this;
            boolean r0 = r1.f82620M
            if (r0 != 0) goto L9
            x0.z r1 = r1.f82619L
            r1.invoke(r2)
        L9:
            return
    }

    @Override // p291o1.G0
    public final boolean X1() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p291o1.L0
    public final java.lang.Object x() {
            r0 = this;
            x0.l0 r0 = r0.f82621Q
            return r0
    }
}
