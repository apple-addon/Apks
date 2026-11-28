package T0;

import Gj.C1149a;
import p291o1.AbstractC5558d0;
import p291o1.AbstractC5575m;
import p291o1.C5571k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f20698b;

        static {
            int[] iArr = new int[O1.n.values().length];
            try {
                iArr[O1.n.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O1.n.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f20697a = iArr;
            int[] iArr2 = new int[H.values().length];
            try {
                iArr2[H.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[H.ActiveParent.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[H.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[H.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f20698b = iArr2;
        }
    }

    public static final J a(J j10) {
        J jF = C5571k.h(j10).getFocusOwner().f();
        if (jF == null || !jF.f14366H) {
            return null;
        }
        return jF;
    }

    public static final U0.d b(J j10) {
        AbstractC5558d0 abstractC5558d0;
        boolean z10 = j10.f14366H;
        U0.d dVar = U0.d.f21744e;
        if (z10 && (abstractC5558d0 = j10.f14374h) != null) {
            p252m1.A aM = C1149a.m(abstractC5558d0);
            if (!aM.b()) {
                aM = null;
            }
            if (aM != null) {
                return j10.u2(aM);
            }
        }
        return dVar;
    }

    public static final J c(J j10) {
        boolean z10 = j10.f14367a.f14366H;
        if (z10) {
            if (!z10) {
                p234l1.a.b("visitChildren called on an unattached node");
            }
            B0.c cVar = new B0.c(0, new O0.i.c[16]);
            O0.i.c cVar2 = j10.f14367a;
            O0.i.c cVar3 = cVar2.f14372f;
            if (cVar3 == null) {
                C5571k.a(cVar, cVar2);
            } else {
                cVar.e(cVar3);
            }
            while (true) {
                int i10 = cVar.f757c;
                if (i10 == 0) {
                    break;
                }
                O0.i.c cVarB = (O0.i.c) cVar.t(i10 - 1);
                if ((cVarB.f14370d & 1024) == 0) {
                    C5571k.a(cVar, cVarB);
                } else {
                    while (cVarB != null) {
                        if ((cVarB.f14369c & 1024) != 0) {
                            B0.c cVar4 = null;
                            while (cVarB != null) {
                                if (cVarB instanceof J) {
                                    J j11 = (J) cVarB;
                                    if (j11.f14367a.f14366H) {
                                        int i11 = a.f20698b[j11.H().ordinal()];
                                        if (i11 == 1 || i11 == 2 || i11 == 3) {
                                            return j11;
                                        }
                                        if (i11 != 4) {
                                            throw new p020ai.n();
                                        }
                                    }
                                } else if ((cVarB.f14369c & 1024) != 0 && (cVarB instanceof AbstractC5575m)) {
                                    int i12 = 0;
                                    for (O0.i.c cVar5 = ((AbstractC5575m) cVarB).f66782M; cVar5 != null; cVar5 = cVar5.f14372f) {
                                        if ((cVar5.f14369c & 1024) != 0) {
                                            i12++;
                                            if (i12 == 1) {
                                                cVarB = cVar5;
                                            } else {
                                                if (cVar4 == null) {
                                                    cVar4 = new B0.c(0, new O0.i.c[16]);
                                                }
                                                if (cVarB != null) {
                                                    cVar4.e(cVarB);
                                                    cVarB = null;
                                                }
                                                cVar4.e(cVar5);
                                            }
                                        }
                                    }
                                    if (i12 == 1) {
                                    }
                                }
                                cVarB = C5571k.b(cVar4);
                            }
                            break;
                        }
                        cVarB = cVarB.f14372f;
                    }
                }
            }
        }
        return null;
    }

    public static final boolean d(J j10) {
        p291o1.E e10;
        AbstractC5558d0 abstractC5558d0;
        p291o1.E e11;
        AbstractC5558d0 abstractC5558d1 = j10.f14374h;
        return (abstractC5558d1 == null || (e10 = abstractC5558d1.f66708M) == null || !e10.h() || (abstractC5558d0 = j10.f14374h) == null || (e11 = abstractC5558d0.f66708M) == null || !e11.b()) ? false : true;
    }
}
