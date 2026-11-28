package com.apple.android.music.replayinapp;

import J3.C1366x;
import K.C1565w;
import Nj.K;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2100x0;
import S.InterfaceC2050b1;
import S.O0;
import S.T0;
import S.Y0;
import V0.a0;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.replayinapp.e;
import com.apple.android.music.utils.C4153i;
import kotlin.Unit;
import p252m1.C5460n0;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p446w0.B;
import p446w0.C;
import p446w0.L;
import p446w0.R1;
import p446w0.S5;
import p453w7.C6577n;
import p456wa.P;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f48513a;

        public a(MediaEntity mediaEntity) {
            this.f48513a = mediaEntity;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2050b1 Button = interfaceC2050b1;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(Button, "$this$Button");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.e.b bVar = O0.c.a.f14349k;
                O0.i.a aVar = O0.i.a.f14365a;
                C2047a1 c2047a1A = Y0.a(C2057e.f18731a, bVar, interfaceC6988n2, 48);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC = O0.h.c(aVar, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar2 = InterfaceC5563g.a.f66767b;
                String strP = null;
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
                H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                MediaEntity mediaEntity = this.f48513a;
                Attributes attributes = mediaEntity.getAttributes();
                Integer year = attributes != null ? attributes.getYear() : null;
                Attributes attributes2 = mediaEntity.getAttributes();
                if (kotlin.jvm.internal.l.c(attributes2 != null ? attributes2.getPeriod() : null, "all-time")) {
                    strP = mediaEntity.getTitle();
                } else if (year != null) {
                    strP = C4153i.p(year.intValue());
                }
                String str = strP;
                interfaceC6988n2.P(-1392837565);
                if (str != null) {
                    S5.b(str, null, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).l.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131066);
                    interfaceC6988n2 = interfaceC6988n2;
                }
                interfaceC6988n2.J();
                R1.c(p411u1.f.b(R.drawable.ic_actionsheet_chevron_down, interfaceC6988n2, 54), null, null, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z, interfaceC6988n2, 48, 4);
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(s.d yearSelectorUiState, final MediaEntity selectedYear, final p308oi.l onYearSelected, final p308oi.l lVar, InterfaceC6988n interfaceC6988n, final int i10) {
        s.d dVar;
        C6994q c6994q;
        kotlin.jvm.internal.l.g(yearSelectorUiState, "yearSelectorUiState");
        kotlin.jvm.internal.l.g(selectedYear, "selectedYear");
        kotlin.jvm.internal.l.g(onYearSelected, "onYearSelected");
        C6994q c6994qI = interfaceC6988n.i(-160662838);
        int i11 = i10 | (c6994qI.C(yearSelectorUiState) ? 4 : 2) | (c6994qI.C(selectedYear) ? 32 : 16) | (c6994qI.C(onYearSelected) ? 256 : 128) | (c6994qI.C(lVar) ? 2048 : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
            dVar = yearSelectorUiState;
        } else {
            c6994qI.P(-81918568);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            c6994qI.Y(false);
            O0.i.a aVar = O0.i.a.f14365a;
            c6994qI.P(-81915041);
            boolean z10 = (i11 & 7168) == 2048;
            Object objA2 = c6994qI.A();
            if (z10 || objA2 == c0912a) {
                objA2 = new M0.s(lVar, 13);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            O0.i iVarA = C5460n0.a(aVar, (p308oi.l) objA2);
            E1 e10 = Rb.n.f17008c;
            O0.i iVarJ = O0.j(iVarA, ((p036bc.l) c6994qI.y(e10)).f35817b, 0.0f, ((p036bc.l) c6994qI.y(e10)).f35817b, P.f81969d, 2);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.l, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarJ, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar2, c6994qI);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, true);
            String strS = O1.q.s(c6994qI, R.string.replay);
            X xD = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35699b.d(c6994qI);
            E1 e11 = Rb.n.f17009d;
            S5.b(strS, c2100x0, ((p036bc.a) c6994qI.y(e11)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, c6994qI, 0, 0, 131064);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(aVar, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar2, c6994qI);
            c6994qI.P(-1534209819);
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = new C6577n(interfaceC7000t0, 1);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            b(selectedYear, (p308oi.a) objA3, c6994qI, ((i11 >> 3) & 14) | 48);
            O0.i iVarB = C1565w.b(C2062f1.t(aVar, P.f81966a, 0.0f, 2), ((p036bc.a) c6994qI.y(e11)).f35659q, a0.f23213a);
            boolean zBooleanValue = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
            c6994qI.P(-1534198738);
            Object objA4 = c6994qI.A();
            if (objA4 == c0912a) {
                objA4 = new p024b0.K(interfaceC7000t0, 2);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            dVar = yearSelectorUiState;
            p446w0.r.a(zBooleanValue, (p308oi.a) objA4, iVarB, 0L, null, null, null, 0L, 0.0f, 0.0f, H0.i.c(947892251, true, new d(dVar, onYearSelected, interfaceC7000t0), c6994qI), c6994qI, 48, 2040);
            c6994q = c6994qI;
            c6994q.Y(true);
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            final s.d dVar3 = dVar;
            s0A0.f85921d = new p308oi.p(selectedYear, onYearSelected, lVar, i10) { // from class: wa.N

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ MediaEntity f81956b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ l f81957c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ l f81958d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    l lVar2 = this.f81957c;
                    l lVar3 = this.f81958d;
                    e.a(this.f81955a, this.f81956b, lVar2, lVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(MediaEntity mediaEntity, p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        int i12 = 3;
        C6994q c6994qI = interfaceC6988n.i(1185834926);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(mediaEntity) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i iVarF = C2062f1.f(O0.i.a.f14365a, P.f81968c);
            T0 t9 = C.f78010a;
            B bA = C.a(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x, 0L, 0L, 0L, c6994qI, 14);
            p003a0.g gVar = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35684i;
            float f10 = P.f81967b;
            L.a(aVar, iVarF, false, gVar, bA, null, null, O0.b(f10, 0.0f, f10, 0.0f, 10), null, H0.i.c(-1180206658, true, new a(mediaEntity), c6994qI), c6994qI, ((i11 >> 3) & 14) | 817889328, 356);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p242la.r(i10, i12, mediaEntity, aVar);
        }
    }
}
