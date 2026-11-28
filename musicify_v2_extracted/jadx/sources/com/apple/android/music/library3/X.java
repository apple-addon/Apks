package com.apple.android.music.library3;

import F7.C1124c;
import S.C2047a1;
import S.C2057e;
import S.C2058e0;
import S.C2062f1;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import Sb.C2307w1;
import com.apple.android.music.R;
import com.apple.android.music.library2.C3643a;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p446w0.C6522w3;
import p446w0.S5;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1124c f44533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3643a f44534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I.A0 f44535c;

    public X(C1124c c1124c, I.A0 a10, C3643a c3643a) {
        this.f44533a = c1124c;
        this.f44534b = c3643a;
        this.f44535c = a10;
    }

    @Override // p308oi.q
    public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n.a.C0912a c0912a;
        S.A Card = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(Card, "$this$Card");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarH = S.O0.h(aVar, E1.M.f(interfaceC6988n2, R.dimen.smaller_margin_8), 0.0f, 2);
            C2057e.l lVar = C2057e.f18733c;
            O0.e.a aVar2 = O0.c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar, aVar2, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarH, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar3);
            } else {
                interfaceC6988n2.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, interfaceC6988n2);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0Q, eVar, interfaceC6988n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(interfaceC6988n2, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(interfaceC6988n2, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, interfaceC6988n2);
            O0.i iVarE = C2062f1.e(C2062f1.v(aVar, null, 3), 1.0f);
            C2047a1 c2047a1A = S.Y0.a(C2057e.f18731a, O0.c.a.f14348j, interfaceC6988n2, 0);
            int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q2 = interfaceC6988n2.q();
            O0.i iVarC2 = O0.h.c(iVarE, interfaceC6988n2);
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar3);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2047a1A, cVar, interfaceC6988n2);
            H1.c(j0Q2, eVar, interfaceC6988n2);
            F9.k.e(iHashCode2, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
            H1.c(iVarC2, dVar, interfaceC6988n2);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            E1.M.c(new C2100x0(1.0f, true), interfaceC6988n2);
            Z0.c cVarA = p411u1.c.a(R.drawable.ic_social_card_close, interfaceC6988n2, 6);
            V0.r rVar = new V0.r(p411u1.a.a(interfaceC6988n2, R.color.secondary_label_color), 5);
            O0.i iVarW = C2062f1.w(S.O0.f(aVar, E1.M.f(interfaceC6988n2, R.dimen.smaller_margin_8)), null, 3);
            interfaceC6988n2.P(-264761859);
            C1124c c1124c = this.f44533a;
            boolean zO = interfaceC6988n2.O(c1124c);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a2) {
                objA = new F5.j(c1124c, 4);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            K.A0.a(cVarA, "", K.U.c(iVarW, false, null, null, (p308oi.a) objA, 15), null, null, 0.0f, rVar, interfaceC6988n2, 56, 56);
            interfaceC6988n2.u();
            O0.i iVarE2 = C2062f1.e(C2062f1.v(aVar, null, 3), 1.0f);
            C2103z c2103zA2 = C2099x.a(lVar, aVar2, interfaceC6988n2, 0);
            int iHashCode3 = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q3 = interfaceC6988n2.q();
            O0.i iVarC3 = O0.h.c(iVarE2, interfaceC6988n2);
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar3);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2103zA2, cVar, interfaceC6988n2);
            H1.c(j0Q3, eVar, interfaceC6988n2);
            F9.k.e(iHashCode3, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
            H1.c(iVarC3, dVar, interfaceC6988n2);
            C3643a c3643a = this.f44534b;
            String str = c3643a.f44234a;
            O0.e.a aVar4 = O0.c.a.f14351n;
            C2058e0 c2058e0 = new C2058e0(aVar4);
            E1 e10 = Rb.n.f17010e;
            S5.b(str, c2058e0, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(e10)).f35713q.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 130040);
            InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
            interfaceC6988n3.P(-264734702);
            Float f10 = c3643a.f44235b;
            if (f10 == null) {
                c0912a = c0912a2;
            } else if (f10.floatValue() > 0.0f) {
                interfaceC6988n3.P(383218197);
                O0.i iVarF = Kf.f.f(C2062f1.e(S.O0.f(aVar, E1.M.f(interfaceC6988n3, R.dimen.smaller_margin_8)), 1.0f), ((p036bc.f) interfaceC6988n3.y(Rb.n.f17011f)).f35681f);
                long jA = p411u1.a.a(interfaceC6988n3, R.color.label_color);
                long jA2 = p411u1.a.a(interfaceC6988n3, R.color.primary_fill_color);
                float f11 = 0;
                interfaceC6988n3.P(-264714610);
                boolean zO2 = interfaceC6988n3.O(f10);
                Object objA2 = interfaceC6988n3.A();
                c0912a = c0912a2;
                if (zO2 || objA2 == c0912a) {
                    objA2 = new C2307w1(f10, 4);
                    interfaceC6988n3.t(objA2);
                }
                p308oi.a aVar5 = (p308oi.a) objA2;
                Object objC = A.b.c(interfaceC6988n3, -264710280);
                if (objC == c0912a) {
                    objC = new Fj.q(2);
                    interfaceC6988n3.t(objC);
                }
                interfaceC6988n3.J();
                C6522w3.c(aVar5, iVarF, jA, jA2, 0, f11, (p308oi.l) objC, interfaceC6988n3, 1769472);
                interfaceC6988n3 = interfaceC6988n3;
                interfaceC6988n3.J();
            } else {
                c0912a = c0912a2;
                interfaceC6988n3.P(384032784);
                C6522w3.d(Kf.f.f(C2062f1.e(S.O0.f(aVar, E1.M.f(interfaceC6988n3, R.dimen.smaller_margin_8)), 1.0f), ((p036bc.f) interfaceC6988n3.y(Rb.n.f17011f)).f35681f), p411u1.a.a(interfaceC6988n3, R.color.label_color), p411u1.a.a(interfaceC6988n3, R.color.primary_fill_color), 0, 0, interfaceC6988n3, 24576, 8);
                interfaceC6988n3.J();
            }
            interfaceC6988n3.J();
            interfaceC6988n3.P(-264683222);
            String str2 = c3643a.f44236c;
            if (str2 != null) {
                O0.i iVarH2 = S.O0.h(C2062f1.e(C2062f1.v(aVar, null, 3), 1.0f), 0.0f, E1.M.f(interfaceC6988n3, R.dimen.default_padding), 1);
                C2103z c2103zA3 = C2099x.a(lVar, aVar4, interfaceC6988n3, 48);
                int iHashCode4 = Long.hashCode(interfaceC6988n3.m());
                p506z0.J0 j0Q4 = interfaceC6988n3.q();
                O0.i iVarC4 = O0.h.c(iVarH2, interfaceC6988n3);
                if (interfaceC6988n3.k() == null) {
                    Nj.K.g();
                    throw null;
                }
                interfaceC6988n3.G();
                if (interfaceC6988n3.g()) {
                    interfaceC6988n3.H(aVar3);
                } else {
                    interfaceC6988n3.r();
                }
                H1.c(c2103zA3, cVar, interfaceC6988n3);
                H1.c(j0Q4, eVar, interfaceC6988n3);
                F9.k.e(iHashCode4, interfaceC6988n3, bVar, interfaceC6988n3, c0784a);
                H1.c(iVarC4, dVar, interfaceC6988n3);
                O0.i iVarW2 = C2062f1.w(aVar, null, 3);
                interfaceC6988n3.P(-1920909135);
                I.A0 a11 = this.f44535c;
                boolean zO3 = interfaceC6988n3.O(a11);
                Object objA3 = interfaceC6988n3.A();
                if (zO3 || objA3 == c0912a) {
                    objA3 = new N5.Y(a11, 2);
                    interfaceC6988n3.t(objA3);
                }
                interfaceC6988n3.J();
                InterfaceC6988n interfaceC6988n4 = interfaceC6988n3;
                S5.b(str2, K.U.c(iVarW2, false, null, null, (p308oi.a) objA3, 15), p411u1.a.a(interfaceC6988n3, R.color.color_primary), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n3.y(e10)).f35710n.d(interfaceC6988n3), interfaceC6988n4, 0, 0, 131064);
                interfaceC6988n3 = interfaceC6988n4;
                interfaceC6988n3.u();
            }
            interfaceC6988n3.J();
            interfaceC6988n3.u();
            interfaceC6988n3.u();
        }
        return Unit.f62964a;
    }
}
