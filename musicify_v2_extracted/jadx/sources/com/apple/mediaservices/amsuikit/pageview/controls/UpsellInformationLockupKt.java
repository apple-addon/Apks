package com.apple.mediaservices.amsuikit.pageview.controls;

import E1.M;
import S.A;
import S.C2062f1;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsuikit.ui.components.AutoSizeTextKt;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a%\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\t\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000b\u0010\n\"\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LS/A;", "", MimeTypes.BASE_TYPE_TEXT, "LK1/h;", TtmlNode.ATTR_TTS_TEXT_ALIGN, "", "UpsellInformationLockupTitle-8iNrtrE", "(LS/A;Ljava/lang/String;ILz0/n;II)V", "UpsellInformationLockupTitle", "UpsellInformationLockupTitlePreview", "(Lz0/n;I)V", "UpsellInformationLockupLongTitlePreview", "", "LONG_TITLE_FONT_SCALE", "F", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UpsellInformationLockupKt {
    private static final float LONG_TITLE_FONT_SCALE = 0.77f;

    private static final void UpsellInformationLockupLongTitlePreview(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-994860186);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$UpsellInformationLockupKt.INSTANCE.m373getLambda$1644546006$AMSUIKit_release(), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new j(i10, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpsellInformationLockupLongTitlePreview$lambda$2(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        UpsellInformationLockupLongTitlePreview(interfaceC6988n, o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: renamed from: UpsellInformationLockupTitle-8iNrtrE, reason: not valid java name */
    public static final void m375UpsellInformationLockupTitle8iNrtrE(final A UpsellInformationLockupTitle, final String text, int i10, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        int i13;
        int i14;
        int i15;
        final int i16;
        l.g(UpsellInformationLockupTitle, "$this$UpsellInformationLockupTitle");
        l.g(text, "text");
        C6994q c6994qI = interfaceC6988n.i(-1738776939);
        if ((i12 & 1) != 0) {
            i13 = i11 | 48;
        } else if ((i11 & 48) == 0) {
            i13 = (c6994qI.O(text) ? 32 : 16) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & BR.showDescription) == 0) {
            if ((i12 & 2) == 0) {
                i14 = i10;
                int i17 = c6994qI.e(i14) ? 256 : 128;
                i13 |= i17;
            } else {
                i14 = i10;
            }
            i13 |= i17;
        } else {
            i14 = i10;
        }
        if ((i13 & BR.footerAction) == 144 && c6994qI.j()) {
            c6994qI.I();
            i16 = i14;
        } else {
            c6994qI.z0();
            if ((i11 & 1) == 0 || c6994qI.g0()) {
                if ((i12 & 2) != 0) {
                    i13 &= -897;
                    i15 = 3;
                }
                c6994qI.Z();
                O0.i.a aVar = O0.i.a.f14365a;
                M.c(C2062f1.f(aVar, 29), c6994qI);
                AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
                AutoSizeTextKt.m419AutoSizeTextXh_q3k0(text, X.a(aMSUIKitTheme.getTypography(c6994qI, 6).getTitle1Emph(), 0L, 0L, null, null, 0L, null, i15, 0L, null, null, 0, 16744447), LONG_TITLE_FONT_SCALE, 2, C2062f1.e(aVar, 1.0f), null, aMSUIKitTheme.getColorScheme(c6994qI, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), c6994qI, ((i13 >> 3) & 14) | 28032, 32);
                M.c(C2062f1.f(aVar, 15), c6994qI);
                i16 = i15;
            } else {
                c6994qI.I();
                if ((i12 & 2) != 0) {
                    i13 &= -897;
                }
            }
            i15 = i14;
            c6994qI.Z();
            O0.i.a aVar2 = O0.i.a.f14365a;
            M.c(C2062f1.f(aVar2, 29), c6994qI);
            AMSUIKitTheme aMSUIKitTheme2 = AMSUIKitTheme.INSTANCE;
            AutoSizeTextKt.m419AutoSizeTextXh_q3k0(text, X.a(aMSUIKitTheme2.getTypography(c6994qI, 6).getTitle1Emph(), 0L, 0L, null, null, 0L, null, i15, 0L, null, null, 0, 16744447), LONG_TITLE_FONT_SCALE, 2, C2062f1.e(aVar2, 1.0f), null, aMSUIKitTheme2.getColorScheme(c6994qI, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), c6994qI, ((i13 >> 3) & 14) | 28032, 32);
            M.c(C2062f1.f(aVar2, 15), c6994qI);
            i16 = i15;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: com.apple.mediaservices.amsuikit.pageview.controls.i
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    A a10 = UpsellInformationLockupTitle;
                    String str = text;
                    int i18 = i11;
                    int i19 = i12;
                    return UpsellInformationLockupKt.UpsellInformationLockupTitle_8iNrtrE$lambda$0(a10, str, i16, i18, i19, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    private static final void UpsellInformationLockupTitlePreview(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1740077826);
        if (i10 == 0 && c6994qI.j()) {
            c6994qI.I();
        } else {
            AMSUIKitThemeKt.AMSUIKitTheme(false, false, null, null, null, null, null, ComposableSingletons$UpsellInformationLockupKt.INSTANCE.m374getLambda$403762746$AMSUIKit_release(), c6994qI, 12582912, 127);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new k(i10, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpsellInformationLockupTitlePreview$lambda$1(int i10, InterfaceC6988n interfaceC6988n, int i11) {
        UpsellInformationLockupTitlePreview(interfaceC6988n, o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpsellInformationLockupTitle_8iNrtrE$lambda$0(A a10, String str, int i10, int i11, int i12, InterfaceC6988n interfaceC6988n, int i13) {
        m375UpsellInformationLockupTitle8iNrtrE(a10, str, i10, interfaceC6988n, o.m(i11 | 1), i12);
        return Unit.f62964a;
    }
}
