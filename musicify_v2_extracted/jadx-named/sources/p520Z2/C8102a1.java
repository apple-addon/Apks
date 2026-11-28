package p520Z2;

import bi.C10077p;
import java.util.ArrayList;
import java.util.Iterator;
import p480X2.AbstractC7613p;
import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;

/* JADX INFO: renamed from: Z2.a1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8102a1 extends AbstractC7613p {

    /* JADX INFO: renamed from: d */
    public final int f28113d;

    /* JADX INFO: renamed from: e */
    public InterfaceC7616s f28114e;

    public C8102a1(int i10) {
        super(i10, 2);
        this.f28113d = i10;
        this.f28114e = InterfaceC7616s.a.f25880a;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: a */
    public final InterfaceC7616s mo10106a() {
        return this.f28114e;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: b */
    public final InterfaceC7608k mo10107b() {
        C8102a1 c8102a1 = new C8102a1(this.f28113d);
        c8102a1.f28114e = this.f28114e;
        ArrayList arrayList = c8102a1.f25876c;
        ArrayList arrayList2 = this.f25876c;
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((InterfaceC7608k) it.next()).mo10107b());
        }
        arrayList.addAll(arrayList3);
        return c8102a1;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: c */
    public final void mo10108c(InterfaceC7616s interfaceC7616s) {
        this.f28114e = interfaceC7616s;
    }

    public final String toString() {
        return "RemoteViewsRoot(modifier=" + this.f28114e + ", children=[\n" + m10109d() + "\n])";
    }
}
