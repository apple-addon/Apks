package H;

import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;

/* JADX INFO: renamed from: H.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1159e extends kotlin.jvm.internal.n implements p308oi.q<InterfaceC5440d0, p252m1.Z, O1.a, InterfaceC5436b0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1154b0 f5785a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1159e(C1154b0 c1154b0) {
        super(3);
        this.f5785a = c1154b0;
    }

    @Override // p308oi.q
    public final InterfaceC5436b0 invoke(InterfaceC5440d0 interfaceC5440d0, p252m1.Z z10, O1.a aVar) {
        p252m1.y0 y0VarZ = z10.z(aVar.f14391a);
        return interfaceC5440d0.G0(y0VarZ.f65019a, y0VarZ.f65020b, p042bi.y.f36259a, new C1157d(y0VarZ, this.f5785a));
    }
}
