package p446w0;

import F9.f;
import H.C1182p0;
import H.S;
import H0.h;
import I.E;
import Nj.K;
import O0.c;
import O0.e;
import O0.i;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.O0;
import S.T0;
import S.Y0;
import com.google.firebase.messaging.Constants;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p252m1.D;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p486y0.A;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: renamed from: w0.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6422i0 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f79220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T0 f79221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f79222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f79223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f79224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f79225f;

    public C6422i0(float f10, T0 t9, h hVar, long j10, h hVar2, long j11) {
        this.f79220a = f10;
        this.f79221b = t9;
        this.f79222c = hVar;
        this.f79223d = j10;
        this.f79224e = hVar2;
        this.f79225f = j11;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            E eB = U2.b(A.SlowEffects, interfaceC6988n2);
            E eB2 = U2.b(A.FastEffects, interfaceC6988n2);
            E eB3 = U2.b(A.FastSpatial, interfaceC6988n2);
            E eB4 = U2.b(A.DefaultEffects, interfaceC6988n2);
            i.a aVar = i.a.f14365a;
            i iVarE = O0.e(C2062f1.b(aVar, 0.0f, this.f79220a, 1), this.f79221b);
            Object objA = interfaceC6988n2.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new C6457n0();
                interfaceC6988n2.t(objA);
            }
            C6457n0 c6457n0 = (C6457n0) objA;
            int iK = interfaceC6988n2.K();
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = O0.h.c(iVarE, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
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
            H1.c(c6457n0, cVar, interfaceC6988n2);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0Q, eVar, interfaceC6988n2);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (interfaceC6988n2.g() || !l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                f.d(iK, interfaceC6988n2, iK, bVar);
            }
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, interfaceC6988n2);
            i iVarB = D.b(aVar, "leadingIcon");
            h hVar = this.f79222c;
            boolean z10 = hVar != null;
            e.a aVar3 = c.a.f14350m;
            S.d(z10, iVarB, C1182p0.b(eB3, aVar3, 12).b(C1182p0.e(eB, 2)), C1182p0.i(eB4, aVar3, 12).b(C1182p0.f(eB2, 2)), null, H0.i.c(687705959, true, new C6408g0(this.f79223d, hVar), interfaceC6988n2), interfaceC6988n2, 196656, 16);
            i iVarH = O0.h(D.b(aVar, Constants.ScionAnalytics.PARAM_LABEL), C6443l0.f79342a, 0.0f, 2);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14349k, interfaceC6988n2, 54);
            int iK2 = interfaceC6988n2.K();
            J0 j0Q2 = interfaceC6988n2.q();
            i iVarC2 = O0.h.c(iVarH, interfaceC6988n2);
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
            this.f79224e.invoke(interfaceC6988n2, 0);
            interfaceC6988n2.u();
            i iVarB2 = D.b(aVar, "trailingIcon");
            e.a aVar4 = c.a.f14352o;
            S.d(false, iVarB2, C1182p0.b(eB3, aVar4, 12).b(C1182p0.e(eB, 2)), C1182p0.i(eB4, aVar4, 12).b(C1182p0.f(eB2, 2)), null, H0.i.c(1905252304, true, new C6415h0(), interfaceC6988n2), interfaceC6988n2, 196656, 16);
            interfaceC6988n2.u();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
