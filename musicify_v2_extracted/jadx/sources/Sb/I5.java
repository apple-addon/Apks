package Sb;

import J3.C1366x;
import S.C2062f1;
import S.C2076l;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I5 {
    public static final void a(final O0.i iVar, final float f10, final long j10, final long j11, final float f11, float f12, final A5 a10, final H0.h hVar, H0.h hVar2, H0.h hVar3, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        float f13;
        H0.h hVar4;
        H0.h hVar5;
        final float f14;
        final H0.h hVar6;
        final H0.h hVar7;
        C6994q c6994q;
        H0.h hVar8 = hVar2;
        H0.h hVar9 = hVar3;
        C6994q c6994qI = interfaceC6988n.i(-467430242);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.d(f10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.f(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.f(j11) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.d(f11) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        int i12 = i11 | 196608;
        if ((1572864 & i10) == 0) {
            i12 |= c6994qI.O(a10) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i12 |= c6994qI.C(hVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i12 |= c6994qI.C(hVar8) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            i12 |= c6994qI.C(hVar9) ? 536870912 : 268435456;
        }
        if ((306783379 & i12) == 306783378 && c6994qI.j()) {
            c6994qI.I();
            f14 = f12;
            c6994q = c6994qI;
            hVar7 = hVar8;
            hVar6 = hVar9;
        } else {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                f13 = p493y7.G.f84915i;
            } else {
                c6994qI.I();
                f13 = f12;
            }
            c6994qI.Z();
            float f15 = ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b;
            O0.i iVarH = C2062f1.h(C2062f1.e(iVar, 1.0f), f10, 0.0f, 2);
            c6994qI.P(778323550);
            boolean z10 = (i12 & 896) == 256;
            Object objA = c6994qI.A();
            boolean z11 = z10;
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z11 || objA == c0912a) {
                objA = new p308oi.l() { // from class: Sb.C5
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        X0.e drawBehind = (X0.e) obj;
                        kotlin.jvm.internal.l.g(drawBehind, "$this$drawBehind");
                        X0.e.u1(drawBehind, j10, 0L, 0L, 0.0f, 0, 126);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarA = S0.l.a(iVarH, (p308oi.l) objA);
            c6994qI.P(778355401);
            boolean zD = c6994qI.d(f15) | ((3670016 & i12) == 1048576) | ((458752 & i12) == 131072);
            Object objA2 = c6994qI.A();
            if (zD || objA2 == c0912a) {
                objA2 = new H5(f15, a10, f13);
                c6994qI.t(objA2);
            }
            InterfaceC5434a0 interfaceC5434a0 = (InterfaceC5434a0) objA2;
            c6994qI.Y(false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarA, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            p506z0.H1.c(interfaceC5434a0, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            p506z0.H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            p506z0.H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            p506z0.H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            p506z0.H1.c(iVarC, dVar, c6994qI);
            O0.i.a aVar2 = O0.i.a.f14365a;
            int i13 = i12;
            O0.i iVarH2 = S.O0.h(p252m1.D.b(aVar2, L5.Leading), 0.0f, f11, 1);
            O0.e eVar2 = O0.c.a.f14339a;
            float f16 = f13;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar2, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarH2, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D, cVar, c6994qI);
            p506z0.H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            p506z0.H1.c(iVarC2, dVar, c6994qI);
            c6994qI.P(1307467143);
            if (hVar != null) {
                hVar.invoke(c6994qI, Integer.valueOf((i13 >> 21) & 14));
                Unit unit = Unit.f62964a;
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            O0.i iVarH3 = S.O0.h(p252m1.D.b(aVar2, L5.Main), 0.0f, f11, 1);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar2, false);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T3 = c6994qI.T();
            O0.i iVarC3 = O0.h.c(iVarH3, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D2, cVar, c6994qI);
            p506z0.H1.c(j0T3, eVar, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
            p506z0.H1.c(iVarC3, dVar, c6994qI);
            c6994qI.P(1307471783);
            if (hVar2 == null) {
                hVar4 = hVar2;
            } else {
                H0.h hVar10 = hVar2;
                hVar10.invoke(c6994qI, Integer.valueOf((i13 >> 24) & 14));
                Unit unit2 = Unit.f62964a;
                hVar4 = hVar10;
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            O0.i iVarH4 = S.O0.h(p252m1.D.b(aVar2, L5.Trailing), 0.0f, f11, 1);
            InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(eVar2, false);
            int iHashCode4 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T4 = c6994qI.T();
            O0.i iVarC4 = O0.h.c(iVarH4, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D3, cVar, c6994qI);
            p506z0.H1.c(j0T4, eVar, c6994qI);
            C1366x.f(iHashCode4, c6994qI, bVar, c6994qI, c0784a);
            p506z0.H1.c(iVarC4, dVar, c6994qI);
            c6994qI.P(1307476679);
            if (hVar3 == null) {
                hVar5 = hVar3;
            } else {
                H0.h hVar11 = hVar3;
                hVar11.invoke(c6994qI, Integer.valueOf((i13 >> 27) & 14));
                Unit unit3 = Unit.f62964a;
                hVar5 = hVar11;
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            p446w0.C1.a(p252m1.D.b(aVar2, L5.Divider), f16, j11, c6994qI, ((i13 >> 12) & 112) | 6 | ((i13 >> 3) & 896), 0);
            C6994q c6994q2 = c6994qI;
            c6994q2.Y(true);
            f14 = f16;
            c6994q = c6994q2;
            hVar7 = hVar4;
            hVar6 = hVar5;
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.D5
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H0.h hVar12 = hVar7;
                    H0.h hVar13 = hVar6;
                    I5.a(iVar, f10, j10, j11, f11, f14, a10, hVar, hVar12, hVar13, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
