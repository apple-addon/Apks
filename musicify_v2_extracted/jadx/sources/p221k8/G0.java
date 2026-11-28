package p221k8;

import H0.h;
import I.B0;
import J3.C1366x;
import K.i1;
import K.p1;
import O0.c;
import O0.e;
import O0.i;
import O1.f;
import O1.q;
import R6.b;
import Rb.n;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import V0.L;
import V0.M;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.ui.modal.D0;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p036bc.g;
import p036bc.l;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p425ui.j;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G0 {
    public static final void a(h hVar, a aVar, final boolean z10, final a aVar2, final f fVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        a aVar3;
        final h hVar2 = hVar;
        C6994q c6994qI = interfaceC6988n.i(-1815640313);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(hVar2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.c(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(aVar2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(fVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            aVar3 = aVar;
        } else {
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            p1 p1VarB = i1.b(c6994qI);
            float f10 = A0.f61901a;
            final float fG = 1.0f - j.g(p1VarB.f9759a.p() / 120.0f, 0.0f, 1.0f);
            i.a aVar4 = i.a.f14365a;
            i iVarB = ExtensionsKt.b(aVar4, "concert_hub_genre_bottom_sheet", c6994qI);
            if (fVar != null) {
                iVarB = C2062f1.h(iVarB, 0.0f, fVar.f14397a, 1);
            }
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar5 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar5);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            int i12 = i11;
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            i iVarH = O0.h(C2062f1.e(aVar4, 1.0f), ((l) c6994qI.y(n.f17008c)).f35817b, 0.0f, 2);
            e eVar2 = c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar2, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = O0.h.c(iVarH, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar5);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            C2086q c2086q = C2086q.f18836a;
            i iVarA = c2086q.a(aVar4, c.a.f14343e);
            c6994qI.P(-195970151);
            boolean zD = c6994qI.d(fG);
            Object objA = c6994qI.A();
            if (zD || objA == c0912a) {
                objA = new p308oi.l() { // from class: k8.E0
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        M graphicsLayer = (M) obj;
                        kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                        graphicsLayer.r(fG);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            S5.b(q.s(c6994qI, R.string.genres), L.a(iVarA, (p308oi.l) objA), ((p036bc.a) c6994qI.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).f35709m.d(c6994qI), c6994qI, 0, 0, 130040);
            c6994qI = c6994qI;
            C5230u0.a(q.s(c6994qI, R.string.clear), false, aVar2, b.d(c2086q.a(aVar4, c.a.f14344f), z10 ? 1.0f : 0.0f), c6994qI, ((i12 >> 3) & 896) | 48, 0);
            c6994qI.Y(true);
            i iVarC3 = i1.c(aVar4, p1VarB, true, true);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            i iVarD1 = iVarC3.d1(new C2100x0(1.0f, false));
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar2, false);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            i iVarC4 = O0.h.c(iVarD1, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar5);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D2, cVar, c6994qI);
            H1.c(j0T3, eVar, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC4, dVar, c6994qI);
            hVar2 = hVar;
            B0.g(i12 & 14, hVar2, c6994qI, true);
            aVar3 = aVar;
            D0.a(q.s(c6994qI, R.string.show_concerts), aVar3, c6994qI, i12 & 112);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final a aVar6 = aVar3;
            s0A0.f85921d = new p() { // from class: k8.F0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar3 = hVar2;
                    a aVar7 = aVar2;
                    f fVar2 = fVar;
                    G0.a(hVar3, aVar6, z10, aVar7, fVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
