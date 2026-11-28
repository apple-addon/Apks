package p005a3;

import android.app.PendingIntent;
import android.content.Intent;
import android.widget.RemoteViews;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static void a(RemoteViews remoteViews, int i10, PendingIntent pendingIntent) {
        remoteViews.setOnCheckedChangeResponse(i10, RemoteViews.RemoteResponse.fromPendingIntent(pendingIntent));
    }

    public static void b(RemoteViews remoteViews, int i10, Intent intent) {
        remoteViews.setOnCheckedChangeResponse(i10, RemoteViews.RemoteResponse.fromFillInIntent(intent));
    }
}
