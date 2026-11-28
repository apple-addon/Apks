package p048c2;

import V1.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import p070d2.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends m {

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public e[] f36517f1;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public int f36494I0 = -1;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public int f36495J0 = -1;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public int f36496K0 = -1;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public int f36497L0 = -1;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public int f36498M0 = -1;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public int f36499N0 = -1;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public float f36500O0 = 0.5f;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public float f36501P0 = 0.5f;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public float f36502Q0 = 0.5f;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public float f36503R0 = 0.5f;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public float f36504S0 = 0.5f;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public float f36505T0 = 0.5f;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public int f36506U0 = 0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public int f36507V0 = 0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public int f36508W0 = 2;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public int f36509X0 = 2;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public int f36510Y0 = 0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public int f36511Z0 = -1;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public int f36512a1 = 0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public final ArrayList<a> f36513b1 = new ArrayList<>();

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public e[] f36514c1 = null;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public e[] f36515d1 = null;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public int[] f36516e1 = null;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public int f36518g1 = 0;

    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36519a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public d f36522d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public d f36523e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public d f36524f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public d f36525g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f36526h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f36527i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f36528j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f36529k;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f36534q;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e f36520b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f36521c = 0;
        public int l = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f36530m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f36531n = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f36532o = 0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f36533p = 0;

        public a(int i10, d dVar, d dVar2, d dVar3, d dVar4, int i11) {
            this.f36519a = i10;
            this.f36522d = dVar;
            this.f36523e = dVar2;
            this.f36524f = dVar3;
            this.f36525g = dVar4;
            this.f36526h = g.this.f36547B0;
            this.f36527i = g.this.f36554x0;
            this.f36528j = g.this.f36548C0;
            this.f36529k = g.this.f36555y0;
            this.f36534q = i11;
        }

        public final void a(e eVar) {
            int i10 = this.f36519a;
            g gVar = g.this;
            if (i10 == 0) {
                int iD0 = gVar.d0(eVar, this.f36534q);
                if (eVar.f36422V[0] == e.b.MATCH_CONSTRAINT) {
                    this.f36533p++;
                    iD0 = 0;
                }
                this.l = iD0 + (eVar.f36446j0 != 8 ? gVar.f36506U0 : 0) + this.l;
                int iC0 = gVar.c0(eVar, this.f36534q);
                if (this.f36520b == null || this.f36521c < iC0) {
                    this.f36520b = eVar;
                    this.f36521c = iC0;
                    this.f36530m = iC0;
                }
            } else {
                int iD1 = gVar.d0(eVar, this.f36534q);
                int iC1 = gVar.c0(eVar, this.f36534q);
                if (eVar.f36422V[1] == e.b.MATCH_CONSTRAINT) {
                    this.f36533p++;
                    iC1 = 0;
                }
                this.f36530m = iC1 + (eVar.f36446j0 != 8 ? gVar.f36507V0 : 0) + this.f36530m;
                if (this.f36520b == null || this.f36521c < iD1) {
                    this.f36520b = eVar;
                    this.f36521c = iD1;
                    this.l = iD1;
                }
            }
            this.f36532o++;
        }

        public final void b(int i10, boolean z10, boolean z11) {
            g gVar;
            int i11;
            e eVar;
            boolean z12;
            char c10;
            float f10;
            float f11;
            int i12;
            float f12;
            float f13;
            int i13;
            int i14 = this.f36532o;
            int i15 = 0;
            while (true) {
                gVar = g.this;
                if (i15 >= i14 || (i13 = this.f36531n + i15) >= gVar.f36518g1) {
                    break;
                }
                e eVar2 = gVar.f36517f1[i13];
                if (eVar2 != null) {
                    eVar2.I();
                }
                i15++;
            }
            if (i14 == 0 || this.f36520b == null) {
                return;
            }
            boolean z13 = z11 && i10 == 0;
            int i16 = -1;
            int i17 = -1;
            for (int i18 = 0; i18 < i14; i18++) {
                int i19 = this.f36531n + (z10 ? (i14 - 1) - i18 : i18);
                if (i19 >= gVar.f36518g1) {
                    break;
                }
                e eVar3 = gVar.f36517f1[i19];
                if (eVar3 != null && eVar3.f36446j0 == 0) {
                    if (i16 == -1) {
                        i16 = i18;
                    }
                    i17 = i18;
                }
            }
            if (this.f36519a != 0) {
                boolean z14 = z13;
                e eVar4 = this.f36520b;
                eVar4.f36451m0 = gVar.f36494I0;
                int i20 = this.f36526h;
                if (i10 > 0) {
                    i20 += gVar.f36506U0;
                }
                d dVar = eVar4.f36411K;
                d dVar2 = eVar4.f36413M;
                if (z10) {
                    dVar2.a(this.f36524f, i20);
                    if (z11) {
                        dVar.a(this.f36522d, this.f36528j);
                    }
                    if (i10 > 0) {
                        this.f36524f.f36395d.f36411K.a(dVar2, 0);
                    }
                } else {
                    dVar.a(this.f36522d, i20);
                    if (z11) {
                        dVar2.a(this.f36524f, this.f36528j);
                    }
                    if (i10 > 0) {
                        this.f36522d.f36395d.f36413M.a(dVar, 0);
                    }
                }
                e eVar5 = null;
                for (int i21 = 0; i21 < i14; i21++) {
                    int i22 = this.f36531n + i21;
                    if (i22 >= gVar.f36518g1) {
                        return;
                    }
                    e eVar6 = gVar.f36517f1[i22];
                    if (eVar6 != null) {
                        d dVar3 = eVar6.f36412L;
                        if (i21 == 0) {
                            eVar6.j(dVar3, this.f36523e, this.f36527i);
                            int i23 = gVar.f36495J0;
                            float f14 = gVar.f36501P0;
                            if (this.f36531n == 0) {
                                int i24 = gVar.f36497L0;
                                i11 = -1;
                                if (i24 != -1) {
                                    f14 = gVar.f36503R0;
                                }
                                i23 = i24;
                                eVar6.f36453n0 = i23;
                                eVar6.f36442h0 = f14;
                            } else {
                                i11 = -1;
                            }
                            if (z11 && (i24 = gVar.f36499N0) != i11) {
                                f14 = gVar.f36505T0;
                                i23 = i24;
                            }
                            eVar6.f36453n0 = i23;
                            eVar6.f36442h0 = f14;
                        }
                        if (i21 == i14 - 1) {
                            eVar6.j(eVar6.f36414N, this.f36525g, this.f36529k);
                        }
                        if (eVar5 != null) {
                            int i25 = gVar.f36507V0;
                            d dVar4 = eVar5.f36414N;
                            dVar3.a(dVar4, i25);
                            if (i21 == i16) {
                                int i26 = this.f36527i;
                                if (dVar3.h()) {
                                    dVar3.f36399h = i26;
                                }
                            }
                            dVar4.a(dVar3, 0);
                            if (i21 == i17 + 1) {
                                int i27 = this.f36529k;
                                if (dVar4.h()) {
                                    dVar4.f36399h = i27;
                                }
                            }
                        }
                        if (eVar6 != eVar4) {
                            d dVar5 = eVar6.f36413M;
                            d dVar6 = eVar6.f36411K;
                            if (z10) {
                                int i28 = gVar.f36508W0;
                                if (i28 == 0) {
                                    dVar5.a(dVar2, 0);
                                } else if (i28 == 1) {
                                    dVar6.a(dVar, 0);
                                } else if (i28 == 2) {
                                    dVar6.a(dVar, 0);
                                    dVar5.a(dVar2, 0);
                                }
                            } else {
                                int i29 = gVar.f36508W0;
                                if (i29 == 0) {
                                    dVar6.a(dVar, 0);
                                } else if (i29 == 1) {
                                    dVar5.a(dVar2, 0);
                                } else if (i29 == 2) {
                                    if (z14) {
                                        dVar6.a(this.f36522d, this.f36526h);
                                        dVar5.a(this.f36524f, this.f36528j);
                                    } else {
                                        dVar6.a(dVar, 0);
                                        dVar5.a(dVar2, 0);
                                    }
                                }
                            }
                        }
                        eVar5 = eVar6;
                    }
                }
                return;
            }
            e eVar7 = this.f36520b;
            eVar7.f36453n0 = gVar.f36495J0;
            int i30 = this.f36527i;
            if (i10 > 0) {
                i30 += gVar.f36507V0;
            }
            d dVar7 = this.f36523e;
            d dVar8 = eVar7.f36412L;
            dVar8.a(dVar7, i30);
            d dVar9 = eVar7.f36414N;
            if (z11) {
                dVar9.a(this.f36525g, this.f36529k);
            }
            if (i10 > 0) {
                this.f36523e.f36395d.f36414N.a(dVar8, 0);
            }
            if (gVar.f36509X0 != 3 || eVar7.f36406F) {
                eVar = eVar7;
                break;
            }
            int i31 = 0;
            while (true) {
                if (i31 < i14) {
                    int i32 = this.f36531n + (z10 ? (i14 - 1) - i31 : i31);
                    if (i32 < gVar.f36518g1) {
                        eVar = gVar.f36517f1[i32];
                        if (eVar.f36406F) {
                            break;
                        } else {
                            i31++;
                        }
                    }
                }
                eVar = eVar7;
                break;
            }
            int i33 = 0;
            e eVar8 = null;
            while (i33 < i14) {
                int i34 = z10 ? (i14 - 1) - i33 : i33;
                int i35 = this.f36531n + i34;
                if (i35 >= gVar.f36518g1) {
                    return;
                }
                e eVar9 = gVar.f36517f1[i35];
                if (eVar9 == null) {
                    z12 = z13;
                    c10 = 3;
                } else {
                    d dVar10 = eVar9.f36411K;
                    if (i33 == 0) {
                        eVar9.j(dVar10, this.f36522d, this.f36526h);
                    }
                    if (i34 == 0) {
                        int i36 = gVar.f36494I0;
                        if (z10) {
                            f10 = 1.0f;
                            f11 = 1.0f - gVar.f36500O0;
                        } else {
                            f10 = 1.0f;
                            f11 = gVar.f36500O0;
                        }
                        if (this.f36531n == 0) {
                            i12 = gVar.f36496K0;
                            z12 = z13;
                            if (i12 != -1) {
                                if (z10) {
                                    f13 = gVar.f36502Q0;
                                    f11 = f10 - f13;
                                } else {
                                    f12 = gVar.f36502Q0;
                                    f11 = f12;
                                }
                            }
                            eVar9.f36451m0 = i12;
                            eVar9.f36440g0 = f11;
                        } else {
                            z12 = z13;
                        }
                        if (!z11 || (i12 = gVar.f36498M0) == -1) {
                            i12 = i36;
                        } else if (z10) {
                            f13 = gVar.f36504S0;
                            f11 = f10 - f13;
                        } else {
                            f12 = gVar.f36504S0;
                            f11 = f12;
                        }
                        eVar9.f36451m0 = i12;
                        eVar9.f36440g0 = f11;
                    } else {
                        z12 = z13;
                    }
                    if (i33 == i14 - 1) {
                        eVar9.j(eVar9.f36413M, this.f36524f, this.f36528j);
                    }
                    if (eVar8 != null) {
                        int i37 = gVar.f36506U0;
                        d dVar11 = eVar8.f36413M;
                        dVar10.a(dVar11, i37);
                        if (i33 == i16) {
                            int i38 = this.f36526h;
                            if (dVar10.h()) {
                                dVar10.f36399h = i38;
                            }
                        }
                        dVar11.a(dVar10, 0);
                        if (i33 == i17 + 1) {
                            int i39 = this.f36528j;
                            if (dVar11.h()) {
                                dVar11.f36399h = i39;
                            }
                        }
                    }
                    if (eVar9 != eVar7) {
                        int i40 = gVar.f36509X0;
                        c10 = 3;
                        if (i40 == 3 && eVar.f36406F && eVar9 != eVar && eVar9.f36406F) {
                            eVar9.f36415O.a(eVar.f36415O, 0);
                        } else {
                            d dVar12 = eVar9.f36412L;
                            if (i40 != 0) {
                                d dVar13 = eVar9.f36414N;
                                if (i40 == 1) {
                                    dVar13.a(dVar9, 0);
                                } else if (z12) {
                                    dVar12.a(this.f36523e, this.f36527i);
                                    dVar13.a(this.f36525g, this.f36529k);
                                } else {
                                    dVar12.a(dVar8, 0);
                                    dVar13.a(dVar9, 0);
                                }
                            } else {
                                dVar12.a(dVar8, 0);
                            }
                        }
                    } else {
                        c10 = 3;
                    }
                    eVar8 = eVar9;
                }
                i33++;
                z13 = z12;
            }
        }

        public final int c() {
            return this.f36519a == 1 ? this.f36530m - g.this.f36507V0 : this.f36530m;
        }

        public final int d() {
            return this.f36519a == 0 ? this.l - g.this.f36506U0 : this.l;
        }

        public final void e(int i10) {
            int i11 = this.f36533p;
            if (i11 == 0) {
                return;
            }
            int i12 = this.f36532o;
            int i13 = i10 / i11;
            for (int i14 = 0; i14 < i12; i14++) {
                int i15 = this.f36531n;
                int i16 = i15 + i14;
                g gVar = g.this;
                if (i16 >= gVar.f36518g1) {
                    break;
                }
                e eVar = gVar.f36517f1[i15 + i14];
                if (this.f36519a == 0) {
                    if (eVar != null) {
                        e.b[] bVarArr = eVar.f36422V;
                        if (bVarArr[0] == e.b.MATCH_CONSTRAINT && eVar.f36462s == 0) {
                            gVar.b0(eVar, e.b.FIXED, i13, bVarArr[1], eVar.p());
                        }
                    }
                } else if (eVar != null) {
                    e.b[] bVarArr2 = eVar.f36422V;
                    if (bVarArr2[1] == e.b.MATCH_CONSTRAINT && eVar.f36464t == 0) {
                        int i17 = i13;
                        gVar.b0(eVar, bVarArr2[0], eVar.v(), e.b.FIXED, i17);
                        i13 = i17;
                    }
                }
            }
            this.l = 0;
            this.f36530m = 0;
            this.f36520b = null;
            this.f36521c = 0;
            int i18 = this.f36532o;
            for (int i19 = 0; i19 < i18; i19++) {
                int i20 = this.f36531n + i19;
                g gVar2 = g.this;
                if (i20 >= gVar2.f36518g1) {
                    return;
                }
                e eVar2 = gVar2.f36517f1[i20];
                if (this.f36519a == 0) {
                    int iV = eVar2.v();
                    int i21 = gVar2.f36506U0;
                    if (eVar2.f36446j0 == 8) {
                        i21 = 0;
                    }
                    this.l = iV + i21 + this.l;
                    int iC0 = gVar2.c0(eVar2, this.f36534q);
                    if (this.f36520b == null || this.f36521c < iC0) {
                        this.f36520b = eVar2;
                        this.f36521c = iC0;
                        this.f36530m = iC0;
                    }
                } else {
                    int iD0 = gVar2.d0(eVar2, this.f36534q);
                    int iC1 = gVar2.c0(eVar2, this.f36534q);
                    int i22 = gVar2.f36507V0;
                    if (eVar2.f36446j0 == 8) {
                        i22 = 0;
                    }
                    this.f36530m = iC1 + i22 + this.f36530m;
                    if (this.f36520b == null || this.f36521c < iD0) {
                        this.f36520b = eVar2;
                        this.f36521c = iD0;
                        this.l = iD0;
                    }
                }
            }
        }

        public final void f(int i10, d dVar, d dVar2, d dVar3, d dVar4, int i11, int i12, int i13, int i14, int i15) {
            this.f36519a = i10;
            this.f36522d = dVar;
            this.f36523e = dVar2;
            this.f36524f = dVar3;
            this.f36525g = dVar4;
            this.f36526h = i11;
            this.f36527i = i12;
            this.f36528j = i13;
            this.f36529k = i14;
            this.f36534q = i15;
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
    @Override // p048c2.m
    public final void a0(int i10, int i11, int i12, int i13) {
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
        e eVar;
        int i22;
        int i23;
        int i24;
        int i25;
        if (this.f36544w0 > 0) {
            e eVar2 = this.f36423W;
            b.InterfaceC0658b interfaceC0658b = eVar2 != null ? ((f) eVar2).f36493z0 : null;
            if (interfaceC0658b == null) {
                this.f36550E0 = 0;
                this.f36551F0 = 0;
                this.f36549D0 = false;
                return;
            }
            for (int i26 = 0; i26 < this.f36544w0; i26++) {
                e eVar3 = this.f36543v0[i26];
                if (eVar3 != null && !(eVar3 instanceof h)) {
                    e.b bVarO = eVar3.o(0);
                    e.b bVarO2 = eVar3.o(1);
                    e.b bVar = e.b.MATCH_CONSTRAINT;
                    if (bVarO != bVar || eVar3.f36462s == 1 || bVarO2 != bVar || eVar3.f36464t == 1) {
                        if (bVarO == bVar) {
                            bVarO = e.b.WRAP_CONTENT;
                        }
                        if (bVarO2 == bVar) {
                            bVarO2 = e.b.WRAP_CONTENT;
                        }
                        b.a aVar2 = this.f36552G0;
                        aVar2.f56515a = bVarO;
                        aVar2.f56516b = bVarO2;
                        aVar2.f56517c = eVar3.v();
                        aVar2.f56518d = eVar3.p();
                        interfaceC0658b.b(eVar3, aVar2);
                        eVar3.W(aVar2.f56519e);
                        eVar3.R(aVar2.f56520f);
                        eVar3.N(aVar2.f56521g);
                    }
                }
            }
        }
        int i27 = this.f36547B0;
        int i28 = this.f36548C0;
        int i29 = this.f36554x0;
        int i30 = this.f36555y0;
        int[] iArr2 = new int[2];
        int i31 = (i11 - i27) - i28;
        int i32 = this.f36512a1;
        if (i32 == 1) {
            i31 = (i13 - i29) - i30;
        }
        int i33 = i31;
        if (i32 == 0) {
            if (this.f36494I0 == -1) {
                this.f36494I0 = 0;
            }
            if (this.f36495J0 == -1) {
                this.f36495J0 = 0;
            }
        } else {
            if (this.f36494I0 == -1) {
                this.f36494I0 = 0;
            }
            if (this.f36495J0 == -1) {
                this.f36495J0 = 0;
            }
        }
        e[] eVarArr = this.f36543v0;
        int i34 = 0;
        int i35 = 0;
        int i36 = 0;
        while (true) {
            i14 = this.f36544w0;
            if (i34 >= i14) {
                break;
            }
            if (this.f36543v0[i34].f36446j0 == 8) {
                i35++;
            }
            i34++;
        }
        if (i35 > 0) {
            eVarArr = new e[i14 - i35];
            i14 = 0;
            for (int i37 = 0; i37 < this.f36544w0; i37++) {
                e eVar4 = this.f36543v0[i37];
                if (eVar4.f36446j0 != 8) {
                    eVarArr[i14] = eVar4;
                    i14++;
                }
            }
        }
        int i38 = i14;
        e[] eVarArr2 = eVarArr;
        this.f36517f1 = eVarArr2;
        this.f36518g1 = i38;
        int i39 = this.f36510Y0;
        ArrayList<a> arrayList = this.f36513b1;
        if (i39 == 0) {
            i15 = i29;
            i16 = i30;
            iArr = iArr2;
            i17 = i27;
            i18 = i28;
            int i40 = this.f36512a1;
            if (i38 != 0) {
                if (arrayList.size() == 0) {
                    aVar = new a(i40, this.f36411K, this.f36412L, this.f36413M, this.f36414N, i33);
                    arrayList.add(aVar);
                } else {
                    a aVar3 = arrayList.get(0);
                    aVar3.f36521c = 0;
                    aVar3.f36520b = null;
                    aVar3.l = 0;
                    aVar3.f36530m = 0;
                    aVar3.f36531n = 0;
                    aVar3.f36532o = 0;
                    aVar3.f36533p = 0;
                    aVar3.f(i40, this.f36411K, this.f36412L, this.f36413M, this.f36414N, this.f36547B0, this.f36554x0, this.f36548C0, this.f36555y0, i33);
                    aVar = aVar3;
                }
                for (int i41 = 0; i41 < i38; i41++) {
                    aVar.a(eVarArr2[i41]);
                }
                i36 = 0;
                iArr[0] = aVar.d();
                c10 = 1;
                iArr[1] = aVar.c();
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
            this.f36550E0 = iMin;
            this.f36551F0 = iMin2;
            W(iMin);
            R(iMin2);
            if (this.f36544w0 > 0) {
                z10 = c10;
            } else {
                z10 = i36;
            }
            this.f36549D0 = z10;
        }
        d dVar = this.f36412L;
        d dVar2 = this.f36411K;
        i17 = i27;
        d dVar3 = this.f36413M;
        d dVar4 = this.f36414N;
        if (i39 == 1) {
            i16 = i30;
            iArr = iArr2;
            i18 = i28;
            i15 = i29;
            int i42 = this.f36512a1;
            if (i38 != 0) {
                arrayList.clear();
                a aVar4 = new a(i42, this.f36411K, this.f36412L, this.f36413M, this.f36414N, i33);
                arrayList.add(aVar4);
                if (i42 == 0) {
                    i19 = 0;
                    int i43 = 0;
                    int i44 = 0;
                    while (i44 < i38) {
                        e eVar5 = eVarArr2[i44];
                        int iD0 = d0(eVar5, i33);
                        if (eVar5.f36422V[0] == e.b.MATCH_CONSTRAINT) {
                            i19++;
                        }
                        int i45 = i19;
                        boolean z11 = (i43 == i33 || (this.f36506U0 + i43) + iD0 > i33) && aVar4.f36520b != null;
                        if (!z11 && i44 > 0 && (i21 = this.f36511Z0) > 0 && i44 % i21 == 0) {
                            z11 = true;
                        }
                        if (z11) {
                            aVar4 = new a(i42, this.f36411K, this.f36412L, this.f36413M, this.f36414N, i33);
                            aVar4.f36531n = i44;
                            arrayList.add(aVar4);
                        } else {
                            if (i44 > 0) {
                                i43 = this.f36506U0 + iD0 + i43;
                            }
                            aVar4.a(eVar5);
                            i44++;
                            i19 = i45;
                        }
                        i43 = iD0;
                        aVar4.a(eVar5);
                        i44++;
                        i19 = i45;
                    }
                } else {
                    i19 = 0;
                    int i46 = 0;
                    int i47 = 0;
                    while (i47 < i38) {
                        e eVar6 = eVarArr2[i47];
                        int iC0 = c0(eVar6, i33);
                        if (eVar6.f36422V[1] == e.b.MATCH_CONSTRAINT) {
                            i19++;
                        }
                        int i48 = i19;
                        boolean z12 = (i46 == i33 || (this.f36507V0 + i46) + iC0 > i33) && aVar4.f36520b != null;
                        if (!z12 && i47 > 0 && (i20 = this.f36511Z0) > 0 && i47 % i20 == 0) {
                            z12 = true;
                        }
                        if (z12) {
                            aVar4 = new a(i42, this.f36411K, this.f36412L, this.f36413M, this.f36414N, i33);
                            aVar4.f36531n = i47;
                            arrayList.add(aVar4);
                        } else {
                            if (i47 > 0) {
                                i46 = this.f36507V0 + iC0 + i46;
                            }
                            aVar4.a(eVar6);
                            i47++;
                            i19 = i48;
                        }
                        i46 = iC0;
                        aVar4.a(eVar6);
                        i47++;
                        i19 = i48;
                    }
                }
                int size = arrayList.size();
                int i49 = this.f36547B0;
                int i50 = this.f36554x0;
                int i51 = this.f36548C0;
                int i52 = this.f36555y0;
                e.b[] bVarArr = this.f36422V;
                e.b bVar2 = bVarArr[0];
                e.b bVar3 = e.b.WRAP_CONTENT;
                boolean z13 = bVar2 == bVar3 || bVarArr[1] == bVar3;
                if (i19 > 0 && z13) {
                    for (int i53 = 0; i53 < size; i53++) {
                        a aVar5 = arrayList.get(i53);
                        if (i42 == 0) {
                            aVar5.e(i33 - aVar5.d());
                        } else {
                            aVar5.e(i33 - aVar5.c());
                        }
                    }
                }
                int i54 = i49;
                int i55 = i50;
                int i56 = i51;
                int i57 = i52;
                d dVar5 = dVar2;
                d dVar6 = dVar;
                int iMax = 0;
                int i58 = 0;
                d dVar7 = dVar3;
                d dVar8 = dVar4;
                for (int i59 = 0; i59 < size; i59++) {
                    a aVar6 = arrayList.get(i59);
                    if (i42 == 0) {
                        if (i59 < size - 1) {
                            dVar8 = arrayList.get(i59 + 1).f36520b.f36412L;
                            i57 = 0;
                        } else {
                            i57 = this.f36555y0;
                            dVar8 = dVar4;
                        }
                        d dVar9 = aVar6.f36520b.f36414N;
                        aVar6.f(i42, dVar5, dVar6, dVar7, dVar8, i54, i55, i56, i57, i33);
                        iMax = Math.max(iMax, aVar6.d());
                        int iC = aVar6.c() + i58;
                        if (i59 > 0) {
                            iC += this.f36507V0;
                        }
                        i58 = iC;
                        dVar6 = dVar9;
                        i55 = 0;
                    } else {
                        if (i59 < size - 1) {
                            dVar7 = arrayList.get(i59 + 1).f36520b.f36411K;
                            i56 = 0;
                        } else {
                            i56 = this.f36548C0;
                            dVar7 = dVar3;
                        }
                        d dVar10 = aVar6.f36520b.f36413M;
                        aVar6.f(i42, dVar5, dVar6, dVar7, dVar8, i54, i55, i56, i57, i33);
                        int iD = aVar6.d() + iMax;
                        int iMax2 = Math.max(i58, aVar6.c());
                        if (i59 > 0) {
                            iD += this.f36506U0;
                        }
                        i58 = iMax2;
                        iMax = iD;
                        dVar5 = dVar10;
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
            int i60 = this.f36512a1;
            if (i60 == 0) {
                int i61 = this.f36511Z0;
                if (i61 <= 0) {
                    int i62 = 0;
                    iCeil2 = 0;
                    for (int i63 = 0; i63 < i38; i63++) {
                        if (i63 > 0) {
                            i62 += this.f36506U0;
                        }
                        e eVar7 = eVarArr2[i63];
                        if (eVar7 != null) {
                            int iD1 = d0(eVar7, i33) + i62;
                            if (iD1 > i33) {
                                break;
                            }
                            iCeil2++;
                            i62 = iD1;
                        }
                    }
                } else {
                    iCeil2 = i61;
                }
                iCeil = 0;
            } else {
                iCeil = this.f36511Z0;
                if (iCeil <= 0) {
                    int i64 = 0;
                    int i65 = 0;
                    for (int i66 = 0; i66 < i38; i66++) {
                        if (i66 > 0) {
                            i64 += this.f36507V0;
                        }
                        e eVar8 = eVarArr2[i66];
                        if (eVar8 != null) {
                            int iC1 = c0(eVar8, i33) + i64;
                            if (iC1 > i33) {
                                break;
                            }
                            i65++;
                            i64 = iC1;
                        }
                    }
                    iCeil = i65;
                }
                iCeil2 = 0;
            }
            if (this.f36516e1 == null) {
                this.f36516e1 = new int[2];
            }
            boolean z14 = (iCeil == 0 && i60 == 1) || (iCeil2 == 0 && i60 == 0);
            while (!z14) {
                if (i60 == 0) {
                    iCeil = (int) Math.ceil(i38 / iCeil2);
                } else {
                    iCeil2 = (int) Math.ceil(i38 / iCeil);
                }
                e[] eVarArr3 = this.f36515d1;
                if (eVarArr3 == null || eVarArr3.length < iCeil2) {
                    obj = null;
                    this.f36515d1 = new e[iCeil2];
                } else {
                    obj = null;
                    Arrays.fill(eVarArr3, (Object) null);
                }
                e[] eVarArr4 = this.f36514c1;
                if (eVarArr4 == null || eVarArr4.length < iCeil) {
                    this.f36514c1 = new e[iCeil];
                } else {
                    Arrays.fill(eVarArr4, obj);
                }
                for (int i67 = 0; i67 < iCeil2; i67++) {
                    for (int i68 = 0; i68 < iCeil; i68++) {
                        int i69 = (i68 * iCeil2) + i67;
                        if (i60 == 1) {
                            i69 = (i67 * iCeil) + i68;
                        }
                        if (i69 < eVarArr2.length && (eVar = eVarArr2[i69]) != null) {
                            int iD2 = d0(eVar, i33);
                            e eVar9 = this.f36515d1[i67];
                            if (eVar9 == null || eVar9.v() < iD2) {
                                this.f36515d1[i67] = eVar;
                            }
                            int iC2 = c0(eVar, i33);
                            e eVar10 = this.f36514c1[i68];
                            if (eVar10 == null || eVar10.p() < iC2) {
                                this.f36514c1[i68] = eVar;
                            }
                        }
                    }
                }
                int iD3 = 0;
                for (int i70 = 0; i70 < iCeil2; i70++) {
                    e eVar11 = this.f36515d1[i70];
                    if (eVar11 != null) {
                        if (i70 > 0) {
                            iD3 += this.f36506U0;
                        }
                        iD3 = d0(eVar11, i33) + iD3;
                    }
                }
                int iC3 = 0;
                for (int i71 = 0; i71 < iCeil; i71++) {
                    e eVar12 = this.f36514c1[i71];
                    if (eVar12 != null) {
                        if (i71 > 0) {
                            iC3 += this.f36507V0;
                        }
                        iC3 = c0(eVar12, i33) + iC3;
                    }
                }
                iArr[0] = iD3;
                iArr[1] = iC3;
                if (i60 == 0) {
                    if (iD3 <= i33 || iCeil2 <= 1) {
                        z14 = true;
                    } else {
                        iCeil2--;
                    }
                } else if (iC3 <= i33 || iCeil <= 1) {
                    z14 = true;
                } else {
                    iCeil--;
                }
            }
            int[] iArr3 = this.f36516e1;
            iArr3[0] = iCeil2;
            iArr3[1] = iCeil;
        } else if (i39 != 3) {
            i16 = i30;
            iArr = iArr2;
            i18 = i28;
            i15 = i29;
        } else {
            int i72 = this.f36512a1;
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
                a aVar7 = new a(i72, this.f36411K, this.f36412L, this.f36413M, this.f36414N, i33);
                arrayList.add(aVar7);
                if (i72 == 0) {
                    int i73 = 0;
                    int i74 = 0;
                    i22 = 0;
                    int i75 = 0;
                    while (i73 < i38) {
                        i74++;
                        int i76 = i28;
                        e eVar13 = eVarArr2[i73];
                        int iD4 = d0(eVar13, i33);
                        int i77 = i72;
                        int i78 = i73;
                        if (eVar13.f36422V[0] == e.b.MATCH_CONSTRAINT) {
                            i22++;
                        }
                        int i79 = i22;
                        boolean z15 = (i75 == i33 || (this.f36506U0 + i75) + iD4 > i33) && aVar7.f36520b != null;
                        if (!z15 && i78 > 0 && (i25 = this.f36511Z0) > 0 && i74 > i25) {
                            z15 = true;
                        }
                        if (z15) {
                            i72 = i77;
                            i24 = i78;
                            aVar7 = new a(i72, this.f36411K, this.f36412L, this.f36413M, this.f36414N, i33);
                            aVar7.f36531n = i24;
                            arrayList.add(aVar7);
                            i75 = iD4;
                            i74 = 1;
                        } else {
                            i72 = i77;
                            i24 = i78;
                            i75 = i24 > 0 ? this.f36506U0 + iD4 + i75 : iD4;
                        }
                        aVar7.a(eVar13);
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
                        e eVar14 = eVarArr2[i83];
                        int iC4 = c0(eVar14, i33);
                        int i84 = i72;
                        if (eVar14.f36422V[1] == e.b.MATCH_CONSTRAINT) {
                            i81++;
                        }
                        int i85 = i81;
                        boolean z16 = (i82 == i33 || (this.f36507V0 + i82) + iC4 > i33) && aVar7.f36520b != null;
                        if (!z16 && i83 > 0 && (i23 = this.f36511Z0) > 0 && i80 > i23) {
                            z16 = true;
                        }
                        if (z16) {
                            i72 = i84;
                            aVar7 = new a(i72, this.f36411K, this.f36412L, this.f36413M, this.f36414N, i33);
                            aVar7.f36531n = i83;
                            arrayList.add(aVar7);
                            i82 = iC4;
                            i80 = 1;
                        } else {
                            i72 = i84;
                            i82 = i83 > 0 ? this.f36507V0 + iC4 + i82 : iC4;
                        }
                        aVar7.a(eVar14);
                        i83++;
                        i81 = i85;
                    }
                    i22 = i81;
                }
                int size2 = arrayList.size();
                int i86 = this.f36547B0;
                int i87 = this.f36554x0;
                int i88 = this.f36548C0;
                int i89 = this.f36555y0;
                e.b[] bVarArr2 = this.f36422V;
                e.b bVar4 = bVarArr2[0];
                e.b bVar5 = e.b.WRAP_CONTENT;
                boolean z17 = bVar4 == bVar5 || bVarArr2[1] == bVar5;
                if (i22 > 0 && z17) {
                    for (int i90 = 0; i90 < size2; i90++) {
                        a aVar8 = arrayList.get(i90);
                        if (i72 == 0) {
                            aVar8.e(i33 - aVar8.d());
                        } else {
                            aVar8.e(i33 - aVar8.c());
                        }
                    }
                }
                int i91 = i86;
                int i92 = i87;
                int i93 = i88;
                int i94 = i89;
                d dVar11 = dVar2;
                d dVar12 = dVar;
                int iMax3 = 0;
                int i95 = 0;
                d dVar13 = dVar3;
                d dVar14 = dVar4;
                for (int i96 = 0; i96 < size2; i96++) {
                    a aVar9 = arrayList.get(i96);
                    if (i72 == 0) {
                        if (i96 < size2 - 1) {
                            dVar14 = arrayList.get(i96 + 1).f36520b.f36412L;
                            i94 = 0;
                        } else {
                            i94 = this.f36555y0;
                            dVar14 = dVar4;
                        }
                        d dVar15 = aVar9.f36520b.f36414N;
                        aVar9.f(i72, dVar11, dVar12, dVar13, dVar14, i91, i92, i93, i94, i33);
                        iMax3 = Math.max(iMax3, aVar9.d());
                        int iC5 = aVar9.c() + i95;
                        if (i96 > 0) {
                            iC5 += this.f36507V0;
                        }
                        i95 = iC5;
                        dVar12 = dVar15;
                        i92 = 0;
                    } else {
                        if (i96 < size2 - 1) {
                            dVar13 = arrayList.get(i96 + 1).f36520b.f36411K;
                            i93 = 0;
                        } else {
                            i93 = this.f36548C0;
                            dVar13 = dVar3;
                        }
                        d dVar16 = aVar9.f36520b.f36413M;
                        aVar9.f(i72, dVar11, dVar12, dVar13, dVar14, i91, i92, i93, i94, i33);
                        int iD5 = aVar9.d() + iMax3;
                        int iMax4 = Math.max(i95, aVar9.c());
                        if (i96 > 0) {
                            iD5 += this.f36506U0;
                        }
                        i95 = iMax4;
                        iMax3 = iD5;
                        dVar11 = dVar16;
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
        this.f36550E0 = iMin;
        this.f36551F0 = iMin2;
        W(iMin);
        R(iMin2);
        if (this.f36544w0 > 0) {
            z10 = c10;
        } else {
            z10 = i36;
        }
        this.f36549D0 = z10;
    }

    public final int c0(e eVar, int i10) {
        e eVar2;
        if (eVar == null) {
            return 0;
        }
        if (eVar.f36422V[1] == e.b.MATCH_CONSTRAINT) {
            int i11 = eVar.f36464t;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (eVar.f36401A * i10);
                if (i12 != eVar.p()) {
                    eVar.f36439g = true;
                    b0(eVar, eVar.f36422V[0], eVar.v(), e.b.FIXED, i12);
                }
                return i12;
            }
            eVar2 = eVar;
            if (i11 == 1) {
                return eVar2.p();
            }
            if (i11 == 3) {
                return (int) ((eVar2.v() * eVar2.f36426Z) + 0.5f);
            }
        } else {
            eVar2 = eVar;
        }
        return eVar2.p();
    }

    public final int d0(e eVar, int i10) {
        e eVar2;
        if (eVar == null) {
            return 0;
        }
        if (eVar.f36422V[0] == e.b.MATCH_CONSTRAINT) {
            int i11 = eVar.f36462s;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (eVar.f36469x * i10);
                if (i12 != eVar.v()) {
                    eVar.f36439g = true;
                    b0(eVar, e.b.FIXED, i12, eVar.f36422V[1], eVar.p());
                }
                return i12;
            }
            eVar2 = eVar;
            if (i11 == 1) {
                return eVar2.v();
            }
            if (i11 == 3) {
                return (int) ((eVar2.p() * eVar2.f36426Z) + 0.5f);
            }
        } else {
            eVar2 = eVar;
        }
        return eVar2.v();
    }

    @Override // p048c2.e
    public final void f(d dVar, boolean z10) {
        e eVar;
        float f10;
        int i10;
        super.f(dVar, z10);
        e eVar2 = this.f36423W;
        boolean z11 = eVar2 != null && ((f) eVar2).f36473A0;
        int i11 = this.f36510Y0;
        ArrayList<a> arrayList = this.f36513b1;
        if (i11 != 0) {
            if (i11 == 1) {
                int size = arrayList.size();
                int i12 = 0;
                while (i12 < size) {
                    arrayList.get(i12).b(i12, z11, i12 == size + (-1));
                    i12++;
                }
            } else if (i11 != 2) {
                if (i11 == 3) {
                    int size2 = arrayList.size();
                    int i13 = 0;
                    while (i13 < size2) {
                        arrayList.get(i13).b(i13, z11, i13 == size2 + (-1));
                        i13++;
                    }
                }
            } else if (this.f36516e1 != null && this.f36515d1 != null && this.f36514c1 != null) {
                for (int i14 = 0; i14 < this.f36518g1; i14++) {
                    this.f36517f1[i14].I();
                }
                int[] iArr = this.f36516e1;
                int i15 = iArr[0];
                int i16 = iArr[1];
                float f11 = this.f36500O0;
                e eVar3 = null;
                int i17 = 0;
                while (i17 < i15) {
                    if (z11) {
                        i10 = (i15 - i17) - 1;
                        f10 = 1.0f - this.f36500O0;
                    } else {
                        f10 = f11;
                        i10 = i17;
                    }
                    e eVar4 = this.f36515d1[i10];
                    if (eVar4 != null && eVar4.f36446j0 != 8) {
                        d dVar2 = eVar4.f36411K;
                        if (i17 == 0) {
                            eVar4.j(dVar2, this.f36411K, this.f36547B0);
                            eVar4.f36451m0 = this.f36494I0;
                            eVar4.f36440g0 = f10;
                        }
                        if (i17 == i15 - 1) {
                            eVar4.j(eVar4.f36413M, this.f36413M, this.f36548C0);
                        }
                        if (i17 > 0 && eVar3 != null) {
                            int i18 = this.f36506U0;
                            d dVar3 = eVar3.f36413M;
                            eVar4.j(dVar2, dVar3, i18);
                            eVar3.j(dVar3, dVar2, 0);
                        }
                        eVar3 = eVar4;
                    }
                    i17++;
                    f11 = f10;
                }
                for (int i19 = 0; i19 < i16; i19++) {
                    e eVar5 = this.f36514c1[i19];
                    if (eVar5 != null && eVar5.f36446j0 != 8) {
                        d dVar4 = eVar5.f36412L;
                        if (i19 == 0) {
                            eVar5.j(dVar4, this.f36412L, this.f36554x0);
                            eVar5.f36453n0 = this.f36495J0;
                            eVar5.f36442h0 = this.f36501P0;
                        }
                        if (i19 == i16 - 1) {
                            eVar5.j(eVar5.f36414N, this.f36414N, this.f36555y0);
                        }
                        if (i19 > 0 && eVar3 != null) {
                            int i20 = this.f36507V0;
                            d dVar5 = eVar3.f36414N;
                            eVar5.j(dVar4, dVar5, i20);
                            eVar3.j(dVar5, dVar4, 0);
                        }
                        eVar3 = eVar5;
                    }
                }
                for (int i21 = 0; i21 < i15; i21++) {
                    for (int i22 = 0; i22 < i16; i22++) {
                        int i23 = (i22 * i15) + i21;
                        if (this.f36512a1 == 1) {
                            i23 = (i21 * i16) + i22;
                        }
                        e[] eVarArr = this.f36517f1;
                        if (i23 < eVarArr.length && (eVar = eVarArr[i23]) != null && eVar.f36446j0 != 8) {
                            e eVar6 = this.f36515d1[i21];
                            e eVar7 = this.f36514c1[i22];
                            if (eVar != eVar6) {
                                eVar.j(eVar.f36411K, eVar6.f36411K, 0);
                                eVar.j(eVar.f36413M, eVar6.f36413M, 0);
                            }
                            if (eVar != eVar7) {
                                eVar.j(eVar.f36412L, eVar7.f36412L, 0);
                                eVar.j(eVar.f36414N, eVar7.f36414N, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            arrayList.get(0).b(0, z11, true);
        }
        this.f36549D0 = false;
    }

    @Override // p048c2.j, p048c2.e
    public final void k(e eVar, HashMap<e, e> map) {
        super.k(eVar, map);
        g gVar = (g) eVar;
        this.f36494I0 = gVar.f36494I0;
        this.f36495J0 = gVar.f36495J0;
        this.f36496K0 = gVar.f36496K0;
        this.f36497L0 = gVar.f36497L0;
        this.f36498M0 = gVar.f36498M0;
        this.f36499N0 = gVar.f36499N0;
        this.f36500O0 = gVar.f36500O0;
        this.f36501P0 = gVar.f36501P0;
        this.f36502Q0 = gVar.f36502Q0;
        this.f36503R0 = gVar.f36503R0;
        this.f36504S0 = gVar.f36504S0;
        this.f36505T0 = gVar.f36505T0;
        this.f36506U0 = gVar.f36506U0;
        this.f36507V0 = gVar.f36507V0;
        this.f36508W0 = gVar.f36508W0;
        this.f36509X0 = gVar.f36509X0;
        this.f36510Y0 = gVar.f36510Y0;
        this.f36511Z0 = gVar.f36511Z0;
        this.f36512a1 = gVar.f36512a1;
    }
}
