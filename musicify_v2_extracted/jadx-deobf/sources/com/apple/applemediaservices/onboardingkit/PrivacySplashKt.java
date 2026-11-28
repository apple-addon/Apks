package com.apple.applemediaservices.onboardingkit;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p170I.C2044B0;
import p212K.C3018i1;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5512A;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p920w0.C23958N2;
import p920w0.C24154n4;
import p984z0.C25528H1;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\u0005*\u00020\t2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;", "privacyBundle", "Lw0/n4;", "sheetState", "Lkotlin/Function0;", "", "onDismissRequest", "PrivacySplashDialog", "(Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lw0/n4;Loi/a;Lz0/n;II)V", "LS/A;", "Content", "(LS/A;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/n;I)V", "PreviewDialogSplash", "(Lz0/n;I)V", "onboardingkit-ui_tvRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PrivacySplashKt {

    /* JADX INFO: renamed from: com.apple.applemediaservices.onboardingkit.PrivacySplashKt$PrivacySplashDialog$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C156891 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        final /* synthetic */ InterfaceC21222a<Unit> $onDismissRequest;
        final /* synthetic */ InterfaceC4052G $scope;
        final /* synthetic */ C24154n4 $sheetState;

        public C156891(InterfaceC4052G interfaceC4052G, C24154n4 c24154n4, InterfaceC21222a<Unit> interfaceC21222a) {
            this.$scope = interfaceC4052G;
            this.$sheetState = c24154n4;
            this.$onDismissRequest = interfaceC21222a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC4052G interfaceC4052G, C24154n4 c24154n4, InterfaceC21222a interfaceC21222a) {
            C4101g.m6221c(interfaceC4052G, null, null, new PrivacySplashKt$PrivacySplashDialog$1$1$1$1(c24154n4, interfaceC21222a, null), 3);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            interfaceC25604n.mo31810P(-1746271574);
            boolean zMo31797C = interfaceC25604n.mo31797C(this.$scope) | interfaceC25604n.mo31809O(this.$sheetState) | interfaceC25604n.mo31809O(this.$onDismissRequest);
            final InterfaceC4052G interfaceC4052G = this.$scope;
            final C24154n4 c24154n4 = this.$sheetState;
            final InterfaceC21222a<Unit> interfaceC21222a = this.$onDismissRequest;
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21222a() { // from class: com.apple.applemediaservices.onboardingkit.p
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return PrivacySplashKt.C156891.invoke$lambda$1$lambda$0(interfaceC4052G, c24154n4, interfaceC21222a);
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC25604n.mo31804J();
            PrivacyBottomSheetTopBarKt.PrivacyBottomSheetTopBar((InterfaceC21222a) objMo31795A, interfaceC25604n, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Content(final InterfaceC5512A interfaceC5512A, final PrivacyBundle privacyBundle, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1418632512);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC5512A) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(privacyBundle) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM4850c = C3018i1.m4850c(interfaceC5512A.mo8121a(1.0f, true), C3018i1.m4849b(c25613qMo31819i), true, true);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4850c, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            PrivacySplashContentKt.PrivacySplashContent(C5550O0.m8150h(aVar, OnBoardingKitTheme.INSTANCE.getConstants(c25613qMo31819i, 6).m32487getHorizontalMarginsD9Ej5fM(), 0.0f, 2), privacyBundle, c25613qMo31819i, i11 & 112, 0);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.applemediaservices.onboardingkit.m
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    PrivacyBundle privacyBundle2 = privacyBundle;
                    int i12 = i10;
                    return PrivacySplashKt.Content$lambda$2(interfaceC5512A, privacyBundle2, i12, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$2(InterfaceC5512A interfaceC5512A, PrivacyBundle privacyBundle, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        Content(interfaceC5512A, privacyBundle, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    private static final void PreviewDialogSplash(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-240817150);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            OnBoardingKitThemeKt.PreviewOnboardingKitTheme(null, null, ComposableSingletons$PrivacySplashKt.INSTANCE.getLambda$2031317529$onboardingkit_ui_tvRelease(), c25613qMo31819i, C13449BR.showDescription, 3);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.applemediaservices.onboardingkit.o
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return PrivacySplashKt.PreviewDialogSplash$lambda$3(i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewDialogSplash$lambda$3(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        PreviewDialogSplash(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    public static final void PrivacySplashDialog(final PrivacyBundle privacyBundle, C24154n4 c24154n4, InterfaceC21222a<Unit> onDismissRequest, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        final InterfaceC21222a<Unit> interfaceC21222a;
        final C24154n4 c24154n5;
        C19981l.m26525g(privacyBundle, "privacyBundle");
        C19981l.m26525g(onDismissRequest, "onDismissRequest");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-475163966);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(privacyBundle) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= ((i11 & 2) == 0 && c25613qMo31819i.mo31809O(c24154n4)) ? 32 : 16;
        }
        if ((4 & i11) != 0) {
            i12 |= C13449BR.showDescription;
        } else if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onDismissRequest) ? 256 : 128;
        }
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a = onDismissRequest;
            c24154n5 = c24154n4;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
            } else if ((i11 & 2) != 0) {
                c24154n4 = C23958N2.m30308f(true, c25613qMo31819i, 6, 2);
                i12 &= -113;
            }
            C24154n4 c24154n6 = c24154n4;
            c25613qMo31819i.m31918Z();
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                C25549S c25549s = C25555V.f87862a;
                objMo31795A = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            PrivacyModalBottomSheetKt.PrivacyModalBottomSheet(onDismissRequest, C1853i.m3073c(1407959935, true, new C156891((InterfaceC4052G) objMo31795A, c24154n6, onDismissRequest), c25613qMo31819i), c24154n6, C1853i.m3073c(-1789747567, true, new InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.applemediaservices.onboardingkit.PrivacySplashKt.PrivacySplashDialog.2
                @Override // p803oi.InterfaceC21238q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC5512A, interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC5512A PrivacyModalBottomSheet, InterfaceC25604n interfaceC25604n2, int i13) {
                    C19981l.m26525g(PrivacyModalBottomSheet, "$this$PrivacyModalBottomSheet");
                    if ((i13 & 6) == 0) {
                        i13 |= interfaceC25604n2.mo31809O(PrivacyModalBottomSheet) ? 4 : 2;
                    }
                    if ((i13 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                    } else {
                        PrivacySplashKt.Content(PrivacyModalBottomSheet, privacyBundle, interfaceC25604n2, i13 & 14);
                    }
                }
            }, c25613qMo31819i), c25613qMo31819i, ((i12 >> 6) & 14) | 3120 | ((i12 << 3) & 896), 0);
            interfaceC21222a = onDismissRequest;
            c24154n5 = c24154n6;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.applemediaservices.onboardingkit.n
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    PrivacyBundle privacyBundle2 = privacyBundle;
                    InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
                    int i13 = i10;
                    int i14 = i11;
                    return PrivacySplashKt.PrivacySplashDialog$lambda$0(privacyBundle2, c24154n5, interfaceC21222a2, i13, i14, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacySplashDialog$lambda$0(PrivacyBundle privacyBundle, C24154n4 c24154n4, InterfaceC21222a interfaceC21222a, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        PrivacySplashDialog(privacyBundle, c24154n4, interfaceC21222a, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }
}
