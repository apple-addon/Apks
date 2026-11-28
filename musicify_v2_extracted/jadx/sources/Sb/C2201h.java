package Sb;

import S.C2062f1;
import S.C2076l;
import S.C2086q;
import V0.C2537c;
import android.graphics.Canvas;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2201h implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f20181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f20182b;

    public C2201h(long j10, H0.h hVar) {
        this.f20181a = j10;
        this.f20182b = hVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarF = Kf.f.f(C2062f1.d(aVar, 1.0f), p003a0.h.f28635a);
            interfaceC6988n2.P(-559221072);
            final long j10 = this.f20181a;
            boolean zF = interfaceC6988n2.f(j10);
            Object objA = interfaceC6988n2.A();
            if (zF || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.l() { // from class: Sb.g
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        X0.c drawWithContent = (X0.c) obj;
                        kotlin.jvm.internal.l.g(drawWithContent, "$this$drawWithContent");
                        Canvas canvasB = C2537c.b(drawWithContent.E1().a());
                        int iSaveLayer = canvasB.saveLayer(null, null);
                        drawWithContent.Z1();
                        X0.e.k1(drawWithContent, j10, 0.0f, 0L, null, null, 4, 62);
                        canvasB.restoreToCount(iSaveLayer);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            O0.i iVarC = S0.l.c(iVarF, (p308oi.l) objA);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC2 = O0.h.c(iVarC, interfaceC6988n2);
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
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            p506z0.H1.c(interfaceC5434a0D, cVar, interfaceC6988n2);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            p506z0.H1.c(j0Q, eVar, interfaceC6988n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            p506z0.H1.a(interfaceC6988n2, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            p506z0.H1.b(interfaceC6988n2, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            p506z0.H1.c(iVarC2, dVar, interfaceC6988n2);
            C2086q c2086q = C2086q.f18836a;
            O0.e eVar2 = O0.c.a.f14343e;
            O0.i iVarA = c2086q.a(aVar, eVar2);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar2, false);
            int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q2 = interfaceC6988n2.q();
            O0.i iVarC3 = O0.h.c(iVarA, interfaceC6988n2);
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
            p506z0.H1.c(interfaceC5434a0D2, cVar, interfaceC6988n2);
            p506z0.H1.c(j0Q2, eVar, interfaceC6988n2);
            F9.k.e(iHashCode2, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
            p506z0.H1.c(iVarC3, dVar, interfaceC6988n2);
            this.f20182b.invoke(interfaceC6988n2, 0);
            interfaceC6988n2.u();
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
