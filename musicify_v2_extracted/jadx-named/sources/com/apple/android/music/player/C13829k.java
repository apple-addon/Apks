package com.apple.android.music.player;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.flexbox.FlexboxLayout;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: com.apple.android.music.player.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13829k implements InterfaceC21239r {
    @Override // p803oi.InterfaceC21239r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        FlexboxLayout flexboxLayout = (FlexboxLayout) obj;
        float fFloatValue = ((Float) obj2).floatValue();
        int iIntValue = ((Integer) obj3).intValue();
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        C19981l.m26525g(flexboxLayout, "<this>");
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        Pair pair = !zBooleanValue ? new Pair(fValueOf2, fValueOf) : new Pair(fValueOf, fValueOf2);
        float fFloatValue2 = ((Number) pair.component1()).floatValue();
        float fFloatValue3 = ((Number) pair.component2()).floatValue();
        ViewGroup.LayoutParams layoutParams = flexboxLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.C8835b c8835b = (ConstraintLayout.C8835b) layoutParams;
        c8835b.f30656R = fFloatValue;
        if (iIntValue != 0) {
            fFloatValue2 = fFloatValue3;
        }
        c8835b.f30643E = fFloatValue2;
        flexboxLayout.setLayoutParams(c8835b);
        return Unit.f64582a;
    }
}
