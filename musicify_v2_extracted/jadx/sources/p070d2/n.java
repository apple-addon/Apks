package p070d2;

import p048c2.d;
import p048c2.e;
import p048c2.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f56551k;
    public p070d2.a l;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56552a;

        static {
            int[] iArr = new int[p.b.values().length];
            f56552a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56552a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56552a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // p070d2.p, p070d2.d
    public final void a(d dVar) {
        float f10;
        float f11;
        float f12;
        int i10;
        if (a.f56552a[this.f56568j.ordinal()] == 3) {
            e eVar = this.f56560b;
            l(eVar.f36412L, eVar.f36414N, 1);
            return;
        }
        g gVar = this.f56563e;
        if (gVar.f56536c && !gVar.f56543j && this.f56562d == e.b.MATCH_CONSTRAINT) {
            e eVar2 = this.f56560b;
            int i11 = eVar2.f36464t;
            if (i11 == 2) {
                e eVar3 = eVar2.f36423W;
                if (eVar3 != null) {
                    g gVar2 = eVar3.f36435e.f56563e;
                    if (gVar2.f56543j) {
                        gVar.d((int) ((gVar2.f56540g * eVar2.f36401A) + 0.5f));
                    }
                }
            } else if (i11 == 3) {
                g gVar3 = eVar2.f36433d.f56563e;
                if (gVar3.f56543j) {
                    int i12 = eVar2.f36428a0;
                    if (i12 != -1) {
                        if (i12 == 0) {
                            f12 = gVar3.f56540g * eVar2.f36426Z;
                            i10 = (int) (f12 + 0.5f);
                        } else if (i12 != 1) {
                            i10 = 0;
                        } else {
                            f10 = gVar3.f56540g;
                            f11 = eVar2.f36426Z;
                        }
                        gVar.d(i10);
                    } else {
                        f10 = gVar3.f56540g;
                        f11 = eVar2.f36426Z;
                    }
                    f12 = f10 / f11;
                    i10 = (int) (f12 + 0.5f);
                    gVar.d(i10);
                }
            }
        }
        f fVar = this.f56566h;
        if (fVar.f56536c) {
            f fVar2 = this.f56567i;
            if (fVar2.f56536c) {
                if (fVar.f56543j && fVar2.f56543j && gVar.f56543j) {
                    return;
                }
                if (!gVar.f56543j && this.f56562d == e.b.MATCH_CONSTRAINT) {
                    e eVar4 = this.f56560b;
                    if (eVar4.f36462s == 0 && !eVar4.D()) {
                        f fVar3 = (f) fVar.l.get(0);
                        f fVar4 = (f) fVar2.l.get(0);
                        int i13 = fVar3.f56540g + fVar.f56539f;
                        int i14 = fVar4.f56540g + fVar2.f56539f;
                        fVar.d(i13);
                        fVar2.d(i14);
                        gVar.d(i14 - i13);
                        return;
                    }
                }
                if (!gVar.f56543j && this.f56562d == e.b.MATCH_CONSTRAINT && this.f56559a == 1 && fVar.l.size() > 0 && fVar2.l.size() > 0) {
                    f fVar5 = (f) fVar.l.get(0);
                    int i15 = (((f) fVar2.l.get(0)).f56540g + fVar2.f56539f) - (fVar5.f56540g + fVar.f56539f);
                    int i16 = gVar.f56545m;
                    if (i15 < i16) {
                        gVar.d(i15);
                    } else {
                        gVar.d(i16);
                    }
                }
                if (gVar.f56543j && fVar.l.size() > 0 && fVar2.l.size() > 0) {
                    f fVar6 = (f) fVar.l.get(0);
                    f fVar7 = (f) fVar2.l.get(0);
                    int i17 = fVar6.f56540g;
                    int i18 = fVar.f56539f + i17;
                    int i19 = fVar7.f56540g;
                    int i20 = fVar2.f56539f + i19;
                    float f13 = this.f56560b.f36442h0;
                    if (fVar6 == fVar7) {
                        f13 = 0.5f;
                    } else {
                        i17 = i18;
                        i19 = i20;
                    }
                    fVar.d((int) ((((i19 - i17) - gVar.f56540g) * f13) + i17 + 0.5f));
                    fVar2.d(fVar.f56540g + gVar.f56540g);
                }
            }
        }
    }

    @Override // p070d2.p
    public final void d() {
        e eVar;
        e eVar2;
        e eVar3;
        e eVar4;
        e eVar5 = this.f56560b;
        boolean z10 = eVar5.f36427a;
        g gVar = this.f56563e;
        if (z10) {
            gVar.d(eVar5.p());
        }
        boolean z11 = gVar.f56543j;
        f fVar = this.f56567i;
        f fVar2 = this.f56566h;
        if (!z11) {
            e eVar6 = this.f56560b;
            this.f56562d = eVar6.f36422V[1];
            if (eVar6.f36406F) {
                this.l = new p070d2.a(this);
            }
            e.b bVar = this.f56562d;
            if (bVar != e.b.MATCH_CONSTRAINT) {
                if (bVar == e.b.MATCH_PARENT && (eVar4 = this.f56560b.f36423W) != null && eVar4.f36422V[1] == e.b.FIXED) {
                    int iP = (eVar4.p() - this.f56560b.f36412L.e()) - this.f56560b.f36414N.e();
                    p.b(fVar2, eVar4.f36435e.f56566h, this.f56560b.f36412L.e());
                    p.b(fVar, eVar4.f36435e.f56567i, -this.f56560b.f36414N.e());
                    gVar.d(iP);
                    return;
                }
                if (bVar == e.b.FIXED) {
                    gVar.d(this.f56560b.p());
                }
            }
        } else if (this.f56562d == e.b.MATCH_PARENT && (eVar2 = (eVar = this.f56560b).f36423W) != null && eVar2.f36422V[1] == e.b.FIXED) {
            p.b(fVar2, eVar2.f36435e.f56566h, eVar.f36412L.e());
            p.b(fVar, eVar2.f36435e.f56567i, -this.f56560b.f36414N.e());
            return;
        }
        boolean z12 = gVar.f56543j;
        f fVar3 = this.f56551k;
        if (z12) {
            e eVar7 = this.f56560b;
            if (eVar7.f36427a) {
                d[] dVarArr = eVar7.f36419S;
                d dVar = dVarArr[2];
                d dVar2 = dVar.f36397f;
                if (dVar2 != null && dVarArr[3].f36397f != null) {
                    if (eVar7.D()) {
                        fVar2.f56539f = this.f56560b.f36419S[2].e();
                        fVar.f56539f = -this.f56560b.f36419S[3].e();
                    } else {
                        f fVarH = p.h(this.f56560b.f36419S[2]);
                        if (fVarH != null) {
                            p.b(fVar2, fVarH, this.f56560b.f36419S[2].e());
                        }
                        f fVarH2 = p.h(this.f56560b.f36419S[3]);
                        if (fVarH2 != null) {
                            p.b(fVar, fVarH2, -this.f56560b.f36419S[3].e());
                        }
                        fVar2.f56535b = true;
                        fVar.f56535b = true;
                    }
                    e eVar8 = this.f56560b;
                    if (eVar8.f36406F) {
                        p.b(fVar3, fVar2, eVar8.f36434d0);
                        return;
                    }
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = p.h(dVar);
                    if (fVarH3 != null) {
                        p.b(fVar2, fVarH3, this.f56560b.f36419S[2].e());
                        p.b(fVar, fVar2, gVar.f56540g);
                        e eVar9 = this.f56560b;
                        if (eVar9.f36406F) {
                            p.b(fVar3, fVar2, eVar9.f36434d0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                d dVar3 = dVarArr[3];
                if (dVar3.f36397f != null) {
                    f fVarH4 = p.h(dVar3);
                    if (fVarH4 != null) {
                        p.b(fVar, fVarH4, -this.f56560b.f36419S[3].e());
                        p.b(fVar2, fVar, -gVar.f56540g);
                    }
                    e eVar10 = this.f56560b;
                    if (eVar10.f36406F) {
                        p.b(fVar3, fVar2, eVar10.f36434d0);
                        return;
                    }
                    return;
                }
                d dVar4 = dVarArr[4];
                if (dVar4.f36397f != null) {
                    f fVarH5 = p.h(dVar4);
                    if (fVarH5 != null) {
                        p.b(fVar3, fVarH5, 0);
                        p.b(fVar2, fVar3, -this.f56560b.f36434d0);
                        p.b(fVar, fVar2, gVar.f56540g);
                        return;
                    }
                    return;
                }
                if ((eVar7 instanceof i) || eVar7.f36423W == null || eVar7.n(d.a.CENTER).f36397f != null) {
                    return;
                }
                e eVar11 = this.f56560b;
                p.b(fVar2, eVar11.f36423W.f36435e.f56566h, eVar11.x());
                p.b(fVar, fVar2, gVar.f56540g);
                e eVar12 = this.f56560b;
                if (eVar12.f36406F) {
                    p.b(fVar3, fVar2, eVar12.f36434d0);
                    return;
                }
                return;
            }
        }
        if (z12 || this.f56562d != e.b.MATCH_CONSTRAINT) {
            gVar.b(this);
        } else {
            e eVar13 = this.f56560b;
            int i10 = eVar13.f36464t;
            if (i10 == 2) {
                e eVar14 = eVar13.f36423W;
                if (eVar14 != null) {
                    g gVar2 = eVar14.f36435e.f56563e;
                    gVar.l.add(gVar2);
                    gVar2.f56544k.add(gVar);
                    gVar.f56535b = true;
                    gVar.f56544k.add(fVar2);
                    gVar.f56544k.add(fVar);
                }
            } else if (i10 == 3 && !eVar13.D()) {
                e eVar15 = this.f56560b;
                if (eVar15.f36462s != 3) {
                    g gVar3 = eVar15.f36433d.f56563e;
                    gVar.l.add(gVar3);
                    gVar3.f56544k.add(gVar);
                    gVar.f56535b = true;
                    gVar.f56544k.add(fVar2);
                    gVar.f56544k.add(fVar);
                }
            }
        }
        e eVar16 = this.f56560b;
        d[] dVarArr2 = eVar16.f36419S;
        d dVar5 = dVarArr2[2];
        d dVar6 = dVar5.f36397f;
        if (dVar6 != null && dVarArr2[3].f36397f != null) {
            if (eVar16.D()) {
                fVar2.f56539f = this.f56560b.f36419S[2].e();
                fVar.f56539f = -this.f56560b.f36419S[3].e();
            } else {
                f fVarH6 = p.h(this.f56560b.f36419S[2]);
                f fVarH7 = p.h(this.f56560b.f36419S[3]);
                if (fVarH6 != null) {
                    fVarH6.b(this);
                }
                if (fVarH7 != null) {
                    fVarH7.b(this);
                }
                this.f56568j = p.b.CENTER;
            }
            if (this.f56560b.f36406F) {
                c(fVar3, fVar2, 1, this.l);
            }
        } else if (dVar6 != null) {
            f fVarH8 = p.h(dVar5);
            if (fVarH8 != null) {
                p.b(fVar2, fVarH8, this.f56560b.f36419S[2].e());
                c(fVar, fVar2, 1, gVar);
                if (this.f56560b.f36406F) {
                    c(fVar3, fVar2, 1, this.l);
                }
                e.b bVar2 = this.f56562d;
                e.b bVar3 = e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3) {
                    e eVar17 = this.f56560b;
                    if (eVar17.f36426Z > 0.0f) {
                        l lVar = eVar17.f36433d;
                        if (lVar.f56562d == bVar3) {
                            lVar.f56563e.f56544k.add(gVar);
                            gVar.l.add(this.f56560b.f36433d.f56563e);
                            gVar.f56534a = this;
                        }
                    }
                }
            }
        } else {
            d dVar7 = dVarArr2[3];
            if (dVar7.f36397f != null) {
                f fVarH9 = p.h(dVar7);
                if (fVarH9 != null) {
                    p.b(fVar, fVarH9, -this.f56560b.f36419S[3].e());
                    c(fVar2, fVar, -1, gVar);
                    if (this.f56560b.f36406F) {
                        c(fVar3, fVar2, 1, this.l);
                    }
                }
            } else {
                d dVar8 = dVarArr2[4];
                if (dVar8.f36397f != null) {
                    f fVarH10 = p.h(dVar8);
                    if (fVarH10 != null) {
                        p.b(fVar3, fVarH10, 0);
                        c(fVar2, fVar3, -1, this.l);
                        c(fVar, fVar2, 1, gVar);
                    }
                } else if (!(eVar16 instanceof i) && (eVar3 = eVar16.f36423W) != null) {
                    p.b(fVar2, eVar3.f36435e.f56566h, eVar16.x());
                    c(fVar, fVar2, 1, gVar);
                    if (this.f56560b.f36406F) {
                        c(fVar3, fVar2, 1, this.l);
                    }
                    e.b bVar4 = this.f56562d;
                    e.b bVar5 = e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5) {
                        e eVar18 = this.f56560b;
                        if (eVar18.f36426Z > 0.0f) {
                            l lVar2 = eVar18.f36433d;
                            if (lVar2.f56562d == bVar5) {
                                lVar2.f56563e.f56544k.add(gVar);
                                gVar.l.add(this.f56560b.f36433d.f56563e);
                                gVar.f56534a = this;
                            }
                        }
                    }
                }
            }
        }
        if (gVar.l.size() == 0) {
            gVar.f56536c = true;
        }
    }

    @Override // p070d2.p
    public final void e() {
        f fVar = this.f56566h;
        if (fVar.f56543j) {
            this.f56560b.f36432c0 = fVar.f56540g;
        }
    }

    @Override // p070d2.p
    public final void f() {
        this.f56561c = null;
        this.f56566h.c();
        this.f56567i.c();
        this.f56551k.c();
        this.f56563e.c();
        this.f56565g = false;
    }

    @Override // p070d2.p
    public final boolean k() {
        return this.f56562d != e.b.MATCH_CONSTRAINT || this.f56560b.f36464t == 0;
    }

    public final void m() {
        this.f56565g = false;
        f fVar = this.f56566h;
        fVar.c();
        fVar.f56543j = false;
        f fVar2 = this.f56567i;
        fVar2.c();
        fVar2.f56543j = false;
        f fVar3 = this.f56551k;
        fVar3.c();
        fVar3.f56543j = false;
        this.f56563e.f56543j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f56560b.f36449l0;
    }
}
