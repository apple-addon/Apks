package Sb;

import S.C2062f1;
import S.C2076l;
import S.C2086q;
import V0.C2558y;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p268mh.C5511h;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p506z0.C7004v0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0 implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U4 f19373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S.T0 f19374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f19375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f19376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Integer f19377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f19378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f19379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ O1.h f19380h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p003a0.g f19381j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2558y f19382k;

    public C0(U4 u9, S.T0 t9, boolean z10, p308oi.a aVar, Integer num, String str, String str2, O1.h hVar, p003a0.g gVar, C2558y c2558y) {
        this.f19373a = u9;
        this.f19374b = t9;
        this.f19375c = z10;
        this.f19376d = aVar;
        this.f19377e = num;
        this.f19378f = str;
        this.f19379g = str2;
        this.f19380h = hVar;
        this.f19381j = gVar;
        this.f19382k = c2558y;
    }

    @Override // p308oi.q
    public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        O0.e.b bVar;
        S.A Card = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(Card, "$this$Card");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(aVar, interfaceC6988n2);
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
            p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            p506z0.H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            p506z0.H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            C2086q c2086q = C2086q.f18836a;
            interfaceC6988n2.P(-893741937);
            U4 u9 = this.f19373a;
            if (u9 != null) {
                long j10 = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35632S;
                O0.i iVarB = c2086q.b();
                long j11 = C2558y.f23310h;
                long j12 = u9.f19859b;
                C2558y c2558y = new C2558y(j12);
                if (C2558y.c(j12, j11)) {
                    c2558y = null;
                }
                bVar = null;
                E1.M.c(C5511h.b(iVarB, u9.f19858a, new p268mh.x(j11, p042bi.n.P(new p268mh.z[]{c2558y != null ? new p268mh.z(c2558y.f23313a) : null, new p268mh.z(j10)}), V4.f19901i, 0.0f, new p268mh.z(F3.m.A(j10, j12))), null, 4), interfaceC6988n2);
            } else {
                bVar = null;
            }
            interfaceC6988n2.J();
            O0.i iVarE = S.O0.e(C2062f1.e(C2062f1.v(aVar, bVar, 3), 1.0f), this.f19374b);
            interfaceC6988n2.P(-1003410150);
            interfaceC6988n2.P(212064437);
            interfaceC6988n2.J();
            O1.c cVar = (O1.c) interfaceC6988n2.y(C5675o0.f67966h);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new U1.F(cVar);
                interfaceC6988n2.t(objA);
            }
            U1.F f10 = (U1.F) objA;
            Object objA2 = interfaceC6988n2.A();
            if (objA2 == c0912a) {
                objA2 = new U1.n();
                interfaceC6988n2.t(objA2);
            }
            U1.n nVar = (U1.n) objA2;
            Object objA3 = interfaceC6988n2.A();
            if (objA3 == c0912a) {
                objA3 = C4.f.h(Boolean.FALSE);
                interfaceC6988n2.t(objA3);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA3;
            Object objA4 = interfaceC6988n2.A();
            if (objA4 == c0912a) {
                objA4 = new U1.q(nVar);
                interfaceC6988n2.t(objA4);
            }
            U1.q qVar = (U1.q) objA4;
            Object objA5 = interfaceC6988n2.A();
            if (objA5 == c0912a) {
                p506z0.C0 c10 = new p506z0.C0(Unit.f62964a, C7004v0.f86196a);
                interfaceC6988n2.t(c10);
                objA5 = c10;
            }
            InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objA5;
            boolean zC = interfaceC6988n2.C(f10) | interfaceC6988n2.e(BR.isSwipingActionSupported);
            Object objA6 = interfaceC6988n2.A();
            if (zC || objA6 == c0912a) {
                objA6 = new C2320y0(interfaceC7000t1, f10, qVar, interfaceC7000t0);
                interfaceC6988n2.t(objA6);
            }
            InterfaceC5434a0 interfaceC5434a0 = (InterfaceC5434a0) objA6;
            Object objA7 = interfaceC6988n2.A();
            if (objA7 == c0912a) {
                objA7 = new C2327z0(interfaceC7000t0, qVar);
                interfaceC6988n2.t(objA7);
            }
            p308oi.a aVar3 = (p308oi.a) objA7;
            boolean zC2 = interfaceC6988n2.C(f10);
            Object objA8 = interfaceC6988n2.A();
            if (zC2 || objA8 == c0912a) {
                objA8 = new A0(f10);
                interfaceC6988n2.t(objA8);
            }
            p252m1.L.a(p447w1.v.b(iVarE, false, (p308oi.l) objA8), H0.i.c(1200550679, true, new B0(interfaceC7000t1, nVar, aVar3, this.f19375c, this.f19376d, this.f19377e, this.f19378f, this.f19379g, this.f19380h, this.f19381j, this.f19382k), interfaceC6988n2), interfaceC5434a0, interfaceC6988n2, 48);
            interfaceC6988n2.J();
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
