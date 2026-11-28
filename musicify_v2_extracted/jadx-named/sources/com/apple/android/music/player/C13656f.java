package com.apple.android.music.player;

import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: com.apple.android.music.player.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13656f implements InterfaceC21238q {
    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int[] restingColor = (int[]) obj;
        FullWidthAlphaGradientFlexboxLayout flexbox = (FullWidthAlphaGradientFlexboxLayout) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        C19981l.m26525g(restingColor, "restingColor");
        C19981l.m26525g(flexbox, "flexbox");
        FullWidthAlphaGradientFlexboxLayout.C12077a c12077aM16132A = FullWidthAlphaGradientFlexboxLayout.m16132A(flexbox);
        if (c12077aM16132A != null) {
            c12077aM16132A.m16140b(restingColor, null, Float.valueOf(zBooleanValue ? 1.0f : 0.0f));
        }
        return Unit.f64582a;
    }
}
