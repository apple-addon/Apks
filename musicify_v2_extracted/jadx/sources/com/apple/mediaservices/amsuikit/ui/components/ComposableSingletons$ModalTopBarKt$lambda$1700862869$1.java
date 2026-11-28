package com.apple.mediaservices.amsuikit.ui.components;

import K.C1565w;
import Nj.K;
import S.C2057e;
import S.C2099x;
import S.C2103z;
import V0.a0;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import kotlin.Metadata;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$ModalTopBarKt$lambda$-1700862869$1, reason: invalid class name */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ModalTopBarKt$lambda$1700862869$1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
    public static final ComposableSingletons$ModalTopBarKt$lambda$1700862869$1 INSTANCE = new ComposableSingletons$ModalTopBarKt$lambda$1700862869$1();

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        invoke(interfaceC6988n, num.intValue());
        return Unit.f62964a;
    }

    public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
        if ((i10 & 3) == 2 && interfaceC6988n.j()) {
            interfaceC6988n.I();
            return;
        }
        O0.i.a aVar = O0.i.a.f14365a;
        AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
        O0.i iVarB = C1565w.b(Kf.f.f(aVar, aMSUIKitTheme.getModalBottomSheetTheme(interfaceC6988n, 6).getDialogShape()), aMSUIKitTheme.getColorScheme(interfaceC6988n, 6).m459getWhite0d7_KjU(), a0.f23213a);
        C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n, 0);
        int iHashCode = Long.hashCode(interfaceC6988n.m());
        J0 j0Q = interfaceC6988n.q();
        O0.i iVarC = O0.h.c(iVarB, interfaceC6988n);
        InterfaceC5563g.f66765I.getClass();
        o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
        if (interfaceC6988n.k() == null) {
            K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar2);
        } else {
            interfaceC6988n.r();
        }
        H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n);
        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
        H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
        H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
        interfaceC6988n.P(1849434622);
        Object objA = interfaceC6988n.A();
        if (objA == InterfaceC6988n.a.f86081a) {
            objA = new u();
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        ModalTopBarKt.m426ModalTopBar3JVO9M(0L, (p308oi.a) objA, interfaceC6988n, 48, 1);
        interfaceC6988n.u();
    }
}
