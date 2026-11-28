package K;

import p291o1.AbstractC5575m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K extends AbstractC5575m implements p291o1.G0 {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public B f9472Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f9473T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public V0.i0 f9474U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public V0.f0 f9475V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final S0.c f9476W;

    public K(float f10, V0.i0 i0Var, V0.f0 f0Var) {
        this.f9473T = f10;
        this.f9474U = i0Var;
        this.f9475V = f0Var;
        S0.d dVar = new S0.d(new S0.f(), new F(this, 0));
        r2(dVar);
        this.f9476W = dVar;
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L l) {
        p447w1.H.o(l, this.f9475V);
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    @Override // p291o1.G0
    public final boolean w() {
        return false;
    }
}
