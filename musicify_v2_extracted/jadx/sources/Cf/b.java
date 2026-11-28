package Cf;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SideSheetBehavior<? extends View> f2135a;

    public b(SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.f2135a = sideSheetBehavior;
    }

    @Override // Cf.d
    public final int a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // Cf.d
    public final float b(int i10) {
        float f10 = this.f2135a.f55018y;
        return (f10 - i10) / (f10 - d());
    }

    @Override // Cf.d
    public final int c(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // Cf.d
    public final int d() {
        SideSheetBehavior<? extends View> sideSheetBehavior = this.f2135a;
        return Math.max(0, (sideSheetBehavior.f55018y - sideSheetBehavior.f55017x) - sideSheetBehavior.f54998L);
    }

    @Override // Cf.d
    public final int e() {
        return this.f2135a.f55018y;
    }

    @Override // Cf.d
    public final int f() {
        return this.f2135a.f55018y;
    }

    @Override // Cf.d
    public final int g() {
        return d();
    }

    @Override // Cf.d
    public final <V extends View> int h(V v9) {
        return v9.getLeft() - this.f2135a.f54998L;
    }

    @Override // Cf.d
    public final int i(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getRight();
    }

    @Override // Cf.d
    public final int j() {
        return 0;
    }

    @Override // Cf.d
    public final boolean k(float f10) {
        return f10 < 0.0f;
    }

    @Override // Cf.d
    public final boolean l(View view) {
        return view.getLeft() > (d() + this.f2135a.f55018y) / 2;
    }

    @Override // Cf.d
    public final boolean m(float f10, float f11) {
        if (Math.abs(f10) <= Math.abs(f11)) {
            return false;
        }
        float fAbs = Math.abs(f10);
        this.f2135a.getClass();
        return fAbs > ((float) 500);
    }

    @Override // Cf.d
    public final boolean n(View view, float f10) {
        float right = view.getRight();
        SideSheetBehavior<? extends View> sideSheetBehavior = this.f2135a;
        float fAbs = Math.abs((f10 * sideSheetBehavior.l) + right);
        sideSheetBehavior.getClass();
        return fAbs > 0.5f;
    }

    @Override // Cf.d
    public final void o(ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        marginLayoutParams.rightMargin = i10;
    }

    @Override // Cf.d
    public final void p(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        int i12 = this.f2135a.f55018y;
        if (i10 <= i12) {
            marginLayoutParams.rightMargin = i12 - i10;
        }
    }
}
