package p446w0;

import F9.b;
import H0.h;
import I.C1251m;
import I.D;
import I.R0;
import O0.c;
import O0.i;
import S.C2058e0;
import S.C2076l;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.jvm.internal.l;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p331q0.C5750b0;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: w0.k4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6440k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f79331a = 22;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final R0 f79332b = C1251m.f(BR.negativeOptionDrawable, 0, D.f6594a, 2);

    public static final void a(h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        h hVar2;
        C6994q c6994qI = interfaceC6988n.i(1033612924);
        if (c6994qI.s(i10 & 1, (i10 & 19) != 18)) {
            String strL = B3.h.l(c6994qI, R.string.m3c_bottom_sheet_drag_handle_description);
            C2058e0 c2058e0 = new C2058e0(c.a.f14351n);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iK = c6994qI.K();
            J0 j0T = c6994qI.T();
            i iVarC = O0.h.c(c2058e0, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !l.c(c6994qI.A(), Integer.valueOf(iK))) {
                b.b(iK, c6994qI, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            hVar2 = hVar;
            c6.b(V5.a(c6994qI), H0.i.c(2059851063, true, new C6433j4(strL), c6994qI), c6.c(c6994qI), null, false, hVar2, c6994qI, 100663344);
            c6994qI.Y(true);
        } else {
            hVar2 = hVar;
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C5750b0(hVar2, i10);
        }
    }
}
