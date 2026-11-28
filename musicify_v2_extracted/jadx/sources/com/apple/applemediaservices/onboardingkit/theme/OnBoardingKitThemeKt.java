package com.apple.applemediaservices.onboardingkit.theme;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitThemeKt;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTypography;
import com.apple.applemediaservices.onboardingkit.ui.R;
import com.google.android.exoplayer2.C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p506z0.C6994q;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.P0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a7\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\r\u001a1\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;", "colorScheme", "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;", "typography", "", "isTablet", "Lkotlin/Function0;", "", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "OnBoardingKitTheme", "(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;ZLoi/p;Lz0/n;II)V", "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;", "constants", "(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitConstants;Loi/p;Lz0/n;I)V", "PreviewOnboardingKitTheme", "(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;Loi/p;Lz0/n;II)V", "onboardingkit-ui_tvRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OnBoardingKitThemeKt {
    public static final void OnBoardingKitTheme(final OnBoardingKitColorScheme colorScheme, final OnBoardingKitTypography typography, boolean z10, final p<? super InterfaceC6988n, ? super Integer, Unit> content, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        boolean z11;
        final boolean z12;
        l.g(colorScheme, "colorScheme");
        l.g(typography, "typography");
        l.g(content, "content");
        C6994q c6994qI = interfaceC6988n.i(-1982593855);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(colorScheme) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(typography) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            if ((i11 & 4) == 0) {
                z11 = z10;
                int i13 = c6994qI.c(z11) ? 256 : 128;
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
            i12 |= c6994qI.C(content) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            z12 = z11;
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
            } else if ((i11 & 4) != 0) {
                z11 = ((Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b)).getResources().getBoolean(R.bool.isTabletLayout);
                i12 &= -897;
            }
            boolean z13 = z11;
            c6994qI.Z();
            OnBoardingKitTheme(colorScheme, typography, OnBoardingKitConstants.INSTANCE.m184invokeZUYZQmM(z13, 0.0f, 0.0f, null, null, null, c6994qI, ((i12 >> 6) & 14) | 1572864, 62), content, c6994qI, i12 & 7294);
            z12 = z13;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: zc.b
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    OnBoardingKitColorScheme onBoardingKitColorScheme = colorScheme;
                    OnBoardingKitTypography onBoardingKitTypography = typography;
                    p pVar = content;
                    int i14 = i10;
                    int i15 = i11;
                    return OnBoardingKitThemeKt.OnBoardingKitTheme$lambda$0(onBoardingKitColorScheme, onBoardingKitTypography, z12, pVar, i14, i15, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnBoardingKitTheme$lambda$0(OnBoardingKitColorScheme onBoardingKitColorScheme, OnBoardingKitTypography onBoardingKitTypography, boolean z10, p pVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        OnBoardingKitTheme(onBoardingKitColorScheme, onBoardingKitTypography, z10, pVar, interfaceC6988n, o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OnBoardingKitTheme$lambda$1(OnBoardingKitColorScheme onBoardingKitColorScheme, OnBoardingKitTypography onBoardingKitTypography, OnBoardingKitConstants onBoardingKitConstants, p pVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        OnBoardingKitTheme(onBoardingKitColorScheme, onBoardingKitTypography, onBoardingKitConstants, pVar, interfaceC6988n, o.m(i10 | 1));
        return Unit.f62964a;
    }

    public static final void PreviewOnboardingKitTheme(OnBoardingKitColorScheme onBoardingKitColorScheme, OnBoardingKitTypography onBoardingKitTypography, p<? super InterfaceC6988n, ? super Integer, Unit> content, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        final p<? super InterfaceC6988n, ? super Integer, Unit> pVar;
        final OnBoardingKitColorScheme onBoardingKitColorScheme2;
        final OnBoardingKitTypography onBoardingKitTypography2;
        l.g(content, "content");
        C6994q c6994qI = interfaceC6988n.i(-1758012087);
        if ((i10 & 6) == 0) {
            i12 = (((i11 & 1) == 0 && c6994qI.O(onBoardingKitColorScheme)) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= ((i11 & 2) == 0 && c6994qI.O(onBoardingKitTypography)) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= BR.showDescription;
        } else if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(content) ? 256 : 128;
        }
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            pVar = content;
            onBoardingKitTypography2 = onBoardingKitTypography;
            onBoardingKitColorScheme2 = onBoardingKitColorScheme;
        } else {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                if ((i11 & 1) != 0) {
                    onBoardingKitColorScheme = OnBoardingKitColorScheme.INSTANCE.preview$onboardingkit_ui_tvRelease(c6994qI, 6);
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    onBoardingKitTypography = OnBoardingKitTypography.INSTANCE.preview$onboardingkit_ui_tvRelease(c6994qI, 6);
                    i12 &= -113;
                }
            } else {
                c6994qI.I();
                if ((i11 & 1) != 0) {
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
            }
            OnBoardingKitColorScheme onBoardingKitColorScheme3 = onBoardingKitColorScheme;
            OnBoardingKitTypography onBoardingKitTypography3 = onBoardingKitTypography;
            c6994qI.Z();
            OnBoardingKitTheme(onBoardingKitColorScheme3, onBoardingKitTypography3, false, content, c6994qI, (i12 & 126) | ((i12 << 3) & 7168), 4);
            pVar = content;
            onBoardingKitColorScheme2 = onBoardingKitColorScheme3;
            onBoardingKitTypography2 = onBoardingKitTypography3;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: zc.a
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    p pVar2 = pVar;
                    int i13 = i10;
                    int i14 = i11;
                    return OnBoardingKitThemeKt.PreviewOnboardingKitTheme$lambda$2(onBoardingKitColorScheme2, onBoardingKitTypography2, pVar2, i13, i14, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewOnboardingKitTheme$lambda$2(OnBoardingKitColorScheme onBoardingKitColorScheme, OnBoardingKitTypography onBoardingKitTypography, p pVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        PreviewOnboardingKitTheme(onBoardingKitColorScheme, onBoardingKitTypography, pVar, interfaceC6988n, o.m(i10 | 1), i11);
        return Unit.f62964a;
    }

    public static final void OnBoardingKitTheme(final OnBoardingKitColorScheme colorScheme, final OnBoardingKitTypography typography, final OnBoardingKitConstants constants, final p<? super InterfaceC6988n, ? super Integer, Unit> content, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        l.g(colorScheme, "colorScheme");
        l.g(typography, "typography");
        l.g(constants, "constants");
        l.g(content, "content");
        C6994q c6994qI = interfaceC6988n.i(-70931157);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(colorScheme) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(typography) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(constants) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(content) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            F.b(new P0[]{OnBoardingKitTypographyKt.getLocalOnBoardingKitTypography().b(typography), OnBoardingKitColorSchemeKt.getLocalOnBoardingKitColorScheme().b(colorScheme), OnBoardingKitConstantsKt.getLocalOnBoardingKitConstants().b(constants)}, content, c6994qI, ((i11 >> 6) & 112) | 8);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: zc.c
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return OnBoardingKitThemeKt.OnBoardingKitTheme$lambda$1(colorScheme, typography, constants, content, i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }
}
