package com.apple.mediaservices.amsuikit.p588ui.theme;

import kotlin.Metadata;
import p118F9.C1357c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0002¨\u0006\u0002"}, m26487d2 = {"percentAlpha", "", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AppleColorSchemeKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int percentAlpha(int i10) {
        if (i10 < 0 || i10 >= 101) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "Percentage is out of range ").toString());
        }
        return (i10 * 255) / 100;
    }
}
