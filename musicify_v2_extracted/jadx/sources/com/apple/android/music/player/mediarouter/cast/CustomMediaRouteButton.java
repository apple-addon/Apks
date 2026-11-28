package com.apple.android.music.player.mediarouter.cast;

import M9.p;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomMediaRouteButton extends androidx.mediarouter.app.c {
    private static final String TAG = "CustomMediaRouteButton";

    /* JADX INFO: compiled from: MusicApp */
    public static class ThemeableMediaRouterChooserDialogFragment extends androidx.mediarouter.app.e {
        @Override // androidx.mediarouter.app.e
        public androidx.mediarouter.app.d onCreateChooserDialog(Context context, Bundle bundle) {
            return new androidx.mediarouter.app.d(context, R.style.AppTheme_CastDialog);
        }
    }

    public CustomMediaRouteButton(Context context) {
        super(context);
    }

    private void showCastControllerDialog(p212k.d dVar) {
        p.a(dVar, R.id.cast_controller_dialog);
    }

    private void showDevicePickerDialog(p212k.d dVar) {
        ThemeableMediaRouterChooserDialogFragment themeableMediaRouterChooserDialogFragment = new ThemeableMediaRouterChooserDialogFragment();
        themeableMediaRouterChooserDialogFragment.setRouteSelector(getRouteSelector());
        themeableMediaRouterChooserDialogFragment.show(dVar.M(), "MediaRouteChooserDialog");
    }

    @Override // androidx.mediarouter.app.c
    public boolean showDialog() {
        Context context = getContext();
        if (context instanceof ContextThemeWrapper) {
            context = ((ContextThemeWrapper) context).getBaseContext();
        }
        if (context instanceof p289o.d) {
            context = ((p289o.d) context).getBaseContext();
        }
        if (!(context instanceof BaseActivity)) {
            return false;
        }
        BaseActivity baseActivity = (BaseActivity) context;
        if (!baseActivity.tryConnectToCast()) {
            return false;
        }
        if (baseActivity.f41172x0) {
            showCastControllerDialog(baseActivity);
            return true;
        }
        showDevicePickerDialog(baseActivity);
        return true;
    }

    public CustomMediaRouteButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CustomMediaRouteButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
