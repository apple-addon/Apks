package com.google.android.material.snackbar;

import android.animation.ValueAnimator;
import p788o3.C21044b;

/* JADX INFO: renamed from: com.google.android.material.snackbar.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17664d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseTransientBottomBar f56547a;

    public C17664d(BaseTransientBottomBar baseTransientBottomBar) {
        this.f56547a = baseTransientBottomBar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        C21044b c21044b = BaseTransientBottomBar.f56493x;
        this.f56547a.f56504i.setTranslationY(iIntValue);
    }
}
