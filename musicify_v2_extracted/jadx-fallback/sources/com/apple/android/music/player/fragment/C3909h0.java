package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3909h0 extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f46787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.animation.ObjectAnimator f46788b;

    public C3909h0(android.animation.ObjectAnimator r1) {
            r0 = this;
            r0.f46788b = r1
            r0.<init>()
            r1 = 0
            r0.f46787a = r1
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(android.animation.Animator r1) {
            r0 = this;
            r1 = 1
            r0.f46787a = r1
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r1) {
            r0 = this;
            boolean r1 = r0.f46787a
            if (r1 != 0) goto L9
            android.animation.ObjectAnimator r0 = r0.f46788b
            r0.start()
        L9:
            return
    }
}
