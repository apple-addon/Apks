package S;

import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5472u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p1 extends O0.i.c implements p291o1.B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f18834L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f18835M;

    @Override // p291o1.B
    public final int h(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        int iV = interfaceC5472u.v(i10);
        int iX0 = !Float.isNaN(this.f18834L) ? l.x0(this.f18834L) : 0;
        return iV < iX0 ? iX0 : iV;
    }

    @Override // p291o1.B
    public final int k(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        int iO = interfaceC5472u.o(i10);
        int iX0 = !Float.isNaN(this.f18835M) ? l.x0(this.f18835M) : 0;
        return iO < iX0 ? iX0 : iO;
    }

    @Override // p291o1.B
    public final int n(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        int iF = interfaceC5472u.f(i10);
        int iX0 = !Float.isNaN(this.f18835M) ? l.x0(this.f18835M) : 0;
        return iF < iX0 ? iX0 : iF;
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, p252m1.Z z10, long j10) {
        int iJ;
        int i10;
        if (Float.isNaN(this.f18834L) || O1.a.j(j10) != 0) {
            iJ = O1.a.j(j10);
        } else {
            int iX0 = interfaceC5440d0.x0(this.f18834L);
            iJ = O1.a.h(j10);
            if (iX0 < 0) {
                iX0 = 0;
            }
            if (iX0 <= iJ) {
                iJ = iX0;
            }
        }
        int iH = O1.a.h(j10);
        if (Float.isNaN(this.f18835M) || O1.a.i(j10) != 0) {
            i10 = O1.a.i(j10);
        } else {
            int iX1 = interfaceC5440d0.x0(this.f18835M);
            i10 = O1.a.g(j10);
            int i11 = iX1 >= 0 ? iX1 : 0;
            if (i11 <= i10) {
                i10 = i11;
            }
        }
        p252m1.y0 y0VarZ = z10.z(O1.b.a(iJ, iH, i10, O1.a.g(j10)));
        return interfaceC5440d0.G0(y0VarZ.f65019a, y0VarZ.f65020b, p042bi.y.f36259a, new o1(y0VarZ, 0));
    }

    @Override // p291o1.B
    public final int s(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        int iX = interfaceC5472u.x(i10);
        int iX0 = !Float.isNaN(this.f18834L) ? l.x0(this.f18834L) : 0;
        return iX < iX0 ? iX0 : iX;
    }
}
