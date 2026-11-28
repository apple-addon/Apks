package p027b3;

import X2.k;
import X2.s;
import java.util.ArrayList;
import java.util.Iterator;
import p042bi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends b {
    public a() {
        super(0, 1);
        this.f35001d = s.a.f25535a;
        this.f35002e = 0;
    }

    @Override // X2.k
    public final k b() {
        a aVar = new a();
        aVar.f35001d = this.f35001d;
        aVar.f35002e = this.f35002e;
        ArrayList arrayList = aVar.f25531c;
        ArrayList arrayList2 = this.f25531c;
        ArrayList arrayList3 = new ArrayList(p.A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((k) it.next()).b());
        }
        arrayList.addAll(arrayList3);
        return aVar;
    }
}
