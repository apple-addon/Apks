package S;

import kotlin.Unit;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V0 extends O0.i.c implements p291o1.B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public R0 f18682L;

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, p252m1.Z z10, long j10) {
        float fC = this.f18682L.c(interfaceC5440d0.getLayoutDirection());
        float fD = this.f18682L.d();
        float fB = this.f18682L.b(interfaceC5440d0.getLayoutDirection());
        float fA = this.f18682L.a();
        float f10 = 0;
        if (!((O1.f.a(fA, f10) >= 0) & (O1.f.a(fC, f10) >= 0) & (O1.f.a(fD, f10) >= 0) & (O1.f.a(fB, f10) >= 0))) {
            T.a.a("Padding must be non-negative");
        }
        final int iX0 = interfaceC5440d0.x0(fC);
        int iX1 = interfaceC5440d0.x0(fB) + iX0;
        final int iX2 = interfaceC5440d0.x0(fD);
        int iX3 = interfaceC5440d0.x0(fA) + iX2;
        final p252m1.y0 y0VarZ = z10.z(O1.b.i(-iX1, -iX3, j10));
        return interfaceC5440d0.G0(O1.b.g(y0VarZ.f65019a + iX1, j10), O1.b.f(y0VarZ.f65020b + iX3, j10), p042bi.y.f36259a, new p308oi.l() { // from class: S.U0
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                ((m1.y0.a) obj).h(y0VarZ, iX0, iX2, 0.0f);
                return Unit.f62964a;
            }
        });
    }
}
