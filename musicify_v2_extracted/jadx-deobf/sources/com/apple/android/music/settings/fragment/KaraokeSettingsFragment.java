package com.apple.android.music.settings.fragment;

import ai.InterfaceC8527d;
import android.os.Bundle;
import androidx.preference.CheckBoxPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import bi.C10056H;
import com.apple.android.music.R;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p295O1.C4303q;
import p462W4.C7413f;
import p712ja.C19441i0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/settings/fragment/KaraokeSettingsFragment;", "Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;", "Landroidx/preference/Preference$c;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class KaraokeSettingsFragment extends BasePreferenceFragment implements Preference.InterfaceC9358c {

    /* JADX INFO: renamed from: k */
    public Object f50527k;

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.Map] */
    @Override // androidx.preference.Preference.InterfaceC9358c
    /* JADX INFO: renamed from: E */
    public final void mo13250E(Preference preference, Serializable newValue) {
        C19981l.m26525g(preference, "preference");
        C19981l.m26525g(newValue, "newValue");
        if (!((Boolean) newValue).booleanValue()) {
            ((CheckBoxPreference) preference).m13259H(true);
            return;
        }
        ?? r10 = this.f50527k;
        if (r10 != 0) {
            for (Map.Entry entry : r10.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                CheckBoxPreference checkBoxPreference = (CheckBoxPreference) entry.getValue();
                if (!C19981l.m26521c(checkBoxPreference.f33447x, preference.f33447x)) {
                    checkBoxPreference.m13259H(false);
                } else if (C19981l.m26521c(checkBoxPreference.f33447x, preference.f33447x)) {
                    checkBoxPreference.m13259H(true);
                    synchronized (C19441i0.f62417a) {
                        C19441i0.f62430n = Integer.valueOf(iIntValue);
                        Unit unit = Unit.f64582a;
                    }
                    C19441i0.m25796h().m25683h(C19441i0.f62418b, Integer.valueOf(iIntValue));
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.Map] */
    @Override // androidx.preference.AbstractC9370b, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7413f c7413f = this.f33499b;
        c7413f.f25093f = getString(R.string.KEY_PREFERENCE_FILE_APPLICATION);
        c7413f.f25090c = null;
        m13263d1(R.xml.karaoke_preferences);
        Preference preferenceMo13225r0 = mo13225r0(getString(R.string.KEY_KARAOKE_LYRICS_ALWAYS_ON_PREFERENCE));
        C19981l.m26523e(preferenceMo13225r0, "null cannot be cast to non-null type androidx.preference.CheckBoxPreference");
        Preference preferenceMo13225r1 = mo13225r0(getString(R.string.KEY_KARAOKE_LYRICS_ONLY_WHEN_VA_ON_PREFERENCE));
        C19981l.m26523e(preferenceMo13225r1, "null cannot be cast to non-null type androidx.preference.CheckBoxPreference");
        Preference preferenceMo13225r2 = mo13225r0(getString(R.string.KEY_KARAOKE_LYRICS_OFF_PREFERENCE));
        C19981l.m26523e(preferenceMo13225r2, "null cannot be cast to non-null type androidx.preference.CheckBoxPreference");
        this.f50527k = C10056H.m14324s(new Pair(2, (CheckBoxPreference) preferenceMo13225r0), new Pair(1, (CheckBoxPreference) preferenceMo13225r1), new Pair(0, (CheckBoxPreference) preferenceMo13225r2));
        int iM25790b = C19441i0.m25790b();
        ?? r10 = this.f50527k;
        if (r10 != 0) {
            for (Map.Entry entry : r10.entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                CheckBoxPreference checkBoxPreference = (CheckBoxPreference) entry.getValue();
                checkBoxPreference.m13259H(iIntValue == iM25790b);
                checkBoxPreference.f33429e = this;
            }
        }
        PreferenceScreen preferenceScreen = this.f33499b.f25094g;
        int size = preferenceScreen.f33452q0.size();
        for (int i10 = 0; i10 < size; i10++) {
            C4303q.m6510i(preferenceScreen.m13253I(i10));
        }
    }
}
