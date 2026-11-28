package Di;

import Ei.InterfaceC1072e;
import Ei.g0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p426uj.H;
import p426uj.Z;
import p426uj.a0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z {
    public static final Z a(InterfaceC1072e from, InterfaceC1072e to) {
        kotlin.jvm.internal.l.g(from, "from");
        kotlin.jvm.internal.l.g(to, "to");
        from.n().size();
        to.n().size();
        a0.a aVar = a0.f77035b;
        List<g0> listN = from.n();
        kotlin.jvm.internal.l.f(listN, "getDeclaredTypeParameters(...)");
        List<g0> list = listN;
        ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((g0) it.next()).i());
        }
        List<g0> listN2 = to.n();
        kotlin.jvm.internal.l.f(listN2, "getDeclaredTypeParameters(...)");
        List<g0> list2 = listN2;
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            H hM = ((g0) it2.next()).m();
            kotlin.jvm.internal.l.f(hM, "getDefaultType(...)");
            arrayList2.add(D1.c.d(hM));
        }
        return new Z(p042bi.H.y(p042bi.v.U0(arrayList, arrayList2)));
    }
}
