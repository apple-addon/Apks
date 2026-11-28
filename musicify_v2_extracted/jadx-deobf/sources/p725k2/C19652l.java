package p725k2;

import android.app.Notification;

/* JADX INFO: renamed from: k2.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19652l extends AbstractC19655o {

    /* JADX INFO: renamed from: b */
    public CharSequence f63386b;

    @Override // p725k2.AbstractC19655o
    /* JADX INFO: renamed from: b */
    public final void mo4458b(C19656p c19656p) {
        new Notification.BigTextStyle(c19656p.f63412a).setBigContentTitle(null).bigText(this.f63386b);
    }

    @Override // p725k2.AbstractC19655o
    /* JADX INFO: renamed from: c */
    public final String mo26220c() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }
}
