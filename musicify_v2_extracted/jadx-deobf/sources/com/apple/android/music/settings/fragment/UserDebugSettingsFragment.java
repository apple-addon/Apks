package com.apple.android.music.settings.fragment;

import android.os.Bundle;
import androidx.fragment.app.ActivityC9033t;
import androidx.preference.Preference;
import com.apple.android.music.R;
import p304Oa.C4438o;
import p304Oa.RunnableC4433j;
import p304Oa.RunnableC4434k;
import p304Oa.RunnableC4435l;
import p304Oa.RunnableC4437n;
import p462W4.C7413f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class UserDebugSettingsFragment extends BasePreferenceFragment {

    /* JADX INFO: renamed from: k */
    public Preference f50536k;

    /* JADX INFO: renamed from: e1 */
    public static void m18967e1(ActivityC9033t activityC9033t, Preference preference) {
        if (preference.f33447x.equals(activityC9033t.getString(R.string.KEY_USER_DEBUG_SETTINGS_CHECK_FOLDERS))) {
            return;
        }
        String string = activityC9033t.getString(R.string.KEY_USER_DEBUG_SETTINGS_DATABASE);
        String str = preference.f33447x;
        if (str.equals(string)) {
            int i10 = C4438o.f15101a;
            new Thread(new RunnableC4433j(activityC9033t, 0)).start();
            return;
        }
        if (str.equals(activityC9033t.getString(R.string.KEY_USER_DEBUG_SETTINGS_QUEUE))) {
            int i11 = C4438o.f15101a;
            new Thread(new RunnableC4435l(activityC9033t)).start();
            return;
        }
        if (str.equals(activityC9033t.getString(R.string.KEY_USER_DEBUG_SETTINGS_COOKIES))) {
            int i12 = C4438o.f15101a;
            new Thread(new RunnableC4434k(activityC9033t, 0)).start();
        } else if (str.equals(activityC9033t.getString(R.string.KEY_USER_DEBUG_SETTINGS_COLLECT_LOGS))) {
            C4438o.m6753d(activityC9033t);
        } else if (str.equals(activityC9033t.getString(R.string.KEY_USER_DEBUG_SETTINGS_FULL_REPORT))) {
            int i13 = C4438o.f15101a;
            new Thread(new RunnableC4437n(activityC9033t)).start();
        }
    }

    @Override // androidx.preference.AbstractC9370b, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7413f c7413f = this.f33499b;
        c7413f.f25093f = getString(R.string.KEY_PREFERENCE_FILE_APPLICATION);
        c7413f.f25090c = null;
        m13263d1(R.xml.user_debug_preferences);
        Preference preferenceMo13225r0 = mo13225r0(getString(R.string.KEY_USER_DEBUG_SETTINGS_FULL_REPORT));
        if (preferenceMo13225r0 != null) {
            preferenceMo13225r0.f33431f = new C14811r(this, preferenceMo13225r0);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 != 35 || getActivity() == null || this.f50536k == null) {
            return;
        }
        m18967e1(getActivity(), this.f50536k);
    }
}
