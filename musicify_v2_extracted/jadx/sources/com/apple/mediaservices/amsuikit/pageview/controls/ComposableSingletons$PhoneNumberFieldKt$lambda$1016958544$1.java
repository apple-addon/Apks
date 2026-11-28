package com.apple.mediaservices.amsuikit.pageview.controls;

import Nj.K;
import S.C2057e;
import S.C2099x;
import S.C2103z;
import S.O0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.controls.ComposableSingletons$PhoneNumberFieldKt$lambda$-1016958544$1, reason: invalid class name */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$PhoneNumberFieldKt$lambda$1016958544$1 implements p<InterfaceC6988n, Integer, Unit> {
    public static final ComposableSingletons$PhoneNumberFieldKt$lambda$1016958544$1 INSTANCE = new ComposableSingletons$PhoneNumberFieldKt$lambda$1016958544$1();

    private static final String invoke$lambda$1(InterfaceC7000t0<String> interfaceC7000t0) {
        return interfaceC7000t0.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$4$lambda$3(InterfaceC7000t0 interfaceC7000t0, String cleanedNumber) {
        l.g(cleanedNumber, "cleanedNumber");
        interfaceC7000t0.setValue(cleanedNumber);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6$lambda$5(String it) {
        l.g(it, "it");
        return Unit.f62964a;
    }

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
        interfaceC6988n.P(1849434622);
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objA == c0912a) {
            objA = C4.f.h("12323454");
            interfaceC6988n.t(objA);
        }
        final InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
        interfaceC6988n.J();
        O0.i iVarF = O0.f(O0.i.a.f14365a, 16);
        C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n, 0);
        int iHashCode = Long.hashCode(interfaceC6988n.m());
        J0 j0Q = interfaceC6988n.q();
        O0.i iVarC = O0.h.c(iVarF, interfaceC6988n);
        InterfaceC5563g.f66765I.getClass();
        E.a aVar = InterfaceC5563g.a.f66767b;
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
        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
        String strInvoke$lambda$1 = invoke$lambda$1(interfaceC7000t0);
        interfaceC6988n.P(5004770);
        Object objA2 = interfaceC6988n.A();
        if (objA2 == c0912a) {
            objA2 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.a
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    return ComposableSingletons$PhoneNumberFieldKt$lambda$1016958544$1.invoke$lambda$7$lambda$4$lambda$3(interfaceC7000t0, (String) obj);
                }
            };
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        PhoneNumberFieldKt.PhoneNumberField(strInvoke$lambda$1, null, false, null, false, null, (p308oi.l) objA2, interfaceC6988n, 1572864, 62);
        interfaceC6988n.P(1849434622);
        Object objA3 = interfaceC6988n.A();
        if (objA3 == c0912a) {
            objA3 = new b();
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        PhoneNumberFieldKt.PhoneNumberField("", null, false, "phone number", false, null, (p308oi.l) objA3, interfaceC6988n, 1575942, 54);
        interfaceC6988n.u();
    }
}
