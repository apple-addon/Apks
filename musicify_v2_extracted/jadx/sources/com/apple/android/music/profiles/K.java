package com.apple.android.music.profiles;

import S.C2057e;
import S.C2099x;
import S.C2103z;
import U.InterfaceC2404d;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W.d f47649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C7015c f47650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D f47651c;

    public K(W.d dVar, C7015c c7015c, D d10) {
        this.f47649a = dVar;
        this.f47650b = c7015c;
        this.f47651c = d10;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(item, "$this$item");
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
            interfaceC6988n2.P(1494372540);
            W.d dVar = this.f47649a;
            d0 d0Var = dVar.f47682c;
            if (d0Var.f47717f) {
                e0.b(d0Var, interfaceC6988n2, 0);
            }
            interfaceC6988n2.J();
            interfaceC6988n2.P(1494381681);
            boolean zC = interfaceC6988n2.C(dVar);
            D d10 = this.f47651c;
            boolean zO = zC | interfaceC6988n2.O(d10);
            Object objA = interfaceC6988n2.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new J(dVar, 0, d10);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            e0.a(null, dVar.f47682c, this.f47650b, (p308oi.a) objA, interfaceC6988n2, 0);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
