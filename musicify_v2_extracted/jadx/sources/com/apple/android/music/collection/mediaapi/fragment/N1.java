package com.apple.android.music.collection.mediaapi.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N1 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistFragment f38806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f38807b;

    public N1(View view, PlaylistFragment playlistFragment) {
        this.f38806a = playlistFragment;
        this.f38807b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.l.g(animation, "animation");
        this.f38806a.f38918L = null;
        this.f38807b.setVisibility(4);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.l.g(animation, "animation");
        PlaylistFragment playlistFragment = this.f38806a;
        Hh.i iVar = playlistFragment.f38922U;
        if (iVar == null || iVar.e()) {
            return;
        }
        Hh.i iVar2 = playlistFragment.f38922U;
        if (iVar2 != null) {
            Eh.b.a(iVar2);
        }
        playlistFragment.f38922U = null;
    }
}
