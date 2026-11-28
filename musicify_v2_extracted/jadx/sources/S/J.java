package S;

import I.C1265t0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J extends O0.i.c implements p291o1.B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public G f18598L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f18599M;

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, p252m1.Z z10, long j10) {
        int iJ;
        int iH;
        int iG;
        int i10;
        if (!O1.a.d(j10) || this.f18598L == G.Vertical) {
            iJ = O1.a.j(j10);
            iH = O1.a.h(j10);
        } else {
            int iRound = Math.round(O1.a.h(j10) * this.f18599M);
            int iJ2 = O1.a.j(j10);
            iJ = O1.a.h(j10);
            if (iRound < iJ2) {
                iRound = iJ2;
            }
            if (iRound <= iJ) {
                iJ = iRound;
            }
            iH = iJ;
        }
        if (!O1.a.c(j10) || this.f18598L == G.Horizontal) {
            int i11 = O1.a.i(j10);
            int iG2 = O1.a.g(j10);
            iG = i11;
            i10 = iG2;
        } else {
            int iRound2 = Math.round(O1.a.g(j10) * this.f18599M);
            int i12 = O1.a.i(j10);
            iG = O1.a.g(j10);
            if (iRound2 < i12) {
                iRound2 = i12;
            }
            if (iRound2 <= iG) {
                iG = iRound2;
            }
            i10 = iG;
        }
        p252m1.y0 y0VarZ = z10.z(O1.b.a(iJ, iH, iG, i10));
        return interfaceC5440d0.G0(y0VarZ.f65019a, y0VarZ.f65020b, p042bi.y.f36259a, new C1265t0(y0VarZ, 1));
    }
}
