package p059Cf;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: renamed from: Cf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0629a extends AbstractC0632d {

    /* JADX INFO: renamed from: a */
    public final SideSheetBehavior<? extends View> f2131a;

    public C0629a(SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.f2131a = sideSheetBehavior;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: a */
    public final int mo1190a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: b */
    public final float mo1191b(int i10) {
        float fMo1194e = mo1194e();
        return (i10 - fMo1194e) / (mo1193d() - fMo1194e);
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: c */
    public final int mo1192c(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: d */
    public final int mo1193d() {
        SideSheetBehavior<? extends View> sideSheetBehavior = this.f2131a;
        return Math.max(0, sideSheetBehavior.f56461H + sideSheetBehavior.f56462L);
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: e */
    public final int mo1194e() {
        SideSheetBehavior<? extends View> sideSheetBehavior = this.f2131a;
        return (-sideSheetBehavior.f56482x) - sideSheetBehavior.f56462L;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: f */
    public final int mo1195f() {
        return this.f2131a.f56462L;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: g */
    public final int mo1196g() {
        return -this.f2131a.f56482x;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: h */
    public final <V extends View> int mo1197h(V v9) {
        return v9.getRight() + this.f2131a.f56462L;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: i */
    public final int mo1198i(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getLeft();
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: j */
    public final int mo1199j() {
        return 1;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: k */
    public final boolean mo1200k(float f10) {
        return f10 > 0.0f;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: l */
    public final boolean mo1201l(View view) {
        return view.getRight() < (mo1193d() - mo1194e()) / 2;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: m */
    public final boolean mo1202m(float f10, float f11) {
        if (Math.abs(f10) <= Math.abs(f11)) {
            return false;
        }
        float fAbs = Math.abs(f10);
        this.f2131a.getClass();
        return fAbs > ((float) 500);
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: n */
    public final boolean mo1203n(View view, float f10) {
        float left = view.getLeft();
        SideSheetBehavior<? extends View> sideSheetBehavior = this.f2131a;
        float fAbs = Math.abs((f10 * sideSheetBehavior.f56481l) + left);
        sideSheetBehavior.getClass();
        return fAbs > 0.5f;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: o */
    public final void mo1204o(ViewGroup.MarginLayoutParams marginLayoutParams, int i10) {
        marginLayoutParams.leftMargin = i10;
    }

    @Override // p059Cf.AbstractC0632d
    /* JADX INFO: renamed from: p */
    public final void mo1205p(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        if (i10 <= this.f2131a.f56483y) {
            marginLayoutParams.leftMargin = i11;
        }
    }
}
