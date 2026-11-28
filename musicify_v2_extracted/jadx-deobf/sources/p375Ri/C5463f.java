package p375Ri;

import bi.C10077p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import p903uj.AbstractC23607z;
import p980yi.C25467e0;
import p980yi.C25469f0;

/* JADX INFO: renamed from: Ri.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5463f implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18620a;

    /* JADX INFO: renamed from: b */
    public final Object f18621b;

    public /* synthetic */ C5463f(Object obj, int i10) {
        this.f18620a = i10;
        this.f18621b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f18620a) {
            case 0:
                return ((C5466i) this.f18621b).f18628b.mo5239e().m24160a();
            default:
                List<AbstractC23607z> upperBounds = ((C25469f0) this.f18621b).f87636a.getUpperBounds();
                C19981l.m26524f(upperBounds, "getUpperBounds(...)");
                List<AbstractC23607z> list = upperBounds;
                ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C25467e0((AbstractC23607z) it.next(), null));
                }
                return arrayList;
        }
    }
}
