package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Y extends com.google.android.gms.internal.measurement.V implements Re.V {
    @Override // com.google.android.gms.internal.measurement.V
    public final boolean s(int r1, android.os.Parcel r2, android.os.Parcel r3) throws android.os.RemoteException {
            r0 = this;
            r3 = 2
            if (r1 != r3) goto L13
            android.os.Parcelable$Creator<Re.O3> r1 = Re.O3.CREATOR
            java.util.ArrayList r1 = r2.createTypedArrayList(r1)
            com.google.android.gms.internal.measurement.U.d(r2)
            Re.V2 r0 = (Re.V2) r0
            r0.H2(r1)
            r0 = 1
            return r0
        L13:
            r0 = 0
            return r0
    }
}
