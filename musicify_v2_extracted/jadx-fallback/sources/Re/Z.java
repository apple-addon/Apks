package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Z extends com.google.android.gms.internal.measurement.V implements Re.InterfaceC1887a0 {
    @Override // com.google.android.gms.internal.measurement.V
    public final boolean s(int r1, android.os.Parcel r2, android.os.Parcel r3) throws android.os.RemoteException {
            r0 = this;
            r3 = 2
            if (r1 != r3) goto L15
            android.os.Parcelable$Creator<Re.W3> r1 = Re.W3.CREATOR
            android.os.Parcelable r1 = com.google.android.gms.internal.measurement.U.a(r2, r1)
            Re.W3 r1 = (Re.W3) r1
            com.google.android.gms.internal.measurement.U.d(r2)
            Re.X2 r0 = (Re.X2) r0
            r0.r1(r1)
            r0 = 1
            return r0
        L15:
            r0 = 0
            return r0
    }
}
