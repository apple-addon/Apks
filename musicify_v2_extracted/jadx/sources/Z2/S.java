package Z2;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S extends X2.p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f27680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k1 f27681e;

    public S() {
        super(0, 3);
        this.f27680d = 9205357640488583168L;
        this.f27681e = k1.c.f27795a;
    }

    @Override // X2.k
    public final X2.s a() {
        X2.s sVarA;
        X2.k kVar = (X2.k) p042bi.v.B0(this.f25531c);
        return (kVar == null || (sVarA = kVar.a()) == null) ? p135g3.B.b(X2.s.a.f25535a) : sVarA;
    }

    @Override // X2.k
    public final X2.k b() {
        S s10 = new S();
        s10.f27680d = this.f27680d;
        s10.f27681e = this.f27681e;
        ArrayList arrayList = s10.f25531c;
        ArrayList arrayList2 = this.f25531c;
        ArrayList arrayList3 = new ArrayList(p042bi.p.A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((X2.k) it.next()).b());
        }
        arrayList.addAll(arrayList3);
        return s10;
    }

    @Override // X2.k
    public final void c(X2.s sVar) {
        throw new IllegalAccessError("You cannot set the modifier of an EmittableSizeBox");
    }

    public final String toString() {
        return "EmittableSizeBox(size=" + ((Object) O1.h.d(this.f27680d)) + ", sizeMode=" + this.f27681e + ", children=[\n" + d() + "\n])";
    }
}
