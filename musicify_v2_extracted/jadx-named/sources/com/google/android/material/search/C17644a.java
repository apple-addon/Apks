package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import p491Xe.InterfaceC7828a;

/* JADX INFO: renamed from: com.google.android.material.search.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17644a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17648e f56440a;

    public C17644a(C17648e c17648e) {
        this.f56440a = c17648e;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C17648e c17648e = this.f56440a;
        if (!c17648e.f56444a.m22455g()) {
            c17648e.f56444a.m22457i();
        }
        c17648e.f56444a.setTransitionState(SearchView.EnumC17643c.SHOWN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        C17648e c17648e = this.f56440a;
        c17648e.f56446c.setVisibility(0);
        SearchBar searchBar = c17648e.f56458o;
        searchBar.f56393C0.getClass();
        View centerView = searchBar.getCenterView();
        if (centerView instanceof InterfaceC7828a) {
            ((InterfaceC7828a) centerView).m10264a();
        }
        if (centerView != 0) {
            centerView.setAlpha(0.0f);
        }
    }
}
