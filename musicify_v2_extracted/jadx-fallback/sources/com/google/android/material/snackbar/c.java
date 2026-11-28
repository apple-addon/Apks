package com.google.android.material.snackbar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements android.animation.ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.snackbar.BaseTransientBottomBar f55078a;

    public c(com.google.android.material.snackbar.BaseTransientBottomBar r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f55078a = r1
            return
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(android.animation.ValueAnimator r2) {
            r1 = this;
            java.lang.Object r2 = r2.getAnimatedValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            o3.b r0 = com.google.android.material.snackbar.BaseTransientBottomBar.f55028x
            com.google.android.material.snackbar.BaseTransientBottomBar r1 = r1.f55078a
            com.google.android.material.snackbar.BaseTransientBottomBar$g r1 = r1.f55039i
            float r2 = (float) r2
            r1.setTranslationY(r2)
            return
    }
}
