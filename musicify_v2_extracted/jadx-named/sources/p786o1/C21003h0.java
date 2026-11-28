package p786o1;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import com.google.android.exoplayer2.C16311C;
import p022B0.C0212c;
import p108F.C1180G;
import p108F.C1188O;
import p294O0.InterfaceC4280i;
import p378S0.InterfaceC5661k;
import p398T0.C6228J;
import p398T0.InterfaceC6245i;
import p398T0.InterfaceC6246j;
import p398T0.InterfaceC6252p;
import p398T0.InterfaceC6262z;
import p630f1.InterfaceC18357d;
import p649g1.InterfaceC18626f;
import p649g1.InterfaceC18628h;
import p683i1.InterfaceC19041C;
import p724k1.InterfaceC19639a;
import p741l1.C20115a;
import p757m1.C20546t0;
import p757m1.InterfaceC20482M;
import p757m1.InterfaceC20513d;
import p757m1.InterfaceC20523i;
import p757m1.InterfaceC20532m0;
import p757m1.InterfaceC20538p0;
import p757m1.InterfaceC20540q0;
import p757m1.InterfaceC20550v0;
import p770n1.InterfaceC20722d;
import p770n1.InterfaceC20724f;
import p770n1.InterfaceC20725g;
import p874t1.InterfaceC23245a;
import p921w1.InterfaceC24280u;

