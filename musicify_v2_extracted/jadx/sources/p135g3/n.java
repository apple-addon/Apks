package p135g3;

import X2.k;
import X2.p;
import X2.s;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f58572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C4987a f58573e;

    public n() {
        super(0, 3);
        this.f58572d = s.a.f25535a;
        this.f58573e = C4987a.f58546c;
    }

    @Override // X2.k
    public final s a() {
        return this.f58572d;
    }

    @Override // X2.k
    public final k b() {
        n nVar = new n();
        nVar.f58572d = this.f58572d;
        nVar.f58573e = this.f58573e;
        ArrayList arrayList = nVar.f25531c;
        ArrayList arrayList2 = this.f25531c;
        ArrayList arrayList3 = new ArrayList(p042bi.p.A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((k) it.next()).b());
        }
        arrayList.addAll(arrayList3);
        return nVar;
    }

    @Override // X2.k
    public final void c(s sVar) {
        this.f58572d = sVar;
    }

    public final String toString() {
        return "EmittableBox(modifier=" + this.f58572d + ", contentAlignment=" + this.f58573e + "children=[\n" + d() + "\n])";
    }
}
