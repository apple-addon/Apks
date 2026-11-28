package Ye;

import android.animation.ValueAnimator;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CollapsingToolbarLayout f26953a;

    public c(CollapsingToolbarLayout collapsingToolbarLayout) {
        this.f26953a = collapsingToolbarLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f26953a.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
