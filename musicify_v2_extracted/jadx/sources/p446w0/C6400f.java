package p446w0;

import F9.f;
import H0.h;
import Nj.K;
import O0.c;
import O0.i;
import Qd.b;
import S.C2057e;
import S.C2058e0;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import S.O0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p486y0.C6895o;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: renamed from: w0.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6400f implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f79114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f79115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f79116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f79117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f79118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f79119f;

    public C6400f(p pVar, h hVar, long j10, long j11, long j12, long j13, h hVar2) {
        this.f79114a = pVar;
        this.f79115b = hVar;
        this.f79116c = j11;
        this.f79117d = j12;
        this.f79118e = j13;
        this.f79119f = hVar2;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            i iVarE = O0.e(i.a.f14365a, C6442l.f79338e);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, interfaceC6988n2, 0);
            int iK = interfaceC6988n2.K();
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = O0.h.c(iVarE, interfaceC6988n2);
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
            interfaceC6988n2.P(346092326);
            interfaceC6988n2.J();
            p<InterfaceC6988n, Integer, Unit> pVar = this.f79114a;
            if (pVar == null) {
                interfaceC6988n2.P(346396529);
            } else {
                interfaceC6988n2.P(346396530);
                b.d(this.f79116c, o6.a(C6895o.f84672f, interfaceC6988n2), H0.i.c(71284337, true, new C6386d(pVar), interfaceC6988n2), interfaceC6988n2, BR.showDescription);
            }
            interfaceC6988n2.J();
            h hVar = this.f79115b;
            if (hVar == null) {
                interfaceC6988n2.P(347174009);
            } else {
                interfaceC6988n2.P(347174010);
                b.d(this.f79117d, o6.a(C6895o.f84674h, interfaceC6988n2), H0.i.c(705583346, true, new C6393e(hVar), interfaceC6988n2), interfaceC6988n2, BR.showDescription);
            }
            interfaceC6988n2.J();
            C2058e0 c2058e0 = new C2058e0(c.a.f14352o);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iK2 = interfaceC6988n2.K();
            J0 j0Q2 = interfaceC6988n2.q();
            i iVarC2 = O0.h.c(c2058e0, interfaceC6988n2);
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
            H1.c(interfaceC5434a0D, cVar, interfaceC6988n2);
            H1.c(j0Q2, eVar, interfaceC6988n2);
            if (interfaceC6988n2.g() || !l.c(interfaceC6988n2.A(), Integer.valueOf(iK2))) {
                f.d(iK2, interfaceC6988n2, iK2, bVar);
            }
            H1.c(iVarC2, dVar, interfaceC6988n2);
            b.d(this.f79118e, o6.a(C6895o.f84668b, interfaceC6988n2), this.f79119f, interfaceC6988n2, 0);
            interfaceC6988n2.u();
            interfaceC6988n2.u();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
