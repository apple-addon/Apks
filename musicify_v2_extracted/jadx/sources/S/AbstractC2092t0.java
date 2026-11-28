package S;

import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5472u;

/* JADX INFO: renamed from: S.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2092t0 extends O0.i.c implements p291o1.B {
    @Override // p291o1.B
    public int h(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        return interfaceC5472u.v(i10);
    }

    public int k(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        return interfaceC5472u.o(i10);
    }

    public int n(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        return interfaceC5472u.f(i10);
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, p252m1.Z z10, long j10) {
        long jR2 = r2(z10, j10);
        if (s2()) {
            jR2 = O1.b.e(j10, jR2);
        }
        p252m1.y0 y0VarZ = z10.z(jR2);
        return interfaceC5440d0.G0(y0VarZ.f65019a, y0VarZ.f65020b, p042bi.y.f36259a, new C2090s0(0, y0VarZ));
    }

    public abstract long r2(p252m1.Z z10, long j10);

    @Override // p291o1.B
    public int s(p291o1.L l, InterfaceC5472u interfaceC5472u, int i10) {
        return interfaceC5472u.x(i10);
    }

    public abstract boolean s2();
}
