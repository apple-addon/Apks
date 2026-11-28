package com.apple.android.music.player.fragment;

import android.view.View;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC13801r0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerMainFragment f48158a;

    public RunnableC13801r0(PlayerMainFragment playerMainFragment) {
        this.f48158a = playerMainFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PlayerMainFragment playerMainFragment = this.f48158a;
        if (playerMainFragment.isAdded()) {
            View viewM17388f1 = PlayerMainFragment.m17388f1(playerMainFragment);
            if (viewM17388f1 != null) {
                playerMainFragment.f47917a0.m17407f(viewM17388f1);
            }
            BottomSheetBehavior<View> bottomSheetBehavior = playerMainFragment.f47920c;
            PlayerMainFragment.C13742i c13742i = playerMainFragment.f47917a0;
            if (c13742i != null) {
                bottomSheetBehavior.m22235I(c13742i);
                bottomSheetBehavior.m22251x(playerMainFragment.f47917a0);
                View view = playerMainFragment.getView();
                if (view != null) {
                    playerMainFragment.f47917a0.mo15935c((View) view.getParent(), bottomSheetBehavior.f55859n0);
                }
            }
            playerMainFragment.f47934y.f47670T = bottomSheetBehavior;
            ComponentCallbacksC9028o componentCallbacksC9028oM17395m1 = playerMainFragment.m17395m1();
            if (componentCallbacksC9028oM17395m1 instanceof AbstractC13790m) {
                ((AbstractC13790m) componentCallbacksC9028oM17395m1).f48088a.f47670T = bottomSheetBehavior;
            }
        }
    }
}
