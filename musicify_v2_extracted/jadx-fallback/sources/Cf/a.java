package Cf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Cf.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.material.sidesheet.SideSheetBehavior<? extends android.view.View> f2134a;

    public a(com.google.android.material.sidesheet.SideSheetBehavior<? extends android.view.View> r1) {
            r0 = this;
            r0.<init>()
            r0.f2134a = r1
            return
    }

    @Override // Cf.d
    public final int a(android.view.ViewGroup.MarginLayoutParams r1) {
            r0 = this;
            int r0 = r1.leftMargin
            return r0
    }

    @Override // Cf.d
    public final float b(int r2) {
            r1 = this;
            int r0 = r1.e()
            float r0 = (float) r0
            int r1 = r1.d()
            float r1 = (float) r1
            float r1 = r1 - r0
            float r2 = (float) r2
            float r2 = r2 - r0
            float r2 = r2 / r1
            return r2
    }

    @Override // Cf.d
    public final int c(android.view.ViewGroup.MarginLayoutParams r1) {
            r0 = this;
            int r0 = r1.leftMargin
            return r0
    }

    @Override // Cf.d
    public final int d() {
            r1 = this;
            com.google.android.material.sidesheet.SideSheetBehavior<? extends android.view.View> r1 = r1.f2134a
            int r0 = r1.f54997H
            int r1 = r1.f54998L
            int r0 = r0 + r1
            r1 = 0
            int r1 = java.lang.Math.max(r1, r0)
            return r1
    }

    @Override // Cf.d
    public final int e() {
            r1 = this;
            com.google.android.material.sidesheet.SideSheetBehavior<? extends android.view.View> r1 = r1.f2134a
            int r0 = r1.f55017x
            int r0 = -r0
            int r1 = r1.f54998L
            int r0 = r0 - r1
            return r0
    }

    @Override // Cf.d
    public final int f() {
            r0 = this;
            com.google.android.material.sidesheet.SideSheetBehavior<? extends android.view.View> r0 = r0.f2134a
            int r0 = r0.f54998L
            return r0
    }

    @Override // Cf.d
    public final int g() {
            r0 = this;
            com.google.android.material.sidesheet.SideSheetBehavior<? extends android.view.View> r0 = r0.f2134a
            int r0 = r0.f55017x
            int r0 = -r0
            return r0
    }

    @Override // Cf.d
    public final <V extends android.view.View> int h(V r1) {
            r0 = this;
            int r1 = r1.getRight()
            com.google.android.material.sidesheet.SideSheetBehavior<? extends android.view.View> r0 = r0.f2134a
            int r0 = r0.f54998L
            int r1 = r1 + r0
            return r1
    }

    @Override // Cf.d
    public final int i(androidx.coordinatorlayout.widget.CoordinatorLayout r1) {
            r0 = this;
            int r0 = r1.getLeft()
            return r0
    }

    @Override // Cf.d
    public final int j() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // Cf.d
    public final boolean k(float r1) {
            r0 = this;
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L7
            r0 = 1
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // Cf.d
    public final boolean l(android.view.View r2) {
            r1 = this;
            int r2 = r2.getRight()
            int r0 = r1.d()
            int r1 = r1.e()
            int r0 = r0 - r1
            int r0 = r0 / 2
            if (r2 >= r0) goto L13
            r1 = 1
            return r1
        L13:
            r1 = 0
            return r1
    }

    @Override // Cf.d
    public final boolean m(float r2, float r3) {
            r1 = this;
            float r0 = java.lang.Math.abs(r2)
            float r3 = java.lang.Math.abs(r3)
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 <= 0) goto L1e
            float r2 = java.lang.Math.abs(r2)
            com.google.android.material.sidesheet.SideSheetBehavior<? extends android.view.View> r1 = r1.f2134a
            r1.getClass()
            r1 = 500(0x1f4, float:7.0E-43)
            float r1 = (float) r1
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 <= 0) goto L1e
            r1 = 1
            return r1
        L1e:
            r1 = 0
            return r1
    }

    @Override // Cf.d
    public final boolean n(android.view.View r2, float r3) {
            r1 = this;
            int r2 = r2.getLeft()
            float r2 = (float) r2
            com.google.android.material.sidesheet.SideSheetBehavior<? extends android.view.View> r1 = r1.f2134a
            float r0 = r1.l
            float r3 = r3 * r0
            float r3 = r3 + r2
            float r2 = java.lang.Math.abs(r3)
            r1.getClass()
            r1 = 1056964608(0x3f000000, float:0.5)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 <= 0) goto L1a
            r1 = 1
            return r1
        L1a:
            r1 = 0
            return r1
    }

    @Override // Cf.d
    public final void o(android.view.ViewGroup.MarginLayoutParams r1, int r2) {
            r0 = this;
            r1.leftMargin = r2
            return
    }

    @Override // Cf.d
    public final void p(android.view.ViewGroup.MarginLayoutParams r1, int r2, int r3) {
            r0 = this;
            com.google.android.material.sidesheet.SideSheetBehavior<? extends android.view.View> r0 = r0.f2134a
            int r0 = r0.f55018y
            if (r2 > r0) goto L8
            r1.leftMargin = r3
        L8:
            return
    }
}
