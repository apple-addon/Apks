package p453w7;

import J3.C1366x;
import O0.c;
import O0.e;
import O0.h;
import O0.i;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.Y0;
import Sb.O0;
import V0.C2558y;
import Y5.r;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.jvm.internal.l;
import p178i6.g;
import p198j6.f;
import p252m1.InterfaceC5453k;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z {
    public static final void a(long j10, String str, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1883716850);
        if ((((c6994qI.O(str) ? 4 : 2) | i10 | 48) & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            j10 = C2558y.f23308f;
            int i11 = i0.f80492a;
            C2558y.i(j10);
            g.a aVar = new g.a((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b));
            aVar.f59616c = str;
            aVar.f59632t = f.FIT;
            r.b(aVar.a(), null, null, InterfaceC5453k.a.f64980b, null, c6994qI, 1572912, 4028);
        }
        long j11 = j10;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new O0(str, i10, 1, j11);
        }
    }

    public static final void b(int i10, i modifier, List legacyArtwork, InterfaceC6988n interfaceC6988n) {
        int i11;
        l.g(modifier, "modifier");
        l.g(legacyArtwork, "legacyArtwork");
        C6994q c6994qI = interfaceC6988n.i(473023190);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c6994qI.O(modifier) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(legacyArtwork) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else if (legacyArtwork.size() >= 4) {
            i iVarN = C2062f1.n(modifier, BR.horizontalMargin);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarN, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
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
            i.a aVar2 = i.a.f14365a;
            C2057e.k kVar = C2057e.f18731a;
            e.b bVar2 = c.a.f14348j;
            C2047a1 c2047a1A = Y0.a(kVar, bVar2, c6994qI, 0);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(aVar2, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            a(0L, (String) legacyArtwork.get(0), c6994qI, 0);
            a(0L, (String) legacyArtwork.get(1), c6994qI, 0);
            c6994qI.Y(true);
            C2047a1 c2047a1A2 = Y0.a(kVar, bVar2, c6994qI, 0);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            i iVarC3 = h.c(aVar2, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A2, cVar, c6994qI);
            H1.c(j0T3, eVar, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC3, dVar, c6994qI);
            a(0L, (String) legacyArtwork.get(2), c6994qI, 0);
            a(0L, (String) legacyArtwork.get(3), c6994qI, 0);
            c6994qI.Y(true);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new com.apple.mediaservices.amsuikit.modalbottomsheet.l(i10, 1, modifier, legacyArtwork);
        }
    }
}
