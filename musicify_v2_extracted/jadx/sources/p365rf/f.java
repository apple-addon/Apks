package p365rf;

import H1.a;
import android.animation.ValueAnimator;
import androidx.appcompat.widget.ActionMenuView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ActionMenuView f75038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ActionMenuView f75039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f75040c = new float[2];

    public f(ActionMenuView actionMenuView, ActionMenuView actionMenuView2) {
        this.f75038a = actionMenuView;
        this.f75039b = actionMenuView2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float[] fArr = this.f75040c;
        a.g(fFloatValue, fArr);
        ActionMenuView actionMenuView = this.f75038a;
        if (actionMenuView != null) {
            actionMenuView.setAlpha(fArr[0]);
        }
        ActionMenuView actionMenuView2 = this.f75039b;
        if (actionMenuView2 != null) {
            actionMenuView2.setAlpha(fArr[1]);
        }
    }
}
