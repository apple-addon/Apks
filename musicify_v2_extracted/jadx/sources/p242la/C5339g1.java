package p242la;

import Kf.f;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import Rb.n;
import S.C2076l;
import S.InterfaceC2052c0;
import U5.C2442p;
import Ub.r;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.q;
import p447w1.v;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: renamed from: la.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5339g1 implements q<InterfaceC2052c0, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U0 f63971a;

    public C5339g1(U0 u9) {
        this.f63971a = u9;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2052c0 interfaceC2052c0, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2052c0 FlowRow = interfaceC2052c0;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(FlowRow, "$this$FlowRow");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            for (String str : this.f63971a.f63758g) {
                i.a aVar = i.a.f14365a;
                i iVarF = f.f(aVar, ((p036bc.f) interfaceC6988n2.y(n.f17011f)).f35686k);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q = interfaceC6988n2.q();
                i iVarC = h.c(iVarF, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar2 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar2);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                interfaceC6988n2.P(-186467233);
                boolean zO = interfaceC6988n2.O(str);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C2442p(str, 1);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                i iVarB = v.b(aVar, false, (p308oi.l) objA);
                C5370r0 c5370r0 = new C5370r0(G1.f63551a);
                float f10 = F1.f63542a;
                r.a(iVarB, c5370r0, null, H0.i.c(-1737696337, true, new C5336f1(str), interfaceC6988n2), interfaceC6988n2, 1600896, 32);
                interfaceC6988n2.u();
            }
        }
        return Unit.f62964a;
    }
}
