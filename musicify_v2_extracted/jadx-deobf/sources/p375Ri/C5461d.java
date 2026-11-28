package p375Ri;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p063Cj.C0651a;
import p067D1.C0767v;
import p106Ei.C1151k0;
import p354Qi.C4813c;
import p476Wi.InterfaceC7507u;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21222a;
import sj.C23219j;
import sj.C23229t;

/* JADX INFO: renamed from: Ri.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5461d implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18613a;

    /* JADX INFO: renamed from: b */
    public final Object f18614b;

    public /* synthetic */ C5461d(Object obj, int i10) {
        this.f18613a = i10;
        this.f18614b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f18613a) {
            case 0:
                C5462e c5462e = (C5462e) this.f18614b;
                C5483z c5483z = c5462e.f18617c;
                c5483z.getClass();
                Collection<InterfaceC7507u> collectionValues = ((Map) C0767v.m1395f(c5483z.f18691k, C5483z.f18687H[0])).values();
                ArrayList arrayList = new ArrayList();
                for (InterfaceC7507u interfaceC7507u : collectionValues) {
                    C4813c c4813c = c5462e.f18616b.f16106a;
                    C23229t c23229tM9946a = c4813c.f16074d.m9946a(c5462e.f18617c, interfaceC7507u);
                    if (c23229tM9946a != null) {
                        arrayList.add(c23229tM9946a);
                    }
                }
                return (InterfaceC20897l[]) C0651a.m1248b(arrayList).toArray(new InterfaceC20897l[0]);
            default:
                return C1151k0.m1884g((C23219j) this.f18614b);
        }
    }
}
