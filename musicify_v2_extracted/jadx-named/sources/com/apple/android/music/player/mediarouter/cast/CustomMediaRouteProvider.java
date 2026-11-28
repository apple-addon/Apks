package com.apple.android.music.player.mediarouter.cast;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.mediarouter.app.C9247b;
import androidx.mediarouter.app.C9248c;
import androidx.mediarouter.app.C9250e;
import androidx.mediarouter.app.C9257l;
import androidx.mediarouter.app.C9258m;
import androidx.mediarouter.app.DialogC9249d;
import androidx.mediarouter.app.DialogC9254i;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomMediaRouteProvider extends C9247b {

    /* JADX INFO: compiled from: MusicApp */
    public static class ThemeableMediaRouteControllerDialogFragment extends C9257l {
        @Override // androidx.mediarouter.app.C9257l
        public DialogC9254i onCreateControllerDialog(Context context, Bundle bundle) {
            return new DialogC9254i(context, R.style.AppTheme_CastDialog);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class ThemeableMediaRouteDialogFactory extends C9258m {
        @Override // androidx.mediarouter.app.C9258m
        public C9250e onCreateChooserDialogFragment() {
            return new ThemeableMediaRouterChooserDialogFragment();
        }

        @Override // androidx.mediarouter.app.C9258m
        public C9257l onCreateControllerDialogFragment() {
            return new ThemeableMediaRouteControllerDialogFragment();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class ThemeableMediaRouterChooserDialogFragment extends C9250e {
        @Override // androidx.mediarouter.app.C9250e
        public DialogC9249d onCreateChooserDialog(Context context, Bundle bundle) {
            return new DialogC9249d(context, R.style.AppTheme_CastDialog);
        }
    }

    public CustomMediaRouteProvider(Context context) {
        super(context);
        setDialogFactory(new ThemeableMediaRouteDialogFactory());
    }

    @Override // androidx.mediarouter.app.C9247b, p943x2.AbstractC24880b
    public View onCreateActionView() {
        return super.onCreateActionView();
    }

    @Override // androidx.mediarouter.app.C9247b
    public C9248c onCreateMediaRouteButton() {
        CustomMediaRouteButton customMediaRouteButton = new CustomMediaRouteButton(getContext());
        int dimensionPixelSize = customMediaRouteButton.getResources().getDimensionPixelSize(R.dimen.default_padding);
        customMediaRouteButton.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        return customMediaRouteButton;
    }
}
