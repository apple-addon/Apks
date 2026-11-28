package p271n1;

import B0.c;
import O0.i;
import p082de.AbstractC4927f;
import p234l1.a;
import p291o1.AbstractC5575m;
import p291o1.C5554b0;
import p291o1.C5571k;
import p291o1.E;
import p291o1.InterfaceC5569j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface f extends InterfaceC5569j {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v6 */
    default Object K1(h hVar) {
        C5554b0 c5554b0;
        if (!g().f14366H) {
            a.a("ModifierLocal accessed from an unattached node");
        }
        if (!g().f14366H) {
            a.b("visitAncestors called on an unattached node");
        }
        i.c cVar = g().f14371e;
        E eG = C5571k.g(this);
        while (eG != null) {
            if ((eG.f66494i0.f66680f.f14370d & 32) != 0) {
                while (cVar != null) {
                    if ((cVar.f14369c & 32) != 0) {
                        ?? B10 = cVar;
                        ?? cVar2 = 0;
                        while (B10 != 0) {
                            if (B10 instanceof f) {
                                f fVar = (f) B10;
                                if (fVar.e0().H0(hVar)) {
                                    return fVar.e0().O0(hVar);
                                }
                            } else if ((B10.f14369c & 32) != 0 && (B10 instanceof AbstractC5575m)) {
                                i.c cVar3 = ((AbstractC5575m) B10).f66782M;
                                int i10 = 0;
                                B10 = B10;
                                cVar2 = cVar2;
                                while (cVar3 != null) {
                                    if ((cVar3.f14369c & 32) != 0) {
                                        i10++;
                                        cVar2 = cVar2;
                                        if (i10 == 1) {
                                            B10 = cVar3;
                                        } else {
                                            if (cVar2 == 0) {
                                                cVar2 = new c(0, new i.c[16]);
                                            }
                                            if (B10 != 0) {
                                                cVar2.e(B10);
                                                B10 = 0;
                                            }
                                            cVar2.e(cVar3);
                                        }
                                    }
                                    cVar3 = cVar3.f14372f;
                                    B10 = B10;
                                    cVar2 = cVar2;
                                }
                                if (i10 == 1) {
                                }
                            }
                            B10 = C5571k.b(cVar2);
                        }
                    }
                    cVar = cVar.f14371e;
                }
            }
            eG = eG.H();
            cVar = (eG == null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
        }
        return hVar.f65660a.invoke();
    }

    default AbstractC4927f e0() {
        return b.f65659b;
    }
}
