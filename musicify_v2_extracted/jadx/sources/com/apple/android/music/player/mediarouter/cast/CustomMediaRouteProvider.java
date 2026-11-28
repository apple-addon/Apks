package com.apple.android.music.player.mediarouter.cast;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.mediarouter.app.l;
import androidx.mediarouter.app.m;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomMediaRouteProvider extends androidx.mediarouter.app.b {

    /* JADX INFO: compiled from: MusicApp */
    public static class ThemeableMediaRouteControllerDialogFragment extends l {
        @Override // androidx.mediarouter.app.l
        public androidx.mediarouter.app.i onCreateControllerDialog(Context context, Bundle bundle) {
            return new androidx.mediarouter.app.i(context, R.style.AppTheme_CastDialog);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class ThemeableMediaRouteDialogFactory extends m {
        @Override // androidx.mediarouter.app.m
        public androidx.mediarouter.app.e onCreateChooserDialogFragment() {
            return new ThemeableMediaRouterChooserDialogFragment();
        }

        @Override // androidx.mediarouter.app.m
        public l onCreateControllerDialogFragment() {
            return new ThemeableMediaRouteControllerDialogFragment();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class ThemeableMediaRouterChooserDialogFragment extends androidx.mediarouter.app.e {
        @Override // androidx.mediarouter.app.e
        public androidx.mediarouter.app.d onCreateChooserDialog(Context context, Bundle bundle) {
            return new androidx.mediarouter.app.d(context, R.style.AppTheme_CastDialog);
        }
    }

    public CustomMediaRouteProvider(Context context) {
        super(context);
        setDialogFactory(new ThemeableMediaRouteDialogFactory());
    }

    @Override // androidx.mediarouter.app.b, p468x2.AbstractC6758b
    public View onCreateActionView() {
        return super.onCreateActionView();
    }

    @Override // androidx.mediarouter.app.b
    public androidx.mediarouter.app.c onCreateMediaRouteButton() {
        CustomMediaRouteButton customMediaRouteButton = new CustomMediaRouteButton(getContext());
        int dimensionPixelSize = customMediaRouteButton.getResources().getDimensionPixelSize(R.dimen.default_padding);
        customMediaRouteButton.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        return customMediaRouteButton;
    }
}
