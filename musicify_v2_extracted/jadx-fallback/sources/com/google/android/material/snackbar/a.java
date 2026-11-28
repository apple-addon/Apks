package com.google.android.material.snackbar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements android.animation.ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.snackbar.BaseTransientBottomBar f55076a;

    public a(com.google.android.material.snackbar.BaseTransientBottomBar r1) {
            r0 = this;
            r0.<init>()
            r0.f55076a = r1
            return
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(android.animation.ValueAnimator r1) {
            r0 = this;
            com.google.android.material.snackbar.BaseTransientBottomBar r0 = r0.f55076a
            com.google.android.material.snackbar.BaseTransientBottomBar$g r0 = r0.f55039i
            java.lang.Object r1 = r1.getAnimatedValue()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            r0.setAlpha(r1)
            return
    }
}
