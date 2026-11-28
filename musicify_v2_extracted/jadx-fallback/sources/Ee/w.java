package Ee;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class w extends Ee.p {
    @Override // Ee.p
    public final boolean s(int r2, android.os.Parcel r3, android.os.Parcel r4) throws android.os.RemoteException {
            r1 = this;
            r4 = 1
            if (r2 != r4) goto L1e
            android.os.Parcelable$Creator<com.google.android.gms.common.api.Status> r2 = com.google.android.gms.common.api.Status.CREATOR
            android.os.Parcelable r2 = Ee.q.a(r3, r2)
            com.google.android.gms.common.api.Status r2 = (com.google.android.gms.common.api.Status) r2
            android.os.Parcelable$Creator r0 = android.app.PendingIntent.CREATOR
            android.os.Parcelable r0 = Ee.q.a(r3, r0)
            android.app.PendingIntent r0 = (android.app.PendingIntent) r0
            Ee.q.b(r3)
            Ee.k r1 = (Ee.k) r1
            Ve.l r1 = r1.f3376f
            C3.C0984b.m(r2, r0, r1)
            return r4
        L1e:
            r1 = 0
            return r1
    }
}
