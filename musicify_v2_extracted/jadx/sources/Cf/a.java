package Cf;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SideSheetBehavior<? extends View> f2134a;

    public a(SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.f2134a = sideSheetBehavior;
    }

    @Override // Cf.d
    public final int a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // Cf.d
    public final float b(int i10) {
        float fE = e();
        return (i10 - fE) / (d() - fE);
    }

    @Override // Cf.d
    public final int c(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // Cf.d
    public final int d() {
        SideSheetBehavior<? extends View> sideSheetBehavior = this.f2134a;
        return Math.max(0, sideSheetBehavior.f54997H + sideSheetBehavior.f54998L);
    }

    @Override // Cf.d
    public final int e() {
        SideSheetBehavior<? extends View> sideSheetBehavior = this.f2134a;
        return (-sideSheetBehavior.f55017x) - sideSheetBehavior.f54998L;
    }

    @Override // Cf.d
    public final int f() {
        return this.f2134a.f54998L;
    }

    @Override // Cf.d
    public final int g() {
        return -this.f2134a.f55017x;
    }

    @Override // Cf.d
    public final <V extends View> int h(V v9) {
        return v9.getRight() + this.f2134a.f54998L;
    }

    @Override // Cf.d
    public final int i(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getLeft();
    }

    @Override // Cf.d
    public final int j() {
        return 1;
    }

    @Override // Cf.d
    public final boolean k(float f10) {
        return f10 > 0.0f;
    }

    @Override // Cf.d
    public final boolean l(View view) {
        return view.getRight() < (d() - e()) / 2;
    }

    @Override // Cf.d
    public final boolean m(float f10, float f11) {
        if (Math.abs(f10) <= Math.abs(f11)) {
            return false;
        }
        float fAbs = Math.abs(f10);
        this.f2134a.getClass();
        return fAbs > ((float) 500);
    }

    @Override // Cf.d
    public final boolean n(View view, float f10) {
        float left = view.getLeft();
        SideSheetBehavior<? extends View> sideSheetBehavior = this.f2134a;
        float fAbs = Math.abs((f10 * sideSheetBehavior.l) + left);
        sideSheetBehavior.getClass();
        return fAbs > 0.5f;
    }

    @Override // Cf.d
    public final void o(ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        marginLayoutParams.leftMargin = i10;
    }

    @Override // Cf.d
    public final void p(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        if (i10 <= this.f2134a.f55018y) {
            marginLayoutParams.leftMargin = i11;
        }
    }
}
