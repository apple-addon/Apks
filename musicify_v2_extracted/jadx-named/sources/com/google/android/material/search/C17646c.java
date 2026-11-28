package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: com.google.android.material.search.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17646c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17648e f56442a;

    public C17646c(C17648e c17648e) {
        this.f56442a = c17648e;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C17648e c17648e = this.f56442a;
        if (!c17648e.f56444a.m22455g()) {
            c17648e.f56444a.m22457i();
        }
        c17648e.f56444a.setTransitionState(SearchView.EnumC17643c.SHOWN);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        C17648e c17648e = this.f56442a;
        c17648e.f56446c.setVisibility(0);
        c17648e.f56444a.setTransitionState(SearchView.EnumC17643c.SHOWING);
    }
}
