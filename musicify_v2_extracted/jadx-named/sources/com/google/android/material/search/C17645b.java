package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: com.google.android.material.search.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17645b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17648e f56441a;

    public C17645b(C17648e c17648e) {
        this.f56441a = c17648e;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C17648e c17648e = this.f56441a;
        c17648e.f56446c.setVisibility(8);
        if (!c17648e.f56444a.m22455g()) {
            c17648e.f56444a.m22454f();
        }
        c17648e.f56444a.setTransitionState(SearchView.EnumC17643c.HIDDEN);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f56441a.f56444a.setTransitionState(SearchView.EnumC17643c.HIDING);
    }
}
