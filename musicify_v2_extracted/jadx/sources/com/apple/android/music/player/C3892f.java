package com.apple.android.music.player;

import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.player.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3892f implements p308oi.q {
    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int[] restingColor = (int[]) obj;
        FullWidthAlphaGradientFlexboxLayout flexbox = (FullWidthAlphaGradientFlexboxLayout) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        kotlin.jvm.internal.l.g(restingColor, "restingColor");
        kotlin.jvm.internal.l.g(flexbox, "flexbox");
        FullWidthAlphaGradientFlexboxLayout.a aVarA = FullWidthAlphaGradientFlexboxLayout.A(flexbox);
        if (aVarA != null) {
            aVarA.b(restingColor, null, Float.valueOf(zBooleanValue ? 1.0f : 0.0f));
        }
        return Unit.f62964a;
    }
}
