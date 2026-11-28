package com.apple.android.music.common.activity;

import android.os.AsyncTask;

/* JADX INFO: renamed from: com.apple.android.music.common.activity.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC11729A implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ChoosePictureActivity f42334a;

    public RunnableC11729A(ChoosePictureActivity choosePictureActivity) {
        this.f42334a = choosePictureActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChoosePictureActivity choosePictureActivity = this.f42334a;
        if (choosePictureActivity.f42391c1.getStatus() == AsyncTask.Status.PENDING) {
            choosePictureActivity.f42391c1.execute(choosePictureActivity.f42381S0);
        }
    }
}
