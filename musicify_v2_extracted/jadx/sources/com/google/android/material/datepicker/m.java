package com.google.android.material.datepicker;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.apple.android.music.R;
import p468x2.C6757a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends C6757a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f54686d;

    public m(j jVar) {
        this.f54686d = jVar;
    }

    @Override // p468x2.C6757a
    public final void d(View view, p488y2.j jVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f82839a;
        AccessibilityNodeInfo accessibilityNodeInfo = jVar.f84798a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        j jVar2 = this.f54686d;
        accessibilityNodeInfo.setHintText(jVar2.f54668H.getVisibility() == 0 ? jVar2.getString(R.string.mtrl_picker_toggle_to_year_selection) : jVar2.getString(R.string.mtrl_picker_toggle_to_day_selection));
    }
}
