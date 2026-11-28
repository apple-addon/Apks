package com.apple.android.music.collection.mediaapi.fragment;

import android.animation.Animator;
import p338q8.AbstractC6131tb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a2 implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistFragment f39084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f39085b;

    public a2(PlaylistFragment playlistFragment, int i10) {
        this.f39084a = playlistFragment;
        this.f39085b = i10;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AbstractC6131tb abstractC6131tb = this.f39084a.f38934d;
        if (abstractC6131tb != null) {
            abstractC6131tb.f73573i0.f30564d.setBackgroundColor(this.f39085b);
        } else {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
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
