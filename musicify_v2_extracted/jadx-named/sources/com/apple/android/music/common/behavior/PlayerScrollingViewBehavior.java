package com.apple.android.music.common.behavior;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.apple.android.music.R;
import com.apple.android.music.common.views.DialogFrameLayout;
import com.apple.android.music.player.PlayerBottomSheetBehavior;
import com.apple.android.music.utils.C15564i;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

    /* JADX INFO: renamed from: g */
    public int f42538g;

    /* JADX INFO: renamed from: h */
    public int f42539h;

    /* JADX INFO: renamed from: j */
    public boolean f42540j;

    public PlayerScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f42538g = -1;
        this.f42539h = -1;
        C15564i c15564i = C15564i.f52666a;
        C19981l.m26525g(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.actionBarSize});
        C19981l.m26524f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0082  */
    /* JADX WARN: Code duplicated, block: B:33:0x008d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:35:0x0094  */
    @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: g */
    public final boolean mo11614g(CoordinatorLayout coordinatorLayout, View view, View view2) {
        View viewFindViewById;
        int i10;
        int dimensionPixelOffset;
        int dimensionPixelOffset2;
        View viewFindViewById2;
        if (R.id.bottom_navigation_root_flat == view2.getId() || R.id.bottom_navigation_root_stacked == view2.getId()) {
            if (view2.getVisibility() != 8) {
                if (this.f42538g != -1) {
                    View viewFindViewById3 = view2.findViewById(R.id.player_sheet_container);
                    if ((viewFindViewById3 != null ? ((PlayerBottomSheetBehavior) BottomSheetBehavior.m22228D(viewFindViewById3)).f55859n0 : -1) != this.f42539h) {
                        viewFindViewById = view2.findViewById(R.id.player_sheet_container);
                        if (viewFindViewById != null) {
                            i10 = ((PlayerBottomSheetBehavior) BottomSheetBehavior.m22228D(viewFindViewById)).f55859n0;
                        } else {
                            i10 = -1;
                        }
                        this.f42539h = i10;
                        dimensionPixelOffset = view2.getContext().getResources().getDimensionPixelOffset(R.dimen.miniplayer_height);
                        dimensionPixelOffset2 = view2.getContext().getResources().getDimensionPixelOffset(R.dimen.navigation_tabs_height);
                        switch (view2.getId()) {
                            case R.id.bottom_navigation_root_flat /* 2131362150 */:
                                this.f42538g = dimensionPixelOffset2;
                                this.f42540j = false;
                                break;
                            case R.id.bottom_navigation_root_stacked /* 2131362151 */:
                                viewFindViewById2 = view2.findViewById(R.id.player_sheet_container);
                                if ((viewFindViewById2 != null ? ((PlayerBottomSheetBehavior) BottomSheetBehavior.m22228D(viewFindViewById2)).f55859n0 : -1) == 5) {
                                    this.f42538g = dimensionPixelOffset2;
                                } else {
                                    this.f42538g = dimensionPixelOffset + dimensionPixelOffset2;
                                }
                                this.f42540j = false;
                                break;
                        }
                    }
                } else {
                    viewFindViewById = view2.findViewById(R.id.player_sheet_container);
                    if (viewFindViewById != null) {
                        i10 = ((PlayerBottomSheetBehavior) BottomSheetBehavior.m22228D(viewFindViewById)).f55859n0;
                    } else {
                        i10 = -1;
                    }
                    this.f42539h = i10;
                    dimensionPixelOffset = view2.getContext().getResources().getDimensionPixelOffset(R.dimen.miniplayer_height);
                    dimensionPixelOffset2 = view2.getContext().getResources().getDimensionPixelOffset(R.dimen.navigation_tabs_height);
                    switch (view2.getId()) {
                        case R.id.bottom_navigation_root_flat /* 2131362150 */:
                            this.f42538g = dimensionPixelOffset2;
                            this.f42540j = false;
                            break;
                        case R.id.bottom_navigation_root_stacked /* 2131362151 */:
                            viewFindViewById2 = view2.findViewById(R.id.player_sheet_container);
                            if ((viewFindViewById2 != null ? ((PlayerBottomSheetBehavior) BottomSheetBehavior.m22228D(viewFindViewById2)).f55859n0 : -1) == 5) {
                                this.f42538g = dimensionPixelOffset2;
                            } else {
                                this.f42538g = dimensionPixelOffset + dimensionPixelOffset2;
                            }
                            this.f42540j = false;
                            break;
                    }
                }
            } else {
                this.f42538g = 0;
                this.f42539h = -1;
            }
            if (view2.getVisibility() != 0 && this.f42540j) {
                view.setPadding(0, 0, 0, 0);
                this.f42540j = false;
                return false;
            }
            if (view2.getVisibility() == 0 && !this.f42540j) {
                view.setPadding(0, 0, 0, Math.min(this.f42538g, coordinatorLayout.getHeight() - ((int) view2.getY())));
                this.f42540j = true;
                return false;
            }
        } else {
            if (!(R.id.app_bar_layout == view2.getId())) {
                return view2 instanceof AppBarLayout;
            }
            if (view2.getVisibility() == 0) {
                coordinatorLayout.getContext();
                return true;
            }
            if (coordinatorLayout.getParent() == null || !(coordinatorLayout.getParent() instanceof DialogFrameLayout)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: i */
    public final boolean mo11616i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (R.id.app_bar_layout == view2.getId()) {
            view2.getHeight();
        }
        if (view2.getVisibility() != 0 || (R.id.bottom_navigation_root_flat != view2.getId() && R.id.bottom_navigation_root_stacked != view2.getId())) {
            super.mo11616i(coordinatorLayout, view, view2);
            return false;
        }
        this.f42540j = true;
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), Math.min(this.f42538g, coordinatorLayout.getHeight() - ((int) view2.getY())));
        return true;
    }
}
