package com.apple.android.music.commerce.activities;

import android.content.ComponentName;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends p409u.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f39980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ChromeTabsActivity f39981c;

    public a(ChromeTabsActivity chromeTabsActivity, String str) {
        this.f39981c = chromeTabsActivity;
        this.f39980b = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        int i10 = ChromeTabsActivity.f39946u0;
    }
}
