package com.apple.android.music.commerce.activities;

import android.content.ComponentName;
import p886u.AbstractServiceConnectionC23381b;

/* JADX INFO: renamed from: com.apple.android.music.commerce.activities.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11263a extends AbstractServiceConnectionC23381b {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f41160b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ChromeTabsActivity f41161c;

    public C11263a(ChromeTabsActivity chromeTabsActivity, String str) {
        this.f41161c = chromeTabsActivity;
        this.f41160b = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        int i10 = ChromeTabsActivity.f41126u0;
    }
}
