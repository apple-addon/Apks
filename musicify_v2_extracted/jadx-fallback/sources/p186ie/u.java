package p186ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Messenger f59829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p186ie.l f59830b;

    public u(android.os.IBinder r4) throws android.os.RemoteException {
            r3 = this;
            r3.<init>()
            java.lang.String r0 = r4.getInterfaceDescriptor()
            java.lang.String r1 = "android.os.IMessenger"
            boolean r1 = java.util.Objects.equals(r0, r1)
            r2 = 0
            if (r1 == 0) goto L1a
            android.os.Messenger r0 = new android.os.Messenger
            r0.<init>(r4)
            r3.f59829a = r0
            r3.f59830b = r2
            return
        L1a:
            java.lang.String r1 = "com.google.android.gms.iid.IMessengerCompat"
            boolean r1 = java.util.Objects.equals(r0, r1)
            if (r1 == 0) goto L2c
            ie.l r0 = new ie.l
            r0.<init>(r4)
            r3.f59830b = r0
            r3.f59829a = r2
            return
        L2c:
            java.lang.String r3 = java.lang.String.valueOf(r0)
            java.lang.String r4 = "Invalid interface descriptor: "
            r4.concat(r3)
            android.os.RemoteException r3 = new android.os.RemoteException
            r3.<init>()
            throw r3
    }
}
