package Vb;

import Rb.C1872a;
import Rb.C1873b;
import Rb.C1874c;
import p506z0.E1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class J {
    public static I a(InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(-589353956);
        C1873b c1873bA = C1874c.a(interfaceC6988n);
        interfaceC6988n.P(-397573060);
        if (c1873bA == null) {
            E1 e10 = Rb.n.f17009d;
            I i10 = new I(((p036bc.a) interfaceC6988n.y(e10)).f35667z, ((p036bc.a) interfaceC6988n.y(e10)).f35614A, ((p036bc.a) interfaceC6988n.y(e10)).f35642b, C1872a.e(interfaceC6988n));
            interfaceC6988n.J();
            interfaceC6988n.J();
            return i10;
        }
        interfaceC6988n.J();
        interfaceC6988n.P(-397571107);
        boolean zO = interfaceC6988n.O(c1873bA);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            m7.d.a aVar = c1873bA.f16994d;
            long jC = F3.m.c(aVar.f65136b);
            objA = new I(F3.m.c(aVar.f65135a), jC, jC, jC);
            interfaceC6988n.t(objA);
        }
        I i11 = (I) objA;
        interfaceC6988n.J();
        interfaceC6988n.J();
        return i11;
    }
}
