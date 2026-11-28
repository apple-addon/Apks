package com.apple.android.music.settings.fragment;

import android.os.Bundle;
import androidx.preference.CheckBoxPreference;
import androidx.preference.Preference;
import bi.C10075n;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.playback.model.DolbyAtmosState;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p462W4.C7413f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/settings/fragment/DolbyAtmosSettingsFragment;", "Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;", "Landroidx/preference/Preference$c;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DolbyAtmosSettingsFragment extends BasePreferenceFragment implements Preference.InterfaceC9358c {

    /* JADX INFO: renamed from: k */
    public ArrayList f50511k;

    @Override // androidx.preference.Preference.InterfaceC9358c
    /* JADX INFO: renamed from: E */
    public final void mo13250E(Preference preference, Serializable newValue) {
        C19981l.m26525g(preference, "preference");
        C19981l.m26525g(newValue, "newValue");
        if (!((Boolean) newValue).booleanValue()) {
            ((CheckBoxPreference) preference).m13259H(true);
            return;
        }
        ArrayList<CheckBoxPreference> arrayList = this.f50511k;
        if (arrayList != null) {
            for (CheckBoxPreference checkBoxPreference : arrayList) {
                if (checkBoxPreference != null) {
                    String str = checkBoxPreference.f33447x;
                    String str2 = preference.f33447x;
                    if (!C19981l.m26521c(str, str2)) {
                        checkBoxPreference.m13259H(false);
                    } else if (C19981l.m26521c(str, str2)) {
                        checkBoxPreference.m13259H(true);
                        if (getContext() != null) {
                            DolbyAtmosState[] dolbyAtmosStateArrValues = DolbyAtmosState.values();
                            ArrayList arrayList2 = this.f50511k;
                            C19981l.m26522d(arrayList2);
                            DolbyAtmosState dolbyAtmosState = dolbyAtmosStateArrValues[arrayList2.indexOf(checkBoxPreference)];
                            Objects.toString(dolbyAtmosState);
                            MediaPlaybackPreferences.getInstance().setDolbyAtmosState(dolbyAtmosState);
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.preference.AbstractC9370b, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7413f c7413f = this.f33499b;
        if (c7413f != null) {
            c7413f.f25093f = MediaPlaybackPreferences.PREFERENCES_FILE_NAME;
            c7413f.f25090c = null;
        }
        m13263d1(R.xml.dolby_atmos_preferences);
        DolbyAtmosState dolbyAtmosState = MediaPlaybackPreferences.getInstance().getDolbyAtmosState();
        C19981l.m26524f(dolbyAtmosState, "getDolbyAtmosState(...)");
        Preference preferenceMo13225r0 = mo13225r0(getString(R.string.KEY_DOLBY_ATMOS_AUTOMATIC_PREFERENCE));
        C19981l.m26523e(preferenceMo13225r0, "null cannot be cast to non-null type androidx.preference.CheckBoxPreference");
        Preference preferenceMo13225r1 = mo13225r0(getString(R.string.KEY_DOLBY_ATMOS_ALWAYS_ON_PREFERENCE));
        C19981l.m26523e(preferenceMo13225r1, "null cannot be cast to non-null type androidx.preference.CheckBoxPreference");
        Preference preferenceMo13225r2 = mo13225r0(getString(R.string.KEY_DOLBY_ATMOS_OFF_PREFERENCE));
        C19981l.m26523e(preferenceMo13225r2, "null cannot be cast to non-null type androidx.preference.CheckBoxPreference");
        this.f50511k = C10076o.m14392v((CheckBoxPreference) preferenceMo13225r0, (CheckBoxPreference) preferenceMo13225r1, (CheckBoxPreference) preferenceMo13225r2);
        int iM14365Y = C10075n.m14365Y(DolbyAtmosState.values(), dolbyAtmosState);
        ArrayList<CheckBoxPreference> arrayList = this.f50511k;
        if (arrayList != null) {
            int i10 = 0;
            for (CheckBoxPreference checkBoxPreference : arrayList) {
                if (checkBoxPreference != null) {
                    checkBoxPreference.m13259H(i10 == iM14365Y);
                    checkBoxPreference.f33429e = this;
                    i10++;
                }
            }
        }
    }
}
