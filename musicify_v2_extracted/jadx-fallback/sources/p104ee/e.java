package p104ee;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends com.google.android.gms.internal.cast.C4352a implements p104ee.g {
    @Override // p104ee.g
    public final android.graphics.Bitmap W(android.net.Uri r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.cast.C4369c0.b(r0, r2)
            r2 = 1
            android.os.Parcel r1 = r1.A(r0, r2)
            android.os.Parcelable$Creator r2 = android.graphics.Bitmap.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.cast.C4369c0.a(r1, r2)
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            r1.recycle()
            return r2
    }
}
