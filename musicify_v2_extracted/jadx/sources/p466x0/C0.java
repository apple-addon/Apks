package p466x0;

import F9.f;
import Nj.K;
import O.g1;
import O0.c;
import O0.h;
import O0.i;
import S.C2076l;
import V0.L;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.C0.d f82476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f82477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ X f82478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f82479d;

    public C0(I.C0.d dVar, long j10, X x10, p pVar) {
        this.f82476a = dVar;
        this.f82477b = j10;
        this.f82478c = x10;
        this.f82479d = pVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            i.a aVar = i.a.f14365a;
            I.C0.d dVar = this.f82476a;
            boolean zO = interfaceC6988n2.O(dVar);
            Object objA = interfaceC6988n2.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new g1(dVar, 9);
                interfaceC6988n2.t(objA);
            }
            i iVarA = L.a(aVar, (l) objA);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iK = interfaceC6988n2.K();
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = h.c(iVarA, interfaceC6988n2);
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
            if (interfaceC6988n2.g() || !kotlin.jvm.internal.l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                f.d(iK, interfaceC6988n2, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            G0.b(this.f82477b, this.f82478c, this.f82479d, interfaceC6988n2, 0);
            interfaceC6988n2.u();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
