package p383sc;

import E1.M;
import F9.k;
import Gj.A;
import Nj.K;
import O0.c;
import O0.e;
import O0.h;
import O1.q;
import S.C2047a1;
import S.C2053c1;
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
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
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
public final class i implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f75612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f75613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f75614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f75615d;

    public i(String str, q qVar, String str2, String str3) {
        this.f75612a = str;
        this.f75613b = qVar;
        this.f75614c = str2;
        this.f75615d = str3;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        q qVar;
        E.a aVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar2 = O0.i.a.f14365a;
            O0.i iVarE = C2062f1.e(aVar2, 1.0f);
            float f10 = b.f67311G;
            O0.i iVarJ = O0.j(iVarE, f10, f10, 0.0f, f10, 4);
            e.b bVar = c.a.f14349k;
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, bVar, interfaceC6988n2, 48);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = h.c(iVarJ, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar3);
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
            C2053c1 c2053c1 = C2053c1.f18727a;
            float f11 = b.f67334c - (f10 * 2);
            y.a(this.f75612a, y.i(f11, p003a0.h.a(b.f67312H + b.f67306B), interfaceC6988n2), R.drawable.placeholder_music_default_artwork, interfaceC6988n2, 48);
            O0.i iVarF = C2062f1.f(c2053c1.a(aVar2, 1.0f, true), f11);
            C2057e.l lVar = C2057e.f18733c;
            e.a aVar4 = c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar, aVar4, interfaceC6988n2, 0);
            int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q2 = interfaceC6988n2.q();
            O0.i iVarC2 = h.c(iVarF, interfaceC6988n2);
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar3);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2103zA, cVar, interfaceC6988n2);
            H1.c(j0Q2, eVar, interfaceC6988n2);
            k.e(iHashCode2, interfaceC6988n2, bVar2, interfaceC6988n2, c0784a);
            H1.c(iVarC2, dVar, interfaceC6988n2);
            if (1.0f <= 0.0d) {
                a.a("invalid weight; must be greater than zero");
            }
            O0.i iVarE2 = C2062f1.e(new C2100x0(1.0f, true), 1.0f);
            float f12 = b.f67313I;
            O0.i iVarJ2 = O0.j(iVarE2, f12, 0.0f, f12 + b.f67348r, 0.0f, 10);
            C2057e.c cVar2 = C2057e.f18735e;
            C2103z c2103zA2 = C2099x.a(cVar2, aVar4, interfaceC6988n2, 6);
            int iHashCode3 = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q3 = interfaceC6988n2.q();
            O0.i iVarC3 = h.c(iVarJ2, interfaceC6988n2);
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar3);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2103zA2, cVar, interfaceC6988n2);
            H1.c(j0Q3, eVar, interfaceC6988n2);
            k.e(iHashCode3, interfaceC6988n2, bVar2, interfaceC6988n2, c0784a);
            H1.c(iVarC3, dVar, interfaceC6988n2);
            q qVar2 = this.f75613b;
            S5.b(this.f75614c, null, qVar2.f75642a, q.j(11.5d), null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, interfaceC6988n2, 24576, 24960, 241642);
            InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
            interfaceC6988n3.P(1945746925);
            String str = this.f75615d;
            if (str == null || A.Q(str)) {
                qVar = qVar2;
            } else {
                qVar = qVar2;
                S5.b(str, null, qVar2.f75643b, q.j(11.5d), null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, null, interfaceC6988n3, 24576, 24960, 241642);
                interfaceC6988n3 = interfaceC6988n3;
            }
            interfaceC6988n3.J();
            interfaceC6988n3.u();
            O0.i iVarE3 = C2062f1.e(aVar2, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iHashCode4 = Long.hashCode(interfaceC6988n3.m());
            J0 j0Q4 = interfaceC6988n3.q();
            O0.i iVarC4 = h.c(iVarE3, interfaceC6988n3);
            if (interfaceC6988n3.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n3.G();
            if (interfaceC6988n3.g()) {
                aVar = aVar3;
                interfaceC6988n3.H(aVar);
            } else {
                aVar = aVar3;
                interfaceC6988n3.r();
            }
            H1.c(interfaceC5434a0D, cVar, interfaceC6988n3);
            H1.c(j0Q4, eVar, interfaceC6988n3);
            k.e(iHashCode4, interfaceC6988n3, bVar2, interfaceC6988n3, c0784a);
            H1.c(iVarC4, dVar, interfaceC6988n3);
            q qVar3 = qVar;
            y.e(R.drawable.widget_shield_player, qVar3.f75646e, C2086q.f18836a.b(), interfaceC6988n3, 6);
            O0.i iVarJ3 = O0.j(C2062f1.e(aVar2, 1.0f), 0.0f, b.f67316L, 0.0f, 0.0f, 13);
            C2047a1 c2047a1A2 = Y0.a(cVar2, bVar, interfaceC6988n3, 54);
            int iHashCode5 = Long.hashCode(interfaceC6988n3.m());
            J0 j0Q5 = interfaceC6988n3.q();
            O0.i iVarC5 = h.c(iVarJ3, interfaceC6988n3);
            if (interfaceC6988n3.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n3.G();
            if (interfaceC6988n3.g()) {
                interfaceC6988n3.H(aVar);
            } else {
                interfaceC6988n3.r();
            }
            H1.c(c2047a1A2, cVar, interfaceC6988n3);
            H1.c(j0Q5, eVar, interfaceC6988n3);
            k.e(iHashCode5, interfaceC6988n3, bVar2, interfaceC6988n3, c0784a);
            H1.c(iVarC5, dVar, interfaceC6988n3);
            M.c(c2053c1.a(aVar2, 1.0f, true), interfaceC6988n3);
            float f13 = b.f67314J;
            y.f(R.drawable.ic_nowplaying_mp_rewind_widget, BR.showMoreOptionsButton, qVar3.f75643b, C2062f1.n(aVar2, f13), interfaceC6988n3);
            M.c(c2053c1.a(aVar2, 1.0f, true), interfaceC6988n3);
            y.f(R.drawable.ic_nowplaying_mp_play_widget, BR.showMoreOptionsButton, qVar3.f75643b, C2062f1.n(aVar2, b.f67315K), interfaceC6988n3);
            M.c(c2053c1.a(aVar2, 1.0f, true), interfaceC6988n3);
            y.f(R.drawable.ic_nowplaying_mp_fforward_widget, BR.showMoreOptionsButton, qVar3.f75643b, C2062f1.n(aVar2, f13), interfaceC6988n3);
            M.c(c2053c1.a(aVar2, 1.0f, true), interfaceC6988n3);
            interfaceC6988n3.u();
            interfaceC6988n3.u();
            interfaceC6988n3.u();
            interfaceC6988n3.u();
        }
        return Unit.f62964a;
    }
}
