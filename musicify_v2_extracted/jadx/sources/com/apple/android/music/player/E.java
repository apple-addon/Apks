package com.apple.android.music.player;

import android.animation.Animator;
import android.view.ViewGroup;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import p338q8.AbstractC6045o9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC6045o9 f45949a;

    public E(AbstractC6045o9 abstractC6045o9) {
        this.f45949a = abstractC6045o9;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        FullWidthAlphaGradientFlexboxLayout bgLineFlexbox = this.f45949a.f73128X;
        kotlin.jvm.internal.l.f(bgLineFlexbox, "bgLineFlexbox");
        ViewGroup.LayoutParams layoutParams = bgLineFlexbox.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = -2;
        bgLineFlexbox.setLayoutParams(layoutParams);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
