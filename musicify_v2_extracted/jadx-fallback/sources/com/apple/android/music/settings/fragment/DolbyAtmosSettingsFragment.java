package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/settings/fragment/DolbyAtmosSettingsFragment;", "Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;", "Landroidx/preference/Preference$c;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DolbyAtmosSettingsFragment extends com.apple.android.music.settings.fragment.BasePreferenceFragment implements androidx.preference.Preference.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.util.ArrayList f49144k;

    public DolbyAtmosSettingsFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.preference.Preference.c
    public final void E(androidx.preference.Preference r6, java.io.Serializable r7) {
            r5 = this;
            java.lang.String r0 = "preference"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "newValue"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r0 = 1
            if (r7 != 0) goto L19
            androidx.preference.CheckBoxPreference r6 = (androidx.preference.CheckBoxPreference) r6
            r6.H(r0)
            return
        L19:
            java.util.ArrayList r7 = r5.f49144k
            if (r7 == 0) goto L67
            java.util.Iterator r7 = r7.iterator()
        L21:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L67
            java.lang.Object r1 = r7.next()
            androidx.preference.CheckBoxPreference r1 = (androidx.preference.CheckBoxPreference) r1
            if (r1 == 0) goto L21
            java.lang.String r2 = r1.f32946x
            java.lang.String r3 = r6.f32946x
            boolean r4 = kotlin.jvm.internal.l.c(r2, r3)
            if (r4 != 0) goto L3e
            r2 = 0
            r1.H(r2)
            goto L21
        L3e:
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L21
            r1.H(r0)
            android.content.Context r2 = r5.getContext()
            if (r2 == 0) goto L21
            com.apple.android.music.playback.model.DolbyAtmosState[] r2 = com.apple.android.music.playback.model.DolbyAtmosState.values()
            java.util.ArrayList r3 = r5.f49144k
            kotlin.jvm.internal.l.d(r3)
            int r1 = r3.indexOf(r1)
            r1 = r2[r1]
            java.util.Objects.toString(r1)
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r2 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            r2.setDolbyAtmosState(r1)
            goto L21
        L67:
            return
    }

    @Override // androidx.preference.b, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r6) {
            r5 = this;
            super.onCreate(r6)
            W4.f r6 = r5.f32998b
            if (r6 == 0) goto Le
            java.lang.String r0 = "com.apple.android.music.playback_preferences"
            r6.f24765f = r0
            r0 = 0
            r6.f24762c = r0
        Le:
            r6 = 2132279313(0x7f180011, float:2.02043E38)
            r5.d1(r6)
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r6 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            com.apple.android.music.playback.model.DolbyAtmosState r6 = r6.getDolbyAtmosState()
            java.lang.String r0 = "getDolbyAtmosState(...)"
            kotlin.jvm.internal.l.f(r6, r0)
            r0 = 2132017282(0x7f140082, float:1.9672838E38)
            java.lang.String r0 = r5.getString(r0)
            androidx.preference.Preference r0 = r5.r0(r0)
            java.lang.String r1 = "null cannot be cast to non-null type androidx.preference.CheckBoxPreference"
            kotlin.jvm.internal.l.e(r0, r1)
            androidx.preference.CheckBoxPreference r0 = (androidx.preference.CheckBoxPreference) r0
            r2 = 2132017281(0x7f140081, float:1.9672836E38)
            java.lang.String r2 = r5.getString(r2)
            androidx.preference.Preference r2 = r5.r0(r2)
            kotlin.jvm.internal.l.e(r2, r1)
            androidx.preference.CheckBoxPreference r2 = (androidx.preference.CheckBoxPreference) r2
            r3 = 2132017285(0x7f140085, float:1.9672844E38)
            java.lang.String r3 = r5.getString(r3)
            androidx.preference.Preference r3 = r5.r0(r3)
            kotlin.jvm.internal.l.e(r3, r1)
            androidx.preference.CheckBoxPreference r3 = (androidx.preference.CheckBoxPreference) r3
            androidx.preference.CheckBoxPreference[] r0 = new androidx.preference.CheckBoxPreference[]{r0, r2, r3}
            java.util.ArrayList r0 = p042bi.o.v(r0)
            r5.f49144k = r0
            com.apple.android.music.playback.model.DolbyAtmosState[] r0 = com.apple.android.music.playback.model.DolbyAtmosState.values()
            int r6 = p042bi.n.Y(r0, r6)
            java.util.ArrayList r0 = r5.f49144k
            if (r0 == 0) goto L8a
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = r1
        L6f:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L8a
            java.lang.Object r3 = r0.next()
            androidx.preference.CheckBoxPreference r3 = (androidx.preference.CheckBoxPreference) r3
            if (r3 == 0) goto L6f
            if (r2 != r6) goto L81
            r4 = 1
            goto L82
        L81:
            r4 = r1
        L82:
            r3.H(r4)
            r3.f32929e = r5
            int r2 = r2 + 1
            goto L6f
        L8a:
            return
    }
}
