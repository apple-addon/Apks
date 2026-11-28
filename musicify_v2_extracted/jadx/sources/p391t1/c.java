package p391t1;

import O0.i;
import kotlin.Unit;
import p291o1.AbstractC5558d0;
import p291o1.AbstractC5575m;
import p291o1.C5554b0;
import p291o1.C5571k;
import p291o1.E;
import p291o1.InterfaceC5569j;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final Object a(InterfaceC5569j interfaceC5569j, a aVar, p150gi.c cVar) {
        Object obj;
        C5554b0 c5554b0;
        if (!interfaceC5569j.g().f14366H) {
            return Unit.f62964a;
        }
        if (!interfaceC5569j.g().f14366H) {
            p234l1.a.b("visitAncestors called on an unattached node");
        }
        i.c cVar2 = interfaceC5569j.g().f14371e;
        E eG = C5571k.g(interfaceC5569j);
        loop0: while (true) {
            obj = null;
            if (eG == null) {
                break;
            }
            if ((eG.f66494i0.f66680f.f14370d & 524288) != 0) {
                while (cVar2 != null) {
                    if ((cVar2.f14369c & 524288) != 0) {
                        i.c cVarB = cVar2;
                        B0.c cVar3 = null;
                        while (cVarB != null) {
                            if (cVarB instanceof a) {
                                obj = cVarB;
                                break loop0;
                            }
                            if ((cVarB.f14369c & 524288) != 0 && (cVarB instanceof AbstractC5575m)) {
                                int i10 = 0;
                                for (i.c cVar4 = ((AbstractC5575m) cVarB).f66782M; cVar4 != null; cVar4 = cVar4.f14372f) {
                                    if ((cVar4.f14369c & 524288) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            cVarB = cVar4;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new B0.c(0, new i.c[16]);
                                            }
                                            if (cVarB != null) {
                                                cVar3.e(cVarB);
                                                cVarB = null;
                                            }
                                            cVar3.e(cVar4);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            cVarB = C5571k.b(cVar3);
                        }
                    }
                    cVar2 = cVar2.f14371e;
                }
            }
            eG = eG.H();
            cVar2 = (eG == null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
        }
        a aVar2 = (a) obj;
        if (aVar2 == null) {
            return Unit.f62964a;
        }
        AbstractC5558d0 abstractC5558d0F = C5571k.f(interfaceC5569j);
        Object objY1 = aVar2.Y1(abstractC5558d0F, new b(aVar, abstractC5558d0F), cVar);
        return objY1 == p129fi.a.COROUTINE_SUSPENDED ? objY1 : Unit.f62964a;
    }
}
