package com.apple.android.music.ui.modal;

import K.C1565w;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class W0 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0.i f50807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f50808b;

    public W0(O0.i iVar, int i10) {
        this.f50807a = iVar;
        this.f50808b = i10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        O0.i iVarA;
        int i10 = 6;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(-1721538361);
            Object objA = interfaceC6988n2.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new Q7.b(i10);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            O0.i iVarB = p447w1.v.b(this.f50807a, false, (p308oi.l) objA);
            C2057e.k kVar = C2057e.f18731a;
            C2047a1 c2047a1A = S.Y0.a(C2057e.g(X0.f50824c), O0.c.a.f14348j, interfaceC6988n2, 6);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarB, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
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
            interfaceC6988n2.P(-1186088207);
            for (int i11 = 0; i11 < 4; i11++) {
                int i12 = this.f50808b;
                O0.i.a aVar2 = O0.i.a.f14365a;
                if (i11 < i12) {
                    interfaceC6988n2.P(-1924484106);
                    iVarA = C1565w.b(aVar2, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z, p003a0.h.f28635a);
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(-1924284156);
                    iVarA = K.E.a(X0.f50825d, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35620G, aVar2, p003a0.h.f28635a);
                    interfaceC6988n2.J();
                }
                C2076l.a(C2062f1.n(aVar2, X0.f50823b).d1(iVarA), interfaceC6988n2, 0);
            }
            interfaceC6988n2.J();
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
