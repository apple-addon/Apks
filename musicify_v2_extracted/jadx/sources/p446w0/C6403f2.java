package p446w0;

import F9.f;
import H0.h;
import K.i1;
import K.p1;
import Nj.K;
import O0.c;
import O0.i;
import S.B;
import S.C2057e;
import S.C2087q0;
import S.C2099x;
import S.C2103z;
import S.EnumC2088r0;
import S.O0;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: renamed from: w0.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6403f2 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f79130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p1 f79131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f79132c;

    public C6403f2(i iVar, p1 p1Var, h hVar) {
        this.f79130a = iVar;
        this.f79131b = p1Var;
        this.f79132c = hVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            i iVarC = i1.c(C2087q0.b(O0.h(this.f79130a, 0.0f, C6431j2.f79283d, 1), EnumC2088r0.Max), this.f79131b, true, true);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, interfaceC6988n2, 0);
            int iK = interfaceC6988n2.K();
            J0 j0Q = interfaceC6988n2.q();
            i iVarC2 = O0.h.c(iVarC, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (interfaceC6988n2.g() || !l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                f.d(iK, interfaceC6988n2, iK, bVar);
            }
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            this.f79132c.invoke(B.f18549a, interfaceC6988n2, 6);
            interfaceC6988n2.u();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
