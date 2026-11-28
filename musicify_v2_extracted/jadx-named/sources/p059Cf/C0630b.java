package p059Cf;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: renamed from: Cf.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0630b extends AbstractC0632d {

    /* JADX INFO: renamed from: a */
    public final SideSheetBehavior<? extends View> f2132a;

    public C0630b(SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.f2132a = sideSheetBehavior;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: a */
    public final int mo1190a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: b */
    public final float mo1191b(int i10) {
        float f10 = this.f2132a.f56483y;
        return (f10 - i10) / (f10 - mo1193d());
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: c */
    public final int mo1192c(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: d */
    public final int mo1193d() {
        SideSheetBehavior<? extends View> sideSheetBehavior = this.f2132a;
        return Math.max(0, (sideSheetBehavior.f56483y - sideSheetBehavior.f56482x) - sideSheetBehavior.f56462L);
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: e */
    public final int mo1194e() {
        return this.f2132a.f56483y;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: f */
    public final int mo1195f() {
        return this.f2132a.f56483y;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: g */
    public final int mo1196g() {
        return mo1193d();
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: h */
    public final <V extends View> int mo1197h(V v9) {
        return v9.getLeft() - this.f2132a.f56462L;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: i */
    public final int mo1198i(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getRight();
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: j */
    public final int mo1199j() {
        return 0;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: k */
    public final boolean mo1200k(float f10) {
        return f10 < 0.0f;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: l */
    public final boolean mo1201l(View view) {
        return view.getLeft() > (mo1193d() + this.f2132a.f56483y) / 2;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: m */
    public final boolean mo1202m(float f10, float f11) {
        if (Math.abs(f10) <= Math.abs(f11)) {
            return false;
        }
        float fAbs = Math.abs(f10);
        this.f2132a.getClass();
        return fAbs > ((float) 500);
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: n */
    public final boolean mo1203n(View view, float f10) {
        float right = view.getRight();
        SideSheetBehavior<? extends View> sideSheetBehavior = this.f2132a;
        float fAbs = Math.abs((f10 * sideSheetBehavior.f56481l) + right);
        sideSheetBehavior.getClass();
        return fAbs > 0.5f;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: o */
    public final void mo1204o(ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        marginLayoutParams.rightMargin = i10;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: p */
    public final void mo1205p(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        int i12 = this.f2132a.f56483y;
        if (i10 <= i12) {
            marginLayoutParams.rightMargin = i12 - i10;
        }
    }
}
