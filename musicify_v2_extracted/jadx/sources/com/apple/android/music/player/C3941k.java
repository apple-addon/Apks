package com.apple.android.music.player;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.flexbox.FlexboxLayout;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.player.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3941k implements p308oi.r {
    @Override // p308oi.r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        FlexboxLayout flexboxLayout = (FlexboxLayout) obj;
        float fFloatValue = ((Float) obj2).floatValue();
        int iIntValue = ((Integer) obj3).intValue();
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        kotlin.jvm.internal.l.g(flexboxLayout, "<this>");
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        Pair pair = !zBooleanValue ? new Pair(fValueOf2, fValueOf) : new Pair(fValueOf, fValueOf2);
        float fFloatValue2 = ((Number) pair.component1()).floatValue();
        float fFloatValue3 = ((Number) pair.component2()).floatValue();
        ViewGroup.LayoutParams layoutParams = flexboxLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        bVar.f30213R = fFloatValue;
        if (iIntValue != 0) {
            fFloatValue2 = fFloatValue3;
        }
        bVar.f30200E = fFloatValue2;
        flexboxLayout.setLayoutParams(bVar);
        return Unit.f62964a;
    }
}
