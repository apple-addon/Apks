package S;

import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5472u;
import p252m1.InterfaceC5474v;

/* JADX INFO: renamed from: S.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2065g1 extends O0.i.c implements p291o1.B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f18770L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f18771M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f18772Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f18773T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f18774U;

    @Override // p291o1.B
    public final int h(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        long jR2 = r2(l);
        if (O1.a.f(jR2)) {
            return O1.a.h(jR2);
        }
        if (!this.f18774U) {
            i10 = O1.b.f(i10, jR2);
        }
        return O1.b.g(interfaceC5472u.v(i10), jR2);
    }

    @Override // p291o1.B
    public final int k(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        long jR2 = r2(l);
        if (O1.a.e(jR2)) {
            return O1.a.g(jR2);
        }
        if (!this.f18774U) {
            i10 = O1.b.g(i10, jR2);
        }
        return O1.b.f(interfaceC5472u.o(i10), jR2);
    }

    @Override // p291o1.B
    public final int n(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        long jR2 = r2(l);
        if (O1.a.e(jR2)) {
            return O1.a.g(jR2);
        }
        if (!this.f18774U) {
            i10 = O1.b.g(i10, jR2);
        }
        return O1.b.f(interfaceC5472u.f(i10), jR2);
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, p252m1.Z z10, long j10) {
        int iJ;
        int iH;
        int i10;
        int iG;
        long jA;
        long jR2 = r2(interfaceC5440d0);
        if (this.f18774U) {
            jA = O1.b.e(j10, jR2);
        } else {
            if (Float.isNaN(this.f18770L)) {
                iJ = O1.a.j(j10);
                int iH2 = O1.a.h(jR2);
                if (iJ > iH2) {
                    iJ = iH2;
                }
            } else {
                iJ = O1.a.j(jR2);
            }
            if (Float.isNaN(this.f18772Q)) {
                iH = O1.a.h(j10);
                int iJ2 = O1.a.j(jR2);
                if (iH < iJ2) {
                    iH = iJ2;
                }
            } else {
                iH = O1.a.h(jR2);
            }
            if (Float.isNaN(this.f18771M)) {
                i10 = O1.a.i(j10);
                int iG2 = O1.a.g(jR2);
                if (i10 > iG2) {
                    i10 = iG2;
                }
            } else {
                i10 = O1.a.i(jR2);
            }
            if (Float.isNaN(this.f18773T)) {
                iG = O1.a.g(j10);
                int i11 = O1.a.i(jR2);
                if (iG < i11) {
                    iG = i11;
                }
            } else {
                iG = O1.a.g(jR2);
            }
            jA = O1.b.a(iJ, iH, i10, iG);
        }
        p252m1.y0 y0VarZ = z10.z(jA);
        return interfaceC5440d0.G0(y0VarZ.f65019a, y0VarZ.f65020b, p042bi.y.f36259a, new R4.j(y0VarZ, 1));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    public final long r2(InterfaceC5474v interfaceC5474v) {
        int iX0;
        int iX1;
        int iX2;
        int i10 = 0;
        if (Float.isNaN(this.f18772Q)) {
            iX0 = Integer.MAX_VALUE;
        } else {
            iX0 = interfaceC5474v.x0(this.f18772Q);
            if (iX0 < 0) {
                iX0 = 0;
            }
        }
        if (Float.isNaN(this.f18773T)) {
            iX1 = Integer.MAX_VALUE;
        } else {
            iX1 = interfaceC5474v.x0(this.f18773T);
            if (iX1 < 0) {
                iX1 = 0;
            }
        }
        if (Float.isNaN(this.f18770L)) {
            iX2 = 0;
        } else {
            iX2 = interfaceC5474v.x0(this.f18770L);
            if (iX2 < 0) {
                iX2 = 0;
            }
            if (iX2 > iX0) {
                iX2 = iX0;
            }
            if (iX2 == Integer.MAX_VALUE) {
                iX2 = 0;
            }
        }
        if (!Float.isNaN(this.f18771M)) {
            int iX3 = interfaceC5474v.x0(this.f18771M);
            if (iX3 < 0) {
                iX3 = 0;
            }
            if (iX3 > iX1) {
                iX3 = iX1;
            }
            if (iX3 != Integer.MAX_VALUE) {
                i10 = iX3;
            }
        }
        return O1.b.a(iX2, iX0, i10, iX1);
    }

    @Override // p291o1.B
    public final int s(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        long jR2 = r2(l);
        if (O1.a.f(jR2)) {
            return O1.a.h(jR2);
        }
        if (!this.f18774U) {
            i10 = O1.b.f(i10, jR2);
        }
        return O1.b.g(interfaceC5472u.x(i10), jR2);
    }
}
