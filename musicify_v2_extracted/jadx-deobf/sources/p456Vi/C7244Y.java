package p456Vi;

import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.library3.librarypin.C13018p;
import dj.C18164c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p041Bj.C0433a;
import p067D1.C0748c;
import p084Di.C0880c;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1152l;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1168v;
import p127Fi.C1442h;
import p127Fi.InterfaceC1436b;
import p127Fi.InterfaceC1441g;
import p149Gj.C1732w;
import p168Hi.C1995T;
import p168Hi.C1996U;
import p195J3.C2491c;
import p279N5.C3874b0;
import p291Ni.C4004C;
import p291Ni.C4016c;
import p291Ni.C4023j;
import p291Ni.C4034u;
import p291Ni.C4036w;
import p291Ni.C4037x;
import p291Ni.EnumC4007F;
import p291Ni.EnumC4015b;
import p315P0.C4569o;
import p333Pi.C4672e;
import p333Pi.C4673f;
import p333Pi.InterfaceC4668a;
import p354Qi.C4819i;
import p375Ri.C5466i;
import p375Ri.C5471n;
import p435Ui.InterfaceC6840a;
import p476Wi.C7511y;
import p720jj.C19571c;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23607z;
import p903uj.C23590m0;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23563Y;
import p918vj.C23854r;
import p918vj.InterfaceC23838b;
import p960xj.C25203n;
import p960xj.EnumC25206q;
import p960xj.InterfaceC25195f;
import p960xj.InterfaceC25201l;

