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
import p446w0.L;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p507z1.X;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.ComposableSingletons$AutoSizeTextKt$lambda$-983237316$1, reason: invalid class name */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$AutoSizeTextKt$lambda$983237316$1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
    public static final ComposableSingletons$AutoSizeTextKt$lambda$983237316$1 INSTANCE = new ComposableSingletons$AutoSizeTextKt$lambda$983237316$1();

    private static final int invoke$lambda$1(InterfaceC7000t0<Integer> interfaceC7000t0) {
        return interfaceC7000t0.getValue().intValue();
    }

    private static final void invoke$lambda$2(InterfaceC7000t0<Integer> interfaceC7000t0, int i10) {
        interfaceC7000t0.setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$4$lambda$3(int i10, InterfaceC7000t0 interfaceC7000t0) {
        invoke$lambda$2(interfaceC7000t0, (invoke$lambda$1(interfaceC7000t0) + 1) % i10);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6$lambda$5(int i10, InterfaceC7000t0 interfaceC7000t0) {
        invoke$lambda$2(interfaceC7000t0, ((invoke$lambda$1(interfaceC7000t0) + i10) - 1) % i10);
        return Unit.f62964a;
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        invoke(interfaceC6988n, num.intValue());
        return Unit.f62964a;
    }

    public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
        final InterfaceC7000t0 interfaceC7000t0;
        if ((i10 & 3) == 2 && interfaceC6988n.j()) {
            interfaceC6988n.I();
            return;
        }
        interfaceC6988n.P(1849434622);
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objA == c0912a) {
            objA = C4.f.h(8);
            interfaceC6988n.t(objA);
        }
        InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objA;
        interfaceC6988n.J();
        O0.i.a aVar = O0.i.a.f14365a;
        AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
        O0.i iVarB = C1565w.b(aVar, aMSUIKitTheme.getColorScheme(interfaceC6988n, 6).getAppleColorScheme().m504getSystemBackgroundSecondary0d7_KjU(), a0.f23213a);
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
        AutoSizeTextKt.m419AutoSizeTextXh_q3k0(Fj.t.F(p042bi.n.L(new String[]{Fj.t.F(Fj.t.L(Fj.p.w(new N1.a(new kotlin.jvm.internal.D(), N1.b.f12661a.size())), invoke$lambda$1(interfaceC7000t1)), " ", null, 62)}), null, null, 63), X.a(aMSUIKitTheme.getTypography(interfaceC6988n, 6).getTitle1Emph(), 0L, 0L, null, null, 0L, null, 3, 0L, null, null, 0, 16744447), 0.77f, 2, null, null, 0L, interfaceC6988n, 3456, 112);
        S5.b("size = " + invoke$lambda$1(interfaceC7000t1), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 0, 0, 262142);
        interfaceC6988n.P(-1633490746);
        Object objA2 = interfaceC6988n.A();
        if (objA2 == c0912a) {
            interfaceC7000t0 = interfaceC7000t1;
            objA2 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.ui.components.q
                @Override // p308oi.a
                public final Object invoke() {
                    return ComposableSingletons$AutoSizeTextKt$lambda$983237316$1.invoke$lambda$7$lambda$4$lambda$3(15, interfaceC7000t0);
                }
            };
            interfaceC6988n.t(objA2);
        } else {
            interfaceC7000t0 = interfaceC7000t1;
        }
        interfaceC6988n.J();
        ComposableSingletons$AutoSizeTextKt composableSingletons$AutoSizeTextKt = ComposableSingletons$AutoSizeTextKt.INSTANCE;
        L.a((p308oi.a) objA2, null, false, null, null, null, null, null, null, composableSingletons$AutoSizeTextKt.m421getLambda$1499632618$AMSUIKit_release(), interfaceC6988n, 805306374, 510);
        interfaceC6988n.P(-1633490746);
        Object objA3 = interfaceC6988n.A();
        if (objA3 == c0912a) {
            objA3 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.ui.components.r
                @Override // p308oi.a
                public final Object invoke() {
                    return ComposableSingletons$AutoSizeTextKt$lambda$983237316$1.invoke$lambda$7$lambda$6$lambda$5(15, interfaceC7000t0);
                }
            };
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        L.a((p308oi.a) objA3, null, false, null, null, null, null, null, null, composableSingletons$AutoSizeTextKt.m422getLambda$641038721$AMSUIKit_release(), interfaceC6988n, 805306374, 510);
        interfaceC6988n.u();
    }
}
