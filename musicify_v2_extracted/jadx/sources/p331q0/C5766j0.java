package p331q0;

import O0.i;
import O1.h;
import kotlin.Unit;
import p042bi.y;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p252m1.y0;
import p291o1.B;
import p291o1.C5567i;
import p291o1.InterfaceC5565h;
import p308oi.l;
import p347qi.a;

/* JADX INFO: renamed from: q0.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5766j0 extends i.c implements InterfaceC5565h, B {
    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, Z z10, long j10) {
        boolean z11 = this.f14366H && ((Boolean) C5567i.a(this, C5754d0.f69125a)).booleanValue();
        long j11 = C5754d0.f69126b;
        final y0 y0VarZ = z10.z(j10);
        final int iMax = z11 ? Math.max(y0VarZ.f65019a, interfaceC5440d0.x0(h.c(j11))) : y0VarZ.f65019a;
        final int iMax2 = z11 ? Math.max(y0VarZ.f65020b, interfaceC5440d0.x0(h.b(j11))) : y0VarZ.f65020b;
        return interfaceC5440d0.G0(iMax, iMax2, y.f36259a, new l() { // from class: q0.i0
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                y0 y0Var = y0VarZ;
                ((y0.a) obj).h(y0Var, a.b((iMax - y0Var.f65019a) / 2.0f), a.b((iMax2 - y0Var.f65020b) / 2.0f), 0.0f);
                return Unit.f62964a;
            }
        });
    }
}
