package p573c2;

import java.util.HashMap;
import p000A.C0002c;
import p133G3.C1491f;
import p195J3.C2446B;
import p439V1.C7020b;
import p439V1.C7022d;
import p439V1.C7025g;

/* JADX INFO: renamed from: c2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10107a extends C10116j {

    /* JADX INFO: renamed from: x0 */
    public int f36937x0 = 0;

    /* JADX INFO: renamed from: y0 */
    public boolean f36938y0 = true;

    /* JADX INFO: renamed from: z0 */
    public int f36939z0 = 0;

    /* JADX INFO: renamed from: A0 */
    public boolean f36936A0 = false;

    @Override // p573c2.C10111e
    /* JADX INFO: renamed from: F */
    public final boolean mo14494F() {
        return this.f36936A0;
    }

    @Override // p573c2.C10111e
    /* JADX INFO: renamed from: G */
    public final boolean mo14495G() {
        return this.f36936A0;
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m14496a0() {
        int i10;
        int i11;
        int i12;
        boolean z10 = true;
        int i13 = 0;
        while (true) {
            i10 = this.f37112w0;
            if (i13 >= i10) {
                break;
            }
            C10111e c10111e = this.f37111v0[i13];
            if ((this.f36938y0 || c10111e.mo14498g()) && ((((i11 = this.f36937x0) == 0 || i11 == 1) && !c10111e.mo14494F()) || (((i12 = this.f36937x0) == 2 || i12 == 3) && !c10111e.mo14495G()))) {
                z10 = false;
            }
            i13++;
        }
        if (!z10 || i10 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z11 = false;
        for (int i14 = 0; i14 < this.f37112w0; i14++) {
            C10111e c10111e2 = this.f37111v0[i14];
            if (this.f36938y0 || c10111e2.mo14498g()) {
                if (!z11) {
                    int i15 = this.f36937x0;
                    if (i15 == 0) {
                        iMax = c10111e2.mo14545n(C10110d.a.LEFT).m14504d();
                    } else if (i15 == 1) {
                        iMax = c10111e2.mo14545n(C10110d.a.RIGHT).m14504d();
                    } else if (i15 == 2) {
                        iMax = c10111e2.mo14545n(C10110d.a.TOP).m14504d();
                    } else if (i15 == 3) {
                        iMax = c10111e2.mo14545n(C10110d.a.BOTTOM).m14504d();
                    }
                    z11 = true;
                }
                int i16 = this.f36937x0;
                if (i16 == 0) {
                    iMax = Math.min(iMax, c10111e2.mo14545n(C10110d.a.LEFT).m14504d());
                } else if (i16 == 1) {
                    iMax = Math.max(iMax, c10111e2.mo14545n(C10110d.a.RIGHT).m14504d());
                } else if (i16 == 2) {
                    iMax = Math.min(iMax, c10111e2.mo14545n(C10110d.a.TOP).m14504d());
                } else if (i16 == 3) {
                    iMax = Math.max(iMax, c10111e2.mo14545n(C10110d.a.BOTTOM).m14504d());
                }
            }
        }
        int i17 = iMax + this.f36939z0;
        int i18 = this.f36937x0;
        if (i18 == 0 || i18 == 1) {
            m14528P(i17, i17);
        } else {
            m14529Q(i17, i17);
        }
        this.f36936A0 = true;
        return true;
    }

    /* JADX INFO: renamed from: b0 */
    public final int m14497b0() {
        int i10 = this.f36937x0;
        if (i10 == 0 || i10 == 1) {
            return 0;
        }
        return (i10 == 2 || i10 == 3) ? 1 : -1;
    }

    @Override // p573c2.C10111e
    /* JADX INFO: renamed from: f */
    public final void mo14072f(C7022d c7022d, boolean z10) {
        boolean z11;
        int i10;
        int i11;
        C10110d[] c10110dArr = this.f36984S;
        C10110d c10110d = this.f36976K;
        c10110dArr[0] = c10110d;
        C10110d c10110d2 = this.f36977L;
        int i12 = 2;
        c10110dArr[2] = c10110d2;
        C10110d c10110d3 = this.f36978M;
        c10110dArr[1] = c10110d3;
        C10110d c10110d4 = this.f36979N;
        c10110dArr[3] = c10110d4;
        for (C10110d c10110d5 : c10110dArr) {
            c10110d5.f36965i = c7022d.m9510k(c10110d5);
        }
        int i13 = this.f36937x0;
        if (i13 < 0 || i13 >= 4) {
            return;
        }
        C10110d c10110d6 = c10110dArr[i13];
        if (!this.f36936A0) {
            m14496a0();
        }
        if (this.f36936A0) {
            this.f36936A0 = false;
            int i14 = this.f36937x0;
            if (i14 == 0 || i14 == 1) {
                c7022d.m9503d(c10110d.f36965i, this.f36995b0);
                c7022d.m9503d(c10110d3.f36965i, this.f36995b0);
                return;
            } else {
                if (i14 == 2 || i14 == 3) {
                    c7022d.m9503d(c10110d2.f36965i, this.f36997c0);
                    c7022d.m9503d(c10110d4.f36965i, this.f36997c0);
                    return;
                }
                return;
            }
        }
        int i15 = 0;
        while (true) {
            if (i15 >= this.f37112w0) {
                z11 = false;
                break;
            }
            C10111e c10111e = this.f37111v0[i15];
            if ((this.f36938y0 || c10111e.mo14498g()) && ((((i11 = this.f36937x0) == 0 || i11 == 1) && c10111e.f36987V[0] == C10111e.b.MATCH_CONSTRAINT && c10111e.f36976K.f36962f != null && c10111e.f36978M.f36962f != null) || ((i11 == 2 || i11 == 3) && c10111e.f36987V[1] == C10111e.b.MATCH_CONSTRAINT && c10111e.f36977L.f36962f != null && c10111e.f36979N.f36962f != null))) {
                z11 = true;
                break;
            }
            i15++;
        }
        boolean z12 = c10110d.m14507g() || c10110d3.m14507g();
        boolean z13 = c10110d2.m14507g() || c10110d4.m14507g();
        int i16 = (z11 || !(((i10 = this.f36937x0) == 0 && z12) || ((i10 == 2 && z13) || ((i10 == 1 && z12) || (i10 == 3 && z13))))) ? 4 : 5;
        int i17 = 0;
        while (i17 < this.f37112w0) {
            C10111e c10111e2 = this.f37111v0[i17];
            if (this.f36938y0 || c10111e2.mo14498g()) {
                C7025g c7025gM9510k = c7022d.m9510k(c10111e2.f36984S[this.f36937x0]);
                int i18 = this.f36937x0;
                C10110d c10110d7 = c10111e2.f36984S[i18];
                c10110d7.f36965i = c7025gM9510k;
                C10110d c10110d8 = c10110d7.f36962f;
                int i19 = (c10110d8 == null || c10110d8.f36960d != this) ? 0 : c10110d7.f36963g;
                if (i18 == 0 || i18 == i12) {
                    C7025g c7025g = c10110d6.f36965i;
                    int i20 = this.f36939z0 - i19;
                    C7020b c7020bM9511l = c7022d.m9511l();
                    C7025g c7025gM9512m = c7022d.m9512m();
                    c7025gM9512m.f23662d = 0;
                    c7020bM9511l.m9493d(c7025g, c7025gM9510k, c7025gM9512m, i20);
                    c7022d.m9502c(c7020bM9511l);
                } else {
                    C7025g c7025g2 = c10110d6.f36965i;
                    int i21 = this.f36939z0 + i19;
                    C7020b c7020bM9511l2 = c7022d.m9511l();
                    C7025g c7025gM9512m2 = c7022d.m9512m();
                    c7025gM9512m2.f23662d = 0;
                    c7020bM9511l2.m9492c(c7025g2, c7025gM9510k, c7025gM9512m2, i21);
                    c7022d.m9502c(c7020bM9511l2);
                }
                c7022d.m9504e(c10110d6.f36965i, c7025gM9510k, this.f36939z0 + i19, i16);
            }
            i17++;
            i12 = 2;
        }
        int i22 = this.f36937x0;
        if (i22 == 0) {
            c7022d.m9504e(c10110d3.f36965i, c10110d.f36965i, 0, 8);
            c7022d.m9504e(c10110d.f36965i, this.f36988W.f36978M.f36965i, 0, 4);
            c7022d.m9504e(c10110d.f36965i, this.f36988W.f36976K.f36965i, 0, 0);
            return;
        }
        if (i22 == 1) {
            c7022d.m9504e(c10110d.f36965i, c10110d3.f36965i, 0, 8);
            c7022d.m9504e(c10110d.f36965i, this.f36988W.f36976K.f36965i, 0, 4);
            c7022d.m9504e(c10110d.f36965i, this.f36988W.f36978M.f36965i, 0, 0);
        } else if (i22 == 2) {
            c7022d.m9504e(c10110d4.f36965i, c10110d2.f36965i, 0, 8);
            c7022d.m9504e(c10110d2.f36965i, this.f36988W.f36979N.f36965i, 0, 4);
            c7022d.m9504e(c10110d2.f36965i, this.f36988W.f36977L.f36965i, 0, 0);
        } else if (i22 == 3) {
            c7022d.m9504e(c10110d2.f36965i, c10110d4.f36965i, 0, 8);
            c7022d.m9504e(c10110d2.f36965i, this.f36988W.f36977L.f36965i, 0, 4);
            c7022d.m9504e(c10110d2.f36965i, this.f36988W.f36979N.f36965i, 0, 0);
        }
    }

    @Override // p573c2.C10111e
    /* JADX INFO: renamed from: g */
    public final boolean mo14498g() {
        return true;
    }

    @Override // p573c2.C10116j, p573c2.C10111e
    /* JADX INFO: renamed from: k */
    public final void mo14499k(C10111e c10111e, HashMap<C10111e, C10111e> map) {
        super.mo14499k(c10111e, map);
        C10107a c10107a = (C10107a) c10111e;
        this.f36937x0 = c10107a.f36937x0;
        this.f36938y0 = c10107a.f36938y0;
        this.f36939z0 = c10107a.f36939z0;
    }

    @Override // p573c2.C10111e
    public final String toString() {
        String strM3847a = C2446B.m3847a(new StringBuilder("[Barrier] "), this.f37015l0, " {");
        for (int i10 = 0; i10 < this.f37112w0; i10++) {
            C10111e c10111e = this.f37111v0[i10];
            if (i10 > 0) {
                strM3847a = C0002c.m10d(strM3847a, ", ");
            }
            StringBuilder sbM2562c = C1491f.m2562c(strM3847a);
            sbM2562c.append(c10111e.f37015l0);
            strM3847a = sbM2562c.toString();
        }
        return C0002c.m10d(strM3847a, "}");
    }
}
