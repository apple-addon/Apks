package com.apple.applemediaservices.onboardingkit;

import S.A;
import S.C2062f1;
import S.O0;
import S.y1;
import V0.f0;
import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitTheme;
import com.google.android.exoplayer2.C;
import kotlin.Metadata;
import kotlin.Unit;
import p308oi.q;
import p446w0.C6461n4;
import p446w0.N2;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\t\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "topBar", "Lw0/n4;", "sheetState", "Lkotlin/Function1;", "LS/A;", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "PrivacyModalBottomSheet", "(Loi/a;Loi/p;Lw0/n4;Loi/q;Lz0/n;II)V", "onboardingkit-ui_tvRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PrivacyModalBottomSheetKt {
    public static final void PrivacyModalBottomSheet(final p308oi.a<Unit> onDismissRequest, final p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> topBar, C6461n4 c6461n4, final q<? super A, ? super InterfaceC6988n, ? super Integer, Unit> content, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        C6461n4 c6461n4F;
        O0.i iVarQ;
        kotlin.jvm.internal.l.g(onDismissRequest, "onDismissRequest");
        kotlin.jvm.internal.l.g(topBar, "topBar");
        kotlin.jvm.internal.l.g(content, "content");
        C6994q c6994qI = interfaceC6988n.i(1095023761);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(onDismissRequest) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(topBar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            if ((i11 & 4) == 0) {
                c6461n4F = c6461n4;
                int i13 = c6994qI.O(c6461n4F) ? 256 : 128;
                i12 |= i13;
            } else {
                c6461n4F = c6461n4;
            }
            i12 |= i13;
        } else {
            c6461n4F = c6461n4;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= c6994qI.C(content) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
            } else if ((i11 & 4) != 0) {
                c6461n4F = N2.f(true, c6994qI, 6, 2);
                i12 &= -897;
            }
            c6994qI.Z();
            OnBoardingKitTheme onBoardingKitTheme = OnBoardingKitTheme.INSTANCE;
            OnBoardingKitConstants.TabletMode tabletMode = onBoardingKitTheme.getConstants(c6994qI, 6).getTabletMode();
            boolean zC = kotlin.jvm.internal.l.c(tabletMode, OnBoardingKitConstants.TabletMode.NotTablet.INSTANCE);
            O0.i.a aVar = O0.i.a.f14365a;
            if (zC) {
                c6994qI.P(1576690506);
                iVarQ = y1.c(aVar, onBoardingKitTheme.getConstants(c6994qI, 6).getWindowInsets());
                c6994qI.Y(false);
            } else {
                if (!(tabletMode instanceof OnBoardingKitConstants.TabletMode.Tablet)) {
                    throw J3.A.a(50858201, c6994qI, false);
                }
                c6994qI.P(1576874925);
                OnBoardingKitConstants.TabletMode.Tablet tablet = (OnBoardingKitConstants.TabletMode.Tablet) tabletMode;
                iVarQ = C2062f1.q(O0.h(y1.c(aVar, onBoardingKitTheme.getConstants(c6994qI, 6).getWindowInsets()), 0.0f, Math.max((((Configuration) c6994qI.y(AndroidCompositionLocals_androidKt.f29971a)).screenHeightDp - tablet.getDialogSize().m192getMaxHeightD9Ej5fM()) / 2, tablet.getDialogSize().m195getMinVerticalPaddingD9Ej5fM()), 1), tablet.getDialogSize().m196getMinWidthD9Ej5fM(), tablet.getDialogSize().m194getMinHeightD9Ej5fM(), tablet.getDialogSize().m193getMaxWidthD9Ej5fM(), tablet.getDialogSize().m192getMaxHeightD9Ej5fM());
                c6994qI.Y(false);
            }
            long secondarySystemBackground = onBoardingKitTheme.getColorScheme(c6994qI, 6).getSecondarySystemBackground();
            f0 dialogShape = onBoardingKitTheme.getConstants(c6994qI, 6).getDialogShape();
            c6994qI.P(5004770);
            boolean z10 = (i12 & 14) == 4;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new G5.d(onDismissRequest, 5);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            N2.a((p308oi.a) objA, iVarQ, c6461n4F, 0.0f, false, dialogShape, secondarySystemBackground, 0L, 0.0f, 0L, ComposableSingletons$PrivacyModalBottomSheetKt.INSTANCE.m170getLambda$875541306$onboardingkit_ui_tvRelease(), null, null, H0.i.c(258476403, true, new q<A, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.applemediaservices.onboardingkit.PrivacyModalBottomSheetKt.PrivacyModalBottomSheet.2
                @Override // p308oi.q
                public /* bridge */ /* synthetic */ Unit invoke(A a10, InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(a10, interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(A ModalBottomSheet, InterfaceC6988n interfaceC6988n2, int i14) {
                    kotlin.jvm.internal.l.g(ModalBottomSheet, "$this$ModalBottomSheet");
                    if ((i14 & 6) == 0) {
                        i14 |= interfaceC6988n2.O(ModalBottomSheet) ? 4 : 2;
                    }
                    if ((i14 & 19) == 18 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                    } else {
                        topBar.invoke(interfaceC6988n2, 0);
                        content.invoke(ModalBottomSheet, interfaceC6988n2, Integer.valueOf(i14 & 14));
                    }
                }
            }, c6994qI), c6994qI, i12 & 896, 3078, 7064);
        }
        final C6461n4 c6461n5 = c6461n4F;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.applemediaservices.onboardingkit.i
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    p308oi.a aVar2 = onDismissRequest;
                    p308oi.p pVar = topBar;
                    q qVar = content;
                    int i14 = i10;
                    int i15 = i11;
                    return PrivacyModalBottomSheetKt.PrivacyModalBottomSheet$lambda$2(aVar2, pVar, c6461n5, qVar, i14, i15, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyModalBottomSheet$lambda$1$lambda$0(p308oi.a aVar) {
        aVar.invoke();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyModalBottomSheet$lambda$2(p308oi.a aVar, p308oi.p pVar, C6461n4 c6461n4, q qVar, int i10, int i11, InterfaceC6988n interfaceC6988n, int i12) {
        PrivacyModalBottomSheet(aVar, pVar, c6461n4, qVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1), i11);
        return Unit.f62964a;
    }
}
