package K;

import android.view.KeyEvent;
import p446w0.D3;
import p447w1.C6557l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U {
    public static final O0.i a(O0.i iVar, Q.k kVar, B0 b10, boolean z10, C6557l c6557l, p308oi.a aVar) {
        O0.i iVarA;
        if (b10 instanceof I0) {
            iVarA = new O(kVar, (I0) b10, false, z10, null, c6557l, aVar);
        } else if (b10 == null) {
            iVarA = new O(kVar, null, false, z10, null, c6557l, aVar);
        } else {
            O0.i.a aVar2 = O0.i.a.f14365a;
            if (kVar != null) {
                iVarA = E0.a(aVar2, kVar, b10).d1(new O(kVar, null, false, z10, null, c6557l, aVar));
            } else {
                iVarA = O0.h.a(aVar2, p312p1.G0.f67799a, new S(b10, z10, c6557l, aVar));
            }
        }
        return iVar.d1(iVarA);
    }

    public static /* synthetic */ O0.i b(O0.i iVar, Q.k kVar, I0 i10, boolean z10, C6557l c6557l, p308oi.a aVar, int i11) {
        if ((i11 & 4) != 0) {
            z10 = true;
        }
        boolean z11 = z10;
        if ((i11 & 16) != 0) {
            c6557l = null;
        }
        return a(iVar, kVar, i10, z11, c6557l, aVar);
    }

    public static O0.i c(O0.i iVar, boolean z10, String str, C6557l c6557l, p308oi.a aVar, int i10) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return iVar.d1(new O(null, null, true, z10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : c6557l, aVar));
    }

    public static O0.i d(O0.i iVar, Q.k kVar, D3 d10, boolean z10, p308oi.a aVar, p308oi.a aVar2, int i10) {
        O0.i iVarA;
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z11 = z10;
        if ((i10 & 64) != 0) {
            aVar = null;
        }
        p308oi.a aVar3 = aVar;
        if (d10 != null) {
            iVarA = new Y(kVar, d10, false, z11, aVar2, aVar3);
        } else if (d10 == null) {
            iVarA = new Y(kVar, null, false, z11, aVar2, aVar3);
        } else {
            O0.i.a aVar4 = O0.i.a.f14365a;
            if (kVar != null) {
                iVarA = E0.a(aVar4, kVar, d10).d1(new Y(kVar, null, false, z11, aVar2, aVar3));
            } else {
                iVarA = O0.h.a(aVar4, p312p1.G0.f67799a, new T(d10, z11, aVar2, aVar3));
            }
        }
        return iVar.d1(iVarA);
    }

    public static O0.i e(O0.i iVar, p308oi.a aVar, p308oi.a aVar2) {
        return iVar.d1(new Y(null, null, true, true, aVar2, aVar));
    }

    public static final boolean f(KeyEvent keyEvent) {
        long jI = p133g1.c.i(keyEvent);
        int i10 = p133g1.a.f58460F;
        return p133g1.a.a(jI, p133g1.a.f58468h) || p133g1.a.a(jI, p133g1.a.f58477r) || p133g1.a.a(jI, p133g1.a.f58459E) || p133g1.a.a(jI, p133g1.a.f58476q);
    }
}
