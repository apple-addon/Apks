package W;

import S.C2047a1;
import S.C2053c1;
import S.C2057e;
import S.C2062f1;
import S.O0;
import S.R0;
import S.Y0;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p331q0.C5767k;
import p331q0.W0;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f24634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24635c;

    public /* synthetic */ w0(H0.h hVar, Object obj, int i10) {
        this.f24633a = i10;
        this.f24634b = hVar;
        this.f24635c = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f24633a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    this.f24634b.invoke((v0) this.f24635c, interfaceC6988n, 0);
                } else {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            case 1:
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    O0.i iVarE = O0.e(C2062f1.a(O0.i.a.f14365a, C5767k.f69212a, C5767k.f69213b), (R0) this.f24635c);
                    C2047a1 c2047a1A = Y0.a(C2057e.f18735e, O0.c.a.f14349k, interfaceC6988n, 54);
                    int iK = interfaceC6988n.K();
                    p506z0.J0 j0Q = interfaceC6988n.q();
                    O0.i iVarC = O0.h.c(iVarE, interfaceC6988n);
                    InterfaceC5563g.f66765I.getClass();
                    o1.E.a aVar = InterfaceC5563g.a.f66767b;
                    if (interfaceC6988n.k() == null) {
                        Nj.K.g();
                        throw null;
                    }
                    interfaceC6988n.G();
                    if (interfaceC6988n.g()) {
                        interfaceC6988n.H(aVar);
                    } else {
                        interfaceC6988n.r();
                    }
                    H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n);
                    H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
                    InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                    if (interfaceC6988n.g() || !kotlin.jvm.internal.l.c(interfaceC6988n.A(), Integer.valueOf(iK))) {
                        F9.f.d(iK, interfaceC6988n, iK, bVar);
                    }
                    H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
                    this.f24634b.invoke(C2053c1.f18727a, interfaceC6988n, 6);
                    interfaceC6988n.u();
                } else {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            default:
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    H0.h hVar = (H0.h) this.f24635c;
                    H0.h hVar2 = this.f24634b;
                    if (hVar2 == null) {
                        interfaceC6988n.P(1845819398);
                        W0.d(hVar, interfaceC6988n, 0);
                        interfaceC6988n.J();
                    } else {
                        interfaceC6988n.P(1845823628);
                        W0.a(hVar, hVar2, interfaceC6988n, 0);
                        interfaceC6988n.J();
                    }
                } else {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
        }
    }

    public /* synthetic */ w0(R0 r10, H0.h hVar) {
        this.f24633a = 1;
        this.f24635c = r10;
        this.f24634b = hVar;
    }
}
