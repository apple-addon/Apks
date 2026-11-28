package p903uj;

import ai.C8535l;
import ai.C8537n;
import ai.C8543t;
import bi.C10077p;
import bi.C10083v;
import ci.C10366i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p129G.C1477b;
import p315P0.C4569o;
import p395Si.C6208a;
import p395Si.C6213f;
import p456Vi.C7240U;
import p938wj.C24721i;
import tj.C23360c;

/* JADX INFO: renamed from: uj.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23570c0 {

    /* JADX INFO: renamed from: a */
    public final C6213f f78794a;

    /* JADX INFO: renamed from: b */
    public final C8543t f78795b;

    /* JADX INFO: renamed from: c */
    public final C23360c.k f78796c;

    /* JADX INFO: renamed from: uj.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC1143g0 f78797a;

        /* JADX INFO: renamed from: b */
        public final C6208a f78798b;

        public a(InterfaceC1143g0 typeParameter, C6208a typeAttr) {
            C19981l.m26525g(typeParameter, "typeParameter");
            C19981l.m26525g(typeAttr, "typeAttr");
            this.f78797a = typeParameter;
            this.f78798b = typeAttr;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(aVar.f78797a, this.f78797a) && C19981l.m26521c(aVar.f78798b, this.f78798b);
        }

        public final int hashCode() {
            int iHashCode = this.f78797a.hashCode();
            return this.f78798b.hashCode() + (iHashCode * 31) + iHashCode;
        }

        public final String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.f78797a + ", typeAttr=" + this.f78798b + ')';
        }
    }

    public C23570c0(C6213f c6213f) {
        this.f78794a = c6213f;
        C23360c c23360c = new C23360c("Type parameter upper bound erasure results");
        this.f78795b = C8535l.m11031b(new C23568b0(this, 0));
        this.f78796c = c23360c.m29658e(new C7240U(this, 1));
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC23594o0 m29910a(C6208a c6208a) {
        AbstractC23594o0 abstractC23594o0M1381v;
        AbstractC23547H abstractC23547H = c6208a.f20922g;
        return (abstractC23547H == null || (abstractC23594o0M1381v = C0748c.m1381v(abstractC23547H)) == null) ? (C24721i) this.f78795b.getValue() : abstractC23594o0M1381v;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC23607z m29911b(InterfaceC1143g0 typeParameter, C6208a typeAttr) {
        C19981l.m26525g(typeParameter, "typeParameter");
        C19981l.m26525g(typeAttr, "typeAttr");
        return (AbstractC23607z) this.f78796c.invoke(new a(typeParameter, typeAttr));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x012d  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b7  */
    /* JADX INFO: renamed from: c */
    public final C10366i m29912c(C23586k0 c23586k0, List list, C6208a c6208a) {
        AbstractC23594o0 abstractC23594o0M29930d;
        C10366i c10366i = new C10366i();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            AbstractC23607z abstractC23607z = (AbstractC23607z) it.next();
            InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
            if (interfaceC1144hMo1235d instanceof InterfaceC1138e) {
                Set<InterfaceC1143g0> setM8481b = c6208a.m8481b();
                AbstractC23594o0 abstractC23594o0Mo29958K0 = abstractC23607z.mo29958K0();
                if (abstractC23594o0Mo29958K0 instanceof AbstractC23601t) {
                    AbstractC23601t abstractC23601t = (AbstractC23601t) abstractC23594o0Mo29958K0;
                    AbstractC23547H abstractC23547HM29930d = abstractC23601t.f78833b;
                    if (!abstractC23547HM29930d.mo25157n0().getParameters().isEmpty() && abstractC23547HM29930d.mo25157n0().mo1235d() != null) {
                        List<InterfaceC1143g0> parameters = abstractC23547HM29930d.mo25157n0().getParameters();
                        C19981l.m26524f(parameters, "getParameters(...)");
                        List<InterfaceC1143g0> list2 = parameters;
                        ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
                        for (InterfaceC1143g0 interfaceC1143g0 : list2) {
                            InterfaceC23572d0 c23554o = (InterfaceC23572d0) C10083v.m14449e0(interfaceC1143g0.getIndex(), abstractC23607z.mo25158y());
                            boolean z10 = setM8481b != null && setM8481b.contains(interfaceC1143g0);
                            if (c23554o == null || z10) {
                                c23554o = new C23554O(interfaceC1143g0);
                            } else {
                                AbstractC23578g0 abstractC23578g0M29939g = c23586k0.m29939g();
                                AbstractC23607z type = c23554o.getType();
                                C19981l.m26524f(type, "getType(...)");
                                if (abstractC23578g0M29939g.mo8487d(type) == null) {
                                    c23554o = new C23554O(interfaceC1143g0);
                                }
                            }
                            arrayList.add(c23554o);
                        }
                        abstractC23547HM29930d = C23582i0.m29930d(abstractC23547HM29930d, arrayList, null, 2);
                    }
                    AbstractC23547H abstractC23547HM29930d2 = abstractC23601t.f78834c;
                    if (!abstractC23547HM29930d2.mo25157n0().getParameters().isEmpty() && abstractC23547HM29930d2.mo25157n0().mo1235d() != null) {
                        List<InterfaceC1143g0> parameters2 = abstractC23547HM29930d2.mo25157n0().getParameters();
                        C19981l.m26524f(parameters2, "getParameters(...)");
                        List<InterfaceC1143g0> list3 = parameters2;
                        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list3, 10));
                        for (InterfaceC1143g0 interfaceC1143g1 : list3) {
                            InterfaceC23572d0 c23554o2 = (InterfaceC23572d0) C10083v.m14449e0(interfaceC1143g1.getIndex(), abstractC23607z.mo25158y());
                            boolean z11 = setM8481b != null && setM8481b.contains(interfaceC1143g1);
                            if (c23554o2 == null || z11) {
                                c23554o2 = new C23554O(interfaceC1143g1);
                            } else {
                                AbstractC23578g0 abstractC23578g0M29939g2 = c23586k0.m29939g();
                                AbstractC23607z type2 = c23554o2.getType();
                                C19981l.m26524f(type2, "getType(...)");
                                if (abstractC23578g0M29939g2.mo8487d(type2) == null) {
                                    c23554o2 = new C23554O(interfaceC1143g1);
                                }
                            }
                            arrayList2.add(c23554o2);
                        }
                        abstractC23547HM29930d2 = C23582i0.m29930d(abstractC23547HM29930d2, arrayList2, null, 2);
                    }
                    abstractC23594o0M29930d = C23542C.m29868a(abstractC23547HM29930d, abstractC23547HM29930d2);
                } else {
                    if (!(abstractC23594o0Mo29958K0 instanceof AbstractC23547H)) {
                        throw new C8537n();
                    }
                    AbstractC23547H abstractC23547H = (AbstractC23547H) abstractC23594o0Mo29958K0;
                    if (abstractC23547H.mo25157n0().getParameters().isEmpty() || abstractC23547H.mo25157n0().mo1235d() == null) {
                        abstractC23594o0M29930d = abstractC23547H;
                    } else {
                        List<InterfaceC1143g0> parameters3 = abstractC23547H.mo25157n0().getParameters();
                        C19981l.m26524f(parameters3, "getParameters(...)");
                        List<InterfaceC1143g0> list4 = parameters3;
                        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(list4, 10));
                        for (InterfaceC1143g0 interfaceC1143g2 : list4) {
                            InterfaceC23572d0 c23554o3 = (InterfaceC23572d0) C10083v.m14449e0(interfaceC1143g2.getIndex(), abstractC23607z.mo25158y());
                            boolean z12 = setM8481b != null && setM8481b.contains(interfaceC1143g2);
                            if (c23554o3 == null || z12) {
                                c23554o3 = new C23554O(interfaceC1143g2);
                            } else {
                                AbstractC23578g0 abstractC23578g0M29939g3 = c23586k0.m29939g();
                                AbstractC23607z type3 = c23554o3.getType();
                                C19981l.m26524f(type3, "getType(...)");
                                if (abstractC23578g0M29939g3.mo8487d(type3) == null) {
                                    c23554o3 = new C23554O(interfaceC1143g2);
                                }
                            }
                            arrayList3.add(c23554o3);
                        }
                        abstractC23594o0M29930d = C23582i0.m29930d(abstractC23547H, arrayList3, null, 2);
                    }
                }
                c10366i.add(c23586k0.m29940h(C4569o.m6872m(abstractC23594o0M29930d, abstractC23594o0Mo29958K0), EnumC23596p0.OUT_VARIANCE));
            } else if (interfaceC1144hMo1235d instanceof InterfaceC1143g0) {
                Set<InterfaceC1143g0> setM8481b2 = c6208a.m8481b();
                if (setM8481b2 == null || !setM8481b2.contains(interfaceC1144hMo1235d)) {
                    List<AbstractC23607z> upperBounds = ((InterfaceC1143g0) interfaceC1144hMo1235d).getUpperBounds();
                    C19981l.m26524f(upperBounds, "getUpperBounds(...)");
                    c10366i.addAll(m29912c(c23586k0, upperBounds, c6208a));
                } else {
                    c10366i.add(m29910a(c6208a));
                }
            }
        }
        return C1477b.m2531e(c10366i);
    }
}
