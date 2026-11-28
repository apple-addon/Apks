package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUiKitColorScheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0324k0;
import p195J3.C2444A;
import p803oi.InterfaceC21237p;
import p984z0.AbstractC25543O0;
import p984z0.C25520F;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m26487d2 = {"Lkotlin/Function0;", "", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "WebContainerTheme", "(Loi/p;Lz0/n;I)V", "Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;", "uiStyle", "WebContainerViewTheme", "(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;Loi/p;Lz0/n;I)V", "Lz0/O0;", "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;", "LocalOriginalAMSUIKitTheme", "Lz0/O0;", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WebContainerViewThemeKt {
    private static final AbstractC25543O0<AMSUiKitColorScheme> LocalOriginalAMSUIKitTheme = new C25551T(new C0324k0(3));

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UserInterfaceStyle.values().length];
            try {
                iArr[UserInterfaceStyle.Unspecified.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UserInterfaceStyle.Light.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UserInterfaceStyle.Dark.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AMSUiKitColorScheme LocalOriginalAMSUIKitTheme$lambda$0() {
        throw new IllegalStateException("LocalOriginalAMSUIKitTheme not provided");
    }

    public static final void WebContainerTheme(final InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> content, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C19981l.m26525g(content, "content");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(836905591);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(content) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C25520F.m31681a(LocalOriginalAMSUIKitTheme.mo31680b(AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6)), content, c25613qMo31819i, ((i11 << 3) & 112) | 8);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.i0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return WebContainerViewThemeKt.WebContainerTheme$lambda$1(content, i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebContainerTheme$lambda$1(InterfaceC21237p interfaceC21237p, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        WebContainerTheme(interfaceC21237p, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    public static final void WebContainerViewTheme(final UserInterfaceStyle uiStyle, final InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> content, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        AMSUiKitColorScheme aMSUiKitColorSchemeM32766defaultiJQMabo;
        C19981l.m26525g(uiStyle, "uiStyle");
        C19981l.m26525g(content, "content");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1134934585);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31815e(uiStyle.ordinal()) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(content) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            int i12 = WhenMappings.$EnumSwitchMapping$0[uiStyle.ordinal()];
            if (i12 == 1) {
                c25613qMo31819i.mo31810P(-853453349);
                content.invoke(c25613qMo31819i, Integer.valueOf((i11 >> 3) & 14));
                c25613qMo31819i.m31917Y(false);
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.g0
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            return WebContainerViewThemeKt.WebContainerViewTheme$lambda$2(uiStyle, content, i10, (InterfaceC25604n) obj, iIntValue);
                        }
                    };
                    return;
                }
                return;
            }
            if (i12 == 2) {
                c25613qMo31819i.mo31810P(249568493);
                aMSUiKitColorSchemeM32766defaultiJQMabo = AMSUiKitColorScheme.INSTANCE.m32766defaultiJQMabo(false, AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).m32763getTintColor0d7_KjU(), c25613qMo31819i, C13449BR.showMoreOptionsButton, 0);
                c25613qMo31819i.m31917Y(false);
            } else {
                if (i12 != 3) {
                    throw C2444A.m3845a(249562388, c25613qMo31819i, false);
                }
                c25613qMo31819i.mo31810P(249575212);
                aMSUiKitColorSchemeM32766defaultiJQMabo = AMSUiKitColorScheme.INSTANCE.m32766defaultiJQMabo(true, AMSUIKitTheme.INSTANCE.getColorScheme(c25613qMo31819i, 6).m32763getTintColor0d7_KjU(), c25613qMo31819i, C13449BR.showMoreOptionsButton, 0);
                c25613qMo31819i.m31917Y(false);
            }
            C25520F.m31681a(AMSUIKitThemeKt.getLocalAMSUIKitColorScheme().mo31680b(aMSUiKitColorSchemeM32766defaultiJQMabo), content, c25613qMo31819i, (i11 & 112) | 8);
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.h0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return WebContainerViewThemeKt.WebContainerViewTheme$lambda$3(uiStyle, content, i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebContainerViewTheme$lambda$2(UserInterfaceStyle userInterfaceStyle, InterfaceC21237p interfaceC21237p, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        WebContainerViewTheme(userInterfaceStyle, interfaceC21237p, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebContainerViewTheme$lambda$3(UserInterfaceStyle userInterfaceStyle, InterfaceC21237p interfaceC21237p, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        WebContainerViewTheme(userInterfaceStyle, interfaceC21237p, interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }
}
