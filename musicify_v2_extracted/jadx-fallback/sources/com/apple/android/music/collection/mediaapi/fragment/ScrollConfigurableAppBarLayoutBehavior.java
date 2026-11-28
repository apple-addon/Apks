package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/ScrollConfigurableAppBarLayoutBehavior;", "Lcom/google/android/material/appbar/AppBarLayout$Behavior;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScrollConfigurableAppBarLayoutBehavior extends com.google.android.material.appbar.AppBarLayout.Behavior {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f38998L;

    public ScrollConfigurableAppBarLayoutBehavior(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3)
            r2 = 1
            r1.f38998L = r2
            return
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public final boolean K(androidx.coordinatorlayout.widget.CoordinatorLayout r1, com.google.android.material.appbar.AppBarLayout r2, android.view.View r3, android.view.View r4, int r5, int r6) {
            r0 = this;
            java.lang.String r2 = "parent"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r1 = "directTargetChild"
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "target"
            kotlin.jvm.internal.l.g(r4, r1)
            boolean r0 = r0.f38998L
            return r0
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final /* bridge */ /* synthetic */ boolean u(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, android.view.View r3, android.view.View r4, int r5, int r6) {
            r0 = this;
            com.google.android.material.appbar.AppBarLayout r2 = (com.google.android.material.appbar.AppBarLayout) r2
            boolean r0 = r0.K(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // Ye.d, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean w(androidx.coordinatorlayout.widget.CoordinatorLayout r2, android.view.View r3, android.view.MotionEvent r4) {
            r1 = this;
            com.google.android.material.appbar.AppBarLayout r3 = (com.google.android.material.appbar.AppBarLayout) r3
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "child"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r1.f38998L
            if (r0 == 0) goto L1a
            boolean r1 = super.w(r2, r3, r4)
            return r1
        L1a:
            r1 = 0
            return r1
    }
}
