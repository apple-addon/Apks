package p084Di;

import bi.C10056H;
import bi.C10077p;
import bi.C10083v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23566a0;
import p903uj.C23564Z;

/* JADX INFO: renamed from: Di.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0903z {
    /* JADX INFO: renamed from: a */
    public static final C23564Z m1557a(InterfaceC1138e from, InterfaceC1138e to) {
        C19981l.m26525g(from, "from");
        C19981l.m26525g(to, "to");
        from.mo1230n().size();
        to.mo1230n().size();
        AbstractC23566a0.a aVar = AbstractC23566a0.f78791b;
        List<InterfaceC1143g0> listMo1230n = from.mo1230n();
        C19981l.m26524f(listMo1230n, "getDeclaredTypeParameters(...)");
        List<InterfaceC1143g0> list = listMo1230n;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1143g0) it.next()).mo1227i());
        }
        List<InterfaceC1143g0> listMo1230n2 = to.mo1230n();
        C19981l.m26524f(listMo1230n2, "getDeclaredTypeParameters(...)");
        List<InterfaceC1143g0> list2 = listMo1230n2;
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            AbstractC23547H abstractC23547HMo1865m = ((InterfaceC1143g0) it2.next()).mo1865m();
            C19981l.m26524f(abstractC23547HMo1865m, "getDefaultType(...)");
            arrayList2.add(C0748c.m1363d(abstractC23547HMo1865m));
        }
        return new C23564Z(C10056H.m14330y(C10083v.m14439U0(arrayList, arrayList2)));
    }
}
