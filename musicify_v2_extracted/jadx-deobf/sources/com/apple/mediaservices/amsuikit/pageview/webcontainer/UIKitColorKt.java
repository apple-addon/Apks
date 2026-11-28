package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import p438V0.C7017y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"LV0/y;", "", "toAMSCoreRGBHex-8_81llA", "(J)Ljava/lang/String;", "toAMSCoreRGBHex", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitColorKt {
    /* JADX INFO: renamed from: toAMSCoreRGBHex-8_81llA, reason: not valid java name */
    public static final String m32715toAMSCoreRGBHex8_81llA(long j10) {
        float f10 = 255;
        return String.format(Locale.US, "%02x%02x%02x", Arrays.copyOf(new Object[]{Integer.valueOf((int) (C7017y.m9475h(j10) * f10)), Integer.valueOf((int) (C7017y.m9474g(j10) * f10)), Integer.valueOf((int) (C7017y.m9472e(j10) * f10))}, 3));
    }
}
