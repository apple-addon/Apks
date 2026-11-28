package com.apple.android.music.settings.fragment;

import android.os.Bundle;
import androidx.preference.CheckBoxPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.apple.android.music.R;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import p020ai.InterfaceC2824d;
import p042bi.H;
import p202ja.C5120i0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/settings/fragment/KaraokeSettingsFragment;", "Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;", "Landroidx/preference/Preference$c;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KaraokeSettingsFragment extends BasePreferenceFragment implements Preference.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object f49160k;

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.Map] */
    @Override // androidx.preference.Preference.c
    public final void E(Preference preference, Serializable newValue) {
        kotlin.jvm.internal.l.g(preference, "preference");
        kotlin.jvm.internal.l.g(newValue, "newValue");
        if (!((Boolean) newValue).booleanValue()) {
            ((CheckBoxPreference) preference).H(true);
            return;
        }
        ?? r10 = this.f49160k;
        if (r10 != 0) {
            for (Map.Entry entry : r10.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                CheckBoxPreference checkBoxPreference = (CheckBoxPreference) entry.getValue();
                if (!kotlin.jvm.internal.l.c(checkBoxPreference.f32946x, preference.f32946x)) {
                    checkBoxPreference.H(false);
                } else if (kotlin.jvm.internal.l.c(checkBoxPreference.f32946x, preference.f32946x)) {
                    checkBoxPreference.H(true);
                    synchronized (C5120i0.f60834a) {
                        C5120i0.f60846n = Integer.valueOf(iIntValue);
                        Unit unit = Unit.f62964a;
                    }
                    C5120i0.h().h(C5120i0.f60835b, Integer.valueOf(iIntValue));
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.Map] */
    @Override // androidx.preference.b, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        W4.f fVar = this.f32998b;
        fVar.f24765f = getString(R.string.KEY_PREFERENCE_FILE_APPLICATION);
        fVar.f24762c = null;
        d1(R.xml.karaoke_preferences);
        Preference preferenceR0 = r0(getString(R.string.KEY_KARAOKE_LYRICS_ALWAYS_ON_PREFERENCE));
        kotlin.jvm.internal.l.e(preferenceR0, "null cannot be cast to non-null type androidx.preference.CheckBoxPreference");
        Preference preferenceR1 = r0(getString(R.string.KEY_KARAOKE_LYRICS_ONLY_WHEN_VA_ON_PREFERENCE));
        kotlin.jvm.internal.l.e(preferenceR1, "null cannot be cast to non-null type androidx.preference.CheckBoxPreference");
        Preference preferenceR2 = r0(getString(R.string.KEY_KARAOKE_LYRICS_OFF_PREFERENCE));
        kotlin.jvm.internal.l.e(preferenceR2, "null cannot be cast to non-null type androidx.preference.CheckBoxPreference");
        this.f49160k = H.s(new Pair(2, (CheckBoxPreference) preferenceR0), new Pair(1, (CheckBoxPreference) preferenceR1), new Pair(0, (CheckBoxPreference) preferenceR2));
        int iB = C5120i0.b();
        ?? r10 = this.f49160k;
        if (r10 != 0) {
            for (Map.Entry entry : r10.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                CheckBoxPreference checkBoxPreference = (CheckBoxPreference) entry.getValue();
                checkBoxPreference.H(iIntValue == iB);
                checkBoxPreference.f32929e = this;
            }
        }
        PreferenceScreen preferenceScreen = this.f32998b.f24766g;
        int size = preferenceScreen.f32951q0.size();
        for (int i10 = 0; i10 < size; i10++) {
            O1.q.i(preferenceScreen.I(i10));
        }
    }
}
