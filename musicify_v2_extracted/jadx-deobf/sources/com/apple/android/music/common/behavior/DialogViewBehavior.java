package com.apple.android.music.common.behavior;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.apple.android.music.R;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DialogViewBehavior<V extends View> extends AppBarLayout.ScrollingViewBehavior {
    public DialogViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: f */
    public final float mo11613f(View view) {
        return (view.getId() != R.id.dialog_view || ((ViewGroup) view).getChildCount() <= 0) ? 0.0f : 0.5f;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: g */
    public final boolean mo11614g(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view2.getId() == R.id.app_bar_layout || R.id.bottom_navigation_root_flat == view2.getId() || R.id.bottom_navigation_root_stacked == view2.getId()) {
            return false;
        }
        return view2 instanceof AppBarLayout;
    }
}
