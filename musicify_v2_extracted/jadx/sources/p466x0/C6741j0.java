package p466x0;

import O0.i;
import p291o1.G0;
import p291o1.L0;
import p447w1.L;

/* JADX INFO: renamed from: x0.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6741j0 extends i.c implements L0, G0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public C6756z f82619L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f82620M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final l0 f82621Q = l0.f82631a;

    public C6741j0(C6756z c6756z) {
        this.f82619L = c6756z;
    }

    @Override // p291o1.G0
    public final void I0(L l) {
        if (this.f82620M) {
            return;
        }
        this.f82619L.invoke(l);
    }

    @Override // p291o1.G0
    public final boolean X1() {
        return true;
    }

    @Override // p291o1.L0
    public final Object x() {
        return this.f82621Q;
    }
}
