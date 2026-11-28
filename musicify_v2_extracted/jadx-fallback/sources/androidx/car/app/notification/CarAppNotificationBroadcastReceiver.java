package androidx.car.app.notification;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class CarAppNotificationBroadcastReceiver extends android.content.BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f29931a = 0;

    public CarAppNotificationBroadcastReceiver() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r2, android.content.Intent r3) {
            r1 = this;
            java.lang.String r1 = "androidx.car.app.notification.COMPONENT_EXTRA_KEY"
            android.os.Parcelable r2 = r3.getParcelableExtra(r1)
            android.content.ComponentName r2 = (android.content.ComponentName) r2
            r3.removeExtra(r1)
            r3.setComponent(r2)
            android.os.Bundle r1 = r3.getExtras()
            if (r1 == 0) goto L1e
            java.lang.String r2 = "androidx.car.app.extra.START_CAR_APP_BINDER_KEY"
            android.os.IBinder r0 = r1.getBinder(r2)
            r1.remove(r2)
            goto L1f
        L1e:
            r0 = 0
        L1f:
            if (r0 != 0) goto L25
            r3.toString()
            return
        L25:
            androidx.car.app.IStartCarApp r1 = androidx.car.app.IStartCarApp.Stub.asInterface(r0)
            java.util.Objects.requireNonNull(r1)
            z.a r2 = new z.a
            r2.<init>(r1, r3)
            java.lang.String r1 = "startCarApp from notification"
            androidx.car.app.utils.RemoteUtils.d(r1, r2)
            return
    }
}
