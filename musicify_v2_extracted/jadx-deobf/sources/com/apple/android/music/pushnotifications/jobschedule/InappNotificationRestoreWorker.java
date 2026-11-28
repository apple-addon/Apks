package com.apple.android.music.pushnotifications.jobschedule;

import android.content.Context;
import androidx.work.AbstractC9554c;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.model.notifications.InAppSyncResponse;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.apple.android.music.model.notifications.InappPayload;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import java.util.List;
import java.util.Objects;
import p083Dh.InterfaceC0873e;
import p712ja.C19463t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class InappNotificationRestoreWorker extends Worker {
    private static final String TAG = "InappNotificationRestoreWorker";

    public InappNotificationRestoreWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    public AbstractC9554c.a doWork() {
        Thread.currentThread().getName();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        PushNotificationsHandler.restoreInappNotifications(AppleMusicApplication.C10541a.m15193a()).m32295j(new InterfaceC0873e<InAppSyncResponse>() { // from class: com.apple.android.music.pushnotifications.jobschedule.InappNotificationRestoreWorker.1
            @Override // p083Dh.InterfaceC0873e
            public void accept(InAppSyncResponse inAppSyncResponse) {
                List<InappPayload> commands;
                Objects.toString(inAppSyncResponse);
                Thread.currentThread().getName();
                if (inAppSyncResponse == null || inAppSyncResponse.getCommands() == null || (commands = inAppSyncResponse.getCommands()) == null || commands.isEmpty()) {
                    return;
                }
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                InappNotificationsDB.getInstance(AppleMusicApplication.C10541a.m15193a()).updateNotifications(commands);
                C19463t0.m25817a().m25683h(C19463t0.f62525b, Long.valueOf(commands.get(commands.size() - 1).getSerialNumber()));
            }
        }, new C11497D0().m15767a());
        return new AbstractC9554c.a.c();
    }
}
