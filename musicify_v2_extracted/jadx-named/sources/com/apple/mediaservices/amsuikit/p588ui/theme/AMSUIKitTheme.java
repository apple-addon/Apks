package com.apple.mediaservices.amsuikit.p588ui.theme;

import kotlin.Metadata;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000f\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;", "", "<init>", "()V", "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;", "getModalBottomSheetTheme", "(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;", "modalBottomSheetTheme", "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;", "getConstants", "(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;", "constants", "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;", "getColorScheme", "(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;", "colorScheme", "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;", "getTypography", "(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;", "typography", "Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;", "getWebContainerTheme", "(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;", "webContainerTheme", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AMSUIKitTheme {
    public static final int $stable = 0;
    public static final AMSUIKitTheme INSTANCE = new AMSUIKitTheme();

    private AMSUIKitTheme() {
    }

    public final AMSUiKitColorScheme getColorScheme(InterfaceC25604n interfaceC25604n, int i10) {
        return (AMSUiKitColorScheme) interfaceC25604n.mo31835y(AMSUIKitThemeKt.getLocalAMSUIKitColorScheme());
    }

    public final AMSUIKitConstants getConstants(InterfaceC25604n interfaceC25604n, int i10) {
        return (AMSUIKitConstants) interfaceC25604n.mo31835y(AMSUIKitThemeKt.getLocalAMSUIKitConstants());
    }

    public final AMSUIKitModalBottomSheetTheme getModalBottomSheetTheme(InterfaceC25604n interfaceC25604n, int i10) {
        return (AMSUIKitModalBottomSheetTheme) interfaceC25604n.mo31835y(AMSUIKitThemeKt.getLocalAMSUIKitModalBottomSheetTheme());
    }

    public final AMSUIKitTypography getTypography(InterfaceC25604n interfaceC25604n, int i10) {
        return (AMSUIKitTypography) interfaceC25604n.mo31835y(AMSUIKitThemeKt.getLocalAMSUIKitTypograpy());
    }

    public final AMSUIKitWebContainerTheme getWebContainerTheme(InterfaceC25604n interfaceC25604n, int i10) {
        return (AMSUIKitWebContainerTheme) interfaceC25604n.mo31835y(AMSUIKitThemeKt.getLocalAMSUIWebContainerTheme());
    }
}
