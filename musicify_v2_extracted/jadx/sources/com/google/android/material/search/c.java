package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f54979a;

    public c(e eVar) {
        this.f54979a = eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        e eVar = this.f54979a;
        if (!eVar.f54981a.g()) {
            eVar.f54981a.i();
        }
        eVar.f54981a.setTransitionState(SearchView.c.SHOWN);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        e eVar = this.f54979a;
        eVar.f54983c.setVisibility(0);
        eVar.f54981a.setTransitionState(SearchView.c.SHOWING);
    }
}
