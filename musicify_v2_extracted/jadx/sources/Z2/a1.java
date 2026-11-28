package Z2;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a1 extends X2.p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public X2.s f27722e;

    public a1(int i10) {
        super(i10, 2);
        this.f27721d = i10;
        this.f27722e = X2.s.a.f25535a;
    }

    @Override // X2.k
    public final X2.s a() {
        return this.f27722e;
    }

    @Override // X2.k
    public final X2.k b() {
        a1 a1Var = new a1(this.f27721d);
        a1Var.f27722e = this.f27722e;
        ArrayList arrayList = a1Var.f25531c;
        ArrayList arrayList2 = this.f25531c;
        ArrayList arrayList3 = new ArrayList(p042bi.p.A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((X2.k) it.next()).b());
        }
        arrayList.addAll(arrayList3);
        return a1Var;
    }

    @Override // X2.k
    public final void c(X2.s sVar) {
        this.f27722e = sVar;
    }

    public final String toString() {
        return "RemoteViewsRoot(modifier=" + this.f27722e + ", children=[\n" + d() + "\n])";
    }
}
