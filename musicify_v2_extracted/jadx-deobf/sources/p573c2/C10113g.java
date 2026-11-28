package p573c2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import p439V1.C7022d;
import p593d2.C18033b;

/* JADX INFO: renamed from: c2.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10113g extends C10119m {

    /* JADX INFO: renamed from: f1 */
    public C10111e[] f37084f1;

    /* JADX INFO: renamed from: I0 */
    public int f37061I0 = -1;

    /* JADX INFO: renamed from: J0 */
    public int f37062J0 = -1;

    /* JADX INFO: renamed from: K0 */
    public int f37063K0 = -1;

    /* JADX INFO: renamed from: L0 */
    public int f37064L0 = -1;

    /* JADX INFO: renamed from: M0 */
    public int f37065M0 = -1;

    /* JADX INFO: renamed from: N0 */
    public int f37066N0 = -1;

    /* JADX INFO: renamed from: O0 */
    public float f37067O0 = 0.5f;

    /* JADX INFO: renamed from: P0 */
    public float f37068P0 = 0.5f;

    /* JADX INFO: renamed from: Q0 */
    public float f37069Q0 = 0.5f;

    /* JADX INFO: renamed from: R0 */
    public float f37070R0 = 0.5f;

    /* JADX INFO: renamed from: S0 */
    public float f37071S0 = 0.5f;

    /* JADX INFO: renamed from: T0 */
    public float f37072T0 = 0.5f;

    /* JADX INFO: renamed from: U0 */
    public int f37073U0 = 0;

    /* JADX INFO: renamed from: V0 */
    public int f37074V0 = 0;

    /* JADX INFO: renamed from: W0 */
    public int f37075W0 = 2;

    /* JADX INFO: renamed from: X0 */
    public int f37076X0 = 2;

    /* JADX INFO: renamed from: Y0 */
    public int f37077Y0 = 0;

    /* JADX INFO: renamed from: Z0 */
    public int f37078Z0 = -1;

    /* JADX INFO: renamed from: a1 */
    public int f37079a1 = 0;

    /* JADX INFO: renamed from: b1 */
    public final ArrayList<a> f37080b1 = new ArrayList<>();

    /* JADX INFO: renamed from: c1 */
    public C10111e[] f37081c1 = null;

    /* JADX INFO: renamed from: d1 */
    public C10111e[] f37082d1 = null;

    /* JADX INFO: renamed from: e1 */
    public int[] f37083e1 = null;

    /* JADX INFO: renamed from: g1 */
    public int f37085g1 = 0;

    /* JADX INFO: renamed from: c2.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a */
        public int f37086a;

        /* JADX INFO: renamed from: d */
        public C10110d f37089d;

        /* JADX INFO: renamed from: e */
        public C10110d f37090e;

        /* JADX INFO: renamed from: f */
        public C10110d f37091f;

        /* JADX INFO: renamed from: g */
        public C10110d f37092g;

        /* JADX INFO: renamed from: h */
        public int f37093h;

        /* JADX INFO: renamed from: i */
        public int f37094i;

        /* JADX INFO: renamed from: j */
        public int f37095j;

        /* JADX INFO: renamed from: k */
        public int f37096k;

        /* JADX INFO: renamed from: q */
        public int f37102q;

        /* JADX INFO: renamed from: b */
        public C10111e f37087b = null;

        /* JADX INFO: renamed from: c */
        public int f37088c = 0;

        /* JADX INFO: renamed from: l */
        public int f37097l = 0;

        /* JADX INFO: renamed from: m */
        public int f37098m = 0;

        /* JADX INFO: renamed from: n */
        public int f37099n = 0;

        /* JADX INFO: renamed from: o */
        public int f37100o = 0;

        /* JADX INFO: renamed from: p */
        public int f37101p = 0;

        public a(int i10, C10110d c10110d, C10110d c10110d2, C10110d c10110d3, C10110d c10110d4, int i11) {
            this.f37086a = i10;
            this.f37089d = c10110d;
            this.f37090e = c10110d2;
            this.f37091f = c10110d3;
            this.f37092g = c10110d4;
            this.f37093h = C10113g.this.f37115B0;
            this.f37094i = C10113g.this.f37122x0;
            this.f37095j = C10113g.this.f37116C0;
            this.f37096k = C10113g.this.f37123y0;
            this.f37102q = i11;
        }

        /* JADX INFO: renamed from: a */
        public final void m14565a(C10111e c10111e) {
            int i10 = this.f37086a;
            C10113g c10113g = C10113g.this;
            if (i10 == 0) {
                int iM14564d0 = c10113g.m14564d0(c10111e, this.f37102q);
                if (c10111e.f36987V[0] == C10111e.b.MATCH_CONSTRAINT) {
                    this.f37101p++;
                    iM14564d0 = 0;
                }
                this.f37097l = iM14564d0 + (c10111e.f37011j0 != 8 ? c10113g.f37073U0 : 0) + this.f37097l;
                int iM14563c0 = c10113g.m14563c0(c10111e, this.f37102q);
                if (this.f37087b == null || this.f37088c < iM14563c0) {
                    this.f37087b = c10111e;
                    this.f37088c = iM14563c0;
                    this.f37098m = iM14563c0;
                }
            } else {
                int iM14564d1 = c10113g.m14564d0(c10111e, this.f37102q);
                int iM14563c1 = c10113g.m14563c0(c10111e, this.f37102q);
                if (c10111e.f36987V[1] == C10111e.b.MATCH_CONSTRAINT) {
                    this.f37101p++;
                    iM14563c1 = 0;
                }
                this.f37098m = iM14563c1 + (c10111e.f37011j0 != 8 ? c10113g.f37074V0 : 0) + this.f37098m;
                if (this.f37087b == null || this.f37088c < iM14564d1) {
                    this.f37087b = c10111e;
                    this.f37088c = iM14564d1;
                    this.f37097l = iM14564d1;
                }
            }
            this.f37100o++;
        }

        /* JADX INFO: renamed from: b */
        public final void m14566b(int i10, boolean z10, boolean z11) {
            C10113g c10113g;
            int i11;
            C10111e c10111e;
            boolean z12;
            char c10;
            float f10;
            float f11;
            int i12;
            float f12;
            float f13;
            int i13;
            int i14 = this.f37100o;
            int i15 = 0;
            while (true) {
                c10113g = C10113g.this;
                if (i15 >= i14 || (i13 = this.f37099n + i15) >= c10113g.f37085g1) {
                    break;
                }
                C10111e c10111e2 = c10113g.f37084f1[i13];
                if (c10111e2 != null) {
                    c10111e2.m14523I();
                }
                i15++;
            }
            if (i14 == 0 || this.f37087b == null) {
                return;
            }
            boolean z13 = z11 && i10 == 0;
            int i16 = -1;
            int i17 = -1;
            for (int i18 = 0; i18 < i14; i18++) {
                int i19 = this.f37099n + (z10 ? (i14 - 1) - i18 : i18);
                if (i19 >= c10113g.f37085g1) {
                    break;
                }
                C10111e c10111e3 = c10113g.f37084f1[i19];
                if (c10111e3 != null && c10111e3.f37011j0 == 0) {
                    if (i16 == -1) {
                        i16 = i18;
                    }
                    i17 = i18;
                }
            }
            if (this.f37086a != 0) {
                boolean z14 = z13;
                C10111e c10111e4 = this.f37087b;
                c10111e4.f37017m0 = c10113g.f37061I0;
                int i20 = this.f37093h;
                if (i10 > 0) {
                    i20 += c10113g.f37073U0;
                }
                C10110d c10110d = c10111e4.f36976K;
                C10110d c10110d2 = c10111e4.f36978M;
                if (z10) {
                    c10110d2.m14501a(this.f37091f, i20);
                    if (z11) {
                        c10110d.m14501a(this.f37089d, this.f37095j);
                    }
                    if (i10 > 0) {
                        this.f37091f.f36960d.f36976K.m14501a(c10110d2, 0);
                    }
                } else {
                    c10110d.m14501a(this.f37089d, i20);
                    if (z11) {
                        c10110d2.m14501a(this.f37091f, this.f37095j);
                    }
                    if (i10 > 0) {
                        this.f37089d.f36960d.f36978M.m14501a(c10110d, 0);
                    }
                }
                C10111e c10111e5 = null;
                for (int i21 = 0; i21 < i14; i21++) {
                    int i22 = this.f37099n + i21;
                    if (i22 >= c10113g.f37085g1) {
                        return;
                    }
                    C10111e c10111e6 = c10113g.f37084f1[i22];
                    if (c10111e6 != null) {
                        C10110d c10110d3 = c10111e6.f36977L;
                        if (i21 == 0) {
                            c10111e6.m14542j(c10110d3, this.f37090e, this.f37094i);
                            int i23 = c10113g.f37062J0;
                            float f14 = c10113g.f37068P0;
                            if (this.f37099n == 0) {
                                int i24 = c10113g.f37064L0;
                                i11 = -1;
                                if (i24 != -1) {
                                    f14 = c10113g.f37070R0;
                                }
                                i23 = i24;
                                c10111e6.f37019n0 = i23;
                                c10111e6.f37007h0 = f14;
                            } else {
                                i11 = -1;
                            }
                            if (z11 && (i24 = c10113g.f37066N0) != i11) {
                                f14 = c10113g.f37072T0;
                                i23 = i24;
                            }
                            c10111e6.f37019n0 = i23;
                            c10111e6.f37007h0 = f14;
                        }
                        if (i21 == i14 - 1) {
                            c10111e6.m14542j(c10111e6.f36979N, this.f37092g, this.f37096k);
                        }
                        if (c10111e5 != null) {
                            int i25 = c10113g.f37074V0;
                            C10110d c10110d4 = c10111e5.f36979N;
                            c10110d3.m14501a(c10110d4, i25);
                            if (i21 == i16) {
                                int i26 = this.f37094i;
                                if (c10110d3.m14508h()) {
                                    c10110d3.f36964h = i26;
                                }
                            }
                            c10110d4.m14501a(c10110d3, 0);
                            if (i21 == i17 + 1) {
                                int i27 = this.f37096k;
                                if (c10110d4.m14508h()) {
                                    c10110d4.f36964h = i27;
                                }
                            }
                        }
                        if (c10111e6 != c10111e4) {
                            C10110d c10110d5 = c10111e6.f36978M;
                            C10110d c10110d6 = c10111e6.f36976K;
                            if (z10) {
                                int i28 = c10113g.f37075W0;
                                if (i28 == 0) {
                                    c10110d5.m14501a(c10110d2, 0);
                                } else if (i28 == 1) {
                                    c10110d6.m14501a(c10110d, 0);
                                } else if (i28 == 2) {
                                    c10110d6.m14501a(c10110d, 0);
                                    c10110d5.m14501a(c10110d2, 0);
                                }
                            } else {
                                int i29 = c10113g.f37075W0;
                                if (i29 == 0) {
                                    c10110d6.m14501a(c10110d, 0);
                                } else if (i29 == 1) {
                                    c10110d5.m14501a(c10110d2, 0);
                                } else if (i29 == 2) {
                                    if (z14) {
                                        c10110d6.m14501a(this.f37089d, this.f37093h);
                                        c10110d5.m14501a(this.f37091f, this.f37095j);
                                    } else {
                                        c10110d6.m14501a(c10110d, 0);
                                        c10110d5.m14501a(c10110d2, 0);
                                    }
                                }
                            }
                        }
                        c10111e5 = c10111e6;
                    }
                }
                return;
            }
            C10111e c10111e7 = this.f37087b;
            c10111e7.f37019n0 = c10113g.f37062J0;
            int i30 = this.f37094i;
            if (i10 > 0) {
                i30 += c10113g.f37074V0;
            }
            C10110d c10110d7 = this.f37090e;
            C10110d c10110d8 = c10111e7.f36977L;
            c10110d8.m14501a(c10110d7, i30);
            C10110d c10110d9 = c10111e7.f36979N;
            if (z11) {
                c10110d9.m14501a(this.f37092g, this.f37096k);
            }
            if (i10 > 0) {
                this.f37090e.f36960d.f36979N.m14501a(c10110d8, 0);
            }
            if (c10113g.f37076X0 != 3 || c10111e7.f36971F) {
                c10111e = c10111e7;
                break;
            }
            int i31 = 0;
            while (true) {
                if (i31 < i14) {
                    int i32 = this.f37099n + (z10 ? (i14 - 1) - i31 : i31);
                    if (i32 < c10113g.f37085g1) {
                        c10111e = c10113g.f37084f1[i32];
                        if (c10111e.f36971F) {
                            break;
                        } else {
                            i31++;
                        }
                    }
                }
                c10111e = c10111e7;
                break;
            }
            int i33 = 0;
            C10111e c10111e8 = null;
            while (i33 < i14) {
                int i34 = z10 ? (i14 - 1) - i33 : i33;
                int i35 = this.f37099n + i34;
                if (i35 >= c10113g.f37085g1) {
                    return;
                }
                C10111e c10111e9 = c10113g.f37084f1[i35];
                if (c10111e9 == null) {
                    z12 = z13;
                    c10 = 3;
                } else {
                    C10110d c10110d10 = c10111e9.f36976K;
                    if (i33 == 0) {
                        c10111e9.m14542j(c10110d10, this.f37089d, this.f37093h);
                    }
                    if (i34 == 0) {
                        int i36 = c10113g.f37061I0;
                        if (z10) {
                            f10 = 1.0f;
                            f11 = 1.0f - c10113g.f37067O0;
                        } else {
                            f10 = 1.0f;
                            f11 = c10113g.f37067O0;
                        }
                        if (this.f37099n == 0) {
                            i12 = c10113g.f37063K0;
                            z12 = z13;
                            if (i12 != -1) {
                                if (z10) {
                                    f13 = c10113g.f37069Q0;
                                    f11 = f10 - f13;
                                } else {
                                    f12 = c10113g.f37069Q0;
                                    f11 = f12;
                                }
                            }
                            c10111e9.f37017m0 = i12;
                            c10111e9.f37005g0 = f11;
                        } else {
                            z12 = z13;
                        }
                        if (!z11 || (i12 = c10113g.f37065M0) == -1) {
                            i12 = i36;
                        } else if (z10) {
                            f13 = c10113g.f37071S0;
                            f11 = f10 - f13;
                        } else {
                            f12 = c10113g.f37071S0;
                            f11 = f12;
                        }
                        c10111e9.f37017m0 = i12;
                        c10111e9.f37005g0 = f11;
                    } else {
                        z12 = z13;
                    }
                    if (i33 == i14 - 1) {
                        c10111e9.m14542j(c10111e9.f36978M, this.f37091f, this.f37095j);
                    }
                    if (c10111e8 != null) {
                        int i37 = c10113g.f37073U0;
                        C10110d c10110d11 = c10111e8.f36978M;
                        c10110d10.m14501a(c10110d11, i37);
                        if (i33 == i16) {
                            int i38 = this.f37093h;
                            if (c10110d10.m14508h()) {
                                c10110d10.f36964h = i38;
                            }
                        }
                        c10110d11.m14501a(c10110d10, 0);
                        if (i33 == i17 + 1) {
                            int i39 = this.f37095j;
                            if (c10110d11.m14508h()) {
                                c10110d11.f36964h = i39;
                            }
                        }
                    }
                    if (c10111e9 != c10111e7) {
                        int i40 = c10113g.f37076X0;
                        c10 = 3;
                        if (i40 == 3 && c10111e.f36971F && c10111e9 != c10111e && c10111e9.f36971F) {
                            c10111e9.f36980O.m14501a(c10111e.f36980O, 0);
                        } else {
                            C10110d c10110d12 = c10111e9.f36977L;
                            if (i40 != 0) {
                                C10110d c10110d13 = c10111e9.f36979N;
                                if (i40 == 1) {
                                    c10110d13.m14501a(c10110d9, 0);
                                } else if (z12) {
                                    c10110d12.m14501a(this.f37090e, this.f37094i);
                                    c10110d13.m14501a(this.f37092g, this.f37096k);
                                } else {
                                    c10110d12.m14501a(c10110d8, 0);
                                    c10110d13.m14501a(c10110d9, 0);
                                }
                            } else {
                                c10110d12.m14501a(c10110d8, 0);
                            }
                        }
                    } else {
                        c10 = 3;
                    }
                    c10111e8 = c10111e9;
                }
                i33++;
                z13 = z12;
            }
        }

        /* JADX INFO: renamed from: c */
        public final int m14567c() {
            return this.f37086a == 1 ? this.f37098m - C10113g.this.f37074V0 : this.f37098m;
        }

        /* JADX INFO: renamed from: d */
        public final int m14568d() {
            return this.f37086a == 0 ? this.f37097l - C10113g.this.f37073U0 : this.f37097l;
        }

        /* JADX INFO: renamed from: e */
        public final void m14569e(int i10) {
            int i11 = this.f37101p;
            if (i11 == 0) {
                return;
            }
            int i12 = this.f37100o;
            int i13 = i10 / i11;
            for (int i14 = 0; i14 < i12; i14++) {
                int i15 = this.f37099n;
                int i16 = i15 + i14;
                C10113g c10113g = C10113g.this;
                if (i16 >= c10113g.f37085g1) {
                    break;
                }
                C10111e c10111e = c10113g.f37084f1[i15 + i14];
                if (this.f37086a == 0) {
                    if (c10111e != null) {
                        C10111e.b[] bVarArr = c10111e.f36987V;
                        if (bVarArr[0] == C10111e.b.MATCH_CONSTRAINT && c10111e.f37028s == 0) {
                            c10113g.m14579b0(c10111e, C10111e.b.FIXED, i13, bVarArr[1], c10111e.m14547p());
                        }
                    }
                } else if (c10111e != null) {
                    C10111e.b[] bVarArr2 = c10111e.f36987V;
                    if (bVarArr2[1] == C10111e.b.MATCH_CONSTRAINT && c10111e.f37030t == 0) {
                        int i17 = i13;
                        c10113g.m14579b0(c10111e, bVarArr2[0], c10111e.m14551v(), C10111e.b.FIXED, i17);
                        i13 = i17;
                    }
                }
            }
            this.f37097l = 0;
            this.f37098m = 0;
            this.f37087b = null;
            this.f37088c = 0;
            int i18 = this.f37100o;
            for (int i19 = 0; i19 < i18; i19++) {
                int i20 = this.f37099n + i19;
                C10113g c10113g2 = C10113g.this;
                if (i20 >= c10113g2.f37085g1) {
                    return;
                }
                C10111e c10111e2 = c10113g2.f37084f1[i20];
                if (this.f37086a == 0) {
                    int iM14551v = c10111e2.m14551v();
                    int i21 = c10113g2.f37073U0;
                    if (c10111e2.f37011j0 == 8) {
                        i21 = 0;
                    }
                    this.f37097l = iM14551v + i21 + this.f37097l;
                    int iM14563c0 = c10113g2.m14563c0(c10111e2, this.f37102q);
                    if (this.f37087b == null || this.f37088c < iM14563c0) {
                        this.f37087b = c10111e2;
                        this.f37088c = iM14563c0;
                        this.f37098m = iM14563c0;
                    }
                } else {
                    int iM14564d0 = c10113g2.m14564d0(c10111e2, this.f37102q);
                    int iM14563c1 = c10113g2.m14563c0(c10111e2, this.f37102q);
                    int i22 = c10113g2.f37074V0;
                    if (c10111e2.f37011j0 == 8) {
                        i22 = 0;
                    }
                    this.f37098m = iM14563c1 + i22 + this.f37098m;
                    if (this.f37087b == null || this.f37088c < iM14564d0) {
                        this.f37087b = c10111e2;
                        this.f37088c = iM14564d0;
                        this.f37097l = iM14564d0;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m14570f(int i10, C10110d c10110d, C10110d c10110d2, C10110d c10110d3, C10110d c10110d4, int i11, int i12, int i13, int i14, int i15) {
            this.f37086a = i10;
            this.f37089d = c10110d;
            this.f37090e = c10110d2;
            this.f37091f = c10110d3;
            this.f37092g = c10110d4;
            this.f37093h = i11;
            this.f37094i = i12;
            this.f37095j = i13;
            this.f37096k = i14;
            this.f37102q = i15;
        }
    }

    /* JADX WARN: Code duplicated, block: B:394:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:395:0x06cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:396:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:397:0x06d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:399:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:401:0x06db  */
    /* JADX WARN: Code duplicated, block: B:402:0x06de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:403:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:404:0x06e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:406:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:409:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:410:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:74:0x0105  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p573c2.C10119m
    /* JADX INFO: renamed from: a0 */
    public final void mo14069a0(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int[] iArr;
        int i17;
        int i18;
        a aVar;
        char c10;
        int iMin;
        int iMin2;
        boolean z10;
        int i19;
        int i20;
        int i21;
        int iCeil;
        int iCeil2;
        Object obj;
        C10111e c10111e;
        int i22;
        int i23;
        int i24;
        int i25;
        if (this.f37112w0 > 0) {
            C10111e c10111e2 = this.f36988W;
            C18033b.b bVar = c10111e2 != null ? ((C10112f) c10111e2).f37060z0 : null;
            if (bVar == null) {
                this.f37118E0 = 0;
                this.f37119F0 = 0;
                this.f37117D0 = false;
                return;
            }
            for (int i26 = 0; i26 < this.f37112w0; i26++) {
                C10111e c10111e3 = this.f37111v0[i26];
                if (c10111e3 != null && !(c10111e3 instanceof C10114h)) {
                    C10111e.b bVarM14546o = c10111e3.m14546o(0);
                    C10111e.b bVarM14546o2 = c10111e3.m14546o(1);
                    C10111e.b bVar2 = C10111e.b.MATCH_CONSTRAINT;
                    if (bVarM14546o != bVar2 || c10111e3.f37028s == 1 || bVarM14546o2 != bVar2 || c10111e3.f37030t == 1) {
                        if (bVarM14546o == bVar2) {
                            bVarM14546o = C10111e.b.WRAP_CONTENT;
                        }
                        if (bVarM14546o2 == bVar2) {
                            bVarM14546o2 = C10111e.b.WRAP_CONTENT;
                        }
                        C18033b.a aVar2 = this.f37120G0;
                        aVar2.f58012a = bVarM14546o;
                        aVar2.f58013b = bVarM14546o2;
                        aVar2.f58014c = c10111e3.m14551v();
                        aVar2.f58015d = c10111e3.m14547p();
                        bVar.mo8843b(c10111e3, aVar2);
                        c10111e3.m14535W(aVar2.f58016e);
                        c10111e3.m14530R(aVar2.f58017f);
                        c10111e3.m14526N(aVar2.f58018g);
                    }
                }
            }
        }
        int i27 = this.f37115B0;
        int i28 = this.f37116C0;
        int i29 = this.f37122x0;
        int i30 = this.f37123y0;
        int[] iArr2 = new int[2];
        int i31 = (i11 - i27) - i28;
        int i32 = this.f37079a1;
        if (i32 == 1) {
            i31 = (i13 - i29) - i30;
        }
        int i33 = i31;
        if (i32 == 0) {
            if (this.f37061I0 == -1) {
                this.f37061I0 = 0;
            }
            if (this.f37062J0 == -1) {
                this.f37062J0 = 0;
            }
        } else {
            if (this.f37061I0 == -1) {
                this.f37061I0 = 0;
            }
            if (this.f37062J0 == -1) {
                this.f37062J0 = 0;
            }
        }
        C10111e[] c10111eArr = this.f37111v0;
        int i34 = 0;
        int i35 = 0;
        int i36 = 0;
        while (true) {
            i14 = this.f37112w0;
            if (i34 >= i14) {
                break;
            }
            if (this.f37111v0[i34].f37011j0 == 8) {
                i35++;
            }
            i34++;
        }
        if (i35 > 0) {
            c10111eArr = new C10111e[i14 - i35];
            i14 = 0;
            for (int i37 = 0; i37 < this.f37112w0; i37++) {
                C10111e c10111e4 = this.f37111v0[i37];
                if (c10111e4.f37011j0 != 8) {
                    c10111eArr[i14] = c10111e4;
                    i14++;
                }
            }
        }
        int i38 = i14;
        C10111e[] c10111eArr2 = c10111eArr;
        this.f37084f1 = c10111eArr2;
        this.f37085g1 = i38;
        int i39 = this.f37077Y0;
        ArrayList<a> arrayList = this.f37080b1;
        if (i39 == 0) {
            i15 = i29;
            i16 = i30;
            iArr = iArr2;
            i17 = i27;
            i18 = i28;
            int i40 = this.f37079a1;
            if (i38 != 0) {
                if (arrayList.size() == 0) {
                    aVar = new a(i40, this.f36976K, this.f36977L, this.f36978M, this.f36979N, i33);
                    arrayList.add(aVar);
                } else {
                    a aVar3 = arrayList.get(0);
                    aVar3.f37088c = 0;
                    aVar3.f37087b = null;
                    aVar3.f37097l = 0;
                    aVar3.f37098m = 0;
                    aVar3.f37099n = 0;
                    aVar3.f37100o = 0;
                    aVar3.f37101p = 0;
                    aVar3.m14570f(i40, this.f36976K, this.f36977L, this.f36978M, this.f36979N, this.f37115B0, this.f37122x0, this.f37116C0, this.f37123y0, i33);
                    aVar = aVar3;
                }
                for (int i41 = 0; i41 < i38; i41++) {
                    aVar.m14565a(c10111eArr2[i41]);
                }
                i36 = 0;
                iArr[0] = aVar.m14568d();
                c10 = 1;
                iArr[1] = aVar.m14567c();
            }
            iMin = iArr[i36] + i17 + i18;
            iMin2 = iArr[c10] + i15 + i16;
            if (i10 == 1073741824) {
                iMin = i11;
            } else if (i10 == Integer.MIN_VALUE) {
                iMin = Math.min(iMin, i11);
            } else if (i10 != 0) {
                iMin = i36;
            }
            if (i12 == 1073741824) {
                iMin2 = i13;
            } else if (i12 == Integer.MIN_VALUE) {
                iMin2 = Math.min(iMin2, i13);
            } else if (i12 != 0) {
                iMin2 = i36;
            }
            this.f37118E0 = iMin;
            this.f37119F0 = iMin2;
            m14535W(iMin);
            m14530R(iMin2);
            if (this.f37112w0 > 0) {
                z10 = c10;
            } else {
                z10 = i36;
            }
            this.f37117D0 = z10;
        }
        C10110d c10110d = this.f36977L;
        C10110d c10110d2 = this.f36976K;
        i17 = i27;
        C10110d c10110d3 = this.f36978M;
        C10110d c10110d4 = this.f36979N;
        if (i39 == 1) {
            i16 = i30;
            iArr = iArr2;
            i18 = i28;
            i15 = i29;
            int i42 = this.f37079a1;
            if (i38 != 0) {
                arrayList.clear();
                a aVar4 = new a(i42, this.f36976K, this.f36977L, this.f36978M, this.f36979N, i33);
                arrayList.add(aVar4);
                if (i42 == 0) {
                    i19 = 0;
                    int i43 = 0;
                    int i44 = 0;
                    while (i44 < i38) {
                        C10111e c10111e5 = c10111eArr2[i44];
                        int iM14564d0 = m14564d0(c10111e5, i33);
                        if (c10111e5.f36987V[0] == C10111e.b.MATCH_CONSTRAINT) {
                            i19++;
                        }
                        int i45 = i19;
                        boolean z11 = (i43 == i33 || (this.f37073U0 + i43) + iM14564d0 > i33) && aVar4.f37087b != null;
                        if (!z11 && i44 > 0 && (i21 = this.f37078Z0) > 0 && i44 % i21 == 0) {
                            z11 = true;
                        }
                        if (z11) {
                            aVar4 = new a(i42, this.f36976K, this.f36977L, this.f36978M, this.f36979N, i33);
                            aVar4.f37099n = i44;
                            arrayList.add(aVar4);
                        } else {
                            if (i44 > 0) {
                                i43 = this.f37073U0 + iM14564d0 + i43;
                            }
                            aVar4.m14565a(c10111e5);
                            i44++;
                            i19 = i45;
                        }
                        i43 = iM14564d0;
                        aVar4.m14565a(c10111e5);
                        i44++;
                        i19 = i45;
                    }
                } else {
                    i19 = 0;
                    int i46 = 0;
                    int i47 = 0;
                    while (i47 < i38) {
                        C10111e c10111e6 = c10111eArr2[i47];
                        int iM14563c0 = m14563c0(c10111e6, i33);
                        if (c10111e6.f36987V[1] == C10111e.b.MATCH_CONSTRAINT) {
                            i19++;
                        }
                        int i48 = i19;
                        boolean z12 = (i46 == i33 || (this.f37074V0 + i46) + iM14563c0 > i33) && aVar4.f37087b != null;
                        if (!z12 && i47 > 0 && (i20 = this.f37078Z0) > 0 && i47 % i20 == 0) {
                            z12 = true;
                        }
                        if (z12) {
                            aVar4 = new a(i42, this.f36976K, this.f36977L, this.f36978M, this.f36979N, i33);
                            aVar4.f37099n = i47;
                            arrayList.add(aVar4);
                        } else {
                            if (i47 > 0) {
                                i46 = this.f37074V0 + iM14563c0 + i46;
                            }
                            aVar4.m14565a(c10111e6);
                            i47++;
                            i19 = i48;
                        }
                        i46 = iM14563c0;
                        aVar4.m14565a(c10111e6);
                        i47++;
                        i19 = i48;
                    }
                }
                int size = arrayList.size();
                int i49 = this.f37115B0;
                int i50 = this.f37122x0;
                int i51 = this.f37116C0;
                int i52 = this.f37123y0;
                C10111e.b[] bVarArr = this.f36987V;
                C10111e.b bVar3 = bVarArr[0];
                C10111e.b bVar4 = C10111e.b.WRAP_CONTENT;
                boolean z13 = bVar3 == bVar4 || bVarArr[1] == bVar4;
                if (i19 > 0 && z13) {
                    for (int i53 = 0; i53 < size; i53++) {
                        a aVar5 = arrayList.get(i53);
                        if (i42 == 0) {
                            aVar5.m14569e(i33 - aVar5.m14568d());
                        } else {
                            aVar5.m14569e(i33 - aVar5.m14567c());
                        }
                    }
                }
                int i54 = i49;
                int i55 = i50;
                int i56 = i51;
                int i57 = i52;
                C10110d c10110d5 = c10110d2;
                C10110d c10110d6 = c10110d;
                int iMax = 0;
                int i58 = 0;
                C10110d c10110d7 = c10110d3;
                C10110d c10110d8 = c10110d4;
                for (int i59 = 0; i59 < size; i59++) {
                    a aVar6 = arrayList.get(i59);
                    if (i42 == 0) {
                        if (i59 < size - 1) {
                            c10110d8 = arrayList.get(i59 + 1).f37087b.f36977L;
                            i57 = 0;
                        } else {
                            i57 = this.f37123y0;
                            c10110d8 = c10110d4;
                        }
                        C10110d c10110d9 = aVar6.f37087b.f36979N;
                        aVar6.m14570f(i42, c10110d5, c10110d6, c10110d7, c10110d8, i54, i55, i56, i57, i33);
                        iMax = Math.max(iMax, aVar6.m14568d());
                        int iM14567c = aVar6.m14567c() + i58;
                        if (i59 > 0) {
                            iM14567c += this.f37074V0;
                        }
                        i58 = iM14567c;
                        c10110d6 = c10110d9;
                        i55 = 0;
                    } else {
                        if (i59 < size - 1) {
                            c10110d7 = arrayList.get(i59 + 1).f37087b.f36976K;
                            i56 = 0;
                        } else {
                            i56 = this.f37116C0;
                            c10110d7 = c10110d3;
                        }
                        C10110d c10110d10 = aVar6.f37087b.f36978M;
                        aVar6.m14570f(i42, c10110d5, c10110d6, c10110d7, c10110d8, i54, i55, i56, i57, i33);
                        int iM14568d = aVar6.m14568d() + iMax;
                        int iMax2 = Math.max(i58, aVar6.m14567c());
                        if (i59 > 0) {
                            iM14568d += this.f37073U0;
                        }
                        i58 = iMax2;
                        iMax = iM14568d;
                        c10110d5 = c10110d10;
                        i54 = 0;
                    }
                }
                iArr[0] = iMax;
                iArr[1] = i58;
            }
        } else if (i39 == 2) {
            i16 = i30;
            iArr = iArr2;
            i18 = i28;
            i15 = i29;
            int i60 = this.f37079a1;
            if (i60 == 0) {
                int i61 = this.f37078Z0;
                if (i61 <= 0) {
                    int i62 = 0;
                    iCeil2 = 0;
                    for (int i63 = 0; i63 < i38; i63++) {
                        if (i63 > 0) {
                            i62 += this.f37073U0;
                        }
                        C10111e c10111e7 = c10111eArr2[i63];
                        if (c10111e7 != null) {
                            int iM14564d1 = m14564d0(c10111e7, i33) + i62;
                            if (iM14564d1 > i33) {
                                break;
                            }
                            iCeil2++;
                            i62 = iM14564d1;
                        }
                    }
                } else {
                    iCeil2 = i61;
                }
                iCeil = 0;
            } else {
                iCeil = this.f37078Z0;
                if (iCeil <= 0) {
                    int i64 = 0;
                    int i65 = 0;
                    for (int i66 = 0; i66 < i38; i66++) {
                        if (i66 > 0) {
                            i64 += this.f37074V0;
                        }
                        C10111e c10111e8 = c10111eArr2[i66];
                        if (c10111e8 != null) {
                            int iM14563c1 = m14563c0(c10111e8, i33) + i64;
                            if (iM14563c1 > i33) {
                                break;
                            }
                            i65++;
                            i64 = iM14563c1;
                        }
                    }
                    iCeil = i65;
                }
                iCeil2 = 0;
            }
            if (this.f37083e1 == null) {
                this.f37083e1 = new int[2];
            }
            boolean z14 = (iCeil == 0 && i60 == 1) || (iCeil2 == 0 && i60 == 0);
            while (!z14) {
                if (i60 == 0) {
                    iCeil = (int) Math.ceil(i38 / iCeil2);
                } else {
                    iCeil2 = (int) Math.ceil(i38 / iCeil);
                }
                C10111e[] c10111eArr3 = this.f37082d1;
                if (c10111eArr3 == null || c10111eArr3.length < iCeil2) {
                    obj = null;
                    this.f37082d1 = new C10111e[iCeil2];
                } else {
                    obj = null;
                    Arrays.fill(c10111eArr3, (Object) null);
                }
                C10111e[] c10111eArr4 = this.f37081c1;
                if (c10111eArr4 == null || c10111eArr4.length < iCeil) {
                    this.f37081c1 = new C10111e[iCeil];
                } else {
                    Arrays.fill(c10111eArr4, obj);
                }
                for (int i67 = 0; i67 < iCeil2; i67++) {
                    for (int i68 = 0; i68 < iCeil; i68++) {
                        int i69 = (i68 * iCeil2) + i67;
                        if (i60 == 1) {
                            i69 = (i67 * iCeil) + i68;
                        }
                        if (i69 < c10111eArr2.length && (c10111e = c10111eArr2[i69]) != null) {
                            int iM14564d2 = m14564d0(c10111e, i33);
                            C10111e c10111e9 = this.f37082d1[i67];
                            if (c10111e9 == null || c10111e9.m14551v() < iM14564d2) {
                                this.f37082d1[i67] = c10111e;
                            }
                            int iM14563c2 = m14563c0(c10111e, i33);
                            C10111e c10111e10 = this.f37081c1[i68];
                            if (c10111e10 == null || c10111e10.m14547p() < iM14563c2) {
                                this.f37081c1[i68] = c10111e;
                            }
                        }
                    }
                }
                int iM14564d3 = 0;
                for (int i70 = 0; i70 < iCeil2; i70++) {
                    C10111e c10111e11 = this.f37082d1[i70];
                    if (c10111e11 != null) {
                        if (i70 > 0) {
                            iM14564d3 += this.f37073U0;
                        }
                        iM14564d3 = m14564d0(c10111e11, i33) + iM14564d3;
                    }
                }
                int iM14563c3 = 0;
                for (int i71 = 0; i71 < iCeil; i71++) {
                    C10111e c10111e12 = this.f37081c1[i71];
                    if (c10111e12 != null) {
                        if (i71 > 0) {
                            iM14563c3 += this.f37074V0;
                        }
                        iM14563c3 = m14563c0(c10111e12, i33) + iM14563c3;
                    }
                }
                iArr[0] = iM14564d3;
                iArr[1] = iM14563c3;
                if (i60 == 0) {
                    if (iM14564d3 <= i33 || iCeil2 <= 1) {
                        z14 = true;
                    } else {
                        iCeil2--;
                    }
                } else if (iM14563c3 <= i33 || iCeil <= 1) {
                    z14 = true;
                } else {
                    iCeil--;
                }
            }
            int[] iArr3 = this.f37083e1;
            iArr3[0] = iCeil2;
            iArr3[1] = iCeil;
        } else if (i39 != 3) {
            i16 = i30;
            iArr = iArr2;
            i18 = i28;
            i15 = i29;
        } else {
            int i72 = this.f37079a1;
            if (i38 == 0) {
                i16 = i30;
                iArr = iArr2;
                i18 = i28;
                i15 = i29;
            } else {
                arrayList.clear();
                i16 = i30;
                i15 = i29;
                iArr = iArr2;
                a aVar7 = new a(i72, this.f36976K, this.f36977L, this.f36978M, this.f36979N, i33);
                arrayList.add(aVar7);
                if (i72 == 0) {
                    int i73 = 0;
                    int i74 = 0;
                    i22 = 0;
                    int i75 = 0;
                    while (i73 < i38) {
                        i74++;
                        int i76 = i28;
                        C10111e c10111e13 = c10111eArr2[i73];
                        int iM14564d4 = m14564d0(c10111e13, i33);
                        int i77 = i72;
                        int i78 = i73;
                        if (c10111e13.f36987V[0] == C10111e.b.MATCH_CONSTRAINT) {
                            i22++;
                        }
                        int i79 = i22;
                        boolean z15 = (i75 == i33 || (this.f37073U0 + i75) + iM14564d4 > i33) && aVar7.f37087b != null;
                        if (!z15 && i78 > 0 && (i25 = this.f37078Z0) > 0 && i74 > i25) {
                            z15 = true;
                        }
                        if (z15) {
                            i72 = i77;
                            i24 = i78;
                            aVar7 = new a(i72, this.f36976K, this.f36977L, this.f36978M, this.f36979N, i33);
                            aVar7.f37099n = i24;
                            arrayList.add(aVar7);
                            i75 = iM14564d4;
                            i74 = 1;
                        } else {
                            i72 = i77;
                            i24 = i78;
                            i75 = i24 > 0 ? this.f37073U0 + iM14564d4 + i75 : iM14564d4;
                        }
                        aVar7.m14565a(c10111e13);
                        i73 = i24 + 1;
                        i22 = i79;
                        i28 = i76;
                    }
                    i18 = i28;
                } else {
                    i18 = i28;
                    int i80 = 0;
                    int i81 = 0;
                    int i82 = 0;
                    int i83 = 0;
                    while (i83 < i38) {
                        i80++;
                        C10111e c10111e14 = c10111eArr2[i83];
                        int iM14563c4 = m14563c0(c10111e14, i33);
                        int i84 = i72;
                        if (c10111e14.f36987V[1] == C10111e.b.MATCH_CONSTRAINT) {
                            i81++;
                        }
                        int i85 = i81;
                        boolean z16 = (i82 == i33 || (this.f37074V0 + i82) + iM14563c4 > i33) && aVar7.f37087b != null;
                        if (!z16 && i83 > 0 && (i23 = this.f37078Z0) > 0 && i80 > i23) {
                            z16 = true;
                        }
                        if (z16) {
                            i72 = i84;
                            aVar7 = new a(i72, this.f36976K, this.f36977L, this.f36978M, this.f36979N, i33);
                            aVar7.f37099n = i83;
                            arrayList.add(aVar7);
                            i82 = iM14563c4;
                            i80 = 1;
                        } else {
                            i72 = i84;
                            i82 = i83 > 0 ? this.f37074V0 + iM14563c4 + i82 : iM14563c4;
                        }
                        aVar7.m14565a(c10111e14);
                        i83++;
                        i81 = i85;
                    }
                    i22 = i81;
                }
                int size2 = arrayList.size();
                int i86 = this.f37115B0;
                int i87 = this.f37122x0;
                int i88 = this.f37116C0;
                int i89 = this.f37123y0;
                C10111e.b[] bVarArr2 = this.f36987V;
                C10111e.b bVar5 = bVarArr2[0];
                C10111e.b bVar6 = C10111e.b.WRAP_CONTENT;
                boolean z17 = bVar5 == bVar6 || bVarArr2[1] == bVar6;
                if (i22 > 0 && z17) {
                    for (int i90 = 0; i90 < size2; i90++) {
                        a aVar8 = arrayList.get(i90);
                        if (i72 == 0) {
                            aVar8.m14569e(i33 - aVar8.m14568d());
                        } else {
                            aVar8.m14569e(i33 - aVar8.m14567c());
                        }
                    }
                }
                int i91 = i86;
                int i92 = i87;
                int i93 = i88;
                int i94 = i89;
                C10110d c10110d11 = c10110d2;
                C10110d c10110d12 = c10110d;
                int iMax3 = 0;
                int i95 = 0;
                C10110d c10110d13 = c10110d3;
                C10110d c10110d14 = c10110d4;
                for (int i96 = 0; i96 < size2; i96++) {
                    a aVar9 = arrayList.get(i96);
                    if (i72 == 0) {
                        if (i96 < size2 - 1) {
                            c10110d14 = arrayList.get(i96 + 1).f37087b.f36977L;
                            i94 = 0;
                        } else {
                            i94 = this.f37123y0;
                            c10110d14 = c10110d4;
                        }
                        C10110d c10110d15 = aVar9.f37087b.f36979N;
                        aVar9.m14570f(i72, c10110d11, c10110d12, c10110d13, c10110d14, i91, i92, i93, i94, i33);
                        iMax3 = Math.max(iMax3, aVar9.m14568d());
                        int iM14567c2 = aVar9.m14567c() + i95;
                        if (i96 > 0) {
                            iM14567c2 += this.f37074V0;
                        }
                        i95 = iM14567c2;
                        c10110d12 = c10110d15;
                        i92 = 0;
                    } else {
                        if (i96 < size2 - 1) {
                            c10110d13 = arrayList.get(i96 + 1).f37087b.f36976K;
                            i93 = 0;
                        } else {
                            i93 = this.f37116C0;
                            c10110d13 = c10110d3;
                        }
                        C10110d c10110d16 = aVar9.f37087b.f36978M;
                        aVar9.m14570f(i72, c10110d11, c10110d12, c10110d13, c10110d14, i91, i92, i93, i94, i33);
                        int iM14568d2 = aVar9.m14568d() + iMax3;
                        int iMax4 = Math.max(i95, aVar9.m14567c());
                        if (i96 > 0) {
                            iM14568d2 += this.f37073U0;
                        }
                        i95 = iMax4;
                        iMax3 = iM14568d2;
                        c10110d11 = c10110d16;
                        i91 = 0;
                    }
                }
                iArr[0] = iMax3;
                iArr[1] = i95;
            }
        }
        c10 = 1;
        iMin = iArr[i36] + i17 + i18;
        iMin2 = iArr[c10] + i15 + i16;
        if (i10 == 1073741824) {
            iMin = i11;
        } else if (i10 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i11);
        } else if (i10 != 0) {
            iMin = i36;
        }
        if (i12 == 1073741824) {
            iMin2 = i13;
        } else if (i12 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i13);
        } else if (i12 != 0) {
            iMin2 = i36;
        }
        this.f37118E0 = iMin;
        this.f37119F0 = iMin2;
        m14535W(iMin);
        m14530R(iMin2);
        if (this.f37112w0 > 0) {
            z10 = c10;
        } else {
            z10 = i36;
        }
        this.f37117D0 = z10;
    }

    /* JADX INFO: renamed from: c0 */
    public final int m14563c0(C10111e c10111e, int i10) {
        C10111e c10111e2;
        if (c10111e == null) {
            return 0;
        }
        if (c10111e.f36987V[1] == C10111e.b.MATCH_CONSTRAINT) {
            int i11 = c10111e.f37030t;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (c10111e.f36966A * i10);
                if (i12 != c10111e.m14547p()) {
                    c10111e.f37004g = true;
                    m14579b0(c10111e, c10111e.f36987V[0], c10111e.m14551v(), C10111e.b.FIXED, i12);
                }
                return i12;
            }
            c10111e2 = c10111e;
            if (i11 == 1) {
                return c10111e2.m14547p();
            }
            if (i11 == 3) {
                return (int) ((c10111e2.m14551v() * c10111e2.f36991Z) + 0.5f);
            }
        } else {
            c10111e2 = c10111e;
        }
        return c10111e2.m14547p();
    }

    /* JADX INFO: renamed from: d0 */
    public final int m14564d0(C10111e c10111e, int i10) {
        C10111e c10111e2;
        if (c10111e == null) {
            return 0;
        }
        if (c10111e.f36987V[0] == C10111e.b.MATCH_CONSTRAINT) {
            int i11 = c10111e.f37028s;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (c10111e.f37036x * i10);
                if (i12 != c10111e.m14551v()) {
                    c10111e.f37004g = true;
                    m14579b0(c10111e, C10111e.b.FIXED, i12, c10111e.f36987V[1], c10111e.m14547p());
                }
                return i12;
            }
            c10111e2 = c10111e;
            if (i11 == 1) {
                return c10111e2.m14551v();
            }
            if (i11 == 3) {
                return (int) ((c10111e2.m14547p() * c10111e2.f36991Z) + 0.5f);
            }
        } else {
            c10111e2 = c10111e;
        }
        return c10111e2.m14551v();
    }

    @Override // p573c2.C10111e
    /* JADX INFO: renamed from: f */
    public final void mo14072f(C7022d c7022d, boolean z10) {
        C10111e c10111e;
        float f10;
        int i10;
        super.mo14072f(c7022d, z10);
        C10111e c10111e2 = this.f36988W;
        boolean z11 = c10111e2 != null && ((C10112f) c10111e2).f37040A0;
        int i11 = this.f37077Y0;
        ArrayList<a> arrayList = this.f37080b1;
        if (i11 != 0) {
            if (i11 == 1) {
                int size = arrayList.size();
                int i12 = 0;
                while (i12 < size) {
                    arrayList.get(i12).m14566b(i12, z11, i12 == size + (-1));
                    i12++;
                }
            } else if (i11 != 2) {
                if (i11 == 3) {
                    int size2 = arrayList.size();
                    int i13 = 0;
                    while (i13 < size2) {
                        arrayList.get(i13).m14566b(i13, z11, i13 == size2 + (-1));
                        i13++;
                    }
                }
            } else if (this.f37083e1 != null && this.f37082d1 != null && this.f37081c1 != null) {
                for (int i14 = 0; i14 < this.f37085g1; i14++) {
                    this.f37084f1[i14].m14523I();
                }
                int[] iArr = this.f37083e1;
                int i15 = iArr[0];
                int i16 = iArr[1];
                float f11 = this.f37067O0;
                C10111e c10111e3 = null;
                int i17 = 0;
                while (i17 < i15) {
                    if (z11) {
                        i10 = (i15 - i17) - 1;
                        f10 = 1.0f - this.f37067O0;
                    } else {
                        f10 = f11;
                        i10 = i17;
                    }
                    C10111e c10111e4 = this.f37082d1[i10];
                    if (c10111e4 != null && c10111e4.f37011j0 != 8) {
                        C10110d c10110d = c10111e4.f36976K;
                        if (i17 == 0) {
                            c10111e4.m14542j(c10110d, this.f36976K, this.f37115B0);
                            c10111e4.f37017m0 = this.f37061I0;
                            c10111e4.f37005g0 = f10;
                        }
                        if (i17 == i15 - 1) {
                            c10111e4.m14542j(c10111e4.f36978M, this.f36978M, this.f37116C0);
                        }
                        if (i17 > 0 && c10111e3 != null) {
                            int i18 = this.f37073U0;
                            C10110d c10110d2 = c10111e3.f36978M;
                            c10111e4.m14542j(c10110d, c10110d2, i18);
                            c10111e3.m14542j(c10110d2, c10110d, 0);
                        }
                        c10111e3 = c10111e4;
                    }
                    i17++;
                    f11 = f10;
                }
                for (int i19 = 0; i19 < i16; i19++) {
                    C10111e c10111e5 = this.f37081c1[i19];
                    if (c10111e5 != null && c10111e5.f37011j0 != 8) {
                        C10110d c10110d3 = c10111e5.f36977L;
                        if (i19 == 0) {
                            c10111e5.m14542j(c10110d3, this.f36977L, this.f37122x0);
                            c10111e5.f37019n0 = this.f37062J0;
                            c10111e5.f37007h0 = this.f37068P0;
                        }
                        if (i19 == i16 - 1) {
                            c10111e5.m14542j(c10111e5.f36979N, this.f36979N, this.f37123y0);
                        }
                        if (i19 > 0 && c10111e3 != null) {
                            int i20 = this.f37074V0;
                            C10110d c10110d4 = c10111e3.f36979N;
                            c10111e5.m14542j(c10110d3, c10110d4, i20);
                            c10111e3.m14542j(c10110d4, c10110d3, 0);
                        }
                        c10111e3 = c10111e5;
                    }
                }
                for (int i21 = 0; i21 < i15; i21++) {
                    for (int i22 = 0; i22 < i16; i22++) {
                        int i23 = (i22 * i15) + i21;
                        if (this.f37079a1 == 1) {
                            i23 = (i21 * i16) + i22;
                        }
                        C10111e[] c10111eArr = this.f37084f1;
                        if (i23 < c10111eArr.length && (c10111e = c10111eArr[i23]) != null && c10111e.f37011j0 != 8) {
                            C10111e c10111e6 = this.f37082d1[i21];
                            C10111e c10111e7 = this.f37081c1[i22];
                            if (c10111e != c10111e6) {
                                c10111e.m14542j(c10111e.f36976K, c10111e6.f36976K, 0);
                                c10111e.m14542j(c10111e.f36978M, c10111e6.f36978M, 0);
                            }
                            if (c10111e != c10111e7) {
                                c10111e.m14542j(c10111e.f36977L, c10111e7.f36977L, 0);
                                c10111e.m14542j(c10111e.f36979N, c10111e7.f36979N, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            arrayList.get(0).m14566b(0, z11, true);
        }
        this.f37117D0 = false;
    }

    @Override // p573c2.C10116j, p573c2.C10111e
    /* JADX INFO: renamed from: k */
    public final void mo14499k(C10111e c10111e, HashMap<C10111e, C10111e> map) {
        super.mo14499k(c10111e, map);
        C10113g c10113g = (C10113g) c10111e;
        this.f37061I0 = c10113g.f37061I0;
        this.f37062J0 = c10113g.f37062J0;
        this.f37063K0 = c10113g.f37063K0;
        this.f37064L0 = c10113g.f37064L0;
        this.f37065M0 = c10113g.f37065M0;
        this.f37066N0 = c10113g.f37066N0;
        this.f37067O0 = c10113g.f37067O0;
        this.f37068P0 = c10113g.f37068P0;
        this.f37069Q0 = c10113g.f37069Q0;
        this.f37070R0 = c10113g.f37070R0;
        this.f37071S0 = c10113g.f37071S0;
        this.f37072T0 = c10113g.f37072T0;
        this.f37073U0 = c10113g.f37073U0;
        this.f37074V0 = c10113g.f37074V0;
        this.f37075W0 = c10113g.f37075W0;
        this.f37076X0 = c10113g.f37076X0;
        this.f37077Y0 = c10113g.f37077Y0;
        this.f37078Z0 = c10113g.f37078Z0;
        this.f37079a1 = c10113g.f37079a1;
    }
}
