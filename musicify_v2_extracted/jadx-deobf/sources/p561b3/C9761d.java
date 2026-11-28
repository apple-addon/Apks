package p561b3;

import bi.C10077p;
import java.util.ArrayList;
import java.util.Iterator;
import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;

/* JADX INFO: renamed from: b3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9761d extends AbstractC9762e {
    public C9761d() {
        super(0, 1);
        this.f35549d = InterfaceC7616s.a.f25880a;
        this.f35550e = new AbstractC9764g.b(1);
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: b */
    public final InterfaceC7608k mo10107b() {
        C9761d c9761d = new C9761d();
        c9761d.f35549d = this.f35549d;
        c9761d.f35550e = this.f35550e;
        ArrayList arrayList = c9761d.f25876c;
        ArrayList arrayList2 = this.f25876c;
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((InterfaceC7608k) it.next()).mo10107b());
        }
        arrayList.addAll(arrayList3);
        return c9761d;
    }
}
