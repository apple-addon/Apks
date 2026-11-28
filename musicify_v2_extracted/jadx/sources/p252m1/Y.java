package p252m1;

import E1.M;
import Gj.r;
import O1.j;
import U0.c;
import U0.d;
import kotlin.jvm.internal.l;
import p234l1.a;
import p291o1.AbstractC5558d0;
import p291o1.N;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f64949a;

    public Y(N n10) {
        this.f64949a = n10;
    }

    @Override // p252m1.A
    public final A E() {
        N nL1;
        if (!b()) {
            a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        AbstractC5558d0 abstractC5558d0 = this.f64949a.f66571M.f66708M.f66494i0.f66678d.f66712V;
        if (abstractC5558d0 == null || (nL1 = abstractC5558d0.l1()) == null) {
            return null;
        }
        return nL1.f66574U;
    }

    @Override // p252m1.A
    public final void G(A a10, float[] fArr) {
        this.f64949a.f66571M.G(a10, fArr);
    }

    @Override // p252m1.A
    public final long H(A a10, long j10) {
        boolean z10 = a10 instanceof Y;
        N n10 = this.f64949a;
        if (!z10) {
            N nG = r.g(n10);
            long jH = H(nG.f66574U, j10);
            long j11 = nG.f66572Q;
            long jE = c.e(jH, (((long) Float.floatToRawIntBits((int) (j11 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j11 >> 32)) << 32));
            AbstractC5558d0 abstractC5558d0 = nG.f66571M;
            if (!abstractC5558d0.n1().f14366H) {
                a.b("LayoutCoordinate operations are only valid when isAttached is true");
            }
            abstractC5558d0.F1();
            AbstractC5558d0 abstractC5558d1 = abstractC5558d0.f66712V;
            if (abstractC5558d1 != null) {
                abstractC5558d0 = abstractC5558d1;
            }
            return c.f(jE, abstractC5558d0.H(a10, 0L));
        }
        N n11 = ((Y) a10).f64949a;
        n11.f66571M.F1();
        N nL1 = n10.f66571M.i1(n11.f66571M).l1();
        if (nL1 != null) {
            long jC = j.c(j.d(n11.Y0(nL1, false), M.s(j10)), n10.Y0(nL1, false));
            return (((long) Float.floatToRawIntBits((int) (jC >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jC & 4294967295L))) & 4294967295L);
        }
        N nG2 = r.g(n11);
        long jD = j.d(j.d(n11.Y0(nG2, false), nG2.f66572Q), M.s(j10));
        N nG3 = r.g(n10);
        long jC2 = j.c(jD, j.d(n10.Y0(nG3, false), nG3.f66572Q));
        long jFloatToRawIntBits = Float.floatToRawIntBits((int) (jC2 >> 32));
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits((int) (jC2 & 4294967295L))) & 4294967295L;
        AbstractC5558d0 abstractC5558d2 = nG3.f66571M.f66712V;
        l.d(abstractC5558d2);
        AbstractC5558d0 abstractC5558d3 = nG2.f66571M.f66712V;
        l.d(abstractC5558d3);
        return abstractC5558d2.H(abstractC5558d3, jFloatToRawIntBits2 | (jFloatToRawIntBits << 32));
    }

    @Override // p252m1.A
    public final long I(long j10) {
        return this.f64949a.f66571M.I(c.f(j10, c()));
    }

    @Override // p252m1.A
    public final d N(A a10, boolean z10) {
        return this.f64949a.f66571M.N(a10, z10);
    }

    @Override // p252m1.A
    public final long a() {
        N n10 = this.f64949a;
        return (((long) n10.f65019a) << 32) | (((long) n10.f65020b) & 4294967295L);
    }

    @Override // p252m1.A
    public final boolean b() {
        return this.f64949a.f66571M.n1().f14366H;
    }

    public final long c() {
        N n10 = this.f64949a;
        N nG = r.g(n10);
        return c.e(H(nG.f66574U, 0L), n10.f66571M.H(nG.f66571M, 0L));
    }

    @Override // p252m1.A
    public final long i(long j10) {
        return c.f(this.f64949a.f66571M.i(j10), c());
    }

    @Override // p252m1.A
    public final long m(long j10) {
        return c.f(this.f64949a.f66571M.m(j10), c());
    }

    @Override // p252m1.A
    public final long p(long j10) {
        return this.f64949a.f66571M.p(c.f(j10, c()));
    }

    @Override // p252m1.A
    public final long q(A a10, long j10) {
        return H(a10, j10);
    }

    @Override // p252m1.A
    public final void u(float[] fArr) {
        this.f64949a.f66571M.u(fArr);
    }

    @Override // p252m1.A
    public final long y(long j10) {
        return this.f64949a.f66571M.y(c.f(0L, c()));
    }
}
