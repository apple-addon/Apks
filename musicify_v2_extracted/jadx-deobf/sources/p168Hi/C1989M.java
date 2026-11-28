package p168Hi;

import bi.C10077p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1114J;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Hi.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1989M implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C1990N f6460a;

    public C1989M(C1990N c1990n) {
        this.f6460a = c1990n;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C1990N c1990n = this.f6460a;
        C1987K c1987k = c1990n.f6465g;
        if (c1987k == null) {
            StringBuilder sb2 = new StringBuilder("Dependencies of module ");
            String str = c1990n.getName().f58414a;
            C19981l.m26524f(str, "toString(...)");
            sb2.append(str);
            sb2.append(" were not set before querying module content");
            throw new AssertionError(sb2.toString());
        }
        List list = (List) c1987k.f6457b;
        c1990n.m3290L0();
        list.contains(c1990n);
        List list2 = list;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ((C1990N) it.next()).getClass();
        }
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            InterfaceC1114J interfaceC1114J = ((C1990N) it2.next()).f6466h;
            C19981l.m26522d(interfaceC1114J);
            arrayList.add(interfaceC1114J);
        }
        return new C2026r(arrayList, "CompositeProvider@ModuleDescriptor for " + c1990n.getName());
    }
}
