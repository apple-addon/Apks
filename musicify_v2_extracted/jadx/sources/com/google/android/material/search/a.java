package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f54977a;

    public a(e eVar) {
        this.f54977a = eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        e eVar = this.f54977a;
        if (!eVar.f54981a.g()) {
            eVar.f54981a.i();
        }
        eVar.f54981a.setTransitionState(SearchView.c.SHOWN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        e eVar = this.f54977a;
        eVar.f54983c.setVisibility(0);
        SearchBar searchBar = eVar.f54994o;
        searchBar.f54931C0.getClass();
        View centerView = searchBar.getCenterView();
        if (centerView instanceof Xe.a) {
            ((Xe.a) centerView).a();
        }
        if (centerView != 0) {
            centerView.setAlpha(0.0f);
        }
    }
}
