package Sb;

import Ba.C0978v;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.util.Log;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g6 {
    public static final void a(O0.i iVar, C2332z5 c2332z5, String str, String str2, p308oi.a aVar, InterfaceC6988n interfaceC6988n, int i10) {
        X5 x10;
        C6994q c6994qI = interfaceC6988n.i(1368591164);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(c2332z5) ? 256 : 128) | (c6994qI.O(str) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(str2) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(aVar) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i11) == 74898 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            p036bc.s sVar = c2332z5.f20611a;
            p506z0.E1 e10 = Rb.n.f17010e;
            X5 x11 = new X5(str, sVar.f35858a, ((p036bc.g) c6994qI.y(e10)).f35715s.d(c6994qI), Log.LOG_LEVEL_OFF);
            c6994qI.P(-69966354);
            if (str2 == null) {
                x10 = null;
            } else {
                x10 = new X5(str2, c2332z5.f20612b.f35858a, ((p036bc.g) c6994qI.y(e10)).w.d(c6994qI), Log.LOG_LEVEL_OFF);
            }
            c6994qI.Y(false);
            p036bc.s sVar2 = c2332z5.f20614d;
            O0.i iVarH = S.O0.h(p493y7.E.e(C2062f1.h(C2062f1.e(iVar, 1.0f), p493y7.G.f84907a, 0.0f, 2), c2332z5, aVar, c6994qI, ((i11 >> 3) & 112) | ((i11 >> 9) & 896)), ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b, 0.0f, 2);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarH, c6994qI);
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
            O0.i iVarA = C2086q.f18836a.a(C2062f1.e(O0.i.a.f14365a, 1.0f), O0.c.a.f14342d);
            boolean zN = ExtensionsKt.n(c6994qI);
            float f10 = p493y7.G.f84911e;
            if (zN) {
                f10 += p493y7.G.f84912f;
            }
            W5.b(S.O0.h(iVarA, 0.0f, f10, 1), null, false, sVar2.f35858a, x11, x10, true, c6994qI, 1573248, 2);
            c6994qI.Y(true);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C0978v(iVar, c2332z5, str, str2, aVar, i10);
        }
    }
}
