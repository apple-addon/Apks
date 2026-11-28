package p082de;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K extends com.google.android.gms.internal.cast.C4352a implements p082de.L {
    @Override // p082de.L
    public final java.util.ArrayList e() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 3
            android.os.Parcel r2 = r2.A(r0, r1)
            android.os.Parcelable$Creator<de.e> r0 = p082de.C4926e.CREATOR
            java.util.ArrayList r0 = r2.createTypedArrayList(r0)
            r2.recycle()
            return r0
    }

    @Override // p082de.L
    public final int[] h() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 4
            android.os.Parcel r2 = r2.A(r0, r1)
            int[] r0 = r2.createIntArray()
            r2.recycle()
            return r0
    }
}
