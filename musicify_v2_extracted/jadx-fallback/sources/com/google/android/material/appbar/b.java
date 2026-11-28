package com.google.android.material.appbar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p468x2.C6757a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.appbar.AppBarLayout f54303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.coordinatorlayout.widget.CoordinatorLayout f54304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.appbar.AppBarLayout.BaseBehavior f54305f;

    public b(androidx.coordinatorlayout.widget.CoordinatorLayout r1, com.google.android.material.appbar.AppBarLayout.BaseBehavior r2, com.google.android.material.appbar.AppBarLayout r3) {
            r0 = this;
            r0.f54305f = r2
            r0.f54303d = r3
            r0.f54304e = r1
            r0.<init>()
            return
    }

    @Override // p468x2.C6757a
    public final void d(android.view.View r5, p488y2.j r6) {
            r4 = this;
            android.view.View$AccessibilityDelegate r0 = r4.f82839a
            android.view.accessibility.AccessibilityNodeInfo r1 = r6.f84798a
            r0.onInitializeAccessibilityNodeInfo(r5, r1)
            java.lang.Class<android.widget.ScrollView> r5 = android.widget.ScrollView.class
            java.lang.String r5 = r5.getName()
            r6.h(r5)
            com.google.android.material.appbar.AppBarLayout r5 = r4.f54303d
            int r0 = r5.getTotalScrollRange()
            if (r0 != 0) goto L19
            goto L76
        L19:
            com.google.android.material.appbar.AppBarLayout$BaseBehavior r0 = r4.f54305f
            androidx.coordinatorlayout.widget.CoordinatorLayout r4 = r4.f54304e
            android.view.View r4 = com.google.android.material.appbar.AppBarLayout.BaseBehavior.G(r0, r4)
            if (r4 != 0) goto L24
            goto L76
        L24:
            int r1 = r5.getChildCount()
            r2 = 0
        L29:
            if (r2 >= r1) goto L76
            android.view.View r3 = r5.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            com.google.android.material.appbar.AppBarLayout$e r3 = (com.google.android.material.appbar.AppBarLayout.e) r3
            int r3 = r3.f54257a
            if (r3 == 0) goto L73
            int r1 = r0.y()
            int r2 = r5.getTotalScrollRange()
            int r2 = -r2
            r3 = 1
            if (r1 == r2) goto L4d
            y2.j$a r1 = y2.j.a.f84806j
            r6.b(r1)
            r6.k(r3)
        L4d:
            int r0 = r0.y()
            if (r0 == 0) goto L76
            r0 = -1
            boolean r4 = r4.canScrollVertically(r0)
            if (r4 == 0) goto L6a
            int r4 = r5.getDownNestedPreScrollRange()
            int r4 = -r4
            if (r4 == 0) goto L76
            y2.j$a r4 = y2.j.a.f84807k
            r6.b(r4)
            r6.k(r3)
            return
        L6a:
            y2.j$a r4 = y2.j.a.f84807k
            r6.b(r4)
            r6.k(r3)
            return
        L73:
            int r2 = r2 + 1
            goto L29
        L76:
            return
    }

    @Override // p468x2.C6757a
    public final boolean g(android.view.View r11, int r12, android.os.Bundle r13) {
            r10 = this;
            r0 = 4096(0x1000, float:5.74E-42)
            com.google.android.material.appbar.AppBarLayout r1 = r10.f54303d
            r2 = 1
            r3 = 0
            if (r12 != r0) goto Lc
            r1.setExpanded(r3)
            return r2
        Lc:
            r0 = 8192(0x2000, float:1.148E-41)
            if (r12 != r0) goto L3f
            com.google.android.material.appbar.AppBarLayout$BaseBehavior r11 = r10.f54305f
            int r12 = r11.y()
            if (r12 == 0) goto L3e
            androidx.coordinatorlayout.widget.CoordinatorLayout r12 = r10.f54304e
            android.view.View r7 = com.google.android.material.appbar.AppBarLayout.BaseBehavior.G(r11, r12)
            r11 = -1
            boolean r11 = r7.canScrollVertically(r11)
            if (r11 == 0) goto L3a
            int r11 = r1.getDownNestedPreScrollRange()
            int r8 = -r11
            if (r8 == 0) goto L3e
            int[] r9 = new int[]{r3, r3}
            androidx.coordinatorlayout.widget.CoordinatorLayout r5 = r10.f54304e
            com.google.android.material.appbar.AppBarLayout r6 = r10.f54303d
            com.google.android.material.appbar.AppBarLayout$BaseBehavior r4 = r10.f54305f
            r4.J(r5, r6, r7, r8, r9)
            return r2
        L3a:
            r1.setExpanded(r2)
            return r2
        L3e:
            return r3
        L3f:
            boolean r10 = super.g(r11, r12, r13)
            return r10
    }
}
