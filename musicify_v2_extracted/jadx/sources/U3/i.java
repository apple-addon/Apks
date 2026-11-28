package U3;

import Uf.AbstractC2495v;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        List list = (List) obj;
        List list2 = (List) obj2;
        return AbstractC2495v.a.f(n.h.g((n.h) Collections.max(list, new o(0)), (n.h) Collections.max(list2, new o(0)))).b((n.h) Collections.max(list, new p()), (n.h) Collections.max(list2, new p()), new p()).a(list.size(), list2.size()).e();
    }
}
