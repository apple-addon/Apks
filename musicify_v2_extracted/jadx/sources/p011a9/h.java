package p011a9;

import E1.M;
import Gj.f;
import H0.h;
import J3.C1366x;
import K.C1565w;
import O0.c;
import O0.i;
import O2.j;
import Rb.n;
import S.C2047a1;
import S.C2053c1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.T0;
import S.Y0;
import Sb.C2298v;
import Sb.E1;
import T.a;
import U.C2403c;
import V0.a0;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p446w0.C1;
import p506z0.C6994q;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final String title, i.a aVar, final boolean z10, final i iVar, final i iVar2, final H0.h hVar, final H0.h hVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        boolean z11;
        final i.a aVar2;
        C6994q c6994q;
        l.g(title, "title");
        C6994q c6994qI = interfaceC6988n.i(-2076200513);
        int i11 = i10 | (c6994qI.O(title) ? 4 : 2) | 48 | (c6994qI.c(z10) ? 256 : 128) | (c6994qI.O(iVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(iVar2) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 599187) == 599186 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
            aVar2 = aVar;
        } else {
            i.a aVar3 = i.a.f14365a;
            i iVarD = C2062f1.d(aVar3, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarD, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            C5525w c5525wM = f.m(c6994qI);
            i iVarK = f.k(C2062f1.d(aVar3, 1.0f), c5525wM, 0.0f, 6);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = O0.h.c(iVarK, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            if (1.0f <= 0.0d) {
                a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, true);
            C2298v.f20504a.getClass();
            T0 t0J = j.j(C2298v.g(false, c6994qI, 54, 0), O0.a(((p036bc.l) c6994qI.y(n.f17008c)).f35817b, 2), c6994qI);
            c6994qI.P(-1805032006);
            boolean z12 = (i11 & 14) == 4;
            Object objA = c6994qI.A();
            if (z12 || objA == InterfaceC6988n.a.f86081a) {
                z11 = false;
                objA = new c(title, null == true ? 1 : 0, hVar2);
                c6994qI.t(objA);
            } else {
                z11 = false;
            }
            c6994qI.Y(z11);
            aVar2 = aVar3;
            C2403c.a(c2100x0, null, t0J, null, null, null, false, null, (p308oi.l) objA, c6994qI, 0, 506);
            c6994q = c6994qI;
            c6994q.P(-1805026297);
            if (hVar != null) {
                hVar.invoke(c6994q, 6);
                Unit unit = Unit.f62964a;
            }
            c6994q.Y(false);
            c6994q.P(-1805025433);
            if (iVar != null || iVar2 != null) {
                c(iVar, iVar2, c6994q, (i11 >> 9) & 126);
            }
            c6994q.Y(false);
            c6994q.Y(true);
            c6994q.P(807261311);
            if (z10) {
                E1.a(null, c6994q, 0, 1);
            }
            c6994q.Y(false);
            F.a(n.f17007b.b(c5525wM), a.f28862a, c6994q, 56);
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(title, aVar2, z10, iVar, iVar2, hVar, hVar2, i10) { // from class: a9.d

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f28869a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i.a f28870b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f28871c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ i f28872d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ i f28873e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ h f28874f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ h f28875g;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1769473);
                    h hVar3 = this.f28875g;
                    h.a(this.f28869a, this.f28870b, this.f28871c, this.f28872d, this.f28873e, this.f28874f, hVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final i iVar, int i10, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        final int i13;
        C2053c1 c2053c1 = C2053c1.f18727a;
        C6994q c6994qI = interfaceC6988n.i(-1411955792);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.O(c2053c1) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.e(i10) ? 256 : 128;
        }
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            i13 = i10;
        } else {
            i iVarA = c2053c1.a(i.a.f14365a, 1.0f, true);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarA, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-557500164);
            if (iVar == null) {
                i13 = i10;
            } else {
                i13 = i10;
                o.a(iVar.f28884a, iVar.f28885b, i13, iVar.f28886c, c6994qI, i12 & 896, 0);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: a9.f
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    h.b(iVar, i13, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final i iVar, final i iVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-946644595);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(iVar2) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i.a aVar = i.a.f14365a;
            i iVarE = C2062f1.e(aVar, 1.0f);
            p506z0.E1 e10 = n.f17009d;
            i iVarB = C1565w.b(iVarE, ((p036bc.a) c6994qI.y(e10)).f35658p, a0.f23213a);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            C1.a(null, M.f(c6994qI, R.dimen.line_divider_stroke), ((p036bc.a) c6994qI.y(e10)).f35620G, c6994qI, 0, 1);
            i iVarE2 = C2062f1.e(aVar, 1.0f);
            C2298v.f20504a.getClass();
            i iVarH = O0.h(O0.e(iVarE2, C2298v.d(0.0f, c6994qI, 48, 1)), ((p036bc.l) c6994qI.y(n.f17008c)).f35817b, 0.0f, 2);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14348j, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = O0.h.c(iVarH, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            b(iVar2, 5, c6994qI, (i11 & 112) | 6);
            b(iVar, 6, c6994qI, ((i11 << 3) & 112) | 6);
            c6994qI.Y(true);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: a9.e
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM = o.m(i10 | 1);
                    h.c(iVar, iVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
