package S;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D0 {
    public static final O0.i a(O0.i iVar, p308oi.l<? super O1.c, O1.j> lVar) {
        return iVar.d1(new G0(lVar, new B0(lVar, 0)));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [S.C0] */
    public static final O0.i b(O0.i iVar, final float f10, final float f11) {
        return iVar.d1(new A0(f10, f11, new p308oi.l() { // from class: S.C0
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                p312p1.I0 i10 = (p312p1.I0) obj;
                i10.getClass();
                O1.f fVar = new O1.f(f10);
                p042bi.u uVar = i10.f67807a;
                uVar.c("x", fVar);
                uVar.c("y", new O1.f(f11));
                return Unit.f62964a;
            }
        }));
    }

    public static O0.i c(O0.i iVar, float f10, float f11, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        return b(iVar, f10, f11);
    }
}
