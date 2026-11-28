package p651g3;

import bi.C10077p;
import java.util.ArrayList;
import java.util.Iterator;
import p480X2.AbstractC7613p;
import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;

/* JADX INFO: renamed from: g3.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18655o extends AbstractC7613p {

    /* JADX INFO: renamed from: d */
    public InterfaceC7616s f60129d;

    /* JADX INFO: renamed from: e */
    public int f60130e;

    /* JADX INFO: renamed from: f */
    public int f60131f;

    public C18655o() {
        super(0, 3);
        this.f60129d = InterfaceC7616s.a.f25880a;
        this.f60130e = 0;
        this.f60131f = 0;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: a */
    public final InterfaceC7616s mo10106a() {
        return this.f60129d;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: b */
    public final InterfaceC7608k mo10107b() {
        C18655o c18655o = new C18655o();
        c18655o.f60129d = this.f60129d;
        c18655o.f60130e = this.f60130e;
        c18655o.f60131f = this.f60131f;
        ArrayList arrayList = c18655o.f25876c;
        ArrayList arrayList2 = this.f25876c;
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((InterfaceC7608k) it.next()).mo10107b());
        }
        arrayList.addAll(arrayList3);
        return c18655o;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: c */
    public final void mo10108c(InterfaceC7616s interfaceC7616s) {
        this.f60129d = interfaceC7616s;
    }

    public final String toString() {
        return "EmittableColumn(modifier=" + this.f60129d + ", verticalAlignment=" + ((Object) C18641a.b.m24780b(this.f60130e)) + ", horizontalAlignment=" + ((Object) C18641a.a.m24778b(this.f60131f)) + ", children=[\n" + m10109d() + "\n])";
    }
}
