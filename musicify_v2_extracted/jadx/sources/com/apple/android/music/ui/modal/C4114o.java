package com.apple.android.music.ui.modal;

import K.C1565w;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4114o implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f50984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<InterfaceC6988n, Integer, Unit> f50985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0.h f50986c;

    public C4114o(H0.h hVar, p308oi.p pVar, H0.h hVar2) {
        this.f50984a = hVar;
        this.f50985b = pVar;
        this.f50986c = hVar2;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarF = S.O0.f(C1565w.b(aVar, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35659q, ((p036bc.f) interfaceC6988n2.y(Rb.n.f17011f)).f35676a), p014ac.c.f28974a);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarF, interfaceC6988n2);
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
            S.B b10 = S.B.f18549a;
            interfaceC6988n2.P(593851646);
            H0.h hVar = this.f50984a;
            if (hVar != null) {
                hVar.invoke(interfaceC6988n2, 0);
                E1.M.c(C2062f1.f(C2062f1.e(aVar, 1.0f), p014ac.c.f28975b), interfaceC6988n2);
            }
            interfaceC6988n2.J();
            interfaceC6988n2.P(593860379);
            p308oi.p<InterfaceC6988n, Integer, Unit> pVar = this.f50985b;
            if (pVar != null) {
                pVar.invoke(interfaceC6988n2, 0);
                E1.M.c(C2062f1.f(C2062f1.e(aVar, 1.0f), p014ac.c.f28976c), interfaceC6988n2);
            }
            interfaceC6988n2.J();
            this.f50986c.invoke(b10, interfaceC6988n2, 6);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
