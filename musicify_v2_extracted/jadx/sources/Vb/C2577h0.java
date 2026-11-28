package Vb;

import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import Sb.G1;
import V0.C2558y;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Vb.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2577h0 implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p199j7.a f23935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f23936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p003a0.g f23937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2558y f23938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f23939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f23940f;

    public C2577h0(p199j7.a aVar, String str, p003a0.g gVar, C2558y c2558y, String str2, String str3) {
        this.f23935a = aVar;
        this.f23936b = str;
        this.f23937c = gVar;
        this.f23938d = c2558y;
        this.f23939e = str2;
        this.f23940f = str3;
    }

    @Override // p308oi.q
    public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2;
        S.A Card = a10;
        InterfaceC6988n interfaceC6988n3 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(Card, "$this$Card");
        if ((iIntValue & 17) == 16 && interfaceC6988n3.j()) {
            interfaceC6988n3.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(interfaceC6988n3.m());
            p506z0.J0 j0Q = interfaceC6988n3.q();
            O0.i iVarC = O0.h.c(aVar, interfaceC6988n3);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n3.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n3.G();
            if (interfaceC6988n3.g()) {
                interfaceC6988n3.H(aVar2);
            } else {
                interfaceC6988n3.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, interfaceC6988n3);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0Q, eVar, interfaceC6988n3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(interfaceC6988n3, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(interfaceC6988n3, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, interfaceC6988n3);
            C2086q c2086q = C2086q.f18836a;
            O0.i iVarD = C2062f1.d(aVar, 1.0f);
            O0.e.a aVar3 = O0.c.a.f14351n;
            C2057e.l lVar = C2057e.f18733c;
            C2103z c2103zA = C2099x.a(lVar, aVar3, interfaceC6988n3, 48);
            int iHashCode2 = Long.hashCode(interfaceC6988n3.m());
            p506z0.J0 j0Q2 = interfaceC6988n3.q();
            O0.i iVarC2 = O0.h.c(iVarD, interfaceC6988n3);
            if (interfaceC6988n3.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n3.G();
            if (interfaceC6988n3.g()) {
                interfaceC6988n3.H(aVar2);
            } else {
                interfaceC6988n3.r();
            }
            H1.c(c2103zA, cVar, interfaceC6988n3);
            H1.c(j0Q2, eVar, interfaceC6988n3);
            F9.k.e(iHashCode2, interfaceC6988n3, bVar, interfaceC6988n3, c0784a);
            H1.c(iVarC2, dVar, interfaceC6988n3);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, true);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode3 = Long.hashCode(interfaceC6988n3.m());
            p506z0.J0 j0Q3 = interfaceC6988n3.q();
            O0.i iVarC3 = O0.h.c(c2100x0, interfaceC6988n3);
            if (interfaceC6988n3.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n3.G();
            if (interfaceC6988n3.g()) {
                interfaceC6988n3.H(aVar2);
            } else {
                interfaceC6988n3.r();
            }
            H1.c(interfaceC5434a0D2, cVar, interfaceC6988n3);
            H1.c(j0Q3, eVar, interfaceC6988n3);
            F9.k.e(iHashCode3, interfaceC6988n3, bVar, interfaceC6988n3, c0784a);
            H1.c(iVarC3, dVar, interfaceC6988n3);
            G1.a(C2062f1.n(aVar, C2581j0.f23969c), this.f23936b, null, 1.0f, this.f23937c, false, this.f23935a.a(), this.f23938d, null, null, 0, null, interfaceC6988n3, 199686, 0, 3844);
            interfaceC6988n3.u();
            E1.M.c(C2062f1.f(aVar, C2581j0.f23967a), interfaceC6988n3);
            interfaceC6988n3.u();
            O0.i iVarA = c2086q.a(O0.j(aVar, 0.0f, 0.0f, 0.0f, C2581j0.f23968b, 7), O0.c.a.f14346h);
            C2103z c2103zA2 = C2099x.a(lVar, aVar3, interfaceC6988n3, 48);
            int iHashCode4 = Long.hashCode(interfaceC6988n3.m());
            p506z0.J0 j0Q4 = interfaceC6988n3.q();
            O0.i iVarC4 = O0.h.c(iVarA, interfaceC6988n3);
            if (interfaceC6988n3.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n3.G();
            if (interfaceC6988n3.g()) {
                interfaceC6988n3.H(aVar2);
            } else {
                interfaceC6988n3.r();
            }
            H1.c(c2103zA2, cVar, interfaceC6988n3);
            H1.c(j0Q4, eVar, interfaceC6988n3);
            F9.k.e(iHashCode4, interfaceC6988n3, bVar, interfaceC6988n3, c0784a);
            H1.c(iVarC4, dVar, interfaceC6988n3);
            interfaceC6988n3.P(-1968512060);
            String str = this.f23939e;
            if (str != null) {
                S5.b(str, null, ((p036bc.a) interfaceC6988n3.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 2, false, 2, 0, null, ((p036bc.g) interfaceC6988n3.y(Rb.n.f17010e)).f35717u.d(interfaceC6988n3), interfaceC6988n3, 0, 24960, 109562);
                interfaceC6988n3 = interfaceC6988n3;
            }
            interfaceC6988n3.J();
            interfaceC6988n3.P(-1968497565);
            String str2 = this.f23940f;
            if (str2 != null) {
                interfaceC6988n2 = interfaceC6988n3;
                S5.b(str2, null, ((p036bc.a) interfaceC6988n3.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 2, false, 1, 0, null, ((p036bc.g) interfaceC6988n3.y(Rb.n.f17010e)).w.d(interfaceC6988n3), interfaceC6988n2, 0, 24960, 109562);
            } else {
                interfaceC6988n2 = interfaceC6988n3;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.u();
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
