package p442vf;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f77719a;

    public l(m mVar) {
        this.f77719a = mVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        m mVar = this.f77719a;
        mVar.f77724f = (mVar.f77724f + 1) % mVar.f77723e.f77682c.length;
        mVar.f77725g = true;
    }
}
