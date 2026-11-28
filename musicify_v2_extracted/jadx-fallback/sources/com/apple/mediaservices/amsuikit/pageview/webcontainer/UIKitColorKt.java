package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"LV0/y;", "", "toAMSCoreRGBHex-8_81llA", "(J)Ljava/lang/String;", "toAMSCoreRGBHex", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UIKitColorKt {
    /* JADX INFO: renamed from: toAMSCoreRGBHex-8_81llA, reason: not valid java name */
    public static final java.lang.String m410toAMSCoreRGBHex8_81llA(long r3) {
            float r0 = V0.C2558y.h(r3)
            r1 = 255(0xff, float:3.57E-43)
            float r1 = (float) r1
            float r0 = r0 * r1
            float r2 = V0.C2558y.g(r3)
            float r2 = r2 * r1
            float r3 = V0.C2558y.e(r3)
            float r3 = r3 * r1
            java.util.Locale r4 = java.util.Locale.US
            int r0 = (int) r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = (int) r2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r3 = (int) r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r1, r3}
            r0 = 3
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r0)
            java.lang.String r0 = "%02x%02x%02x"
            java.lang.String r3 = java.lang.String.format(r4, r0, r3)
            return r3
    }
}
