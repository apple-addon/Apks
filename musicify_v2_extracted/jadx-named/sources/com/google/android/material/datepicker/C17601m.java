package com.google.android.material.datepicker;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.apple.android.music.R;
import p943x2.C24879a;
import p965y2.C25281j;

/* JADX INFO: renamed from: com.google.android.material.datepicker.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17601m extends C24879a {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C17598j f56142d;

    public C17601m(C17598j c17598j) {
        this.f56142d = c17598j;
    }

    @Override // p943x2.C24879a
    /* JADX INFO: renamed from: d */
    public final void mo1513d(View view, C25281j c25281j) {
        View.AccessibilityDelegate accessibilityDelegate = this.f84688a;
        AccessibilityNodeInfo accessibilityNodeInfo = c25281j.f86683a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        C17598j c17598j = this.f56142d;
        accessibilityNodeInfo.setHintText(c17598j.f56123H.getVisibility() == 0 ? c17598j.getString(R.string.mtrl_picker_toggle_to_year_selection) : c17598j.getString(R.string.mtrl_picker_toggle_to_day_selection));
    }
}
