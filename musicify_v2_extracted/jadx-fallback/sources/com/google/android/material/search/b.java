package com.google.android.material.search;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends android.animation.AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.search.e f54978a;

    public b(com.google.android.material.search.e r1) {
            r0 = this;
            r0.f54978a = r1
            r0.<init>()
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator r2) {
            r1 = this;
            com.google.android.material.search.e r1 = r1.f54978a
            com.google.android.material.internal.ClippableRoundedCornerLayout r2 = r1.f54983c
            r0 = 8
            r2.setVisibility(r0)
            com.google.android.material.search.SearchView r2 = r1.f54981a
            boolean r2 = r2.g()
            if (r2 != 0) goto L16
            com.google.android.material.search.SearchView r2 = r1.f54981a
            r2.f()
        L16:
            com.google.android.material.search.SearchView r1 = r1.f54981a
            com.google.android.material.search.SearchView$c r2 = com.google.android.material.search.SearchView.c.HIDDEN
            r1.setTransitionState(r2)
            return
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator r1) {
            r0 = this;
            com.google.android.material.search.e r0 = r0.f54978a
            com.google.android.material.search.SearchView r0 = r0.f54981a
            com.google.android.material.search.SearchView$c r1 = com.google.android.material.search.SearchView.c.HIDING
            r0.setTransitionState(r1)
            return
    }
}
