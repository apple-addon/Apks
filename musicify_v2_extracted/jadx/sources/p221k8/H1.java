package p221k8;

import E1.M;
import K.i1;
import N8.q;
import O0.c;
import O0.h;
import O0.i;
import Rb.n;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.O0;
import S.T0;
import com.apple.android.music.R;
import com.apple.android.music.common.fragment.e;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.jvm.internal.l;
import p025b1.d;
import p036bc.g;
import p132g0.r;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p411u1.f;
import p446w0.B;
import p446w0.C;
import p446w0.L;
import p446w0.R1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H1 {
    public static final void a(int i10, i iVar, a onSetLocationClicked, InterfaceC6988n interfaceC6988n) {
        int i11;
        C6994q c6994q;
        int i12 = 1;
        l.g(onSetLocationClicked, "onSetLocationClicked");
        C6994q c6994qI = interfaceC6988n.i(-1790366585);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(onSetLocationClicked) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            q qVar = (q) c6994qI.y(n.f17014i);
            i iVarC = i1.c(O0.h(ExtensionsKt.b(C2062f1.d(iVar, 1.0f), "concert_hub_no_location", c6994qI), I1.f61998c, 0.0f, 2), i1.b(c6994qI), true, true);
            C2103z c2103zA = C2099x.a(C2057e.f18735e, c.a.f14351n, c6994qI, 54);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC2 = h.c(iVarC, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            i.a aVar2 = i.a.f14365a;
            i iVarN = C2062f1.n(aVar2, M.f(c6994qI, R.dimen.concert_ticket_icon_size));
            d dVarB = f.b(R.drawable.ic_concerts_music_note_ticket, c6994qI, 54);
            E1 e10 = n.f17009d;
            R1.c(dVarB, null, iVarN, ((p036bc.a) c6994qI.y(e10)).f35614A, c6994qI, 48, 0);
            i iVarJ = O0.j(aVar2, 0.0f, I1.f61996a, 0.0f, 0.0f, 13);
            String strS = O1.q.s(c6994qI, R.string.discover_concerts);
            long j10 = ((p036bc.a) c6994qI.y(e10)).f35667z;
            E1 e11 = n.f17010e;
            int i13 = i11;
            S5.b(strS, iVarJ, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(e11)).f35706i.d(c6994qI), c6994qI, 48, 0, 131064);
            S5.b(O1.q.s(c6994qI, R.string.set_location_description), O0.j(aVar2, 0.0f, 0.0f, 0.0f, I1.f61997b, 7), ((p036bc.a) c6994qI.y(e10)).f35614A, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((g) c6994qI.y(e11)).f35716t.d(c6994qI), c6994qI, 48, 0, 130040);
            i iVarB = ExtensionsKt.b(aVar2, "concert_hub_set_location_button", c6994qI);
            T0 t9 = C.f78010a;
            B bA = C.a(((p036bc.a) c6994qI.y(e10)).f35665x, 0L, 0L, 0L, c6994qI, 14);
            c6994qI.P(1180720153);
            boolean zC = ((i13 & 112) == 32) | c6994qI.C(qVar);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new e(onSetLocationClicked, qVar, 1);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            L.a((a) objA, iVarB, false, null, bA, null, null, null, null, C5212o.f62463a, c6994qI, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 492);
            c6994q = c6994qI;
            i12 = 1;
            c6994q.Y(true);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new r(iVar, onSetLocationClicked, i10, i12);
        }
    }
}
