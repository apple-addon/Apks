package com.apple.android.music.settings.fragment;

import android.os.Bundle;
import androidx.fragment.app.ActivityC2871t;
import androidx.preference.Preference;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class UserDebugSettingsFragment extends BasePreferenceFragment {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Preference f49169k;

    public static void e1(ActivityC2871t activityC2871t, Preference preference) {
        if (preference.f32946x.equals(activityC2871t.getString(R.string.KEY_USER_DEBUG_SETTINGS_CHECK_FOLDERS))) {
            return;
        }
        String string = activityC2871t.getString(R.string.KEY_USER_DEBUG_SETTINGS_DATABASE);
        String str = preference.f32946x;
        if (str.equals(string)) {
            int i10 = Oa.o.f14912a;
            new Thread(new Oa.j(activityC2871t, 0)).start();
            return;
        }
        if (str.equals(activityC2871t.getString(R.string.KEY_USER_DEBUG_SETTINGS_QUEUE))) {
            int i11 = Oa.o.f14912a;
            new Thread(new Oa.l(activityC2871t)).start();
            return;
        }
        if (str.equals(activityC2871t.getString(R.string.KEY_USER_DEBUG_SETTINGS_COOKIES))) {
            int i12 = Oa.o.f14912a;
            new Thread(new Oa.k(activityC2871t, 0)).start();
        } else if (str.equals(activityC2871t.getString(R.string.KEY_USER_DEBUG_SETTINGS_COLLECT_LOGS))) {
            Oa.o.d(activityC2871t);
        } else if (str.equals(activityC2871t.getString(R.string.KEY_USER_DEBUG_SETTINGS_FULL_REPORT))) {
            int i13 = Oa.o.f14912a;
            new Thread(new Oa.n(activityC2871t)).start();
        }
    }

    @Override // androidx.preference.b, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        W4.f fVar = this.f32998b;
        fVar.f24765f = getString(R.string.KEY_PREFERENCE_FILE_APPLICATION);
        fVar.f24762c = null;
        d1(R.xml.user_debug_preferences);
        Preference preferenceR0 = r0(getString(R.string.KEY_USER_DEBUG_SETTINGS_FULL_REPORT));
        if (preferenceR0 != null) {
            preferenceR0.f32931f = new r(this, preferenceR0);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 != 35 || getActivity() == null || this.f49169k == null) {
            return;
        }
        e1(getActivity(), this.f49169k);
    }
}
