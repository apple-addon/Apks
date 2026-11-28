package com.apple.android.music.common.activity;

import android.view.View;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import p712ja.C19422c;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC11807o implements View.OnClickListener {
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C19422c.f62311a.getClass();
        C19422c.m25780f().m25683h(C19422c.f62294J, Boolean.FALSE);
        FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(false);
    }
}
