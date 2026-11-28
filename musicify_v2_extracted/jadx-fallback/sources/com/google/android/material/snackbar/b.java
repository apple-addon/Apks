package com.google.android.material.snackbar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements android.animation.ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.snackbar.BaseTransientBottomBar f55077a;

    public b(com.google.android.material.snackbar.BaseTransientBottomBar r1) {
            r0 = this;
            r0.<init>()
            r0.f55077a = r1
            return
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(android.animation.ValueAnimator r2) {
            r1 = this;
            java.lang.Object r2 = r2.getAnimatedValue()
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            com.google.android.material.snackbar.BaseTransientBottomBar r1 = r1.f55077a
            com.google.android.material.snackbar.BaseTransientBottomBar$g r0 = r1.f55039i
            r0.setScaleX(r2)
            com.google.android.material.snackbar.BaseTransientBottomBar$g r1 = r1.f55039i
            r1.setScaleY(r2)
            return
    }
}
