package p456wa;

import O0.c;
import O0.h;
import O0.i;
import Rb.n;
import S.C2051c;
import S.C2062f1;
import S.C2076l;
import S.O0;
import Sb.C2189f1;
import Sb.E1;
import X2.u;
import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.jvm.internal.l;
import p036bc.a;
import p036bc.g;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class y0 {
    public static final void a(int i10, i.a aVar, String message, InterfaceC6988n interfaceC6988n) {
        i.a aVar2;
        l.g(message, "message");
        C6994q c6994qI = interfaceC6988n.i(1384391181);
        int i11 = i10 | 6 | (c6994qI.O(message) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
        } else {
            i.a aVar3 = i.a.f14365a;
            int i12 = (int) (((double) ((Configuration) c6994qI.y(AndroidCompositionLocals_androidKt.f29971a)).screenHeightDp) * 0.265d);
            i iVarE = C2062f1.e(aVar3, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14343e, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarE, c6994qI);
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
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            S5.b(message, C2062f1.e(O0.j(aVar3, 0.0f, i12, 0.0f, 0.0f, 13), 0.8f), ((a) c6994qI.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).f35706i.d(c6994qI), c6994qI, (i11 >> 3) & 14, 0, 130040);
            c6994qI = c6994qI;
            c6994qI.Y(true);
            aVar2 = aVar3;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new u(i10, 2, aVar2, message);
        }
    }

    public static final void b(i.a aVar, List list, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(809810319);
        int i11 = i10 | 6 | (c6994qI.C(list) ? 32 : 16);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i.a aVar2 = i.a.f14365a;
            C2189f1.b(O0.j(aVar2, 0.0f, (int) (((double) ((Configuration) c6994qI.y(AndroidCompositionLocals_androidKt.f29971a)).screenHeightDp) * 0.265d), 0.0f, 0.0f, 13), list, null, c6994qI, i11 & 1008);
            aVar = aVar2;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new O9.l(i10, 2, aVar, list);
        }
    }

    public static final void c(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1914040634);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            E1.b(O0.j(i.a.f14365a, 0.0f, (int) (((double) ((Configuration) c6994qI.y(AndroidCompositionLocals_androidKt.f29971a)).screenHeightDp) * 0.265d), 0.0f, 0.0f, 13), c6994qI, 0, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2051c(i10, 3);
        }
    }
}
