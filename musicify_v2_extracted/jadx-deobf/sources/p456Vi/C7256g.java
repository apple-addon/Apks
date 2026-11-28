package p456Vi;

import ai.C8537n;
import bi.C10075n;
import bi.C10077p;
import bi.C10083v;
import dj.C18164c;
import dj.C18165d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p084Di.C0880c;
import p084Di.C0881d;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p127Fi.C1448n;
import p127Fi.InterfaceC1441g;
import p149Gj.C1725p;
import p234L0.C3408a;
import p315P0.C4569o;
import p395Si.C6216i;
import p649g1.C18623c;
import p659gj.C18789h;
import p738kj.C19955d;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23601t;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.C23561W;
import p903uj.C23590m0;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23563Y;
import p903uj.InterfaceC23572d0;

/* JADX INFO: renamed from: Vi.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7256g {

    /* JADX INFO: renamed from: Vi.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final AbstractC23594o0 f24629a;

        /* JADX INFO: renamed from: b */
        public final int f24630b;

        public a(AbstractC23594o0 abstractC23594o0, int i10) {
            this.f24629a = abstractC23594o0;
            this.f24630b = i10;
        }
    }

    /* JADX INFO: renamed from: Vi.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final AbstractC23547H f24631a;

        /* JADX INFO: renamed from: b */
        public final int f24632b;

        /* JADX INFO: renamed from: c */
        public final boolean f24633c;

        public b(AbstractC23547H abstractC23547H, int i10, boolean z10) {
            this.f24631a = abstractC23547H;
            this.f24632b = i10;
            this.f24633c = z10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX INFO: renamed from: a */
    public static b m9717a(AbstractC23547H abstractC23547H, C7248b c7248b, int i10, EnumC7249b0 enumC7249b0, boolean z10, boolean z11) {
        InterfaceC1138e interfaceC1138eM1542a;
        Boolean bool;
        InterfaceC23563Y interfaceC23563YMo25157n0;
        a aVar;
        InterfaceC23572d0 interfaceC23572d0M29952j;
        C7248b c7248b2 = c7248b;
        ?? r10 = 0;
        C19981l.m26525g(enumC7249b0, "<this>");
        EnumC7249b0 enumC7249b1 = EnumC7249b0.INFLEXIBLE;
        boolean z12 = enumC7249b0 != enumC7249b1;
        boolean z13 = (z11 && z10) ? false : true;
        AbstractC23594o0 abstractC23594o0 = null;
        if (!z12 && abstractC23547H.mo25158y().isEmpty()) {
            return new b(null, 1, false);
        }
        InterfaceC1144h interfaceC1144hMo1235d = abstractC23547H.mo25157n0().mo1235d();
        if (interfaceC1144hMo1235d == null) {
            return new b(null, 1, false);
        }
        C7257h c7257h = (C7257h) c7248b2.invoke(Integer.valueOf(i10));
        C7255f c7255f = C7253d0.f24624a;
        if (enumC7249b0 == enumC7249b1 || !(interfaceC1144hMo1235d instanceof InterfaceC1138e)) {
            interfaceC1138eM1542a = null;
        } else if (c7257h.f24636b == EnumC7258i.READ_ONLY && enumC7249b0 == EnumC7249b0.FLEXIBLE_LOWER) {
            InterfaceC1138e interfaceC1138e = (InterfaceC1138e) interfaceC1144hMo1235d;
            String str = C0880c.f2903a;
            C18165d c18165dM24931g = C18789h.m24931g(interfaceC1138e);
            HashMap<C18165d, C18164c> map = C0880c.f2912j;
            if (map.containsKey(c18165dM24931g)) {
                C18164c c18164c = map.get(C18789h.m24931g(interfaceC1138e));
                if (c18164c == null) {
                    throw new IllegalArgumentException("Given class " + interfaceC1138e + " is not a mutable collection");
                }
                interfaceC1138eM1542a = C19955d.m26451e(interfaceC1138e).m778j(c18164c);
            } else if (c7257h.f24636b == EnumC7258i.MUTABLE) {
                interfaceC1138eM1542a = null;
            } else {
                interfaceC1138eM1542a = null;
            }
        } else if (c7257h.f24636b == EnumC7258i.MUTABLE || enumC7249b0 != EnumC7249b0.FLEXIBLE_UPPER) {
            interfaceC1138eM1542a = null;
        } else {
            InterfaceC1138e interfaceC1138e2 = (InterfaceC1138e) interfaceC1144hMo1235d;
            String str2 = C0880c.f2903a;
            if (C0880c.f2913k.containsKey(C18789h.m24931g(interfaceC1138e2))) {
                interfaceC1138eM1542a = C0881d.m1542a(interfaceC1138e2);
            } else {
                interfaceC1138eM1542a = null;
            }
        }
        if (enumC7249b0 == enumC7249b1) {
            bool = null;
        } else {
            EnumC7260k enumC7260k = c7257h.f24635a;
            int i11 = enumC7260k == null ? -1 : C7253d0.a.f24626a[enumC7260k.ordinal()];
            if (i11 == 1) {
                bool = Boolean.TRUE;
            } else if (i11 != 2) {
                bool = null;
            } else {
                bool = Boolean.FALSE;
            }
        }
        if (interfaceC1138eM1542a == null || (interfaceC23563YMo25157n0 = interfaceC1138eM1542a.mo1227i()) == null) {
            interfaceC23563YMo25157n0 = abstractC23547H.mo25157n0();
        }
        int i12 = i10 + 1;
        List<InterfaceC23572d0> listMo25158y = abstractC23547H.mo25158y();
        List<InterfaceC1143g0> parameters = interfaceC23563YMo25157n0.getParameters();
        C19981l.m26524f(parameters, "getParameters(...)");
        List<InterfaceC1143g0> list = parameters;
        Iterator<T> it = listMo25158y.iterator();
        Iterator<T> it2 = list.iterator();
        ArrayList arrayList = new ArrayList(Math.min(C10077p.m14397A(listMo25158y, 10), C10077p.m14397A(list, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            InterfaceC1143g0 interfaceC1143g0 = (InterfaceC1143g0) it2.next();
            InterfaceC23572d0 interfaceC23572d0 = (InterfaceC23572d0) next;
            if (!z13) {
                aVar = new a(abstractC23594o0, r10);
            } else if (!interfaceC23572d0.mo29882b()) {
                aVar = m9718b(interfaceC23572d0.getType().mo29958K0(), c7248b2, i12, z11);
            } else if (((C7257h) c7248b2.invoke(Integer.valueOf(i12))).f24635a == EnumC7260k.FORCE_FLEXIBILITY) {
                AbstractC23594o0 abstractC23594o0Mo29958K0 = interfaceC23572d0.getType().mo29958K0();
                aVar = new a(C23542C.m29868a(C3408a.m5313r(abstractC23594o0Mo29958K0).mo8493L0(r10), C3408a.m5319x(abstractC23594o0Mo29958K0).mo8493L0(true)), 1);
            } else {
                aVar = new a(null, 1);
            }
            i12 += aVar.f24630b;
            AbstractC23594o0 abstractC23594o1 = aVar.f24629a;
            if (abstractC23594o1 != null) {
                EnumC23596p0 enumC23596p0Mo29883c = interfaceC23572d0.mo29883c();
                C19981l.m26524f(enumC23596p0Mo29883c, "getProjectionKind(...)");
                interfaceC23572d0M29952j = C0748c.m1367h(abstractC23594o1, enumC23596p0Mo29883c, interfaceC1143g0);
            } else if (interfaceC1138eM1542a == null || interfaceC23572d0.mo29882b()) {
                interfaceC23572d0M29952j = interfaceC1138eM1542a != null ? C23590m0.m29952j(interfaceC1143g0) : null;
            } else {
                AbstractC23607z type = interfaceC23572d0.getType();
                C19981l.m26524f(type, "getType(...)");
                EnumC23596p0 enumC23596p0Mo29883c2 = interfaceC23572d0.mo29883c();
                C19981l.m26524f(enumC23596p0Mo29883c2, "getProjectionKind(...)");
                interfaceC23572d0M29952j = C0748c.m1367h(type, enumC23596p0Mo29883c2, interfaceC1143g0);
            }
            arrayList.add(interfaceC23572d0M29952j);
            c7248b2 = c7248b;
            r10 = 0;
            abstractC23594o0 = null;
        }
        int i13 = i12 - i10;
        if (interfaceC1138eM1542a == null && bool == null) {
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (((InterfaceC23572d0) it3.next()) == null);
            }
            return new b(null, i13, false);
        }
        InterfaceC1441g annotations = abstractC23547H.getAnnotations();
        C7255f c7255f2 = C7253d0.f24625b;
        if (interfaceC1138eM1542a == null) {
            c7255f2 = null;
        }
        C7255f c7255f3 = C7253d0.f24624a;
        if (bool == null) {
            c7255f3 = null;
        }
        List listM14356P = C10075n.m14356P(new InterfaceC1441g[]{annotations, c7255f2, c7255f3});
        int size = ((ArrayList) listM14356P).size();
        if (size == 0) {
            throw new IllegalStateException("At least one Annotations object expected");
        }
        C23561W c23561wM2949i = C1725p.m2949i(size != 1 ? new C1448n((List<? extends InterfaceC1441g>) C10083v.m14426M0(listM14356P)) : (InterfaceC1441g) C10083v.m14470z0(listM14356P));
        List<InterfaceC23572d0> listMo25158y2 = abstractC23547H.mo25158y();
        Iterator it4 = arrayList.iterator();
        Iterator<T> it5 = listMo25158y2.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(C10077p.m14397A(arrayList, 10), C10077p.m14397A(listMo25158y2, 10)));
        while (it4.hasNext() && it5.hasNext()) {
            Object next2 = it4.next();
            InterfaceC23572d0 interfaceC23572d1 = (InterfaceC23572d0) it5.next();
            InterfaceC23572d0 interfaceC23572d2 = (InterfaceC23572d0) next2;
            if (interfaceC23572d2 != null) {
                interfaceC23572d1 = interfaceC23572d2;
            }
            arrayList2.add(interfaceC23572d1);
        }
        AbstractC23547H abstractC23547HM29870c = C23542C.m29870c(c23561wM2949i, interfaceC23563YMo25157n0, arrayList2, bool != null ? bool.booleanValue() : abstractC23547H.mo9719I0(), null);
        if (c7257h.f24637c) {
            abstractC23547HM29870c = new C7259j(abstractC23547HM29870c);
        }
        return new b(abstractC23547HM29870c, i13, bool != null && c7257h.f24638d);
    }

    /* JADX INFO: renamed from: b */
    public static a m9718b(AbstractC23594o0 abstractC23594o0, C7248b c7248b, int i10, boolean z10) {
        AbstractC23594o0 abstractC23594o0M29868a;
        AbstractC23594o0 abstractC23594o0M6875p = null;
        if (C18623c.m24757l(abstractC23594o0)) {
            return new a(null, 1);
        }
        if (!(abstractC23594o0 instanceof AbstractC23601t)) {
            if (!(abstractC23594o0 instanceof AbstractC23547H)) {
                throw new C8537n();
            }
            b bVarM9717a = m9717a((AbstractC23547H) abstractC23594o0, c7248b, i10, EnumC7249b0.INFLEXIBLE, false, z10);
            boolean z11 = bVarM9717a.f24633c;
            AbstractC23594o0 abstractC23594o0M6875p2 = bVarM9717a.f24631a;
            if (z11) {
                abstractC23594o0M6875p2 = C4569o.m6875p(abstractC23594o0, abstractC23594o0M6875p2);
            }
            return new a(abstractC23594o0M6875p2, bVarM9717a.f24632b);
        }
        boolean z12 = abstractC23594o0 instanceof C6216i;
        AbstractC23601t abstractC23601t = (AbstractC23601t) abstractC23594o0;
        b bVarM9717a2 = m9717a(abstractC23601t.f78833b, c7248b, i10, EnumC7249b0.FLEXIBLE_LOWER, z12, z10);
        b bVarM9717a3 = m9717a(abstractC23601t.f78834c, c7248b, i10, EnumC7249b0.FLEXIBLE_UPPER, z12, z10);
        AbstractC23547H abstractC23547H = bVarM9717a3.f24631a;
        AbstractC23547H abstractC23547H2 = bVarM9717a2.f24631a;
        if (abstractC23547H2 != null || abstractC23547H != null) {
            if (bVarM9717a2.f24633c || bVarM9717a3.f24633c) {
                if (abstractC23547H != null) {
                    if (abstractC23547H2 == null) {
                        abstractC23547H2 = abstractC23547H;
                    }
                    abstractC23594o0M29868a = C23542C.m29868a(abstractC23547H2, abstractC23547H);
                } else {
                    C19981l.m26522d(abstractC23547H2);
                    abstractC23594o0M29868a = abstractC23547H2;
                }
                abstractC23594o0M6875p = C4569o.m6875p(abstractC23594o0, abstractC23594o0M29868a);
            } else {
                AbstractC23547H abstractC23547H3 = abstractC23601t.f78834c;
                AbstractC23547H abstractC23547H4 = abstractC23601t.f78833b;
                AbstractC23547H abstractC23547H5 = abstractC23547H2;
                if (z12) {
                    AbstractC23547H abstractC23547H6 = abstractC23547H2;
                    if (abstractC23547H2 == null) {
                        abstractC23547H6 = abstractC23547H4;
                    }
                    if (abstractC23547H == null) {
                        abstractC23547H = abstractC23547H3;
                    }
                    abstractC23594o0M6875p = new C6216i(abstractC23547H6, abstractC23547H);
                } else {
                    if (abstractC23547H2 == null) {
                        abstractC23547H5 = abstractC23547H4;
                    }
                    if (abstractC23547H == null) {
                        abstractC23547H = abstractC23547H3;
                    }
                    abstractC23594o0M6875p = C23542C.m29868a(abstractC23547H5, abstractC23547H);
                }
            }
        }
        return new a(abstractC23594o0M6875p, bVarM9717a2.f24632b);
    }
}
