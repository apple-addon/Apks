package S;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Unit;
import p057cb.C3172l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O0 {
    public static T0 a(float f10, int i10) {
        float f11 = C3172l.f37050c;
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        return new T0(f10, f11, f10, f11);
    }

    public static T0 b(float f10, float f11, float f12, float f13, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        if ((i10 & 4) != 0) {
            f12 = 0;
        }
        if ((i10 & 8) != 0) {
            f13 = 0;
        }
        return new T0(f10, f11, f12, f13);
    }

    public static final float c(R0 r10, O1.n nVar) {
        return nVar == O1.n.Ltr ? r10.b(nVar) : r10.c(nVar);
    }

    public static final float d(R0 r10, O1.n nVar) {
        return nVar == O1.n.Ltr ? r10.c(nVar) : r10.b(nVar);
    }

    public static final O0.i e(O0.i iVar, R0 r10) {
        return iVar.d1(new S0(r10, new M0(r10, 0)));
    }

    public static final O0.i f(O0.i iVar, float f10) {
        return iVar.d1(new K0(f10, f10, f10, f10, new I.Y0(3)));
    }

    public static final O0.i g(O0.i iVar, final float f10, final float f11) {
        return iVar.d1(new K0(f10, f11, f10, f11, new p308oi.l() { // from class: S.N0
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                p312p1.I0 i10 = (p312p1.I0) obj;
                i10.getClass();
                O1.f fVar = new O1.f(f10);
                p042bi.u uVar = i10.f67807a;
                uVar.c("horizontal", fVar);
                uVar.c("vertical", new O1.f(f11));
                return Unit.f62964a;
            }
        }));
    }

    public static O0.i h(O0.i iVar, float f10, float f11, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        return g(iVar, f10, f11);
    }

    public static final O0.i i(O0.i iVar, final float f10, final float f11, final float f12, final float f13) {
        return iVar.d1(new K0(f10, f11, f12, f13, new p308oi.l() { // from class: S.L0
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                p312p1.I0 i10 = (p312p1.I0) obj;
                i10.getClass();
                O1.f fVar = new O1.f(f10);
                p042bi.u uVar = i10.f67807a;
                uVar.c(TtmlNode.START, fVar);
                uVar.c("top", new O1.f(f11));
                uVar.c(TtmlNode.END, new O1.f(f12));
                uVar.c("bottom", new O1.f(f13));
                return Unit.f62964a;
            }
        }));
    }

    public static O0.i j(O0.i iVar, float f10, float f11, float f12, float f13, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        if ((i10 & 4) != 0) {
            f12 = 0;
        }
        if ((i10 & 8) != 0) {
            f13 = 0;
        }
        return i(iVar, f10, f11, f12, f13);
    }
}
