package Lf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface b extends android.os.IInterface {

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Me.b implements Lf.b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f11733f = 0;

        /* JADX INFO: renamed from: Lf.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0102a extends Me.a implements Lf.b {
            @Override // Lf.b
            public final void E2(java.lang.String r3, android.os.Bundle r4, Kf.n r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "com.google.android.play.agesignals.protocol.IAgeSignalsService"
                    r0.writeInterfaceToken(r1)
                    r0.writeString(r3)
                    int r3 = Me.c.f12457a
                    r3 = 1
                    r0.writeInt(r3)
                    r1 = 0
                    r4.writeToParcel(r0, r1)
                    r0.writeStrongBinder(r5)
                    android.os.IBinder r2 = r2.f12456f     // Catch: java.lang.Throwable -> L24
                    r4 = 0
                    r5 = 2
                    r2.transact(r5, r0, r4, r3)     // Catch: java.lang.Throwable -> L24
                    r0.recycle()
                    return
                L24:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // Lf.b
            public final void r2(java.lang.String r3, android.os.Bundle r4, Kf.o r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "com.google.android.play.agesignals.protocol.IAgeSignalsService"
                    r0.writeInterfaceToken(r1)
                    r0.writeString(r3)
                    int r3 = Me.c.f12457a
                    r3 = 1
                    r0.writeInt(r3)
                    r1 = 0
                    r4.writeToParcel(r0, r1)
                    r0.writeStrongBinder(r5)
                    android.os.IBinder r2 = r2.f12456f     // Catch: java.lang.Throwable -> L23
                    r4 = 0
                    r2.transact(r3, r0, r4, r3)     // Catch: java.lang.Throwable -> L23
                    r0.recycle()
                    return
                L23:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }
        }
    }

    void E2(java.lang.String r1, android.os.Bundle r2, Kf.n r3) throws android.os.RemoteException;

    void r2(java.lang.String r1, android.os.Bundle r2, Kf.o r3) throws android.os.RemoteException;
}
