package com.apple.android.music.player.fragment;

import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerMainFragment f46884a;

    public r0(PlayerMainFragment playerMainFragment) {
        this.f46884a = playerMainFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PlayerMainFragment playerMainFragment = this.f46884a;
        if (playerMainFragment.isAdded()) {
            View viewF1 = PlayerMainFragment.f1(playerMainFragment);
            if (viewF1 != null) {
                playerMainFragment.f46646a0.f(viewF1);
            }
            BottomSheetBehavior<View> bottomSheetBehavior = playerMainFragment.f46649c;
            PlayerMainFragment.i iVar = playerMainFragment.f46646a0;
            if (iVar != null) {
                bottomSheetBehavior.I(iVar);
                bottomSheetBehavior.x(playerMainFragment.f46646a0);
                View view = playerMainFragment.getView();
                if (view != null) {
                    playerMainFragment.f46646a0.c((View) view.getParent(), bottomSheetBehavior.f54409n0);
                }
            }
            playerMainFragment.f46662y.f46399T = bottomSheetBehavior;
            ComponentCallbacksC2867o componentCallbacksC2867oM1 = playerMainFragment.m1();
            if (componentCallbacksC2867oM1 instanceof AbstractC3918m) {
                ((AbstractC3918m) componentCallbacksC2867oM1).f46816a.f46399T = bottomSheetBehavior;
            }
        }
    }
}
