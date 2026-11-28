package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a2 implements android.animation.Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f39084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f39085b;

    public a2(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f39084a = r1
            r0.f39085b = r2
            return
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(android.animation.Animator r1) {
            r0 = this;
            return
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r1) {
            r0 = this;
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1 = r0.f39084a
            q8.tb r1 = r1.f38934d
            if (r1 == 0) goto L10
            q8.R1 r1 = r1.f73573i0
            android.view.View r1 = r1.f30564d
            int r0 = r0.f39085b
            r1.setBackgroundColor(r0)
            return
        L10:
            java.lang.String r0 = "mBinding"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(android.animation.Animator r1) {
            r0 = this;
            return
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r1) {
            r0 = this;
            return
    }
}
