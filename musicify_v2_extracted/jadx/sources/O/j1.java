package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j1 implements B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f14069a;

    public j1(m1 m1Var) {
        this.f14069a = m1Var;
    }

    @Override // O.B0
    public final long a(long j10) {
        m1 m1Var = this.f14069a;
        return m1Var.c(m1Var.f14100k, j10, 1);
    }

    @Override // O.B0
    public final long b(int i10, long j10) {
        m1 m1Var = this.f14069a;
        m1Var.f14099j = i10;
        K.X0 x10 = m1Var.f14091b;
        return (x10 == null || !(m1Var.f14090a.d() || m1Var.f14090a.c())) ? m1Var.c(m1Var.f14100k, j10, i10) : x10.h(j10, m1Var.f14099j, m1Var.f14101m);
    }
}
