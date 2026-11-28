package p070d2;

import java.util.ArrayList;
import p048c2.d;
import p048c2.e;
import p048c2.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f56547k = new int[2];

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56548a;

        static {
            int[] iArr = new int[p.b.values().length];
            f56548a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56548a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56548a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static void m(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f10) + 0.5f);
                iArr[1] = i16;
                return;
            } else {
                if (i14 != 1) {
                    return;
                }
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f10) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0262  */
    /* JADX WARN: Code duplicated, block: B:117:0x0271  */
    @Override // p070d2.p, p070d2.d
    public final void a(d dVar) {
        int iG;
        int i10;
        int iG2;
        float f10;
        float f11;
        float f12;
        int i11;
        if (a.f56548a[this.f56568j.ordinal()] == 3) {
            e eVar = this.f56560b;
            l(eVar.f36411K, eVar.f36413M, 0);
            return;
        }
        g gVar = this.f56563e;
        boolean z10 = gVar.f56543j;
        f fVar = this.f56566h;
        f fVar2 = this.f56567i;
        if (!z10 && this.f56562d == e.b.MATCH_CONSTRAINT) {
            e eVar2 = this.f56560b;
            int i12 = eVar2.f36462s;
            if (i12 == 2) {
                e eVar3 = eVar2.f36423W;
                if (eVar3 != null) {
                    g gVar2 = eVar3.f36433d.f56563e;
                    if (gVar2.f56543j) {
                        gVar.d((int) ((gVar2.f56540g * eVar2.f36469x) + 0.5f));
                    }
                }
            } else if (i12 == 3) {
                int i13 = eVar2.f36464t;
                if (i13 == 0 || i13 == 3) {
                    n nVar = eVar2.f36435e;
                    f fVar3 = nVar.f56566h;
                    f fVar4 = nVar.f56567i;
                    boolean z11 = eVar2.f36411K.f36397f != null;
                    boolean z12 = eVar2.f36412L.f36397f != null;
                    boolean z13 = eVar2.f36413M.f36397f != null;
                    boolean z14 = eVar2.f36414N.f36397f != null;
                    int i14 = eVar2.f36428a0;
                    if (z11 && z12 && z13 && z14) {
                        float f13 = eVar2.f36426Z;
                        boolean z15 = fVar3.f56543j;
                        int[] iArr = f56547k;
                        if (z15 && fVar4.f56543j) {
                            if (fVar.f56536c && fVar2.f56536c) {
                                m(iArr, ((f) fVar.l.get(0)).f56540g + fVar.f56539f, ((f) fVar2.l.get(0)).f56540g - fVar2.f56539f, fVar3.f56540g + fVar3.f56539f, fVar4.f56540g - fVar4.f56539f, f13, i14);
                                gVar.d(iArr[0]);
                                this.f56560b.f36435e.f56563e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        boolean z16 = fVar.f56543j;
                        ArrayList arrayList = fVar3.l;
                        if (z16 && fVar2.f56543j) {
                            if (!fVar3.f56536c || !fVar4.f56536c) {
                                return;
                            }
                            m(iArr, fVar.f56540g + fVar.f56539f, fVar2.f56540g - fVar2.f56539f, ((f) arrayList.get(0)).f56540g + fVar3.f56539f, ((f) fVar4.l.get(0)).f56540g - fVar4.f56539f, f13, i14);
                            gVar.d(iArr[0]);
                            this.f56560b.f36435e.f56563e.d(iArr[1]);
                        }
                        if (!fVar.f56536c || !fVar2.f56536c || !fVar3.f56536c || !fVar4.f56536c) {
                            return;
                        }
                        m(iArr, ((f) fVar.l.get(0)).f56540g + fVar.f56539f, ((f) fVar2.l.get(0)).f56540g - fVar2.f56539f, ((f) arrayList.get(0)).f56540g + fVar3.f56539f, ((f) fVar4.l.get(0)).f56540g - fVar4.f56539f, f13, i14);
                        gVar.d(iArr[0]);
                        this.f56560b.f36435e.f56563e.d(iArr[1]);
                    } else if (z11 && z13) {
                        if (!fVar.f56536c || !fVar2.f56536c) {
                            return;
                        }
                        float f14 = eVar2.f36426Z;
                        int i15 = ((f) fVar.l.get(0)).f56540g + fVar.f56539f;
                        int i16 = ((f) fVar2.l.get(0)).f56540g - fVar2.f56539f;
                        if (i14 == -1 || i14 == 0) {
                            int iG3 = g(i16 - i15, 0);
                            int i17 = (int) ((iG3 * f14) + 0.5f);
                            int iG4 = g(i17, 1);
                            if (i17 != iG4) {
                                iG3 = (int) ((iG4 / f14) + 0.5f);
                            }
                            gVar.d(iG3);
                            this.f56560b.f36435e.f56563e.d(iG4);
                        } else if (i14 == 1) {
                            int iG5 = g(i16 - i15, 0);
                            int i18 = (int) ((iG5 / f14) + 0.5f);
                            int iG6 = g(i18, 1);
                            if (i18 != iG6) {
                                iG5 = (int) ((iG6 * f14) + 0.5f);
                            }
                            gVar.d(iG5);
                            this.f56560b.f36435e.f56563e.d(iG6);
                        }
                    } else if (z12 && z14) {
                        if (!fVar3.f56536c || !fVar4.f56536c) {
                            return;
                        }
                        float f15 = eVar2.f36426Z;
                        int i19 = ((f) fVar3.l.get(0)).f56540g + fVar3.f56539f;
                        int i20 = ((f) fVar4.l.get(0)).f56540g - fVar4.f56539f;
                        if (i14 == -1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / f15) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * f15) + 0.5f);
                            }
                            gVar.d(iG2);
                            this.f56560b.f36435e.f56563e.d(iG);
                        } else if (i14 == 0) {
                            int iG7 = g(i20 - i19, 1);
                            int i21 = (int) ((iG7 * f15) + 0.5f);
                            int iG8 = g(i21, 0);
                            if (i21 != iG8) {
                                iG7 = (int) ((iG8 / f15) + 0.5f);
                            }
                            gVar.d(iG8);
                            this.f56560b.f36435e.f56563e.d(iG7);
                        } else if (i14 == 1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / f15) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * f15) + 0.5f);
                            }
                            gVar.d(iG2);
                            this.f56560b.f36435e.f56563e.d(iG);
                        }
                    }
                } else {
                    int i22 = eVar2.f36428a0;
                    if (i22 != -1) {
                        if (i22 == 0) {
                            f12 = eVar2.f36435e.f56563e.f56540g / eVar2.f36426Z;
                            i11 = (int) (f12 + 0.5f);
                        } else if (i22 != 1) {
                            i11 = 0;
                        } else {
                            f10 = eVar2.f36435e.f56563e.f56540g;
                            f11 = eVar2.f36426Z;
                        }
                        gVar.d(i11);
                    } else {
                        f10 = eVar2.f36435e.f56563e.f56540g;
                        f11 = eVar2.f36426Z;
                    }
                    f12 = f10 * f11;
                    i11 = (int) (f12 + 0.5f);
                    gVar.d(i11);
                }
            }
        }
        if (fVar.f56536c && fVar2.f56536c) {
            if (fVar.f56543j && fVar2.f56543j && gVar.f56543j) {
                return;
            }
            if (!gVar.f56543j && this.f56562d == e.b.MATCH_CONSTRAINT) {
                e eVar4 = this.f56560b;
                if (eVar4.f36462s == 0 && !eVar4.C()) {
                    f fVar5 = (f) fVar.l.get(0);
                    f fVar6 = (f) fVar2.l.get(0);
                    int i23 = fVar5.f56540g + fVar.f56539f;
                    int i24 = fVar6.f56540g + fVar2.f56539f;
                    fVar.d(i23);
                    fVar2.d(i24);
                    gVar.d(i24 - i23);
                    return;
                }
            }
            if (!gVar.f56543j && this.f56562d == e.b.MATCH_CONSTRAINT && this.f56559a == 1 && fVar.l.size() > 0 && fVar2.l.size() > 0) {
                int iMin = Math.min((((f) fVar2.l.get(0)).f56540g + fVar2.f56539f) - (((f) fVar.l.get(0)).f56540g + fVar.f56539f), gVar.f56545m);
                e eVar5 = this.f56560b;
                int i25 = eVar5.w;
                int iMax = Math.max(eVar5.f36468v, iMin);
                if (i25 > 0) {
                    iMax = Math.min(i25, iMax);
                }
                gVar.d(iMax);
            }
            if (gVar.f56543j) {
                f fVar7 = (f) fVar.l.get(0);
                f fVar8 = (f) fVar2.l.get(0);
                int i26 = fVar7.f56540g;
                int i27 = fVar.f56539f + i26;
                int i28 = fVar8.f56540g;
                int i29 = fVar2.f56539f + i28;
                float f16 = this.f56560b.f36440g0;
                if (fVar7 == fVar8) {
                    f16 = 0.5f;
                } else {
                    i26 = i27;
                    i28 = i29;
                }
                fVar.d((int) ((((i28 - i26) - gVar.f56540g) * f16) + i26 + 0.5f));
                fVar2.d(fVar.f56540g + gVar.f56540g);
            }
        }
    }

    @Override // p070d2.p
    public final void d() {
        e eVar;
        e eVar2;
        e.b bVar;
        e eVar3;
        e eVar4;
        e.b bVar2;
        e eVar5 = this.f56560b;
        boolean z10 = eVar5.f36427a;
        g gVar = this.f56563e;
        if (z10) {
            gVar.d(eVar5.v());
        }
        boolean z11 = gVar.f56543j;
        f fVar = this.f56567i;
        f fVar2 = this.f56566h;
        if (z11) {
            e.b bVar3 = this.f56562d;
            e.b bVar4 = e.b.MATCH_PARENT;
            if (bVar3 == bVar4 && (eVar2 = (eVar = this.f56560b).f36423W) != null && ((bVar = eVar2.f36422V[0]) == e.b.FIXED || bVar == bVar4)) {
                p.b(fVar2, eVar2.f36433d.f56566h, eVar.f36411K.e());
                p.b(fVar, eVar2.f36433d.f56567i, -this.f56560b.f36413M.e());
                return;
            }
        } else {
            e eVar6 = this.f56560b;
            e.b bVar5 = eVar6.f36422V[0];
            this.f56562d = bVar5;
            if (bVar5 != e.b.MATCH_CONSTRAINT) {
                e.b bVar6 = e.b.MATCH_PARENT;
                if (bVar5 == bVar6 && (eVar4 = eVar6.f36423W) != null && ((bVar2 = eVar4.f36422V[0]) == e.b.FIXED || bVar2 == bVar6)) {
                    int iV = (eVar4.v() - this.f56560b.f36411K.e()) - this.f56560b.f36413M.e();
                    p.b(fVar2, eVar4.f36433d.f56566h, this.f56560b.f36411K.e());
                    p.b(fVar, eVar4.f36433d.f56567i, -this.f56560b.f36413M.e());
                    gVar.d(iV);
                    return;
                }
                if (bVar5 == e.b.FIXED) {
                    gVar.d(eVar6.v());
                }
            }
        }
        if (gVar.f56543j) {
            e eVar7 = this.f56560b;
            if (eVar7.f36427a) {
                d[] dVarArr = eVar7.f36419S;
                d dVar = dVarArr[0];
                d dVar2 = dVar.f36397f;
                if (dVar2 != null && dVarArr[1].f36397f != null) {
                    if (eVar7.C()) {
                        fVar2.f56539f = this.f56560b.f36419S[0].e();
                        fVar.f56539f = -this.f56560b.f36419S[1].e();
                        return;
                    }
                    f fVarH = p.h(this.f56560b.f36419S[0]);
                    if (fVarH != null) {
                        p.b(fVar2, fVarH, this.f56560b.f36419S[0].e());
                    }
                    f fVarH2 = p.h(this.f56560b.f36419S[1]);
                    if (fVarH2 != null) {
                        p.b(fVar, fVarH2, -this.f56560b.f36419S[1].e());
                    }
                    fVar2.f56535b = true;
                    fVar.f56535b = true;
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = p.h(dVar);
                    if (fVarH3 != null) {
                        p.b(fVar2, fVarH3, this.f56560b.f36419S[0].e());
                        p.b(fVar, fVar2, gVar.f56540g);
                        return;
                    }
                    return;
                }
                d dVar3 = dVarArr[1];
                if (dVar3.f36397f != null) {
                    f fVarH4 = p.h(dVar3);
                    if (fVarH4 != null) {
                        p.b(fVar, fVarH4, -this.f56560b.f36419S[1].e());
                        p.b(fVar2, fVar, -gVar.f56540g);
                        return;
                    }
                    return;
                }
                if ((eVar7 instanceof i) || eVar7.f36423W == null || eVar7.n(d.a.CENTER).f36397f != null) {
                    return;
                }
                e eVar8 = this.f56560b;
                p.b(fVar2, eVar8.f36423W.f36433d.f56566h, eVar8.w());
                p.b(fVar, fVar2, gVar.f56540g);
                return;
            }
        }
        if (this.f56562d == e.b.MATCH_CONSTRAINT) {
            e eVar9 = this.f56560b;
            int i10 = eVar9.f36462s;
            if (i10 == 2) {
                e eVar10 = eVar9.f36423W;
                if (eVar10 != null) {
                    g gVar2 = eVar10.f36435e.f56563e;
                    gVar.l.add(gVar2);
                    gVar2.f56544k.add(gVar);
                    gVar.f56535b = true;
                    gVar.f56544k.add(fVar2);
                    gVar.f56544k.add(fVar);
                }
            } else if (i10 == 3) {
                if (eVar9.f36464t == 3) {
                    fVar2.f56534a = this;
                    fVar.f56534a = this;
                    n nVar = eVar9.f36435e;
                    nVar.f56566h.f56534a = this;
                    nVar.f56567i.f56534a = this;
                    gVar.f56534a = this;
                    if (eVar9.D()) {
                        gVar.l.add(this.f56560b.f36435e.f56563e);
                        this.f56560b.f36435e.f56563e.f56544k.add(gVar);
                        n nVar2 = this.f56560b.f36435e;
                        nVar2.f56563e.f56534a = this;
                        gVar.l.add(nVar2.f56566h);
                        gVar.l.add(this.f56560b.f36435e.f56567i);
                        this.f56560b.f36435e.f56566h.f56544k.add(gVar);
                        this.f56560b.f36435e.f56567i.f56544k.add(gVar);
                    } else if (this.f56560b.C()) {
                        this.f56560b.f36435e.f56563e.l.add(gVar);
                        gVar.f56544k.add(this.f56560b.f36435e.f56563e);
                    } else {
                        this.f56560b.f36435e.f56563e.l.add(gVar);
                    }
                } else {
                    g gVar3 = eVar9.f36435e.f56563e;
                    gVar.l.add(gVar3);
                    gVar3.f56544k.add(gVar);
                    this.f56560b.f36435e.f56566h.f56544k.add(gVar);
                    this.f56560b.f36435e.f56567i.f56544k.add(gVar);
                    gVar.f56535b = true;
                    gVar.f56544k.add(fVar2);
                    gVar.f56544k.add(fVar);
                    fVar2.l.add(gVar);
                    fVar.l.add(gVar);
                }
            }
        }
        e eVar11 = this.f56560b;
        d[] dVarArr2 = eVar11.f36419S;
        d dVar4 = dVarArr2[0];
        d dVar5 = dVar4.f36397f;
        if (dVar5 != null && dVarArr2[1].f36397f != null) {
            if (eVar11.C()) {
                fVar2.f56539f = this.f56560b.f36419S[0].e();
                fVar.f56539f = -this.f56560b.f36419S[1].e();
                return;
            }
            f fVarH5 = p.h(this.f56560b.f36419S[0]);
            f fVarH6 = p.h(this.f56560b.f36419S[1]);
            if (fVarH5 != null) {
                fVarH5.b(this);
            }
            if (fVarH6 != null) {
                fVarH6.b(this);
            }
            this.f56568j = p.b.CENTER;
            return;
        }
        if (dVar5 != null) {
            f fVarH7 = p.h(dVar4);
            if (fVarH7 != null) {
                p.b(fVar2, fVarH7, this.f56560b.f36419S[0].e());
                c(fVar, fVar2, 1, gVar);
                return;
            }
            return;
        }
        d dVar6 = dVarArr2[1];
        if (dVar6.f36397f != null) {
            f fVarH8 = p.h(dVar6);
            if (fVarH8 != null) {
                p.b(fVar, fVarH8, -this.f56560b.f36419S[1].e());
                c(fVar2, fVar, -1, gVar);
                return;
            }
            return;
        }
        if ((eVar11 instanceof i) || (eVar3 = eVar11.f36423W) == null) {
            return;
        }
        p.b(fVar2, eVar3.f36433d.f56566h, eVar11.w());
        c(fVar, fVar2, 1, gVar);
    }

    @Override // p070d2.p
    public final void e() {
        f fVar = this.f56566h;
        if (fVar.f56543j) {
            this.f56560b.f36430b0 = fVar.f56540g;
        }
    }

    @Override // p070d2.p
    public final void f() {
        this.f56561c = null;
        this.f56566h.c();
        this.f56567i.c();
        this.f56563e.c();
        this.f56565g = false;
    }

    @Override // p070d2.p
    public final boolean k() {
        return this.f56562d != e.b.MATCH_CONSTRAINT || this.f56560b.f36462s == 0;
    }

    public final void n() {
        this.f56565g = false;
        f fVar = this.f56566h;
        fVar.c();
        fVar.f56543j = false;
        f fVar2 = this.f56567i;
        fVar2.c();
        fVar2.f56543j = false;
        this.f56563e.f56543j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f56560b.f36449l0;
    }
}
