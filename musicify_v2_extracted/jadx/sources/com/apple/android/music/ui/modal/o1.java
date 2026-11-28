package com.apple.android.music.ui.modal;

import K.C1565w;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p446w0.C6432j3;
import p446w0.C6510u5;
import p446w0.S5;
import p446w0.Y2;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class o1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f50990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f50991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f50992c;

    public o1(String str, String str2, InterfaceC7000t0 interfaceC7000t0) {
        this.f50990a = str;
        this.f50991b = str2;
        this.f50992c = interfaceC7000t0;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        int i10;
        O0.i.a aVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar2 = O0.i.a.f14365a;
            O0.i iVarE = C2062f1.e(aVar2, 1.0f);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarE, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar3);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            interfaceC6988n2.P(1434991024);
            String str = this.f50990a;
            if (str == null) {
                i10 = R.dimen.smaller_margin_8;
                aVar = aVar2;
            } else {
                i10 = R.dimen.smaller_margin_8;
                S5.b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 0, 0, 262142);
                interfaceC6988n2 = interfaceC6988n2;
                aVar = aVar2;
                E1.M.c(C2062f1.f(aVar, E1.M.f(interfaceC6988n2, i10)), interfaceC6988n2);
            }
            interfaceC6988n2.J();
            interfaceC6988n2.P(1434998650);
            String str2 = this.f50991b;
            H0.h hVarC = str2 != null ? H0.i.c(-719407423, true, new n1(str2), interfaceC6988n2) : null;
            interfaceC6988n2.J();
            O0.i iVarJ = S.O0.j(C2062f1.e(aVar, 1.0f), 0.0f, E1.M.f(interfaceC6988n2, R.dimen.default_padding), 0.0f, E1.M.f(interfaceC6988n2, i10), 5);
            long j10 = E0.x.m(interfaceC6988n2).f35660r;
            E1 e10 = Rb.n.f17011f;
            O0.i iVarB = C1565w.b(iVarJ, j10, ((p036bc.f) interfaceC6988n2.y(e10)).f35685j);
            p507z1.X xD = E0.x.n(interfaceC6988n2).f35716t.d(interfaceC6988n2);
            InterfaceC7000t0<String> interfaceC7000t0 = this.f50992c;
            String value = interfaceC7000t0.getValue();
            p024b0.T0 t9 = new p024b0.T0(0, 1, 0, BR.elapsedTimeFormatted);
            Y2 y10 = Y2.f78795a;
            long j11 = E0.x.m(interfaceC6988n2).f35667z;
            long j12 = E0.x.m(interfaceC6988n2).f35667z;
            long j13 = E0.x.m(interfaceC6988n2).f35649f;
            long j14 = E0.x.m(interfaceC6988n2).f35660r;
            long j15 = C2558y.f23310h;
            InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
            C6510u5 c6510u5C = Y2.c(j11, j12, j13, j14, j15, j15, E0.x.m(interfaceC6988n2).f35614A, E0.x.m(interfaceC6988n2).f35614A, interfaceC6988n3, 1744824268);
            p003a0.g gVar = ((p036bc.f) interfaceC6988n3.y(e10)).f35685j;
            interfaceC6988n3.P(1435024318);
            boolean zO = interfaceC6988n3.O(interfaceC7000t0);
            Object objA = interfaceC6988n3.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new M0.s(interfaceC7000t0, 9);
                interfaceC6988n3.t(objA);
            }
            interfaceC6988n3.J();
            C6432j3.b(value, (p308oi.l) objA, iVarB, false, xD, hVarC, null, t9, null, 0, 0, gVar, c6510u5C, interfaceC6988n3, 0, 0, 2064216);
            interfaceC6988n3.u();
        }
        return Unit.f62964a;
    }
}
