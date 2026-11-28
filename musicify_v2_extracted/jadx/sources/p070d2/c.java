package p070d2;

import J3.C1330c;
import java.util.ArrayList;
import java.util.Iterator;
import p048c2.d;
import p048c2.e;
import p048c2.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<p> f56525k;
    public int l;

    public c(e eVar, int i10) {
        e eVar2;
        super(eVar);
        this.f56525k = new ArrayList<>();
        this.f56564f = i10;
        e eVar3 = this.f56560b;
        e eVarR = eVar3.r(i10);
        while (true) {
            e eVar4 = eVarR;
            eVar2 = eVar3;
            eVar3 = eVar4;
            if (eVar3 == null) {
                break;
            } else {
                eVarR = eVar3.r(this.f56564f);
            }
        }
        this.f56560b = eVar2;
        int i11 = this.f56564f;
        p pVar = i11 == 0 ? eVar2.f36433d : i11 == 1 ? eVar2.f36435e : null;
        ArrayList<p> arrayList = this.f56525k;
        arrayList.add(pVar);
        e eVarQ = eVar2.q(this.f56564f);
        while (eVarQ != null) {
            int i12 = this.f56564f;
            arrayList.add(i12 == 0 ? eVarQ.f36433d : i12 == 1 ? eVarQ.f36435e : null);
            eVarQ = eVarQ.q(this.f56564f);
        }
        for (p pVar2 : arrayList) {
            int i13 = this.f56564f;
            if (i13 == 0) {
                pVar2.f56560b.f36429b = this;
            } else if (i13 == 1) {
                pVar2.f56560b.f36431c = this;
            }
        }
        if (this.f56564f == 0 && ((f) this.f56560b.f36423W).f36473A0 && arrayList.size() > 1) {
            this.f56560b = ((p) C1330c.b(1, arrayList)).f56560b;
        }
        this.l = this.f56564f == 0 ? this.f56560b.f36451m0 : this.f56560b.f36453n0;
    }

    /* JADX WARN: Code duplicated, block: B:294:0x00ea A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00de  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x0153  */
    @Override // p070d2.p, p070d2.d
    public final void a(d dVar) {
        int i10;
        int i11;
        boolean z10;
        float f10;
        float f11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f12;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        float f13;
        f fVar = this.f56566h;
        if (fVar.f56543j) {
            f fVar2 = this.f56567i;
            if (fVar2.f56543j) {
                e eVar = this.f56560b.f36423W;
                boolean z11 = eVar instanceof f ? ((f) eVar).f36473A0 : false;
                int i21 = fVar2.f56540g - fVar.f56540g;
                ArrayList<p> arrayList = this.f56525k;
                int size = arrayList.size();
                int i22 = 0;
                while (true) {
                    i10 = -1;
                    i11 = 8;
                    if (i22 >= size) {
                        i22 = -1;
                        break;
                    } else if (arrayList.get(i22).f56560b.f36446j0 != 8) {
                        break;
                    } else {
                        i22++;
                    }
                }
                int i23 = size - 1;
                for (int i24 = i23; i24 >= 0; i24--) {
                    if (arrayList.get(i24).f56560b.f36446j0 != 8) {
                        i10 = i24;
                        break;
                    }
                }
                int i25 = 0;
                while (true) {
                    if (i25 >= 2) {
                        z10 = z11;
                        f10 = 0.0f;
                        f11 = 0.0f;
                        i12 = 0;
                        i13 = 0;
                        i14 = 0;
                        break;
                    }
                    f10 = 0.0f;
                    i13 = 0;
                    int i26 = 0;
                    int i27 = 0;
                    int i28 = 0;
                    f11 = 0.0f;
                    while (i26 < size) {
                        p pVar = arrayList.get(i26);
                        e eVar2 = pVar.f56560b;
                        boolean z12 = z11;
                        if (eVar2.f36446j0 != i11) {
                            i28++;
                            if (i26 > 0 && i26 >= i22) {
                                i13 += pVar.f56566h.f56539f;
                            }
                            g gVar = pVar.f56563e;
                            int i29 = gVar.f56540g;
                            int i30 = i13;
                            boolean z13 = pVar.f56562d != e.b.MATCH_CONSTRAINT;
                            if (z13) {
                                int i31 = this.f56564f;
                                if (i31 == 0 && !eVar2.f36433d.f56563e.f56543j) {
                                    return;
                                }
                                if (i31 == 1 && !eVar2.f36435e.f56563e.f56543j) {
                                    return;
                                }
                            } else {
                                if (pVar.f56559a == 1 && i25 == 0) {
                                    i20 = gVar.f56545m;
                                    i27++;
                                } else {
                                    if (gVar.f56543j) {
                                        i20 = i29;
                                    }
                                    if (z13) {
                                        i13 = i30 + i20;
                                    } else {
                                        i27++;
                                        f13 = eVar2.f36455o0[this.f56564f];
                                        if (f13 >= 0.0f) {
                                            f11 += f13;
                                        }
                                        i13 = i30;
                                    }
                                    if (i26 >= i23 && i26 < i10) {
                                        i13 += -pVar.f56567i.f56539f;
                                    }
                                }
                                z13 = true;
                                if (z13) {
                                    i27++;
                                    f13 = eVar2.f36455o0[this.f56564f];
                                    if (f13 >= 0.0f) {
                                        f11 += f13;
                                    }
                                    i13 = i30;
                                } else {
                                    i13 = i30 + i20;
                                }
                                if (i26 >= i23) {
                                }
                            }
                            i20 = i29;
                            if (z13) {
                                i27++;
                                f13 = eVar2.f36455o0[this.f56564f];
                                if (f13 >= 0.0f) {
                                    f11 += f13;
                                }
                                i13 = i30;
                            } else {
                                i13 = i30 + i20;
                            }
                            if (i26 >= i23) {
                            }
                        }
                        i26++;
                        z11 = z12;
                        i11 = 8;
                    }
                    z10 = z11;
                    if (i13 < i21 || i27 == 0) {
                        i12 = i27;
                        i14 = i28;
                        break;
                    } else {
                        i25++;
                        z11 = z10;
                        i11 = 8;
                    }
                }
                int i32 = fVar.f56540g;
                if (z10) {
                    i32 = fVar2.f56540g;
                }
                float f14 = 0.5f;
                if (i13 > i21) {
                    i32 = z10 ? i32 + ((int) (((i13 - i21) / 2.0f) + 0.5f)) : i32 - ((int) (((i13 - i21) / 2.0f) + 0.5f));
                }
                if (i12 > 0) {
                    float f15 = i21 - i13;
                    int i33 = (int) ((f15 / i12) + 0.5f);
                    int i34 = 0;
                    int i35 = 0;
                    while (i34 < size) {
                        float f16 = f14;
                        p pVar2 = arrayList.get(i34);
                        int i36 = i32;
                        e eVar3 = pVar2.f56560b;
                        int i37 = i12;
                        int i38 = i13;
                        if (eVar3.f36446j0 != 8 && pVar2.f56562d == e.b.MATCH_CONSTRAINT) {
                            g gVar2 = pVar2.f56563e;
                            if (!gVar2.f56543j) {
                                int i39 = f11 > f10 ? (int) (((eVar3.f36455o0[this.f56564f] * f15) / f11) + f16) : i33;
                                if (this.f56564f == 0) {
                                    i18 = eVar3.w;
                                    i19 = eVar3.f36468v;
                                } else {
                                    i18 = eVar3.f36471z;
                                    i19 = eVar3.f36470y;
                                }
                                int iMax = Math.max(i19, pVar2.f56559a == 1 ? Math.min(i39, gVar2.f56545m) : i39);
                                if (i18 > 0) {
                                    iMax = Math.min(i18, iMax);
                                }
                                if (iMax != i39) {
                                    i35++;
                                    i39 = iMax;
                                }
                                gVar2.d(i39);
                            }
                        }
                        i34++;
                        i32 = i36;
                        f14 = f16;
                        i12 = i37;
                        i13 = i38;
                        f15 = f15;
                        i33 = i33;
                    }
                    i15 = i32;
                    f12 = f14;
                    int i40 = i12;
                    int i41 = i13;
                    if (i35 > 0) {
                        i12 = i40 - i35;
                        i13 = 0;
                        for (int i42 = 0; i42 < size; i42++) {
                            p pVar3 = arrayList.get(i42);
                            if (pVar3.f56560b.f36446j0 != 8) {
                                if (i42 > 0 && i42 >= i22) {
                                    i13 += pVar3.f56566h.f56539f;
                                }
                                i13 += pVar3.f56563e.f56540g;
                                if (i42 < i23 && i42 < i10) {
                                    i13 += -pVar3.f56567i.f56539f;
                                }
                            }
                        }
                    } else {
                        i12 = i40;
                        i13 = i41;
                    }
                    i17 = 2;
                    if (this.l == 2 && i35 == 0) {
                        i16 = 0;
                        this.l = 0;
                    } else {
                        i16 = 0;
                    }
                } else {
                    i15 = i32;
                    f12 = 0.5f;
                    i16 = 0;
                    i17 = 2;
                }
                if (i13 > i21) {
                    this.l = i17;
                }
                if (i14 > 0 && i12 == 0 && i22 == i10) {
                    this.l = i17;
                }
                int i43 = this.l;
                if (i43 == 1) {
                    int i44 = i14 > 1 ? (i21 - i13) / (i14 - 1) : i14 == 1 ? (i21 - i13) / 2 : i16;
                    if (i12 > 0) {
                        i44 = i16;
                    }
                    int i45 = i15;
                    for (int i46 = i16; i46 < size; i46++) {
                        p pVar4 = arrayList.get(z10 ? size - (i46 + 1) : i46);
                        int i47 = pVar4.f56560b.f36446j0;
                        f fVar3 = pVar4.f56567i;
                        f fVar4 = pVar4.f56566h;
                        if (i47 == 8) {
                            fVar4.d(i45);
                            fVar3.d(i45);
                        } else {
                            if (i46 > 0) {
                                i45 = z10 ? i45 - i44 : i45 + i44;
                            }
                            if (i46 > 0 && i46 >= i22) {
                                i45 = z10 ? i45 - fVar4.f56539f : i45 + fVar4.f56539f;
                            }
                            if (z10) {
                                fVar3.d(i45);
                            } else {
                                fVar4.d(i45);
                            }
                            g gVar3 = pVar4.f56563e;
                            int i48 = gVar3.f56540g;
                            if (pVar4.f56562d == e.b.MATCH_CONSTRAINT && pVar4.f56559a == 1) {
                                i48 = gVar3.f56545m;
                            }
                            i45 = z10 ? i45 - i48 : i45 + i48;
                            if (z10) {
                                fVar4.d(i45);
                            } else {
                                fVar3.d(i45);
                            }
                            pVar4.f56565g = true;
                            if (i46 < i23 && i46 < i10) {
                                i45 = z10 ? i45 - (-fVar3.f56539f) : i45 + (-fVar3.f56539f);
                            }
                        }
                    }
                    return;
                }
                if (i43 == 0) {
                    int i49 = (i21 - i13) / (i14 + 1);
                    if (i12 > 0) {
                        i49 = i16;
                    }
                    int i50 = i15;
                    for (int i51 = i16; i51 < size; i51++) {
                        p pVar5 = arrayList.get(z10 ? size - (i51 + 1) : i51);
                        int i52 = pVar5.f56560b.f36446j0;
                        f fVar5 = pVar5.f56567i;
                        f fVar6 = pVar5.f56566h;
                        if (i52 == 8) {
                            fVar6.d(i50);
                            fVar5.d(i50);
                        } else {
                            int i53 = z10 ? i50 - i49 : i50 + i49;
                            if (i51 > 0 && i51 >= i22) {
                                i53 = z10 ? i53 - fVar6.f56539f : i53 + fVar6.f56539f;
                            }
                            if (z10) {
                                fVar5.d(i53);
                            } else {
                                fVar6.d(i53);
                            }
                            g gVar4 = pVar5.f56563e;
                            int iMin = gVar4.f56540g;
                            if (pVar5.f56562d == e.b.MATCH_CONSTRAINT && pVar5.f56559a == 1) {
                                iMin = Math.min(iMin, gVar4.f56545m);
                            }
                            i50 = z10 ? i53 - iMin : i53 + iMin;
                            if (z10) {
                                fVar6.d(i50);
                            } else {
                                fVar5.d(i50);
                            }
                            if (i51 < i23 && i51 < i10) {
                                i50 = z10 ? i50 - (-fVar5.f56539f) : i50 + (-fVar5.f56539f);
                            }
                        }
                    }
                    return;
                }
                if (i43 == 2) {
                    float f17 = this.f56564f == 0 ? this.f56560b.f36440g0 : this.f56560b.f36442h0;
                    if (z10) {
                        f17 = 1.0f - f17;
                    }
                    int i54 = (int) (((i21 - i13) * f17) + f12);
                    if (i54 < 0 || i12 > 0) {
                        i54 = i16;
                    }
                    int i55 = z10 ? i15 - i54 : i15 + i54;
                    for (int i56 = i16; i56 < size; i56++) {
                        p pVar6 = arrayList.get(z10 ? size - (i56 + 1) : i56);
                        int i57 = pVar6.f56560b.f36446j0;
                        f fVar7 = pVar6.f56567i;
                        f fVar8 = pVar6.f56566h;
                        if (i57 == 8) {
                            fVar8.d(i55);
                            fVar7.d(i55);
                        } else {
                            if (i56 > 0 && i56 >= i22) {
                                i55 = z10 ? i55 - fVar8.f56539f : i55 + fVar8.f56539f;
                            }
                            if (z10) {
                                fVar7.d(i55);
                            } else {
                                fVar8.d(i55);
                            }
                            g gVar5 = pVar6.f56563e;
                            int i58 = gVar5.f56540g;
                            if (pVar6.f56562d == e.b.MATCH_CONSTRAINT && pVar6.f56559a == 1) {
                                i58 = gVar5.f56545m;
                            }
                            i55 = z10 ? i55 - i58 : i55 + i58;
                            if (z10) {
                                fVar8.d(i55);
                            } else {
                                fVar7.d(i55);
                            }
                            if (i56 < i23 && i56 < i10) {
                                i55 = z10 ? i55 - (-fVar7.f56539f) : i55 + (-fVar7.f56539f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // p070d2.p
    public final void d() {
        ArrayList<p> arrayList = this.f56525k;
        Iterator<p> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        e eVar = arrayList.get(0).f56560b;
        e eVar2 = arrayList.get(size - 1).f56560b;
        int i10 = this.f56564f;
        f fVar = this.f56567i;
        f fVar2 = this.f56566h;
        if (i10 == 0) {
            d dVar = eVar.f36411K;
            d dVar2 = eVar2.f36413M;
            f fVarI = p.i(dVar, 0);
            int iE = dVar.e();
            e eVarM = m();
            if (eVarM != null) {
                iE = eVarM.f36411K.e();
            }
            if (fVarI != null) {
                p.b(fVar2, fVarI, iE);
            }
            f fVarI2 = p.i(dVar2, 0);
            int iE2 = dVar2.e();
            e eVarN = n();
            if (eVarN != null) {
                iE2 = eVarN.f36413M.e();
            }
            if (fVarI2 != null) {
                p.b(fVar, fVarI2, -iE2);
            }
        } else {
            d dVar3 = eVar.f36412L;
            d dVar4 = eVar2.f36414N;
            f fVarI3 = p.i(dVar3, 1);
            int iE3 = dVar3.e();
            e eVarM2 = m();
            if (eVarM2 != null) {
                iE3 = eVarM2.f36412L.e();
            }
            if (fVarI3 != null) {
                p.b(fVar2, fVarI3, iE3);
            }
            f fVarI4 = p.i(dVar4, 1);
            int iE4 = dVar4.e();
            e eVarN2 = n();
            if (eVarN2 != null) {
                iE4 = eVarN2.f36414N.e();
            }
            if (fVarI4 != null) {
                p.b(fVar, fVarI4, -iE4);
            }
        }
        fVar2.f56534a = this;
        fVar.f56534a = this;
    }

    @Override // p070d2.p
    public final void e() {
        int i10 = 0;
        while (true) {
            ArrayList<p> arrayList = this.f56525k;
            if (i10 >= arrayList.size()) {
                return;
            }
            arrayList.get(i10).e();
            i10++;
        }
    }

    @Override // p070d2.p
    public final void f() {
        this.f56561c = null;
        Iterator<p> it = this.f56525k.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // p070d2.p
    public final long j() {
        ArrayList<p> arrayList = this.f56525k;
        int size = arrayList.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            p pVar = arrayList.get(i10);
            j10 = ((long) pVar.f56567i.f56539f) + pVar.j() + j10 + ((long) pVar.f56566h.f56539f);
        }
        return j10;
    }

    @Override // p070d2.p
    public final boolean k() {
        ArrayList<p> arrayList = this.f56525k;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!arrayList.get(i10).k()) {
                return false;
            }
        }
        return true;
    }

    public final e m() {
        int i10 = 0;
        while (true) {
            ArrayList<p> arrayList = this.f56525k;
            if (i10 >= arrayList.size()) {
                return null;
            }
            e eVar = arrayList.get(i10).f56560b;
            if (eVar.f36446j0 != 8) {
                return eVar;
            }
            i10++;
        }
    }

    public final e n() {
        ArrayList<p> arrayList = this.f56525k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            e eVar = arrayList.get(size).f56560b;
            if (eVar.f36446j0 != 8) {
                return eVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ChainRun ");
        sb2.append(this.f56564f == 0 ? "horizontal : " : "vertical : ");
        for (p pVar : this.f56525k) {
            sb2.append("<");
            sb2.append(pVar);
            sb2.append("> ");
        }
        return sb2.toString();
    }
}
