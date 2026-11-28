package com.apple.android.music.player.mediarouter.cast;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import androidx.mediarouter.app.C9248c;
import androidx.mediarouter.app.C9250e;
import androidx.mediarouter.app.DialogC9249d;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import p262M9.C3671p;
import p722k.ActivityC19609d;
import p784o.C20925d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomMediaRouteButton extends C9248c {
    private static final String TAG = "CustomMediaRouteButton";

    /* JADX INFO: compiled from: MusicApp */
    public static class ThemeableMediaRouterChooserDialogFragment extends C9250e {
        @Override // androidx.mediarouter.app.C9250e
        public DialogC9249d onCreateChooserDialog(Context context, Bundle bundle) {
            return new DialogC9249d(context, R.style.AppTheme_CastDialog);
        }
    }

    public CustomMediaRouteButton(Context context) {
        super(context);
    }

    private void showCastControllerDialog(ActivityC19609d activityC19609d) {
        C3671p.m5684a(activityC19609d, R.id.cast_controller_dialog);
    }

    private void showDevicePickerDialog(ActivityC19609d activityC19609d) {
        ThemeableMediaRouterChooserDialogFragment themeableMediaRouterChooserDialogFragment = new ThemeableMediaRouterChooserDialogFragment();
        themeableMediaRouterChooserDialogFragment.setRouteSelector(getRouteSelector());
        themeableMediaRouterChooserDialogFragment.show(activityC19609d.m12337M(), "MediaRouteChooserDialog");
    }

    @Override // androidx.mediarouter.app.C9248c
    public boolean showDialog() {
        Context context = getContext();
        if (context instanceof ContextThemeWrapper) {
            context = ((ContextThemeWrapper) context).getBaseContext();
        }
        if (context instanceof C20925d) {
            context = ((C20925d) context).getBaseContext();
        }
        if (!(context instanceof BaseActivity)) {
            return false;
        }
        BaseActivity baseActivity = (BaseActivity) context;
        if (!baseActivity.tryConnectToCast()) {
            return false;
        }
        if (baseActivity.f42364x0) {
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
