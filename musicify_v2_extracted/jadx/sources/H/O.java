package H;

import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O extends kotlin.jvm.internal.n implements p308oi.q<InterfaceC5440d0, p252m1.Z, O1.a, InterfaceC5436b0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Object, Boolean> f5677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C0<Object> f5678b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(p308oi.l<Object, Boolean> lVar, I.C0<Object> c10) {
        super(3);
        this.f5677a = lVar;
        this.f5678b = c10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0032  */
    @Override // p308oi.q
    public final InterfaceC5436b0 invoke(InterfaceC5440d0 interfaceC5440d0, p252m1.Z z10, O1.a aVar) {
        long j10;
        InterfaceC5440d0 interfaceC5440d1 = interfaceC5440d0;
        p252m1.y0 y0VarZ = z10.z(aVar.f14391a);
        if (interfaceC5440d1.k0()) {
            if (this.f5677a.invoke(this.f5678b.f6561d.getValue()).booleanValue()) {
                j10 = (((long) y0VarZ.f65019a) << 32) | (((long) y0VarZ.f65020b) & 4294967295L);
            } else {
                j10 = 0;
            }
        } else {
            j10 = (((long) y0VarZ.f65019a) << 32) | (((long) y0VarZ.f65020b) & 4294967295L);
        }
        return interfaceC5440d1.G0((int) (j10 >> 32), (int) (4294967295L & j10), p042bi.y.f36259a, new N(y0VarZ));
    }
}
