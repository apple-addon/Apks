package com.apple.android.music.browse;

import K.U;
import Nj.K;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2100x0;
import S.O0;
import S.Y0;
import S.u1;
import U.InterfaceC2404d;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.model.Link;
import com.apple.android.music.playback.BR;
import com.apple.android.music.ui.modal.H;
import java.util.List;
import kotlin.Unit;
import p033b9.N;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p446w0.R1;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements p308oi.r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<Link> f38386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u1 f38387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Link f38388c;

    public n(List list, u1 u1Var, Link link) {
        this.f38386a = list;
        this.f38387b = u1Var;
        this.f38388c = link;
    }

    @Override // p308oi.r
    public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        InterfaceC2404d items = interfaceC2404d;
        int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue2 = num2.intValue();
        kotlin.jvm.internal.l.g(items, "$this$items");
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & BR.footerAction) == 144 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            Link link = this.f38386a.get(iIntValue);
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarF = C2062f1.f(C2062f1.e(aVar, 1.0f), H.f50681b);
            interfaceC6988n2.P(-724986865);
            u1 u1Var = this.f38387b;
            boolean zO = interfaceC6988n2.O(u1Var) | interfaceC6988n2.C(link);
            Object objA = interfaceC6988n2.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new N(u1Var, 1, link);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            O0.i iVarC = U.c(iVarF, false, null, null, (p308oi.a) objA, 15);
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14349k, interfaceC6988n2, 54);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC2 = O0.h.c(iVarC, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            float fY1 = ((O1.c) interfaceC6988n2.y(C5675o0.f67966h)).y1();
            String title = link.getTitle();
            boolean zC = kotlin.jvm.internal.l.c(this.f38388c.getId(), link.getId());
            O0.i iVarJ = O0.j(C2062f1.f(aVar, H.f50686g * fY1), 0.0f, 0.0f, ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35822g, 0.0f, 11);
            p025b1.d dVarB = p411u1.f.b(R.drawable.ic_actionsheet_check, interfaceC6988n2, 54);
            interfaceC6988n2.P(566518863);
            long j10 = zC ? ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z : C2558y.f23310h;
            interfaceC6988n2.J();
            R1.c(dVarB, title, iVarJ, j10, interfaceC6988n2, 0, 0);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2100x0 c2100x0 = new C2100x0(1.0f, false);
            kotlin.jvm.internal.l.d(title);
            S5.b(title, c2100x0, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).l.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131064);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
