package p375Ri;

import bi.C10077p;
import dj.C18163b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1151k0;
import p106Ei.InterfaceC1143g0;
import p803oi.InterfaceC21222a;
import p838qj.AbstractC22860p;
import p838qj.C22854j;
import p980yi.AbstractC25488p;
import p980yi.C25469f0;

/* JADX INFO: renamed from: Ri.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5470m implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18641a;

    /* JADX INFO: renamed from: b */
    public final Object f18642b;

    public /* synthetic */ C5470m(Object obj, int i10) {
        this.f18641a = i10;
        this.f18642b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f18641a) {
            case 0:
                return C1151k0.m1884g((C5471n) this.f18642b);
            case 1:
                Set setKeySet = ((AbstractC22860p) this.f18642b).f76187j.f76105d.keySet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : setKeySet) {
                    C18163b c18163b = (C18163b) obj;
                    if (!c18163b.m24165g() && !C22854j.f76149c.contains(c18163b)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C18163b) it.next()).m24164f());
                }
                return arrayList2;
            default:
                AbstractC25488p abstractC25488p = (AbstractC25488p) this.f18642b;
                List<InterfaceC1143g0> typeParameters = abstractC25488p.mo31588r().getTypeParameters();
                C19981l.m26524f(typeParameters, "getTypeParameters(...)");
                List<InterfaceC1143g0> list = typeParameters;
                ArrayList arrayList3 = new ArrayList(C10077p.m14397A(list, 10));
                for (InterfaceC1143g0 interfaceC1143g0 : list) {
                    C19981l.m26522d(interfaceC1143g0);
                    arrayList3.add(new C25469f0(abstractC25488p, interfaceC1143g0));
                }
                return arrayList3;
        }
    }
}
