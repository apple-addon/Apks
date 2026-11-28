package com.apple.applemediaservices.onboardingkit.theme;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.applemediaservices.onboardingkit.p587ui.C15708R;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitThemeKt;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography;
import com.google.android.exoplayer2.C16311C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21237p;
import p984z0.C25520F;
import p984z0.C25545P0;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a7\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\r\u001a1\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;", "colorScheme", "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;", "typography", "", "isTablet", "Lkotlin/Function0;", "", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "OnBoardingKitTheme", "(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;ZLoi/p;Lz0/n;II)V", "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;", "constants", "(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;Loi/p;Lz0/n;I)V", "PreviewOnboardingKitTheme", "(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Loi/p;Lz0/n;II)V", "onboardingkit-ui_tvRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class OnBoardingKitThemeKt {
    public static final void OnBoardingKitTheme(final OnBoardingKitColorScheme colorScheme, final OnBoardingKitTypography typography, boolean z10, final InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> content, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        boolean z11;
        final boolean z12;
        C19981l.m26525g(colorScheme, "colorScheme");
        C19981l.m26525g(typography, "typography");
        C19981l.m26525g(content, "content");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1982593855);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(colorScheme) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(typography) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            if ((i11 & 4) == 0) {
                z11 = z10;
                int i13 = c25613qMo31819i.mo31813c(z11) ? 256 : 128;
                i12 |= i13;
            } else {
                z11 = z10;
            }
            i12 |= i13;
        } else {
            z11 = z10;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31797C(content) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            z12 = z11;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
            } else if ((i11 & 4) != 0) {
                z11 = ((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getResources().getBoolean(C15708R.bool.isTabletLayout);
                i12 &= -897;
            }
            boolean z13 = z11;
            c25613qMo31819i.m31918Z();
            OnBoardingKitTheme(colorScheme, typography, OnBoardingKitConstants.INSTANCE.m32489invokeZUYZQmM(z13, 0.0f, 0.0f, null, null, null, c25613qMo31819i, ((i12 >> 6) & 14) | 1572864, 62), content, c25613qMo31819i, i12 & 7294);
            z12 = z13;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: zc.b
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    OnBoardingKitColorScheme onBoardingKitColorScheme = colorScheme;
                    OnBoardingKitTypography onBoardingKitTypography = typography;
                    InterfaceC21237p interfaceC21237p = content;
                    int i14 = i10;
                    int i15 = i11;
                    return OnBoardingKitThemeKt.OnBoardingKitTheme$lambda$0(onBoardingKitColorScheme, onBoardingKitTypography, z12, interfaceC21237p, i14, i15, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnBoardingKitTheme$lambda$0(OnBoardingKitColorScheme onBoardingKitColorScheme, OnBoardingKitTypography onBoardingKitTypography, boolean z10, InterfaceC21237p interfaceC21237p, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        OnBoardingKitTheme(onBoardingKitColorScheme, onBoardingKitTypography, z10, interfaceC21237p, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnBoardingKitTheme$lambda$1(OnBoardingKitColorScheme onBoardingKitColorScheme, OnBoardingKitTypography onBoardingKitTypography, OnBoardingKitConstants onBoardingKitConstants, InterfaceC21237p interfaceC21237p, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        OnBoardingKitTheme(onBoardingKitColorScheme, onBoardingKitTypography, onBoardingKitConstants, interfaceC21237p, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    public static final void PreviewOnboardingKitTheme(OnBoardingKitColorScheme onBoardingKitColorScheme, OnBoardingKitTypography onBoardingKitTypography, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> content, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        final InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p;
        final OnBoardingKitColorScheme onBoardingKitColorScheme2;
        final OnBoardingKitTypography onBoardingKitTypography2;
        C19981l.m26525g(content, "content");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1758012087);
        if ((i10 & 6) == 0) {
            i12 = (((i11 & 1) == 0 && c25613qMo31819i.mo31809O(onBoardingKitColorScheme)) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= ((i11 & 2) == 0 && c25613qMo31819i.mo31809O(onBoardingKitTypography)) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= C13449BR.showDescription;
        } else if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(content) ? 256 : 128;
        }
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21237p = content;
            onBoardingKitTypography2 = onBoardingKitTypography;
            onBoardingKitColorScheme2 = onBoardingKitColorScheme;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                if ((i11 & 1) != 0) {
                    onBoardingKitColorScheme = OnBoardingKitColorScheme.INSTANCE.preview$onboardingkit_ui_tvRelease(c25613qMo31819i, 6);
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    onBoardingKitTypography = OnBoardingKitTypography.INSTANCE.preview$onboardingkit_ui_tvRelease(c25613qMo31819i, 6);
                    i12 &= -113;
                }
            } else {
                c25613qMo31819i.mo31803I();
                if ((i11 & 1) != 0) {
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
            }
            OnBoardingKitColorScheme onBoardingKitColorScheme3 = onBoardingKitColorScheme;
            OnBoardingKitTypography onBoardingKitTypography3 = onBoardingKitTypography;
            c25613qMo31819i.m31918Z();
            OnBoardingKitTheme(onBoardingKitColorScheme3, onBoardingKitTypography3, false, content, c25613qMo31819i, (i12 & 126) | ((i12 << 3) & 7168), 4);
            interfaceC21237p = content;
            onBoardingKitColorScheme2 = onBoardingKitColorScheme3;
            onBoardingKitTypography2 = onBoardingKitTypography3;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: zc.a
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    InterfaceC21237p interfaceC21237p2 = interfaceC21237p;
                    int i13 = i10;
                    int i14 = i11;
                    return OnBoardingKitThemeKt.PreviewOnboardingKitTheme$lambda$2(onBoardingKitColorScheme2, onBoardingKitTypography2, interfaceC21237p2, i13, i14, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewOnboardingKitTheme$lambda$2(OnBoardingKitColorScheme onBoardingKitColorScheme, OnBoardingKitTypography onBoardingKitTypography, InterfaceC21237p interfaceC21237p, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        PreviewOnboardingKitTheme(onBoardingKitColorScheme, onBoardingKitTypography, interfaceC21237p, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    public static final void OnBoardingKitTheme(final OnBoardingKitColorScheme colorScheme, final OnBoardingKitTypography typography, final OnBoardingKitConstants constants, final InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> content, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C19981l.m26525g(colorScheme, "colorScheme");
        C19981l.m26525g(typography, "typography");
        C19981l.m26525g(constants, "constants");
        C19981l.m26525g(content, "content");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-70931157);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(colorScheme) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(typography) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(constants) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(content) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C25520F.m31682b(new C25545P0[]{OnBoardingKitTypographyKt.getLocalOnBoardingKitTypography().mo31680b(typography), OnBoardingKitColorSchemeKt.getLocalOnBoardingKitColorScheme().mo31680b(colorScheme), OnBoardingKitConstantsKt.getLocalOnBoardingKitConstants().mo31680b(constants)}, content, c25613qMo31819i, ((i11 >> 6) & 112) | 8);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: zc.c
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return OnBoardingKitThemeKt.OnBoardingKitTheme$lambda$1(colorScheme, typography, constants, content, i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }
}
