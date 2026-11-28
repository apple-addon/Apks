package com.google.android.material.appbar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements android.animation.ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.coordinatorlayout.widget.CoordinatorLayout f54300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.appbar.AppBarLayout f54301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.appbar.AppBarLayout.BaseBehavior f54302c;

    public a(androidx.coordinatorlayout.widget.CoordinatorLayout r1, com.google.android.material.appbar.AppBarLayout.BaseBehavior r2, com.google.android.material.appbar.AppBarLayout r3) {
            r0 = this;
            r0.<init>()
            r0.f54302c = r2
            r0.f54300a = r1
            r0.f54301b = r3
            return
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(android.animation.ValueAnimator r3) {
            r2 = this;
            java.lang.Object r3 = r3.getAnimatedValue()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r2.f54300a
            com.google.android.material.appbar.AppBarLayout r1 = r2.f54301b
            com.google.android.material.appbar.AppBarLayout$BaseBehavior r2 = r2.f54302c
            r2.F(r0, r1, r3)
            return
    }
}
