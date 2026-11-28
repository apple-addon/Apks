package sj;

import bi.C10077p;
import bi.C10083v;
import dj.C18167f;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1109E;
import p106Ei.C1169w;
import p106Ei.InterfaceC1126W;
import p106Ei.InterfaceC1136d;
import p106Ei.InterfaceC1157n0;
import p127Fi.InterfaceC1441g;
import p515Yi.C7997b;
import p515Yi.C8011p;
import p552aj.C8556g;
import p552aj.InterfaceC8552c;
import p659gj.C18788g;
import p803oi.InterfaceC21222a;
import p838qj.C22835F;
import p838qj.C22843N;
import p838qj.C22858n;
import p903uj.AbstractC23547H;
import p960xj.InterfaceC25196g;
import p980yi.AbstractC25459a0;

/* JADX INFO: renamed from: sj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23214e implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f77448a;

    /* JADX INFO: renamed from: b */
    public final Object f77449b;

    public /* synthetic */ C23214e(Object obj, int i10) {
        this.f77448a = i10;
        this.f77449b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List<Yi.p>] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object c1169w;
        InterfaceC25196g interfaceC25196gM29155d;
        ?? arrayList;
        switch (this.f77448a) {
            case 0:
                C23219j c23219j = (C23219j) this.f77449b;
                if (!c23219j.isInline() && !c23219j.mo1232q()) {
                    return null;
                }
                C22858n c22858n = c23219j.f77474x;
                InterfaceC8552c nameResolver = c22858n.f76177b;
                C23222m c23222m = new C23222m(1, c23219j, C23219j.class, "getValueClassPropertyType", "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;", 0);
                C7997b c7997b = c23219j.f77467e;
                C19981l.m26525g(c7997b, "<this>");
                C19981l.m26525g(nameResolver, "nameResolver");
                C8556g c8556g = c22858n.f76179d;
                int size = c7997b.f27420b0.size();
                C22843N c22843n = c22858n.f76183h;
                if (size > 0) {
                    List<Integer> list = c7997b.f27420b0;
                    C19981l.m26524f(list, "getMultiFieldValueClassUnderlyingNameList(...)");
                    List<Integer> list2 = list;
                    ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list2, 10));
                    for (Integer num : list2) {
                        C19981l.m26522d(num);
                        arrayList2.add(C22835F.m29144b(nameResolver, num.intValue()));
                    }
                    Pair pair = new Pair(Integer.valueOf(c7997b.f27426e0.size()), Integer.valueOf(c7997b.f27424d0.size()));
                    if (pair.equals(new Pair(Integer.valueOf(arrayList2.size()), 0))) {
                        List<Integer> list3 = c7997b.f27426e0;
                        C19981l.m26524f(list3, "getMultiFieldValueClassUnderlyingTypeIdList(...)");
                        List<Integer> list4 = list3;
                        arrayList = new ArrayList(C10077p.m14397A(list4, 10));
                        for (Integer num2 : list4) {
                            C19981l.m26522d(num2);
                            arrayList.add(c8556g.m11052a(num2.intValue()));
                        }
                    } else {
                        if (!pair.equals(new Pair(0, Integer.valueOf(arrayList2.size())))) {
                            throw new IllegalStateException(("class " + C22835F.m29144b(nameResolver, c7997b.f27425e) + " has illegal multi-field value class representation").toString());
                        }
                        arrayList = c7997b.f27424d0;
                    }
                    C19981l.m26522d(arrayList);
                    Iterable<C8011p> iterable = (Iterable) arrayList;
                    ArrayList arrayList3 = new ArrayList(C10077p.m14397A(iterable, 10));
                    for (C8011p p8 : iterable) {
                        C19981l.m26525g(p8, "p0");
                        arrayList3.add(c22843n.m29155d(p8, true));
                    }
                    c1169w = new C1109E(C10083v.m14439U0(arrayList2, arrayList3));
                } else if ((c7997b.f27421c & 8) == 8) {
                    C18167f c18167fM29144b = C22835F.m29144b(nameResolver, c7997b.f27416Y);
                    int i10 = c7997b.f27421c;
                    C8011p c8011pM11052a = (i10 & 16) == 16 ? c7997b.f27417Z : (i10 & 32) == 32 ? c8556g.m11052a(c7997b.f27418a0) : null;
                    if ((c8011pM11052a == null || (interfaceC25196gM29155d = c22843n.m29155d(c8011pM11052a, true)) == null) && (interfaceC25196gM29155d = (InterfaceC25196g) c23222m.invoke(c18167fM29144b)) == null) {
                        throw new IllegalStateException(("cannot determine underlying type for value class " + C22835F.m29144b(nameResolver, c7997b.f27425e) + " with property " + c18167fM29144b).toString());
                    }
                    c1169w = new C1169w(c18167fM29144b, interfaceC25196gM29155d);
                } else {
                    c1169w = null;
                }
                if (c1169w != null) {
                    return c1169w;
                }
                if (c23219j.f77468f.m11035a(1, 5, 1)) {
                    return null;
                }
                InterfaceC1136d interfaceC1136dMo1217F = c23219j.mo1217F();
                if (interfaceC1136dMo1217F == null) {
                    throw new IllegalStateException(("Inline class has no primary constructor: " + c23219j).toString());
                }
                List<InterfaceC1157n0> listMo1855g = interfaceC1136dMo1217F.mo1855g();
                C19981l.m26524f(listMo1855g, "getValueParameters(...)");
                C18167f name = ((InterfaceC1157n0) C10083v.m14446b0(listMo1855g)).getName();
                C19981l.m26524f(name, "getName(...)");
                AbstractC23547H abstractC23547HM29512n0 = c23219j.m29512n0(name);
                if (abstractC23547HM29512n0 != null) {
                    return new C1169w(name, abstractC23547HM29512n0);
                }
                throw new IllegalStateException(("Value class has no underlying property: " + c23219j).toString());
            default:
                AbstractC25459a0.c cVar = (AbstractC25459a0.c) this.f77449b;
                InterfaceC1126W interfaceC1126WMo1848e = cVar.mo31593w().mo31588r().mo1848e();
                return interfaceC1126WMo1848e == null ? C18788g.m24917d(cVar.mo31593w().mo31588r(), InterfaceC1441g.a.f4468a) : interfaceC1126WMo1848e;
        }
    }
}
