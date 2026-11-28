package com.apple.android.music.ui.modal;

import I.C1260q0;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import U.InterfaceC2404d;
import V0.C2558y;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p446w0.C6529x3;
import p446w0.C6543z3;
import p447w1.C6557l;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class F implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K f50668a;

    public F(K k10) {
        this.f50668a = k10;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        boolean z10 = true;
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            K k10 = this.f50668a;
            Z z11 = k10.f50709d;
            C4091c0 c4091c0 = z11 != null ? z11.f50833c : null;
            interfaceC6988n2.P(-399862873);
            O0.i.a aVar = O0.i.a.f14365a;
            if (c4091c0 != null) {
                E1.M.c(C2062f1.f(aVar, ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35822g), interfaceC6988n2);
                C4089b0.a(c4091c0, interfaceC6988n2, 0);
                E1.M.c(C2062f1.f(aVar, 6), interfaceC6988n2);
                Unit unit = Unit.f62964a;
            }
            interfaceC6988n2.J();
            O0.i iVarH = S.O0.h(Bh.b.g(aVar), H.f50690k, 0.0f, 2);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarH, interfaceC6988n2);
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
            interfaceC6988n2.P(1679401024);
            int i10 = 0;
            for (Object obj : k10.f50706a) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                Z z12 = (Z) obj;
                C4091c0 c4091c1 = z12.f50833c;
                O0.i iVarF = C2062f1.f(C2062f1.e(aVar, 1.0f), H.f50691m);
                int i12 = k10.f50708c;
                int i13 = z12.f50835e;
                boolean z13 = i13 == i12 ? z10 : false;
                C6557l c6557l = new C6557l(3);
                interfaceC6988n2.P(-542727076);
                boolean zC = interfaceC6988n2.C(z12);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C1260q0(z12, 7);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                O0.i iVarB = Z.c.b(iVarF, z13, false, c6557l, (p308oi.a) objA, 10);
                O0.e.b bVar = O0.c.a.f14349k;
                C2057e.k kVar = C2057e.f18731a;
                C2047a1 c2047a1A = S.Y0.a(C2057e.g(H.l), bVar, interfaceC6988n2, 54);
                int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
                p506z0.J0 j0Q2 = interfaceC6988n2.q();
                O0.i iVarC2 = O0.h.c(iVarB, interfaceC6988n2);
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
                H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q2, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                interfaceC6988n2.P(-1977128061);
                C4091c0 c4091c2 = z12.f50833c;
                if (c4091c2 != null) {
                    boolean z14 = i13 == i12 ? z10 : false;
                    X x10 = z12.f50832b;
                    long j10 = x10 != null ? x10.f50813e : C2558y.f23308f;
                    E1 e10 = Rb.n.f17009d;
                    C6543z3.a(z14, null, false, new C6529x3(j10, ((p036bc.a) interfaceC6988n2.y(e10)).f35642b, ((p036bc.a) interfaceC6988n2.y(e10)).f35642b, ((p036bc.a) interfaceC6988n2.y(e10)).f35642b), interfaceC6988n2, 48, 44);
                    C4089b0.b(c4091c2, interfaceC6988n2, 0);
                }
                interfaceC6988n2.J();
                interfaceC6988n2.u();
                k10 = k10;
                i10 = i11;
                z10 = true;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
