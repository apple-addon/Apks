package com.apple.android.music.player;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArgbEvaluator f45943a = new ArgbEvaluator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int[] f45944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f45945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A f45946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int[] f45947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FullWidthAlphaGradientFlexboxLayout.a f45948f;

    public D(int[] iArr, ArrayList arrayList, A a10, int[] iArr2, FullWidthAlphaGradientFlexboxLayout.a aVar) {
        this.f45944b = iArr;
        this.f45945c = arrayList;
        this.f45946d = a10;
        this.f45947e = iArr2;
        this.f45948f = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.l.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ArgbEvaluator argbEvaluator = this.f45943a;
        ArrayList arrayList = this.f45945c;
        int i10 = 0;
        Object objEvaluate = argbEvaluator.evaluate(fFloatValue, Integer.valueOf(this.f45944b[((Number) arrayList.get(0)).intValue()]), Integer.valueOf(this.f45946d.f45834Y[0]));
        kotlin.jvm.internal.l.e(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objEvaluate).intValue();
        int size = arrayList.size();
        while (true) {
            int[] iArr = this.f45947e;
            if (i10 >= size) {
                FullWidthAlphaGradientFlexboxLayout.a aVar = this.f45948f;
                aVar.b(iArr, aVar.f42336h, null);
                return;
            } else {
                iArr[((Number) arrayList.get(i10)).intValue()] = iIntValue;
                i10++;
            }
        }
    }
}
