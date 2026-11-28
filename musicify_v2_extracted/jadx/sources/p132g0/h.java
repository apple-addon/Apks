package p132g0;

import Ck.k0;
import K.N;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import S.C2076l;
import U5.C2431e;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p172i0.j;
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
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static final void a(i iVar, H0.h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(2064964257);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(hVar) ? 32 : 16;
        }
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            b(iVar, hVar, c6994qI, ((i11 << 3) & 896) | (i11 & 14) | 48);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new N(iVar, hVar, i10, 1);
        }
    }

    public static final void b(final i iVar, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(771959668);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(null) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(hVar) ? 256 : 128;
        }
        if (c6994qI.s(i11 & 1, (i11 & BR.forceLyricsButtonEnabled) != 146)) {
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                C0 c10 = new C0(null, C7004v0.f86196a);
                c6994qI.t(c10);
                objA = c10;
            }
            final InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new C4986d(interfaceC7000t0, 0);
                c6994qI.t(objA2);
            }
            F.a(j.f59407b.b(c((a) objA2, c6994qI, 0)), H0.i.c(-291176396, true, new p() { // from class: g0.e
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        Object objA3 = interfaceC6988n2.A();
                        if (objA3 == InterfaceC6988n.a.f86081a) {
                            objA3 = new C2431e(interfaceC7000t0, 8);
                            interfaceC6988n2.t(objA3);
                        }
                        i iVarA = C5460n0.a(iVar, (l) objA3);
                        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, true);
                        int iHashCode = Long.hashCode(interfaceC6988n2.m());
                        J0 j0Q = interfaceC6988n2.q();
                        i iVarC = h.c(iVarA, interfaceC6988n2);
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
            s0A0.f85921d = new p() { // from class: g0.f
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    H0.h hVar2 = hVar;
                    h.b(iVar, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final C4984b c(a aVar, InterfaceC6988n interfaceC6988n, int i10) {
        View view = (View) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29976f);
        boolean zO = interfaceC6988n.O(view);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (zO || objA == obj) {
            objA = new C4984b(view, null, aVar);
            interfaceC6988n.t(objA);
        }
        C4984b c4984b = (C4984b) objA;
        boolean zC = interfaceC6988n.C(c4984b);
        Object objA2 = interfaceC6988n.A();
        if (zC || objA2 == obj) {
            objA2 = new k0(c4984b, 6);
            interfaceC6988n.t(objA2);
        }
        V.c(c4984b, (l) objA2, interfaceC6988n);
        return c4984b;
    }
}
