package com.apple.applemediaservices.onboardingkit;

import android.content.res.Configuration;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme;
import com.google.android.exoplayer2.C16311C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p135G5.C1548d;
import p151H0.C1853i;
import p195J3.C2444A;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.C5646y1;
import p377S.InterfaceC5512A;
import p438V0.InterfaceC6991f0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p920w0.C23958N2;
import p920w0.C24154n4;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\t\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m26487d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "topBar", "Lw0/n4;", "sheetState", "Lkotlin/Function1;", "LS/A;", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "PrivacyModalBottomSheet", "(Loi/a;Loi/p;Lw0/n4;Loi/q;Lz0/n;II)V", "onboardingkit-ui_tvRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PrivacyModalBottomSheetKt {
    public static final void PrivacyModalBottomSheet(final InterfaceC21222a<Unit> onDismissRequest, final InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> topBar, C24154n4 c24154n4, final InterfaceC21238q<? super InterfaceC5512A, ? super InterfaceC25604n, ? super Integer, Unit> content, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        C24154n4 c24154n4M30308f;
        InterfaceC4280i interfaceC4280iM8206q;
        C19981l.m26525g(onDismissRequest, "onDismissRequest");
        C19981l.m26525g(topBar, "topBar");
        C19981l.m26525g(content, "content");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1095023761);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(onDismissRequest) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(topBar) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            if ((i11 & 4) == 0) {
                c24154n4M30308f = c24154n4;
                int i13 = c25613qMo31819i.mo31809O(c24154n4M30308f) ? 256 : 128;
                i12 |= i13;
            } else {
                c24154n4M30308f = c24154n4;
            }
            i12 |= i13;
        } else {
            c24154n4M30308f = c24154n4;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31797C(content) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
            } else if ((i11 & 4) != 0) {
                c24154n4M30308f = C23958N2.m30308f(true, c25613qMo31819i, 6, 2);
                i12 &= -897;
            }
            c25613qMo31819i.m31918Z();
            OnBoardingKitTheme onBoardingKitTheme = OnBoardingKitTheme.INSTANCE;
            OnBoardingKitConstants.TabletMode tabletMode = onBoardingKitTheme.getConstants(c25613qMo31819i, 6).getTabletMode();
            boolean zM26521c = C19981l.m26521c(tabletMode, OnBoardingKitConstants.TabletMode.NotTablet.INSTANCE);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            if (zM26521c) {
                c25613qMo31819i.mo31810P(1576690506);
                interfaceC4280iM8206q = C5646y1.m8249c(aVar, onBoardingKitTheme.getConstants(c25613qMo31819i, 6).getWindowInsets());
                c25613qMo31819i.m31917Y(false);
            } else {
                if (!(tabletMode instanceof OnBoardingKitConstants.TabletMode.Tablet)) {
                    throw C2444A.m3845a(50858201, c25613qMo31819i, false);
                }
                c25613qMo31819i.mo31810P(1576874925);
                OnBoardingKitConstants.TabletMode.Tablet tablet = (OnBoardingKitConstants.TabletMode.Tablet) tabletMode;
                interfaceC4280iM8206q = C5589f1.m8206q(C5550O0.m8150h(C5646y1.m8249c(aVar, onBoardingKitTheme.getConstants(c25613qMo31819i, 6).getWindowInsets()), 0.0f, Math.max((((Configuration) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).screenHeightDp - tablet.getDialogSize().m32497getMaxHeightD9Ej5fM()) / 2, tablet.getDialogSize().m32500getMinVerticalPaddingD9Ej5fM()), 1), tablet.getDialogSize().m32501getMinWidthD9Ej5fM(), tablet.getDialogSize().m32499getMinHeightD9Ej5fM(), tablet.getDialogSize().m32498getMaxWidthD9Ej5fM(), tablet.getDialogSize().m32497getMaxHeightD9Ej5fM());
                c25613qMo31819i.m31917Y(false);
            }
            long secondarySystemBackground = onBoardingKitTheme.getColorScheme(c25613qMo31819i, 6).getSecondarySystemBackground();
            InterfaceC6991f0 dialogShape = onBoardingKitTheme.getConstants(c25613qMo31819i, 6).getDialogShape();
            c25613qMo31819i.mo31810P(5004770);
            boolean z10 = (i12 & 14) == 4;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C1548d(onDismissRequest, 5);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C23958N2.m30303a((InterfaceC21222a) objMo31795A, interfaceC4280iM8206q, c24154n4M30308f, 0.0f, false, dialogShape, secondarySystemBackground, 0L, 0.0f, 0L, ComposableSingletons$PrivacyModalBottomSheetKt.INSTANCE.m32475getLambda$875541306$onboardingkit_ui_tvRelease(), null, null, C1853i.m3073c(258476403, true, new InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.applemediaservices.onboardingkit.PrivacyModalBottomSheetKt.PrivacyModalBottomSheet.2
                @Override // p803oi.InterfaceC21238q
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC5512A, interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC5512A ModalBottomSheet, InterfaceC25604n interfaceC25604n2, int i14) {
                    C19981l.m26525g(ModalBottomSheet, "$this$ModalBottomSheet");
                    if ((i14 & 6) == 0) {
                        i14 |= interfaceC25604n2.mo31809O(ModalBottomSheet) ? 4 : 2;
                    }
                    if ((i14 & 19) == 18 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                    } else {
                        topBar.invoke(interfaceC25604n2, 0);
                        content.invoke(ModalBottomSheet, interfaceC25604n2, Integer.valueOf(i14 & 14));
                    }
                }
            }, c25613qMo31819i), c25613qMo31819i, i12 & 896, 3078, 7064);
        }
        final C24154n4 c24154n5 = c24154n4M30308f;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.applemediaservices.onboardingkit.i
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    InterfaceC21222a interfaceC21222a = onDismissRequest;
                    InterfaceC21237p interfaceC21237p = topBar;
                    InterfaceC21238q interfaceC21238q = content;
                    int i14 = i10;
                    int i15 = i11;
                    return PrivacyModalBottomSheetKt.PrivacyModalBottomSheet$lambda$2(interfaceC21222a, interfaceC21237p, c24154n5, interfaceC21238q, i14, i15, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyModalBottomSheet$lambda$1$lambda$0(InterfaceC21222a interfaceC21222a) {
        interfaceC21222a.invoke();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyModalBottomSheet$lambda$2(InterfaceC21222a interfaceC21222a, InterfaceC21237p interfaceC21237p, C24154n4 c24154n4, InterfaceC21238q interfaceC21238q, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        PrivacyModalBottomSheet(interfaceC21222a, interfaceC21237p, c24154n4, interfaceC21238q, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }
}
