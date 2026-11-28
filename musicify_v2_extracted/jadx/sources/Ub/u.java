package Ub;

import K.U;
import S.C2076l;
import V0.L;
import V0.f0;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class u {
    public static final void a(final O0.i iVar, final long j10, final f0 f0Var, final p308oi.a aVar, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        O0.i.a aVar2;
        O0.i iVarC;
        C6994q c6994qI = interfaceC6988n.i(1374578953);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.f(j10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(f0Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(aVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(hVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        int i12 = i11;
        if ((i12 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i iVarF = Kf.f.f(iVar, f0Var);
            O0.i.a aVar3 = O0.i.a.f14365a;
            if (aVar != null) {
                aVar2 = aVar3;
                iVarC = U.c(aVar2, false, null, null, aVar, 15);
            } else {
                aVar2 = aVar3;
                iVarC = aVar2;
            }
            O0.i iVarC2 = L.c(iVarF.d1(iVarC), 0.0f, 0.0f, 0.0f, 0.0f, null, false, 458751);
            c6994qI.P(-1570925994);
            boolean z10 = (i12 & 112) == 32;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.l() { // from class: Ub.s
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
            O0.i iVarA = S0.l.a(iVarC2, (p308oi.l) objA);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC3 = O0.h.c(iVarA, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994qI);
            hVar.invoke(L.c(aVar2, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 393215), c6994qI, Integer.valueOf((i12 >> 9) & 112));
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Ub.t
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    f0 f0Var2 = f0Var;
                    H0.h hVar2 = hVar;
                    u.a(iVar, j10, f0Var2, aVar, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
