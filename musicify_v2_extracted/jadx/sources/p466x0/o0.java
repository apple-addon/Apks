package p466x0;

import D0.g;
import O1.b;
import O1.f;
import p042bi.y;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p252m1.y0;
import p308oi.a;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o0 implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f82656a;

    public /* synthetic */ o0(a aVar) {
        this.f82656a = aVar;
    }

    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC5440d0 interfaceC5440d0 = (InterfaceC5440d0) obj;
        Z z10 = (Z) obj2;
        O1.a aVar = (O1.a) obj3;
        float f10 = ((f) this.f82656a.invoke()).f14397a;
        y0 y0VarZ = z10.z(O1.a.a(aVar.f14391a, 0, 0, b.f(!f.e(f10, Float.NaN) ? interfaceC5440d0.x0(f10) : 0, aVar.f14391a), 0, 11));
        return interfaceC5440d0.G0(y0VarZ.f65019a, y0VarZ.f65020b, y.f36259a, new g(y0VarZ, 10));
    }
}
