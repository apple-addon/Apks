package com.apple.android.music.ui.modal;

import S.C2057e;
import S.C2058e0;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4120r0 implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f51010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f51011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f51012c;

    public C4120r0(String str, String str2, p308oi.a<Unit> aVar) {
        this.f51010a = str;
        this.f51011b = str2;
        this.f51012c = aVar;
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
            O0.i iVarE = C2062f1.e(S.O0.f(aVar, C4124t0.f51024b), 1.0f);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n3, 0);
            int iHashCode = Long.hashCode(interfaceC6988n3.m());
            p506z0.J0 j0Q = interfaceC6988n3.q();
            O0.i iVarC = O0.h.c(iVarE, interfaceC6988n3);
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
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n3);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n3);
            H1.a(interfaceC6988n3, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n3, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n3);
            interfaceC6988n3.P(800844483);
            String str = this.f51010a;
            if (str != null) {
                S5.b(str, null, ((p036bc.a) interfaceC6988n3.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(5), 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n3.y(Rb.n.f17010e)).l.d(interfaceC6988n3), interfaceC6988n3, 0, 0, 130042);
                interfaceC6988n3 = interfaceC6988n3;
            }
            interfaceC6988n3.J();
            interfaceC6988n3.P(800855685);
            String str2 = this.f51011b;
            if (str2 != null) {
                interfaceC6988n2 = interfaceC6988n3;
                S5.b(str2, S.O0.h(aVar, 0.0f, C4124t0.f51023a, 1), ((p036bc.a) interfaceC6988n3.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(5), 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n3.y(Rb.n.f17010e)).l.d(interfaceC6988n3), interfaceC6988n2, 48, 0, 130040);
            } else {
                interfaceC6988n2 = interfaceC6988n3;
            }
            interfaceC6988n2.J();
            p446w0.L.c(this.f51012c, new C2058e0(O0.c.a.f14352o), false, null, null, null, P.f50752a, interfaceC6988n2, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 508);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
