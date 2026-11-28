package p005a3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static void a(android.widget.RemoteViews r0, int r1, android.app.PendingIntent r2) {
            android.widget.RemoteViews$RemoteResponse r2 = android.widget.RemoteViews.RemoteResponse.fromPendingIntent(r2)
            r0.setOnCheckedChangeResponse(r1, r2)
            return
    }

    public static void b(android.widget.RemoteViews r0, int r1, android.content.Intent r2) {
            android.widget.RemoteViews$RemoteResponse r2 = android.widget.RemoteViews.RemoteResponse.fromFillInIntent(r2)
            r0.setOnCheckedChangeResponse(r1, r2)
            return
    }
}
