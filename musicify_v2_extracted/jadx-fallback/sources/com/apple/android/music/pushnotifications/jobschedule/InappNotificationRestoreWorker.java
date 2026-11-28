package com.apple.android.music.pushnotifications.jobschedule;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class InappNotificationRestoreWorker extends androidx.work.Worker {
    private static final java.lang.String TAG = "InappNotificationRestoreWorker";


    public InappNotificationRestoreWorker(android.content.Context r1, androidx.work.WorkerParameters r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    @Override // androidx.work.Worker
    public androidx.work.c.a doWork() {
            r2 = this;
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.getName()
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            zh.m r0 = com.apple.android.music.pushnotifications.PushNotificationsHandler.restoreInappNotifications(r0)
            com.apple.android.music.pushnotifications.jobschedule.InappNotificationRestoreWorker$1 r1 = new com.apple.android.music.pushnotifications.jobschedule.InappNotificationRestoreWorker$1
            r1.<init>(r2)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            r0.j(r1, r2)
            androidx.work.c$a$c r2 = new androidx.work.c$a$c
            r2.<init>()
            return r2
    }
}
