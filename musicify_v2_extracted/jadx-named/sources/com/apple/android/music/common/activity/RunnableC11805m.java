package com.apple.android.music.common.activity;

import p925w5.C24315d;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC11805m implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24315d f42519a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseActivity f42520b;

    public RunnableC11805m(BaseActivity baseActivity, C24315d c24315d) {
        this.f42520b = baseActivity;
        this.f42519a = c24315d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24315d c24315d;
        BaseActivity baseActivity = this.f42520b;
        if (baseActivity.isFinishing() || (c24315d = this.f42519a) == null) {
            return;
        }
        c24315d.start();
        baseActivity.f42362v0.removeCallbacks(this);
    }
}
