package p542a3;

import android.app.PendingIntent;
import android.content.Intent;
import android.widget.RemoteViews;

/* JADX INFO: renamed from: a3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8392e {
    /* JADX INFO: renamed from: a */
    public static void m10904a(RemoteViews remoteViews, int i10, PendingIntent pendingIntent) {
        remoteViews.setOnCheckedChangeResponse(i10, RemoteViews.RemoteResponse.fromPendingIntent(pendingIntent));
    }

    /* JADX INFO: renamed from: b */
    public static void m10905b(RemoteViews remoteViews, int i10, Intent intent) {
        remoteViews.setOnCheckedChangeResponse(i10, RemoteViews.RemoteResponse.fromFillInIntent(intent));
    }
}
