package p507z1;

import D1.f;
import O1.c;
import O1.n;
import p312p1.C5675o0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U {
    public static final T a(InterfaceC6988n interfaceC6988n) {
        f.a aVar = (f.a) interfaceC6988n.y(C5675o0.f67969k);
        c cVar = (c) interfaceC6988n.y(C5675o0.f67966h);
        n nVar = (n) interfaceC6988n.y(C5675o0.f67971n);
        boolean zO = interfaceC6988n.O(aVar) | interfaceC6988n.O(cVar) | interfaceC6988n.e(nVar.ordinal()) | interfaceC6988n.e(8);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            objA = new T(aVar, cVar, nVar, 8);
            interfaceC6988n.t(objA);
        }
        return (T) objA;
    }
}
