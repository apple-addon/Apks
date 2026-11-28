package com.apple.android.music.settings2.fragment;

import K.i1;
import Nj.K;
import S.C2057e;
import S.C2099x;
import S.C2103z;
import S.O0;
import Sb.C2298v;
import V0.e0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import p268mh.C5525w;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p507z1.C7015c;
import p507z1.C7026n;
import p507z1.L;
import p507z1.S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/settings2/fragment/DiagnosticsFragment;", "LYb/f;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DiagnosticsFragment extends Yb.f {
    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-867244980);
        int i11 = C7015c.f86345e;
        String string = getString(R.string.diagnostics_about_text);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        E1 e10 = Rb.n.f17009d;
        C7015c c7015cA = C7026n.a(string, new S(new L(((p036bc.a) interfaceC6988n.y(e10)).f35623J, 0L, (D1.p) null, (D1.n) null, (D1.o) null, (D1.f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14), 4);
        C5525w c5525wM = Gj.f.m(interfaceC6988n);
        O0.i iVarC = i1.c(Gj.f.k(O0.i.a.f14365a, c5525wM, 0.0f, 6), i1.b(interfaceC6988n), true, true);
        C2298v.f20504a.getClass();
        O0.i iVarH = O0.h(O0.e(iVarC, C2298v.e(false, 0.0f, interfaceC6988n, BR.showMoreOptionsButton, 2)), ((p036bc.l) interfaceC6988n.y(Rb.n.f17008c)).f35817b, 0.0f, 2);
        C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n, 0);
        int iHashCode = Long.hashCode(interfaceC6988n.m());
        J0 j0Q = interfaceC6988n.q();
        O0.i iVarC2 = O0.h.c(iVarH, interfaceC6988n);
        InterfaceC5563g.f66765I.getClass();
        o1.E.a aVar = InterfaceC5563g.a.f66767b;
        if (interfaceC6988n.k() == null) {
            K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar);
        } else {
            interfaceC6988n.r();
        }
        H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n);
        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
        H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
        H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
        H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n);
        Ba.C c10 = Ba.C.f988a;
        String string2 = getString(R.string.diagnostics_about_title);
        kotlin.jvm.internal.l.f(string2, "getString(...)");
        c10.d(string2, 0, interfaceC6988n, BR.showDescription, 2);
        S5.c(c7015cA, null, ((p036bc.a) interfaceC6988n.y(e10)).f35667z, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, ((p036bc.g) interfaceC6988n.y(Rb.n.f17010e)).l.d(interfaceC6988n), interfaceC6988n, 0, 0, 262138);
        interfaceC6988n.u();
        p506z0.F.a(Rb.n.f17007b.b(c5525wM), q.f49565a, interfaceC6988n, 56);
        interfaceC6988n.J();
    }
}
