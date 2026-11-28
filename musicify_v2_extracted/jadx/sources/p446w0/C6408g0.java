package p446w0;

import C4.f;
import H.U;
import H0.h;
import H0.i;
import Nj.K;
import O0.c;
import O0.e;
import S.C2076l;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p308oi.q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;

/* JADX INFO: renamed from: w0.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6408g0 implements q<U, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f79153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f79154b;

    public C6408g0(long j10, h hVar) {
        this.f79153a = hVar;
        this.f79154b = j10;
    }

    @Override // p308oi.q
    public final Unit invoke(U u9, InterfaceC6988n interfaceC6988n, Integer num) {
        h hVarC;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        float f10 = C6443l0.f79342a;
        h hVar = this.f79153a;
        if (hVar != null) {
            interfaceC6988n2.P(1575390813);
            hVarC = i.c(-237350650, true, new C6436k0(this.f79154b, hVar), interfaceC6988n2);
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.P(1575618259);
            interfaceC6988n2.J();
            hVarC = null;
        }
        Object objA = interfaceC6988n2.A();
        if (objA == InterfaceC6988n.a.f86081a) {
            objA = f.h(hVarC);
            interfaceC6988n2.t(objA);
        }
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
        if (hVarC != null) {
            interfaceC7000t0.setValue(hVarC);
        }
        e eVar = c.a.f14343e;
        O0.i.a aVar = O0.i.a.f14365a;
        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
        int iK = interfaceC6988n2.K();
        J0 j0Q = interfaceC6988n2.q();
        O0.i iVarC = O0.h.c(aVar, interfaceC6988n2);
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
        H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
        InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
        if (interfaceC6988n2.g() || !l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
            F9.f.d(iK, interfaceC6988n2, iK, bVar);
        }
        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
        p pVar = (p) interfaceC7000t0.getValue();
        if (pVar == null) {
            interfaceC6988n2.P(-1538103400);
        } else {
            interfaceC6988n2.P(-326710903);
            pVar.invoke(interfaceC6988n2, 0);
        }
        interfaceC6988n2.J();
        interfaceC6988n2.u();
        return Unit.f62964a;
    }
}
