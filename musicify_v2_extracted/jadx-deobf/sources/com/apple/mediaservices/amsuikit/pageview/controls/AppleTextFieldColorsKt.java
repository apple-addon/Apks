package com.apple.mediaservices.amsuikit.pageview.controls;

import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import kotlin.Metadata;
import p438V0.C7017y;
import p920w0.C23877B5;
import p920w0.C24206u5;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m26487d2 = {"Lw0/u5;", "appleTextFieldColors", "(Lz0/n;I)Lw0/u5;", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AppleTextFieldColorsKt {
    public static final C24206u5 appleTextFieldColors(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(1277208739);
        C23877B5 c23877b5 = C23877B5.f79771a;
        long j10 = C7017y.f23611h;
        AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
        long jM32803getLabelPrimary0d7_KjU = aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU();
        long j11 = C7017y.f23606c;
        C24206u5 c24206u5M30264d = C23877B5.m30264d(0L, 0L, j10, j10, j10, j10, 0L, jM32803getLabelPrimary0d7_KjU, C7017y.m9469b(j11, 0.5f), C7017y.m9469b(j11, 0.3f), aMSUIKitTheme.getColorScheme(interfaceC25604n, 6).getAppleColorScheme().m32826getSystemRed0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, interfaceC25604n, 2147452687, 4095);
        interfaceC25604n.mo31804J();
        return c24206u5M30264d;
    }
}
