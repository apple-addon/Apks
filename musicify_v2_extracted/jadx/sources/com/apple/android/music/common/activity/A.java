package com.apple.android.music.common.activity;

import android.os.AsyncTask;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChoosePictureActivity f41142a;

    public A(ChoosePictureActivity choosePictureActivity) {
        this.f41142a = choosePictureActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChoosePictureActivity choosePictureActivity = this.f41142a;
        if (choosePictureActivity.f41199c1.getStatus() == AsyncTask.Status.PENDING) {
            choosePictureActivity.f41199c1.execute(choosePictureActivity.f41189S0);
        }
    }
}
