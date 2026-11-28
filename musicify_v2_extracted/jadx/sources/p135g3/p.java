package p135g3;

import X2.k;
import X2.s;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p extends X2.p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f58577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f58578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f58579f;

    public p() {
        super(0, 3);
        this.f58577d = s.a.f25535a;
        this.f58578e = 0;
        this.f58579f = 0;
    }

    @Override // X2.k
    public final s a() {
        return this.f58577d;
    }

    @Override // X2.k
    public final k b() {
        p pVar = new p();
        pVar.f58577d = this.f58577d;
        pVar.f58578e = this.f58578e;
        pVar.f58579f = this.f58579f;
        ArrayList arrayList = pVar.f25531c;
        ArrayList arrayList2 = this.f25531c;
        ArrayList arrayList3 = new ArrayList(p042bi.p.A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((k) it.next()).b());
        }
        arrayList.addAll(arrayList3);
        return pVar;
    }

    @Override // X2.k
    public final void c(s sVar) {
        this.f58577d = sVar;
    }

    public final String toString() {
        return "EmittableRow(modifier=" + this.f58577d + ", horizontalAlignment=" + ((Object) C4987a.C0691a.b(this.f58578e)) + ", verticalAlignment=" + ((Object) C4987a.b.b(this.f58579f)) + ", children=[\n" + d() + "\n])";
    }
}
