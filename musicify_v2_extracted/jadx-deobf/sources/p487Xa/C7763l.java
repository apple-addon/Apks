package p487Xa;

import bi.C10077p;
import bi.C10085x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p195J3.C2446B;
import p803oi.InterfaceC21222a;
import p903uj.AbstractC23594o0;
import p918vj.AbstractC23843g;
import p918vj.C23849m;

/* JADX INFO: renamed from: Xa.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7763l implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26496a;

    /* JADX INFO: renamed from: b */
    public final Object f26497b;

    /* JADX INFO: renamed from: c */
    public final Object f26498c;

    public /* synthetic */ C7763l(Object obj, int i10, Object obj2) {
        this.f26496a = i10;
        this.f26497b = obj;
        this.f26498c = obj2;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [ai.k, java.lang.Object] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f26496a) {
            case 0:
                StringBuilder sb2 = new StringBuilder();
                sb2.append((String) this.f26497b);
                sb2.append(" failed for profileId=");
                return C2446B.m3847a(sb2, (String) this.f26498c, ": no response");
            default:
                Iterable iterable = (List) ((C23849m) this.f26497b).f79686e.getValue();
                if (iterable == null) {
                    iterable = C10085x.f36819a;
                }
                Iterable iterable2 = iterable;
                ArrayList arrayList = new ArrayList(C10077p.m14397A(iterable2, 10));
                Iterator it = iterable2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC23594o0) it.next()).mo29875R0((AbstractC23843g) this.f26498c));
                }
                return arrayList;
        }
    }
}
