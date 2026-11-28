package p215k2;

import android.app.Notification;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f61784b;

    @Override // p215k2.o
    public final void b(p pVar) {
        new Notification.BigTextStyle(pVar.f61808a).setBigContentTitle(null).bigText(this.f61784b);
    }

    @Override // p215k2.o
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }
}
