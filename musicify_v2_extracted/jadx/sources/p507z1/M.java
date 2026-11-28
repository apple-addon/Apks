package p507z1;

import C3.C0984b;
import D1.f;
import D1.n;
import D1.o;
import D1.p;
import K1.a;
import K1.b;
import K1.c;
import K1.i;
import K1.k;
import K1.l;
import O1.q;
import O1.r;
import V0.AbstractC2555v;
import V0.C2558y;
import V0.d0;
import V0.e0;
import V0.i0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f86296a = q.k(14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f86297b = q.k(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f86298c = C2558y.f23310h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f86299d;

    static {
        long j10 = C2558y.f23304b;
        f86299d = j10 != 16 ? new c(j10) : k.a.f9880a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015c  */
    /* JADX WARN: Code duplicated, block: B:101:0x015f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0163  */
    /* JADX WARN: Code duplicated, block: B:104:0x0166  */
    /* JADX WARN: Code duplicated, block: B:106:0x016a  */
    /* JADX WARN: Code duplicated, block: B:107:0x016d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0170  */
    /* JADX WARN: Code duplicated, block: B:111:0x0175  */
    /* JADX WARN: Code duplicated, block: B:114:0x017e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0182  */
    /* JADX WARN: Code duplicated, block: B:118:0x0187  */
    /* JADX WARN: Code duplicated, block: B:119:0x018a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0190  */
    /* JADX WARN: Code duplicated, block: B:123:0x0193  */
    /* JADX WARN: Code duplicated, block: B:126:0x0199  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:129:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:132:0x01af  */
    /* JADX WARN: Code duplicated, block: B:135:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:83:0x0118  */
    /* JADX WARN: Code duplicated, block: B:85:0x011c  */
    /* JADX WARN: Code duplicated, block: B:87:0x012b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0131  */
    /* JADX WARN: Code duplicated, block: B:90:0x0137  */
    /* JADX WARN: Code duplicated, block: B:91:0x0140  */
    /* JADX WARN: Code duplicated, block: B:93:0x0146  */
    /* JADX WARN: Code duplicated, block: B:95:0x014a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0157  */
    public static final L a(L l, long j10, AbstractC2555v abstractC2555v, float f10, long j11, p pVar, n nVar, o oVar, f fVar, String str, long j12, a aVar, l lVar, G1.c cVar, long j13, i iVar, e0 e0Var, C c10, X0.f fVar2) {
        a aVar2;
        e0 e0Var2;
        C c11;
        X0.f fVar3;
        k cVar2;
        long j14;
        p pVar2;
        n nVar2;
        l lVar2;
        G1.c cVar3;
        long j15;
        i iVar2;
        C c12;
        long jK;
        o oVar2 = oVar;
        f fVar4 = fVar;
        String str2 = str;
        long j16 = j12;
        r[] rVarArr = O1.p.f14408b;
        long j17 = j11 & 1095216660480L;
        if (((j17 == 0) || O1.p.a(j11, l.f86282b)) && ((abstractC2555v != null || j10 == 16 || C2558y.c(j10, l.f86281a.a())) && ((nVar == null || nVar.equals(l.f86284d)) && ((pVar == null || pVar.equals(l.f86283c)) && ((fVar4 == null || fVar4 == l.f86286f) && (((j16 & 1095216660480L) == 0 || O1.p.a(j16, l.f86288h)) && ((iVar == null || iVar.equals(l.f86292m)) && kotlin.jvm.internal.l.c(abstractC2555v, l.f86281a.d()) && ((abstractC2555v == null || f10 == l.f86281a.getAlpha()) && ((oVar2 == null || oVar2.equals(l.f86285e)) && (str2 == null || str2.equals(l.f86287g))))))))))) {
            if (aVar != null) {
                aVar2 = aVar;
                if (aVar2.equals(l.f86289i)) {
                }
                cVar2 = k.a.f9880a;
                if (abstractC2555v != null) {
                    if (abstractC2555v instanceof i0) {
                        jK = C0984b.k(((i0) abstractC2555v).f23277a, f10);
                        if (jK != 16) {
                            cVar2 = new c(jK);
                        }
                    } else {
                        if (!(abstractC2555v instanceof d0)) {
                            throw new p020ai.n();
                        }
                        cVar2 = new b((d0) abstractC2555v, f10);
                    }
                } else if (j10 != 16) {
                    cVar2 = new c(j10);
                }
                k kVarC = l.f86281a.c(cVar2);
                if (fVar4 == null) {
                    fVar4 = l.f86286f;
                }
                if (j17 == 0) {
                    j14 = l.f86282b;
                } else {
                    j14 = j11;
                }
                if (pVar == null) {
                    pVar2 = l.f86283c;
                } else {
                    pVar2 = pVar;
                }
                if (nVar == null) {
                    nVar2 = l.f86284d;
                } else {
                    nVar2 = nVar;
                }
                if (oVar2 == null) {
                    oVar2 = l.f86285e;
                }
                if (str2 == null) {
                    str2 = l.f86287g;
                }
                if ((j16 & 1095216660480L) == 0) {
                    j16 = l.f86288h;
                }
                if (aVar2 == null) {
                    aVar2 = l.f86289i;
                }
                if (lVar == null) {
                    lVar2 = l.f86290j;
                } else {
                    lVar2 = lVar;
                }
                if (cVar == null) {
                    cVar3 = l.f86291k;
                } else {
                    cVar3 = cVar;
                }
                if (j13 != 16) {
                    j15 = j13;
                } else {
                    j15 = l.l;
                }
                if (iVar == null) {
                    iVar2 = l.f86292m;
                } else {
                    iVar2 = iVar;
                }
                if (e0Var2 == null) {
                    e0Var2 = l.f86293n;
                }
                long j18 = j15;
                c12 = l.f86294o;
                if (c12 == null) {
                    c12 = c11;
                }
                if (fVar3 == null) {
                    fVar3 = l.f86295p;
                }
                return new L(kVarC, j14, pVar2, nVar2, oVar2, fVar4, str2, j16, aVar2, lVar2, cVar3, j18, iVar2, e0Var2, c12, fVar3);
            }
            aVar2 = aVar;
            if (lVar == null || lVar.equals(l.f86290j)) {
                if (cVar == null || cVar.equals(l.f86291k)) {
                    if (j13 == 16 || C2558y.c(j13, l.l)) {
                        e0Var2 = e0Var;
                        if (e0Var2 == null || e0Var2.equals(l.f86293n)) {
                            c11 = c10;
                            if (c11 == null || c11.equals(l.f86294o)) {
                                fVar3 = fVar2;
                                if (fVar3 == null || fVar3.equals(l.f86295p)) {
                                    return l;
                                }
                            }
                        }
                        fVar3 = fVar2;
                    }
                    c11 = c10;
                    fVar3 = fVar2;
                }
            }
            cVar2 = k.a.f9880a;
            if (abstractC2555v != null) {
                if (abstractC2555v instanceof i0) {
                    jK = C0984b.k(((i0) abstractC2555v).f23277a, f10);
                    if (jK != 16) {
                        cVar2 = new c(jK);
                    }
                } else {
                    if (!(abstractC2555v instanceof d0)) {
                        throw new p020ai.n();
                    }
                    cVar2 = new b((d0) abstractC2555v, f10);
                }
            } else if (j10 != 16) {
                cVar2 = new c(j10);
            }
            k kVarC2 = l.f86281a.c(cVar2);
            if (fVar4 == null) {
                fVar4 = l.f86286f;
            }
            if (j17 == 0) {
                j14 = l.f86282b;
            } else {
                j14 = j11;
            }
            if (pVar == null) {
                pVar2 = l.f86283c;
            } else {
                pVar2 = pVar;
            }
            if (nVar == null) {
                nVar2 = l.f86284d;
            } else {
                nVar2 = nVar;
            }
            if (oVar2 == null) {
                oVar2 = l.f86285e;
            }
            if (str2 == null) {
                str2 = l.f86287g;
            }
            if ((j16 & 1095216660480L) == 0) {
                j16 = l.f86288h;
            }
            if (aVar2 == null) {
                aVar2 = l.f86289i;
            }
            if (lVar == null) {
                lVar2 = l.f86290j;
            } else {
                lVar2 = lVar;
            }
            if (cVar == null) {
                cVar3 = l.f86291k;
            } else {
                cVar3 = cVar;
            }
            if (j13 != 16) {
                j15 = j13;
            } else {
                j15 = l.l;
            }
            if (iVar == null) {
                iVar2 = l.f86292m;
            } else {
                iVar2 = iVar;
            }
            if (e0Var2 == null) {
                e0Var2 = l.f86293n;
            }
            long j19 = j15;
            c12 = l.f86294o;
            if (c12 == null) {
                c12 = c11;
            }
            if (fVar3 == null) {
                fVar3 = l.f86295p;
            }
            return new L(kVarC2, j14, pVar2, nVar2, oVar2, fVar4, str2, j16, aVar2, lVar2, cVar3, j19, iVar2, e0Var2, c12, fVar3);
        }
        aVar2 = aVar;
        e0Var2 = e0Var;
        c11 = c10;
        fVar3 = fVar2;
        cVar2 = k.a.f9880a;
        if (abstractC2555v != null) {
            if (abstractC2555v instanceof i0) {
                jK = C0984b.k(((i0) abstractC2555v).f23277a, f10);
                if (jK != 16) {
                    cVar2 = new c(jK);
                }
            } else {
                if (!(abstractC2555v instanceof d0)) {
                    throw new p020ai.n();
                }
                cVar2 = new b((d0) abstractC2555v, f10);
            }
        } else if (j10 != 16) {
            cVar2 = new c(j10);
        }
        k kVarC3 = l.f86281a.c(cVar2);
        if (fVar4 == null) {
            fVar4 = l.f86286f;
        }
        if (j17 == 0) {
            j14 = l.f86282b;
        } else {
            j14 = j11;
        }
        if (pVar == null) {
            pVar2 = l.f86283c;
        } else {
            pVar2 = pVar;
        }
        if (nVar == null) {
            nVar2 = l.f86284d;
        } else {
            nVar2 = nVar;
        }
        if (oVar2 == null) {
            oVar2 = l.f86285e;
        }
        if (str2 == null) {
            str2 = l.f86287g;
        }
        if ((j16 & 1095216660480L) == 0) {
            j16 = l.f86288h;
        }
        if (aVar2 == null) {
            aVar2 = l.f86289i;
        }
        if (lVar == null) {
            lVar2 = l.f86290j;
        } else {
            lVar2 = lVar;
        }
        if (cVar == null) {
            cVar3 = l.f86291k;
        } else {
            cVar3 = cVar;
        }
        if (j13 != 16) {
            j15 = j13;
        } else {
            j15 = l.l;
        }
        if (iVar == null) {
            iVar2 = l.f86292m;
        } else {
            iVar2 = iVar;
        }
        if (e0Var2 == null) {
            e0Var2 = l.f86293n;
        }
        long j110 = j15;
        c12 = l.f86294o;
        if (c12 == null) {
            c12 = c11;
        }
        if (fVar3 == null) {
            fVar3 = l.f86295p;
        }
        return new L(kVarC3, j14, pVar2, nVar2, oVar2, fVar4, str2, j16, aVar2, lVar2, cVar3, j110, iVar2, e0Var2, c12, fVar3);
    }

    public static final Object b(float f10, Object obj, Object obj2) {
        return ((double) f10) < 0.5d ? obj : obj2;
    }

    public static final long c(long j10, long j11, float f10) {
        r[] rVarArr = O1.p.f14408b;
        long j12 = j10 & 1095216660480L;
        if (j12 != 0) {
            long j13 = 1095216660480L & j11;
            if (j13 != 0) {
                if (j12 == 0 || j13 == 0) {
                    O1.i.a("Cannot perform operation for Unspecified type.");
                }
                if (!r.a(O1.p.b(j10), O1.p.b(j11))) {
                    O1.i.a("Cannot perform operation for " + ((Object) r.b(O1.p.b(j10))) + " and " + ((Object) r.b(O1.p.b(j11))));
                }
                return q.p(j12, q.m(O1.p.c(j10), O1.p.c(j11), f10));
            }
        }
        return ((O1.p) b(f10, new O1.p(j10), new O1.p(j11))).f14410a;
    }
}
