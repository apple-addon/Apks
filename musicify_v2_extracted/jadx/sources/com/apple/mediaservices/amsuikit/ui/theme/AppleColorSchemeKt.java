package com.apple.mediaservices.amsuikit.ui.theme;

import F9.c;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0002¨\u0006\u0002"}, d2 = {"percentAlpha", "", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AppleColorSchemeKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int percentAlpha(int i10) {
        if (i10 < 0 || i10 >= 101) {
            throw new IllegalArgumentException(c.a(i10, "Percentage is out of range ").toString());
        }
        return (i10 * 255) / 100;
    }
}
