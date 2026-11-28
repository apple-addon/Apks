package Z;

import K.H;
import p312p1.G0;
import p446w0.C6438k2;
import p446w0.D3;
import p447w1.C6557l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final O0.i a(C6438k2 c6438k2, boolean z10, Q.k kVar, boolean z11, C6557l c6557l, p308oi.l lVar) {
        return c6438k2.d1(new e(z10, kVar, false, z11, c6557l, lVar));
    }

    public static O0.i b(O0.i iVar, boolean z10, C6557l c6557l, H h3) {
        return iVar.d1(new e(z10, null, true, true, c6557l, h3));
    }

    public static final O0.i c(p308oi.a aVar, D3 d10, C6557l c6557l, p487y1.a aVar2, boolean z10) {
        if (d10 != null) {
            return new j(aVar2, null, d10, z10, c6557l, aVar);
        }
        if (d10 == null) {
            return new j(aVar2, null, null, z10, c6557l, aVar);
        }
        return O0.h.a(O0.i.a.f14365a, G0.f67799a, new f(aVar, d10, c6557l, aVar2, z10));
    }
}
