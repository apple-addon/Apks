package p027b3;

import X2.k;
import X2.s;
import java.util.ArrayList;
import java.util.Iterator;
import p042bi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends e {
    public d() {
        super(0, 1);
        this.f35005d = s.a.f25535a;
        this.f35006e = new g.b(1);
    }

    @Override // X2.k
    public final k b() {
        d dVar = new d();
        dVar.f35005d = this.f35005d;
        dVar.f35006e = this.f35006e;
        ArrayList arrayList = dVar.f25531c;
        ArrayList arrayList2 = this.f25531c;
        ArrayList arrayList3 = new ArrayList(p.A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((k) it.next()).b());
        }
        arrayList.addAll(arrayList3);
        return dVar;
    }
}
