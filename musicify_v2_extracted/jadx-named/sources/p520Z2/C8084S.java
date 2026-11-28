package p520Z2;

import bi.C10077p;
import bi.C10083v;
import java.util.ArrayList;
import java.util.Iterator;
import p295O1.C4294h;
import p480X2.AbstractC7613p;
import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;
import p651g3.C18637B;

/* JADX INFO: renamed from: Z2.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8084S extends AbstractC7613p {

    /* JADX INFO: renamed from: d */
    public long f28072d;

    /* JADX INFO: renamed from: e */
    public InterfaceC8132k1 f28073e;

    public C8084S() {
        super(0, 3);
        this.f28072d = 9205357640488583168L;
        this.f28073e = InterfaceC8132k1.c.f28187a;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: a */
    public final InterfaceC7616s mo10106a() {
        InterfaceC7616s interfaceC7616sMo10106a;
        InterfaceC7608k interfaceC7608k = (InterfaceC7608k) C10083v.m14415B0(this.f25876c);
        return (interfaceC7608k == null || (interfaceC7616sMo10106a = interfaceC7608k.mo10106a()) == null) ? C18637B.m24769b(InterfaceC7616s.a.f25880a) : interfaceC7616sMo10106a;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: b */
    public final InterfaceC7608k mo10107b() {
        C8084S c8084s = new C8084S();
        c8084s.f28072d = this.f28072d;
        c8084s.f28073e = this.f28073e;
        ArrayList arrayList = c8084s.f25876c;
        ArrayList arrayList2 = this.f25876c;
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((InterfaceC7608k) it.next()).mo10107b());
        }
        arrayList.addAll(arrayList3);
        return c8084s;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: c */
    public final void mo10108c(InterfaceC7616s interfaceC7616s) {
        throw new IllegalAccessError("You cannot set the modifier of an EmittableSizeBox");
    }

    public final String toString() {
        return "EmittableSizeBox(size=" + ((Object) C4294h.m6478d(this.f28072d)) + ", sizeMode=" + this.f28073e + ", children=[\n" + m10109d() + "\n])";
    }
}
