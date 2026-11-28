package Td;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface a extends android.os.IInterface {

    /* JADX INFO: renamed from: Td.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractBinderC0222a extends Dd.b implements Td.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f21454f = 0;

        /* JADX INFO: renamed from: Td.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0223a extends Dd.a implements Td.a {
            @Override // Td.a
            public final android.os.Bundle k(android.os.Bundle r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "com.google.android.finsky.externalreferrer.IGetInstallReferrerService"
                    r0.writeInterfaceToken(r1)
                    int r1 = Dd.c.f2852a
                    r1 = 1
                    r0.writeInt(r1)
                    r2 = 0
                    r4.writeToParcel(r0, r2)
                    android.os.Parcel r4 = android.os.Parcel.obtain()
                    android.os.IBinder r3 = r3.f2851f     // Catch: java.lang.Throwable -> L38 java.lang.RuntimeException -> L3a
                    r3.transact(r1, r0, r4, r2)     // Catch: java.lang.Throwable -> L38 java.lang.RuntimeException -> L3a
                    r4.readException()     // Catch: java.lang.Throwable -> L38 java.lang.RuntimeException -> L3a
                    r0.recycle()
                    android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
                    int r0 = r4.readInt()
                    if (r0 != 0) goto L2c
                    r3 = 0
                    goto L32
                L2c:
                    java.lang.Object r3 = r3.createFromParcel(r4)
                    android.os.Parcelable r3 = (android.os.Parcelable) r3
                L32:
                    android.os.Bundle r3 = (android.os.Bundle) r3
                    r4.recycle()
                    return r3
                L38:
                    r3 = move-exception
                    goto L3f
                L3a:
                    r3 = move-exception
                    r4.recycle()     // Catch: java.lang.Throwable -> L38
                    throw r3     // Catch: java.lang.Throwable -> L38
                L3f:
                    r0.recycle()
                    throw r3
            }
        }
    }

    android.os.Bundle k(android.os.Bundle r1) throws android.os.RemoteException;
}
