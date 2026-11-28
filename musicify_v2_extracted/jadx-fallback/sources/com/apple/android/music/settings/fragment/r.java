package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements androidx.preference.Preference.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.preference.Preference f49214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.settings.fragment.UserDebugSettingsFragment f49215b;

    public r(com.apple.android.music.settings.fragment.UserDebugSettingsFragment r1, androidx.preference.Preference r2) {
            r0 = this;
            r0.<init>()
            r0.f49215b = r1
            r0.f49214a = r2
            return
    }

    @Override // androidx.preference.Preference.d
    public final boolean a(androidx.preference.Preference r3) {
            r2 = this;
            com.apple.android.music.settings.fragment.UserDebugSettingsFragment r3 = r2.f49215b
            androidx.fragment.app.t r0 = r3.getActivity()
            androidx.preference.Preference r2 = r2.f49214a
            r3.f49169k = r2
            java.lang.String r2 = "android.permission.WRITE_EXTERNAL_STORAGE"
            int r1 = p235l2.a.a(r0, r2)
            if (r1 == 0) goto L1c
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r0 = 35
            r3.requestPermissions(r2, r0)
            goto L21
        L1c:
            androidx.preference.Preference r2 = r3.f49169k
            com.apple.android.music.settings.fragment.UserDebugSettingsFragment.e1(r0, r2)
        L21:
            r2 = 0
            return r2
    }
}
