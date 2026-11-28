package com.apple.android.music.settings.fragment;

import androidx.fragment.app.ActivityC9033t;
import androidx.preference.Preference;
import p742l2.C20117a;

/* JADX INFO: renamed from: com.apple.android.music.settings.fragment.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14811r implements Preference.InterfaceC9359d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Preference f50582a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ UserDebugSettingsFragment f50583b;

    public C14811r(UserDebugSettingsFragment userDebugSettingsFragment, Preference preference) {
        this.f50583b = userDebugSettingsFragment;
        this.f50582a = preference;
    }

    @Override // androidx.preference.Preference.InterfaceC9359d
    /* JADX INFO: renamed from: a */
    public final boolean mo13251a(Preference preference) {
        UserDebugSettingsFragment userDebugSettingsFragment = this.f50583b;
        ActivityC9033t activity = userDebugSettingsFragment.getActivity();
        userDebugSettingsFragment.f50536k = this.f50582a;
        if (C20117a.m26661a(activity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            userDebugSettingsFragment.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 35);
            return false;
        }
        UserDebugSettingsFragment.m18967e1(activity, userDebugSettingsFragment.f50536k);
        return false;
    }
}
