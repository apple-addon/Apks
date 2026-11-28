package com.apple.android.music.common.behavior;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.g;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.player.PlayerBottomSheetBehavior;
import p338q8.K0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class StaticCollapsedBottomSheetBehavior<V extends View> extends PlayerBottomSheetBehavior<V> {

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public View f41349L0;

    public StaticCollapsedBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        M(3);
    }

    @Override // com.apple.android.music.player.PlayerBottomSheetBehavior, com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean l(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        View view;
        if (this.f46094H0 > 0.0f && (view = this.f41349L0) != null) {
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

    @Override // com.apple.android.music.player.PlayerBottomSheetBehavior, com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean m(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        this.f41349L0 = v9.findViewById(R.id.bottom_navigation_tabs_frame);
        super.m(coordinatorLayout, v9, i10);
        return true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean o(View view) {
        return false;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean w(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || !v9.isShown() || !v9.isAttachedToWindow() || !(coordinatorLayout.getContext() instanceof PlayerActivity)) {
            return true;
        }
        PlayerActivity playerActivity = (PlayerActivity) coordinatorLayout.getContext();
        View viewFindViewById = playerActivity.findViewById(R.id.bottom_navigation_root_stacked);
        if (viewFindViewById == null) {
            viewFindViewById = playerActivity.findViewById(R.id.bottom_navigation_root_flat);
        }
        DataBinderMapperImpl dataBinderMapperImpl = g.f30584a;
        if (((K0) ViewDataBinding.o(viewFindViewById)).f70314b0.getVisibility() != 0) {
            return true;
        }
        ((PlayerActivity) coordinatorLayout.getContext()).i1(PlayerActivity.m.COLLAPSE_PLAYER);
        return true;
    }
}
