package T0;

import p252m1.InterfaceC5445g;
import p291o1.AbstractC5575m;
import p291o1.C5554b0;
import p291o1.C5571k;

/* JADX INFO: renamed from: T0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2333a {
    /* JADX WARN: Code duplicated, block: B:55:0x009f A[PHI: r0
      0x009f: PHI (r0v10 int) = (r0v5 int), (r0v6 int), (r0v7 int), (r0v8 int), (r0v9 int) binds: [B:54:0x009d, B:57:0x00a2, B:60:0x00a6, B:63:0x00aa, B:66:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    public static final <T> T a(J j10, int i10, p308oi.l<? super InterfaceC5445g.a, ? extends T> lVar) {
        int i11;
        O0.i.c cVarB;
        InterfaceC5445g interfaceC5445gV2;
        C5554b0 c5554b0;
        if (!j10.f14367a.f14366H) {
            p234l1.a.b("visitAncestors called on an unattached node");
        }
        O0.i.c cVar = j10.f14367a.f14371e;
        p291o1.E eG = C5571k.g(j10);
        loop0: while (true) {
            i11 = 1;
            if (eG == null) {
                cVarB = null;
                break;
            }
            if ((eG.f66494i0.f66680f.f14370d & 1024) != 0) {
                while (cVar != null) {
                    if ((cVar.f14369c & 1024) != 0) {
                        cVarB = cVar;
                        B0.c cVar2 = null;
                        while (cVarB != null) {
                            if (cVarB instanceof J) {
                                break loop0;
                            }
                            if ((cVarB.f14369c & 1024) != 0 && (cVarB instanceof AbstractC5575m)) {
                                int i12 = 0;
                                for (O0.i.c cVar3 = ((AbstractC5575m) cVarB).f66782M; cVar3 != null; cVar3 = cVar3.f14372f) {
                                    if ((cVar3.f14369c & 1024) != 0) {
                                        i12++;
                                        if (i12 == 1) {
                                            cVarB = cVar3;
                                        } else {
                                            if (cVar2 == null) {
                                                cVar2 = new B0.c(0, new O0.i.c[16]);
                                            }
                                            if (cVarB != null) {
                                                cVar2.e(cVarB);
                                                cVarB = null;
                                            }
                                            cVar2.e(cVar3);
                                        }
                                    }
                                }
                                if (i12 == 1) {
                                }
                            }
                            cVarB = C5571k.b(cVar2);
                        }
                    }
                    cVar = cVar.f14371e;
                }
            }
            eG = eG.H();
            cVar = (eG == null || (c5554b0 = eG.f66494i0) == null) ? null : c5554b0.f66679e;
        }
        J j11 = (J) cVarB;
        if ((j11 != null && kotlin.jvm.internal.l.c(j11.v2(), j10.v2())) || (interfaceC5445gV2 = j10.v2()) == null) {
            return null;
        }
        int i13 = 5;
        if (i10 == 5) {
            i11 = i13;
        } else {
            i13 = 6;
            if (i10 == 6) {
                i11 = i13;
            } else {
                i13 = 3;
                if (i10 == 3) {
                    i11 = i13;
                } else {
                    i13 = 4;
                    if (i10 == 4) {
                        i11 = i13;
                    } else {
                        i13 = 2;
                        if (i10 == 1) {
                            i11 = i13;
                        } else if (i10 != 2) {
                            throw new IllegalStateException("Unsupported direction for beyond bounds layout");
                        }
                    }
                }
            }
        }
        return (T) interfaceC5445gV2.X0(lVar, i11);
    }
}
