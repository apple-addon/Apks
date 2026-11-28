package Re;

import F.C1093a;
import com.google.android.gms.internal.measurement.C4624j1;
import com.google.android.gms.internal.measurement.C4631k1;
import com.google.android.gms.internal.measurement.C4638l1;
import com.google.android.gms.internal.measurement.Z4;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w4 extends AbstractC1901d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C4624j1 f18181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s4 f18182h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(s4 s4Var, String str, int i10, C4624j1 c4624j1) {
        super(str, i10);
        this.f18182h = s4Var;
        this.f18181g = c4624j1;
    }

    @Override // Re.AbstractC1901d
    public final int a() {
        return this.f18181g.x();
    }

    @Override // Re.AbstractC1901d
    public final boolean f() {
        return this.f18181g.G();
    }

    @Override // Re.AbstractC1901d
    public final boolean g() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x026d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0294  */
    /* JADX WARN: Code duplicated, block: B:108:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:116:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:122:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:127:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:129:0x0304  */
    /* JADX WARN: Code duplicated, block: B:130:0x0315  */
    /* JADX WARN: Code duplicated, block: B:132:0x031b  */
    /* JADX WARN: Code duplicated, block: B:134:0x0323  */
    /* JADX WARN: Code duplicated, block: B:136:0x032d  */
    /* JADX WARN: Code duplicated, block: B:143:0x0342  */
    /* JADX WARN: Code duplicated, block: B:146:0x034c  */
    /* JADX WARN: Code duplicated, block: B:151:0x038a  */
    /* JADX WARN: Code duplicated, block: B:152:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:189:0x0331 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x019f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x022d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x01e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x01fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0210 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x01ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x02b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x027b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x02ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x03bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0275 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x02fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x02ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x02f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x036b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x0350 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0348 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0386 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x0235 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x0235 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0162  */
    /* JADX WARN: Code duplicated, block: B:61:0x0175  */
    /* JADX WARN: Code duplicated, block: B:64:0x0197 A[LOOP:1: B:59:0x016f->B:64:0x0197, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01db  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:86:0x0204  */
    /* JADX WARN: Code duplicated, block: B:91:0x023b  */
    /* JADX WARN: Code duplicated, block: B:96:0x024f  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean h(Long l, Long l10, com.google.android.gms.internal.measurement.J1 j10, long j11, C c10, boolean z10) {
        HashSet hashSet;
        Iterator<E> it;
        C1093a c1093a;
        Iterator<E> it2;
        Iterator<E> it3;
        boolean z11;
        Boolean bool;
        C4631k1 c4631k1;
        boolean z12;
        String strY;
        V v9;
        Boolean boolB;
        Boolean boolE;
        String str;
        C4638l1 c4638l1W;
        Boolean boolE2;
        com.google.android.gms.internal.measurement.L1 l11;
        Long lValueOf;
        Double dValueOf;
        C4631k1 c4631k2;
        Z4.a();
        String str2 = this.f17790a;
        s4 s4Var = this.f18182h;
        boolean zR = s4Var.f18141a.f17595g.r(str2, I.f17303D0);
        C4624j1 c4624j1 = this.f18181g;
        long j12 = c4624j1.F() ? c10.f17199e : j11;
        boolean zQ = s4Var.j().q(2);
        int i10 = this.f17791b;
        boolean z13 = false;
        R0 r10 = s4Var.f18141a;
        if (zQ) {
            C1947m0 c1947m0J = s4Var.j();
            c1947m0J.f17987H.d("Evaluating filter. audience, filter, event", Integer.valueOf(i10), c4624j1.H() ? Integer.valueOf(c4624j1.x()) : null, r10.f17603y.c(c4624j1.B()));
            C1947m0 c1947m0J2 = s4Var.j();
            j4 j4VarH = s4Var.h();
            StringBuilder sbC = G3.f.c("\nevent_filter {\n");
            if (c4624j1.H()) {
                j4.E(0, Integer.valueOf(c4624j1.x()), "filter_id", sbC);
            }
            j4.E(0, j4VarH.f18141a.f17603y.c(c4624j1.B()), "event_name", sbC);
            String strA = j4.A(c4624j1.D(), c4624j1.E(), c4624j1.F());
            if (!strA.isEmpty()) {
                j4.E(0, strA, "filter_type", sbC);
            }
            if (c4624j1.G()) {
                j4.N(sbC, 1, "event_count_filter", c4624j1.A());
            }
            if (c4624j1.t() > 0) {
                sbC.append("  filters {\n");
                Iterator<E> it4 = c4624j1.C().iterator();
                while (it4.hasNext()) {
                    j4VarH.L(sbC, 2, (C4631k1) it4.next());
                }
            }
            j4.F(1, sbC);
            sbC.append("}\n}\n");
            c1947m0J2.f17987H.a(sbC.toString(), "Filter definition");
        }
        if (!c4624j1.H() || c4624j1.x() > 256) {
            C1947m0 c1947m0J3 = s4Var.j();
            c1947m0J3.f17994j.c("Invalid event filter ID. appId, id", C1947m0.m(str2), String.valueOf(c4624j1.H() ? Integer.valueOf(c4624j1.x()) : null));
            return false;
        }
        boolean z14 = c4624j1.D() || c4624j1.E() || c4624j1.F();
        if (z10 && !z14) {
            s4Var.j().f17987H.c("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(i10), c4624j1.H() ? Integer.valueOf(c4624j1.x()) : null);
            return true;
        }
        String strI = j10.I();
        if (c4624j1.G()) {
            Boolean boolB2 = AbstractC1901d.b(j12, c4624j1.A());
            if (boolB2 != null) {
                if (boolB2.booleanValue()) {
                    hashSet = new HashSet();
                    it = c4624j1.C().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            c4631k2 = (C4631k1) it.next();
                            if (c4631k2.y().isEmpty()) {
                                s4Var.j().f17994j.a(r10.f17603y.c(strI), "null or empty param name in filter. event");
                            } else {
                                hashSet.add(c4631k2.y());
                            }
                        } else {
                            c1093a = new C1093a();
                            it2 = j10.J().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    l11 = (com.google.android.gms.internal.measurement.L1) it2.next();
                                    if (!hashSet.contains(l11.J())) {
                                        if (l11.O()) {
                                            String strJ = l11.J();
                                            if (l11.O()) {
                                                lValueOf = Long.valueOf(l11.F());
                                            } else {
                                                lValueOf = null;
                                            }
                                            c1093a.put(strJ, lValueOf);
                                        } else if (l11.M()) {
                                            String strJ2 = l11.J();
                                            if (l11.M()) {
                                                dValueOf = Double.valueOf(l11.t());
                                            } else {
                                                dValueOf = null;
                                            }
                                            c1093a.put(strJ2, dValueOf);
                                        } else if (l11.Q()) {
                                            c1093a.put(l11.J(), l11.K());
                                        } else {
                                            s4Var.j().f17994j.c("Unknown value for param. event, param", r10.f17603y.c(strI), r10.f17603y.f(l11.J()));
                                        }
                                    }
                                } else {
                                    it3 = c4624j1.C().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            c4631k1 = (C4631k1) it3.next();
                                            if (c4631k1.A()) {
                                                z12 = z13;
                                            } else {
                                                z12 = z13;
                                            }
                                            strY = c4631k1.y();
                                            if (strY.isEmpty()) {
                                                s4Var.j().f17994j.a(r10.f17603y.c(strI), "Event has empty param name. event");
                                            } else {
                                                v9 = c1093a.get(strY);
                                                if (v9 instanceof Long) {
                                                    if (c4631k1.B()) {
                                                        boolB = AbstractC1901d.b(((Long) v9).longValue(), c4631k1.w());
                                                        if (boolB == null) {
                                                            if (boolB.booleanValue() == z12) {
                                                                bool = Boolean.FALSE;
                                                            }
                                                        }
                                                    } else {
                                                        s4Var.j().f17994j.c("No number filter for long param. event, param", r10.f17603y.c(strI), r10.f17603y.f(strY));
                                                    }
                                                } else if (v9 instanceof Double) {
                                                    if (c4631k1.B()) {
                                                        double dDoubleValue = ((Double) v9).doubleValue();
                                                        boolE = AbstractC1901d.e(new BigDecimal(dDoubleValue), c4631k1.w(), Math.ulp(dDoubleValue));
                                                        if (boolE == null) {
                                                            if (boolE.booleanValue() == z12) {
                                                                bool = Boolean.FALSE;
                                                            }
                                                        }
                                                    } else {
                                                        s4Var.j().f17994j.c("No number filter for double param. event, param", r10.f17603y.c(strI), r10.f17603y.f(strY));
                                                    }
                                                } else if (v9 instanceof String) {
                                                    if (c4631k1.D()) {
                                                        boolE2 = AbstractC1901d.d((String) v9, c4631k1.x(), s4Var.j());
                                                        z11 = z13;
                                                    } else if (c4631k1.B()) {
                                                        str = (String) v9;
                                                        if (j4.S(str)) {
                                                            c4638l1W = c4631k1.w();
                                                            if (j4.S(str)) {
                                                                z11 = z13;
                                                                boolE2 = AbstractC1901d.e(new BigDecimal(str), c4638l1W, 0.0d);
                                                            } else {
                                                                z11 = z13;
                                                                boolE2 = null;
                                                            }
                                                        } else {
                                                            z11 = z13;
                                                            s4Var.j().f17994j.c("Invalid param value for number filter. event, param", r10.f17603y.c(strI), r10.f17603y.f(strY));
                                                        }
                                                    } else {
                                                        z11 = z13;
                                                        s4Var.j().f17994j.c("No filter for String param. event, param", r10.f17603y.c(strI), r10.f17603y.f(strY));
                                                    }
                                                    if (boolE2 != null) {
                                                        if (boolE2.booleanValue() == z12) {
                                                            bool = Boolean.FALSE;
                                                        } else {
                                                            z13 = z11;
                                                        }
                                                    }
                                                } else {
                                                    z11 = z13;
                                                    if (v9 == 0) {
                                                        s4Var.j().f17987H.c("Missing param for filter. event, param", r10.f17603y.c(strI), r10.f17603y.f(strY));
                                                        bool = Boolean.FALSE;
                                                    } else {
                                                        s4Var.j().f17994j.c("Unknown param type. event, param", r10.f17603y.c(strI), r10.f17603y.f(strY));
                                                    }
                                                }
                                            }
                                        } else {
                                            z11 = z13;
                                            bool = Boolean.TRUE;
                                        }
                                    }
                                }
                            }
                        }
                        z11 = z13;
                    }
                } else {
                    bool = Boolean.FALSE;
                }
                z11 = z13;
            } else {
                z11 = z13;
            }
            bool = null;
        } else {
            hashSet = new HashSet();
            it = c4624j1.C().iterator();
            while (true) {
                if (it.hasNext()) {
                    c4631k2 = (C4631k1) it.next();
                    if (c4631k2.y().isEmpty()) {
                        s4Var.j().f17994j.a(r10.f17603y.c(strI), "null or empty param name in filter. event");
                    } else {
                        hashSet.add(c4631k2.y());
                    }
                } else {
                    c1093a = new C1093a();
                    it2 = j10.J().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            l11 = (com.google.android.gms.internal.measurement.L1) it2.next();
                            if (!hashSet.contains(l11.J())) {
                                if (l11.O()) {
                                    String strJ3 = l11.J();
                                    if (l11.O()) {
                                        lValueOf = Long.valueOf(l11.F());
                                    } else {
                                        lValueOf = null;
                                    }
                                    c1093a.put(strJ3, lValueOf);
                                } else if (l11.M()) {
                                    String strJ4 = l11.J();
                                    if (l11.M()) {
                                        dValueOf = Double.valueOf(l11.t());
                                    } else {
                                        dValueOf = null;
                                    }
                                    c1093a.put(strJ4, dValueOf);
                                } else if (l11.Q()) {
                                    c1093a.put(l11.J(), l11.K());
                                } else {
                                    s4Var.j().f17994j.c("Unknown value for param. event, param", r10.f17603y.c(strI), r10.f17603y.f(l11.J()));
                                }
                            }
                        } else {
                            it3 = c4624j1.C().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    c4631k1 = (C4631k1) it3.next();
                                    if (c4631k1.A() || !c4631k1.z()) {
                                        z12 = z13;
                                    } else {
                                        z12 = true;
                                    }
                                    strY = c4631k1.y();
                                    if (strY.isEmpty()) {
                                        s4Var.j().f17994j.a(r10.f17603y.c(strI), "Event has empty param name. event");
                                    } else {
                                        v9 = c1093a.get(strY);
                                        if (v9 instanceof Long) {
                                            if (c4631k1.B()) {
                                                s4Var.j().f17994j.c("No number filter for long param. event, param", r10.f17603y.c(strI), r10.f17603y.f(strY));
                                            } else {
                                                boolB = AbstractC1901d.b(((Long) v9).longValue(), c4631k1.w());
                                                if (boolB == null) {
                                                    if (boolB.booleanValue() == z12) {
                                                        bool = Boolean.FALSE;
                                                        z11 = z13;
                                                    }
                                                }
                                            }
                                        } else if (v9 instanceof Double) {
                                            if (c4631k1.B()) {
                                                s4Var.j().f17994j.c("No number filter for double param. event, param", r10.f17603y.c(strI), r10.f17603y.f(strY));
                                            } else {
                                                double dDoubleValue2 = ((Double) v9).doubleValue();
                                                try {
                                                    boolE = AbstractC1901d.e(new BigDecimal(dDoubleValue2), c4631k1.w(), Math.ulp(dDoubleValue2));
                                                } catch (NumberFormatException unused) {
                                                    boolE = null;
                                                }
                                                if (boolE == null) {
                                                    if (boolE.booleanValue() == z12) {
                                                        bool = Boolean.FALSE;
                                                        z11 = z13;
                                                    }
                                                }
                                            }
                                        } else if (v9 instanceof String) {
                                            if (c4631k1.D()) {
                                                boolE2 = AbstractC1901d.d((String) v9, c4631k1.x(), s4Var.j());
                                                z11 = z13;
                                            } else {
                                                if (c4631k1.B()) {
                                                    str = (String) v9;
                                                    if (j4.S(str)) {
                                                        c4638l1W = c4631k1.w();
                                                        if (j4.S(str)) {
                                                            z11 = z13;
                                                            boolE2 = null;
                                                        } else {
                                                            try {
                                                                z11 = z13;
                                                                try {
                                                                    boolE2 = AbstractC1901d.e(new BigDecimal(str), c4638l1W, 0.0d);
                                                                } catch (NumberFormatException unused2) {
                                                                    boolE2 = null;
                                                                }
                                                            } catch (NumberFormatException unused3) {
                                                                z11 = z13;
                                                            }
                                                        }
                                                    } else {
                                                        z11 = z13;
                                                        s4Var.j().f17994j.c("Invalid param value for number filter. event, param", r10.f17603y.c(strI), r10.f17603y.f(strY));
                                                    }
                                                } else {
                                                    z11 = z13;
                                                    s4Var.j().f17994j.c("No filter for String param. event, param", r10.f17603y.c(strI), r10.f17603y.f(strY));
                                                }
                                                bool = null;
                                            }
                                            if (boolE2 != null) {
                                                bool = null;
                                            } else if (boolE2.booleanValue() == z12) {
                                                bool = Boolean.FALSE;
                                            } else {
                                                z13 = z11;
                                            }
                                        } else {
                                            z11 = z13;
                                            if (v9 == 0) {
                                                s4Var.j().f17987H.c("Missing param for filter. event, param", r10.f17603y.c(strI), r10.f17603y.f(strY));
                                                bool = Boolean.FALSE;
                                            } else {
                                                s4Var.j().f17994j.c("Unknown param type. event, param", r10.f17603y.c(strI), r10.f17603y.f(strY));
                                                bool = null;
                                            }
                                        }
                                    }
                                } else {
                                    z11 = z13;
                                    bool = Boolean.TRUE;
                                }
                            }
                        }
                    }
                }
                z11 = z13;
                bool = null;
            }
        }
        s4Var.j().f17987H.a(bool == null ? "null" : bool, "Event filter result");
        if (bool == null) {
            return z11;
        }
        Boolean bool2 = Boolean.TRUE;
        this.f17792c = bool2;
        if (!bool.booleanValue()) {
            return true;
        }
        this.f17793d = bool2;
        if (!z14 || !j10.M()) {
            return true;
        }
        Long lValueOf2 = Long.valueOf(j10.F());
        if (c4624j1.E()) {
            if (zR && c4624j1.G()) {
                lValueOf2 = l;
            }
            this.f17795f = lValueOf2;
            return true;
        }
        if (zR && c4624j1.G()) {
            lValueOf2 = l10;
        }
        this.f17794e = lValueOf2;
        return true;
    }
}
