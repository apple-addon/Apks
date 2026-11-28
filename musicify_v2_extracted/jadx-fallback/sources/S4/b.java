package S4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final com.google.android.material.bottomsheet.BottomSheetBehavior<?> a(android.view.View r2) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            boolean r1 = r0 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.f
            if (r1 != 0) goto L1c
            android.view.ViewParent r2 = r2.getParent()
            boolean r0 = r2 instanceof android.view.View
            if (r0 == 0) goto L24
            android.view.View r2 = (android.view.View) r2
            com.google.android.material.bottomsheet.BottomSheetBehavior r2 = a(r2)
            return r2
        L1c:
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r0
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r2 = r0.f30459a
            boolean r0 = r2 instanceof com.google.android.material.bottomsheet.BottomSheetBehavior
            if (r0 != 0) goto L26
        L24:
            r2 = 0
            return r2
        L26:
            com.google.android.material.bottomsheet.BottomSheetBehavior r2 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r2
            return r2
    }
}
