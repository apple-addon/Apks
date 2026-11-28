package com.apple.android.music.player.fragment;

import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.views.AlphaGradientFrameLayout;
import p829q8.AbstractC22264X4;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC13759T implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f47991a;

    public ViewOnLayoutChangeListenerC13759T(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f47991a = playerLyricsViewFragment;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f47991a;
        if (i15 != i11 || i17 != i13 || i14 != i10 || i16 != i12) {
            int[] iArr = {i - i, i - i};
            playerLyricsViewFragment.f47837l0.f73226r0.getLocationOnScreen(iArr);
            int i18 = iArr[0];
            int i19 = iArr[1];
            playerLyricsViewFragment.f47837l0.f73212d0.getLocationOnScreen(iArr);
            int i20 = iArr[0];
            int i21 = iArr[1];
            int dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.lyrics_vocal_attenuation_mask_padding);
            int paddingTop = (view.getPaddingTop() + iArr[1]) - dimensionPixelSize;
            int height = ((playerLyricsViewFragment.f47837l0.f73226r0.getHeight() + iArr[1]) - view.getPaddingBottom()) + dimensionPixelSize;
            int paddingLeft = (view.getPaddingLeft() + iArr[0]) - dimensionPixelSize;
            int width = ((playerLyricsViewFragment.f47837l0.f73226r0.getWidth() + iArr[0]) - view.getPaddingRight()) + dimensionPixelSize;
            AlphaGradientFrameLayout alphaGradientFrameLayout = playerLyricsViewFragment.f47837l0.f73218j0;
            if (alphaGradientFrameLayout.getResources().getBoolean(R.bool.isrtl)) {
                if (alphaGradientFrameLayout.f43382j != paddingTop || alphaGradientFrameLayout.f43384k != height || alphaGradientFrameLayout.f43386l != paddingLeft || alphaGradientFrameLayout.f43391x != width) {
                    alphaGradientFrameLayout.f43382j = paddingTop;
                    alphaGradientFrameLayout.f43384k = height;
                    alphaGradientFrameLayout.f43386l = paddingLeft;
                    alphaGradientFrameLayout.f43391x = width;
                    alphaGradientFrameLayout.f43389n0 |= 4;
                }
                if (alphaGradientFrameLayout.f43389n0 != 0) {
                    alphaGradientFrameLayout.invalidate();
                }
            } else {
                if (alphaGradientFrameLayout.f43392y != paddingTop || alphaGradientFrameLayout.f43357H != height || alphaGradientFrameLayout.f43358L != paddingLeft || alphaGradientFrameLayout.f43359M != width) {
                    alphaGradientFrameLayout.f43392y = paddingTop;
                    alphaGradientFrameLayout.f43357H = height;
                    alphaGradientFrameLayout.f43358L = paddingLeft;
                    alphaGradientFrameLayout.f43359M = width;
                    alphaGradientFrameLayout.f43389n0 |= 8;
                }
                if (alphaGradientFrameLayout.f43389n0 != 0) {
                    alphaGradientFrameLayout.invalidate();
                }
            }
        }
        AbstractC22264X4 abstractC22264X4 = playerLyricsViewFragment.f47837l0;
        abstractC22264X4.f73218j0.setEndGradientCornerRadius(abstractC22264X4.f73226r0.getRadius());
    }
}
