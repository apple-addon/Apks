package com.apple.android.music.settings.fragment;

import android.os.Bundle;
import androidx.preference.CheckBoxPreference;
import androidx.preference.Preference;
import com.apple.android.music.R;
import com.apple.android.music.playback.model.DolbyAtmosState;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/settings/fragment/DolbyAtmosSettingsFragment;", "Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;", "Landroidx/preference/Preference$c;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DolbyAtmosSettingsFragment extends BasePreferenceFragment implements Preference.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f49144k;

    @Override // androidx.preference.Preference.c
    public final void E(Preference preference, Serializable newValue) {
        kotlin.jvm.internal.l.g(preference, "preference");
        kotlin.jvm.internal.l.g(newValue, "newValue");
        if (!((Boolean) newValue).booleanValue()) {
            ((CheckBoxPreference) preference).H(true);
            return;
        }
        ArrayList<CheckBoxPreference> arrayList = this.f49144k;
        if (arrayList != null) {
            for (CheckBoxPreference checkBoxPreference : arrayList) {
                if (checkBoxPreference != null) {
                    String str = checkBoxPreference.f32946x;
                    String str2 = preference.f32946x;
                    if (!kotlin.jvm.internal.l.c(str, str2)) {
                        checkBoxPreference.H(false);
                    } else if (kotlin.jvm.internal.l.c(str, str2)) {
                        checkBoxPreference.H(true);
                        if (getContext() != null) {
                            DolbyAtmosState[] dolbyAtmosStateArrValues = DolbyAtmosState.values();
                            ArrayList arrayList2 = this.f49144k;
                            kotlin.jvm.internal.l.d(arrayList2);
                            DolbyAtmosState dolbyAtmosState = dolbyAtmosStateArrValues[arrayList2.indexOf(checkBoxPreference)];
                            Objects.toString(dolbyAtmosState);
                            MediaPlaybackPreferences.getInstance().setDolbyAtmosState(dolbyAtmosState);
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.preference.b, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        W4.f fVar = this.f32998b;
        if (fVar != null) {
            fVar.f24765f = MediaPlaybackPreferences.PREFERENCES_FILE_NAME;
            fVar.f24762c = null;
        }
        d1(R.xml.dolby_atmos_preferences);
        DolbyAtmosState dolbyAtmosState = MediaPlaybackPreferences.getInstance().getDolbyAtmosState();
        kotlin.jvm.internal.l.f(dolbyAtmosState, "getDolbyAtmosState(...)");
        Preference preferenceR0 = r0(getString(R.string.KEY_DOLBY_ATMOS_AUTOMATIC_PREFERENCE));
        kotlin.jvm.internal.l.e(preferenceR0, "null cannot be cast to non-null type androidx.preference.CheckBoxPreference");
        Preference preferenceR1 = r0(getString(R.string.KEY_DOLBY_ATMOS_ALWAYS_ON_PREFERENCE));
        kotlin.jvm.internal.l.e(preferenceR1, "null cannot be cast to non-null type androidx.preference.CheckBoxPreference");
        Preference preferenceR2 = r0(getString(R.string.KEY_DOLBY_ATMOS_OFF_PREFERENCE));
        kotlin.jvm.internal.l.e(preferenceR2, "null cannot be cast to non-null type androidx.preference.CheckBoxPreference");
        this.f49144k = p042bi.o.v((CheckBoxPreference) preferenceR0, (CheckBoxPreference) preferenceR1, (CheckBoxPreference) preferenceR2);
        int iY = p042bi.n.Y(DolbyAtmosState.values(), dolbyAtmosState);
        ArrayList<CheckBoxPreference> arrayList = this.f49144k;
        if (arrayList != null) {
            int i10 = 0;
            for (CheckBoxPreference checkBoxPreference : arrayList) {
                if (checkBoxPreference != null) {
                    checkBoxPreference.H(i10 == iY);
                    checkBoxPreference.f32929e = this;
                    i10++;
                }
            }
        }
    }
}
