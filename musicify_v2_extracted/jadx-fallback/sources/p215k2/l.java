package p215k2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends p215k2.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.CharSequence f61784b;

    @Override // p215k2.o
    public final void b(p215k2.p r2) {
            r1 = this;
            android.app.Notification$Builder r2 = r2.f61808a
            android.app.Notification$BigTextStyle r0 = new android.app.Notification$BigTextStyle
            r0.<init>(r2)
            r2 = 0
            android.app.Notification$BigTextStyle r2 = r0.setBigContentTitle(r2)
            java.lang.CharSequence r1 = r1.f61784b
            r2.bigText(r1)
            return
    }

    @Override // p215k2.o
    public final java.lang.String c() {
            r0 = this;
            java.lang.String r0 = "androidx.core.app.NotificationCompat$BigTextStyle"
            return r0
    }
}
