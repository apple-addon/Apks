package com.google.android.material.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.search.e f54977a;

    public a(com.google.android.material.search.e r1) {
            r0 = this;
            r0.f54977a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r1) {
            r0 = this;
            com.google.android.material.search.e r0 = r0.f54977a
            com.google.android.material.search.SearchView r1 = r0.f54981a
            boolean r1 = r1.g()
            if (r1 != 0) goto Lf
            com.google.android.material.search.SearchView r1 = r0.f54981a
            r1.i()
        Lf:
            com.google.android.material.search.SearchView r0 = r0.f54981a
            com.google.android.material.search.SearchView$c r1 = com.google.android.material.search.SearchView.c.SHOWN
            r0.setTransitionState(r1)
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r2) {
            r1 = this;
            com.google.android.material.search.e r1 = r1.f54977a
            com.google.android.material.internal.ClippableRoundedCornerLayout r2 = r1.f54983c
            r0 = 0
            r2.setVisibility(r0)
            com.google.android.material.search.SearchBar r1 = r1.f54994o
            zf.b r2 = r1.f54931C0
            r2.getClass()
            android.view.View r1 = r1.getCenterView()
            boolean r2 = r1 instanceof Xe.a
            if (r2 == 0) goto L1d
            r2 = r1
            Xe.a r2 = (Xe.a) r2
            r2.a()
        L1d:
            if (r1 == 0) goto L23
            r2 = 0
            r1.setAlpha(r2)
        L23:
            return
    }
}
