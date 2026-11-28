package p447w1;

import B0.c;
import O0.i;
import kotlin.jvm.internal.l;
import p291o1.AbstractC5575m;
import p291o1.C5571k;
import p291o1.E;
import p291o1.G0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z {
    /* JADX WARN: Code duplicated, block: B:35:0x0062 A[LOOP:0: B:4:0x000b->B:35:0x0062, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0065 A[EDGE_INSN: B:43:0x0065->B:36:0x0065 BREAK  A[LOOP:0: B:4:0x000b->B:35:0x0062], SYNTHETIC] */
    public static final y a(E e10, boolean z10) {
        i.c cVar = e10.f66494i0.f66680f;
        Object obj = null;
        if ((cVar.f14370d & 8) != 0) {
            loop0: while (cVar != null) {
                if ((cVar.f14369c & 8) == 0) {
                    if ((cVar.f14370d & 8) != 0) {
                        break;
                        break;
                    }
                    cVar = cVar.f14372f;
                } else {
                    i.c cVarB = cVar;
                    c cVar2 = null;
                    while (cVarB != null) {
                        if (cVarB instanceof G0) {
                            obj = cVarB;
                            break loop0;
                        }
                        if ((cVarB.f14369c & 8) != 0 && (cVarB instanceof AbstractC5575m)) {
                            int i10 = 0;
                            for (i.c cVar3 = ((AbstractC5575m) cVarB).f66782M; cVar3 != null; cVar3 = cVar3.f14372f) {
                                if ((cVar3.f14369c & 8) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        cVarB = cVar3;
                                    } else {
                                        if (cVar2 == null) {
                                            cVar2 = new c(0, new i.c[16]);
                                        }
                                        if (cVarB != null) {
                                            cVar2.e(cVarB);
                                            cVarB = null;
                                        }
                                        cVar2.e(cVar3);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                        cVarB = C5571k.b(cVar2);
                    }
                    if ((cVar.f14370d & 8) != 0) {
                        break;
                    }
                    cVar = cVar.f14372f;
                }
            }
        }
        l.d(obj);
        i.c cVarG = ((G0) obj).g();
        C6562q c6562qU = e10.u();
        if (c6562qU == null) {
            c6562qU = new C6562q();
        }
        return new y(cVarG, z10, e10, c6562qU);
    }
}
