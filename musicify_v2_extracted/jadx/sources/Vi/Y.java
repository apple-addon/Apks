package Vi;

import Ei.InterfaceC1068a;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1079l;
import Ei.InterfaceC1088v;
import Ei.g0;
import Ei.n0;
import J3.C1330c;
import Ni.C1677c;
import Ni.C1684j;
import Ni.EnumC1676b;
import Ri.C2030i;
import Ri.C2035n;
import Ui.InterfaceC2500a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import p426uj.AbstractC6333z;
import p426uj.m0;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y {
    public final AbstractC6333z a(Pi.a aVar, InterfaceC1068a interfaceC1068a, boolean z10, Qi.i iVar, EnumC1676b enumC1676b, c0 c0Var, boolean z11, p308oi.l lVar) {
        a0 a0Var = new a0(interfaceC1068a, z10, iVar, enumC1676b, false);
        AbstractC6333z abstractC6333z = (AbstractC6333z) lVar.invoke(aVar);
        Collection<? extends InterfaceC1069b> collectionK = aVar.k();
        kotlin.jvm.internal.l.f(collectionK, "getOverriddenDescriptors(...)");
        Collection<? extends InterfaceC1069b> collection = collectionK;
        ArrayList arrayList = new ArrayList(p042bi.p.A(collection, 10));
        for (InterfaceC1069b interfaceC1069b : collection) {
            kotlin.jvm.internal.l.d(interfaceC1069b);
            arrayList.add((AbstractC6333z) lVar.invoke(interfaceC1069b));
        }
        return b(a0Var, abstractC6333z, arrayList, c0Var, z11);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:115:0x0203  */
    /* JADX WARN: Code duplicated, block: B:120:0x021a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0226  */
    /* JADX WARN: Code duplicated, block: B:126:0x022e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0236  */
    /* JADX WARN: Code duplicated, block: B:133:0x023c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0245  */
    /* JADX WARN: Code duplicated, block: B:136:0x0248  */
    /* JADX WARN: Code duplicated, block: B:137:0x024d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0251  */
    /* JADX WARN: Code duplicated, block: B:141:0x0259 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x025b  */
    /* JADX WARN: Code duplicated, block: B:143:0x025e  */
    /* JADX WARN: Code duplicated, block: B:145:0x0261  */
    /* JADX WARN: Code duplicated, block: B:146:0x0264  */
    /* JADX WARN: Code duplicated, block: B:155:0x0275  */
    /* JADX WARN: Code duplicated, block: B:162:0x028c  */
    /* JADX WARN: Code duplicated, block: B:165:0x0290 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x0293  */
    /* JADX WARN: Code duplicated, block: B:171:0x029c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x029e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:174:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:177:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:179:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:182:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:183:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:188:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:334:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x0207 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:49:0x0102  */
    /* JADX WARN: Code duplicated, block: B:50:0x0104  */
    /* JADX WARN: Code duplicated, block: B:52:0x0107  */
    /* JADX WARN: Code duplicated, block: B:53:0x010a  */
    /* JADX WARN: Code duplicated, block: B:55:0x010e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0136  */
    /* JADX WARN: Code duplicated, block: B:66:0x014e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0151  */
    /* JADX WARN: Code duplicated, block: B:69:0x015b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0184  */
    /* JADX WARN: Code duplicated, block: B:81:0x019c  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:98:0x01dc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [Vi.k] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r23v10 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [Ni.q] */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v9, types: [Ni.c] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [Vi.k] */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25, types: [java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36, types: [Vi.k] */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v41, types: [Vi.i] */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    public final AbstractC6333z b(a0 a0Var, AbstractC6333z abstractC6333z, List<? extends AbstractC6333z> list, c0 c0Var, boolean z10) {
        int size;
        boolean z11;
        Iterable iterable;
        p484xj.f fVar;
        Iterable iterableS0;
        g0 g0VarQ;
        boolean z12;
        EnumC1676b enumC1676b;
        int i10;
        EnumC1676b enumC1676b2;
        boolean z13;
        Fi.g annotations;
        Iterator it;
        EnumC2612i enumC2612i;
        ?? r10;
        EnumC1676b enumC1676b3;
        C1677c c1677cE;
        C2604a c2604a;
        Iterator it2;
        ArrayList arrayList;
        C2615l c2615l;
        ArrayList arrayList2;
        Qi.i iVar;
        boolean z14;
        C2615l c2615l2;
        EnumC1676b enumC1676b4;
        Ni.x xVar;
        ?? r11;
        C2615l c2615lB;
        C2615l c2615lA;
        Object obj;
        boolean z15;
        C2615l c2615lB2;
        C2611h c2611h;
        ?? r12;
        boolean z16;
        boolean z17;
        EnumC2614k enumC2614k;
        EnumC2614k enumC2614k2;
        EnumC2614k enumC2614k3;
        EnumC2614k enumC2614k4;
        boolean z18;
        Object next;
        C2615l c2615lH;
        Fi.b bVarJ;
        Ni.F fI;
        C2615l c2615lH2;
        boolean z19;
        p087dj.c cVarD;
        EnumC2612i enumC2612i2;
        p426uj.Y yP0;
        EnumC2614k enumC2614k5;
        boolean z20;
        Object c2611h2;
        p484xj.f fVar2;
        ?? C10;
        p484xj.q qVarA;
        List<? extends AbstractC6333z> list2 = list;
        kotlin.jvm.internal.l.g(abstractC6333z, "<this>");
        ArrayList arrayListD = a0Var.d(abstractC6333z);
        ArrayList arrayList3 = new ArrayList(p042bi.p.A(list2, 10));
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(a0Var.d((p484xj.f) it3.next()));
        }
        Qi.i iVar2 = a0Var.f24293c;
        boolean z21 = a0Var.f24292b;
        if (!z21 || ((list2 instanceof Collection) && list2.isEmpty())) {
            size = arrayListD.size();
            break;
        }
        Iterator it4 = list2.iterator();
        while (true) {
            if (!it4.hasNext()) {
                size = arrayListD.size();
                break;
            }
            p484xj.f other = (p484xj.f) it4.next();
            kotlin.jvm.internal.l.g(other, "other");
            if (!iVar2.f15907a.f15893u.c(abstractC6333z, (AbstractC6333z) other)) {
                size = 1;
                break;
            }
        }
        C2611h[] c2611hArr = new C2611h[size];
        int i11 = 0;
        while (i11 < size) {
            AbstractC2607d.a aVar = (AbstractC2607d.a) arrayListD.get(i11);
            p484xj.f fVar3 = aVar.f24302a;
            vj.r rVar = vj.r.f77928a;
            InterfaceC1079l interfaceC1079l = a0Var.f24291a;
            p484xj.l lVar = aVar.f24304c;
            if (fVar3 != null) {
                if (lVar == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                iterable = p042bi.x.f36258a;
                fVar = aVar.f24302a;
                if (fVar != null) {
                    iterableS0 = ((AbstractC6333z) fVar).getAnnotations();
                } else {
                    iterableS0 = iterable;
                }
                if (fVar != null || (yP0 = rVar.p0(fVar)) == null) {
                    g0VarQ = null;
                } else {
                    g0VarQ = vj.b.a.q(yP0);
                }
                z12 = z11;
                enumC1676b = EnumC1676b.TYPE_PARAMETER_BOUNDS;
                i10 = size;
                enumC1676b2 = a0Var.f24294d;
                if (enumC1676b2 == enumC1676b) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z12) {
                    if (!z13) {
                        iVar2.f15907a.f15892t.getClass();
                    }
                    if (interfaceC1079l != null && (annotations = interfaceC1079l.getAnnotations()) != null) {
                        iterable = annotations;
                    }
                    iterableS0 = p042bi.v.s0(iterable, iterableS0);
                }
                C1677c c1677cE2 = a0Var.e();
                c1677cE2.getClass();
                it = iterableS0.iterator();
                Iterable iterable2 = iterableS0;
                enumC2612i = null;
                r10 = c1677cE2;
                while (true) {
                    if (it.hasNext()) {
                        enumC1676b3 = enumC1676b2;
                        break;
                    }
                    enumC1676b3 = enumC1676b2;
                    cVarD = r10.d(it.next());
                    ?? r23 = r10;
                    if (p042bi.v.T(Ni.C.f13481n, cVarD)) {
                        enumC2612i2 = EnumC2612i.READ_ONLY;
                    } else {
                        if (p042bi.v.T(Ni.C.f13482o, cVarD)) {
                            enumC2612i2 = EnumC2612i.MUTABLE;
                        } else {
                            continue;
                        }
                        enumC1676b2 = enumC1676b3;
                        r10 = r23;
                    }
                    if (enumC2612i == null && enumC2612i != enumC2612i2) {
                        enumC2612i = null;
                        break;
                    }
                    enumC2612i = enumC2612i2;
                    enumC1676b2 = enumC1676b3;
                    r10 = r23;
                }
                c1677cE = a0Var.e();
                c2604a = new C2604a(a0Var, aVar);
                c1677cE.getClass();
                it2 = iterable2.iterator();
                arrayList = arrayListD;
                c2615l = null;
                while (true) {
                    if (it2.hasNext()) {
                        arrayList2 = arrayList3;
                        iVar = iVar2;
                        z14 = z21;
                        c2615l2 = null;
                        break;
                    }
                    arrayList2 = arrayList3;
                    next = it2.next();
                    iVar = iVar2;
                    c2615lH = c1677cE.h(next, ((Boolean) c2604a.invoke(next)).booleanValue());
                    if (c2615lH != null) {
                        z14 = z21;
                    } else {
                        bVarJ = c1677cE.j(next);
                        if (bVarJ == null) {
                            z14 = z21;
                        } else {
                            fI = c1677cE.i(next);
                            if (fI == null) {
                                fI = c1677cE.f13510a.f13546a.f13553a;
                            }
                            fI.getClass();
                            z14 = z21;
                            if (fI == Ni.F.IGNORE) {
                                c2615lH = null;
                            } else {
                                c2615lH2 = c1677cE.h(bVarJ, ((Boolean) c2604a.invoke(bVarJ)).booleanValue());
                                if (c2615lH2 != null) {
                                    if (fI == Ni.F.WARN) {
                                        z19 = true;
                                    } else {
                                        z19 = false;
                                    }
                                    c1677cE = c1677cE;
                                    c2615l2 = null;
                                    c2615lH = C2615l.a(c2615lH2, null, z19, 1);
                                }
                            }
                            if (c2615l != null) {
                                c2615l = c2615lH;
                            } else if (c2615lH != null && !c2615lH.equals(c2615l)) {
                                boolean z22 = c2615l.f24322b;
                                boolean z23 = c2615lH.f24322b;
                                if (!z23 || z22) {
                                    if (z23 || !z22) {
                                        c2615l = c2615l2;
                                        break;
                                    }
                                    c2615l = c2615lH;
                                }
                            }
                            c1677cE = c1677cE;
                            arrayList3 = arrayList2;
                            z21 = z14;
                            iVar2 = iVar;
                        }
                        c1677cE = c1677cE;
                        c2615l2 = null;
                        c2615lH = null;
                        if (c2615l != null) {
                            c2615l = c2615lH;
                        } else if (c2615lH != null) {
                            continue;
                        }
                        c1677cE = c1677cE;
                        arrayList3 = arrayList2;
                        z21 = z14;
                        iVar2 = iVar;
                    }
                    c2615l2 = null;
                    if (c2615l != null) {
                        c2615l = c2615lH;
                    } else if (c2615lH != null) {
                        continue;
                    }
                    c1677cE = c1677cE;
                    arrayList3 = arrayList2;
                    z21 = z14;
                    iVar2 = iVar;
                }
                if (c2615l != null) {
                    enumC2614k3 = EnumC2614k.NOT_NULL;
                    enumC2614k4 = c2615l.f24321a;
                    if (enumC2614k4 == enumC2614k3 || g0VarQ == null) {
                        z18 = false;
                    } else {
                        z18 = true;
                    }
                    c2611h = new C2611h(enumC2614k4, enumC2612i, z18, c2615l.f24322b);
                } else {
                    if (!z12 || z13) {
                        enumC1676b4 = enumC1676b3;
                    } else {
                        enumC1676b4 = EnumC1676b.TYPE_USE;
                    }
                    xVar = aVar.f24303b;
                    if (xVar != null) {
                        r11 = xVar.f13550a.get(enumC1676b4);
                    } else {
                        r11 = c2615l2;
                    }
                    if (g0VarQ != null) {
                        c2615lB = a0Var.b(g0VarQ);
                    } else {
                        c2615lB = c2615l2;
                    }
                    if (c2615lB != null) {
                        c2615lA = C2615l.a(c2615lB, EnumC2614k.NOT_NULL, false, 2);
                    } else if (r11 != 0) {
                        c2615lA = r11.f13525a;
                    } else {
                        c2615lA = c2615l2;
                    }
                    if (c2615lB != null) {
                        obj = c2615lB.f24321a;
                    } else {
                        obj = c2615l2;
                    }
                    if (obj == EnumC2614k.NOT_NULL && (g0VarQ == null || r11 == 0 || !r11.f13527c)) {
                        z15 = false;
                    } else {
                        z15 = true;
                    }
                    if (lVar != null || (c2615lB2 = a0Var.b(lVar)) == null) {
                        c2615lB2 = c2615l2;
                    } else if (c2615lB2.f24321a == EnumC2614k.NULLABLE) {
                        c2615lB2 = C2615l.a(c2615lB2, EnumC2614k.FORCE_FLEXIBILITY, false, 2);
                    }
                    if (c2615lB2 != null) {
                        if (c2615lA == null) {
                            c2615lA = c2615lB2;
                        } else {
                            boolean z24 = c2615lA.f24322b;
                            z17 = c2615lB2.f24322b;
                            if (z17 || z24) {
                                if (z17 && z24) {
                                    c2615lA = c2615lB2;
                                } else {
                                    enumC2614k = c2615lB2.f24321a;
                                    enumC2614k2 = c2615lA.f24321a;
                                    if (enumC2614k.compareTo(enumC2614k2) >= 0 && enumC2614k.compareTo(enumC2614k2) > 0) {
                                        c2615lA = c2615lB2;
                                    }
                                }
                            }
                        }
                    }
                    if (c2615lA != null) {
                        r12 = c2615lA.f24321a;
                    } else {
                        r12 = c2615l2;
                    }
                    if (c2615lA == null && c2615lA.f24322b) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    c2611h = new C2611h(r12, enumC2612i, z15, z16);
                }
            } else {
                if (lVar == null) {
                    qVarA = null;
                } else {
                    if (!(lVar instanceof g0)) {
                        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb2.append(lVar);
                        sb2.append(", ");
                        throw new IllegalArgumentException(C1330c.c(kotlin.jvm.internal.G.f62970a, lVar.getClass(), sb2).toString());
                    }
                    p0 p0VarB = ((g0) lVar).B();
                    kotlin.jvm.internal.l.f(p0VarB, "getVariance(...)");
                    qVarA = p484xj.n.a(p0VarB);
                }
                if (qVarA == p484xj.q.IN) {
                    c2611h = C2611h.f24315e;
                    i10 = size;
                    arrayList = arrayListD;
                    arrayList2 = arrayList3;
                    iVar = iVar2;
                    z14 = z21;
                    c2615l2 = null;
                } else {
                    if (lVar == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    iterable = p042bi.x.f36258a;
                    fVar = aVar.f24302a;
                    if (fVar != null) {
                        iterableS0 = ((AbstractC6333z) fVar).getAnnotations();
                    } else {
                        iterableS0 = iterable;
                    }
                    if (fVar != null) {
                        g0VarQ = null;
                    } else {
                        g0VarQ = null;
                    }
                    z12 = z11;
                    enumC1676b = EnumC1676b.TYPE_PARAMETER_BOUNDS;
                    i10 = size;
                    enumC1676b2 = a0Var.f24294d;
                    if (enumC1676b2 == enumC1676b) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z12) {
                        if (!z13) {
                            iVar2.f15907a.f15892t.getClass();
                        }
                        if (interfaceC1079l != null) {
                            iterable = annotations;
                        }
                        iterableS0 = p042bi.v.s0(iterable, iterableS0);
                    }
                    C1677c c1677cE3 = a0Var.e();
                    c1677cE3.getClass();
                    it = iterableS0.iterator();
                    Iterable iterable3 = iterableS0;
                    enumC2612i = null;
                    r10 = c1677cE3;
                    while (true) {
                        if (it.hasNext()) {
                            enumC1676b3 = enumC1676b2;
                            break;
                        }
                        enumC1676b3 = enumC1676b2;
                        cVarD = r10.d(it.next());
                        ?? r24 = r10;
                        if (p042bi.v.T(Ni.C.f13481n, cVarD)) {
                            enumC2612i2 = EnumC2612i.READ_ONLY;
                        } else {
                            if (p042bi.v.T(Ni.C.f13482o, cVarD)) {
                                enumC2612i2 = EnumC2612i.MUTABLE;
                            } else {
                                continue;
                            }
                            enumC1676b2 = enumC1676b3;
                            r10 = r24;
                        }
                        if (enumC2612i == null) {
                        }
                        enumC2612i = enumC2612i2;
                        enumC1676b2 = enumC1676b3;
                        r10 = r24;
                    }
                    c1677cE = a0Var.e();
                    c2604a = new C2604a(a0Var, aVar);
                    c1677cE.getClass();
                    it2 = iterable3.iterator();
                    arrayList = arrayListD;
                    c2615l = null;
                    while (true) {
                        if (it2.hasNext()) {
                            arrayList2 = arrayList3;
                            iVar = iVar2;
                            z14 = z21;
                            c2615l2 = null;
                            break;
                        }
                        arrayList2 = arrayList3;
                        next = it2.next();
                        iVar = iVar2;
                        c2615lH = c1677cE.h(next, ((Boolean) c2604a.invoke(next)).booleanValue());
                        if (c2615lH != null) {
                            z14 = z21;
                        } else {
                            bVarJ = c1677cE.j(next);
                            if (bVarJ == null) {
                                z14 = z21;
                            } else {
                                fI = c1677cE.i(next);
                                if (fI == null) {
                                    fI = c1677cE.f13510a.f13546a.f13553a;
                                }
                                fI.getClass();
                                z14 = z21;
                                if (fI == Ni.F.IGNORE) {
                                    c2615lH = null;
                                } else {
                                    c2615lH2 = c1677cE.h(bVarJ, ((Boolean) c2604a.invoke(bVarJ)).booleanValue());
                                    if (c2615lH2 != null) {
                                        if (fI == Ni.F.WARN) {
                                            z19 = true;
                                        } else {
                                            z19 = false;
                                        }
                                        c1677cE = c1677cE;
                                        c2615l2 = null;
                                        c2615lH = C2615l.a(c2615lH2, null, z19, 1);
                                    }
                                }
                                if (c2615l != null) {
                                    c2615l = c2615lH;
                                } else if (c2615lH != null) {
                                    continue;
                                }
                                c1677cE = c1677cE;
                                arrayList3 = arrayList2;
                                z21 = z14;
                                iVar2 = iVar;
                            }
                            c1677cE = c1677cE;
                            c2615l2 = null;
                            c2615lH = null;
                            if (c2615l != null) {
                                c2615l = c2615lH;
                            } else if (c2615lH != null) {
                                continue;
                            }
                            c1677cE = c1677cE;
                            arrayList3 = arrayList2;
                            z21 = z14;
                            iVar2 = iVar;
                        }
                        c2615l2 = null;
                        if (c2615l != null) {
                            c2615l = c2615lH;
                        } else if (c2615lH != null) {
                            continue;
                        }
                        c1677cE = c1677cE;
                        arrayList3 = arrayList2;
                        z21 = z14;
                        iVar2 = iVar;
                    }
                    if (c2615l != null) {
                        enumC2614k3 = EnumC2614k.NOT_NULL;
                        enumC2614k4 = c2615l.f24321a;
                        if (enumC2614k4 == enumC2614k3) {
                            z18 = false;
                        } else {
                            z18 = false;
                        }
                        c2611h = new C2611h(enumC2614k4, enumC2612i, z18, c2615l.f24322b);
                    } else {
                        if (z12) {
                            enumC1676b4 = enumC1676b3;
                        } else {
                            enumC1676b4 = enumC1676b3;
                        }
                        xVar = aVar.f24303b;
                        if (xVar != null) {
                            r11 = xVar.f13550a.get(enumC1676b4);
                        } else {
                            r11 = c2615l2;
                        }
                        if (g0VarQ != null) {
                            c2615lB = a0Var.b(g0VarQ);
                        } else {
                            c2615lB = c2615l2;
                        }
                        if (c2615lB != null) {
                            c2615lA = C2615l.a(c2615lB, EnumC2614k.NOT_NULL, false, 2);
                        } else if (r11 != 0) {
                            c2615lA = r11.f13525a;
                        } else {
                            c2615lA = c2615l2;
                        }
                        if (c2615lB != null) {
                            obj = c2615lB.f24321a;
                        } else {
                            obj = c2615l2;
                        }
                        if (obj == EnumC2614k.NOT_NULL) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        if (lVar != null) {
                            c2615lB2 = c2615l2;
                        } else {
                            c2615lB2 = c2615l2;
                        }
                        if (c2615lB2 != null) {
                            if (c2615lA == null) {
                                c2615lA = c2615lB2;
                            } else {
                                boolean z25 = c2615lA.f24322b;
                                z17 = c2615lB2.f24322b;
                                if (z17) {
                                    if (z17) {
                                        enumC2614k = c2615lB2.f24321a;
                                        enumC2614k2 = c2615lA.f24321a;
                                        if (enumC2614k.compareTo(enumC2614k2) >= 0) {
                                            c2615lA = c2615lB2;
                                        }
                                    } else {
                                        enumC2614k = c2615lB2.f24321a;
                                        enumC2614k2 = c2615lA.f24321a;
                                        if (enumC2614k.compareTo(enumC2614k2) >= 0) {
                                            c2615lA = c2615lB2;
                                        }
                                    }
                                } else if (z17) {
                                    enumC2614k = c2615lB2.f24321a;
                                    enumC2614k2 = c2615lA.f24321a;
                                    if (enumC2614k.compareTo(enumC2614k2) >= 0) {
                                        c2615lA = c2615lB2;
                                    }
                                } else {
                                    enumC2614k = c2615lB2.f24321a;
                                    enumC2614k2 = c2615lA.f24321a;
                                    if (enumC2614k.compareTo(enumC2614k2) >= 0) {
                                        c2615lA = c2615lB2;
                                    }
                                }
                            }
                        }
                        if (c2615lA != null) {
                            r12 = c2615lA.f24321a;
                        } else {
                            r12 = c2615l2;
                        }
                        if (c2615lA == null) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        c2611h = new C2611h(r12, enumC2612i, z15, z16);
                    }
                }
            }
            ArrayList<C2611h> arrayList4 = new ArrayList();
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                AbstractC2607d.a aVar2 = (AbstractC2607d.a) p042bi.v.e0(i11, (List) it5.next());
                if (aVar2 == null || (fVar2 = aVar2.f24302a) == null) {
                    c2611h2 = c2615l2;
                } else {
                    EnumC2614k enumC2614kC = AbstractC2607d.c(fVar2);
                    if (enumC2614kC == null) {
                        AbstractC6333z abstractC6333zJ = P0.o.j((AbstractC6333z) fVar2);
                        C10 = abstractC6333zJ != null ? AbstractC2607d.c(abstractC6333zJ) : c2615l2;
                    } else {
                        C10 = enumC2614kC;
                    }
                    String str = Di.c.f2901a;
                    c2611h2 = new C2611h(C10, Di.c.f2911k.containsKey(a0Var.f(rVar.s(fVar2))) ? EnumC2612i.READ_ONLY : Di.c.f2910j.containsKey(a0Var.f(rVar.U(fVar2))) ? EnumC2612i.MUTABLE : c2615l2, rVar.Q(fVar2) || (((AbstractC6333z) fVar2).K0() instanceof C2613j), C10 != enumC2614kC);
                }
                if (c2611h2 != null) {
                    arrayList4.add(c2611h2);
                }
            }
            boolean z26 = i11 == 0 && z14;
            boolean z27 = i11 == 0 && (interfaceC1079l instanceof n0) && ((n0) interfaceC1079l).t0() != null;
            ArrayList arrayList5 = new ArrayList();
            for (C2611h c2611h3 : arrayList4) {
                Object obj2 = c2611h3.f24319d ? c2615l2 : c2611h3.f24316a;
                if (obj2 != null) {
                    arrayList5.add(obj2);
                }
            }
            Set setR0 = p042bi.v.R0(arrayList5);
            boolean z28 = c2611h.f24319d;
            EnumC2614k enumC2614k6 = c2611h.f24316a;
            ?? r13 = z28 ? c2615l2 : enumC2614k6;
            EnumC2614k enumC2614k7 = EnumC2614k.FORCE_FLEXIBILITY;
            if (r13 != enumC2614k7) {
                enumC2614k7 = (EnumC2614k) com.apple.android.music.library3.librarypin.j.h(setR0, EnumC2614k.NOT_NULL, EnumC2614k.NULLABLE, r13, z26);
            }
            if (enumC2614k7 == null) {
                ArrayList arrayList6 = new ArrayList();
                Iterator it6 = arrayList4.iterator();
                while (it6.hasNext()) {
                    EnumC2614k enumC2614k8 = ((C2611h) it6.next()).f24316a;
                    if (enumC2614k8 != null) {
                        arrayList6.add(enumC2614k8);
                    }
                }
                Set setR1 = p042bi.v.R0(arrayList6);
                enumC2614k5 = EnumC2614k.FORCE_FLEXIBILITY;
                if (enumC2614k6 != enumC2614k5) {
                    enumC2614k5 = (EnumC2614k) com.apple.android.music.library3.librarypin.j.h(setR1, EnumC2614k.NOT_NULL, EnumC2614k.NULLABLE, enumC2614k6, z26);
                }
            } else {
                enumC2614k5 = enumC2614k7;
            }
            ArrayList arrayList7 = new ArrayList();
            Iterator it7 = arrayList4.iterator();
            while (it7.hasNext()) {
                EnumC2612i enumC2612i3 = ((C2611h) it7.next()).f24317b;
                if (enumC2612i3 != null) {
                    arrayList7.add(enumC2612i3);
                }
            }
            EnumC2612i enumC2612i4 = (EnumC2612i) com.apple.android.music.library3.librarypin.j.h(p042bi.v.R0(arrayList7), EnumC2612i.MUTABLE, EnumC2612i.READ_ONLY, c2611h.f24317b, z26);
            ?? r14 = (enumC2614k5 == null || z10 || (z27 && enumC2614k5 == EnumC2614k.NULLABLE)) ? c2615l2 : enumC2614k5;
            if (r14 != EnumC2614k.NOT_NULL) {
                z20 = false;
            } else {
                if (!c2611h.f24318c) {
                    if (!arrayList4.isEmpty()) {
                        Iterator it8 = arrayList4.iterator();
                        while (true) {
                            if (it8.hasNext()) {
                                if (((C2611h) it8.next()).f24318c) {
                                }
                            }
                        }
                    }
                    z20 = false;
                }
                z20 = true;
            }
            c2611hArr[i11] = new C2611h(r14, enumC2612i4, z20, (r14 == 0 || enumC2614k7 == enumC2614k5) ? false : true);
            i11++;
            size = i10;
            arrayListD = arrayList;
            arrayList3 = arrayList2;
            z21 = z14;
            iVar2 = iVar;
        }
        return C2610g.b(abstractC6333z.K0(), new C2605b(c0Var, 0, c2611hArr), 0, a0Var.f24295e).f24310a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:108:0x0201  */
    /* JADX WARN: Code duplicated, block: B:109:0x0205  */
    /* JADX WARN: Code duplicated, block: B:115:0x0212  */
    /* JADX WARN: Code duplicated, block: B:117:0x0217  */
    /* JADX WARN: Code duplicated, block: B:118:0x021b  */
    /* JADX WARN: Code duplicated, block: B:121:0x023d  */
    /* JADX WARN: Code duplicated, block: B:126:0x024e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0252  */
    /* JADX WARN: Code duplicated, block: B:133:0x026b  */
    /* JADX WARN: Code duplicated, block: B:136:0x0275  */
    /* JADX WARN: Code duplicated, block: B:141:0x028d  */
    /* JADX WARN: Code duplicated, block: B:142:0x0290  */
    /* JADX WARN: Code duplicated, block: B:144:0x0293  */
    /* JADX WARN: Code duplicated, block: B:145:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:163:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:165:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:167:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:168:0x02de  */
    /* JADX WARN: Code duplicated, block: B:172:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:174:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:176:0x0302  */
    /* JADX WARN: Code duplicated, block: B:181:0x0320  */
    /* JADX WARN: Code duplicated, block: B:187:0x0318 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x0313 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0268 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x0289 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:? A[LOOP:4: B:134:0x026f->B:204:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x002a  */
    /* JADX WARN: Code duplicated, block: B:80:0x014d  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b0  */
    public final ArrayList c(Qi.i c10, Collection collection) {
        Fi.g annotations;
        AbstractC6333z type;
        S s10;
        boolean z10;
        String str;
        ArrayList arrayList;
        String str2;
        ArrayList arrayList2;
        Ei.U u9;
        EnumC1676b enumC1676b;
        c0 c0Var;
        Pi.a aVar;
        AbstractC6333z abstractC6333zA;
        AbstractC6333z returnType;
        X x10;
        boolean z11;
        Pair pair;
        ArrayList arrayList3;
        int i10;
        int i11;
        int i12;
        AbstractC6333z type2;
        Ei.X xO;
        Ei.X xO2;
        boolean zC;
        List<n0> list;
        Iterator<T> it;
        AbstractC6333z type3;
        boolean z12;
        AbstractC6333z type4;
        c0 c0Var2;
        Qi.i iVarG;
        List<c0> list2;
        Hi.U u10;
        kotlin.jvm.internal.l.g(c10, "c");
        Collection<InterfaceC1069b> collection2 = collection;
        int i13 = 10;
        ArrayList arrayList4 = new ArrayList(p042bi.p.A(collection2, 10));
        for (InterfaceC1069b interfaceC1069bU0 : collection2) {
            if (interfaceC1069bU0 instanceof Pi.a) {
                boolean z13 = true;
                if (interfaceC1069bU0.getKind() == InterfaceC1069b.a.FAKE_OVERRIDE && interfaceC1069bU0.a().k().size() == 1) {
                    i10 = i13;
                } else {
                    InterfaceC1075h interfaceC1075hH = Bj.a.h(interfaceC1069bU0);
                    if (interfaceC1075hH == null) {
                        annotations = interfaceC1069bU0.getAnnotations();
                    } else {
                        C2035n c2035n = interfaceC1075hH instanceof C2035n ? (C2035n) interfaceC1075hH : null;
                        List list3 = c2035n != null ? (List) c2035n.l.getValue() : null;
                        List list4 = list3;
                        if (list4 == null || list4.isEmpty()) {
                            annotations = interfaceC1069bU0.getAnnotations();
                        } else {
                            List list5 = list3;
                            ArrayList arrayList5 = new ArrayList(p042bi.p.A(list5, i13));
                            Iterator it2 = list5.iterator();
                            while (it2.hasNext()) {
                                arrayList5.add(new C2030i(c10, (InterfaceC2500a) it2.next(), true));
                            }
                            ArrayList arrayListS0 = p042bi.v.s0(interfaceC1069bU0.getAnnotations(), arrayList5);
                            annotations = arrayListS0.isEmpty() ? Fi.g.a.f4448a : new Fi.h(arrayListS0);
                        }
                    }
                    Qi.i iVarG2 = D1.c.g(c10, annotations);
                    InterfaceC1068a interfaceC1068a = (!(interfaceC1069bU0 instanceof Pi.f) || (u10 = ((Hi.T) interfaceC1069bU0).f6440Y) == null || u10.f6424e) ? interfaceC1069bU0 : u10;
                    if (interfaceC1069bU0.O() != null) {
                        InterfaceC1088v interfaceC1088v = interfaceC1068a instanceof InterfaceC1088v ? (InterfaceC1088v) interfaceC1068a : null;
                        InterfaceC1068a interfaceC1068a2 = interfaceC1088v != null ? (n0) interfaceC1088v.g0(Pi.e.f15493i0) : null;
                        type = a((Pi.a) interfaceC1069bU0, interfaceC1068a2, false, interfaceC1068a2 != null ? D1.c.g(iVarG2, interfaceC1068a2.getAnnotations()) : iVarG2, EnumC1676b.VALUE_PARAMETER, null, false, T.f24276a);
                    } else {
                        type = null;
                    }
                    Pi.e eVar = interfaceC1069bU0 instanceof Pi.e ? (Pi.e) interfaceC1069bU0 : null;
                    if (eVar != null) {
                        InterfaceC1078k interfaceC1078kD = eVar.d();
                        kotlin.jvm.internal.l.e(interfaceC1078kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        String strP = com.apple.android.music.library3.librarypin.p.p((InterfaceC1072e) interfaceC1078kD, Wi.y.a(eVar, 3));
                        if (strP == null || (s10 = (S) Q.f24271d.get(strP)) == null) {
                            s10 = null;
                        } else {
                            String str3 = s10.f24274c;
                            if (str3 != null && !Gj.w.E(str3, "2.", false)) {
                                throw new IllegalStateException("Check failed.");
                            }
                            if (str3 != null) {
                                s10 = s10.f24275d;
                            }
                        }
                    } else {
                        s10 = null;
                    }
                    if (s10 != null) {
                        s10.f24273b.size();
                        ((Pi.e) interfaceC1069bU0).g().size();
                    }
                    Ni.w javaTypeEnhancementState = c10.f15907a.f15894v;
                    kotlin.jvm.internal.l.g(javaTypeEnhancementState, "javaTypeEnhancementState");
                    if (javaTypeEnhancementState.f13547b.invoke(Ni.u.f13537a) == Ni.F.STRICT) {
                        if ((interfaceC1069bU0 instanceof InterfaceC1088v) && kotlin.jvm.internal.l.c(interfaceC1069bU0.g0(Pi.e.f15494j0), Boolean.TRUE)) {
                            z10 = true;
                        }
                        List<n0> listG = interfaceC1068a.g();
                        str = "getValueParameters(...)";
                        kotlin.jvm.internal.l.f(listG, "getValueParameters(...)");
                        List<n0> list6 = listG;
                        arrayList = new ArrayList(p042bi.p.A(list6, i13));
                        for (n0 n0Var : list6) {
                            if (s10 != null || (list2 = s10.f24273b) == null) {
                                c0Var2 = null;
                            } else {
                                c0Var2 = (c0) p042bi.v.e0(n0Var.getIndex(), list2);
                            }
                            p308oi.l u11 = new U(n0Var, 0);
                            ArrayList arrayList6 = arrayList;
                            Pi.a aVar2 = (Pi.a) interfaceC1069bU0;
                            if (n0Var != null) {
                                iVarG = D1.c.g(iVarG2, n0Var.getAnnotations());
                            } else {
                                iVarG = iVarG2;
                            }
                            arrayList6.add(a(aVar2, n0Var, false, iVarG, EnumC1676b.VALUE_PARAMETER, c0Var2, z10, u11));
                            str = str;
                            arrayList = arrayList6;
                        }
                        str2 = str;
                        arrayList2 = arrayList;
                        if (interfaceC1069bU0 instanceof Ei.U) {
                            u9 = (Ei.U) interfaceC1069bU0;
                        } else {
                            u9 = null;
                        }
                        if (u9 == null && N5.b0.g(u9)) {
                            enumC1676b = EnumC1676b.FIELD;
                        } else {
                            enumC1676b = EnumC1676b.METHOD_RETURN_TYPE;
                        }
                        EnumC1676b enumC1676b2 = enumC1676b;
                        if (s10 != null) {
                            c0Var = s10.f24272a;
                        } else {
                            c0Var = null;
                        }
                        aVar = (Pi.a) interfaceC1069bU0;
                        abstractC6333zA = a(aVar, interfaceC1068a, true, iVarG2, enumC1676b2, c0Var, false, V.f24279a);
                        returnType = interfaceC1069bU0.getReturnType();
                        kotlin.jvm.internal.l.d(returnType);
                        x10 = X.f24281a;
                        if (m0.c(returnType, x10, null)) {
                            z11 = true;
                        } else {
                            xO2 = interfaceC1069bU0.O();
                            if (xO2 != null || (type4 = xO2.getType()) == null) {
                                zC = false;
                            } else {
                                zC = m0.c(type4, x10, null);
                            }
                            if (zC) {
                                z11 = true;
                            } else {
                                List<n0> listG2 = interfaceC1069bU0.g();
                                kotlin.jvm.internal.l.f(listG2, str2);
                                list = listG2;
                                if (!(list instanceof Collection) && list.isEmpty()) {
                                    z12 = false;
                                    break;
                                }
                                it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z12 = false;
                                        break;
                                    }
                                    type3 = ((n0) it.next()).getType();
                                    kotlin.jvm.internal.l.f(type3, "getType(...)");
                                    if (m0.c(type3, x10, null)) {
                                        z12 = true;
                                        break;
                                    }
                                }
                                if (z12) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                            }
                        }
                        if (z11) {
                            pair = new Pair(p211jj.c.f61277a, new C1684j(aVar));
                        } else {
                            pair = null;
                        }
                        if (type == null || abstractC6333zA != null) {
                            Pi.a aVar3 = (Pi.a) interfaceC1069bU0;
                            if (type == null) {
                                xO = interfaceC1069bU0.O();
                                if (xO != null) {
                                    type = xO.getType();
                                } else {
                                    type = null;
                                }
                            }
                            i10 = 10;
                            arrayList3 = new ArrayList(p042bi.p.A(arrayList2, 10));
                            i11 = 0;
                            for (Object obj : arrayList2) {
                                i12 = i11 + 1;
                                if (i11 >= 0) {
                                    p042bi.o.z();
                                    throw null;
                                }
                                type2 = (AbstractC6333z) obj;
                                if (type2 == null) {
                                    type2 = interfaceC1069bU0.g().get(i11).getType();
                                    kotlin.jvm.internal.l.f(type2, "getType(...)");
                                }
                                arrayList3.add(type2);
                                i11 = i12;
                            }
                            if (abstractC6333zA == null) {
                                abstractC6333zA = interfaceC1069bU0.getReturnType();
                                kotlin.jvm.internal.l.d(abstractC6333zA);
                            }
                            interfaceC1069bU0 = aVar3.u0(type, arrayList3, abstractC6333zA, pair);
                        } else {
                            if (arrayList2.isEmpty()) {
                                z13 = false;
                                break;
                            }
                            Iterator it3 = arrayList2.iterator();
                            do {
                                if (!it3.hasNext()) {
                                    z13 = false;
                                    break;
                                }
                            } while (!(((AbstractC6333z) it3.next()) != null));
                            if (z13 || pair != null) {
                                Pi.a aVar4 = (Pi.a) interfaceC1069bU0;
                                if (type == null) {
                                    xO = interfaceC1069bU0.O();
                                    if (xO != null) {
                                        type = xO.getType();
                                    } else {
                                        type = null;
                                    }
                                }
                                i10 = 10;
                                arrayList3 = new ArrayList(p042bi.p.A(arrayList2, 10));
                                i11 = 0;
                                while (r6.hasNext()) {
                                    i12 = i11 + 1;
                                    if (i11 >= 0) {
                                        p042bi.o.z();
                                        throw null;
                                    }
                                    type2 = (AbstractC6333z) obj;
                                    if (type2 == null) {
                                        type2 = interfaceC1069bU0.g().get(i11).getType();
                                        kotlin.jvm.internal.l.f(type2, "getType(...)");
                                    }
                                    arrayList3.add(type2);
                                    i11 = i12;
                                }
                                if (abstractC6333zA == null) {
                                    abstractC6333zA = interfaceC1069bU0.getReturnType();
                                    kotlin.jvm.internal.l.d(abstractC6333zA);
                                }
                                interfaceC1069bU0 = aVar4.u0(type, arrayList3, abstractC6333zA, pair);
                            } else {
                                i10 = 10;
                            }
                        }
                    } else {
                        iVarG2.f15907a.f15892t.getClass();
                    }
                    z10 = false;
                    List<n0> listG3 = interfaceC1068a.g();
                    str = "getValueParameters(...)";
                    kotlin.jvm.internal.l.f(listG3, "getValueParameters(...)");
                    List<n0> list7 = listG3;
                    arrayList = new ArrayList(p042bi.p.A(list7, i13));
                    while (r11.hasNext()) {
                        if (s10 != null) {
                            c0Var2 = null;
                        } else {
                            c0Var2 = null;
                        }
                        p308oi.l u12 = new U(n0Var, 0);
                        ArrayList arrayList7 = arrayList;
                        Pi.a aVar5 = (Pi.a) interfaceC1069bU0;
                        if (n0Var != null) {
                            iVarG = D1.c.g(iVarG2, n0Var.getAnnotations());
                        } else {
                            iVarG = iVarG2;
                        }
                        arrayList7.add(a(aVar5, n0Var, false, iVarG, EnumC1676b.VALUE_PARAMETER, c0Var2, z10, u12));
                        str = str;
                        arrayList = arrayList7;
                    }
                    str2 = str;
                    arrayList2 = arrayList;
                    if (interfaceC1069bU0 instanceof Ei.U) {
                        u9 = (Ei.U) interfaceC1069bU0;
                    } else {
                        u9 = null;
                    }
                    if (u9 == null) {
                        enumC1676b = EnumC1676b.METHOD_RETURN_TYPE;
                    } else {
                        enumC1676b = EnumC1676b.METHOD_RETURN_TYPE;
                    }
                    EnumC1676b enumC1676b3 = enumC1676b;
                    if (s10 != null) {
                        c0Var = s10.f24272a;
                    } else {
                        c0Var = null;
                    }
                    aVar = (Pi.a) interfaceC1069bU0;
                    abstractC6333zA = a(aVar, interfaceC1068a, true, iVarG2, enumC1676b3, c0Var, false, V.f24279a);
                    returnType = interfaceC1069bU0.getReturnType();
                    kotlin.jvm.internal.l.d(returnType);
                    x10 = X.f24281a;
                    if (m0.c(returnType, x10, null)) {
                        z11 = true;
                    } else {
                        xO2 = interfaceC1069bU0.O();
                        if (xO2 != null) {
                            zC = false;
                        } else {
                            zC = false;
                        }
                        if (zC) {
                            List<n0> listG4 = interfaceC1069bU0.g();
                            kotlin.jvm.internal.l.f(listG4, str2);
                            list = listG4;
                            if (!(list instanceof Collection)) {
                                it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z12 = false;
                                        break;
                                    }
                                    type3 = ((n0) it.next()).getType();
                                    kotlin.jvm.internal.l.f(type3, "getType(...)");
                                    if (m0.c(type3, x10, null)) {
                                        z12 = true;
                                        break;
                                    }
                                }
                            } else {
                                it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z12 = false;
                                        break;
                                    }
                                    type3 = ((n0) it.next()).getType();
                                    kotlin.jvm.internal.l.f(type3, "getType(...)");
                                    if (m0.c(type3, x10, null)) {
                                        z12 = true;
                                        break;
                                    }
                                }
                            }
                            if (z12) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                        } else {
                            z11 = true;
                        }
                    }
                    if (z11) {
                        pair = new Pair(p211jj.c.f61277a, new C1684j(aVar));
                    } else {
                        pair = null;
                    }
                    if (type == null) {
                        Pi.a aVar6 = (Pi.a) interfaceC1069bU0;
                        if (type == null) {
                            xO = interfaceC1069bU0.O();
                            if (xO != null) {
                                type = xO.getType();
                            } else {
                                type = null;
                            }
                        }
                        i10 = 10;
                        arrayList3 = new ArrayList(p042bi.p.A(arrayList2, 10));
                        i11 = 0;
                        while (r6.hasNext()) {
                            i12 = i11 + 1;
                            if (i11 >= 0) {
                                p042bi.o.z();
                                throw null;
                            }
                            type2 = (AbstractC6333z) obj;
                            if (type2 == null) {
                                type2 = interfaceC1069bU0.g().get(i11).getType();
                                kotlin.jvm.internal.l.f(type2, "getType(...)");
                            }
                            arrayList3.add(type2);
                            i11 = i12;
                        }
                        if (abstractC6333zA == null) {
                            abstractC6333zA = interfaceC1069bU0.getReturnType();
                            kotlin.jvm.internal.l.d(abstractC6333zA);
                        }
                        interfaceC1069bU0 = aVar6.u0(type, arrayList3, abstractC6333zA, pair);
                    } else {
                        Pi.a aVar7 = (Pi.a) interfaceC1069bU0;
                        if (type == null) {
                            xO = interfaceC1069bU0.O();
                            if (xO != null) {
                                type = xO.getType();
                            } else {
                                type = null;
                            }
                        }
                        i10 = 10;
                        arrayList3 = new ArrayList(p042bi.p.A(arrayList2, 10));
                        i11 = 0;
                        while (r6.hasNext()) {
                            i12 = i11 + 1;
                            if (i11 >= 0) {
                                p042bi.o.z();
                                throw null;
                            }
                            type2 = (AbstractC6333z) obj;
                            if (type2 == null) {
                                type2 = interfaceC1069bU0.g().get(i11).getType();
                                kotlin.jvm.internal.l.f(type2, "getType(...)");
                            }
                            arrayList3.add(type2);
                            i11 = i12;
                        }
                        if (abstractC6333zA == null) {
                            abstractC6333zA = interfaceC1069bU0.getReturnType();
                            kotlin.jvm.internal.l.d(abstractC6333zA);
                        }
                        interfaceC1069bU0 = aVar7.u0(type, arrayList3, abstractC6333zA, pair);
                    }
                }
            } else {
                i10 = i13;
            }
            arrayList4.add(interfaceC1069bU0);
            i13 = i10;
        }
        return arrayList4;
    }
}
