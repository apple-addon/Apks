package com.apple.mediaservices.amsuikit.modalbottomsheet;

import com.google.android.exoplayer2.C16311C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1365k;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5641x;
import p377S.C5647z;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21239r;
import p920w0.C23926I5;
import p920w0.C23941L;
import p920w0.C23995S5;
import p920w0.C24199t5;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheetPreview$1$1$3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C15963xd4fac3c8 implements InterfaceC21239r<ModalBottomSheetScope<NavigableModalBottomSheetKt.State, Unit>, NavigableModalBottomSheetKt.State, InterfaceC25604n, Integer, Unit> {
    final /* synthetic */ ModalBottomSheetState<NavigableModalBottomSheetKt.State, Unit> $state;

    public C15963xd4fac3c8(ModalBottomSheetState<NavigableModalBottomSheetKt.State, Unit> modalBottomSheetState) {
        this.$state = modalBottomSheetState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$17$lambda$1$lambda$0(ModalBottomSheetState modalBottomSheetState, NavigableModalBottomSheetKt.State state) {
        ModalBottomSheetState.addModal$default(modalBottomSheetState, state.copy(state.getModalNumber() + 1, 1), false, false, null, 14, null);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$17$lambda$11$lambda$10$lambda$9(ModalBottomSheetScope modalBottomSheetScope, boolean z10) {
        modalBottomSheetScope.getModal$AMSUIKit_release().setAllowDismiss(z10);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$17$lambda$14$lambda$13$lambda$12(ModalBottomSheetScope modalBottomSheetScope, boolean z10) {
        modalBottomSheetScope.getModal$AMSUIKit_release().setEnableBackButton(z10);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$17$lambda$16$lambda$15(String it) {
        C19981l.m26525g(it, "it");
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$17$lambda$3$lambda$2(ModalBottomSheetScope modalBottomSheetScope) {
        ModalBottomSheetState.Modal modal$AMSUIKit_release = modalBottomSheetScope.getModal$AMSUIKit_release();
        Unit unit = Unit.f64582a;
        modal$AMSUIKit_release.requestClose$AMSUIKit_release(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$17$lambda$5$lambda$4(ModalBottomSheetState modalBottomSheetState, NavigableModalBottomSheetKt.State state) {
        modalBottomSheetState.currentModal().addPage(NavigableModalBottomSheetKt.State.copy$default(state, 0, state.getPageNumber() + 1, 1, null));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$17$lambda$8$lambda$7(ModalBottomSheetState modalBottomSheetState) {
        modalBottomSheetState.currentModal().popPage(new C15980p());
        return Unit.f64582a;
    }

    @Override // p803oi.InterfaceC21239r
    public /* bridge */ /* synthetic */ Unit invoke(ModalBottomSheetScope<NavigableModalBottomSheetKt.State, Unit> modalBottomSheetScope, NavigableModalBottomSheetKt.State state, InterfaceC25604n interfaceC25604n, Integer num) {
        invoke(modalBottomSheetScope, state, interfaceC25604n, num.intValue());
        return Unit.f64582a;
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
    public final void invoke(final ModalBottomSheetScope<NavigableModalBottomSheetKt.State, Unit> NavigableModalBottomSheet, final NavigableModalBottomSheetKt.State pageState, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        boolean z10;
        Object objMo31795A;
        Object objMo31795A2;
        C4276e.b bVar;
        C5584e.k kVar;
        C5574a1 c5574a1M8172a;
        int iHashCode;
        InterfaceC25533J0 interfaceC25533J0Mo31827q;
        InterfaceC4280i interfaceC4280iM6435c;
        C20956E.a aVar;
        boolean zMo31797C;
        Object objMo31795A3;
        C20956E.a aVar2;
        C5574a1 c5574a1M8172a2;
        int iHashCode2;
        InterfaceC25533J0 interfaceC25533J0Mo31827q2;
        InterfaceC4280i interfaceC4280iM6435c2;
        boolean zMo31797C2;
        Object objMo31795A4;
        Object objMo31795A5;
        C19981l.m26525g(NavigableModalBottomSheet, "$this$NavigableModalBottomSheet");
        C19981l.m26525g(pageState, "pageState");
        final ModalBottomSheetState<NavigableModalBottomSheetKt.State, Unit> modalBottomSheetState = this.$state;
        InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n, 0);
        int iHashCode3 = Long.hashCode(interfaceC25604n.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q3 = interfaceC25604n.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(aVar3, interfaceC25604n);
        InterfaceC21000g.f68439I.getClass();
        C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
        if (interfaceC25604n.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31802H(aVar4);
        } else {
            interfaceC25604n.mo31828r();
        }
        InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
        C25528H1.m31692c(c5647zM8244a, cVar, interfaceC25604n);
        InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
        C25528H1.m31692c(interfaceC25533J0Mo31827q3, eVar, interfaceC25604n);
        Integer numValueOf = Integer.valueOf(iHashCode3);
        InterfaceC21000g.a.b bVar2 = InterfaceC21000g.a.f68446g;
        C25528H1.m31690a(interfaceC25604n, numValueOf, bVar2);
        InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
        C25528H1.m31691b(interfaceC25604n, c26255a);
        InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
        C25528H1.m31692c(interfaceC4280iM6435c3, dVar, interfaceC25604n);
        C23995S5.m30325b(String.valueOf(pageState), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 0, 0, 262142);
        interfaceC25604n.mo31810P(-1633490746);
        int i12 = (i10 & 112) ^ 48;
        boolean z11 = (i12 > 32 && interfaceC25604n.mo31809O(pageState)) || (i10 & 48) == 32;
        Object objMo31795A6 = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (z11 || objMo31795A6 == c26305a) {
            objMo31795A6 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.q
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return C15963xd4fac3c8.invoke$lambda$17$lambda$1$lambda$0(modalBottomSheetState, pageState);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A6);
        }
        interfaceC25604n.mo31804J();
        ComposableSingletons$NavigableModalBottomSheetKt composableSingletons$NavigableModalBottomSheetKt = ComposableSingletons$NavigableModalBottomSheetKt.INSTANCE;
        C23941L.m30292a((InterfaceC21222a) objMo31795A6, null, false, null, null, null, null, null, null, composableSingletons$NavigableModalBottomSheetKt.getLambda$1361925162$AMSUIKit_release(), interfaceC25604n, C16311C.ENCODING_PCM_32BIT, 510);
        interfaceC25604n.mo31810P(5004770);
        boolean zMo31797C3 = interfaceC25604n.mo31797C(NavigableModalBottomSheet);
        Object objMo31795A7 = interfaceC25604n.mo31795A();
        if (zMo31797C3 || objMo31795A7 == c26305a) {
            objMo31795A7 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.r
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return C15963xd4fac3c8.invoke$lambda$17$lambda$3$lambda$2(NavigableModalBottomSheet);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A7);
        }
        interfaceC25604n.mo31804J();
        C23941L.m30292a((InterfaceC21222a) objMo31795A7, null, false, null, null, null, null, null, null, composableSingletons$NavigableModalBottomSheetKt.m32676getLambda$1582269727$AMSUIKit_release(), interfaceC25604n, C16311C.ENCODING_PCM_32BIT, 510);
        interfaceC25604n.mo31810P(-1633490746);
        if (i12 <= 32 || !interfaceC25604n.mo31809O(pageState)) {
            i11 = 48;
            if ((i10 & 48) != 32) {
                z10 = false;
            }
            objMo31795A = interfaceC25604n.mo31795A();
            if (z10 || objMo31795A == c26305a) {
                objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.s
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return C15963xd4fac3c8.invoke$lambda$17$lambda$5$lambda$4(modalBottomSheetState, pageState);
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC25604n.mo31804J();
            C23941L.m30292a((InterfaceC21222a) objMo31795A, null, false, null, null, null, null, null, null, composableSingletons$NavigableModalBottomSheetKt.getLambda$82338$AMSUIKit_release(), interfaceC25604n, C16311C.ENCODING_PCM_32BIT, 510);
            interfaceC25604n.mo31810P(5004770);
            objMo31795A2 = interfaceC25604n.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.t
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return C15963xd4fac3c8.invoke$lambda$17$lambda$8$lambda$7(modalBottomSheetState);
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A2);
            }
            interfaceC25604n.mo31804J();
            C23941L.m30292a((InterfaceC21222a) objMo31795A2, null, false, null, null, null, null, null, null, composableSingletons$NavigableModalBottomSheetKt.getLambda$1582434403$AMSUIKit_release(), interfaceC25604n, 805306374, 510);
            bVar = InterfaceC4274c.a.f14530k;
            kVar = C5584e.f18972a;
            c5574a1M8172a = C5569Y0.m8172a(kVar, bVar, interfaceC25604n, i11);
            iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
            interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
            interfaceC4280iM6435c = C4279h.m6435c(aVar3, interfaceC25604n);
            if (interfaceC25604n.mo31821k() != null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n.mo31801G();
            if (interfaceC25604n.mo31817g()) {
                aVar = aVar4;
                interfaceC25604n.mo31802H(aVar);
            } else {
                aVar = aVar4;
                interfaceC25604n.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, cVar, interfaceC25604n);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n);
            C1365k.m2301e(iHashCode, interfaceC25604n, bVar2, interfaceC25604n, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n);
            boolean allowDismiss = NavigableModalBottomSheet.getModal$AMSUIKit_release().getAllowDismiss();
            interfaceC25604n.mo31810P(5004770);
            zMo31797C = interfaceC25604n.mo31797C(NavigableModalBottomSheet);
            objMo31795A3 = interfaceC25604n.mo31795A();
            if (zMo31797C || objMo31795A3 == c26305a) {
                objMo31795A3 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.u
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        return C15963xd4fac3c8.invoke$lambda$17$lambda$11$lambda$10$lambda$9(NavigableModalBottomSheet, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A3);
            }
            interfaceC25604n.mo31804J();
            C24199t5.m30433a(allowDismiss, (InterfaceC21233l) objMo31795A3, null, false, null, interfaceC25604n, 0, 124);
            aVar2 = aVar;
            C23995S5.m30325b("allowDismissByDrag", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 6, 0, 262142);
            interfaceC25604n.mo31831u();
            c5574a1M8172a2 = C5569Y0.m8172a(kVar, bVar, interfaceC25604n, 48);
            iHashCode2 = Long.hashCode(interfaceC25604n.mo31823m());
            interfaceC25533J0Mo31827q2 = interfaceC25604n.mo31827q();
            interfaceC4280iM6435c2 = C4279h.m6435c(aVar3, interfaceC25604n);
            if (interfaceC25604n.mo31821k() != null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n.mo31801G();
            if (interfaceC25604n.mo31817g()) {
                interfaceC25604n.mo31802H(aVar2);
            } else {
                interfaceC25604n.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a2, cVar, interfaceC25604n);
            C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n);
            C1365k.m2301e(iHashCode2, interfaceC25604n, bVar2, interfaceC25604n, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n);
            boolean enableBackButton = NavigableModalBottomSheet.getModal$AMSUIKit_release().getEnableBackButton();
            interfaceC25604n.mo31810P(5004770);
            zMo31797C2 = interfaceC25604n.mo31797C(NavigableModalBottomSheet);
            objMo31795A4 = interfaceC25604n.mo31795A();
            if (zMo31797C2 || objMo31795A4 == c26305a) {
                objMo31795A4 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.v
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        return C15963xd4fac3c8.invoke$lambda$17$lambda$14$lambda$13$lambda$12(NavigableModalBottomSheet, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A4);
            }
            interfaceC25604n.mo31804J();
            C24199t5.m30433a(enableBackButton, (InterfaceC21233l) objMo31795A4, null, false, null, interfaceC25604n, 0, 124);
            C23995S5.m30325b("allowBackButton", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 6, 0, 262142);
            interfaceC25604n.mo31831u();
            interfaceC25604n.mo31810P(1849434622);
            objMo31795A5 = interfaceC25604n.mo31795A();
            if (objMo31795A5 == c26305a) {
                objMo31795A5 = new C15987w();
                interfaceC25604n.mo31830t(objMo31795A5);
            }
            interfaceC25604n.mo31804J();
            C23926I5.m30289a("", (InterfaceC21233l) objMo31795A5, null, false, null, null, false, null, null, null, false, 0, 0, null, null, interfaceC25604n, 54, 0, 8388604);
            interfaceC25604n.mo31831u();
        }
        i11 = 48;
        z10 = true;
        objMo31795A = interfaceC25604n.mo31795A();
        if (z10) {
            objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.s
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return C15963xd4fac3c8.invoke$lambda$17$lambda$5$lambda$4(modalBottomSheetState, pageState);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A);
        } else {
            objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.s
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return C15963xd4fac3c8.invoke$lambda$17$lambda$5$lambda$4(modalBottomSheetState, pageState);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C23941L.m30292a((InterfaceC21222a) objMo31795A, null, false, null, null, null, null, null, null, composableSingletons$NavigableModalBottomSheetKt.getLambda$82338$AMSUIKit_release(), interfaceC25604n, C16311C.ENCODING_PCM_32BIT, 510);
        interfaceC25604n.mo31810P(5004770);
        objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == c26305a) {
            objMo31795A2 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.t
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return C15963xd4fac3c8.invoke$lambda$17$lambda$8$lambda$7(modalBottomSheetState);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C23941L.m30292a((InterfaceC21222a) objMo31795A2, null, false, null, null, null, null, null, null, composableSingletons$NavigableModalBottomSheetKt.getLambda$1582434403$AMSUIKit_release(), interfaceC25604n, 805306374, 510);
        bVar = InterfaceC4274c.a.f14530k;
        kVar = C5584e.f18972a;
        c5574a1M8172a = C5569Y0.m8172a(kVar, bVar, interfaceC25604n, i11);
        iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
        interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
        interfaceC4280iM6435c = C4279h.m6435c(aVar3, interfaceC25604n);
        if (interfaceC25604n.mo31821k() != null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            aVar = aVar4;
            interfaceC25604n.mo31802H(aVar);
        } else {
            aVar = aVar4;
            interfaceC25604n.mo31828r();
        }
        C25528H1.m31692c(c5574a1M8172a, cVar, interfaceC25604n);
        C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n);
        C1365k.m2301e(iHashCode, interfaceC25604n, bVar2, interfaceC25604n, c26255a);
        C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n);
        boolean allowDismiss2 = NavigableModalBottomSheet.getModal$AMSUIKit_release().getAllowDismiss();
        interfaceC25604n.mo31810P(5004770);
        zMo31797C = interfaceC25604n.mo31797C(NavigableModalBottomSheet);
        objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31797C) {
            objMo31795A3 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.u
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    return C15963xd4fac3c8.invoke$lambda$17$lambda$11$lambda$10$lambda$9(NavigableModalBottomSheet, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC25604n.mo31830t(objMo31795A3);
        } else {
            objMo31795A3 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.u
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    return C15963xd4fac3c8.invoke$lambda$17$lambda$11$lambda$10$lambda$9(NavigableModalBottomSheet, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31804J();
        C24199t5.m30433a(allowDismiss2, (InterfaceC21233l) objMo31795A3, null, false, null, interfaceC25604n, 0, 124);
        aVar2 = aVar;
        C23995S5.m30325b("allowDismissByDrag", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 6, 0, 262142);
        interfaceC25604n.mo31831u();
        c5574a1M8172a2 = C5569Y0.m8172a(kVar, bVar, interfaceC25604n, 48);
        iHashCode2 = Long.hashCode(interfaceC25604n.mo31823m());
        interfaceC25533J0Mo31827q2 = interfaceC25604n.mo31827q();
        interfaceC4280iM6435c2 = C4279h.m6435c(aVar3, interfaceC25604n);
        if (interfaceC25604n.mo31821k() != null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31802H(aVar2);
        } else {
            interfaceC25604n.mo31828r();
        }
        C25528H1.m31692c(c5574a1M8172a2, cVar, interfaceC25604n);
        C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n);
        C1365k.m2301e(iHashCode2, interfaceC25604n, bVar2, interfaceC25604n, c26255a);
        C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n);
        boolean enableBackButton2 = NavigableModalBottomSheet.getModal$AMSUIKit_release().getEnableBackButton();
        interfaceC25604n.mo31810P(5004770);
        zMo31797C2 = interfaceC25604n.mo31797C(NavigableModalBottomSheet);
        objMo31795A4 = interfaceC25604n.mo31795A();
        if (zMo31797C2) {
            objMo31795A4 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.v
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    return C15963xd4fac3c8.invoke$lambda$17$lambda$14$lambda$13$lambda$12(NavigableModalBottomSheet, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC25604n.mo31830t(objMo31795A4);
        } else {
            objMo31795A4 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.modalbottomsheet.v
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    return C15963xd4fac3c8.invoke$lambda$17$lambda$14$lambda$13$lambda$12(NavigableModalBottomSheet, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC25604n.mo31830t(objMo31795A4);
        }
        interfaceC25604n.mo31804J();
        C24199t5.m30433a(enableBackButton2, (InterfaceC21233l) objMo31795A4, null, false, null, interfaceC25604n, 0, 124);
        C23995S5.m30325b("allowBackButton", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 6, 0, 262142);
        interfaceC25604n.mo31831u();
        interfaceC25604n.mo31810P(1849434622);
        objMo31795A5 = interfaceC25604n.mo31795A();
        if (objMo31795A5 == c26305a) {
            objMo31795A5 = new C15987w();
            interfaceC25604n.mo31830t(objMo31795A5);
        }
        interfaceC25604n.mo31804J();
        C23926I5.m30289a("", (InterfaceC21233l) objMo31795A5, null, false, null, null, false, null, null, null, false, 0, 0, null, null, interfaceC25604n, 54, 0, 8388604);
        interfaceC25604n.mo31831u();
    }
}
