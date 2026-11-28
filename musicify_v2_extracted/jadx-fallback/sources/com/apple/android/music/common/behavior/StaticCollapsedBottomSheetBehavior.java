package com.apple.android.music.common.behavior;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class StaticCollapsedBottomSheetBehavior<V extends android.view.View> extends com.apple.android.music.player.PlayerBottomSheetBehavior<V> {

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public android.view.View f41349L0;

    public StaticCollapsedBottomSheetBehavior(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r1 = 3
            r0.M(r1)
            return
    }

    @Override // com.apple.android.music.player.PlayerBottomSheetBehavior, com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean l(androidx.coordinatorlayout.widget.CoordinatorLayout r5, V r6, android.view.MotionEvent r7) {
            r4 = this;
            float r5 = r4.f46094H0
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            r6 = 0
            if (r5 <= 0) goto L3a
            android.view.View r4 = r4.f41349L0
            if (r4 == 0) goto L3a
            float r5 = r7.getRawX()
            int r5 = java.lang.Math.round(r5)
            float r7 = r7.getRawY()
            int r7 = java.lang.Math.round(r7)
            r0 = 2
            int[] r0 = new int[r0]
            r4.getLocationOnScreen(r0)
            r1 = r0[r6]
            r2 = 1
            r0 = r0[r2]
            int r3 = r4.getWidth()
            int r4 = r4.getHeight()
            if (r5 < r1) goto L3a
            int r1 = r1 + r3
            if (r5 > r1) goto L3a
            if (r7 < r0) goto L3a
            int r0 = r0 + r4
            if (r7 > r0) goto L3a
            return r2
        L3a:
            return r6
    }

    @Override // com.apple.android.music.player.PlayerBottomSheetBehavior, com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean m(androidx.coordinatorlayout.widget.CoordinatorLayout r2, V r3, int r4) {
            r1 = this;
            r0 = 2131362152(0x7f0a0168, float:1.8344077E38)
            android.view.View r0 = r3.findViewById(r0)
            r1.f41349L0 = r0
            super.m(r2, r3, r4)
            r1 = 1
            return r1
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean o(android.view.View r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean w(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2, android.view.MotionEvent r3) {
            r0 = this;
            int r0 = r3.getAction()
            if (r0 != 0) goto L4b
            boolean r0 = r2.isShown()
            if (r0 == 0) goto L4b
            boolean r0 = r2.isAttachedToWindow()
            if (r0 == 0) goto L4b
            android.content.Context r0 = r1.getContext()
            boolean r0 = r0 instanceof com.apple.android.music.common.activity.PlayerActivity
            if (r0 == 0) goto L4b
            android.content.Context r0 = r1.getContext()
            com.apple.android.music.common.activity.PlayerActivity r0 = (com.apple.android.music.common.activity.PlayerActivity) r0
            r2 = 2131362151(0x7f0a0167, float:1.8344074E38)
            android.view.View r2 = r0.findViewById(r2)
            if (r2 != 0) goto L30
            r2 = 2131362150(0x7f0a0166, float:1.8344072E38)
            android.view.View r2 = r0.findViewById(r2)
        L30:
            androidx.databinding.DataBinderMapperImpl r0 = androidx.databinding.g.f30584a
            androidx.databinding.ViewDataBinding r0 = androidx.databinding.ViewDataBinding.o(r2)
            q8.K0 r0 = (p338q8.K0) r0
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = r0.f70314b0
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L4b
            android.content.Context r0 = r1.getContext()
            com.apple.android.music.common.activity.PlayerActivity r0 = (com.apple.android.music.common.activity.PlayerActivity) r0
            com.apple.android.music.common.activity.PlayerActivity$m r1 = com.apple.android.music.common.activity.PlayerActivity.m.COLLAPSE_PLAYER
            r0.i1(r1)
        L4b:
            r0 = 1
            return r0
    }
}
