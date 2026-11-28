package S;

/* JADX INFO: renamed from: S.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2067h0 extends O0.i.c implements p291o1.L0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public S.t1 f18777L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public S.t1 f18778M;

    public AbstractC2067h0() {
            r1 = this;
            r1.<init>()
            S.L r0 = S.x1.f18891a
            r1.f18777L = r0
            r1.f18778M = r0
            return
    }

    @Override // O0.i.c
    public void j2() {
            r2 = this;
            S.g0 r0 = new S.g0
            r1 = 0
            r0.<init>(r2, r1)
            java.lang.String r1 = "androidx.compose.foundation.layout.ConsumedInsetsProvider"
            R6.b.i(r2, r1, r0)
            r2.s2()
            return
    }

    @Override // O0.i.c
    public void k2() {
            r2 = this;
            S.t1 r0 = r2.f18777L
            r2.f18778M = r0
            D1.g r0 = new D1.g
            r1 = 2
            r0.<init>(r2, r1)
            java.lang.String r1 = "androidx.compose.foundation.layout.ConsumedInsetsProvider"
            R6.b.k(r2, r1, r0)
            return
    }

    @Override // O0.i.c
    public final void l2() {
            r1 = this;
            S.L r0 = S.x1.f18891a
            r1.f18777L = r0
            return
    }

    public abstract S.t1 r2(S.t1 r1);

    public void s2() {
            r2 = this;
            S.t1 r0 = r2.f18777L
            S.t1 r0 = r2.r2(r0)
            r2.f18778M = r0
            D1.g r0 = new D1.g
            r1 = 2
            r0.<init>(r2, r1)
            java.lang.String r1 = "androidx.compose.foundation.layout.ConsumedInsetsProvider"
            R6.b.k(r2, r1, r0)
            return
    }

    @Override // p291o1.L0
    public final java.lang.Object x() {
            r0 = this;
            java.lang.String r0 = "androidx.compose.foundation.layout.ConsumedInsetsProvider"
            return r0
    }
}
