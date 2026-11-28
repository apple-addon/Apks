package p422U3;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p434Uf.AbstractC6828v;

/* JADX INFO: renamed from: U3.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6592i implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        List list = (List) obj;
        List list2 = (List) obj2;
        return AbstractC6828v.a.m9231f(C6597n.h.m8953g((C6597n.h) Collections.max(list, new C6598o(0)), (C6597n.h) Collections.max(list2, new C6598o(0)))).mo9227b((C6597n.h) Collections.max(list, new C6599p()), (C6597n.h) Collections.max(list2, new C6599p()), new C6599p()).mo9226a(list.size(), list2.size()).mo9230e();
    }
}
