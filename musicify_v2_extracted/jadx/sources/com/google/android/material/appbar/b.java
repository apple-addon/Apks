package com.google.android.material.appbar;

import android.os.Bundle;
import android.view.View;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p468x2.C6757a;
import p488y2.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends C6757a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f54303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CoordinatorLayout f54304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout.BaseBehavior f54305f;

    public b(CoordinatorLayout coordinatorLayout, AppBarLayout.BaseBehavior baseBehavior, AppBarLayout appBarLayout) {
        this.f54305f = baseBehavior;
        this.f54303d = appBarLayout;
        this.f54304e = coordinatorLayout;
    }

    @Override // p468x2.C6757a
    public final void d(View view, j jVar) {
        AppBarLayout.BaseBehavior baseBehavior;
        View viewG;
        this.f82839a.onInitializeAccessibilityNodeInfo(view, jVar.f84798a);
        jVar.h(ScrollView.class.getName());
        AppBarLayout appBarLayout = this.f54303d;
        if (appBarLayout.getTotalScrollRange() == 0 || (viewG = AppBarLayout.BaseBehavior.G((baseBehavior = this.f54305f), this.f54304e)) == null) {
            return;
        }
        int childCount = appBarLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((AppBarLayout.e) appBarLayout.getChildAt(i10).getLayoutParams()).f54257a != 0) {
                if (baseBehavior.y() != (-appBarLayout.getTotalScrollRange())) {
                    jVar.b(j.a.f84806j);
                    jVar.k(true);
                }
                if (baseBehavior.y() != 0) {
                    if (!viewG.canScrollVertically(-1)) {
                        jVar.b(j.a.f84807k);
                        jVar.k(true);
                        return;
                    } else {
                        if ((-appBarLayout.getDownNestedPreScrollRange()) != 0) {
                            jVar.b(j.a.f84807k);
                            jVar.k(true);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
        }
    }

    @Override // p468x2.C6757a
    public final boolean g(View view, int i10, Bundle bundle) {
        AppBarLayout appBarLayout = this.f54303d;
        if (i10 == 4096) {
            appBarLayout.setExpanded(false);
            return true;
        }
        if (i10 != 8192) {
            return super.g(view, i10, bundle);
        }
        AppBarLayout.BaseBehavior baseBehavior = this.f54305f;
        if (baseBehavior.y() != 0) {
            View viewG = AppBarLayout.BaseBehavior.G(baseBehavior, this.f54304e);
            if (!viewG.canScrollVertically(-1)) {
                appBarLayout.setExpanded(true);
                return true;
            }
            int i11 = -appBarLayout.getDownNestedPreScrollRange();
            if (i11 != 0) {
                CoordinatorLayout coordinatorLayout = this.f54304e;
                AppBarLayout appBarLayout2 = this.f54303d;
                this.f54305f.J(coordinatorLayout, appBarLayout2, viewG, i11, new int[]{0, 0});
                return true;
            }
        }
        return false;
    }
}
