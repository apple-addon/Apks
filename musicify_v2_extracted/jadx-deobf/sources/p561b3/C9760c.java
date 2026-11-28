package p561b3;

import bi.C10077p;
import java.util.ArrayList;
import java.util.Iterator;
import p480X2.AbstractC7612o;
import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;
import p651g3.C18637B;

/* JADX INFO: renamed from: b3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9760c extends AbstractC7612o {

    /* JADX INFO: renamed from: e */
    public InterfaceC7616s f35547e = C18637B.m24770c(C18637B.m24774g(InterfaceC7616s.a.f25880a));

    /* JADX INFO: renamed from: f */
    public long f35548f;

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: a */
    public final InterfaceC7616s mo10106a() {
        return this.f35547e;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: b */
    public final InterfaceC7608k mo10107b() {
        C9760c c9760c = new C9760c();
        c9760c.f35548f = this.f35548f;
        c9760c.f25873d = this.f25873d;
        ArrayList arrayList = c9760c.f25876c;
        ArrayList arrayList2 = this.f25876c;
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((InterfaceC7608k) it.next()).mo10107b());
        }
        arrayList.addAll(arrayList3);
        return c9760c;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: c */
    public final void mo10108c(InterfaceC7616s interfaceC7616s) {
        this.f35547e = interfaceC7616s;
    }

    public final String toString() {
        return "EmittableLazyListItem(modifier=" + this.f35547e + ", alignment=" + this.f25873d + ", children=[\n" + m10109d() + "\n])";
    }
}
