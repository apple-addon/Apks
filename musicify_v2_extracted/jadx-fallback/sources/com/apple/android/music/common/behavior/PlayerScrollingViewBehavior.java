package com.apple.android.music.common.behavior;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerScrollingViewBehavior extends com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f41346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f41347h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f41348j;

    public PlayerScrollingViewBehavior(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r2 = -1
            r0.f41346g = r2
            r0.f41347h = r2
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r1, r0)
            android.content.res.Resources$Theme r0 = r1.getTheme()
            r1 = 2130968584(0x7f040008, float:1.7545826E38)
            int[] r1 = new int[]{r1}
            android.content.res.TypedArray r0 = r0.obtainStyledAttributes(r1)
            java.lang.String r1 = "obtainStyledAttributes(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = 0
            r2 = 0
            r0.getDimension(r1, r2)
            r0.recycle()
            return
    }

    @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean g(androidx.coordinatorlayout.widget.CoordinatorLayout r8, android.view.View r9, android.view.View r10) {
            r7 = this;
            int r0 = r10.getId()
            r1 = 2131362150(0x7f0a0166, float:1.8344072E38)
            r2 = 1
            r3 = 0
            if (r1 == r0) goto L17
            r0 = 2131362151(0x7f0a0167, float:1.8344074E38)
            int r1 = r10.getId()
            if (r0 != r1) goto L15
            goto L17
        L15:
            r0 = r3
            goto L18
        L17:
            r0 = r2
        L18:
            if (r0 == 0) goto Lc8
            int r0 = r10.getVisibility()
            r1 = 8
            r4 = -1
            if (r0 != r1) goto L29
            r7.f41346g = r3
            r7.f41347h = r4
            goto L98
        L29:
            int r0 = r7.f41346g
            r1 = 2131364037(0x7f0a08c5, float:1.83479E38)
            if (r0 == r4) goto L44
            android.view.View r0 = r10.findViewById(r1)
            if (r0 == 0) goto L3f
            com.google.android.material.bottomsheet.BottomSheetBehavior r0 = com.google.android.material.bottomsheet.BottomSheetBehavior.D(r0)
            com.apple.android.music.player.PlayerBottomSheetBehavior r0 = (com.apple.android.music.player.PlayerBottomSheetBehavior) r0
            int r0 = r0.f54409n0
            goto L40
        L3f:
            r0 = r4
        L40:
            int r5 = r7.f41347h
            if (r0 == r5) goto L98
        L44:
            android.view.View r0 = r10.findViewById(r1)
            if (r0 == 0) goto L53
            com.google.android.material.bottomsheet.BottomSheetBehavior r0 = com.google.android.material.bottomsheet.BottomSheetBehavior.D(r0)
            com.apple.android.music.player.PlayerBottomSheetBehavior r0 = (com.apple.android.music.player.PlayerBottomSheetBehavior) r0
            int r0 = r0.f54409n0
            goto L54
        L53:
            r0 = r4
        L54:
            r7.f41347h = r0
            android.content.Context r0 = r10.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r5 = 2131166214(0x7f070406, float:1.7946667E38)
            int r0 = r0.getDimensionPixelOffset(r5)
            android.content.Context r5 = r10.getContext()
            android.content.res.Resources r5 = r5.getResources()
            r6 = 2131166447(0x7f0704ef, float:1.794714E38)
            int r5 = r5.getDimensionPixelOffset(r6)
            int r6 = r10.getId()
            switch(r6) {
                case 2131362150: goto L94;
                case 2131362151: goto L7c;
                default: goto L7b;
            }
        L7b:
            goto L98
        L7c:
            android.view.View r1 = r10.findViewById(r1)
            if (r1 == 0) goto L8a
            com.google.android.material.bottomsheet.BottomSheetBehavior r1 = com.google.android.material.bottomsheet.BottomSheetBehavior.D(r1)
            com.apple.android.music.player.PlayerBottomSheetBehavior r1 = (com.apple.android.music.player.PlayerBottomSheetBehavior) r1
            int r4 = r1.f54409n0
        L8a:
            r1 = 5
            if (r4 != r1) goto L90
            r7.f41346g = r5
            goto L96
        L90:
            int r0 = r0 + r5
            r7.f41346g = r0
            goto L96
        L94:
            r7.f41346g = r5
        L96:
            r7.f41348j = r3
        L98:
            int r0 = r10.getVisibility()
            if (r0 == 0) goto La8
            boolean r0 = r7.f41348j
            if (r0 == 0) goto La8
            r9.setPadding(r3, r3, r3, r3)
            r7.f41348j = r3
            return r3
        La8:
            int r0 = r10.getVisibility()
            if (r0 != 0) goto Lee
            boolean r0 = r7.f41348j
            if (r0 != 0) goto Lee
            int r0 = r7.f41346g
            int r8 = r8.getHeight()
            float r10 = r10.getY()
            int r10 = (int) r10
            int r8 = r8 - r10
            int r8 = java.lang.Math.min(r0, r8)
            r9.setPadding(r3, r3, r3, r8)
            r7.f41348j = r2
            return r3
        Lc8:
            r7 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            int r9 = r10.getId()
            if (r7 != r9) goto Ld3
            r7 = r2
            goto Ld4
        Ld3:
            r7 = r3
        Ld4:
            if (r7 == 0) goto Lf0
            int r7 = r10.getVisibility()
            if (r7 != 0) goto Le0
            r8.getContext()
            return r2
        Le0:
            android.view.ViewParent r7 = r8.getParent()
            if (r7 == 0) goto Lef
            android.view.ViewParent r7 = r8.getParent()
            boolean r7 = r7 instanceof com.apple.android.music.common.views.DialogFrameLayout
            if (r7 == 0) goto Lef
        Lee:
            return r2
        Lef:
            return r3
        Lf0:
            boolean r7 = r10 instanceof com.google.android.material.appbar.AppBarLayout
            return r7
    }

    @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean i(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, android.view.View r5) {
            r2 = this;
            int r0 = r5.getId()
            r1 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            if (r1 != r0) goto Lc
            r5.getHeight()
        Lc:
            int r0 = r5.getVisibility()
            if (r0 != 0) goto L47
            int r0 = r5.getId()
            r1 = 2131362150(0x7f0a0166, float:1.8344072E38)
            if (r1 == r0) goto L24
            r0 = 2131362151(0x7f0a0167, float:1.8344074E38)
            int r1 = r5.getId()
            if (r0 != r1) goto L47
        L24:
            r0 = 1
            r2.f41348j = r0
            int r2 = r2.f41346g
            int r3 = r3.getHeight()
            float r5 = r5.getY()
            int r5 = (int) r5
            int r3 = r3 - r5
            int r2 = java.lang.Math.min(r2, r3)
            int r3 = r4.getPaddingLeft()
            int r5 = r4.getPaddingTop()
            int r1 = r4.getPaddingRight()
            r4.setPadding(r3, r5, r1, r2)
            return r0
        L47:
            super.i(r3, r4, r5)
            r2 = 0
            return r2
    }
}
