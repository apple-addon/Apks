package Ba;

import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.InterfaceC2050b1;
import S.T0;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B implements p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<C.d> f985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f987c;

    public B(List list, p308oi.a aVar, InterfaceC7000t0 interfaceC7000t0) {
        this.f985a = list;
        this.f986b = aVar;
        this.f987c = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.q
    public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2050b1 remember = interfaceC2050b1;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(remember, "$this$remember");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(aVar, interfaceC6988n2);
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
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            interfaceC6988n2.P(1902951421);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.h(Boolean.FALSE);
                interfaceC6988n2.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            interfaceC6988n2.J();
            C c10 = C.f988a;
            j0 j0Var = j0.f1143a;
            E1 e10 = Rb.n.f17008c;
            O0.i iVarN = C2062f1.n(aVar, ((p036bc.l) interfaceC6988n2.y(e10)).f35834t);
            InterfaceC7000t0 interfaceC7000t1 = this.f987c;
            O0.i iVarD = j0.d(iVarN, (l0) interfaceC7000t1.getValue());
            float f10 = ((p036bc.l) interfaceC6988n2.y(e10)).f35835u;
            T0 t9 = new T0(f10, f10, f10, f10);
            interfaceC6988n2.P(1902967107);
            Object objA2 = interfaceC6988n2.A();
            if (objA2 == c0912a) {
                objA2 = new C0982z(interfaceC7000t0, 0);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            c10.g(iVarD, t9, (p308oi.a) objA2, interfaceC6988n2, 3456);
            ArrayList arrayList = new ArrayList();
            interfaceC6988n2.P(1902974551);
            List<C.d> list = this.f985a;
            if (list != null) {
                for (C.d dVar : list) {
                    interfaceC6988n2.P(621123993);
                    boolean zO = interfaceC6988n2.O(dVar);
                    Object objA3 = interfaceC6988n2.A();
                    if (zO || objA3 == c0912a) {
                        objA3 = new A(dVar, 0);
                        interfaceC6988n2.t(objA3);
                    }
                    interfaceC6988n2.J();
                    p506z0.S s10 = p506z0.V.f85954a;
                    interfaceC6988n2.D((p308oi.a) objA3);
                    arrayList.add(dVar);
                }
            }
            interfaceC6988n2.J();
            interfaceC6988n2.P(1902984662);
            p308oi.a<Unit> aVar3 = this.f986b;
            if (aVar3 != null) {
                arrayList.add(new C.d(O1.q.s(interfaceC6988n2, R.string.more_options), R.drawable.ic_navbar_platter_more, null, null, aVar3, 12));
            }
            interfaceC6988n2.J();
            C.f988a.h(interfaceC7000t0, (l0) interfaceC7000t1.getValue(), arrayList, interfaceC6988n2, 3078);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
