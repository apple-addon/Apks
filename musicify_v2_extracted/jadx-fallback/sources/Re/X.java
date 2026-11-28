package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X extends com.google.android.gms.internal.measurement.S implements Re.V {
    @Override // Re.V
    public final void H2(java.util.List<Re.O3> r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeTypedList(r2)
            r1.M3(r0)
            return
    }
}
