package p446w0;

import F9.f;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import S.C2047a1;
import S.C2053c1;
import S.C2057e;
import S.C2062f1;
import S.InterfaceC2050b1;
import S.O0;
import S.T0;
import S.Y0;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p308oi.q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T0 f78289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> f78290b;

    public J(T0 t9, q qVar) {
        this.f78289a = t9;
        this.f78290b = qVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            i iVarE = O0.e(C2062f1.a(i.a.f14365a, C.f78012c, C.f78013d), this.f78289a);
            C2047a1 c2047a1A = Y0.a(C2057e.f18735e, c.a.f14349k, interfaceC6988n2, 54);
            int iK = interfaceC6988n2.K();
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = h.c(iVarE, interfaceC6988n2);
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
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (interfaceC6988n2.g() || !l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                f.d(iK, interfaceC6988n2, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            this.f78290b.invoke(C2053c1.f18727a, interfaceC6988n2, 6);
            interfaceC6988n2.u();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
