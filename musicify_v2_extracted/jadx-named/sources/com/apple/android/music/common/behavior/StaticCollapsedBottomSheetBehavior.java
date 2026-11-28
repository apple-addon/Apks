package com.apple.android.music.common.behavior;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.C8878g;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.player.PlayerBottomSheetBehavior;
import p829q8.AbstractC22040K0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class StaticCollapsedBottomSheetBehavior<V extends View> extends PlayerBottomSheetBehavior<V> {

    /* JADX INFO: renamed from: L0 */
    public View f42541L0;

    public StaticCollapsedBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m22239M(3);
    }

    @Override // com.apple.android.music.player.PlayerBottomSheetBehavior, com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: l */
    public final boolean mo10434l(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        View view;
        if (this.f47362H0 > 0.0f && (view = this.f42541L0) != null) {
            int iRound = Math.round(motionEvent.getRawX());
            int iRound2 = Math.round(motionEvent.getRawY());
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i10 = iArr[0];
            int i11 = iArr[1];
            int width = view.getWidth();
            int height = view.getHeight();
            if (iRound >= i10 && iRound <= i10 + width && iRound2 >= i11 && iRound2 <= i11 + height) {
                return true;
            }
        }
        return false;
    }

    @Override // com.apple.android.music.player.PlayerBottomSheetBehavior, com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: m */
    public final boolean mo10441m(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        this.f42541L0 = v9.findViewById(R.id.bottom_navigation_tabs_frame);
        super.mo10441m(coordinatorLayout, v9, i10);
        return true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: o */
    public final boolean mo11619o(View view) {
        return false;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: w */
    public final boolean mo10435w(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || !v9.isShown() || !v9.isAttachedToWindow() || !(coordinatorLayout.getContext() instanceof PlayerActivity)) {
            return true;
        }
        PlayerActivity playerActivity = (PlayerActivity) coordinatorLayout.getContext();
        View viewFindViewById = playerActivity.findViewById(R.id.bottom_navigation_root_stacked);
        if (viewFindViewById == null) {
            viewFindViewById = playerActivity.findViewById(R.id.bottom_navigation_root_flat);
        }
        DataBinderMapperImpl dataBinderMapperImpl = C8878g.f31038a;
        if (((AbstractC22040K0) ViewDataBinding.m11676o(viewFindViewById)).f72022b0.getVisibility() != 0) {
            return true;
        }
        ((PlayerActivity) coordinatorLayout.getContext()).m15996i1(PlayerActivity.EnumC11784m.COLLAPSE_PLAYER);
        return true;
    }
}
