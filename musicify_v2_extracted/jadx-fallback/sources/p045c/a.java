package p045c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface a extends android.os.IInterface {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f36355d = null;

    /* JADX INFO: renamed from: c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractBinderC0443a extends android.os.Binder implements p045c.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f36356f = 0;

        /* JADX INFO: renamed from: c.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0444a implements p045c.a {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public android.os.IBinder f36357f;

            @Override // p045c.a
            public final void V0(java.lang.String r4, android.app.Notification r5) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = p045c.a.f36355d     // Catch: java.lang.Throwable -> L27
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L27
                    r0.writeString(r4)     // Catch: java.lang.Throwable -> L27
                    r4 = 41251(0xa123, float:5.7805E-41)
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L27
                    r4 = 0
                    r0.writeString(r4)     // Catch: java.lang.Throwable -> L27
                    r1 = 1
                    r0.writeInt(r1)     // Catch: java.lang.Throwable -> L27
                    r2 = 0
                    r5.writeToParcel(r0, r2)     // Catch: java.lang.Throwable -> L27
                    android.os.IBinder r3 = r3.f36357f     // Catch: java.lang.Throwable -> L27
                    r3.transact(r1, r0, r4, r1)     // Catch: java.lang.Throwable -> L27
                    r0.recycle()
                    return
                L27:
                    r3 = move-exception
                    r0.recycle()
                    throw r3
            }

            @Override // android.os.IInterface
            public final android.os.IBinder asBinder() {
                    r0 = this;
                    android.os.IBinder r0 = r0.f36357f
                    return r0
            }
        }
    }

    static {
            r0 = 36
            r1 = 46
            java.lang.String r2 = "android$support$v4$app$INotificationSideChannel"
            java.lang.String r0 = r2.replace(r0, r1)
            p045c.a.f36355d = r0
            return
    }

    void V0(java.lang.String r1, android.app.Notification r2) throws android.os.RemoteException;
}
