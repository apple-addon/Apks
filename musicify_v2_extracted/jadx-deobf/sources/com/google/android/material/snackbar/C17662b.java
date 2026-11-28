package com.google.android.material.snackbar;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.google.android.material.snackbar.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17662b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseTransientBottomBar f56545a;

    public C17662b(BaseTransientBottomBar baseTransientBottomBar) {
        this.f56545a = baseTransientBottomBar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        BaseTransientBottomBar baseTransientBottomBar = this.f56545a;
        baseTransientBottomBar.f56504i.setScaleX(fFloatValue);
        baseTransientBottomBar.f56504i.setScaleY(fFloatValue);
    }
}
