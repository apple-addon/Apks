package com.apple.android.music.player;

import android.animation.Animator;
import android.view.ViewGroup;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22569o9;

/* JADX INFO: renamed from: com.apple.android.music.player.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13591E implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC22569o9 f47214a;

    public C13591E(AbstractC22569o9 abstractC22569o9) {
        this.f47214a = abstractC22569o9;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        FullWidthAlphaGradientFlexboxLayout bgLineFlexbox = this.f47214a.f74836X;
        C19981l.m26524f(bgLineFlexbox, "bgLineFlexbox");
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
