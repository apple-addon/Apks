package X6;

import G5.k;
import Nj.K;
import S.A;
import S.C2047a1;
import S.C2051c;
import S.C2057e;
import S.C2062f1;
import S.Y0;
import java.util.ArrayList;
import kotlin.Unit;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements q<A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f25882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l<p496yb.b, Unit> f25883b;

    public i(ArrayList arrayList, l lVar) {
        this.f25882a = arrayList;
        this.f25883b = lVar;
    }

    @Override // p308oi.q
    public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        A AppleAlertDialog = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(AppleAlertDialog, "$this$AppleAlertDialog");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i iVarE = C2062f1.e(O0.i.a.f14365a, 1.0f);
            C2057e.k kVar = C2057e.f18731a;
            C2047a1 c2047a1A = Y0.a(new C2057e.j(p014ac.c.f28977d, true, new C2051c(0)), O0.c.a.f14348j, interfaceC6988n2, 6);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarE, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            interfaceC6988n2.P(815776636);
            ArrayList<p496yb.b> arrayList = this.f25882a;
            if (arrayList != null) {
                for (p496yb.b bVar : arrayList) {
                    String str = bVar.f85187a;
                    if (str == null) {
                        str = "";
                    }
                    String str2 = str;
                    interfaceC6988n2.P(-126769524);
                    l<p496yb.b, Unit> lVar = this.f25883b;
                    boolean zO = interfaceC6988n2.O(lVar) | interfaceC6988n2.C(bVar);
                    Object objA = interfaceC6988n2.A();
                    if (zO || objA == InterfaceC6988n.a.f86081a) {
                        objA = new k(lVar, 2, bVar);
                        interfaceC6988n2.t(objA);
                    }
                    interfaceC6988n2.J();
                    p014ac.b.a(str2, (p308oi.a) objA, null, 0L, null, interfaceC6988n2, 0, 28);
                }
            }
            interfaceC6988n2.J();
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
