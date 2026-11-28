package p291o1;

import B0.c;
import F.G;
import F.O;
import O0.i;
import S0.k;
import T0.InterfaceC2341i;
import T0.InterfaceC2342j;
import T0.InterfaceC2348p;
import T0.J;
import T0.z;
import androidx.compose.ui.platform.a;
import com.google.android.exoplayer2.C;
import p133g1.h;
import p252m1.C5471t0;
import p252m1.InterfaceC5439d;
import p252m1.InterfaceC5449i;
import p252m1.InterfaceC5458m0;
import p252m1.InterfaceC5464p0;
import p252m1.InterfaceC5466q0;
import p252m1.InterfaceC5475v0;
import p252m1.M;
import p271n1.d;
import p271n1.f;
import p271n1.g;
import p447w1.u;

/* JADX INFO: renamed from: o1.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5566h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G<Object> f66780a = O.a();

    public static final void a(i.c cVar, int i10, int i11) {
        if (!(cVar instanceof AbstractC5575m)) {
            b(cVar, i10 & cVar.f14369c, i11);
            return;
        }
        AbstractC5575m abstractC5575m = (AbstractC5575m) cVar;
        b(cVar, abstractC5575m.f66781L & i10, i11);
        int i12 = (~abstractC5575m.f66781L) & i10;
        for (i.c cVar2 = abstractC5575m.f66782M; cVar2 != null; cVar2 = cVar2.f14372f) {
            a(cVar2, i12, i11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(i.c cVar, int i10, int i11) {
        if (i11 != 0 || cVar.g2()) {
            if ((i10 & 2) != 0 && (cVar instanceof B)) {
                C5571k.g((B) cVar).P();
                if (i11 == 2) {
                    C5571k.e(cVar, 2).K1();
                }
            }
            if ((i10 & 128) != 0 && i11 != 2) {
                C5571k.g(cVar).P();
            }
            if ((4194304 & i10) != 0 && i11 != 2) {
                E eG = C5571k.g(cVar);
                E.c cVar2 = E.f66463u0;
                eG.f0(false);
            }
            if ((i10 & 256) != 0 && (cVar instanceof InterfaceC5584t)) {
                if (i11 == 1) {
                    E eG2 = C5571k.g(cVar);
                    eG2.l0(eG2.f66506s0 + 1);
                } else if (i11 == 2) {
                    E eG3 = C5571k.g(cVar);
                    eG3.l0(eG3.f66506s0 - 1);
                }
                if (i11 != 2) {
                    E eG4 = C5571k.g(cVar);
                    if (eG4.f66506s0 != 0 && !eG4.C() && !eG4.D() && !eG4.f66505r0) {
                        ((a) I.a(eG4)).J(eG4);
                    }
                }
            }
            if ((i10 & 4) != 0 && (cVar instanceof r)) {
                C5583s.a((r) cVar);
            }
            if ((i10 & 8) != 0 && (cVar instanceof G0)) {
                C5571k.g(cVar).f66472U = true;
            }
            if ((i10 & 64) != 0 && (cVar instanceof B0)) {
                J j10 = C5571k.g((B0) cVar).f66496j0;
                j10.f66543p.f66625T = true;
                O o10 = j10.f66544q;
                if (o10 != null) {
                    o10.f66587Z = true;
                }
            }
            if ((i10 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 && (cVar instanceof z)) {
                z zVar = (z) cVar;
                C5561f c5561f = C5561f.f66755a;
                C5561f.f66756b = null;
                zVar.x1(c5561f);
                if (C5561f.f66756b != null) {
                    if (!zVar.g().f14366H) {
                        p234l1.a.b("visitChildren called on an unattached node");
                    }
                    c cVar3 = new c(0, new i.c[16]);
                    i.c cVar4 = zVar.g().f14372f;
                    if (cVar4 == null) {
                        C5571k.a(cVar3, zVar.g());
                    } else {
                        cVar3.e(cVar4);
                    }
                    while (true) {
                        int i12 = cVar3.f757c;
                        if (i12 == 0) {
                            break;
                        }
                        i.c cVarB = (i.c) cVar3.t(i12 - 1);
                        if ((cVarB.f14370d & 1024) == 0) {
                            C5571k.a(cVar3, cVarB);
                        } else {
                            while (cVarB != null) {
                                if ((cVarB.f14369c & 1024) != 0) {
                                    c cVar5 = null;
                                    while (cVarB != null) {
                                        if (cVarB instanceof J) {
                                            J j11 = (J) cVarB;
                                            C5571k.h(j11).getFocusOwner().g(j11);
                                        } else if ((cVarB.f14369c & 1024) != 0 && (cVarB instanceof AbstractC5575m)) {
                                            int i13 = 0;
                                            for (i.c cVar6 = ((AbstractC5575m) cVarB).f66782M; cVar6 != null; cVar6 = cVar6.f14372f) {
                                                if ((cVar6.f14369c & 1024) != 0) {
                                                    i13++;
                                                    if (i13 == 1) {
                                                        cVarB = cVar6;
                                                    } else {
                                                        if (cVar5 == null) {
                                                            cVar5 = new c(0, new i.c[16]);
                                                        }
                                                        if (cVarB != null) {
                                                            cVar5.e(cVarB);
                                                            cVarB = null;
                                                        }
                                                        cVar5.e(cVar6);
                                                    }
                                                }
                                            }
                                            if (i13 == 1) {
                                            }
                                        }
                                        cVarB = C5571k.b(cVar5);
                                    }
                                    break;
                                }
                                cVarB = cVarB.f14372f;
                            }
                        }
                    }
                }
            }
            if ((i10 & 4096) == 0 || !(cVar instanceof InterfaceC2342j)) {
                return;
            }
            InterfaceC2342j interfaceC2342j = (InterfaceC2342j) cVar;
            C5571k.h(interfaceC2342j).getFocusOwner().v(interfaceC2342j);
        }
    }

    public static final void c(i.c cVar) {
        if (!cVar.f14366H) {
            p234l1.a.b("autoInvalidateUpdatedNode called on unattached node");
        }
        a(cVar, -1, 0);
    }

    public static final int d(i.b bVar) {
        int i10 = bVar instanceof M ? 3 : 1;
        if (bVar instanceof k) {
            i10 |= 4;
        }
        if (bVar instanceof u) {
            i10 |= 8;
        }
        if (bVar instanceof p173i1.C) {
            i10 |= 16;
        }
        if ((bVar instanceof d) || (bVar instanceof g)) {
            i10 |= 32;
        }
        if (bVar instanceof InterfaceC2341i) {
            i10 |= 4096;
        }
        if (bVar instanceof InterfaceC2348p) {
            i10 |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        }
        if (bVar instanceof InterfaceC5458m0) {
            i10 |= 256;
        }
        if (bVar instanceof InterfaceC5475v0) {
            i10 |= 64;
        }
        if (bVar instanceof InterfaceC5464p0) {
            i10 |= 4194304;
        }
        if (bVar instanceof InterfaceC5466q0) {
            i10 |= 128;
        }
        return bVar instanceof p391t1.a ? 524288 | i10 : i10;
    }

    public static final int e(i.c cVar) {
        int i10 = cVar.f14369c;
        if (i10 != 0) {
            return i10;
        }
        Class<?> cls = cVar.getClass();
        G<Object> g10 = f66780a;
        int iA = g10.a(cls);
        if (iA >= 0) {
            return g10.f3522c[iA];
        }
        int i11 = cVar instanceof B ? 3 : 1;
        if (cVar instanceof r) {
            i11 |= 4;
        }
        if (cVar instanceof G0) {
            i11 |= 8;
        }
        if (cVar instanceof D0) {
            i11 |= 16;
        }
        if (cVar instanceof f) {
            i11 |= 32;
        }
        if (cVar instanceof B0) {
            i11 |= 64;
        }
        if (cVar instanceof C5471t0) {
            i11 |= 128;
        } else if (cVar instanceof A) {
            i11 |= 4194432;
        }
        if (cVar instanceof InterfaceC5584t) {
            i11 |= 256;
        }
        if (cVar instanceof InterfaceC5439d) {
            i11 |= 512;
        }
        if (cVar instanceof J) {
            i11 |= 1024;
        }
        if (cVar instanceof z) {
            i11 |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        }
        if (cVar instanceof InterfaceC2342j) {
            i11 |= 4096;
        }
        if (cVar instanceof p133g1.f) {
            i11 |= C.ROLE_FLAG_EASY_TO_READ;
        }
        if (cVar instanceof p214k1.a) {
            i11 |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        }
        if (cVar instanceof InterfaceC5565h) {
            i11 |= 32768;
        }
        if (cVar instanceof h) {
            i11 |= 131072;
        }
        if (cVar instanceof L0) {
            i11 |= 262144;
        }
        if (cVar instanceof p391t1.a) {
            i11 |= 524288;
        }
        if (cVar instanceof N0) {
            i11 |= 1048576;
        }
        if (cVar instanceof p112f1.d) {
            i11 |= 2097152;
        }
        if (cVar instanceof InterfaceC5449i) {
            i11 |= 8388608;
        }
        g10.h(i11, cls);
        return i11;
    }

    public static final int f(i.c cVar) {
        if (!(cVar instanceof AbstractC5575m)) {
            return e(cVar);
        }
        AbstractC5575m abstractC5575m = (AbstractC5575m) cVar;
        int iF = abstractC5575m.f66781L;
        for (i.c cVar2 = abstractC5575m.f66782M; cVar2 != null; cVar2 = cVar2.f14372f) {
            iF |= f(cVar2);
        }
        return iF;
    }

    public static final boolean g(int i10) {
        return ((i10 & 128) != 0) | ((i10 & 4194304) != 0);
    }
}
