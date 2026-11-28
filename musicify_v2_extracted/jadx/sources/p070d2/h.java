package p070d2;

import java.util.HashSet;
import java.util.Iterator;
import p048c2.d;
import p048c2.e;
import p048c2.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b.a f56546a = new b.a();

    public static boolean a(e eVar) {
        e.b bVar;
        e.b bVar2;
        e.b[] bVarArr = eVar.f36422V;
        e.b bVar3 = bVarArr[0];
        e.b bVar4 = bVarArr[1];
        e eVar2 = eVar.f36423W;
        f fVar = eVar2 != null ? (f) eVar2 : null;
        if (fVar != null) {
            e.b bVar5 = fVar.f36422V[0];
            e.b bVar6 = e.b.FIXED;
        }
        if (fVar != null) {
            e.b bVar7 = fVar.f36422V[1];
            e.b bVar8 = e.b.FIXED;
        }
        e.b bVar9 = e.b.FIXED;
        boolean z10 = bVar3 == bVar9 || eVar.F() || bVar3 == e.b.WRAP_CONTENT || (bVar3 == (bVar2 = e.b.MATCH_CONSTRAINT) && eVar.f36462s == 0 && eVar.f36426Z == 0.0f && eVar.y(0)) || (bVar3 == bVar2 && eVar.f36462s == 1 && eVar.z(0, eVar.v()));
        boolean z11 = bVar4 == bVar9 || eVar.G() || bVar4 == e.b.WRAP_CONTENT || (bVar4 == (bVar = e.b.MATCH_CONSTRAINT) && eVar.f36464t == 0 && eVar.f36426Z == 0.0f && eVar.y(1)) || (bVar4 == bVar && eVar.f36464t == 1 && eVar.z(1, eVar.p()));
        return (eVar.f36426Z > 0.0f && (z10 || z11)) || (z10 && z11);
    }

    public static void b(int i10, e eVar, b.InterfaceC0658b interfaceC0658b, boolean z10) {
        d dVar;
        d dVar2;
        d dVar3;
        d dVar4;
        if (eVar.f36452n) {
            return;
        }
        if (!(eVar instanceof f) && eVar.E() && a(eVar)) {
            f.e0(eVar, interfaceC0658b, new b.a());
        }
        d dVarN = eVar.n(d.a.LEFT);
        d dVarN2 = eVar.n(d.a.RIGHT);
        int iD = dVarN.d();
        int iD2 = dVarN2.d();
        HashSet<d> hashSet = dVarN.f36392a;
        if (hashSet != null && dVarN.f36394c) {
            Iterator<d> it = hashSet.iterator();
            while (it.hasNext()) {
                d next = it.next();
                e eVar2 = next.f36395d;
                int i11 = i10 + 1;
                boolean zA = a(eVar2);
                if (eVar2.E() && zA) {
                    f.e0(eVar2, interfaceC0658b, new b.a());
                }
                d dVar5 = eVar2.f36411K;
                d dVar6 = eVar2.f36413M;
                boolean z11 = (next == dVar5 && (dVar4 = dVar6.f36397f) != null && dVar4.f36394c) || (next == dVar6 && (dVar3 = dVar5.f36397f) != null && dVar3.f36394c);
                e.b bVar = eVar2.f36422V[0];
                e.b bVar2 = e.b.MATCH_CONSTRAINT;
                if (bVar != bVar2 || zA) {
                    if (!eVar2.E()) {
                        if (next == dVar5 && dVar6.f36397f == null) {
                            int iE = dVar5.e() + iD;
                            eVar2.P(iE, eVar2.v() + iE);
                            b(i11, eVar2, interfaceC0658b, z10);
                        } else if (next == dVar6 && dVar5.f36397f == null) {
                            int iE2 = iD - dVar6.e();
                            eVar2.P(iE2 - eVar2.v(), iE2);
                            b(i11, eVar2, interfaceC0658b, z10);
                        } else if (z11 && !eVar2.C()) {
                            c(i11, eVar2, interfaceC0658b, z10);
                        }
                    }
                } else if (bVar == bVar2 && eVar2.w >= 0 && eVar2.f36468v >= 0 && (eVar2.f36446j0 == 8 || (eVar2.f36462s == 0 && eVar2.f36426Z == 0.0f))) {
                    if (!eVar2.C() && !eVar2.f36408H && z11 && !eVar2.C()) {
                        d(i11, eVar, interfaceC0658b, eVar2, z10);
                    }
                }
            }
        }
        if (eVar instanceof p048c2.h) {
            return;
        }
        HashSet<d> hashSet2 = dVarN2.f36392a;
        if (hashSet2 != null && dVarN2.f36394c) {
            Iterator<d> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                d next2 = it2.next();
                e eVar3 = next2.f36395d;
                int i12 = i10 + 1;
                boolean zA2 = a(eVar3);
                if (eVar3.E() && zA2) {
                    f.e0(eVar3, interfaceC0658b, new b.a());
                }
                d dVar7 = eVar3.f36411K;
                d dVar8 = eVar3.f36413M;
                boolean z12 = (next2 == dVar7 && (dVar2 = dVar8.f36397f) != null && dVar2.f36394c) || (next2 == dVar8 && (dVar = dVar7.f36397f) != null && dVar.f36394c);
                e.b bVar3 = eVar3.f36422V[0];
                e.b bVar4 = e.b.MATCH_CONSTRAINT;
                if (bVar3 != bVar4 || zA2) {
                    if (!eVar3.E()) {
                        if (next2 == dVar7 && dVar8.f36397f == null) {
                            int iE3 = dVar7.e() + iD2;
                            eVar3.P(iE3, eVar3.v() + iE3);
                            b(i12, eVar3, interfaceC0658b, z10);
                        } else if (next2 == dVar8 && dVar7.f36397f == null) {
                            int iE4 = iD2 - dVar8.e();
                            eVar3.P(iE4 - eVar3.v(), iE4);
                            b(i12, eVar3, interfaceC0658b, z10);
                        } else if (z12 && !eVar3.C()) {
                            c(i12, eVar3, interfaceC0658b, z10);
                        }
                    }
                } else if (bVar3 == bVar4 && eVar3.w >= 0 && eVar3.f36468v >= 0) {
                    if (eVar3.f36446j0 == 8 || (eVar3.f36462s == 0 && eVar3.f36426Z == 0.0f)) {
                        if (!eVar3.C() && !eVar3.f36408H && z12 && !eVar3.C()) {
                            d(i12, eVar, interfaceC0658b, eVar3, z10);
                        }
                    }
                }
            }
        }
        eVar.f36452n = true;
    }

    public static void c(int i10, e eVar, b.InterfaceC0658b interfaceC0658b, boolean z10) {
        float f10 = eVar.f36440g0;
        d dVar = eVar.f36411K;
        int iD = dVar.f36397f.d();
        d dVar2 = eVar.f36413M;
        int iD2 = dVar2.f36397f.d();
        int iE = dVar.e() + iD;
        int iE2 = iD2 - dVar2.e();
        if (iD == iD2) {
            f10 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iV = eVar.v();
        int i11 = (iD2 - iD) - iV;
        if (iD > iD2) {
            i11 = (iD - iD2) - iV;
        }
        int i12 = ((int) (i11 > 0 ? (f10 * i11) + 0.5f : f10 * i11)) + iD;
        int i13 = i12 + iV;
        if (iD > iD2) {
            i13 = i12 - iV;
        }
        eVar.P(i12, i13);
        b(i10 + 1, eVar, interfaceC0658b, z10);
    }

    public static void d(int i10, e eVar, b.InterfaceC0658b interfaceC0658b, e eVar2, boolean z10) {
        float f10 = eVar2.f36440g0;
        d dVar = eVar2.f36411K;
        int iE = dVar.e() + dVar.f36397f.d();
        d dVar2 = eVar2.f36413M;
        int iD = dVar2.f36397f.d() - dVar2.e();
        if (iD >= iE) {
            int iV = eVar2.v();
            if (eVar2.f36446j0 != 8) {
                int i11 = eVar2.f36462s;
                if (i11 == 2) {
                    iV = (int) (eVar2.f36440g0 * 0.5f * (eVar instanceof f ? eVar.v() : eVar.f36423W.v()));
                } else if (i11 == 0) {
                    iV = iD - iE;
                }
                iV = Math.max(eVar2.f36468v, iV);
                int i12 = eVar2.w;
                if (i12 > 0) {
                    iV = Math.min(i12, iV);
                }
            }
            int i13 = iE + ((int) ((f10 * ((iD - iE) - iV)) + 0.5f));
            eVar2.P(i13, iV + i13);
            b(i10 + 1, eVar2, interfaceC0658b, z10);
        }
    }

    public static void e(int i10, e eVar, b.InterfaceC0658b interfaceC0658b) {
        float f10 = eVar.f36442h0;
        d dVar = eVar.f36412L;
        int iD = dVar.f36397f.d();
        d dVar2 = eVar.f36414N;
        int iD2 = dVar2.f36397f.d();
        int iE = dVar.e() + iD;
        int iE2 = iD2 - dVar2.e();
        if (iD == iD2) {
            f10 = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iP = eVar.p();
        int i11 = (iD2 - iD) - iP;
        if (iD > iD2) {
            i11 = (iD - iD2) - iP;
        }
        int i12 = (int) (i11 > 0 ? (f10 * i11) + 0.5f : f10 * i11);
        int i13 = iD + i12;
        int i14 = i13 + iP;
        if (iD > iD2) {
            i13 = iD - i12;
            i14 = i13 - iP;
        }
        eVar.Q(i13, i14);
        g(i10 + 1, eVar, interfaceC0658b);
    }

    public static void f(int i10, e eVar, b.InterfaceC0658b interfaceC0658b, e eVar2) {
        float f10 = eVar2.f36442h0;
        d dVar = eVar2.f36412L;
        int iE = dVar.e() + dVar.f36397f.d();
        d dVar2 = eVar2.f36414N;
        int iD = dVar2.f36397f.d() - dVar2.e();
        if (iD >= iE) {
            int iP = eVar2.p();
            if (eVar2.f36446j0 != 8) {
                int i11 = eVar2.f36464t;
                if (i11 == 2) {
                    iP = (int) (f10 * 0.5f * (eVar instanceof f ? eVar.p() : eVar.f36423W.p()));
                } else if (i11 == 0) {
                    iP = iD - iE;
                }
                iP = Math.max(eVar2.f36470y, iP);
                int i12 = eVar2.f36471z;
                if (i12 > 0) {
                    iP = Math.min(i12, iP);
                }
            }
            int i13 = iE + ((int) ((f10 * ((iD - iE) - iP)) + 0.5f));
            eVar2.Q(i13, iP + i13);
            g(i10 + 1, eVar2, interfaceC0658b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    public static void g(int i10, e eVar, b.InterfaceC0658b interfaceC0658b) {
        boolean z10;
        d dVar;
        d dVar2;
        d dVar3;
        d dVar4;
        if (eVar.f36454o) {
            return;
        }
        if (!(eVar instanceof f) && eVar.E() && a(eVar)) {
            f.e0(eVar, interfaceC0658b, new b.a());
        }
        d dVarN = eVar.n(d.a.TOP);
        d dVarN2 = eVar.n(d.a.BOTTOM);
        int iD = dVarN.d();
        int iD2 = dVarN2.d();
        HashSet<d> hashSet = dVarN.f36392a;
        char c10 = 1;
        if (hashSet != null && dVarN.f36394c) {
            Iterator<d> it = hashSet.iterator();
            while (it.hasNext()) {
                d next = it.next();
                e eVar2 = next.f36395d;
                int i11 = i10 + 1;
                boolean zA = a(eVar2);
                if (eVar2.E() && zA) {
                    f.e0(eVar2, interfaceC0658b, new b.a());
                }
                d dVar5 = eVar2.f36412L;
                d dVar6 = eVar2.f36414N;
                char c11 = ((next == dVar5 && (dVar4 = dVar6.f36397f) != null && dVar4.f36394c) || (next == dVar6 && (dVar3 = dVar5.f36397f) != null && dVar3.f36394c)) ? c10 : (char) 0;
                e.b bVar = eVar2.f36422V[c10];
                char c12 = c10;
                e.b bVar2 = e.b.MATCH_CONSTRAINT;
                if (bVar != bVar2 || zA) {
                    if (!eVar2.E()) {
                        if (next == dVar5 && dVar6.f36397f == null) {
                            int iE = dVar5.e() + iD;
                            eVar2.Q(iE, eVar2.p() + iE);
                            g(i11, eVar2, interfaceC0658b);
                        } else if (next == dVar6 && dVar5.f36397f == null) {
                            int iE2 = iD - dVar6.e();
                            eVar2.Q(iE2 - eVar2.p(), iE2);
                            g(i11, eVar2, interfaceC0658b);
                        } else if (c11 != 0 && !eVar2.D()) {
                            e(i11, eVar2, interfaceC0658b);
                        }
                    }
                } else if (bVar == bVar2 && eVar2.f36471z >= 0 && eVar2.f36470y >= 0 && ((eVar2.f36446j0 == 8 || (eVar2.f36464t == 0 && eVar2.f36426Z == 0.0f)) && !eVar2.D() && !eVar2.f36408H && c11 != 0 && !eVar2.D())) {
                    f(i11, eVar, interfaceC0658b, eVar2);
                }
                c10 = c12;
            }
        }
        ?? r17 = c10;
        if (eVar instanceof p048c2.h) {
            return;
        }
        HashSet<d> hashSet2 = dVarN2.f36392a;
        if (hashSet2 != null && dVarN2.f36394c) {
            Iterator<d> it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                d next2 = it2.next();
                e eVar3 = next2.f36395d;
                int i12 = i10 + 1;
                boolean zA2 = a(eVar3);
                if (eVar3.E() && zA2) {
                    f.e0(eVar3, interfaceC0658b, new b.a());
                }
                d dVar7 = eVar3.f36412L;
                d dVar8 = eVar3.f36414N;
                ?? r11 = ((next2 == dVar7 && (dVar2 = dVar8.f36397f) != null && dVar2.f36394c) || (next2 == dVar8 && (dVar = dVar7.f36397f) != null && dVar.f36394c)) ? r17 == true ? 1 : 0 : 0;
                e.b bVar3 = eVar3.f36422V[r17 == true ? 1 : 0];
                e.b bVar4 = e.b.MATCH_CONSTRAINT;
                if (bVar3 != bVar4 || zA2) {
                    if (!eVar3.E()) {
                        if (next2 == dVar7 && dVar8.f36397f == null) {
                            int iE3 = dVar7.e() + iD2;
                            eVar3.Q(iE3, eVar3.p() + iE3);
                            g(i12, eVar3, interfaceC0658b);
                        } else if (next2 == dVar8 && dVar7.f36397f == null) {
                            int iE4 = iD2 - dVar8.e();
                            eVar3.Q(iE4 - eVar3.p(), iE4);
                            g(i12, eVar3, interfaceC0658b);
                        } else if (r11 != 0 && !eVar3.D()) {
                            e(i12, eVar3, interfaceC0658b);
                        }
                    }
                } else if (bVar3 == bVar4 && eVar3.f36471z >= 0 && eVar3.f36470y >= 0 && (eVar3.f36446j0 == 8 || (eVar3.f36464t == 0 && eVar3.f36426Z == 0.0f))) {
                    if (!eVar3.D() && !eVar3.f36408H && r11 != 0 && !eVar3.D()) {
                        f(i12, eVar, interfaceC0658b, eVar3);
                    }
                }
            }
        }
        d dVarN3 = eVar.n(d.a.BASELINE);
        if (dVarN3.f36392a != null && dVarN3.f36394c) {
            int iD3 = dVarN3.d();
            for (d dVar9 : dVarN3.f36392a) {
                e eVar4 = dVar9.f36395d;
                int i13 = i10 + 1;
                boolean zA3 = a(eVar4);
                if (eVar4.E() && zA3) {
                    f.e0(eVar4, interfaceC0658b, new b.a());
                }
                if (eVar4.f36422V[r17 == true ? 1 : 0] != e.b.MATCH_CONSTRAINT || zA3) {
                    if (!eVar4.E()) {
                        d dVar10 = eVar4.f36415O;
                        if (dVar9 == dVar10) {
                            int iE5 = dVar9.e() + iD3;
                            if (eVar4.f36406F) {
                                int i14 = iE5 - eVar4.f36434d0;
                                int i15 = eVar4.f36425Y + i14;
                                eVar4.f36432c0 = i14;
                                eVar4.f36412L.l(i14);
                                eVar4.f36414N.l(i15);
                                dVar10.l(iE5);
                                z10 = r17 == true ? 1 : 0;
                                eVar4.f36450m = z10;
                            } else {
                                z10 = r17 == true ? 1 : 0;
                            }
                            g(i13, eVar4, interfaceC0658b);
                        }
                        r17 = z10;
                    }
                }
                z10 = r17 == true ? 1 : 0;
                r17 = z10;
            }
        }
        eVar.f36454o = r17;
    }
}
