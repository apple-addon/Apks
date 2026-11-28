package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import Ba.k0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.mediaservices.amskit.webcontainers.UserInterfaceStyle;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme;
import kotlin.Metadata;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.O0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lkotlin/Function0;", "", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "WebContainerTheme", "(Loi/p;Lz0/n;I)V", "Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;", "uiStyle", "WebContainerViewTheme", "(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;Loi/p;Lz0/n;I)V", "Lz0/O0;", "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;", "LocalOriginalAMSUIKitTheme", "Lz0/O0;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebContainerViewThemeKt {
    private static final O0<AMSUiKitColorScheme> LocalOriginalAMSUIKitTheme = new p506z0.T(new k0(3));

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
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

    public static final void WebContainerTheme(final p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> content, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        kotlin.jvm.internal.l.g(content, "content");
        C6994q c6994qI = interfaceC6988n.i(836905591);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(content) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            p506z0.F.a(LocalOriginalAMSUIKitTheme.b(AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6)), content, c6994qI, ((i11 << 3) & 112) | 8);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.i0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return WebContainerViewThemeKt.WebContainerTheme$lambda$1(content, i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebContainerTheme$lambda$1(p308oi.p pVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        WebContainerTheme(pVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    public static final void WebContainerViewTheme(final UserInterfaceStyle uiStyle, final p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> content, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        AMSUiKitColorScheme aMSUiKitColorSchemeM461defaultiJQMabo;
        kotlin.jvm.internal.l.g(uiStyle, "uiStyle");
        kotlin.jvm.internal.l.g(content, "content");
        C6994q c6994qI = interfaceC6988n.i(-1134934585);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.e(uiStyle.ordinal()) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(content) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            int i12 = WhenMappings.$EnumSwitchMapping$0[uiStyle.ordinal()];
            if (i12 == 1) {
                c6994qI.P(-853453349);
                content.invoke(c6994qI, Integer.valueOf((i11 >> 3) & 14));
                c6994qI.Y(false);
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.g0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            return WebContainerViewThemeKt.WebContainerViewTheme$lambda$2(uiStyle, content, i10, (InterfaceC6988n) obj, iIntValue);
                        }
                    };
                    return;
                }
                return;
            }
            if (i12 == 2) {
                c6994qI.P(249568493);
                aMSUiKitColorSchemeM461defaultiJQMabo = AMSUiKitColorScheme.INSTANCE.m461defaultiJQMabo(false, AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).m458getTintColor0d7_KjU(), c6994qI, BR.showMoreOptionsButton, 0);
                c6994qI.Y(false);
            } else {
                if (i12 != 3) {
                    throw J3.A.a(249562388, c6994qI, false);
                }
                c6994qI.P(249575212);
                aMSUiKitColorSchemeM461defaultiJQMabo = AMSUiKitColorScheme.INSTANCE.m461defaultiJQMabo(true, AMSUIKitTheme.INSTANCE.getColorScheme(c6994qI, 6).m458getTintColor0d7_KjU(), c6994qI, BR.showMoreOptionsButton, 0);
                c6994qI.Y(false);
            }
            p506z0.F.a(AMSUIKitThemeKt.getLocalAMSUIKitColorScheme().b(aMSUiKitColorSchemeM461defaultiJQMabo), content, c6994qI, (i11 & 112) | 8);
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.h0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return WebContainerViewThemeKt.WebContainerViewTheme$lambda$3(uiStyle, content, i10, (InterfaceC6988n) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebContainerViewTheme$lambda$2(UserInterfaceStyle userInterfaceStyle, p308oi.p pVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        WebContainerViewTheme(userInterfaceStyle, pVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WebContainerViewTheme$lambda$3(UserInterfaceStyle userInterfaceStyle, p308oi.p pVar, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        WebContainerViewTheme(userInterfaceStyle, pVar, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }
}
