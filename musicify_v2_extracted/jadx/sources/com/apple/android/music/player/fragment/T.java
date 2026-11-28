package com.apple.android.music.player.fragment;

import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.views.AlphaGradientFrameLayout;
import p338q8.X4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46719a;

    public T(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46719a = playerLyricsViewFragment;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f46719a;
        if (i15 != i11 || i17 != i13 || i14 != i10 || i16 != i12) {
            int[] iArr = {i - i, i - i};
            playerLyricsViewFragment.f46566l0.f71518r0.getLocationOnScreen(iArr);
            int i18 = iArr[0];
            int i19 = iArr[1];
            playerLyricsViewFragment.f46566l0.f71504d0.getLocationOnScreen(iArr);
            int i20 = iArr[0];
            int i21 = iArr[1];
            int dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.lyrics_vocal_attenuation_mask_padding);
            int paddingTop = (view.getPaddingTop() + iArr[1]) - dimensionPixelSize;
            int height = ((playerLyricsViewFragment.f46566l0.f71518r0.getHeight() + iArr[1]) - view.getPaddingBottom()) + dimensionPixelSize;
            int paddingLeft = (view.getPaddingLeft() + iArr[0]) - dimensionPixelSize;
            int width = ((playerLyricsViewFragment.f46566l0.f71518r0.getWidth() + iArr[0]) - view.getPaddingRight()) + dimensionPixelSize;
            AlphaGradientFrameLayout alphaGradientFrameLayout = playerLyricsViewFragment.f46566l0.f71510j0;
            if (alphaGradientFrameLayout.getResources().getBoolean(R.bool.isrtl)) {
                if (alphaGradientFrameLayout.f42186j != paddingTop || alphaGradientFrameLayout.f42188k != height || alphaGradientFrameLayout.l != paddingLeft || alphaGradientFrameLayout.f42194x != width) {
                    alphaGradientFrameLayout.f42186j = paddingTop;
                    alphaGradientFrameLayout.f42188k = height;
                    alphaGradientFrameLayout.l = paddingLeft;
                    alphaGradientFrameLayout.f42194x = width;
                    alphaGradientFrameLayout.f42192n0 |= 4;
                }
                if (alphaGradientFrameLayout.f42192n0 != 0) {
                    alphaGradientFrameLayout.invalidate();
                }
            } else {
                if (alphaGradientFrameLayout.f42195y != paddingTop || alphaGradientFrameLayout.f42161H != height || alphaGradientFrameLayout.f42162L != paddingLeft || alphaGradientFrameLayout.f42163M != width) {
                    alphaGradientFrameLayout.f42195y = paddingTop;
                    alphaGradientFrameLayout.f42161H = height;
                    alphaGradientFrameLayout.f42162L = paddingLeft;
                    alphaGradientFrameLayout.f42163M = width;
                    alphaGradientFrameLayout.f42192n0 |= 8;
                }
                if (alphaGradientFrameLayout.f42192n0 != 0) {
                    alphaGradientFrameLayout.invalidate();
                }
            }
        }
        X4 x10 = playerLyricsViewFragment.f46566l0;
        x10.f71510j0.setEndGradientCornerRadius(x10.f71518r0.getRadius());
    }
}
