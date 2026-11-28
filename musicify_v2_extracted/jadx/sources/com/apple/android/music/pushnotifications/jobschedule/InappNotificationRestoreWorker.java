package com.apple.android.music.pushnotifications.jobschedule;

import Dh.e;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.D0;
import com.apple.android.music.model.notifications.InAppSyncResponse;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.model.notifications.InappPayload;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import java.util.List;
import java.util.Objects;
import p202ja.C5141t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class InappNotificationRestoreWorker extends Worker {
    private static final String TAG = "InappNotificationRestoreWorker";

    public InappNotificationRestoreWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    public c.a doWork() {
        Thread.currentThread().getName();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        PushNotificationsHandler.restoreInappNotifications(AppleMusicApplication.a.a()).j(new e<InAppSyncResponse>() { // from class: com.apple.android.music.pushnotifications.jobschedule.InappNotificationRestoreWorker.1
            @Override // Dh.e
            public void accept(InAppSyncResponse inAppSyncResponse) {
                List<InappPayload> commands;
                Objects.toString(inAppSyncResponse);
                Thread.currentThread().getName();
                if (inAppSyncResponse == null || inAppSyncResponse.getCommands() == null || (commands = inAppSyncResponse.getCommands()) == null || commands.isEmpty()) {
                    return;
                }
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                InappNotificationsDB.getInstance(AppleMusicApplication.a.a()).updateNotifications(commands);
                C5141t0.a().h(C5141t0.f60940b, Long.valueOf(commands.get(commands.size() - 1).getSerialNumber()));
            }
        }, new D0().a());
        return new c.a.C0409c();
    }
}
