package p378s7;

import Gj.f;
import H0.h;
import J3.C1366x;
import K.C1565w;
import O0.c;
import O0.e;
import O0.i;
import Rb.C1873b;
import S.C2062f1;
import S.C2076l;
import Sb.C2298v;
import V0.a0;
import com.apple.android.music.library3.X0;
import com.apple.android.music.library3.librarypin.o;
import com.google.android.exoplayer2.C;
import java.util.List;
import kotlin.Unit;
import p020ai.n;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p506z0.C6994q;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: s7.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6286e {
    public static final void a(final i iVar, final EnumC6282a enumC6282a, final List list, final a aVar, h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        float f10;
        final h hVar2;
        C6994q c6994qI = interfaceC6988n.i(757644079);
        if (((i10 | (c6994qI.O(enumC6282a) ? 32 : 16) | (c6994qI.C(list) ? 256 : 128) | (c6994qI.C(aVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | 221184) & 599187) == 599186 && c6994qI.j()) {
            c6994qI.I();
            hVar2 = hVar;
        } else {
            c6994qI.P(-2182565);
            if (enumC6282a == EnumC6282a.Stacked) {
                C2298v.f20504a.getClass();
                f10 = C2298v.g(true, c6994qI, 54, 0).f18671c;
            } else {
                if (enumC6282a != EnumC6282a.Overlay) {
                    throw new n();
                }
                f10 = 0;
            }
            c6994qI.Y(false);
            C5525w c5525wM = f.m(c6994qI);
            i iVarD = C2062f1.d(iVar, 1.0f);
            e eVar = c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(iVarD, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar2, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            i.a aVar3 = i.a.f14365a;
            i iVarJ = X0.j(C2062f1.e(aVar3, 1.0f));
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar, false);
            float f11 = f10;
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = O0.h.c(iVarJ, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D2, cVar, c6994qI);
            H1.c(j0T2, eVar2, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            F.a(Rb.n.f17007b.b(c5525wM), H0.i.c(1670722147, true, new C6285d(list, aVar), c6994qI), c6994qI, 56);
            c6994qI.Y(true);
            C1873b c1873b = (C1873b) c6994qI.y(Rb.n.l);
            i iVarK = f.k(C2062f1.d(aVar3, 1.0f), c5525wM, 0.0f, 6);
            if (c1873b != null) {
                iVarK = C1565w.b(iVarK, c1873b.f16992b, a0.f23213a);
            }
            InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(eVar, false);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            i iVarC3 = O0.h.c(iVarK, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D3, cVar, c6994qI);
            H1.c(j0T3, eVar2, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC3, dVar, c6994qI);
            hVar2 = hVar;
            hVar2.invoke(new O1.f(f11), c6994qI, 48);
            c6994qI.Y(true);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(enumC6282a, list, aVar, hVar2, i10) { // from class: s7.c

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ EnumC6282a f75355b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ List f75356c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ a f75357d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ h f75358e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1572871);
                    h hVar3 = this.f75358e;
                    C6286e.a(this.f75354a, this.f75355b, this.f75356c, this.f75357d, hVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
