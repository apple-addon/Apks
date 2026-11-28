package com.apple.android.music.settings.fragment;

import androidx.fragment.app.ActivityC2871t;
import androidx.preference.Preference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements Preference.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Preference f49214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UserDebugSettingsFragment f49215b;

    public r(UserDebugSettingsFragment userDebugSettingsFragment, Preference preference) {
        this.f49215b = userDebugSettingsFragment;
        this.f49214a = preference;
    }

    @Override // androidx.preference.Preference.d
    public final boolean a(Preference preference) {
        UserDebugSettingsFragment userDebugSettingsFragment = this.f49215b;
        ActivityC2871t activity = userDebugSettingsFragment.getActivity();
        userDebugSettingsFragment.f49169k = this.f49214a;
        if (p235l2.a.a(activity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            userDebugSettingsFragment.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 35);
            return false;
        }
        UserDebugSettingsFragment.e1(activity, userDebugSettingsFragment.f49169k);
        return false;
    }
}
