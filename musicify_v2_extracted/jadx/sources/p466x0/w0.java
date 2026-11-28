package p466x0;

import H.C1151a;
import H0.h;
import Nj.K;
import O0.c;
import O0.i;
import O1.n;
import S.C2076l;
import S.T0;
import S0.l;
import U0.f;
import kotlin.Unit;
import p252m1.D;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p347qi.a;
import p446w0.C6432j3;
import p446w0.J5;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w0 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<f> f82723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J5.b f82724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T0 f82725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f82726d;

    public w0(InterfaceC7000t0 interfaceC7000t0, J5.b bVar, T0 t9, h hVar) {
        this.f82723a = interfaceC7000t0;
        this.f82724b = bVar;
        this.f82725c = t9;
        this.f82726d = hVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            i iVarB = D.b(i.a.f14365a, "Container");
            final v0 v0Var = new v0(this.f82723a, InterfaceC7000t0.class, "value", "getValue()Ljava/lang/Object;", 0);
            final c.b bVarF = G0.f(this.f82724b);
            float f10 = C6432j3.f79286a;
            final T0 t9 = this.f82725c;
            i iVarC = l.c(iVarB, new p308oi.l() { // from class: w0.b3
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    X0.c cVar = (X0.c) obj;
                    long j10 = ((f) v0Var.get()).f21757a;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
                    if (fIntBitsToFloat > 0.0f) {
                        float fA1 = cVar.A1(C6432j3.f79286a);
                        n layoutDirection = cVar.getLayoutDirection();
                        T0 t10 = t9;
                        float fA2 = cVar.A1(t10.c(layoutDirection));
                        float fA = bVarF.a(a.b(fIntBitsToFloat), a.b((Float.intBitsToFloat((int) (cVar.c() >> 32)) - fA2) - cVar.A1(t10.b(cVar.getLayoutDirection()))), cVar.getLayoutDirection()) + fA2;
                        float f11 = 2;
                        float f12 = fIntBitsToFloat / f11;
                        float f13 = fA + f12;
                        float f14 = (f13 - f12) - fA1;
                        float f15 = f14 < 0.0f ? 0.0f : f14;
                        float f16 = f13 + f12 + fA1;
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cVar.c() >> 32));
                        float f17 = f16 > fIntBitsToFloat2 ? fIntBitsToFloat2 : f16;
                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j10 & 4294967295L));
                        float f18 = (-fIntBitsToFloat3) / f11;
                        float f19 = fIntBitsToFloat3 / f11;
                        X0.a.b bVarE1 = cVar.E1();
                        long jD = bVarE1.d();
                        bVarE1.a().save();
                        try {
                            bVarE1.f25374a.g(f15, f18, f17, f19, 0);
                            cVar.Z1();
                        } finally {
                            C1151a.i(bVarE1, jD);
                        }
                    } else {
                        cVar.Z1();
                    }
                    return Unit.f62964a;
                }
            });
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, true);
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
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (interfaceC6988n2.g() || !kotlin.jvm.internal.l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                F9.f.d(iK, interfaceC6988n2, iK, bVar);
            }
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            this.f82726d.invoke(interfaceC6988n2, 0);
            interfaceC6988n2.u();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
