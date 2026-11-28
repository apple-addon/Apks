package S0;

import V0.C2559z;
import p252m1.InterfaceC5453k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static O0.i a(O0.i iVar, Z0.c cVar, O0.c cVar2, InterfaceC5453k interfaceC5453k, float f10, C2559z c2559z, int i10) {
        if ((i10 & 4) != 0) {
            cVar2 = O0.c.a.f14343e;
        }
        O0.c cVar3 = cVar2;
        if ((i10 & 8) != 0) {
            interfaceC5453k = InterfaceC5453k.a.f64983e;
        }
        InterfaceC5453k interfaceC5453k2 = interfaceC5453k;
        if ((i10 & 16) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i10 & 32) != 0) {
            c2559z = null;
        }
        return iVar.d1(new q(cVar, cVar3, interfaceC5453k2, f11, c2559z));
    }
}
