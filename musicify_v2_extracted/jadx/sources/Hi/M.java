package Hi;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f6403a;

    public M(N n10) {
        this.f6403a = n10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        N n10 = this.f6403a;
        K k10 = n10.f6408g;
        if (k10 == null) {
            StringBuilder sb2 = new StringBuilder("Dependencies of module ");
            String str = n10.getName().f56905a;
            kotlin.jvm.internal.l.f(str, "toString(...)");
            sb2.append(str);
            sb2.append(" were not set before querying module content");
            throw new AssertionError(sb2.toString());
        }
        List list = (List) k10.f6400b;
        n10.L0();
        list.contains(n10);
        List list2 = list;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ((N) it.next()).getClass();
        }
        ArrayList arrayList = new ArrayList(p042bi.p.A(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            Ei.J j10 = ((N) it2.next()).f6409h;
            kotlin.jvm.internal.l.d(j10);
            arrayList.add(j10);
        }
        return new r(arrayList, "CompositeProvider@ModuleDescriptor for " + n10.getName());
    }
}
