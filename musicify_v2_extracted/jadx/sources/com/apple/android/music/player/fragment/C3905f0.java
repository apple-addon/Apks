package com.apple.android.music.player.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.apple.android.music.R;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3905f0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FullWidthAlphaGradientFlexboxLayout f46775a;

    public C3905f0(FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout) {
        this.f46775a = fullWidthAlphaGradientFlexboxLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f46775a.setTag(R.id.karaoke_badge_gradient_animator_tag, null);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f46775a.setTag(R.id.karaoke_badge_gradient_animator_tag, animator);
    }
}
