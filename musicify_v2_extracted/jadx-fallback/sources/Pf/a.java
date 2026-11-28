package Pf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a extends android.os.Binder implements android.os.IInterface {
    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
            r0 = this;
            return r0
    }

    @Override // android.os.Binder
    public final boolean onTransact(int r4, android.os.Parcel r5, android.os.Parcel r6, int r7) throws android.os.RemoteException {
            r3 = this;
            r0 = 16777215(0xffffff, float:2.3509886E-38)
            r1 = 1
            if (r4 <= r0) goto Ld
            boolean r6 = super.onTransact(r4, r5, r6, r7)
            if (r6 == 0) goto L14
            return r1
        Ld:
            java.lang.String r6 = r3.getInterfaceDescriptor()
            r5.enforceInterface(r6)
        L14:
            Pf.f r3 = (Pf.f) r3
            r6 = 2
            r7 = 0
            if (r4 != r6) goto La8
            android.os.Parcelable$Creator r4 = android.os.Bundle.CREATOR
            int r6 = Pf.b.f15432a
            int r6 = r5.readInt()
            if (r6 != 0) goto L26
            r4 = 0
            goto L2c
        L26:
            java.lang.Object r4 = r4.createFromParcel(r5)
            android.os.Parcelable r4 = (android.os.Parcelable) r4
        L2c:
            android.os.Bundle r4 = (android.os.Bundle) r4
            int r5 = r5.dataAvail()
            if (r5 > 0) goto L9c
            Of.h r3 = (Of.h) r3
            Of.i r5 = r3.f15061h
            Pf.p r5 = r5.f15063a
            if (r5 == 0) goto L7a
            Ve.l r6 = r3.f15060g
            java.lang.Object r0 = r5.f15451f
            monitor-enter(r0)
            java.util.HashSet r2 = r5.f15450e     // Catch: java.lang.Throwable -> L77
            r2.remove(r6)     // Catch: java.lang.Throwable -> L77
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L77
            java.lang.Object r6 = r5.f15451f
            monitor-enter(r6)
            java.util.concurrent.atomic.AtomicInteger r0 = r5.f15456k     // Catch: java.lang.Throwable -> L65
            int r0 = r0.get()     // Catch: java.lang.Throwable -> L65
            if (r0 <= 0) goto L67
            java.util.concurrent.atomic.AtomicInteger r0 = r5.f15456k     // Catch: java.lang.Throwable -> L65
            int r0 = r0.decrementAndGet()     // Catch: java.lang.Throwable -> L65
            if (r0 <= 0) goto L67
            Pf.g r5 = r5.f15447b     // Catch: java.lang.Throwable -> L65
            java.lang.String r0 = "Leaving the connection open for other ongoing calls."
            java.lang.Object[] r2 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L65
            r5.a(r0, r2)     // Catch: java.lang.Throwable -> L65
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L65
            goto L7a
        L65:
            r3 = move-exception
            goto L75
        L67:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L65
            Pf.k r6 = new Pf.k
            r6.<init>(r5)
            android.os.Handler r5 = r5.a()
            r5.post(r6)
            goto L7a
        L75:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L65
            throw r3
        L77:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L77
            throw r3
        L7a:
            Pf.g r5 = r3.f15059f
            java.lang.String r6 = "onGetLaunchReviewFlowInfo"
            java.lang.Object[] r7 = new java.lang.Object[r7]
            r5.a(r6, r7)
            java.lang.String r5 = "confirmation_intent"
            java.lang.Object r5 = r4.get(r5)
            android.app.PendingIntent r5 = (android.app.PendingIntent) r5
            java.lang.String r6 = "is_review_no_op"
            boolean r4 = r4.getBoolean(r6)
            Ve.l r3 = r3.f15060g
            Of.c r6 = new Of.c
            r6.<init>(r5, r4)
            r3.d(r6)
            return r1
        L9c:
            android.os.BadParcelableException r3 = new android.os.BadParcelableException
            java.lang.String r4 = "Parcel data not fully consumed, unread size: "
            java.lang.String r4 = F9.c.a(r5, r4)
            r3.<init>(r4)
            throw r3
        La8:
            return r7
    }
}
