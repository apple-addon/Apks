package com.apple.applemediaservices.onboardingkit;

import com.apple.android.music.collection.mediaapi.fragment.C10944W0;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitThemeKt;
import com.google.android.exoplayer2.C16311C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p192J0.C2434b;
import p234L0.C3411d;
import p294O0.InterfaceC4280i;
import p429Ua.C6695U;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aE\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a1\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\fH\u0007¢\u0006\u0004\b\n\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m26487d2 = {"LO0/i;", "modifier", "Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;", "privacyBundle", "", "showSplash", "Lkotlin/Function0;", "", "onClick", "onDismiss", "PrivacyLinkWithDialog", "(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;ZLoi/a;Loi/a;Lz0/n;II)V", "Lz0/t0;", "showDialog", "(LO0/i;Lcom/apple/applemediaservices/onboardingkit/PrivacyBundle;Lz0/t0;Lz0/n;II)V", "PrivacyLinkPreview", "(Lz0/n;I)V", "onboardingkit-ui_tvRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PrivacyLinkWithModalKt {
    private static final void PrivacyLinkPreview(InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1469508163);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            OnBoardingKitThemeKt.PreviewOnboardingKitTheme(null, null, ComposableSingletons$PrivacyLinkWithModalKt.INSTANCE.getLambda$983024410$onboardingkit_ui_tvRelease(), c25613qMo31819i, C13449BR.showDescription, 3);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.applemediaservices.onboardingkit.h
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return PrivacyLinkWithModalKt.PrivacyLinkPreview$lambda$8(i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyLinkPreview$lambda$8(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        PrivacyLinkPreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    public static final void PrivacyLinkWithDialog(InterfaceC4280i interfaceC4280i, final PrivacyBundle privacyBundle, final boolean z10, final InterfaceC21222a<Unit> onClick, final InterfaceC21222a<Unit> onDismiss, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        final InterfaceC4280i interfaceC4280i2;
        C19981l.m26525g(privacyBundle, "privacyBundle");
        C19981l.m26525g(onClick, "onClick");
        C19981l.m26525g(onDismiss, "onDismiss");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1110209944);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(privacyBundle) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= C13449BR.showDescription;
        } else if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31813c(z10) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onClick) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onDismiss) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i14 = i12;
        if ((i14 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
        } else {
            InterfaceC4280i interfaceC4280i3 = i13 != 0 ? InterfaceC4280i.a.f14547a : interfaceC4280i;
            int i15 = i14 >> 3;
            int i16 = i15 & 14;
            PrivacyLinkKt.PrivacyLink(privacyBundle, interfaceC4280i3, onClick, c25613qMo31819i, (i15 & 896) | ((i14 << 3) & 112) | i16, 0);
            InterfaceC4280i interfaceC4280i4 = interfaceC4280i3;
            if (z10) {
                PrivacySplashKt.PrivacySplashDialog(privacyBundle, null, onDismiss, c25613qMo31819i, i16 | ((i14 >> 6) & 896), 2);
            }
            interfaceC4280i2 = interfaceC4280i4;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.applemediaservices.onboardingkit.g
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    PrivacyBundle privacyBundle2 = privacyBundle;
                    InterfaceC21222a interfaceC21222a = onClick;
                    InterfaceC21222a interfaceC21222a2 = onDismiss;
                    int i17 = i10;
                    int i18 = i11;
                    return PrivacyLinkWithModalKt.PrivacyLinkWithDialog$lambda$0(interfaceC4280i2, privacyBundle2, z10, interfaceC21222a, interfaceC21222a2, i17, i18, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyLinkWithDialog$lambda$0(InterfaceC4280i interfaceC4280i, PrivacyBundle privacyBundle, boolean z10, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        PrivacyLinkWithDialog(interfaceC4280i, privacyBundle, z10, interfaceC21222a, interfaceC21222a2, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC25623t0 PrivacyLinkWithDialog$lambda$2$lambda$1() {
        return C0558f.m1093h(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyLinkWithDialog$lambda$4$lambda$3(InterfaceC25623t0 interfaceC25623t0) {
        interfaceC25623t0.setValue(Boolean.TRUE);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyLinkWithDialog$lambda$6$lambda$5(InterfaceC25623t0 interfaceC25623t0) {
        interfaceC25623t0.setValue(Boolean.FALSE);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PrivacyLinkWithDialog$lambda$7(InterfaceC4280i interfaceC4280i, PrivacyBundle privacyBundle, InterfaceC25623t0 interfaceC25623t0, int i10, int i11, InterfaceC25604n interfaceC25604n, int i12) {
        PrivacyLinkWithDialog(interfaceC4280i, privacyBundle, interfaceC25623t0, interfaceC25604n, C13017o.m16738m(i10 | 1), i11);
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:80:0x0113  */
    public static final void PrivacyLinkWithDialog(InterfaceC4280i interfaceC4280i, final PrivacyBundle privacyBundle, InterfaceC25623t0<Boolean> interfaceC25623t0, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        final InterfaceC25623t0<Boolean> interfaceC25623t1;
        InterfaceC4280i interfaceC4280i2;
        InterfaceC25623t0<Boolean> interfaceC25623t2;
        int i13;
        boolean z10;
        boolean z11;
        Object objMo31795A;
        Object objMo31795A2;
        final InterfaceC4280i interfaceC4280i3;
        C19981l.m26525g(privacyBundle, "privacyBundle");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(68574395);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(privacyBundle) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            if ((i11 & 4) == 0) {
                interfaceC25623t1 = interfaceC25623t0;
                int i15 = c25613qMo31819i.mo31809O(interfaceC25623t1) ? 256 : 128;
                i12 |= i15;
            } else {
                interfaceC25623t1 = interfaceC25623t0;
            }
            i12 |= i15;
        } else {
            interfaceC25623t1 = interfaceC25623t0;
        }
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i3 = interfaceC4280i;
        } else {
            c25613qMo31819i.m31941z0();
            int i16 = i10 & 1;
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (i16 != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
            } else {
                if (i14 != 0) {
                    interfaceC4280i = InterfaceC4280i.a.f14547a;
                }
                if ((i11 & 4) != 0) {
                    Object[] objArr = new Object[0];
                    c25613qMo31819i.mo31810P(1849434622);
                    Object objMo31795A3 = c25613qMo31819i.mo31795A();
                    if (objMo31795A3 == c26305a) {
                        objMo31795A3 = new C2434b(2);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC25623t0<Boolean> interfaceC25623t3 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A3, c25613qMo31819i, 48);
                    i12 &= -897;
                    interfaceC4280i2 = interfaceC4280i;
                    interfaceC25623t2 = interfaceC25623t3;
                }
                c25613qMo31819i.m31918Z();
                boolean zBooleanValue = interfaceC25623t2.getValue().booleanValue();
                c25613qMo31819i.mo31810P(5004770);
                i13 = (i12 & 896) ^ C13449BR.showDescription;
                z10 = true;
                z11 = (i13 <= 256 && c25613qMo31819i.mo31809O(interfaceC25623t2)) || (i12 & C13449BR.showDescription) == 256;
                objMo31795A = c25613qMo31819i.mo31795A();
                if (!z11 || objMo31795A == c26305a) {
                    objMo31795A = new C6695U(interfaceC25623t2, 1);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(5004770);
                if ((i13 > 256 || !c25613qMo31819i.mo31809O(interfaceC25623t2)) && (i12 & C13449BR.showDescription) != 256) {
                }
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (!z10 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C10944W0(interfaceC25623t2, 1);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                PrivacyLinkWithDialog(interfaceC4280i2, privacyBundle, zBooleanValue, interfaceC21222a, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, i12 & 126, 0);
                interfaceC25623t1 = interfaceC25623t2;
                interfaceC4280i3 = interfaceC4280i2;
            }
            interfaceC4280i2 = interfaceC4280i;
            interfaceC25623t2 = interfaceC25623t1;
            c25613qMo31819i.m31918Z();
            boolean zBooleanValue2 = interfaceC25623t2.getValue().booleanValue();
            c25613qMo31819i.mo31810P(5004770);
            i13 = (i12 & 896) ^ C13449BR.showDescription;
            z10 = true;
            if (i13 <= 256) {
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            if (!z11) {
                objMo31795A = new C6695U(interfaceC25623t2, 1);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C6695U(interfaceC25623t2, 1);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(5004770);
            z10 = i13 > 256 ? false : false;
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (!z10) {
                objMo31795A2 = new C10944W0(interfaceC25623t2, 1);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new C10944W0(interfaceC25623t2, 1);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            PrivacyLinkWithDialog(interfaceC4280i2, privacyBundle, zBooleanValue2, interfaceC21222a2, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, i12 & 126, 0);
            interfaceC25623t1 = interfaceC25623t2;
            interfaceC4280i3 = interfaceC4280i2;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.applemediaservices.onboardingkit.f
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    PrivacyBundle privacyBundle2 = privacyBundle;
                    int i17 = i10;
                    int i18 = i11;
                    return PrivacyLinkWithModalKt.PrivacyLinkWithDialog$lambda$7(interfaceC4280i3, privacyBundle2, interfaceC25623t1, i17, i18, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }
}
