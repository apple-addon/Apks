package com.apple.mediaservices.amsuikit.pageview.controls;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsuikit.p588ui.components.AutoSizeTextKt;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p377S.InterfaceC5512A;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a%\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\t\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000b\u0010\n\"\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m26487d2 = {"LS/A;", "", MimeTypes.BASE_TYPE_TEXT, "LK1/h;", TtmlNode.ATTR_TTS_TEXT_ALIGN, "", "UpsellInformationLockupTitle-8iNrtrE", "(LS/A;Ljava/lang/String;ILz0/n;II)V", "UpsellInformationLockupTitle", "UpsellInformationLockupTitlePreview", "(Lz0/n;I)V", "UpsellInformationLockupLongTitlePreview", "", "LONG_TITLE_FONT_SCALE", "F", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UpsellInformationLockupKt {
    private static final float LONG_TITLE_FONT_SCALE = 0.77f;

    private static final void UpsellInformationLockupLongTitlePreview(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-994860186);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$UpsellInformationLockupKt.INSTANCE.m32678getLambda$1644546006$AMSUIKit_release(), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C16020j(i10, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpsellInformationLockupLongTitlePreview$lambda$2(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        UpsellInformationLockupLongTitlePreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: UpsellInformationLockupTitle-8iNrtrE, reason: not valid java name */
    public static final void m32680UpsellInformationLockupTitle8iNrtrE(final InterfaceC5512A UpsellInformationLockupTitle, final String text, int i10, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        int i13;
        int i14;
        int i15;
        final int i16;
        C19981l.m26525g(UpsellInformationLockupTitle, "$this$UpsellInformationLockupTitle");
        C19981l.m26525g(text, "text");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1738776939);
        if ((i12 & 1) != 0) {
            i13 = i11 | 48;
        } else if ((i11 & 48) == 0) {
            i13 = (c25613qMo31819i.mo31809O(text) ? 32 : 16) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            if ((i12 & 2) == 0) {
                i14 = i10;
                int i17 = c25613qMo31819i.mo31815e(i14) ? 256 : 128;
                i13 |= i17;
            } else {
                i14 = i10;
            }
            i13 |= i17;
        } else {
            i14 = i10;
        }
        if ((i13 & C13449BR.footerAction) == 144 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            i16 = i14;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i11 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                if ((i12 & 2) != 0) {
                    i13 &= -897;
                    i15 = 3;
                }
                c25613qMo31819i.m31918Z();
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                C0953M.m1662c(C5589f1.m8195f(aVar, 29), c25613qMo31819i);
                AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                AutoSizeTextKt.m32724AutoSizeTextXh_q3k0(text, C25665X.m31994a(aMSUIKitTheme.getTypography(c25613qMo31819i, 6).getTitle1Emph(), 0L, 0L, null, null, 0L, null, i15, 0L, null, null, 0, 16744447), LONG_TITLE_FONT_SCALE, 2, C5589f1.m8194e(aVar, 1.0f), null, aMSUIKitTheme.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), c25613qMo31819i, ((i13 >> 3) & 14) | 28032, 32);
                C0953M.m1662c(C5589f1.m8195f(aVar, 15), c25613qMo31819i);
                i16 = i15;
            } else {
                c25613qMo31819i.mo31803I();
                if ((i12 & 2) != 0) {
                    i13 &= -897;
                }
            }
            i15 = i14;
            c25613qMo31819i.m31918Z();
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            C0953M.m1662c(C5589f1.m8195f(aVar2, 29), c25613qMo31819i);
            AMSUIKitTheme aMSUIKitTheme2 = AMSUIKitTheme.INSTANCE;
            AutoSizeTextKt.m32724AutoSizeTextXh_q3k0(text, C25665X.m31994a(aMSUIKitTheme2.getTypography(c25613qMo31819i, 6).getTitle1Emph(), 0L, 0L, null, null, 0L, null, i15, 0L, null, null, 0, 16744447), LONG_TITLE_FONT_SCALE, 2, C5589f1.m8194e(aVar2, 1.0f), null, aMSUIKitTheme2.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), c25613qMo31819i, ((i13 >> 3) & 14) | 28032, 32);
            C0953M.m1662c(C5589f1.m8195f(aVar2, 15), c25613qMo31819i);
            i16 = i15;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.i
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    InterfaceC5512A interfaceC5512A = UpsellInformationLockupTitle;
                    String str = text;
                    int i18 = i11;
                    int i19 = i12;
                    return UpsellInformationLockupKt.UpsellInformationLockupTitle_8iNrtrE$lambda$0(interfaceC5512A, str, i16, i18, i19, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    private static final void UpsellInformationLockupTitlePreview(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1740077826);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$UpsellInformationLockupKt.INSTANCE.m32679getLambda$403762746$AMSUIKit_release(), c25613qMo31819i, 12582912, 127);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C16021k(i10, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpsellInformationLockupTitlePreview$lambda$1(int i10, InterfaceC25604n interfaceC25604n, int i11) {
        UpsellInformationLockupTitlePreview(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpsellInformationLockupTitle_8iNrtrE$lambda$0(InterfaceC5512A interfaceC5512A, String str, int i10, int i11, int i12, InterfaceC25604n interfaceC25604n, int i13) {
        m32680UpsellInformationLockupTitle8iNrtrE(interfaceC5512A, str, i10, interfaceC25604n, C13017o.m16738m(i11 | 1), i12);
        return Unit.f64582a;
    }
}
