package Q9;

import K.i1;
import K.p1;
import N5.Q;
import Nj.K;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.InterfaceC2095v;
import S.O0;
import V0.L;
import com.apple.android.music.R;
import java.util.List;
import kotlin.Unit;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.D1;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<n> f15767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Integer f15768b;

    public l(List<n> list, Integer num) {
        this.f15767a = list;
        this.f15768b = num;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n, Integer num) {
        O0.i iVarC;
        InterfaceC6988n interfaceC6988n2;
        int i10 = 1;
        InterfaceC2095v BoxWithConstraints = interfaceC2095v;
        InterfaceC6988n interfaceC6988n3 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n3.O(BoxWithConstraints) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n3.j()) {
            interfaceC6988n3.I();
        } else {
            float fE = BoxWithConstraints.e();
            p1 p1VarB = i1.b(interfaceC6988n3);
            interfaceC6988n3.P(-1425714339);
            Object objA = interfaceC6988n3.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.f(new Q(p1VarB, i10));
                interfaceC6988n3.t(objA);
            }
            D1 d10 = (D1) objA;
            interfaceC6988n3.J();
            interfaceC6988n3.P(-1425690764);
            boolean zBooleanValue = ((Boolean) d10.getValue()).booleanValue();
            O0.i.a aVar = O0.i.a.f14365a;
            if (zBooleanValue) {
                O0.i iVarC2 = L.c(aVar, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 458751);
                interfaceC6988n3.P(-1425680625);
                Object objA2 = interfaceC6988n3.A();
                if (objA2 == c0912a) {
                    objA2 = new k(0);
                    interfaceC6988n3.t(objA2);
                }
                interfaceC6988n3.J();
                iVarC = S0.l.c(iVarC2, (p308oi.l) objA2);
            } else {
                iVarC = aVar;
            }
            interfaceC6988n3.J();
            O0.i iVarD1 = C2062f1.h(i1.c(iVarC, p1VarB, true, true), fE, 0.0f, 2).d1(((Boolean) d10.getValue()).booleanValue() ? O0.j(aVar, 0.0f, 0.0f, 0.0f, c.f15742h, 7) : aVar);
            List<n> list = this.f15767a;
            C2103z c2103zA = C2099x.a(list.isEmpty() ? C2057e.f18735e : C2057e.f18733c, O0.c.a.f14351n, interfaceC6988n3, 48);
            int iHashCode = Long.hashCode(interfaceC6988n3.m());
            J0 j0Q = interfaceC6988n3.q();
            O0.i iVarC3 = O0.h.c(iVarD1, interfaceC6988n3);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n3.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n3.G();
            if (interfaceC6988n3.g()) {
                interfaceC6988n3.H(aVar2);
            } else {
                interfaceC6988n3.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n3);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n3);
            H1.a(interfaceC6988n3, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n3, InterfaceC5563g.a.f66773h);
            H1.c(iVarC3, InterfaceC5563g.a.f66769d, interfaceC6988n3);
            if (list.isEmpty()) {
                interfaceC6988n3.P(-1312981872);
                a.a(C2062f1.n(aVar, c.f15735a), interfaceC6988n3, 6);
                m.a(R.string.whats_new_title_fresh_install, 3, interfaceC6988n3, 6);
                int iIntValue2 = this.f15768b.intValue();
                O0.i iVarE = C2062f1.e(aVar, 1.0f);
                float f10 = c.f15737c;
                E1 e10 = Rb.n.f17008c;
                interfaceC6988n2 = interfaceC6988n3;
                S5.b(O1.q.s(interfaceC6988n3, iIntValue2), O0.j(iVarE, ((p036bc.l) interfaceC6988n3.y(e10)).f35817b, f10, ((p036bc.l) interfaceC6988n3.y(e10)).f35817b, 0.0f, 8), ((p036bc.a) interfaceC6988n3.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n3.y(Rb.n.f17010e)).f35702e.d(interfaceC6988n3), interfaceC6988n2, 0, 0, 130040);
                Unit unit = Unit.f62964a;
                interfaceC6988n2.J();
            } else {
                interfaceC6988n3.P(-1313448174);
                float f11 = c.f15738d;
                E1 e11 = Rb.n.f17008c;
                q.b(0, O0.j(aVar, ((p036bc.l) interfaceC6988n3.y(e11)).f35817b, f11, ((p036bc.l) interfaceC6988n3.y(e11)).f35817b, 0.0f, 8), list, interfaceC6988n3);
                interfaceC6988n3.J();
                interfaceC6988n2 = interfaceC6988n3;
            }
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
