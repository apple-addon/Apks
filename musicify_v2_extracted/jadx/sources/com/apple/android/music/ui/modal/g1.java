package com.apple.android.music.ui.modal;

import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.w1;
import S.x1;
import android.view.View;
import java.util.WeakHashMap;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g1 implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f50906a;

    public g1(String str) {
        this.f50906a = str;
    }

    @Override // p308oi.q
    public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        S.A ModalBottomSheet = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(ModalBottomSheet, "$this$ModalBottomSheet");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarC = K.i1.c(S.O0.h(C2062f1.e(aVar, 1.0f), ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35817b, 0.0f, 2), K.i1.b(interfaceC6988n2), true, true);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC2 = O0.h.c(iVarC, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            float fA = x1.b(w1.a.c(interfaceC6988n2).f18871e, interfaceC6988n2).a();
            interfaceC6988n2.P(-1854766188);
            interfaceC6988n2.J();
            p507z1.X xD = ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).l.d(interfaceC6988n2);
            S5.b(this.f50906a, S.O0.j(C2062f1.e(aVar, 1.0f), 0.0f, 0.0f, 0.0f, 16 + fA, 7), ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 0, 0, 131064);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
