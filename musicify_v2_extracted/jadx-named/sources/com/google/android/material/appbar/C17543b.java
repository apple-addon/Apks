package com.google.android.material.appbar;

import android.os.Bundle;
import android.view.View;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p943x2.C24879a;
import p965y2.C25281j;

/* JADX INFO: renamed from: com.google.android.material.appbar.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17543b extends C24879a {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AppBarLayout f55751d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ CoordinatorLayout f55752e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AppBarLayout.BaseBehavior f55753f;

    public C17543b(CoordinatorLayout coordinatorLayout, AppBarLayout.BaseBehavior baseBehavior, AppBarLayout appBarLayout) {
        this.f55753f = baseBehavior;
        this.f55751d = appBarLayout;
        this.f55752e = coordinatorLayout;
    }

    @Override // p943x2.C24879a
    /* JADX INFO: renamed from: d */
    public final void mo1513d(View view, C25281j c25281j) {
        AppBarLayout.BaseBehavior baseBehavior;
        View viewM22195G;
        this.f84688a.onInitializeAccessibilityNodeInfo(view, c25281j.f86683a);
        c25281j.m31342h(ScrollView.class.getName());
        AppBarLayout appBarLayout = this.f55751d;
        if (appBarLayout.getTotalScrollRange() == 0 || (viewM22195G = AppBarLayout.BaseBehavior.m22195G((baseBehavior = this.f55753f), this.f55752e)) == null) {
            return;
        }
        int childCount = appBarLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((AppBarLayout.C17535e) appBarLayout.getChildAt(i10).getLayoutParams()).f55704a != 0) {
                if (baseBehavior.mo10443y() != (-appBarLayout.getTotalScrollRange())) {
                    c25281j.m31337b(C25281j.a.f86691j);
                    c25281j.m31345k(true);
                }
                if (baseBehavior.mo10443y() != 0) {
                    if (!viewM22195G.canScrollVertically(-1)) {
                        c25281j.m31337b(C25281j.a.f86692k);
                        c25281j.m31345k(true);
                        return;
                    } else {
                        if ((-appBarLayout.getDownNestedPreScrollRange()) != 0) {
                            c25281j.m31337b(C25281j.a.f86692k);
                            c25281j.m31345k(true);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
        }
    }

    @Override // p943x2.C24879a
    /* JADX INFO: renamed from: g */
    public final boolean mo1514g(View view, int i10, Bundle bundle) {
        AppBarLayout appBarLayout = this.f55751d;
        if (i10 == 4096) {
            appBarLayout.setExpanded(false);
            return true;
        }
        if (i10 != 8192) {
            return super.mo1514g(view, i10, bundle);
        }
        AppBarLayout.BaseBehavior baseBehavior = this.f55753f;
        if (baseBehavior.mo10443y() != 0) {
            View viewM22195G = AppBarLayout.BaseBehavior.m22195G(baseBehavior, this.f55752e);
            if (!viewM22195G.canScrollVertically(-1)) {
                appBarLayout.setExpanded(true);
                return true;
            }
            int i11 = -appBarLayout.getDownNestedPreScrollRange();
            if (i11 != 0) {
                CoordinatorLayout coordinatorLayout = this.f55752e;
                AppBarLayout appBarLayout2 = this.f55751d;
                this.f55753f.m22199J(coordinatorLayout, appBarLayout2, viewM22195G, i11, new int[]{0, 0});
                return true;
            }
        }
        return false;
    }
}
