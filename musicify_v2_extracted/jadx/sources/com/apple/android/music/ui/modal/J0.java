package com.apple.android.music.ui.modal;

import S.C2057e;
import S.C2099x;
import S.C2103z;
import S.w1;
import S.x1;
import android.view.View;
import java.util.WeakHashMap;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class J0 implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f50703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f50704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f50705c;

    public J0(H0.h hVar, float f10, p308oi.a aVar) {
        this.f50703a = hVar;
        this.f50704b = f10;
        this.f50705c = aVar;
    }

    @Override // p308oi.q
    public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        S.A BottomSheetScaffold = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(BottomSheetScaffold, "$this$BottomSheetScaffold");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            O0.i iVarE = S.O0.e(aVar, x1.b(w1.a.c(interfaceC6988n2).f18871e, interfaceC6988n2));
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarE, interfaceC6988n2);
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
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            this.f50703a.k(S.B.f18549a, new O1.f(this.f50704b), this.f50705c, interfaceC6988n2, 6);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
