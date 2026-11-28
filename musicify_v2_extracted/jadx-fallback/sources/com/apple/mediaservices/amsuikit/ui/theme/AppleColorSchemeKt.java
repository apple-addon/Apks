package com.apple.mediaservices.amsuikit.ui.theme;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0002¨\u0006\u0002"}, d2 = {"percentAlpha", "", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AppleColorSchemeKt {
    public static final /* synthetic */ int access$percentAlpha(int r0) {
            int r0 = percentAlpha(r0)
            return r0
    }

    private static final int percentAlpha(int r1) {
            if (r1 < 0) goto Lb
            r0 = 101(0x65, float:1.42E-43)
            if (r1 >= r0) goto Lb
            int r1 = r1 * 255
            int r1 = r1 / 100
            return r1
        Lb:
            java.lang.String r0 = "Percentage is out of range "
            java.lang.String r1 = F9.c.a(r1, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }
}
