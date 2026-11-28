package com.apple.android.music.player;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.player.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13589D implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final ArgbEvaluator f47208a = new ArgbEvaluator();

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int[] f47209b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArrayList f47210c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C13583A f47211d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int[] f47212e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ FullWidthAlphaGradientFlexboxLayout.C12077a f47213f;

    public C13589D(int[] iArr, ArrayList arrayList, C13583A c13583a, int[] iArr2, FullWidthAlphaGradientFlexboxLayout.C12077a c12077a) {
        this.f47209b = iArr;
        this.f47210c = arrayList;
        this.f47211d = c13583a;
        this.f47212e = iArr2;
        this.f47213f = c12077a;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        C19981l.m26525g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ArgbEvaluator argbEvaluator = this.f47208a;
        ArrayList arrayList = this.f47210c;
        int i10 = 0;
        Object objEvaluate = argbEvaluator.evaluate(fFloatValue, Integer.valueOf(this.f47209b[((Number) arrayList.get(0)).intValue()]), Integer.valueOf(this.f47211d.f47095Y[0]));
        C19981l.m26523e(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objEvaluate).intValue();
        int size = arrayList.size();
        while (true) {
            int[] iArr = this.f47212e;
            if (i10 >= size) {
                FullWidthAlphaGradientFlexboxLayout.C12077a c12077a = this.f47213f;
                c12077a.m16140b(iArr, c12077a.f43534h, null);
                return;
            } else {
                iArr[((Number) arrayList.get(i10)).intValue()] = iIntValue;
                i10++;
            }
        }
    }
}
