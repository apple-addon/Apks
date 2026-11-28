package p855rf;

import android.animation.ValueAnimator;
import androidx.appcompat.widget.ActionMenuView;
import p152H1.C1865a;

/* JADX INFO: renamed from: rf.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22966f implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final ActionMenuView f76762a;

    /* JADX INFO: renamed from: b */
    public final ActionMenuView f76763b;

    /* JADX INFO: renamed from: c */
    public final float[] f76764c = new float[2];

    public C22966f(ActionMenuView actionMenuView, ActionMenuView actionMenuView2) {
        this.f76762a = actionMenuView;
        this.f76763b = actionMenuView2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float[] fArr = this.f76764c;
        C1865a.m3091g(fFloatValue, fArr);
        ActionMenuView actionMenuView = this.f76762a;
        if (actionMenuView != null) {
            actionMenuView.setAlpha(fArr[0]);
        }
        ActionMenuView actionMenuView2 = this.f76763b;
        if (actionMenuView2 != null) {
            actionMenuView2.setAlpha(fArr[1]);
        }
    }
}
