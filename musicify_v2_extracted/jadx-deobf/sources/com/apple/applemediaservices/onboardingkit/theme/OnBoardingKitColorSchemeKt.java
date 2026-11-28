package com.apple.applemediaservices.onboardingkit.theme;

import com.apple.android.music.playback.C13449BR;
import kotlin.Metadata;
import p112F3.C1255m;
import p388Sa.C5764A;
import p438V0.C7017y;
import p984z0.AbstractC25543O0;
import p984z0.C25519E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0001\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0004\"\u001a\u0010\u0007\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0002\u001a\u0004\b\b\u0010\u0004\"\u001a\u0010\t\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0004\"\u001a\u0010\u000b\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\u0004\"\u001a\u0010\r\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u0004\"\u001a\u0010\u000f\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0004\"\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m26487d2 = {"LV0/y;", "systemRed", "J", "getSystemRed", "()J", "systemBlue", "getSystemBlue", "systemGray", "getSystemGray", "light_tertiary_background", "getLight_tertiary_background", "dark_tertiary_background", "getDark_tertiary_background", "light_secondary_background", "getLight_secondary_background", "dark_secondary_background", "getDark_secondary_background", "Lz0/O0;", "Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;", "LocalOnBoardingKitColorScheme", "Lz0/O0;", "getLocalOnBoardingKitColorScheme", "()Lz0/O0;", "onboardingkit-ui_tvRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class OnBoardingKitColorSchemeKt {
    private static final long systemRed = C1255m.m2191e(4294583099L);
    private static final long systemBlue = C1255m.m2191e(4281235958L);
    private static final long systemGray = C1255m.m2191e(4287532691L);
    private static final long light_tertiary_background = C7017y.f23608e;
    private static final long dark_tertiary_background = C1255m.m2190d(44, 44, 46, 255);
    private static final long light_secondary_background = C1255m.m2190d(C13449BR.isPiP, C13449BR.isPiP, C13449BR.isPreviewPlaying, 255);
    private static final long dark_secondary_background = C1255m.m2190d(28, 28, 30, 255);
    private static final AbstractC25543O0<OnBoardingKitColorScheme> LocalOnBoardingKitColorScheme = new C25519E1(new C5764A(6));

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnBoardingKitColorScheme LocalOnBoardingKitColorScheme$lambda$0() {
        throw new IllegalStateException("OnboardingKitColorScheme not provided");
    }

    public static final long getDark_secondary_background() {
        return dark_secondary_background;
    }

    public static final long getDark_tertiary_background() {
        return dark_tertiary_background;
    }

    public static final long getLight_secondary_background() {
        return light_secondary_background;
    }

    public static final long getLight_tertiary_background() {
        return light_tertiary_background;
    }

    public static final AbstractC25543O0<OnBoardingKitColorScheme> getLocalOnBoardingKitColorScheme() {
        return LocalOnBoardingKitColorScheme;
    }

    public static final long getSystemBlue() {
        return systemBlue;
    }

    public static final long getSystemGray() {
        return systemGray;
    }

    public static final long getSystemRed() {
        return systemRed;
    }
}
