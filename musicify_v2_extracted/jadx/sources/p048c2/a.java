package p048c2;

import A.c;
import G3.f;
import J3.B;
import V1.b;
import V1.d;
import V1.g;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends j {

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f36373x0 = 0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f36374y0 = true;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f36375z0 = 0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public boolean f36372A0 = false;

    @Override // p048c2.e
    public final boolean F() {
        return this.f36372A0;
    }

    @Override // p048c2.e
    public final boolean G() {
        return this.f36372A0;
    }

    public final boolean a0() {
        int i10;
        int i11;
        int i12;
        boolean z10 = true;
        int i13 = 0;
        while (true) {
            i10 = this.f36544w0;
            if (i13 >= i10) {
                break;
            }
            e eVar = this.f36543v0[i13];
            if ((this.f36374y0 || eVar.g()) && ((((i11 = this.f36373x0) == 0 || i11 == 1) && !eVar.F()) || (((i12 = this.f36373x0) == 2 || i12 == 3) && !eVar.G()))) {
                z10 = false;
            }
            i13++;
        }
        if (!z10 || i10 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z11 = false;
        for (int i14 = 0; i14 < this.f36544w0; i14++) {
            e eVar2 = this.f36543v0[i14];
            if (this.f36374y0 || eVar2.g()) {
                if (!z11) {
                    int i15 = this.f36373x0;
                    if (i15 == 0) {
                        iMax = eVar2.n(d.a.LEFT).d();
                    } else if (i15 == 1) {
                        iMax = eVar2.n(d.a.RIGHT).d();
                    } else if (i15 == 2) {
                        iMax = eVar2.n(d.a.TOP).d();
                    } else if (i15 == 3) {
                        iMax = eVar2.n(d.a.BOTTOM).d();
                    }
                    z11 = true;
                }
                int i16 = this.f36373x0;
                if (i16 == 0) {
                    iMax = Math.min(iMax, eVar2.n(d.a.LEFT).d());
                } else if (i16 == 1) {
                    iMax = Math.max(iMax, eVar2.n(d.a.RIGHT).d());
                } else if (i16 == 2) {
                    iMax = Math.min(iMax, eVar2.n(d.a.TOP).d());
                } else if (i16 == 3) {
                    iMax = Math.max(iMax, eVar2.n(d.a.BOTTOM).d());
                }
            }
        }
        int i17 = iMax + this.f36375z0;
        int i18 = this.f36373x0;
        if (i18 == 0 || i18 == 1) {
            P(i17, i17);
        } else {
            Q(i17, i17);
        }
        this.f36372A0 = true;
        return true;
    }

    public final int b0() {
        int i10 = this.f36373x0;
        if (i10 == 0 || i10 == 1) {
            return 0;
        }
        return (i10 == 2 || i10 == 3) ? 1 : -1;
    }

    @Override // p048c2.e
    public final void f(d dVar, boolean z10) {
        boolean z11;
        int i10;
        int i11;
        d[] dVarArr = this.f36419S;
        d dVar2 = this.f36411K;
        dVarArr[0] = dVar2;
        d dVar3 = this.f36412L;
        int i12 = 2;
        dVarArr[2] = dVar3;
        d dVar4 = this.f36413M;
        dVarArr[1] = dVar4;
        d dVar5 = this.f36414N;
        dVarArr[3] = dVar5;
        for (d dVar6 : dVarArr) {
            dVar6.f36400i = dVar.k(dVar6);
        }
        int i13 = this.f36373x0;
        if (i13 < 0 || i13 >= 4) {
            return;
        }
        d dVar7 = dVarArr[i13];
        if (!this.f36372A0) {
            a0();
        }
        if (this.f36372A0) {
            this.f36372A0 = false;
            int i14 = this.f36373x0;
            if (i14 == 0 || i14 == 1) {
                dVar.d(dVar2.f36400i, this.f36430b0);
                dVar.d(dVar4.f36400i, this.f36430b0);
                return;
            } else {
                if (i14 == 2 || i14 == 3) {
                    dVar.d(dVar3.f36400i, this.f36432c0);
                    dVar.d(dVar5.f36400i, this.f36432c0);
                    return;
                }
                return;
            }
        }
        int i15 = 0;
        while (true) {
            if (i15 >= this.f36544w0) {
                z11 = false;
                break;
            }
            e eVar = this.f36543v0[i15];
            if ((this.f36374y0 || eVar.g()) && ((((i11 = this.f36373x0) == 0 || i11 == 1) && eVar.f36422V[0] == e.b.MATCH_CONSTRAINT && eVar.f36411K.f36397f != null && eVar.f36413M.f36397f != null) || ((i11 == 2 || i11 == 3) && eVar.f36422V[1] == e.b.MATCH_CONSTRAINT && eVar.f36412L.f36397f != null && eVar.f36414N.f36397f != null))) {
                z11 = true;
                break;
            }
            i15++;
        }
        boolean z12 = dVar2.g() || dVar4.g();
        boolean z13 = dVar3.g() || dVar5.g();
        int i16 = (z11 || !(((i10 = this.f36373x0) == 0 && z12) || ((i10 == 2 && z13) || ((i10 == 1 && z12) || (i10 == 3 && z13))))) ? 4 : 5;
        int i17 = 0;
        while (i17 < this.f36544w0) {
            e eVar2 = this.f36543v0[i17];
            if (this.f36374y0 || eVar2.g()) {
                g gVarK = dVar.k(eVar2.f36419S[this.f36373x0]);
                int i18 = this.f36373x0;
                d dVar8 = eVar2.f36419S[i18];
                dVar8.f36400i = gVarK;
                d dVar9 = dVar8.f36397f;
                int i19 = (dVar9 == null || dVar9.f36395d != this) ? 0 : dVar8.f36398g;
                if (i18 == 0 || i18 == i12) {
                    g gVar = dVar7.f36400i;
                    int i20 = this.f36375z0 - i19;
                    b bVarL = dVar.l();
                    g gVarM = dVar.m();
                    gVarM.f23360d = 0;
                    bVarL.d(gVar, gVarK, gVarM, i20);
                    dVar.c(bVarL);
                } else {
                    g gVar2 = dVar7.f36400i;
                    int i21 = this.f36375z0 + i19;
                    b bVarL2 = dVar.l();
                    g gVarM2 = dVar.m();
                    gVarM2.f23360d = 0;
                    bVarL2.c(gVar2, gVarK, gVarM2, i21);
                    dVar.c(bVarL2);
                }
                dVar.e(dVar7.f36400i, gVarK, this.f36375z0 + i19, i16);
            }
            i17++;
            i12 = 2;
        }
        int i22 = this.f36373x0;
        if (i22 == 0) {
            dVar.e(dVar4.f36400i, dVar2.f36400i, 0, 8);
            dVar.e(dVar2.f36400i, this.f36423W.f36413M.f36400i, 0, 4);
            dVar.e(dVar2.f36400i, this.f36423W.f36411K.f36400i, 0, 0);
            return;
        }
        if (i22 == 1) {
            dVar.e(dVar2.f36400i, dVar4.f36400i, 0, 8);
            dVar.e(dVar2.f36400i, this.f36423W.f36411K.f36400i, 0, 4);
            dVar.e(dVar2.f36400i, this.f36423W.f36413M.f36400i, 0, 0);
        } else if (i22 == 2) {
            dVar.e(dVar5.f36400i, dVar3.f36400i, 0, 8);
            dVar.e(dVar3.f36400i, this.f36423W.f36414N.f36400i, 0, 4);
            dVar.e(dVar3.f36400i, this.f36423W.f36412L.f36400i, 0, 0);
        } else if (i22 == 3) {
            dVar.e(dVar3.f36400i, dVar5.f36400i, 0, 8);
            dVar.e(dVar3.f36400i, this.f36423W.f36412L.f36400i, 0, 4);
            dVar.e(dVar3.f36400i, this.f36423W.f36414N.f36400i, 0, 0);
        }
    }

    @Override // p048c2.e
    public final boolean g() {
        return true;
    }

    @Override // p048c2.j, p048c2.e
    public final void k(e eVar, HashMap<e, e> map) {
        super.k(eVar, map);
        a aVar = (a) eVar;
        this.f36373x0 = aVar.f36373x0;
        this.f36374y0 = aVar.f36374y0;
        this.f36375z0 = aVar.f36375z0;
    }

    @Override // p048c2.e
    public final String toString() {
        String strA = B.a(new StringBuilder("[Barrier] "), this.f36449l0, " {");
        for (int i10 = 0; i10 < this.f36544w0; i10++) {
            e eVar = this.f36543v0[i10];
            if (i10 > 0) {
                strA = c.d(strA, ", ");
            }
            StringBuilder sbC = f.c(strA);
            sbC.append(eVar.f36449l0);
            strA = sbC.toString();
        }
        return c.d(strA, "}");
    }
}
