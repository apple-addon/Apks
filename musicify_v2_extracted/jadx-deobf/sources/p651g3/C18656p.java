package p651g3;

import bi.C10077p;
import java.util.ArrayList;
import java.util.Iterator;
import p480X2.AbstractC7613p;
import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;

/* JADX INFO: renamed from: g3.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18656p extends AbstractC7613p {

    /* JADX INFO: renamed from: d */
    public InterfaceC7616s f60132d;

    /* JADX INFO: renamed from: e */
    public int f60133e;

    /* JADX INFO: renamed from: f */
    public int f60134f;

    public C18656p() {
        super(0, 3);
        this.f60132d = InterfaceC7616s.a.f25880a;
        this.f60133e = 0;
        this.f60134f = 0;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: a */
    public final InterfaceC7616s mo10106a() {
        return this.f60132d;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: b */
    public final InterfaceC7608k mo10107b() {
        C18656p c18656p = new C18656p();
        c18656p.f60132d = this.f60132d;
        c18656p.f60133e = this.f60133e;
        c18656p.f60134f = this.f60134f;
        ArrayList arrayList = c18656p.f25876c;
        ArrayList arrayList2 = this.f25876c;
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((InterfaceC7608k) it.next()).mo10107b());
        }
        arrayList.addAll(arrayList3);
        return c18656p;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: c */
    public final void mo10108c(InterfaceC7616s interfaceC7616s) {
        this.f60132d = interfaceC7616s;
    }

    public final String toString() {
        return "EmittableRow(modifier=" + this.f60132d + ", horizontalAlignment=" + ((Object) C18641a.a.m24778b(this.f60133e)) + ", verticalAlignment=" + ((Object) C18641a.b.m24780b(this.f60134f)) + ", children=[\n" + m10109d() + "\n])";
    }
}
