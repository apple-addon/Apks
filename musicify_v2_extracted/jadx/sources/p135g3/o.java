package p135g3;

import X2.k;
import X2.p;
import X2.s;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f58574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f58575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f58576f;

    public o() {
        super(0, 3);
        this.f58574d = s.a.f25535a;
        this.f58575e = 0;
        this.f58576f = 0;
    }

    @Override // X2.k
    public final s a() {
        return this.f58574d;
    }

    @Override // X2.k
    public final k b() {
        o oVar = new o();
        oVar.f58574d = this.f58574d;
        oVar.f58575e = this.f58575e;
        oVar.f58576f = this.f58576f;
        ArrayList arrayList = oVar.f25531c;
        ArrayList arrayList2 = this.f25531c;
        ArrayList arrayList3 = new ArrayList(p042bi.p.A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((k) it.next()).b());
        }
        arrayList.addAll(arrayList3);
        return oVar;
    }

    @Override // X2.k
    public final void c(s sVar) {
        this.f58574d = sVar;
    }

    public final String toString() {
        return "EmittableColumn(modifier=" + this.f58574d + ", verticalAlignment=" + ((Object) C4987a.b.b(this.f58575e)) + ", horizontalAlignment=" + ((Object) C4987a.C0691a.b(this.f58576f)) + ", children=[\n" + d() + "\n])";
    }
}
