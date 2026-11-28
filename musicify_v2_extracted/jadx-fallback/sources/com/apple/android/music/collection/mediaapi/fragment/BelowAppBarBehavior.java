package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/BelowAppBarBehavior;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$c;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BelowAppBarBehavior extends androidx.coordinatorlayout.widget.CoordinatorLayout.c<android.view.View> {
    public BelowAppBarBehavior(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3)
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean g(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, android.view.View r3) {
            r0 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r3 instanceof com.google.android.material.appbar.AppBarLayout
            return r0
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean i(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, android.view.View r3) {
            r0 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "dependency"
            kotlin.jvm.internal.l.g(r3, r0)
            float r0 = r3.getY()
            int r1 = r3.getHeight()
            float r1 = (float) r1
            float r0 = r0 + r1
            android.view.ViewGroup$LayoutParams r1 = r3.getLayoutParams()
            boolean r3 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r3 == 0) goto L1f
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            goto L20
        L1f:
            r1 = 0
        L20:
            if (r1 == 0) goto L25
            int r1 = r1.bottomMargin
            goto L26
        L25:
            r1 = 0
        L26:
            float r1 = (float) r1
            float r0 = r0 + r1
            r2.setTranslationY(r0)
            r0 = 1
            return r0
    }
}
