package com.google.android.material.transformation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public class FabTransformationSheetBehavior extends com.google.android.material.transformation.FabTransformationBehavior {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.util.HashMap f55367j;

    public FabTransformationSheetBehavior() {
            r0 = this;
            r0.<init>()
            return
    }

    public FabTransformationSheetBehavior(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    public final com.google.android.material.transformation.FabTransformationBehavior.b E(android.content.Context r1, boolean r2) {
            r0 = this;
            if (r2 == 0) goto L6
            r0 = 2130837537(0x7f020021, float:1.728003E38)
            goto L9
        L6:
            r0 = 2130837536(0x7f020020, float:1.7280029E38)
        L9:
            com.google.android.material.transformation.FabTransformationBehavior$b r2 = new com.google.android.material.transformation.FabTransformationBehavior$b
            r2.<init>()
            Xe.h r0 = Xe.h.b(r1, r0)
            r2.f55361a = r0
            C4.f r0 = new C4.f
            r1 = 6
            r0.<init>(r1)
            r2.f55362b = r0
            return r2
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    public final void x(android.view.View r9, android.view.View r10, boolean r11, boolean r12) {
            r8 = this;
            r0 = 1
            android.view.ViewParent r1 = r10.getParent()
            boolean r2 = r1 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout
            if (r2 != 0) goto Lb
            goto L76
        Lb:
            androidx.coordinatorlayout.widget.CoordinatorLayout r1 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r1
            int r2 = r1.getChildCount()
            if (r11 == 0) goto L1a
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>(r2)
            r8.f55367j = r3
        L1a:
            r3 = 0
            r4 = r3
        L1c:
            if (r4 >= r2) goto L71
            android.view.View r5 = r1.getChildAt(r4)
            android.view.ViewGroup$LayoutParams r6 = r5.getLayoutParams()
            boolean r6 = r6 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
            if (r6 == 0) goto L38
            android.view.ViewGroup$LayoutParams r6 = r5.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r6
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r6 = r6.f30459a
            boolean r6 = r6 instanceof com.google.android.material.transformation.FabTransformationScrimBehavior
            if (r6 == 0) goto L38
            r6 = r0
            goto L39
        L38:
            r6 = r3
        L39:
            if (r5 == r10) goto L6f
            if (r6 == 0) goto L3e
            goto L6f
        L3e:
            if (r11 != 0) goto L5c
            java.util.HashMap r6 = r8.f55367j
            if (r6 == 0) goto L6f
            boolean r6 = r6.containsKey(r5)
            if (r6 == 0) goto L6f
            java.util.HashMap r6 = r8.f55367j
            java.lang.Object r6 = r6.get(r5)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            java.util.WeakHashMap<android.view.View, x2.Q> r7 = p468x2.E.f82782a
            r5.setImportantForAccessibility(r6)
            goto L6f
        L5c:
            java.util.HashMap r6 = r8.f55367j
            int r7 = r5.getImportantForAccessibility()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6.put(r5, r7)
            java.util.WeakHashMap<android.view.View, x2.Q> r6 = p468x2.E.f82782a
            r6 = 4
            r5.setImportantForAccessibility(r6)
        L6f:
            int r4 = r4 + r0
            goto L1c
        L71:
            if (r11 != 0) goto L76
            r0 = 0
            r8.f55367j = r0
        L76:
            super.x(r9, r10, r11, r12)
            return
    }
}