/* JADX INFO: renamed from: o1.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21003h0 {

    /* JADX INFO: renamed from: a */
    public static final C1180G<Object> f68454a = C1188O.m2059a();

    /* JADX INFO: renamed from: a */
    public static final void m27756a(InterfaceC4280i.c cVar, int i10, int i11) {
        if (!(cVar instanceof AbstractC21012m)) {
            m27757b(cVar, i10 & cVar.f14551c, i11);
            return;
        }
        AbstractC21012m abstractC21012m = (AbstractC21012m) cVar;
        m27757b(cVar, abstractC21012m.f68455L & i10, i11);
        int i12 = (~abstractC21012m.f68455L) & i10;
        for (InterfaceC4280i.c cVar2 = abstractC21012m.f68456M; cVar2 != null; cVar2 = cVar2.f14554f) {
            m27756a(cVar2, i12, i11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final void m27757b(InterfaceC4280i.c cVar, int i10, int i11) {
        if (i11 != 0 || cVar.mo4788g2()) {
            if ((i10 & 2) != 0 && (cVar instanceof InterfaceC20950B)) {
                C21008k.m27770g((InterfaceC20950B) cVar).m27571P();
                if (i11 == 2) {
                    C21008k.m27768e(cVar, 2).m27722K1();
                }
            }
            if ((i10 & 128) != 0 && i11 != 2) {
                C21008k.m27770g(cVar).m27571P();
            }
            if ((4194304 & i10) != 0 && i11 != 2) {
                C20956E c20956eM27770g = C21008k.m27770g(cVar);
                C20956E.c cVar2 = C20956E.f68132u0;
                c20956eM27770g.m27586f0(false);
            }
            if ((i10 & 256) != 0 && (cVar instanceof InterfaceC21026t)) {
                if (i11 == 1) {
                    C20956E c20956eM27770g2 = C21008k.m27770g(cVar);
                    c20956eM27770g2.m27593l0(c20956eM27770g2.f68176s0 + 1);
                } else if (i11 == 2) {
                    C20956E c20956eM27770g3 = C21008k.m27770g(cVar);
                    c20956eM27770g3.m27593l0(c20956eM27770g3.f68176s0 - 1);
                }
                if (i11 != 2) {
                    C20956E c20956eM27770g4 = C21008k.m27770g(cVar);
                    if (c20956eM27770g4.f68176s0 != 0 && !c20956eM27770g4.m27558C() && !c20956eM27770g4.m27559D() && !c20956eM27770g4.f68175r0) {
                        ((ViewTreeObserverOnGlobalLayoutListenerC8824a) C20964I.m27619a(c20956eM27770g4)).m11465J(c20956eM27770g4);
                    }
                }
            }
            if ((i10 & 4) != 0 && (cVar instanceof InterfaceC21022r)) {
                C21024s.m27795a((InterfaceC21022r) cVar);
            }
            if ((i10 & 8) != 0 && (cVar instanceof InterfaceC20961G0)) {
                C21008k.m27770g(cVar).f68141U = true;
            }
            if ((i10 & 64) != 0 && (cVar instanceof InterfaceC20951B0)) {
                C20966J c20966j = C21008k.m27770g((InterfaceC20951B0) cVar).f68165j0;
                c20966j.f68214p.f68298T = true;
                C20976O c20976o = c20966j.f68215q;
                if (c20976o != null) {
                    c20976o.f68259Z = true;
                }
            }
            if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 && (cVar instanceof InterfaceC6262z)) {
                InterfaceC6262z interfaceC6262z = (InterfaceC6262z) cVar;
                C20998f c20998f = C20998f.f68429a;
                C20998f.f68430b = null;
                interfaceC6262z.mo7177x1(c20998f);
                if (C20998f.f68430b != null) {
                    if (!interfaceC6262z.mo6438g().f14548H) {
                        C20115a.m26657b("visitChildren called on an unattached node");
                    }
                    C0212c c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                    InterfaceC4280i.c cVar3 = interfaceC6262z.mo6438g().f14554f;
                    if (cVar3 == null) {
                        C21008k.m27764a(c0212c, interfaceC6262z.mo6438g());
                    } else {
                        c0212c.m403e(cVar3);
                    }
                    while (true) {
                        int i12 = c0212c.f734c;
                        if (i12 == 0) {
                            break;
                        }
                        InterfaceC4280i.c cVarM27765b = (InterfaceC4280i.c) c0212c.m412t(i12 - 1);
                        if ((cVarM27765b.f14552d & 1024) == 0) {
                            C21008k.m27764a(c0212c, cVarM27765b);
                        } else {
                            while (cVarM27765b != null) {
                                if ((cVarM27765b.f14551c & 1024) != 0) {
                                    C0212c c0212c2 = null;
                                    while (cVarM27765b != null) {
                                        if (cVarM27765b instanceof C6228J) {
                                            C6228J c6228j = (C6228J) cVarM27765b;
                                            C21008k.m27771h(c6228j).getFocusOwner().mo8563g(c6228j);
                                        } else if ((cVarM27765b.f14551c & 1024) != 0 && (cVarM27765b instanceof AbstractC21012m)) {
                                            int i13 = 0;
                                            for (InterfaceC4280i.c cVar4 = ((AbstractC21012m) cVarM27765b).f68456M; cVar4 != null; cVar4 = cVar4.f14554f) {
                                                if ((cVar4.f14551c & 1024) != 0) {
                                                    i13++;
                                                    if (i13 == 1) {
                                                        cVarM27765b = cVar4;
                                                    } else {
                                                        if (c0212c2 == null) {
                                                            c0212c2 = new C0212c(0, new InterfaceC4280i.c[16]);
                                                        }
                                                        if (cVarM27765b != null) {
                                                            c0212c2.m403e(cVarM27765b);
                                                            cVarM27765b = null;
                                                        }
                                                        c0212c2.m403e(cVar4);
                                                    }
                                                }
                                            }
                                            if (i13 == 1) {
                                            }
                                        }
                                        cVarM27765b = C21008k.m27765b(c0212c2);
                                    }
                                    break;
                                }
                                cVarM27765b = cVarM27765b.f14554f;
                            }
                        }
                    }
                }
            }
            if ((i10 & 4096) == 0 || !(cVar instanceof InterfaceC6246j)) {
                return;
            }
            InterfaceC6246j interfaceC6246j = (InterfaceC6246j) cVar;
            C21008k.m27771h(interfaceC6246j).getFocusOwner().mo8578v(interfaceC6246j);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m27758c(InterfaceC4280i.c cVar) {
        if (!cVar.f14548H) {
            C20115a.m26657b("autoInvalidateUpdatedNode called on unattached node");
        }
        m27756a(cVar, -1, 0);
    }

    /* JADX INFO: renamed from: d */
    public static final int m27759d(InterfaceC4280i.b bVar) {
        int i10 = bVar instanceof InterfaceC20482M ? 3 : 1;
        if (bVar instanceof InterfaceC5661k) {
            i10 |= 4;
        }
        if (bVar instanceof InterfaceC24280u) {
            i10 |= 8;
        }
        if (bVar instanceof InterfaceC19041C) {
            i10 |= 16;
        }
        if ((bVar instanceof InterfaceC20722d) || (bVar instanceof InterfaceC20725g)) {
            i10 |= 32;
        }
        if (bVar instanceof InterfaceC6245i) {
            i10 |= 4096;
        }
        if (bVar instanceof InterfaceC6252p) {
            i10 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        }
        if (bVar instanceof InterfaceC20532m0) {
            i10 |= 256;
        }
        if (bVar instanceof InterfaceC20550v0) {
            i10 |= 64;
        }
        if (bVar instanceof InterfaceC20538p0) {
            i10 |= 4194304;
        }
        if (bVar instanceof InterfaceC20540q0) {
            i10 |= 128;
        }
        return bVar instanceof InterfaceC23245a ? 524288 | i10 : i10;
    }

    /* JADX INFO: renamed from: e */
    public static final int m27760e(InterfaceC4280i.c cVar) {
        int i10 = cVar.f14551c;
        if (i10 != 0) {
            return i10;
        }
        Class<?> cls = cVar.getClass();
        C1180G<Object> c1180g = f68454a;
        int iM2057a = c1180g.m2057a(cls);
        if (iM2057a >= 0) {
            return c1180g.f3532c[iM2057a];
        }
        int i11 = cVar instanceof InterfaceC20950B ? 3 : 1;
        if (cVar instanceof InterfaceC21022r) {
            i11 |= 4;
        }
        if (cVar instanceof InterfaceC20961G0) {
            i11 |= 8;
        }
        if (cVar instanceof InterfaceC20955D0) {
            i11 |= 16;
        }
        if (cVar instanceof InterfaceC20724f) {
            i11 |= 32;
        }
        if (cVar instanceof InterfaceC20951B0) {
            i11 |= 64;
        }
        if (cVar instanceof C20546t0) {
            i11 |= 128;
        } else if (cVar instanceof InterfaceC20948A) {
            i11 |= 4194432;
        }
        if (cVar instanceof InterfaceC21026t) {
            i11 |= 256;
        }
        if (cVar instanceof InterfaceC20513d) {
            i11 |= 512;
        }
        if (cVar instanceof C6228J) {
            i11 |= 1024;
        }
        if (cVar instanceof InterfaceC6262z) {
            i11 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        }
        if (cVar instanceof InterfaceC6246j) {
            i11 |= 4096;
        }
        if (cVar instanceof InterfaceC18626f) {
            i11 |= C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if (cVar instanceof InterfaceC19639a) {
            i11 |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        }
        if (cVar instanceof InterfaceC21002h) {
            i11 |= 32768;
        }
        if (cVar instanceof InterfaceC18628h) {
            i11 |= 131072;
        }
        if (cVar instanceof InterfaceC20971L0) {
            i11 |= 262144;
        }
        if (cVar instanceof InterfaceC23245a) {
            i11 |= 524288;
        }
        if (cVar instanceof InterfaceC20975N0) {
            i11 |= 1048576;
        }
        if (cVar instanceof InterfaceC18357d) {
            i11 |= 2097152;
        }
        if (cVar instanceof InterfaceC20523i) {
            i11 |= 8388608;
        }
        c1180g.m2023h(i11, cls);
        return i11;
    }

    /* JADX INFO: renamed from: f */
    public static final int m27761f(InterfaceC4280i.c cVar) {
        if (!(cVar instanceof AbstractC21012m)) {
            return m27760e(cVar);
        }
        AbstractC21012m abstractC21012m = (AbstractC21012m) cVar;
        int iM27761f = abstractC21012m.f68455L;
        for (InterfaceC4280i.c cVar2 = abstractC21012m.f68456M; cVar2 != null; cVar2 = cVar2.f14554f) {
            iM27761f |= m27761f(cVar2);
        }
        return iM27761f;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m27762g(int i10) {
        return ((i10 & 128) != 0) | ((i10 & 4194304) != 0);
    }
}
