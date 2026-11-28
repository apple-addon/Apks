package p070d2;

import I6.P;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p048c2.d;
import p048c2.f;
import p048c2.h;
import p048c2.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f56526a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f56529d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b.InterfaceC0658b f56531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b.a f56532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<m> f56533h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f56527b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f56528c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<p> f56530e = new ArrayList<>();

    public e(f fVar) {
        new ArrayList();
        this.f56531f = null;
        this.f56532g = new b.a();
        this.f56533h = new ArrayList<>();
        this.f56526a = fVar;
        this.f56529d = fVar;
    }

    public final void a(f fVar, int i10, ArrayList arrayList, m mVar) {
        p pVar = fVar.f56537d;
        if (pVar.f56561c == null) {
            f fVar2 = this.f56526a;
            if (pVar == fVar2.f36433d || pVar == fVar2.f36435e) {
                return;
            }
            if (mVar == null) {
                mVar = new m();
                mVar.f56549a = null;
                mVar.f56550b = new ArrayList<>();
                mVar.f56549a = pVar;
                arrayList.add(mVar);
            }
            pVar.f56561c = mVar;
            mVar.f56550b.add(pVar);
            f fVar3 = pVar.f56566h;
            for (d dVar : fVar3.f56544k) {
                if (dVar instanceof f) {
                    a((f) dVar, i10, arrayList, mVar);
                }
            }
            f fVar4 = pVar.f56567i;
            for (d dVar2 : fVar4.f56544k) {
                if (dVar2 instanceof f) {
                    a((f) dVar2, i10, arrayList, mVar);
                }
            }
            if (i10 == 1 && (pVar instanceof n)) {
                for (d dVar3 : ((n) pVar).f56551k.f56544k) {
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i10, arrayList, mVar);
                    }
                }
            }
            Iterator it = fVar3.l.iterator();
            while (it.hasNext()) {
                a((f) it.next(), i10, arrayList, mVar);
            }
            Iterator it2 = fVar4.l.iterator();
            while (it2.hasNext()) {
                a((f) it2.next(), i10, arrayList, mVar);
            }
            if (i10 == 1 && (pVar instanceof n)) {
                Iterator it3 = ((n) pVar).f56551k.l.iterator();
                while (it3.hasNext()) {
                    a((f) it3.next(), i10, arrayList, mVar);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:165:0x01ac A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x027d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x01a2  */
    public final void b(f fVar) {
        int iV;
        c2.e.b bVar;
        float f10;
        c2.e.b bVar2;
        c2.e.b bVar3;
        c2.e.b bVar4;
        c2.e.b bVar5;
        for (p048c2.e eVar : fVar.f36557v0) {
            c2.e.b[] bVarArr = eVar.f36422V;
            c2.e.b bVar6 = bVarArr[0];
            c2.e.b bVar7 = bVarArr[1];
            if (eVar.f36446j0 == 8) {
                eVar.f36427a = true;
            } else {
                float f11 = eVar.f36469x;
                if (f11 < 1.0f && bVar6 == c2.e.b.MATCH_CONSTRAINT) {
                    eVar.f36462s = 2;
                }
                float f12 = eVar.f36401A;
                if (f12 < 1.0f && bVar7 == c2.e.b.MATCH_CONSTRAINT) {
                    eVar.f36464t = 2;
                }
                if (eVar.f36426Z > 0.0f) {
                    c2.e.b bVar8 = c2.e.b.MATCH_CONSTRAINT;
                    if (bVar6 == bVar8 && (bVar7 == c2.e.b.WRAP_CONTENT || bVar7 == c2.e.b.FIXED)) {
                        eVar.f36462s = 3;
                    } else if (bVar7 == bVar8 && (bVar6 == c2.e.b.WRAP_CONTENT || bVar6 == c2.e.b.FIXED)) {
                        eVar.f36464t = 3;
                    } else if (bVar6 == bVar8 && bVar7 == bVar8) {
                        if (eVar.f36462s == 0) {
                            eVar.f36462s = 3;
                        }
                        if (eVar.f36464t == 0) {
                            eVar.f36464t = 3;
                        }
                    }
                }
                c2.e.b bVar9 = c2.e.b.MATCH_CONSTRAINT;
                d dVar = eVar.f36413M;
                d dVar2 = eVar.f36411K;
                if (bVar6 == bVar9 && eVar.f36462s == 1 && (dVar2.f36397f == null || dVar.f36397f == null)) {
                    bVar6 = c2.e.b.WRAP_CONTENT;
                }
                d dVar3 = eVar.f36414N;
                d dVar4 = eVar.f36412L;
                if (bVar7 == bVar9 && eVar.f36464t == 1 && (dVar4.f36397f == null || dVar3.f36397f == null)) {
                    bVar7 = c2.e.b.WRAP_CONTENT;
                }
                l lVar = eVar.f36433d;
                lVar.f56562d = bVar6;
                int i10 = eVar.f36462s;
                lVar.f56559a = i10;
                n nVar = eVar.f36435e;
                nVar.f56562d = bVar7;
                int i11 = eVar.f36464t;
                nVar.f56559a = i11;
                c2.e.b bVar10 = c2.e.b.MATCH_PARENT;
                if ((bVar6 == bVar10 || bVar6 == c2.e.b.FIXED || bVar6 == c2.e.b.WRAP_CONTENT) && (bVar7 == bVar10 || bVar7 == c2.e.b.FIXED || bVar7 == c2.e.b.WRAP_CONTENT)) {
                    c2.e.b bVar11 = bVar6;
                    int iV2 = eVar.v();
                    if (bVar11 == bVar10) {
                        iV = (fVar.v() - dVar2.f36398g) - dVar.f36398g;
                        bVar = c2.e.b.FIXED;
                    } else {
                        iV = iV2;
                        bVar = bVar11;
                    }
                    int iP = eVar.p();
                    if (bVar7 == bVar10) {
                        iP = (fVar.p() - dVar4.f36398g) - dVar3.f36398g;
                        bVar7 = c2.e.b.FIXED;
                    }
                    f(eVar, bVar, iV, bVar7, iP);
                    eVar.f36433d.f56563e.d(eVar.v());
                    eVar.f36435e.f56563e.d(eVar.p());
                    eVar.f36427a = true;
                } else {
                    d[] dVarArr = eVar.f36419S;
                    c2.e.b bVar12 = bVar6;
                    if (bVar6 != bVar9 || (bVar7 != (bVar5 = c2.e.b.WRAP_CONTENT) && bVar7 != c2.e.b.FIXED)) {
                        f10 = f12;
                        bVar2 = bVar7;
                        if (bVar2 == bVar9 || !(bVar12 == (bVar4 = c2.e.b.WRAP_CONTENT) || bVar12 == c2.e.b.FIXED)) {
                            bVar3 = bVar2;
                            if (bVar12 != bVar9 && bVar3 == bVar9) {
                                if (i10 == 1 || i11 == 1) {
                                    c2.e.b bVar13 = c2.e.b.WRAP_CONTENT;
                                    f(eVar, bVar13, 0, bVar13, 0);
                                    eVar.f36433d.f56563e.f56545m = eVar.v();
                                    eVar.f36435e.f56563e.f56545m = eVar.p();
                                } else if (i11 == 2 && i10 == 2) {
                                    c2.e.b[] bVarArr2 = fVar.f36422V;
                                    c2.e.b bVar14 = bVarArr2[0];
                                    c2.e.b bVar15 = c2.e.b.FIXED;
                                    if (bVar14 == bVar15 && bVarArr2[1] == bVar15) {
                                        f(eVar, bVar15, (int) ((f11 * fVar.v()) + 0.5f), bVar15, (int) ((f10 * fVar.p()) + 0.5f));
                                        eVar.f36433d.f56563e.d(eVar.v());
                                        eVar.f36435e.f56563e.d(eVar.p());
                                        eVar.f36427a = true;
                                    }
                                }
                            }
                        } else if (i11 == 3) {
                            if (bVar12 == bVar4) {
                                f(eVar, bVar4, 0, bVar4, 0);
                            }
                            int iV3 = eVar.v();
                            float f13 = eVar.f36426Z;
                            if (eVar.f36428a0 == -1) {
                                f13 = 1.0f / f13;
                            }
                            c2.e.b bVar16 = c2.e.b.FIXED;
                            f(eVar, bVar16, iV3, bVar16, (int) ((iV3 * f13) + 0.5f));
                            eVar.f36433d.f56563e.d(eVar.v());
                            eVar.f36435e.f56563e.d(eVar.p());
                            eVar.f36427a = true;
                        } else {
                            bVar3 = bVar2;
                            if (i11 == 1) {
                                f(eVar, bVar12, 0, bVar4, 0);
                                eVar.f36435e.f56563e.f56545m = eVar.p();
                            } else if (i11 == 2) {
                                c2.e.b bVar17 = fVar.f36422V[1];
                                c2.e.b bVar18 = c2.e.b.FIXED;
                                if (bVar17 == bVar18 || bVar17 == bVar10) {
                                    f(eVar, bVar12, eVar.v(), bVar18, (int) ((fVar.p() * f10) + 0.5f));
                                    eVar.f36433d.f56563e.d(eVar.v());
                                    eVar.f36435e.f56563e.d(eVar.p());
                                    eVar.f36427a = true;
                                } else if (bVar12 != bVar9) {
                                }
                            } else if (dVarArr[2].f36397f == null || dVarArr[3].f36397f == null) {
                                f(eVar, bVar4, 0, bVar3, 0);
                                eVar.f36433d.f56563e.d(eVar.v());
                                eVar.f36435e.f56563e.d(eVar.p());
                                eVar.f36427a = true;
                            } else if (bVar12 != bVar9) {
                            }
                        }
                    } else if (i10 == 3) {
                        if (bVar7 == bVar5) {
                            f(eVar, bVar5, 0, bVar5, 0);
                        }
                        int iP2 = eVar.p();
                        int i12 = (int) ((iP2 * eVar.f36426Z) + 0.5f);
                        c2.e.b bVar19 = c2.e.b.FIXED;
                        f(eVar, bVar19, i12, bVar19, iP2);
                        eVar.f36433d.f56563e.d(eVar.v());
                        eVar.f36435e.f56563e.d(eVar.p());
                        eVar.f36427a = true;
                    } else if (i10 == 1) {
                        f(eVar, bVar5, 0, bVar7, 0);
                        eVar.f36433d.f56563e.f56545m = eVar.v();
                    } else {
                        bVar2 = bVar7;
                        if (i10 == 2) {
                            c2.e.b bVar20 = fVar.f36422V[0];
                            f10 = f12;
                            c2.e.b bVar21 = c2.e.b.FIXED;
                            if (bVar20 == bVar21 || bVar20 == bVar10) {
                                f(eVar, bVar21, (int) ((f11 * fVar.v()) + 0.5f), bVar2, eVar.p());
                                eVar.f36433d.f56563e.d(eVar.v());
                                eVar.f36435e.f56563e.d(eVar.p());
                                eVar.f36427a = true;
                            } else {
                                if (bVar2 == bVar9) {
                                }
                                bVar3 = bVar2;
                                if (bVar12 != bVar9) {
                                }
                            }
                        } else {
                            f10 = f12;
                            if (dVarArr[0].f36397f == null || dVarArr[1].f36397f == null) {
                                f(eVar, bVar5, 0, bVar2, 0);
                                eVar.f36433d.f56563e.d(eVar.v());
                                eVar.f36435e.f56563e.d(eVar.p());
                                eVar.f36427a = true;
                            } else {
                                if (bVar2 == bVar9) {
                                }
                                bVar3 = bVar2;
                                if (bVar12 != bVar9) {
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void c() {
        ArrayList<p> arrayList = this.f56530e;
        arrayList.clear();
        f fVar = this.f56529d;
        fVar.f36433d.f();
        fVar.f36435e.f();
        arrayList.add(fVar.f36433d);
        arrayList.add(fVar.f36435e);
        HashSet hashSet = null;
        for (p048c2.e eVar : fVar.f36557v0) {
            if (eVar instanceof h) {
                j jVar = new j(eVar);
                eVar.f36433d.f();
                eVar.f36435e.f();
                jVar.f56564f = ((h) eVar).f36541z0;
                arrayList.add(jVar);
            } else {
                if (eVar.C()) {
                    if (eVar.f36429b == null) {
                        eVar.f36429b = new c(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f36429b);
                } else {
                    arrayList.add(eVar.f36433d);
                }
                if (eVar.D()) {
                    if (eVar.f36431c == null) {
                        eVar.f36431c = new c(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f36431c);
                } else {
                    arrayList.add(eVar.f36435e);
                }
                if (eVar instanceof j) {
                    arrayList.add(new k(eVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<p> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
        for (p pVar : arrayList) {
            if (pVar.f56560b != fVar) {
                pVar.d();
            }
        }
        ArrayList<m> arrayList2 = this.f56533h;
        arrayList2.clear();
        f fVar2 = this.f56526a;
        e(fVar2.f36433d, 0, arrayList2);
        e(fVar2.f36435e, 1, arrayList2);
        this.f56527b = false;
    }

    public final int d(f fVar, int i10) {
        ArrayList<m> arrayList;
        int i11;
        long j10;
        float f10;
        long j11;
        ArrayList<m> arrayList2 = this.f56533h;
        int size = arrayList2.size();
        long j12 = 0;
        int i12 = 0;
        long jMax = 0;
        while (i12 < size) {
            p pVar = arrayList2.get(i12).f56549a;
            if (!(pVar instanceof c) ? !(i10 != 0 ? (pVar instanceof n) : (pVar instanceof l)) : ((c) pVar).f56564f != i10) {
                f fVar2 = (i10 == 0 ? fVar.f36433d : fVar.f36435e).f56566h;
                f fVar3 = (i10 == 0 ? fVar.f36433d : fVar.f36435e).f56567i;
                boolean zContains = pVar.f56566h.l.contains(fVar2);
                f fVar4 = pVar.f56567i;
                boolean zContains2 = fVar4.l.contains(fVar3);
                long j13 = pVar.j();
                f fVar5 = pVar.f56566h;
                if (zContains && zContains2) {
                    long jB = m.b(fVar5, j12);
                    arrayList = arrayList2;
                    long jA = m.a(fVar4, j12);
                    long j14 = jB - j13;
                    int i13 = fVar4.f56539f;
                    i11 = i12;
                    if (j14 >= (-i13)) {
                        j14 += (long) i13;
                    }
                    long j15 = fVar5.f56539f;
                    long j16 = ((-jA) - j13) - j15;
                    if (j16 >= j15) {
                        j16 -= j15;
                    }
                    p048c2.e eVar = pVar.f56560b;
                    if (i10 == 0) {
                        f10 = eVar.f36440g0;
                    } else if (i10 == 1) {
                        f10 = eVar.f36442h0;
                    } else {
                        eVar.getClass();
                        f10 = -1.0f;
                    }
                    if (f10 > 0.0f) {
                        j11 = (long) ((j14 / (1.0f - f10)) + (j16 / f10));
                    } else {
                        j11 = 0;
                    }
                    float f11 = j11;
                    j10 = (((long) fVar5.f56539f) + ((((long) ((f11 * f10) + 0.5f)) + j13) + ((long) P.a(1.0f, f10, f11, 0.5f)))) - ((long) fVar4.f56539f);
                } else {
                    arrayList = arrayList2;
                    i11 = i12;
                    if (zContains) {
                        j10 = Math.max(m.b(fVar5, fVar5.f56539f), ((long) fVar5.f56539f) + j13);
                    } else if (zContains2) {
                        j10 = Math.max(-m.a(fVar4, fVar4.f56539f), ((long) (-fVar4.f56539f)) + j13);
                    } else {
                        j10 = (pVar.j() + ((long) fVar5.f56539f)) - ((long) fVar4.f56539f);
                    }
                }
            } else {
                arrayList = arrayList2;
                j10 = j12;
                i11 = i12;
            }
            jMax = Math.max(jMax, j10);
            i12 = i11 + 1;
            arrayList2 = arrayList;
            j12 = 0;
        }
        return (int) jMax;
    }

    public final void e(p pVar, int i10, ArrayList<m> arrayList) {
        f fVar;
        Iterator it = pVar.f56566h.f56544k.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            fVar = pVar.f56567i;
            if (!zHasNext) {
                break;
            }
            d dVar = (d) it.next();
            if (dVar instanceof f) {
                a((f) dVar, i10, arrayList, null);
            } else if (dVar instanceof p) {
                a(((p) dVar).f56566h, i10, arrayList, null);
            }
        }
        for (d dVar2 : fVar.f56544k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i10, arrayList, null);
            } else if (dVar2 instanceof p) {
                a(((p) dVar2).f56567i, i10, arrayList, null);
            }
        }
        if (i10 == 1) {
            for (d dVar3 : ((n) pVar).f56551k.f56544k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i10, arrayList, null);
                }
            }
        }
    }

    public final void f(p048c2.e eVar, c2.e.b bVar, int i10, c2.e.b bVar2, int i11) {
        b.a aVar = this.f56532g;
        aVar.f56515a = bVar;
        aVar.f56516b = bVar2;
        aVar.f56517c = i10;
        aVar.f56518d = i11;
        this.f56531f.b(eVar, aVar);
        eVar.W(aVar.f56519e);
        eVar.R(aVar.f56520f);
        eVar.f36406F = aVar.f56522h;
        eVar.N(aVar.f56521g);
    }

    public final void g() {
        e eVar;
        a aVar;
        for (p048c2.e eVar2 : this.f56526a.f36557v0) {
            if (!eVar2.f36427a) {
                c2.e.b[] bVarArr = eVar2.f36422V;
                boolean z10 = false;
                c2.e.b bVar = bVarArr[0];
                c2.e.b bVar2 = bVarArr[1];
                int i10 = eVar2.f36462s;
                int i11 = eVar2.f36464t;
                c2.e.b bVar3 = c2.e.b.WRAP_CONTENT;
                boolean z11 = bVar == bVar3 || (bVar == c2.e.b.MATCH_CONSTRAINT && i10 == 1);
                if (bVar2 == bVar3 || (bVar2 == c2.e.b.MATCH_CONSTRAINT && i11 == 1)) {
                    z10 = true;
                }
                g gVar = eVar2.f36433d.f56563e;
                boolean z12 = gVar.f56543j;
                g gVar2 = eVar2.f36435e.f56563e;
                boolean z13 = gVar2.f56543j;
                if (z12 && z13) {
                    c2.e.b bVar4 = c2.e.b.FIXED;
                    eVar = this;
                    eVar.f(eVar2, bVar4, gVar.f56540g, bVar4, gVar2.f56540g);
                    eVar2.f36427a = true;
                } else if (z12 && z10) {
                    eVar = this;
                    eVar.f(eVar2, c2.e.b.FIXED, gVar.f56540g, bVar3, gVar2.f56540g);
                    if (bVar2 == c2.e.b.MATCH_CONSTRAINT) {
                        eVar2.f36435e.f56563e.f56545m = eVar2.p();
                    } else {
                        eVar2.f36435e.f56563e.d(eVar2.p());
                        eVar2.f36427a = true;
                    }
                } else {
                    eVar = this;
                    if (z13 && z11) {
                        eVar.f(eVar2, bVar3, gVar.f56540g, c2.e.b.FIXED, gVar2.f56540g);
                        if (bVar == c2.e.b.MATCH_CONSTRAINT) {
                            eVar2.f36433d.f56563e.f56545m = eVar2.v();
                        } else {
                            eVar2.f36433d.f56563e.d(eVar2.v());
                            eVar2.f36427a = true;
                        }
                    }
                }
                if (eVar2.f36427a && (aVar = eVar2.f36435e.l) != null) {
                    aVar.d(eVar2.f36434d0);
                }
                this = eVar;
            }
        }
    }
}
