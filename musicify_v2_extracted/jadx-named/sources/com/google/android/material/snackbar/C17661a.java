package com.google.android.material.snackbar;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: com.google.android.material.snackbar.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17661a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseTransientBottomBar f56544a;

    public C17661a(BaseTransientBottomBar baseTransientBottomBar) {
        this.f56544a = baseTransientBottomBar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f56544a.f56504i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
