package Sb;

import S.C2076l;
import U.InterfaceC2404d;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2258p0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final InterfaceC2404d interfaceC2404d, final S0 dragDropState, final int i10, O0.i iVar, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        O0.i iVarB;
        final O0.i iVar2;
        kotlin.jvm.internal.l.g(interfaceC2404d, "<this>");
        kotlin.jvm.internal.l.g(dragDropState, "dragDropState");
        C6994q c6994qI = interfaceC6988n.i(1417707581);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.O(interfaceC2404d) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.C(dragDropState) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.e(i10) ? 256 : 128;
        }
        int i13 = i12 | 3072;
        if ((i11 & 24576) == 0) {
            i13 |= c6994qI.C(hVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i13 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            Integer numA = dragDropState.a();
            boolean z10 = numA != null && i10 == numA.intValue();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z10) {
                c6994qI.P(-361636079);
                O0.i iVarJ = com.apple.android.music.library3.X0.j(aVar);
                c6994qI.P(1096715509);
                boolean zC = c6994qI.C(dragDropState);
                Object objA = c6994qI.A();
                if (zC || objA == c0912a) {
                    objA = new C2216j0(dragDropState, 0);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                iVarB = V0.L.a(iVarJ, (p308oi.l) objA);
                c6994qI.Y(false);
            } else {
                Integer num = (Integer) dragDropState.f19783j.getValue();
                if (num != null && i10 == num.intValue()) {
                    c6994qI.P(-361397813);
                    O0.i iVarJ2 = com.apple.android.music.library3.X0.j(aVar);
                    c6994qI.P(1096723195);
                    boolean zC2 = c6994qI.C(dragDropState);
                    Object objA2 = c6994qI.A();
                    if (zC2 || objA2 == c0912a) {
                        objA2 = new C2223k0(dragDropState, 0);
                        c6994qI.t(objA2);
                    }
                    c6994qI.Y(false);
                    iVarB = V0.L.a(iVarJ2, (p308oi.l) objA2);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(-361212650);
                    c6994qI.Y(false);
                    iVarB = InterfaceC2404d.b(interfaceC2404d, aVar);
                }
            }
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            hVar.invoke(Boolean.valueOf(z10), c6994qI, Integer.valueOf((i13 >> 9) & 112));
            c6994qI.Y(true);
            iVar2 = aVar;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.l0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    H0.h hVar2 = hVar;
                    C2258p0.a(interfaceC2404d, dragDropState, i10, iVar2, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
