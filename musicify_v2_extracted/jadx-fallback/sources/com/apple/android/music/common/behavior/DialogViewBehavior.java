package com.apple.android.music.common.behavior;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DialogViewBehavior<V extends android.view.View> extends com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior {
    public DialogViewBehavior(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final float f(android.view.View r2) {
            r1 = this;
            int r1 = r2.getId()
            r0 = 2131362558(0x7f0a02fe, float:1.83449E38)
            if (r1 != r0) goto L14
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            int r1 = r2.getChildCount()
            if (r1 <= 0) goto L14
            r1 = 1056964608(0x3f000000, float:0.5)
            return r1
        L14:
            r1 = 0
            return r1
    }

    @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean g(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, android.view.View r3) {
            r0 = this;
            int r0 = r3.getId()
            r1 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            if (r0 == r1) goto L1f
            int r0 = r3.getId()
            r1 = 2131362150(0x7f0a0166, float:1.8344072E38)
            if (r1 == r0) goto L1f
            r0 = 2131362151(0x7f0a0167, float:1.8344074E38)
            int r1 = r3.getId()
            if (r0 != r1) goto L1c
            goto L1f
        L1c:
            boolean r0 = r3 instanceof com.google.android.material.appbar.AppBarLayout
            return r0
        L1f:
            r0 = 0
            return r0
    }
}
