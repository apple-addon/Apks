package S;

/* JADX INFO: renamed from: S.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2067h0 extends O0.i.c implements p291o1.L0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public t1 f18777L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public t1 f18778M;

    public AbstractC2067h0() {
        L l = x1.f18891a;
        this.f18777L = l;
        this.f18778M = l;
    }

    @Override // O0.i.c
    public void j2() {
        R6.b.i(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new C2064g0(this, 0));
        s2();
    }

    @Override // O0.i.c
    public void k2() {
        this.f18778M = this.f18777L;
        R6.b.k(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new D1.g(this, 2));
    }

    @Override // O0.i.c
    public final void l2() {
        this.f18777L = x1.f18891a;
    }

    public abstract t1 r2(t1 t1Var);

    public void s2() {
        this.f18778M = r2(this.f18777L);
        R6.b.k(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new D1.g(this, 2));
    }

    @Override // p291o1.L0
    public final Object x() {
        return "androidx.compose.foundation.layout.ConsumedInsetsProvider";
    }
}
