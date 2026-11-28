package p023b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface a extends android.os.IInterface {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String f34137c = null;

    /* JADX INFO: renamed from: b.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractBinderC0410a extends android.os.Binder implements p023b.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f34138f = 0;

        /* JADX INFO: renamed from: b.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0411a implements p023b.a {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public android.os.IBinder f34139f;

            @Override // p023b.a
            public final boolean F3() throws android.os.RemoteException {
                    r4 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = p023b.a.f34137c     // Catch: java.lang.Throwable -> L2a
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L2a
                    r2 = 0
                    r0.writeLong(r2)     // Catch: java.lang.Throwable -> L2a
                    android.os.IBinder r4 = r4.f34139f     // Catch: java.lang.Throwable -> L2a
                    r2 = 2
                    r3 = 0
                    r4.transact(r2, r0, r1, r3)     // Catch: java.lang.Throwable -> L2a
                    r1.readException()     // Catch: java.lang.Throwable -> L2a
                    int r4 = r1.readInt()     // Catch: java.lang.Throwable -> L2a
                    if (r4 == 0) goto L23
                    r3 = 1
                L23:
                    r1.recycle()
                    r0.recycle()
                    return r3
                L2a:
                    r4 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r4
            }

            @Override // android.os.IInterface
            public final android.os.IBinder asBinder() {
                    r0 = this;
                    android.os.IBinder r0 = r0.f34139f
                    return r0
            }
        }
    }

    static {
            r0 = 36
            r1 = 46
            java.lang.String r2 = "android$support$customtabs$ICustomTabsService"
            java.lang.String r0 = r2.replace(r0, r1)
            p023b.a.f34137c = r0
            return
    }

    boolean F3() throws android.os.RemoteException;
}
