package com.apple.android.music.ui.modal;

import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import U.InterfaceC2404d;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class E implements p308oi.r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<Z> f50666a;

    public E(List<Z> list) {
        this.f50666a = list;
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
            Z z10 = this.f50666a.get(iIntValue);
            O0.i iVarF = C2062f1.f(C2062f1.e(O0.i.a.f14365a, 1.0f), H.f50681b);
            interfaceC6988n2.P(2032463681);
            boolean zC = interfaceC6988n2.C(z10);
            Object objA = interfaceC6988n2.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new Fj.m(z10, 11);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            O0.i iVarH = S.O0.h(K.U.c(iVarF, false, null, null, (p308oi.a) objA, 15), ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35817b, 0.0f, 2);
            O0.e.b bVar = O0.c.a.f14349k;
            C2057e.k kVar = C2057e.f18731a;
            C2047a1 c2047a1A = S.Y0.a(C2057e.g(H.f50685f), bVar, interfaceC6988n2, 54);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarH, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            interfaceC6988n2.P(1749611824);
            X x10 = z10.f50832b;
            if (x10 != null) {
                ContextMenuImageKt.a(x10, interfaceC6988n2, 0);
            }
            interfaceC6988n2.J();
            interfaceC6988n2.P(1749615886);
            C4091c0 c4091c0 = z10.f50833c;
            if (c4091c0 != null) {
                C4089b0.a(c4091c0, interfaceC6988n2, 0);
            }
            interfaceC6988n2.J();
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
