package p446w0;

import F9.f;
import H0.h;
import Nj.K;
import O0.c;
import O0.i;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.Y0;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R0 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f78538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f78539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f78540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ F0 f78541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ X f78542e;

    public R0(h hVar, h hVar2, h hVar3, F0 f10, X x10) {
        this.f78538a = hVar;
        this.f78539b = hVar2;
        this.f78540c = hVar3;
        this.f78541d = f10;
        this.f78542e = x10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        C2057e.InterfaceC0196e interfaceC0196e;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            i.a aVar = i.a.f14365a;
            i iVarE = C2062f1.e(aVar, 1.0f);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, interfaceC6988n2, 0);
            int iK = interfaceC6988n2.K();
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = O0.h.c(iVarE, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, interfaceC6988n2);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0Q, eVar, interfaceC6988n2);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (interfaceC6988n2.g() || !l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                f.d(iK, interfaceC6988n2, iK, bVar);
            }
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, interfaceC6988n2);
            h hVar = this.f78538a;
            h hVar2 = this.f78539b;
            if (hVar == null || hVar2 == null) {
                interfaceC0196e = hVar != null ? C2057e.f18731a : C2057e.f18732b;
            } else {
                interfaceC0196e = C2057e.f18737g;
            }
            i iVarE2 = C2062f1.e(aVar, 1.0f);
            C2047a1 c2047a1A = Y0.a(interfaceC0196e, c.a.f14349k, interfaceC6988n2, 48);
            int iK2 = interfaceC6988n2.K();
            J0 j0Q2 = interfaceC6988n2.q();
            i iVarC2 = O0.h.c(iVarE2, interfaceC6988n2);
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2047a1A, cVar, interfaceC6988n2);
            H1.c(j0Q2, eVar, interfaceC6988n2);
            if (interfaceC6988n2.g() || !l.c(interfaceC6988n2.A(), Integer.valueOf(iK2))) {
                f.d(iK2, interfaceC6988n2, iK2, bVar);
            }
            H1.c(iVarC2, dVar, interfaceC6988n2);
            if (hVar != null) {
                interfaceC6988n2.P(-516028300);
                S5.a(this.f78542e, H0.i.c(-738208900, true, new Q0(hVar), interfaceC6988n2), interfaceC6988n2, 48);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-515838022);
                interfaceC6988n2.J();
            }
            if (hVar2 == null) {
                interfaceC6988n2.P(-515799087);
            } else {
                interfaceC6988n2.P(260455984);
                hVar2.invoke(interfaceC6988n2, 0);
            }
            interfaceC6988n2.J();
            interfaceC6988n2.u();
            if (this.f78540c == null && hVar == null && hVar2 == null) {
                interfaceC6988n2.P(-250277930);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-250360576);
                C1.a(null, 0.0f, this.f78541d.f78155x, interfaceC6988n2, 0, 3);
                interfaceC6988n2.J();
            }
            interfaceC6988n2.u();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
