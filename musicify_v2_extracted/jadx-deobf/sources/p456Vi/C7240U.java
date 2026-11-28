package p456Vi;

import bi.C10055G;
import bi.C10060L;
import bi.C10077p;
import bi.C10083v;
import ci.C10366i;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1157n0;
import p129G.C1477b;
import p395Si.C6208a;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23566a0;
import p903uj.AbstractC23607z;
import p903uj.C23564Z;
import p903uj.C23570c0;
import p903uj.C23586k0;
import p903uj.C23590m0;
import p903uj.InterfaceC23572d0;

/* JADX INFO: renamed from: Vi.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7240U implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24596a;

    /* JADX INFO: renamed from: b */
    public final Object f24597b;

    public /* synthetic */ C7240U(Object obj, int i10) {
        this.f24596a = i10;
        this.f24597b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        InterfaceC23572d0 interfaceC23572d0Mo7723d;
        Object obj2 = this.f24597b;
        switch (this.f24596a) {
            case 0:
                InterfaceC1132b it = (InterfaceC1132b) obj;
                C19981l.m26525g(it, "it");
                AbstractC23607z type = it.mo1855g().get(((InterfaceC1157n0) obj2).getIndex()).getType();
                C19981l.m26524f(type, "getType(...)");
                return type;
            default:
                C23570c0.a aVar = (C23570c0.a) obj;
                InterfaceC1143g0 typeParameter = aVar.f78797a;
                C23570c0 c23570c0 = (C23570c0) obj2;
                c23570c0.getClass();
                C6208a c6208a = aVar.f78798b;
                Set<InterfaceC1143g0> setM8481b = c6208a.m8481b();
                if (setM8481b != null && setM8481b.contains(typeParameter.mo1846a())) {
                    return c23570c0.m29910a(c6208a);
                }
                AbstractC23547H abstractC23547HMo1865m = typeParameter.mo1865m();
                C19981l.m26524f(abstractC23547HMo1865m, "getDefaultType(...)");
                LinkedHashSet<InterfaceC1143g0> linkedHashSet = new LinkedHashSet();
                C0748c.m1371l(abstractC23547HMo1865m, abstractC23547HMo1865m, linkedHashSet, setM8481b);
                int iM14317n = C10055G.m14317n(C10077p.m14397A(linkedHashSet, 10));
                if (iM14317n < 16) {
                    iM14317n = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
                for (InterfaceC1143g0 interfaceC1143g0 : linkedHashSet) {
                    if (setM8481b == null || !setM8481b.contains(interfaceC1143g0)) {
                        c6208a.getClass();
                        C19981l.m26525g(typeParameter, "typeParameter");
                        Set<InterfaceC1143g0> set = c6208a.f20921f;
                        interfaceC23572d0Mo7723d = c23570c0.f78794a.mo7723d(interfaceC1143g0, c6208a, c23570c0, c23570c0.m29911b(interfaceC1143g0, C6208a.m8480a(c6208a, null, false, set != null ? C10060L.m14339v(set, typeParameter) : C1477b.m2539m(typeParameter), null, 47)));
                    } else {
                        interfaceC23572d0Mo7723d = C23590m0.m29953k(interfaceC1143g0, c6208a);
                    }
                    Pair pair = new Pair(interfaceC1143g0.mo1227i(), interfaceC23572d0Mo7723d);
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                AbstractC23566a0.a aVar2 = AbstractC23566a0.f78791b;
                C23586k0 c23586k0M29936e = C23586k0.m29936e(new C23564Z(linkedHashMap));
                List<AbstractC23607z> upperBounds = typeParameter.getUpperBounds();
                C19981l.m26524f(upperBounds, "getUpperBounds(...)");
                C10366i c10366iM29912c = c23570c0.m29912c(c23586k0M29936e, upperBounds, c6208a);
                if (c10366iM29912c.f37928a.isEmpty()) {
                    return c23570c0.m29910a(c6208a);
                }
                if (c10366iM29912c.f37928a.f37909j == 1) {
                    return (AbstractC23607z) C10083v.m14469y0(c10366iM29912c);
                }
                throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds");
        }
    }
}
