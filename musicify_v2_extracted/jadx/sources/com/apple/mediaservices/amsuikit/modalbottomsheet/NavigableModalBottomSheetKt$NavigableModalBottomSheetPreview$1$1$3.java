package com.apple.mediaservices.amsuikit.modalbottomsheet;

import Nj.K;
import S.C2047a1;
import S.C2057e;
import S.C2099x;
import S.C2103z;
import S.Y0;
import com.google.android.exoplayer2.C;
import kotlin.Metadata;
import kotlin.Unit;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p446w0.C6503t5;
import p446w0.I5;
import p446w0.L;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3 implements p308oi.r<ModalBottomSheetScope<NavigableModalBottomSheetKt.State, Unit>, NavigableModalBottomSheetKt.State, InterfaceC6988n, Integer, Unit> {
    final /* synthetic */ ModalBottomSheetState<NavigableModalBottomSheetKt.State, Unit> $state;

    public NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3(ModalBottomSheetState<NavigableModalBottomSheetKt.State, Unit> modalBottomSheetState) {
        this.$state = modalBottomSheetState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$17$lambda$1$lambda$0(ModalBottomSheetState modalBottomSheetState, NavigableModalBottomSheetKt.State state) {
        ModalBottomSheetState.addModal$default(modalBottomSheetState, state.copy(state.getModalNumber() + 1, 1), false, false, null, 14, null);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$17$lambda$11$lambda$10$lambda$9(ModalBottomSheetScope modalBottomSheetScope, boolean z10) {
        modalBottomSheetScope.getModal$AMSUIKit_release().setAllowDismiss(z10);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$17$lambda$14$lambda$13$lambda$12(ModalBottomSheetScope modalBottomSheetScope, boolean z10) {
        modalBottomSheetScope.getModal$AMSUIKit_release().setEnableBackButton(z10);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$17$lambda$16$lambda$15(String it) {
        kotlin.jvm.internal.l.g(it, "it");
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$17$lambda$3$lambda$2(ModalBottomSheetScope modalBottomSheetScope) {
        ModalBottomSheetState.Modal modal$AMSUIKit_release = modalBottomSheetScope.getModal$AMSUIKit_release();
        Unit unit = Unit.f62964a;
        modal$AMSUIKit_release.requestClose$AMSUIKit_release(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$17$lambda$5$lambda$4(ModalBottomSheetState modalBottomSheetState, NavigableModalBottomSheetKt.State state) {
        modalBottomSheetState.currentModal().addPage(NavigableModalBottomSheetKt.State.copy$default(state, 0, state.getPageNumber() + 1, 1, null));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$17$lambda$8$lambda$7(ModalBottomSheetState modalBottomSheetState) {
        modalBottomSheetState.currentModal().popPage(new p());
        return Unit.f62964a;
    }

    @Override // p308oi.r
    public /* bridge */ /* synthetic */ Unit invoke(ModalBottomSheetScope<NavigableModalBottomSheetKt.State, Unit> modalBottomSheetScope, NavigableModalBottomSheetKt.State state, InterfaceC6988n interfaceC6988n, Integer num) {
        invoke(modalBottomSheetScope, state, interfaceC6988n, num.intValue());
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0191  */
    /* JADX WARN: Code duplicated, block: B:40:0x01be  */
    /* JADX WARN: Code duplicated, block: B:43:0x0205  */
    /* JADX WARN: Code duplicated, block: B:45:0x020e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0216  */
    /* JADX WARN: Code duplicated, block: B:51:0x0249  */
    /* JADX WARN: Code duplicated, block: B:54:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:56:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:58:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:62:0x032e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0385  */
    /* JADX WARN: Code duplicated, block: B:68:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:70:0x03b6  */
    public final void invoke(final ModalBottomSheetScope<NavigableModalBottomSheetKt.State, Unit> NavigableModalBottomSheet, final NavigableModalBottomSheetKt.State pageState, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        boolean z10;
        Object objA;
        Object objA2;
        O0.e.b bVar;
        C2057e.k kVar;
        C2047a1 c2047a1A;
        int iHashCode;
        J0 j0Q;
        O0.i iVarC;
        E.a aVar;
        boolean zC;
        Object objA3;
        E.a aVar2;
        C2047a1 c2047a1A2;
        int iHashCode2;
        J0 j0Q2;
        O0.i iVarC2;
        boolean zC2;
        Object objA4;
        Object objA5;
        kotlin.jvm.internal.l.g(NavigableModalBottomSheet, "$this$NavigableModalBottomSheet");
        kotlin.jvm.internal.l.g(pageState, "pageState");
        final ModalBottomSheetState<NavigableModalBottomSheetKt.State, Unit> modalBottomSheetState = this.$state;
        O0.i.a aVar3 = O0.i.a.f14365a;
        C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n, 0);
        int iHashCode3 = Long.hashCode(interfaceC6988n.m());
        J0 j0Q3 = interfaceC6988n.q();
        O0.i iVarC3 = O0.h.c(aVar3, interfaceC6988n);
        InterfaceC5563g.f66765I.getClass();
        E.a aVar4 = InterfaceC5563g.a.f66767b;
        if (interfaceC6988n.k() == null) {
            K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar4);
        } else {
            interfaceC6988n.r();
        }
        InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
        H1.c(c2103zA, cVar, interfaceC6988n);
        InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
        H1.c(j0Q3, eVar, interfaceC6988n);
        Integer numValueOf = Integer.valueOf(iHashCode3);
        InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
        H1.a(interfaceC6988n, numValueOf, bVar2);
        InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
        H1.b(interfaceC6988n, c0784a);
        InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
        H1.c(iVarC3, dVar, interfaceC6988n);
        S5.b(String.valueOf(pageState), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 0, 0, 262142);
        interfaceC6988n.P(-1633490746);
        int i12 = (i10 & 112) ^ 48;
        boolean z11 = (i12 > 32 && interfaceC6988n.O(pageState)) || (i10 & 48) == 32;
        Object objA6 = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (z11 || objA6 == c0912a) {
            objA6 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.q
                @Override // p308oi.a
                public final Object invoke() {
                    return NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3.invoke$lambda$17$lambda$1$lambda$0(modalBottomSheetState, pageState);
                }
            };
            interfaceC6988n.t(objA6);
        }
        interfaceC6988n.J();
        ComposableSingletons$NavigableModalBottomSheetKt composableSingletons$NavigableModalBottomSheetKt = ComposableSingletons$NavigableModalBottomSheetKt.INSTANCE;
        L.a((p308oi.a) objA6, null, false, null, null, null, null, null, null, composableSingletons$NavigableModalBottomSheetKt.getLambda$1361925162$AMSUIKit_release(), interfaceC6988n, C.ENCODING_PCM_32BIT, 510);
        interfaceC6988n.P(5004770);
        boolean zC3 = interfaceC6988n.C(NavigableModalBottomSheet);
        Object objA7 = interfaceC6988n.A();
        if (zC3 || objA7 == c0912a) {
            objA7 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.r
                @Override // p308oi.a
                public final Object invoke() {
                    return NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3.invoke$lambda$17$lambda$3$lambda$2(NavigableModalBottomSheet);
                }
            };
            interfaceC6988n.t(objA7);
        }
        interfaceC6988n.J();
        L.a((p308oi.a) objA7, null, false, null, null, null, null, null, null, composableSingletons$NavigableModalBottomSheetKt.m371getLambda$1582269727$AMSUIKit_release(), interfaceC6988n, C.ENCODING_PCM_32BIT, 510);
        interfaceC6988n.P(-1633490746);
        if (i12 <= 32 || !interfaceC6988n.O(pageState)) {
            i11 = 48;
            if ((i10 & 48) != 32) {
                z10 = false;
            }
            objA = interfaceC6988n.A();
            if (z10 || objA == c0912a) {
                objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.s
                    @Override // p308oi.a
                    public final Object invoke() {
                        return NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3.invoke$lambda$17$lambda$5$lambda$4(modalBottomSheetState, pageState);
                    }
                };
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            L.a((p308oi.a) objA, null, false, null, null, null, null, null, null, composableSingletons$NavigableModalBottomSheetKt.getLambda$82338$AMSUIKit_release(), interfaceC6988n, C.ENCODING_PCM_32BIT, 510);
            interfaceC6988n.P(5004770);
            objA2 = interfaceC6988n.A();
            if (objA2 == c0912a) {
                objA2 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.t
                    @Override // p308oi.a
                    public final Object invoke() {
                        return NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3.invoke$lambda$17$lambda$8$lambda$7(modalBottomSheetState);
                    }
                };
                interfaceC6988n.t(objA2);
            }
            interfaceC6988n.J();
            L.a((p308oi.a) objA2, null, false, null, null, null, null, null, null, composableSingletons$NavigableModalBottomSheetKt.getLambda$1582434403$AMSUIKit_release(), interfaceC6988n, 805306374, 510);
            bVar = O0.c.a.f14349k;
            kVar = C2057e.f18731a;
            c2047a1A = Y0.a(kVar, bVar, interfaceC6988n, i11);
            iHashCode = Long.hashCode(interfaceC6988n.m());
            j0Q = interfaceC6988n.q();
            iVarC = O0.h.c(aVar3, interfaceC6988n);
            if (interfaceC6988n.k() != null) {
                K.g();
                throw null;
            }
            interfaceC6988n.G();
            if (interfaceC6988n.g()) {
                aVar = aVar4;
                interfaceC6988n.H(aVar);
            } else {
                aVar = aVar4;
                interfaceC6988n.r();
            }
            H1.c(c2047a1A, cVar, interfaceC6988n);
            H1.c(j0Q, eVar, interfaceC6988n);
            F9.k.e(iHashCode, interfaceC6988n, bVar2, interfaceC6988n, c0784a);
            H1.c(iVarC, dVar, interfaceC6988n);
            boolean allowDismiss = NavigableModalBottomSheet.getModal$AMSUIKit_release().getAllowDismiss();
            interfaceC6988n.P(5004770);
            zC = interfaceC6988n.C(NavigableModalBottomSheet);
            objA3 = interfaceC6988n.A();
            if (zC || objA3 == c0912a) {
                objA3 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.u
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        return NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3.invoke$lambda$17$lambda$11$lambda$10$lambda$9(NavigableModalBottomSheet, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC6988n.t(objA3);
            }
            interfaceC6988n.J();
            C6503t5.a(allowDismiss, (p308oi.l) objA3, null, false, null, interfaceC6988n, 0, 124);
            aVar2 = aVar;
            S5.b("allowDismissByDrag", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 6, 0, 262142);
            interfaceC6988n.u();
            c2047a1A2 = Y0.a(kVar, bVar, interfaceC6988n, 48);
            iHashCode2 = Long.hashCode(interfaceC6988n.m());
            j0Q2 = interfaceC6988n.q();
            iVarC2 = O0.h.c(aVar3, interfaceC6988n);
            if (interfaceC6988n.k() != null) {
                K.g();
                throw null;
            }
            interfaceC6988n.G();
            if (interfaceC6988n.g()) {
                interfaceC6988n.H(aVar2);
            } else {
                interfaceC6988n.r();
            }
            H1.c(c2047a1A2, cVar, interfaceC6988n);
            H1.c(j0Q2, eVar, interfaceC6988n);
            F9.k.e(iHashCode2, interfaceC6988n, bVar2, interfaceC6988n, c0784a);
            H1.c(iVarC2, dVar, interfaceC6988n);
            boolean enableBackButton = NavigableModalBottomSheet.getModal$AMSUIKit_release().getEnableBackButton();
            interfaceC6988n.P(5004770);
            zC2 = interfaceC6988n.C(NavigableModalBottomSheet);
            objA4 = interfaceC6988n.A();
            if (zC2 || objA4 == c0912a) {
                objA4 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.v
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        return NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3.invoke$lambda$17$lambda$14$lambda$13$lambda$12(NavigableModalBottomSheet, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC6988n.t(objA4);
            }
            interfaceC6988n.J();
            C6503t5.a(enableBackButton, (p308oi.l) objA4, null, false, null, interfaceC6988n, 0, 124);
            S5.b("allowBackButton", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 6, 0, 262142);
            interfaceC6988n.u();
            interfaceC6988n.P(1849434622);
            objA5 = interfaceC6988n.A();
            if (objA5 == c0912a) {
                objA5 = new w();
                interfaceC6988n.t(objA5);
            }
            interfaceC6988n.J();
            I5.a("", (p308oi.l) objA5, null, false, null, null, false, null, null, null, false, 0, 0, null, null, interfaceC6988n, 54, 0, 8388604);
            interfaceC6988n.u();
        }
        i11 = 48;
        z10 = true;
        objA = interfaceC6988n.A();
        if (z10) {
            objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.s
                @Override // p308oi.a
                public final Object invoke() {
                    return NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3.invoke$lambda$17$lambda$5$lambda$4(modalBottomSheetState, pageState);
                }
            };
            interfaceC6988n.t(objA);
        } else {
            objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.s
                @Override // p308oi.a
                public final Object invoke() {
                    return NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3.invoke$lambda$17$lambda$5$lambda$4(modalBottomSheetState, pageState);
                }
            };
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        L.a((p308oi.a) objA, null, false, null, null, null, null, null, null, composableSingletons$NavigableModalBottomSheetKt.getLambda$82338$AMSUIKit_release(), interfaceC6988n, C.ENCODING_PCM_32BIT, 510);
        interfaceC6988n.P(5004770);
        objA2 = interfaceC6988n.A();
        if (objA2 == c0912a) {
            objA2 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.t
                @Override // p308oi.a
                public final Object invoke() {
                    return NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3.invoke$lambda$17$lambda$8$lambda$7(modalBottomSheetState);
                }
            };
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        L.a((p308oi.a) objA2, null, false, null, null, null, null, null, null, composableSingletons$NavigableModalBottomSheetKt.getLambda$1582434403$AMSUIKit_release(), interfaceC6988n, 805306374, 510);
        bVar = O0.c.a.f14349k;
        kVar = C2057e.f18731a;
        c2047a1A = Y0.a(kVar, bVar, interfaceC6988n, i11);
        iHashCode = Long.hashCode(interfaceC6988n.m());
        j0Q = interfaceC6988n.q();
        iVarC = O0.h.c(aVar3, interfaceC6988n);
        if (interfaceC6988n.k() != null) {
            K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            aVar = aVar4;
            interfaceC6988n.H(aVar);
        } else {
            aVar = aVar4;
            interfaceC6988n.r();
        }
        H1.c(c2047a1A, cVar, interfaceC6988n);
        H1.c(j0Q, eVar, interfaceC6988n);
        F9.k.e(iHashCode, interfaceC6988n, bVar2, interfaceC6988n, c0784a);
        H1.c(iVarC, dVar, interfaceC6988n);
        boolean allowDismiss2 = NavigableModalBottomSheet.getModal$AMSUIKit_release().getAllowDismiss();
        interfaceC6988n.P(5004770);
        zC = interfaceC6988n.C(NavigableModalBottomSheet);
        objA3 = interfaceC6988n.A();
        if (zC) {
            objA3 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.u
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    return NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3.invoke$lambda$17$lambda$11$lambda$10$lambda$9(NavigableModalBottomSheet, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC6988n.t(objA3);
        } else {
            objA3 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.u
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    return NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3.invoke$lambda$17$lambda$11$lambda$10$lambda$9(NavigableModalBottomSheet, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        C6503t5.a(allowDismiss2, (p308oi.l) objA3, null, false, null, interfaceC6988n, 0, 124);
        aVar2 = aVar;
        S5.b("allowDismissByDrag", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 6, 0, 262142);
        interfaceC6988n.u();
        c2047a1A2 = Y0.a(kVar, bVar, interfaceC6988n, 48);
        iHashCode2 = Long.hashCode(interfaceC6988n.m());
        j0Q2 = interfaceC6988n.q();
        iVarC2 = O0.h.c(aVar3, interfaceC6988n);
        if (interfaceC6988n.k() != null) {
            K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar2);
        } else {
            interfaceC6988n.r();
        }
        H1.c(c2047a1A2, cVar, interfaceC6988n);
        H1.c(j0Q2, eVar, interfaceC6988n);
        F9.k.e(iHashCode2, interfaceC6988n, bVar2, interfaceC6988n, c0784a);
        H1.c(iVarC2, dVar, interfaceC6988n);
        boolean enableBackButton2 = NavigableModalBottomSheet.getModal$AMSUIKit_release().getEnableBackButton();
        interfaceC6988n.P(5004770);
        zC2 = interfaceC6988n.C(NavigableModalBottomSheet);
        objA4 = interfaceC6988n.A();
        if (zC2) {
            objA4 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.v
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    return NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3.invoke$lambda$17$lambda$14$lambda$13$lambda$12(NavigableModalBottomSheet, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC6988n.t(objA4);
        } else {
            objA4 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.v
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    return NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3.invoke$lambda$17$lambda$14$lambda$13$lambda$12(NavigableModalBottomSheet, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC6988n.t(objA4);
        }
        interfaceC6988n.J();
        C6503t5.a(enableBackButton2, (p308oi.l) objA4, null, false, null, interfaceC6988n, 0, 124);
        S5.b("allowBackButton", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 6, 0, 262142);
        interfaceC6988n.u();
        interfaceC6988n.P(1849434622);
        objA5 = interfaceC6988n.A();
        if (objA5 == c0912a) {
            objA5 = new w();
            interfaceC6988n.t(objA5);
        }
        interfaceC6988n.J();
        I5.a("", (p308oi.l) objA5, null, false, null, null, false, null, null, null, false, 0, 0, null, null, interfaceC6988n, 54, 0, 8388604);
        interfaceC6988n.u();
    }
}
