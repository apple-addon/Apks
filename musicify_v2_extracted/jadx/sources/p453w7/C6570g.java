package p453w7;

import Ba.Z;
import K.U;
import O0.c;
import O0.e;
import O0.h;
import O0.i;
import Rb.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.O0;
import S.Y0;
import V0.C2558y;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.ui.modal.L;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.g;
import p057cb.C3185s;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p411u1.f;
import p446w0.R1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: w7.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6570g {
    public static final void a(a<Unit> onClickAddSong, InterfaceC6988n interfaceC6988n, int i10) {
        l.g(onClickAddSong, "onClickAddSong");
        C6994q c6994qI = interfaceC6988n.i(-1760380883);
        int i11 = (c6994qI.C(onClickAddSong) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            e.b bVar = c.a.f14349k;
            i.a aVar = i.a.f14365a;
            i iVarE = C2062f1.e(C2062f1.f(aVar, C6568e.f80474a), 1.0f);
            c6994qI.P(-699506894);
            boolean z10 = (i11 & 14) == 4;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new C3185s(1, onClickAddSong);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            i iVarC = U.c(iVarE, false, null, null, (a) objA, 15);
            float f10 = L.f50721j;
            i iVarU = ExtensionsKt.u(O0.j(iVarC, f10, 0.0f, f10, 0.0f, 10));
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, bVar, c6994qI, 48);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC2 = h.c(iVarU, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            R1.c(f.b(R.drawable.playlist_editing_musicbadgeplus, c6994qI, 54), null, C2062f1.n(C2062f1.w(aVar, c.a.f14343e, 2), 48), C2558y.f23311i, c6994qI, 3504, 0);
            String string = context.getString(R.string.playlist_add_song);
            l.f(string, "getString(...)");
            S5.b(string, O0.g(C2062f1.w(aVar, c.a.f14342d, 2), 12, 0), ((p036bc.a) c6994qI.y(n.f17009d)).l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(n.f17010e)).f35713q.d(c6994qI), c6994qI, 48, 0, 131064);
            c6994qI = c6994qI;
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new Z(i10, 2, onClickAddSong);
        }
    }
}
