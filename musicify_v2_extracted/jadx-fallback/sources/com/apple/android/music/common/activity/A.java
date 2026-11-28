package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.activity.ChoosePictureActivity f41142a;

    public A(com.apple.android.music.common.activity.ChoosePictureActivity r1) {
            r0 = this;
            r0.<init>()
            r0.f41142a = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            com.apple.android.music.common.activity.ChoosePictureActivity r2 = r2.f41142a
            com.apple.android.music.common.activity.ChoosePictureActivity$a r0 = r2.f41199c1
            android.os.AsyncTask$Status r0 = r0.getStatus()
            android.os.AsyncTask$Status r1 = android.os.AsyncTask.Status.PENDING
            if (r0 != r1) goto L17
            com.apple.android.music.common.activity.ChoosePictureActivity$a r0 = r2.f41199c1
            android.net.Uri r2 = r2.f41189S0
            android.net.Uri[] r2 = new android.net.Uri[]{r2}
            r0.execute(r2)
        L17:
            return
    }
}
