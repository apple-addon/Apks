package p383sc;

import E1.M;
import F9.k;
import Gj.A;
import K.C1565w;
import Kf.f;
import Nj.K;
import O0.c;
import O0.e;
import O0.h;
import O0.i;
import O1.q;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.Y0;
import T.a;
import V0.C2558y;
import V0.a0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p302oc.b;
import p308oi.p;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f75633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f75634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f75635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f75636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f75637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f75638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List<k> f75639g;

    public m(String str, int i10, String str2, q qVar, String str3, String str4, List<k> list) {
        this.f75633a = str;
        this.f75634b = i10;
        this.f75635c = str2;
        this.f75636d = qVar;
        this.f75637e = str3;
        this.f75638f = str4;
        this.f75639g = list;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        E.a aVar;
        E.a aVar2;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            i.a aVar3 = i.a.f14365a;
            i iVarE = C2062f1.e(aVar3, 1.0f);
            float f10 = b.f67341j;
            i iVarF = O0.f(iVarE, f10);
            e.b bVar = c.a.l;
            C2057e.k kVar = C2057e.f18731a;
            C2047a1 c2047a1A = Y0.a(kVar, bVar, interfaceC6988n2, 48);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = h.c(iVarF, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar4);
            } else {
                interfaceC6988n2.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A, cVar, interfaceC6988n2);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0Q, eVar, interfaceC6988n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
            H1.a(interfaceC6988n2, numValueOf, bVar2);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(interfaceC6988n2, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, interfaceC6988n2);
            float f11 = b.f67323S;
            y.a(this.f75633a, y.i(f11, p003a0.h.a(b.a(f11) + b.f67306B), interfaceC6988n2), this.f75634b, interfaceC6988n2, 0);
            i iVarJ = O0.j(aVar3, f10, 0.0f, 0.0f, 0.0f, 14);
            if (1.0f <= 0.0d) {
                a.a("invalid weight; must be greater than zero");
            }
            i iVarD1 = iVarJ.d1(new C2100x0(1.0f, true));
            C2057e.b bVar3 = C2057e.f18734d;
            e.a aVar5 = c.a.f14350m;
            C2103z c2103zA = C2099x.a(bVar3, aVar5, interfaceC6988n2, 6);
            int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q2 = interfaceC6988n2.q();
            i iVarC2 = h.c(iVarD1, interfaceC6988n2);
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar4);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2103zA, cVar, interfaceC6988n2);
            H1.c(j0Q2, eVar, interfaceC6988n2);
            k.e(iHashCode2, interfaceC6988n2, bVar2, interfaceC6988n2, c0784a);
            H1.c(iVarC2, dVar, interfaceC6988n2);
            String str = this.f75635c;
            if (str == null) {
                str = "";
            }
            q qVar = this.f75636d;
            long j10 = qVar.f75642a;
            long jK = q.k(17);
            D1.p pVar = D1.p.f2518e;
            String str2 = this.f75637e;
            S5.b(str, null, j10, jK, null, pVar, null, 0L, null, null, 0L, 2, false, (str2 == null || A.Q(str2)) ? 2 : 1, 0, null, null, interfaceC6988n2, 1597440, BR.showDescription, 241578);
            InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
            interfaceC6988n3.P(825901229);
            if (str2 != null && !A.Q(str2)) {
                S5.b(str2, null, qVar.f75643b, q.k(17), null, D1.p.f2517d, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, interfaceC6988n3, 1597440, 24960, 241578);
                interfaceC6988n3 = interfaceC6988n3;
            }
            interfaceC6988n3.J();
            M.c(C2062f1.f(aVar3, 8), interfaceC6988n3);
            i iVarJ2 = O0.j(C1565w.b(f.f(aVar3, p003a0.h.a(b.f67321Q)), C2558y.b(qVar.f75643b, 0.2f), a0.f23213a), b.f67319O, 0.0f, b.f67320P, 0.0f, 10);
            C2047a1 c2047a1A2 = Y0.a(kVar, c.a.f14349k, interfaceC6988n3, 48);
            int iHashCode3 = Long.hashCode(interfaceC6988n3.m());
            J0 j0Q3 = interfaceC6988n3.q();
            i iVarC3 = h.c(iVarJ2, interfaceC6988n3);
            if (interfaceC6988n3.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n3.G();
            if (interfaceC6988n3.g()) {
                aVar = aVar4;
                interfaceC6988n3.H(aVar);
            } else {
                aVar = aVar4;
                interfaceC6988n3.r();
            }
            H1.c(c2047a1A2, cVar, interfaceC6988n3);
            H1.c(j0Q3, eVar, interfaceC6988n3);
            k.e(iHashCode3, interfaceC6988n3, bVar2, interfaceC6988n3, c0784a);
            H1.c(iVarC3, dVar, interfaceC6988n3);
            InterfaceC6988n interfaceC6988n4 = interfaceC6988n3;
            y.f(R.drawable.appwidget_pill_play, BR.showMoreOptionsButton, qVar.f75643b, C2062f1.n(aVar3, b.f67317M), interfaceC6988n4);
            E.a aVar6 = aVar;
            S5.b("Play", null, qVar.f75643b, q.k(13), null, pVar, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n4, 1597446, 0, 262058);
            interfaceC6988n4.u();
            interfaceC6988n4.u();
            interfaceC6988n4.u();
            i iVarE2 = C2062f1.e(aVar3, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iHashCode4 = Long.hashCode(interfaceC6988n4.m());
            J0 j0Q4 = interfaceC6988n4.q();
            i iVarC4 = h.c(iVarE2, interfaceC6988n4);
            if (interfaceC6988n4.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n4.G();
            if (interfaceC6988n4.g()) {
                aVar2 = aVar6;
                interfaceC6988n4.H(aVar2);
            } else {
                aVar2 = aVar6;
                interfaceC6988n4.r();
            }
            H1.c(interfaceC5434a0D, cVar, interfaceC6988n4);
            H1.c(j0Q4, eVar, interfaceC6988n4);
            k.e(iHashCode4, interfaceC6988n4, bVar2, interfaceC6988n4, c0784a);
            H1.c(iVarC4, dVar, interfaceC6988n4);
            y.e(R.drawable.appwidget_shield, qVar.f75646e, C2086q.f18836a.b(), interfaceC6988n4, 6);
            i iVarJ3 = O0.j(C2062f1.e(aVar3, 1.0f), 0.0f, 0.0f, 0.0f, f10 - b.f67343m, 7);
            C2103z c2103zA2 = C2099x.a(C2057e.f18733c, aVar5, interfaceC6988n4, 0);
            int iHashCode5 = Long.hashCode(interfaceC6988n4.m());
            J0 j0Q5 = interfaceC6988n4.q();
            i iVarC5 = h.c(iVarJ3, interfaceC6988n4);
            if (interfaceC6988n4.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n4.G();
            if (interfaceC6988n4.g()) {
                interfaceC6988n4.H(aVar2);
            } else {
                interfaceC6988n4.r();
            }
            H1.c(c2103zA2, cVar, interfaceC6988n4);
            H1.c(j0Q5, eVar, interfaceC6988n4);
            k.e(iHashCode5, interfaceC6988n4, bVar2, interfaceC6988n4, c0784a);
            H1.c(iVarC5, dVar, interfaceC6988n4);
            S5.b(this.f75638f, O0.i(aVar3, f10, b.f67329Y, f10, b.f67330Z), qVar.f75643b, q.k(11), null, pVar, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n4, 1597440, 0, 262056);
            interfaceC6988n4.P(825995379);
            Iterator<T> it = this.f75639g.iterator();
            while (it.hasNext()) {
                y.d((k) it.next(), 0.0f, false, false, interfaceC6988n4, 0, 14);
            }
            interfaceC6988n4.J();
            interfaceC6988n4.u();
            interfaceC6988n4.u();
        }
        return Unit.f62964a;
    }
}
