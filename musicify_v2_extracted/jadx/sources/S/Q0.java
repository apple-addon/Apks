package S;

import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q0 extends O0.i.c implements p291o1.B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f18654L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f18655M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f18656Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f18657T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f18658U;

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, p252m1.Z z10, long j10) {
        int iX0 = interfaceC5440d0.x0(this.f18656Q) + interfaceC5440d0.x0(this.f18654L);
        int iX1 = interfaceC5440d0.x0(this.f18657T) + interfaceC5440d0.x0(this.f18655M);
        p252m1.y0 y0VarZ = z10.z(O1.b.i(-iX0, -iX1, j10));
        return interfaceC5440d0.G0(O1.b.g(y0VarZ.f65019a + iX0, j10), O1.b.f(y0VarZ.f65020b + iX1, j10), p042bi.y.f36259a, new P0(this, 0, y0VarZ));
    }
}