/* JADX INFO: renamed from: Vi.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7244Y {
    /* JADX INFO: renamed from: a */
    public final AbstractC23607z m9703a(InterfaceC4668a interfaceC4668a, InterfaceC1130a interfaceC1130a, boolean z10, C4819i c4819i, EnumC4015b enumC4015b, C7251c0 c7251c0, boolean z11, InterfaceC21233l interfaceC21233l) {
        C7247a0 c7247a0 = new C7247a0(interfaceC1130a, z10, c4819i, enumC4015b, false);
        AbstractC23607z abstractC23607z = (AbstractC23607z) interfaceC21233l.invoke(interfaceC4668a);
        Collection<? extends InterfaceC1132b> collectionMo1857k = interfaceC4668a.mo1857k();
        C19981l.m26524f(collectionMo1857k, "getOverriddenDescriptors(...)");
        Collection<? extends InterfaceC1132b> collection = collectionMo1857k;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(collection, 10));
        for (InterfaceC1132b interfaceC1132b : collection) {
            C19981l.m26522d(interfaceC1132b);
            arrayList.add((AbstractC23607z) interfaceC21233l.invoke(interfaceC1132b));
        }
        return m9704b(c7247a0, abstractC23607z, arrayList, c7251c0, z11);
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
    /* JADX INFO: renamed from: b */
    public final AbstractC23607z m9704b(C7247a0 c7247a0, AbstractC23607z abstractC23607z, List<? extends AbstractC23607z> list, C7251c0 c7251c0, boolean z10) {
        int size;
        boolean z11;
        Iterable iterable;
        InterfaceC25195f interfaceC25195f;
        Iterable iterableM14463s0;
        InterfaceC1143g0 interfaceC1143g0M30226q;
        boolean z12;
        EnumC4015b enumC4015b;
        int i10;
        EnumC4015b enumC4015b2;
        boolean z13;
        InterfaceC1441g annotations;
        Iterator it;
        EnumC7258i enumC7258i;
        ?? r10;
        EnumC4015b enumC4015b3;
        C4016c c4016cM9710e;
        C7246a c7246a;
        Iterator it2;
        ArrayList arrayList;
        C7261l c7261l;
        ArrayList arrayList2;
        C4819i c4819i;
        boolean z14;
        C7261l c7261l2;
        EnumC4015b enumC4015b4;
        C4037x c4037x;
        ?? r11;
        C7261l c7261lM9715b;
        C7261l c7261lM9726a;
        Object obj;
        boolean z15;
        C7261l c7261lM9715b2;
        C7257h c7257h;
        ?? r12;
        boolean z16;
        boolean z17;
        EnumC7260k enumC7260k;
        EnumC7260k enumC7260k2;
        EnumC7260k enumC7260k3;
        EnumC7260k enumC7260k4;
        boolean z18;
        Object next;
        C7261l c7261lM6100h;
        InterfaceC1436b interfaceC1436bM6102j;
        EnumC4007F enumC4007FM6101i;
        C7261l c7261lM6100h2;
        boolean z19;
        C18164c c18164cMo6096d;
        EnumC7258i enumC7258i2;
        InterfaceC23563Y interfaceC23563YMo25035p0;
        EnumC7260k enumC7260k5;
        boolean z20;
        Object c7257h2;
        InterfaceC25195f interfaceC25195f2;
        ?? M9714c;
        EnumC25206q enumC25206qM31311a;
        List<? extends AbstractC23607z> list2 = list;
        C19981l.m26525g(abstractC23607z, "<this>");
        ArrayList arrayListM9716d = c7247a0.m9716d(abstractC23607z);
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(list2, 10));
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(c7247a0.m9716d((InterfaceC25195f) it3.next()));
        }
        C4819i c4819i2 = c7247a0.f24612c;
        boolean z21 = c7247a0.f24611b;
        if (!z21 || ((list2 instanceof Collection) && list2.isEmpty())) {
            size = arrayListM9716d.size();
            break;
        }
        Iterator it4 = list2.iterator();
        while (true) {
            if (!it4.hasNext()) {
                size = arrayListM9716d.size();
                break;
            }
            InterfaceC25195f other = (InterfaceC25195f) it4.next();
            C19981l.m26525g(other, "other");
            if (!c4819i2.f16106a.f16091u.m30246c(abstractC23607z, (AbstractC23607z) other)) {
                size = 1;
                break;
            }
        }
        C7257h[] c7257hArr = new C7257h[size];
        int i11 = 0;
        while (i11 < size) {
            AbstractC7252d.a aVar = (AbstractC7252d.a) arrayListM9716d.get(i11);
            InterfaceC25195f interfaceC25195f3 = aVar.f24621a;
            C23854r c23854r = C23854r.f79693a;
            InterfaceC1152l interfaceC1152l = c7247a0.f24610a;
            InterfaceC25201l interfaceC25201l = aVar.f24623c;
            if (interfaceC25195f3 != null) {
                if (interfaceC25201l == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                iterable = C10085x.f36819a;
                interfaceC25195f = aVar.f24621a;
                if (interfaceC25195f != null) {
                    iterableM14463s0 = ((AbstractC23607z) interfaceC25195f).getAnnotations();
                } else {
                    iterableM14463s0 = iterable;
                }
                if (interfaceC25195f != null || (interfaceC23563YMo25035p0 = c23854r.mo25035p0(interfaceC25195f)) == null) {
                    interfaceC1143g0M30226q = null;
                } else {
                    interfaceC1143g0M30226q = InterfaceC23838b.a.m30226q(interfaceC23563YMo25035p0);
                }
                z12 = z11;
                enumC4015b = EnumC4015b.TYPE_PARAMETER_BOUNDS;
                i10 = size;
                enumC4015b2 = c7247a0.f24613d;
                if (enumC4015b2 == enumC4015b) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z12) {
                    if (!z13) {
                        c4819i2.f16106a.f16090t.getClass();
                    }
                    if (interfaceC1152l != null && (annotations = interfaceC1152l.getAnnotations()) != null) {
                        iterable = annotations;
                    }
                    iterableM14463s0 = C10083v.m14463s0(iterable, iterableM14463s0);
                }
                C4016c c4016cM9710e2 = c7247a0.m9710e();
                c4016cM9710e2.getClass();
                it = iterableM14463s0.iterator();
                Iterable iterable2 = iterableM14463s0;
                enumC7258i = null;
                r10 = c4016cM9710e2;
                while (true) {
                    if (it.hasNext()) {
                        enumC4015b3 = enumC4015b2;
                        break;
                    }
                    enumC4015b3 = enumC4015b2;
                    c18164cMo6096d = r10.mo6096d(it.next());
                    ?? r23 = r10;
                    if (C10083v.m14436T(C4004C.f13653n, c18164cMo6096d)) {
                        enumC7258i2 = EnumC7258i.READ_ONLY;
                    } else {
                        if (C10083v.m14436T(C4004C.f13654o, c18164cMo6096d)) {
                            enumC7258i2 = EnumC7258i.MUTABLE;
                        } else {
                            continue;
                        }
                        enumC4015b2 = enumC4015b3;
                        r10 = r23;
                    }
                    if (enumC7258i == null && enumC7258i != enumC7258i2) {
                        enumC7258i = null;
                        break;
                    }
                    enumC7258i = enumC7258i2;
                    enumC4015b2 = enumC4015b3;
                    r10 = r23;
                }
                c4016cM9710e = c7247a0.m9710e();
                c7246a = new C7246a(c7247a0, aVar);
                c4016cM9710e.getClass();
                it2 = iterable2.iterator();
                arrayList = arrayListM9716d;
                c7261l = null;
                while (true) {
                    if (it2.hasNext()) {
                        arrayList2 = arrayList3;
                        c4819i = c4819i2;
                        z14 = z21;
                        c7261l2 = null;
                        break;
                    }
                    arrayList2 = arrayList3;
                    next = it2.next();
                    c4819i = c4819i2;
                    c7261lM6100h = c4016cM9710e.m6100h(next, ((Boolean) c7246a.invoke(next)).booleanValue());
                    if (c7261lM6100h != null) {
                        z14 = z21;
                    } else {
                        interfaceC1436bM6102j = c4016cM9710e.m6102j(next);
                        if (interfaceC1436bM6102j == null) {
                            z14 = z21;
                        } else {
                            enumC4007FM6101i = c4016cM9710e.m6101i(next);
                            if (enumC4007FM6101i == null) {
                                enumC4007FM6101i = c4016cM9710e.f13682a.f13720a.f13727a;
                            }
                            enumC4007FM6101i.getClass();
                            z14 = z21;
                            if (enumC4007FM6101i == EnumC4007F.IGNORE) {
                                c7261lM6100h = null;
                            } else {
                                c7261lM6100h2 = c4016cM9710e.m6100h(interfaceC1436bM6102j, ((Boolean) c7246a.invoke(interfaceC1436bM6102j)).booleanValue());
                                if (c7261lM6100h2 != null) {
                                    if (enumC4007FM6101i == EnumC4007F.WARN) {
                                        z19 = true;
                                    } else {
                                        z19 = false;
                                    }
                                    c4016cM9710e = c4016cM9710e;
                                    c7261l2 = null;
                                    c7261lM6100h = C7261l.m9726a(c7261lM6100h2, null, z19, 1);
                                }
                            }
                            if (c7261l != null) {
                                c7261l = c7261lM6100h;
                            } else if (c7261lM6100h != null && !c7261lM6100h.equals(c7261l)) {
                                boolean z22 = c7261l.f24641b;
                                boolean z23 = c7261lM6100h.f24641b;
                                if (!z23 || z22) {
                                    if (z23 || !z22) {
                                        c7261l = c7261l2;
                                        break;
                                    }
                                    c7261l = c7261lM6100h;
                                }
                            }
                            c4016cM9710e = c4016cM9710e;
                            arrayList3 = arrayList2;
                            z21 = z14;
                            c4819i2 = c4819i;
                        }
                        c4016cM9710e = c4016cM9710e;
                        c7261l2 = null;
                        c7261lM6100h = null;
                        if (c7261l != null) {
                            c7261l = c7261lM6100h;
                        } else if (c7261lM6100h != null) {
                            continue;
                        }
                        c4016cM9710e = c4016cM9710e;
                        arrayList3 = arrayList2;
                        z21 = z14;
                        c4819i2 = c4819i;
                    }
                    c7261l2 = null;
                    if (c7261l != null) {
                        c7261l = c7261lM6100h;
                    } else if (c7261lM6100h != null) {
                        continue;
                    }
                    c4016cM9710e = c4016cM9710e;
                    arrayList3 = arrayList2;
                    z21 = z14;
                    c4819i2 = c4819i;
                }
                if (c7261l != null) {
                    enumC7260k3 = EnumC7260k.NOT_NULL;
                    enumC7260k4 = c7261l.f24640a;
                    if (enumC7260k4 == enumC7260k3 || interfaceC1143g0M30226q == null) {
                        z18 = false;
                    } else {
                        z18 = true;
                    }
                    c7257h = new C7257h(enumC7260k4, enumC7258i, z18, c7261l.f24641b);
                } else {
                    if (!z12 || z13) {
                        enumC4015b4 = enumC4015b3;
                    } else {
                        enumC4015b4 = EnumC4015b.TYPE_USE;
                    }
                    c4037x = aVar.f24622b;
                    if (c4037x != null) {
                        r11 = c4037x.f13724a.get(enumC4015b4);
                    } else {
                        r11 = c7261l2;
                    }
                    if (interfaceC1143g0M30226q != null) {
                        c7261lM9715b = c7247a0.m9715b(interfaceC1143g0M30226q);
                    } else {
                        c7261lM9715b = c7261l2;
                    }
                    if (c7261lM9715b != null) {
                        c7261lM9726a = C7261l.m9726a(c7261lM9715b, EnumC7260k.NOT_NULL, false, 2);
                    } else if (r11 != 0) {
                        c7261lM9726a = r11.f13699a;
                    } else {
                        c7261lM9726a = c7261l2;
                    }
                    if (c7261lM9715b != null) {
                        obj = c7261lM9715b.f24640a;
                    } else {
                        obj = c7261l2;
                    }
                    if (obj == EnumC7260k.NOT_NULL && (interfaceC1143g0M30226q == null || r11 == 0 || !r11.f13701c)) {
                        z15 = false;
                    } else {
                        z15 = true;
                    }
                    if (interfaceC25201l != null || (c7261lM9715b2 = c7247a0.m9715b(interfaceC25201l)) == null) {
                        c7261lM9715b2 = c7261l2;
                    } else if (c7261lM9715b2.f24640a == EnumC7260k.NULLABLE) {
                        c7261lM9715b2 = C7261l.m9726a(c7261lM9715b2, EnumC7260k.FORCE_FLEXIBILITY, false, 2);
                    }
                    if (c7261lM9715b2 != null) {
                        if (c7261lM9726a == null) {
                            c7261lM9726a = c7261lM9715b2;
                        } else {
                            boolean z24 = c7261lM9726a.f24641b;
                            z17 = c7261lM9715b2.f24641b;
                            if (z17 || z24) {
                                if (z17 && z24) {
                                    c7261lM9726a = c7261lM9715b2;
                                } else {
                                    enumC7260k = c7261lM9715b2.f24640a;
                                    enumC7260k2 = c7261lM9726a.f24640a;
                                    if (enumC7260k.compareTo(enumC7260k2) >= 0 && enumC7260k.compareTo(enumC7260k2) > 0) {
                                        c7261lM9726a = c7261lM9715b2;
                                    }
                                }
                            }
                        }
                    }
                    if (c7261lM9726a != null) {
                        r12 = c7261lM9726a.f24640a;
                    } else {
                        r12 = c7261l2;
                    }
                    if (c7261lM9726a == null && c7261lM9726a.f24641b) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    c7257h = new C7257h(r12, enumC7258i, z15, z16);
                }
            } else {
                if (interfaceC25201l == null) {
                    enumC25206qM31311a = null;
                } else {
                    if (!(interfaceC25201l instanceof InterfaceC1143g0)) {
                        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb2.append(interfaceC25201l);
                        sb2.append(", ");
                        throw new IllegalArgumentException(C2491c.m3974c(C19965G.f64588a, interfaceC25201l.getClass(), sb2).toString());
                    }
                    EnumC23596p0 enumC23596p0Mo1861B = ((InterfaceC1143g0) interfaceC25201l).mo1861B();
                    C19981l.m26524f(enumC23596p0Mo1861B, "getVariance(...)");
                    enumC25206qM31311a = C25203n.m31311a(enumC23596p0Mo1861B);
                }
                if (enumC25206qM31311a == EnumC25206q.IN) {
                    c7257h = C7257h.f24634e;
                    i10 = size;
                    arrayList = arrayListM9716d;
                    arrayList2 = arrayList3;
                    c4819i = c4819i2;
                    z14 = z21;
                    c7261l2 = null;
                } else {
                    if (interfaceC25201l == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    iterable = C10085x.f36819a;
                    interfaceC25195f = aVar.f24621a;
                    if (interfaceC25195f != null) {
                        iterableM14463s0 = ((AbstractC23607z) interfaceC25195f).getAnnotations();
                    } else {
                        iterableM14463s0 = iterable;
                    }
                    if (interfaceC25195f != null) {
                        interfaceC1143g0M30226q = null;
                    } else {
                        interfaceC1143g0M30226q = null;
                    }
                    z12 = z11;
                    enumC4015b = EnumC4015b.TYPE_PARAMETER_BOUNDS;
                    i10 = size;
                    enumC4015b2 = c7247a0.f24613d;
                    if (enumC4015b2 == enumC4015b) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z12) {
                        if (!z13) {
                            c4819i2.f16106a.f16090t.getClass();
                        }
                        if (interfaceC1152l != null) {
                            iterable = annotations;
                        }
                        iterableM14463s0 = C10083v.m14463s0(iterable, iterableM14463s0);
                    }
                    C4016c c4016cM9710e3 = c7247a0.m9710e();
                    c4016cM9710e3.getClass();
                    it = iterableM14463s0.iterator();
                    Iterable iterable3 = iterableM14463s0;
                    enumC7258i = null;
                    r10 = c4016cM9710e3;
                    while (true) {
                        if (it.hasNext()) {
                            enumC4015b3 = enumC4015b2;
                            break;
                        }
                        enumC4015b3 = enumC4015b2;
                        c18164cMo6096d = r10.mo6096d(it.next());
                        ?? r24 = r10;
                        if (C10083v.m14436T(C4004C.f13653n, c18164cMo6096d)) {
                            enumC7258i2 = EnumC7258i.READ_ONLY;
                        } else {
                            if (C10083v.m14436T(C4004C.f13654o, c18164cMo6096d)) {
                                enumC7258i2 = EnumC7258i.MUTABLE;
                            } else {
                                continue;
                            }
                            enumC4015b2 = enumC4015b3;
                            r10 = r24;
                        }
                        if (enumC7258i == null) {
                        }
                        enumC7258i = enumC7258i2;
                        enumC4015b2 = enumC4015b3;
                        r10 = r24;
                    }
                    c4016cM9710e = c7247a0.m9710e();
                    c7246a = new C7246a(c7247a0, aVar);
                    c4016cM9710e.getClass();
                    it2 = iterable3.iterator();
                    arrayList = arrayListM9716d;
                    c7261l = null;
                    while (true) {
                        if (it2.hasNext()) {
                            arrayList2 = arrayList3;
                            c4819i = c4819i2;
                            z14 = z21;
                            c7261l2 = null;
                            break;
                        }
                        arrayList2 = arrayList3;
                        next = it2.next();
                        c4819i = c4819i2;
                        c7261lM6100h = c4016cM9710e.m6100h(next, ((Boolean) c7246a.invoke(next)).booleanValue());
                        if (c7261lM6100h != null) {
                            z14 = z21;
                        } else {
                            interfaceC1436bM6102j = c4016cM9710e.m6102j(next);
                            if (interfaceC1436bM6102j == null) {
                                z14 = z21;
                            } else {
                                enumC4007FM6101i = c4016cM9710e.m6101i(next);
                                if (enumC4007FM6101i == null) {
                                    enumC4007FM6101i = c4016cM9710e.f13682a.f13720a.f13727a;
                                }
                                enumC4007FM6101i.getClass();
                                z14 = z21;
                                if (enumC4007FM6101i == EnumC4007F.IGNORE) {
                                    c7261lM6100h = null;
                                } else {
                                    c7261lM6100h2 = c4016cM9710e.m6100h(interfaceC1436bM6102j, ((Boolean) c7246a.invoke(interfaceC1436bM6102j)).booleanValue());
                                    if (c7261lM6100h2 != null) {
                                        if (enumC4007FM6101i == EnumC4007F.WARN) {
                                            z19 = true;
                                        } else {
                                            z19 = false;
                                        }
                                        c4016cM9710e = c4016cM9710e;
                                        c7261l2 = null;
                                        c7261lM6100h = C7261l.m9726a(c7261lM6100h2, null, z19, 1);
                                    }
                                }
                                if (c7261l != null) {
                                    c7261l = c7261lM6100h;
                                } else if (c7261lM6100h != null) {
                                    continue;
                                }
                                c4016cM9710e = c4016cM9710e;
                                arrayList3 = arrayList2;
                                z21 = z14;
                                c4819i2 = c4819i;
                            }
                            c4016cM9710e = c4016cM9710e;
                            c7261l2 = null;
                            c7261lM6100h = null;
                            if (c7261l != null) {
                                c7261l = c7261lM6100h;
                            } else if (c7261lM6100h != null) {
                                continue;
                            }
                            c4016cM9710e = c4016cM9710e;
                            arrayList3 = arrayList2;
                            z21 = z14;
                            c4819i2 = c4819i;
                        }
                        c7261l2 = null;
                        if (c7261l != null) {
                            c7261l = c7261lM6100h;
                        } else if (c7261lM6100h != null) {
                            continue;
                        }
                        c4016cM9710e = c4016cM9710e;
                        arrayList3 = arrayList2;
                        z21 = z14;
                        c4819i2 = c4819i;
                    }
                    if (c7261l != null) {
                        enumC7260k3 = EnumC7260k.NOT_NULL;
                        enumC7260k4 = c7261l.f24640a;
                        if (enumC7260k4 == enumC7260k3) {
                            z18 = false;
                        } else {
                            z18 = false;
                        }
                        c7257h = new C7257h(enumC7260k4, enumC7258i, z18, c7261l.f24641b);
                    } else {
                        if (z12) {
                            enumC4015b4 = enumC4015b3;
                        } else {
                            enumC4015b4 = enumC4015b3;
                        }
                        c4037x = aVar.f24622b;
                        if (c4037x != null) {
                            r11 = c4037x.f13724a.get(enumC4015b4);
                        } else {
                            r11 = c7261l2;
                        }
                        if (interfaceC1143g0M30226q != null) {
                            c7261lM9715b = c7247a0.m9715b(interfaceC1143g0M30226q);
                        } else {
                            c7261lM9715b = c7261l2;
                        }
                        if (c7261lM9715b != null) {
                            c7261lM9726a = C7261l.m9726a(c7261lM9715b, EnumC7260k.NOT_NULL, false, 2);
                        } else if (r11 != 0) {
                            c7261lM9726a = r11.f13699a;
                        } else {
                            c7261lM9726a = c7261l2;
                        }
                        if (c7261lM9715b != null) {
                            obj = c7261lM9715b.f24640a;
                        } else {
                            obj = c7261l2;
                        }
                        if (obj == EnumC7260k.NOT_NULL) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        if (interfaceC25201l != null) {
                            c7261lM9715b2 = c7261l2;
                        } else {
                            c7261lM9715b2 = c7261l2;
                        }
                        if (c7261lM9715b2 != null) {
                            if (c7261lM9726a == null) {
                                c7261lM9726a = c7261lM9715b2;
                            } else {
                                boolean z25 = c7261lM9726a.f24641b;
                                z17 = c7261lM9715b2.f24641b;
                                if (z17) {
                                    if (z17) {
                                        enumC7260k = c7261lM9715b2.f24640a;
                                        enumC7260k2 = c7261lM9726a.f24640a;
                                        if (enumC7260k.compareTo(enumC7260k2) >= 0) {
                                            c7261lM9726a = c7261lM9715b2;
                                        }
                                    } else {
                                        enumC7260k = c7261lM9715b2.f24640a;
                                        enumC7260k2 = c7261lM9726a.f24640a;
                                        if (enumC7260k.compareTo(enumC7260k2) >= 0) {
                                            c7261lM9726a = c7261lM9715b2;
                                        }
                                    }
                                } else if (z17) {
                                    enumC7260k = c7261lM9715b2.f24640a;
                                    enumC7260k2 = c7261lM9726a.f24640a;
                                    if (enumC7260k.compareTo(enumC7260k2) >= 0) {
                                        c7261lM9726a = c7261lM9715b2;
                                    }
                                } else {
                                    enumC7260k = c7261lM9715b2.f24640a;
                                    enumC7260k2 = c7261lM9726a.f24640a;
                                    if (enumC7260k.compareTo(enumC7260k2) >= 0) {
                                        c7261lM9726a = c7261lM9715b2;
                                    }
                                }
                            }
                        }
                        if (c7261lM9726a != null) {
                            r12 = c7261lM9726a.f24640a;
                        } else {
                            r12 = c7261l2;
                        }
                        if (c7261lM9726a == null) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        c7257h = new C7257h(r12, enumC7258i, z15, z16);
                    }
                }
            }
            ArrayList<C7257h> arrayList4 = new ArrayList();
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                AbstractC7252d.a aVar2 = (AbstractC7252d.a) C10083v.m14449e0(i11, (List) it5.next());
                if (aVar2 == null || (interfaceC25195f2 = aVar2.f24621a) == null) {
                    c7257h2 = c7261l2;
                } else {
                    EnumC7260k enumC7260kM9714c = AbstractC7252d.m9714c(interfaceC25195f2);
                    if (enumC7260kM9714c == null) {
                        AbstractC23607z abstractC23607zM6869j = C4569o.m6869j((AbstractC23607z) interfaceC25195f2);
                        M9714c = abstractC23607zM6869j != null ? AbstractC7252d.m9714c(abstractC23607zM6869j) : c7261l2;
                    } else {
                        M9714c = enumC7260kM9714c;
                    }
                    String str = C0880c.f2903a;
                    c7257h2 = new C7257h(M9714c, C0880c.f2913k.containsKey(c7247a0.m9711f(c23854r.mo25038s(interfaceC25195f2))) ? EnumC7258i.READ_ONLY : C0880c.f2912j.containsKey(c7247a0.m9711f(c23854r.mo24998U(interfaceC25195f2))) ? EnumC7258i.MUTABLE : c7261l2, c23854r.mo24994Q(interfaceC25195f2) || (((AbstractC23607z) interfaceC25195f2).mo29958K0() instanceof C7259j), M9714c != enumC7260kM9714c);
                }
                if (c7257h2 != null) {
                    arrayList4.add(c7257h2);
                }
            }
            boolean z26 = i11 == 0 && z14;
            boolean z27 = i11 == 0 && (interfaceC1152l instanceof InterfaceC1157n0) && ((InterfaceC1157n0) interfaceC1152l).mo1907t0() != null;
            ArrayList arrayList5 = new ArrayList();
            for (C7257h c7257h3 : arrayList4) {
                Object obj2 = c7257h3.f24638d ? c7261l2 : c7257h3.f24635a;
                if (obj2 != null) {
                    arrayList5.add(obj2);
                }
            }
            Set setM14433R0 = C10083v.m14433R0(arrayList5);
            boolean z28 = c7257h.f24638d;
            EnumC7260k enumC7260k6 = c7257h.f24635a;
            ?? r13 = z28 ? c7261l2 : enumC7260k6;
            EnumC7260k enumC7260k7 = EnumC7260k.FORCE_FLEXIBILITY;
            if (r13 != enumC7260k7) {
                enumC7260k7 = (EnumC7260k) C13012j.m16723h(setM14433R0, EnumC7260k.NOT_NULL, EnumC7260k.NULLABLE, r13, z26);
            }
            if (enumC7260k7 == null) {
                ArrayList arrayList6 = new ArrayList();
                Iterator it6 = arrayList4.iterator();
                while (it6.hasNext()) {
                    EnumC7260k enumC7260k8 = ((C7257h) it6.next()).f24635a;
                    if (enumC7260k8 != null) {
                        arrayList6.add(enumC7260k8);
                    }
                }
                Set setM14433R1 = C10083v.m14433R0(arrayList6);
                enumC7260k5 = EnumC7260k.FORCE_FLEXIBILITY;
                if (enumC7260k6 != enumC7260k5) {
                    enumC7260k5 = (EnumC7260k) C13012j.m16723h(setM14433R1, EnumC7260k.NOT_NULL, EnumC7260k.NULLABLE, enumC7260k6, z26);
                }
            } else {
                enumC7260k5 = enumC7260k7;
            }
            ArrayList arrayList7 = new ArrayList();
            Iterator it7 = arrayList4.iterator();
            while (it7.hasNext()) {
                EnumC7258i enumC7258i3 = ((C7257h) it7.next()).f24636b;
                if (enumC7258i3 != null) {
                    arrayList7.add(enumC7258i3);
                }
            }
            EnumC7258i enumC7258i4 = (EnumC7258i) C13012j.m16723h(C10083v.m14433R0(arrayList7), EnumC7258i.MUTABLE, EnumC7258i.READ_ONLY, c7257h.f24636b, z26);
            ?? r14 = (enumC7260k5 == null || z10 || (z27 && enumC7260k5 == EnumC7260k.NULLABLE)) ? c7261l2 : enumC7260k5;
            if (r14 != EnumC7260k.NOT_NULL) {
                z20 = false;
            } else {
                if (!c7257h.f24637c) {
                    if (!arrayList4.isEmpty()) {
                        Iterator it8 = arrayList4.iterator();
                        while (true) {
                            if (it8.hasNext()) {
                                if (((C7257h) it8.next()).f24637c) {
                                }
                            }
                        }
                    }
                    z20 = false;
                }
                z20 = true;
            }
            c7257hArr[i11] = new C7257h(r14, enumC7258i4, z20, (r14 == 0 || enumC7260k7 == enumC7260k5) ? false : true);
            i11++;
            size = i10;
            arrayListM9716d = arrayList;
            arrayList3 = arrayList2;
            z21 = z14;
            c4819i2 = c4819i;
        }
        return C7256g.m9718b(abstractC23607z.mo29958K0(), new C7248b(c7251c0, 0, c7257hArr), 0, c7247a0.f24614e).f24629a;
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
    /* JADX INFO: renamed from: c */
    public final ArrayList m9705c(C4819i c10, Collection collection) {
        InterfaceC1441g annotations;
        AbstractC23607z type;
        C7238S c7238s;
        boolean z10;
        String str;
        ArrayList arrayList;
        String str2;
        ArrayList arrayList2;
        InterfaceC1124U interfaceC1124U;
        EnumC4015b enumC4015b;
        C7251c0 c7251c0;
        InterfaceC4668a interfaceC4668a;
        AbstractC23607z abstractC23607zM9703a;
        AbstractC23607z returnType;
        C7243X c7243x;
        boolean z11;
        Pair pair;
        ArrayList arrayList3;
        int i10;
        int i11;
        int i12;
        AbstractC23607z type2;
        InterfaceC1127X interfaceC1127XMo1853O;
        InterfaceC1127X interfaceC1127XMo1853O2;
        boolean zM29945c;
        List<InterfaceC1157n0> list;
        Iterator<T> it;
        AbstractC23607z type3;
        boolean z12;
        AbstractC23607z type4;
        C7251c0 c7251c1;
        C4819i c4819iM1366g;
        List<C7251c0> list2;
        C1996U c1996u;
        C19981l.m26525g(c10, "c");
        Collection<InterfaceC1132b> collection2 = collection;
        int i13 = 10;
        ArrayList arrayList4 = new ArrayList(C10077p.m14397A(collection2, 10));
        for (InterfaceC1132b interfaceC1132bMo6920u0 : collection2) {
            if (interfaceC1132bMo6920u0 instanceof InterfaceC4668a) {
                boolean z13 = true;
                if (interfaceC1132bMo6920u0.getKind() == InterfaceC1132b.a.FAKE_OVERRIDE && interfaceC1132bMo6920u0.mo1846a().mo1857k().size() == 1) {
                    i10 = i13;
                } else {
                    InterfaceC1144h interfaceC1144hM812h = C0433a.m812h(interfaceC1132bMo6920u0);
                    if (interfaceC1144hM812h == null) {
                        annotations = interfaceC1132bMo6920u0.getAnnotations();
                    } else {
                        C5471n c5471n = interfaceC1144hM812h instanceof C5471n ? (C5471n) interfaceC1144hM812h : null;
                        List list3 = c5471n != null ? (List) c5471n.f18657l.getValue() : null;
                        List list4 = list3;
                        if (list4 == null || list4.isEmpty()) {
                            annotations = interfaceC1132bMo6920u0.getAnnotations();
                        } else {
                            List list5 = list3;
                            ArrayList arrayList5 = new ArrayList(C10077p.m14397A(list5, i13));
                            Iterator it2 = list5.iterator();
                            while (it2.hasNext()) {
                                arrayList5.add(new C5466i(c10, (InterfaceC6840a) it2.next(), true));
                            }
                            ArrayList arrayListM14463s0 = C10083v.m14463s0(interfaceC1132bMo6920u0.getAnnotations(), arrayList5);
                            annotations = arrayListM14463s0.isEmpty() ? InterfaceC1441g.a.f4468a : new C1442h(arrayListM14463s0);
                        }
                    }
                    C4819i c4819iM1366g2 = C0748c.m1366g(c10, annotations);
                    InterfaceC1130a interfaceC1130a = (!(interfaceC1132bMo6920u0 instanceof C4673f) || (c1996u = ((C1995T) interfaceC1132bMo6920u0).f6500Y) == null || c1996u.f6483e) ? interfaceC1132bMo6920u0 : c1996u;
                    if (interfaceC1132bMo6920u0.mo1853O() != null) {
                        InterfaceC1168v interfaceC1168v = interfaceC1130a instanceof InterfaceC1168v ? (InterfaceC1168v) interfaceC1130a : null;
                        InterfaceC1130a interfaceC1130a2 = interfaceC1168v != null ? (InterfaceC1157n0) interfaceC1168v.mo1856g0(C4672e.f15685i0) : null;
                        type = m9703a((InterfaceC4668a) interfaceC1132bMo6920u0, interfaceC1130a2, false, interfaceC1130a2 != null ? C0748c.m1366g(c4819iM1366g2, interfaceC1130a2.getAnnotations()) : c4819iM1366g2, EnumC4015b.VALUE_PARAMETER, null, false, C7239T.f24595a);
                    } else {
                        type = null;
                    }
                    C4672e c4672e = interfaceC1132bMo6920u0 instanceof C4672e ? (C4672e) interfaceC1132bMo6920u0 : null;
                    if (c4672e != null) {
                        InterfaceC1150k interfaceC1150kMo1223d = c4672e.mo1223d();
                        C19981l.m26523e(interfaceC1150kMo1223d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        String strM16753p = C13018p.m16753p((InterfaceC1138e) interfaceC1150kMo1223d, C7511y.m9961a(c4672e, 3));
                        if (strM16753p == null || (c7238s = (C7238S) C7237Q.f24590d.get(strM16753p)) == null) {
                            c7238s = null;
                        } else {
                            String str3 = c7238s.f24593c;
                            if (str3 != null && !C1732w.m2973E(str3, "2.", false)) {
                                throw new IllegalStateException("Check failed.");
                            }
                            if (str3 != null) {
                                c7238s = c7238s.f24594d;
                            }
                        }
                    } else {
                        c7238s = null;
                    }
                    if (c7238s != null) {
                        c7238s.f24592b.size();
                        ((C4672e) interfaceC1132bMo6920u0).mo1855g().size();
                    }
                    C4036w javaTypeEnhancementState = c10.f16106a.f16092v;
                    C19981l.m26525g(javaTypeEnhancementState, "javaTypeEnhancementState");
                    if (javaTypeEnhancementState.f13721b.invoke(C4034u.f13711a) == EnumC4007F.STRICT) {
                        if ((interfaceC1132bMo6920u0 instanceof InterfaceC1168v) && C19981l.m26521c(interfaceC1132bMo6920u0.mo1856g0(C4672e.f15686j0), Boolean.TRUE)) {
                            z10 = true;
                        }
                        List<InterfaceC1157n0> listMo1855g = interfaceC1130a.mo1855g();
                        str = "getValueParameters(...)";
                        C19981l.m26524f(listMo1855g, "getValueParameters(...)");
                        List<InterfaceC1157n0> list6 = listMo1855g;
                        arrayList = new ArrayList(C10077p.m14397A(list6, i13));
                        for (InterfaceC1157n0 interfaceC1157n0 : list6) {
                            if (c7238s != null || (list2 = c7238s.f24592b) == null) {
                                c7251c1 = null;
                            } else {
                                c7251c1 = (C7251c0) C10083v.m14449e0(interfaceC1157n0.getIndex(), list2);
                            }
                            InterfaceC21233l c7240u = new C7240U(interfaceC1157n0, 0);
                            ArrayList arrayList6 = arrayList;
                            InterfaceC4668a interfaceC4668a2 = (InterfaceC4668a) interfaceC1132bMo6920u0;
                            if (interfaceC1157n0 != null) {
                                c4819iM1366g = C0748c.m1366g(c4819iM1366g2, interfaceC1157n0.getAnnotations());
                            } else {
                                c4819iM1366g = c4819iM1366g2;
                            }
                            arrayList6.add(m9703a(interfaceC4668a2, interfaceC1157n0, false, c4819iM1366g, EnumC4015b.VALUE_PARAMETER, c7251c1, z10, c7240u));
                            str = str;
                            arrayList = arrayList6;
                        }
                        str2 = str;
                        arrayList2 = arrayList;
                        if (interfaceC1132bMo6920u0 instanceof InterfaceC1124U) {
                            interfaceC1124U = (InterfaceC1124U) interfaceC1132bMo6920u0;
                        } else {
                            interfaceC1124U = null;
                        }
                        if (interfaceC1124U == null && C3874b0.m5962g(interfaceC1124U)) {
                            enumC4015b = EnumC4015b.FIELD;
                        } else {
                            enumC4015b = EnumC4015b.METHOD_RETURN_TYPE;
                        }
                        EnumC4015b enumC4015b2 = enumC4015b;
                        if (c7238s != null) {
                            c7251c0 = c7238s.f24591a;
                        } else {
                            c7251c0 = null;
                        }
                        interfaceC4668a = (InterfaceC4668a) interfaceC1132bMo6920u0;
                        abstractC23607zM9703a = m9703a(interfaceC4668a, interfaceC1130a, true, c4819iM1366g2, enumC4015b2, c7251c0, false, C7241V.f24598a);
                        returnType = interfaceC1132bMo6920u0.getReturnType();
                        C19981l.m26522d(returnType);
                        c7243x = C7243X.f24600a;
                        if (C23590m0.m29945c(returnType, c7243x, null)) {
                            z11 = true;
                        } else {
                            interfaceC1127XMo1853O2 = interfaceC1132bMo6920u0.mo1853O();
                            if (interfaceC1127XMo1853O2 != null || (type4 = interfaceC1127XMo1853O2.getType()) == null) {
                                zM29945c = false;
                            } else {
                                zM29945c = C23590m0.m29945c(type4, c7243x, null);
                            }
                            if (zM29945c) {
                                z11 = true;
                            } else {
                                List<InterfaceC1157n0> listMo1855g2 = interfaceC1132bMo6920u0.mo1855g();
                                C19981l.m26524f(listMo1855g2, str2);
                                list = listMo1855g2;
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
                                    type3 = ((InterfaceC1157n0) it.next()).getType();
                                    C19981l.m26524f(type3, "getType(...)");
                                    if (C23590m0.m29945c(type3, c7243x, null)) {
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
                            pair = new Pair(C19571c.f62866a, new C4023j(interfaceC4668a));
                        } else {
                            pair = null;
                        }
                        if (type == null || abstractC23607zM9703a != null) {
                            InterfaceC4668a interfaceC4668a3 = (InterfaceC4668a) interfaceC1132bMo6920u0;
                            if (type == null) {
                                interfaceC1127XMo1853O = interfaceC1132bMo6920u0.mo1853O();
                                if (interfaceC1127XMo1853O != null) {
                                    type = interfaceC1127XMo1853O.getType();
                                } else {
                                    type = null;
                                }
                            }
                            i10 = 10;
                            arrayList3 = new ArrayList(C10077p.m14397A(arrayList2, 10));
                            i11 = 0;
                            for (Object obj : arrayList2) {
                                i12 = i11 + 1;
                                if (i11 >= 0) {
                                    C10076o.m14396z();
                                    throw null;
                                }
                                type2 = (AbstractC23607z) obj;
                                if (type2 == null) {
                                    type2 = interfaceC1132bMo6920u0.mo1855g().get(i11).getType();
                                    C19981l.m26524f(type2, "getType(...)");
                                }
                                arrayList3.add(type2);
                                i11 = i12;
                            }
                            if (abstractC23607zM9703a == null) {
                                abstractC23607zM9703a = interfaceC1132bMo6920u0.getReturnType();
                                C19981l.m26522d(abstractC23607zM9703a);
                            }
                            interfaceC1132bMo6920u0 = interfaceC4668a3.mo6920u0(type, arrayList3, abstractC23607zM9703a, pair);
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
                            } while (!(((AbstractC23607z) it3.next()) != null));
                            if (z13 || pair != null) {
                                InterfaceC4668a interfaceC4668a4 = (InterfaceC4668a) interfaceC1132bMo6920u0;
                                if (type == null) {
                                    interfaceC1127XMo1853O = interfaceC1132bMo6920u0.mo1853O();
                                    if (interfaceC1127XMo1853O != null) {
                                        type = interfaceC1127XMo1853O.getType();
                                    } else {
                                        type = null;
                                    }
                                }
                                i10 = 10;
                                arrayList3 = new ArrayList(C10077p.m14397A(arrayList2, 10));
                                i11 = 0;
                                while (r6.hasNext()) {
                                    i12 = i11 + 1;
                                    if (i11 >= 0) {
                                        C10076o.m14396z();
                                        throw null;
                                    }
                                    type2 = (AbstractC23607z) obj;
                                    if (type2 == null) {
                                        type2 = interfaceC1132bMo6920u0.mo1855g().get(i11).getType();
                                        C19981l.m26524f(type2, "getType(...)");
                                    }
                                    arrayList3.add(type2);
                                    i11 = i12;
                                }
                                if (abstractC23607zM9703a == null) {
                                    abstractC23607zM9703a = interfaceC1132bMo6920u0.getReturnType();
                                    C19981l.m26522d(abstractC23607zM9703a);
                                }
                                interfaceC1132bMo6920u0 = interfaceC4668a4.mo6920u0(type, arrayList3, abstractC23607zM9703a, pair);
                            } else {
                                i10 = 10;
                            }
                        }
                    } else {
                        c4819iM1366g2.f16106a.f16090t.getClass();
                    }
                    z10 = false;
                    List<InterfaceC1157n0> listMo1855g3 = interfaceC1130a.mo1855g();
                    str = "getValueParameters(...)";
                    C19981l.m26524f(listMo1855g3, "getValueParameters(...)");
                    List<InterfaceC1157n0> list7 = listMo1855g3;
                    arrayList = new ArrayList(C10077p.m14397A(list7, i13));
                    while (r11.hasNext()) {
                        if (c7238s != null) {
                            c7251c1 = null;
                        } else {
                            c7251c1 = null;
                        }
                        InterfaceC21233l c7240u2 = new C7240U(interfaceC1157n0, 0);
                        ArrayList arrayList7 = arrayList;
                        InterfaceC4668a interfaceC4668a5 = (InterfaceC4668a) interfaceC1132bMo6920u0;
                        if (interfaceC1157n0 != null) {
                            c4819iM1366g = C0748c.m1366g(c4819iM1366g2, interfaceC1157n0.getAnnotations());
                        } else {
                            c4819iM1366g = c4819iM1366g2;
                        }
                        arrayList7.add(m9703a(interfaceC4668a5, interfaceC1157n0, false, c4819iM1366g, EnumC4015b.VALUE_PARAMETER, c7251c1, z10, c7240u2));
                        str = str;
                        arrayList = arrayList7;
                    }
                    str2 = str;
                    arrayList2 = arrayList;
                    if (interfaceC1132bMo6920u0 instanceof InterfaceC1124U) {
                        interfaceC1124U = (InterfaceC1124U) interfaceC1132bMo6920u0;
                    } else {
                        interfaceC1124U = null;
                    }
                    if (interfaceC1124U == null) {
                        enumC4015b = EnumC4015b.METHOD_RETURN_TYPE;
                    } else {
                        enumC4015b = EnumC4015b.METHOD_RETURN_TYPE;
                    }
                    EnumC4015b enumC4015b3 = enumC4015b;
                    if (c7238s != null) {
                        c7251c0 = c7238s.f24591a;
                    } else {
                        c7251c0 = null;
                    }
                    interfaceC4668a = (InterfaceC4668a) interfaceC1132bMo6920u0;
                    abstractC23607zM9703a = m9703a(interfaceC4668a, interfaceC1130a, true, c4819iM1366g2, enumC4015b3, c7251c0, false, C7241V.f24598a);
                    returnType = interfaceC1132bMo6920u0.getReturnType();
                    C19981l.m26522d(returnType);
                    c7243x = C7243X.f24600a;
                    if (C23590m0.m29945c(returnType, c7243x, null)) {
                        z11 = true;
                    } else {
                        interfaceC1127XMo1853O2 = interfaceC1132bMo6920u0.mo1853O();
                        if (interfaceC1127XMo1853O2 != null) {
                            zM29945c = false;
                        } else {
                            zM29945c = false;
                        }
                        if (zM29945c) {
                            List<InterfaceC1157n0> listMo1855g4 = interfaceC1132bMo6920u0.mo1855g();
                            C19981l.m26524f(listMo1855g4, str2);
                            list = listMo1855g4;
                            if (!(list instanceof Collection)) {
                                it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z12 = false;
                                        break;
                                    }
                                    type3 = ((InterfaceC1157n0) it.next()).getType();
                                    C19981l.m26524f(type3, "getType(...)");
                                    if (C23590m0.m29945c(type3, c7243x, null)) {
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
                                    type3 = ((InterfaceC1157n0) it.next()).getType();
                                    C19981l.m26524f(type3, "getType(...)");
                                    if (C23590m0.m29945c(type3, c7243x, null)) {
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
                        pair = new Pair(C19571c.f62866a, new C4023j(interfaceC4668a));
                    } else {
                        pair = null;
                    }
                    if (type == null) {
                        InterfaceC4668a interfaceC4668a6 = (InterfaceC4668a) interfaceC1132bMo6920u0;
                        if (type == null) {
                            interfaceC1127XMo1853O = interfaceC1132bMo6920u0.mo1853O();
                            if (interfaceC1127XMo1853O != null) {
                                type = interfaceC1127XMo1853O.getType();
                            } else {
                                type = null;
                            }
                        }
                        i10 = 10;
                        arrayList3 = new ArrayList(C10077p.m14397A(arrayList2, 10));
                        i11 = 0;
                        while (r6.hasNext()) {
                            i12 = i11 + 1;
                            if (i11 >= 0) {
                                C10076o.m14396z();
                                throw null;
                            }
                            type2 = (AbstractC23607z) obj;
                            if (type2 == null) {
                                type2 = interfaceC1132bMo6920u0.mo1855g().get(i11).getType();
                                C19981l.m26524f(type2, "getType(...)");
                            }
                            arrayList3.add(type2);
                            i11 = i12;
                        }
                        if (abstractC23607zM9703a == null) {
                            abstractC23607zM9703a = interfaceC1132bMo6920u0.getReturnType();
                            C19981l.m26522d(abstractC23607zM9703a);
                        }
                        interfaceC1132bMo6920u0 = interfaceC4668a6.mo6920u0(type, arrayList3, abstractC23607zM9703a, pair);
                    } else {
                        InterfaceC4668a interfaceC4668a7 = (InterfaceC4668a) interfaceC1132bMo6920u0;
                        if (type == null) {
                            interfaceC1127XMo1853O = interfaceC1132bMo6920u0.mo1853O();
                            if (interfaceC1127XMo1853O != null) {
                                type = interfaceC1127XMo1853O.getType();
                            } else {
                                type = null;
                            }
                        }
                        i10 = 10;
                        arrayList3 = new ArrayList(C10077p.m14397A(arrayList2, 10));
                        i11 = 0;
                        while (r6.hasNext()) {
                            i12 = i11 + 1;
                            if (i11 >= 0) {
                                C10076o.m14396z();
                                throw null;
                            }
                            type2 = (AbstractC23607z) obj;
                            if (type2 == null) {
                                type2 = interfaceC1132bMo6920u0.mo1855g().get(i11).getType();
                                C19981l.m26524f(type2, "getType(...)");
                            }
                            arrayList3.add(type2);
                            i11 = i12;
                        }
                        if (abstractC23607zM9703a == null) {
                            abstractC23607zM9703a = interfaceC1132bMo6920u0.getReturnType();
                            C19981l.m26522d(abstractC23607zM9703a);
                        }
                        interfaceC1132bMo6920u0 = interfaceC4668a7.mo6920u0(type, arrayList3, abstractC23607zM9703a, pair);
                    }
                }
            } else {
                i10 = i13;
            }
            arrayList4.add(interfaceC1132bMo6920u0);
            i13 = i10;
        }
        return arrayList4;
    }
}
