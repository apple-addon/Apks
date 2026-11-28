package S1;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.BR;
import java.util.UUID;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: S1.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2115j {
    public static final void a(p308oi.a aVar, H h3, H0.h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(826668973);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(aVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(h3) ? 32 : 16;
        }
        int i12 = i11;
        if (c6994qI.s(i12 & 1, (i12 & BR.forceLyricsButtonEnabled) != 146)) {
            View view = (View) c6994qI.y(AndroidCompositionLocals_androidKt.f29976f);
            O1.c cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
            O1.n nVar = (O1.n) c6994qI.y(C5675o0.f67971n);
            C6994q.b bVarL = c6994qI.L();
            InterfaceC7000t0 interfaceC7000t0J = C4.f.j(hVar, c6994qI);
            Object[] objArr = new Object[0];
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C2112g.f19048a;
                c6994qI.t(objA);
            }
            UUID uuid = (UUID) L0.d.d(objArr, (p308oi.a) objA, c6994qI, 48);
            boolean zO = c6994qI.O(view) | c6994qI.O(cVar);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                J j10 = new J(aVar, h3, view, nVar, cVar, uuid);
                H0.h hVar2 = new H0.h(346960332, new C2111f(interfaceC7000t0J), true);
                G g10 = j10.f18992g;
                g10.setParentCompositionContext(bVarL);
                g10.l.setValue(hVar2);
                g10.f18976L = true;
                g10.c();
                c6994qI.t(j10);
                objA2 = j10;
            }
            J j11 = (J) objA2;
            boolean zC = c6994qI.C(j11);
            Object objA3 = c6994qI.A();
            if (zC || objA3 == c0912a) {
                objA3 = new C2107b(j11);
                c6994qI.t(objA3);
            }
            p506z0.V.c(j11, (p308oi.l) objA3, c6994qI);
            boolean zC2 = c6994qI.C(j11) | ((i12 & 14) == 4) | ((i12 & 112) == 32) | c6994qI.e(nVar.ordinal());
            Object objA4 = c6994qI.A();
            if (zC2 || objA4 == c0912a) {
                objA4 = new C2108c(j11, aVar, h3, nVar);
                c6994qI.t(objA4);
            }
            c6994qI.D((p308oi.a) objA4);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2109d(aVar, h3, hVar, i10);
        }
    }

    public static final void b(O0.i iVar, p308oi.p pVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(1090521195);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(pVar) ? 32 : 16;
        }
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = C2113h.f19049a;
                c6994qI.t(objA);
            }
            InterfaceC5434a0 interfaceC5434a0 = (InterfaceC5434a0) objA;
            int i12 = ((i11 << 3) & 112) | ((i11 >> 3) & 14) | BR.showDescription;
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            int i13 = ((i12 << 6) & 896) | 6;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            pVar.invoke(c6994qI, Integer.valueOf((i13 >> 6) & 14));
            c6994qI.Y(true);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2114i(iVar, pVar, i10);
        }
    }
}
