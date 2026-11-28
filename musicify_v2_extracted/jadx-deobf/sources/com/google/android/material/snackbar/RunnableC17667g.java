package com.google.android.material.snackbar;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.view.ViewParent;
import p081Df.C0851b;
import p081Df.C0855f;

/* JADX INFO: renamed from: com.google.android.material.snackbar.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC17667g implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseTransientBottomBar f56550a;

    public RunnableC17667g(BaseTransientBottomBar baseTransientBottomBar) {
        this.f56550a = baseTransientBottomBar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseTransientBottomBar baseTransientBottomBar = this.f56550a;
        BaseTransientBottomBar.C17659g c17659g = baseTransientBottomBar.f56504i;
        if (c17659g == null) {
            return;
        }
        ViewParent parent = c17659g.getParent();
        BaseTransientBottomBar.C17659g c17659g2 = baseTransientBottomBar.f56504i;
        if (parent != null) {
            c17659g2.setVisibility(0);
        }
        if (c17659g2.getAnimationMode() == 1) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setInterpolator(baseTransientBottomBar.f56499d);
            valueAnimatorOfFloat.addUpdateListener(new C17661a(baseTransientBottomBar));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
            valueAnimatorOfFloat2.setInterpolator(baseTransientBottomBar.f56501f);
            valueAnimatorOfFloat2.addUpdateListener(new C17662b(baseTransientBottomBar));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            animatorSet.setDuration(baseTransientBottomBar.f56496a);
            animatorSet.addListener(new C0855f(baseTransientBottomBar));
            animatorSet.start();
            return;
        }
        int height = c17659g2.getHeight();
        ViewGroup.LayoutParams layoutParams = c17659g2.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            height += ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        c17659g2.setTranslationY(height);
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(height, 0);
        valueAnimator.setInterpolator(baseTransientBottomBar.f56500e);
        valueAnimator.setDuration(baseTransientBottomBar.f56498c);
        valueAnimator.addListener(new C0851b(baseTransientBottomBar));
        valueAnimator.addUpdateListener(new C17663c(baseTransientBottomBar, height));
        valueAnimator.start();
    }
}
