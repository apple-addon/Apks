package p469x3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static android.app.Notification.MediaStyle a() {
            android.app.Notification$MediaStyle r0 = new android.app.Notification$MediaStyle
            r0.<init>()
            return r0
    }

    public static android.app.Notification.MediaStyle b(android.app.Notification.MediaStyle r0, int[] r1, android.support.v4.media.session.MediaSessionCompat.Token r2) {
            if (r1 == 0) goto L5
            e(r0, r1)
        L5:
            if (r2 == 0) goto Le
            java.lang.Object r1 = r2.f29228b
            android.media.session.MediaSession$Token r1 = (android.media.session.MediaSession.Token) r1
            c(r0, r1)
        Le:
            return r0
    }

    public static void c(android.app.Notification.MediaStyle r0, android.media.session.MediaSession.Token r1) {
            r0.setMediaSession(r1)
            return
    }

    public static void d(android.app.Notification.Builder r0, android.app.Notification.MediaStyle r1) {
            r0.setStyle(r1)
            return
    }

    public static void e(android.app.Notification.MediaStyle r0, int... r1) {
            r0.setShowActionsInCompactView(r1)
            return
    }
}
