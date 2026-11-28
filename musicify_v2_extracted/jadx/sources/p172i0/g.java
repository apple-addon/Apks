package p172i0;

import H0.h;
import Nj.K;
import O0.c;
import O0.i;
import S.C2076l;
import W.C2655n;
import com.apple.android.music.collection.mediaapi.fragment.N0;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p024b0.N;
import p132g0.C4986d;
import p132g0.k;
import p252m1.C5460n0;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p506z0.C0;
import p506z0.C6994q;
import p506z0.C7004v0;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p506z0.T;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final void a(final i iVar, T t9, final h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        h hVar2 = k.f58419a;
        C6994q c6994qI = interfaceC6988n.i(-714464401);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(t9) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(hVar2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(hVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if (c6994qI.s(i11 & 1, (i11 & 1171) != 1170)) {
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                C0 c10 = new C0(null, C7004v0.f86196a);
                c6994qI.t(c10);
                objA = c10;
            }
            final InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            final c cVarB = b(hVar2, c6994qI, (i11 >> 6) & 14);
            F.a(t9.b(cVarB), H0.i.c(274270255, true, new p() { // from class: i0.e
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        Object objA2 = interfaceC6988n2.A();
                        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                        InterfaceC7000t0 interfaceC7000t1 = interfaceC7000t0;
                        if (objA2 == c0912a) {
                            objA2 = new N(interfaceC7000t1, 1);
                            interfaceC6988n2.t(objA2);
                        }
                        i iVarA = C5460n0.a(iVar, (l) objA2);
                        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, true);
                        int iHashCode = Long.hashCode(interfaceC6988n2.m());
                        J0 j0Q = interfaceC6988n2.q();
                        i iVarC = O0.h.c(iVarA, interfaceC6988n2);
                        InterfaceC5563g.f66765I.getClass();
                        E.a aVar = InterfaceC5563g.a.f66767b;
                        if (interfaceC6988n2.k() == null) {
                            K.g();
                            throw null;
                        }
                        interfaceC6988n2.G();
                        if (interfaceC6988n2.g()) {
                            interfaceC6988n2.H(aVar);
                        } else {
                            interfaceC6988n2.r();
                        }
                        H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                        H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                        H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                        hVar.invoke(interfaceC6988n2, 0);
                        Object objA3 = interfaceC6988n2.A();
                        if (objA3 == c0912a) {
                            objA3 = new C4986d(interfaceC7000t1, 1);
                            interfaceC6988n2.t(objA3);
                        }
                        cVarB.b((a) objA3, interfaceC6988n2, 6);
                        interfaceC6988n2.u();
                    } else {
                        interfaceC6988n2.I();
                    }
                    return Unit.f62964a;
                }
            }, c6994qI), c6994qI, 56);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new N0(iVar, t9, hVar, i10);
        }
    }

    public static final c b(h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        boolean z10 = (((i10 & 14) ^ 6) > 4 && interfaceC6988n.O(hVar)) || (i10 & 6) == 4;
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (z10 || objA == obj) {
            objA = new c(hVar);
            interfaceC6988n.t(objA);
        }
        c cVar = (c) objA;
        boolean zO = interfaceC6988n.O(cVar);
        Object objA2 = interfaceC6988n.A();
        if (zO || objA2 == obj) {
            objA2 = new C2655n(cVar, 11);
            interfaceC6988n.t(objA2);
        }
        V.c(cVar, (l) objA2, interfaceC6988n);
        return cVar;
    }
}
