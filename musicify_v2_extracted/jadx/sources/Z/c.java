package Z;

import K.E0;
import p312p1.G0;
import p446w0.D3;
import p447w1.C6557l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final O0.i a(O0.i iVar, boolean z10, Q.k kVar, D3 d10, boolean z11, C6557l c6557l, p308oi.a aVar) {
        O0.i iVarA;
        if (d10 != null) {
            iVarA = new a(z10, kVar, d10, false, z11, c6557l, aVar);
        } else if (d10 == null) {
            iVarA = new a(z10, kVar, null, false, z11, c6557l, aVar);
        } else {
            O0.i.a aVar2 = O0.i.a.f14365a;
            if (kVar != null) {
                iVarA = E0.a(aVar2, kVar, d10).d1(new a(z10, kVar, null, false, z11, c6557l, aVar));
            } else {
                iVarA = O0.h.a(aVar2, G0.f67799a, new b(d10, z10, z11, c6557l, aVar));
            }
        }
        return iVar.d1(iVarA);
    }

    public static O0.i b(O0.i iVar, boolean z10, boolean z11, C6557l c6557l, p308oi.a aVar, int i10) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        return iVar.d1(new a(z10, null, null, true, z11, c6557l, aVar));
    }
}
