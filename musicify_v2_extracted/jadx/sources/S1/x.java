package S1;

import kotlin.Unit;
import p252m1.C5467r0;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f19090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f19091b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(L l, InterfaceC7000t0 interfaceC7000t0) {
        super(2);
        this.f19090a = l;
        this.f19091b = interfaceC7000t0;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            O0.i.a aVar = O0.i.a.f14365a;
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C2126v.f19088a;
                interfaceC6988n2.t(objA);
            }
            O0.i iVarB = p447w1.v.b(aVar, false, (p308oi.l) objA);
            L l = this.f19090a;
            boolean zC = interfaceC6988n2.C(l);
            Object objA2 = interfaceC6988n2.A();
            if (zC || objA2 == c0912a) {
                objA2 = new w(l);
                interfaceC6988n2.t(objA2);
            }
            O0.i iVarD = R6.b.d(C5467r0.a(iVarB, (p308oi.l) objA2), l.getCanCalculatePosition() ? 1.0f : 0.0f);
            p506z0.T t9 = C2116k.f19054a;
            p308oi.p pVar = (p308oi.p) this.f19091b.getValue();
            Object objA3 = interfaceC6988n2.A();
            if (objA3 == c0912a) {
                objA3 = z.f19094a;
                interfaceC6988n2.t(objA3);
            }
            InterfaceC5434a0 interfaceC5434a0 = (InterfaceC5434a0) objA3;
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarD, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(interfaceC5434a0, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            pVar.invoke(interfaceC6988n2, 0);
            interfaceC6988n2.u();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
