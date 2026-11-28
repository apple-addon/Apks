package p027b3;

import X2.k;
import X2.o;
import X2.s;
import java.util.ArrayList;
import java.util.Iterator;
import p042bi.p;
import p135g3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s f35003e = B.c(B.g(s.a.f25535a));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f35004f;

    @Override // X2.k
    public final s a() {
        return this.f35003e;
    }

    @Override // X2.k
    public final k b() {
        c cVar = new c();
        cVar.f35004f = this.f35004f;
        cVar.f25528d = this.f25528d;
        ArrayList arrayList = cVar.f25531c;
        ArrayList arrayList2 = this.f25531c;
        ArrayList arrayList3 = new ArrayList(p.A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((k) it.next()).b());
        }
        arrayList.addAll(arrayList3);
        return cVar;
    }

    @Override // X2.k
    public final void c(s sVar) {
        this.f35003e = sVar;
    }

    public final String toString() {
        return "EmittableLazyListItem(modifier=" + this.f35003e + ", alignment=" + this.f25528d + ", children=[\n" + d() + "\n])";
    }
}
