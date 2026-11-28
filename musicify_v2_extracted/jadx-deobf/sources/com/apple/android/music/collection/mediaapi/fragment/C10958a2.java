package com.apple.android.music.collection.mediaapi.fragment;

import android.animation.Animator;
import kotlin.jvm.internal.C19981l;
import p829q8.AbstractC22656tb;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.a2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10958a2 implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistFragment f40260a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f40261b;

    public C10958a2(PlaylistFragment playlistFragment, int i10) {
        this.f40260a = playlistFragment;
        this.f40261b = i10;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AbstractC22656tb abstractC22656tb = this.f40260a.f40106d;
        if (abstractC22656tb != null) {
            abstractC22656tb.f75281i0.f31017d.setBackgroundColor(this.f40261b);
        } else {
            C19981l.m26531m("mBinding");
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
