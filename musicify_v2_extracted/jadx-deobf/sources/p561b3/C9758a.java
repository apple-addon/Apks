package p561b3;

import bi.C10077p;
import java.util.ArrayList;
import java.util.Iterator;
import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;

/* JADX INFO: renamed from: b3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9758a extends AbstractC9759b {
    public C9758a() {
        super(0, 1);
        this.f35545d = InterfaceC7616s.a.f25880a;
        this.f35546e = 0;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: b */
    public final InterfaceC7608k mo10107b() {
        C9758a c9758a = new C9758a();
        c9758a.f35545d = this.f35545d;
        c9758a.f35546e = this.f35546e;
        ArrayList arrayList = c9758a.f25876c;
        ArrayList arrayList2 = this.f25876c;
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((InterfaceC7608k) it.next()).mo10107b());
        }
        arrayList.addAll(arrayList3);
        return c9758a;
    }
}
