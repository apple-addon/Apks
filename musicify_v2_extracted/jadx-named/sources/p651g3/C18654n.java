package p651g3;

import bi.C10077p;
import java.util.ArrayList;
import java.util.Iterator;
import p480X2.AbstractC7613p;
import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;

/* JADX INFO: renamed from: g3.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18654n extends AbstractC7613p {

    /* JADX INFO: renamed from: d */
    public InterfaceC7616s f60127d;

    /* JADX INFO: renamed from: e */
    public C18641a f60128e;

    public C18654n() {
        super(0, 3);
        this.f60127d = InterfaceC7616s.a.f25880a;
        this.f60128e = C18641a.f60101c;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: a */
    public final InterfaceC7616s mo10106a() {
        return this.f60127d;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: b */
    public final InterfaceC7608k mo10107b() {
        C18654n c18654n = new C18654n();
        c18654n.f60127d = this.f60127d;
        c18654n.f60128e = this.f60128e;
        ArrayList arrayList = c18654n.f25876c;
        ArrayList arrayList2 = this.f25876c;
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((InterfaceC7608k) it.next()).mo10107b());
        }
        arrayList.addAll(arrayList3);
        return c18654n;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: c */
    public final void mo10108c(InterfaceC7616s interfaceC7616s) {
        this.f60127d = interfaceC7616s;
    }

    public final String toString() {
        return "EmittableBox(modifier=" + this.f60127d + ", contentAlignment=" + this.f60128e + "children=[\n" + m10109d() + "\n])";
    }
}
