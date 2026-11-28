package U;

import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p252m1.y0;
import p506z0.D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends O0.i.c implements p291o1.B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f21639L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public D1<Integer> f21640M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public D1<Integer> f21641Q;

    public Q() {
        throw null;
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, Z z10, long j10) {
        D1<Integer> d10 = this.f21640M;
        int iRound = (d10 == null || d10.getValue().intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(d10.getValue().floatValue() * this.f21639L);
        D1<Integer> d11 = this.f21641Q;
        int iRound2 = (d11 == null || d11.getValue().intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(d11.getValue().floatValue() * this.f21639L);
        int iJ = iRound != Integer.MAX_VALUE ? iRound : O1.a.j(j10);
        int i10 = iRound2 != Integer.MAX_VALUE ? iRound2 : O1.a.i(j10);
        if (iRound == Integer.MAX_VALUE) {
            iRound = O1.a.h(j10);
        }
        if (iRound2 == Integer.MAX_VALUE) {
            iRound2 = O1.a.g(j10);
        }
        y0 y0VarZ = z10.z(O1.b.a(iJ, iRound, i10, iRound2));
        return interfaceC5440d0.G0(y0VarZ.f65019a, y0VarZ.f65020b, p042bi.y.f36259a, new Aa.a(y0VarZ, 2));
    }
}
