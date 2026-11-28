package p511Ye;

import android.animation.ValueAnimator;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* JADX INFO: renamed from: Ye.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7985c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CollapsingToolbarLayout f27320a;

    public C7985c(CollapsingToolbarLayout collapsingToolbarLayout) {
        this.f27320a = collapsingToolbarLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f27320a.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
