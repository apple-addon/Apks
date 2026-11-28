package S;

import kotlin.Unit;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p291o1.C5571k;

/* JADX INFO: renamed from: S.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C2077l0 extends AbstractC2067h0 implements p291o1.B {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public t1 f18803Q;

    public C2077l0(t1 t1Var) {
        this.f18803Q = t1Var;
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, p252m1.Z z10, long j10) {
        final int iC = this.f18778M.c(interfaceC5440d0, interfaceC5440d0.getLayoutDirection()) - this.f18777L.c(interfaceC5440d0, interfaceC5440d0.getLayoutDirection());
        final int iD = this.f18778M.d(interfaceC5440d0) - this.f18777L.d(interfaceC5440d0);
        int iB = (this.f18778M.b(interfaceC5440d0, interfaceC5440d0.getLayoutDirection()) - this.f18777L.b(interfaceC5440d0, interfaceC5440d0.getLayoutDirection())) + iC;
        int iA = (this.f18778M.a(interfaceC5440d0) - this.f18777L.a(interfaceC5440d0)) + iD;
        final p252m1.y0 y0VarZ = z10.z(O1.b.i(-iB, -iA, j10));
        return interfaceC5440d0.G0(O1.b.g(y0VarZ.f65019a + iB, j10), O1.b.f(y0VarZ.f65020b + iA, j10), p042bi.y.f36259a, new p308oi.l() { // from class: S.k0
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                ((m1.y0.a) obj).h(y0VarZ, iC, iD, 0.0f);
                return Unit.f62964a;
            }
        });
    }

    @Override // S.AbstractC2067h0
    public final t1 r2(t1 t1Var) {
        return new k1(t1Var, this.f18803Q);
    }

    @Override // S.AbstractC2067h0
    public final void s2() {
        super.s2();
        C5571k.g(this).P();
    }
}
