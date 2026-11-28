package com.apple.mediaservices.amsuikit.pageview.controls;

import V0.C2558y;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import kotlin.Metadata;
import p446w0.B5;
import p446w0.C6510u5;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lw0/u5;", "appleTextFieldColors", "(Lz0/n;I)Lw0/u5;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AppleTextFieldColorsKt {
    public static final C6510u5 appleTextFieldColors(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(1277208739);
        B5 b10 = B5.f78004a;
        long j10 = C2558y.f23310h;
        AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
        long jM498getLabelPrimary0d7_KjU = aMSUIKitTheme.getColorScheme(interfaceC6988n, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU();
        long j11 = C2558y.f23305c;
        C6510u5 c6510u5D = B5.d(0L, 0L, j10, j10, j10, j10, 0L, jM498getLabelPrimary0d7_KjU, C2558y.b(j11, 0.5f), C2558y.b(j11, 0.3f), aMSUIKitTheme.getColorScheme(interfaceC6988n, 6).getAppleColorScheme().m521getSystemRed0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, interfaceC6988n, 2147452687, 4095);
        interfaceC6988n.J();
        return c6510u5D;
    }
}
