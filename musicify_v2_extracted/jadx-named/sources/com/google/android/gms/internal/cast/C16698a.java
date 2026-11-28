package com.google.android.gms.internal.cast;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C16698a implements IInterface {

    /* JADX INFO: renamed from: f */
    public final IBinder f54491f;

    /* JADX INFO: renamed from: g */
    public final String f54492g;

    public C16698a(IBinder iBinder, String str) {
        this.f54491f = iBinder;
        this.f54492g = str;
    }

    /* JADX INFO: renamed from: A */
    public final Parcel m20484A(Parcel parcel, int i10) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f54491f.transact(i10, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e10) {
                parcelObtain.recycle();
                throw e10;
            }
        } catch (Throwable th2) {
            parcel.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: M3 */
    public final void m20485M3(Parcel parcel, int i10) throws RemoteException {
        try {
            this.f54491f.transact(i10, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f54491f;
    }

    /* JADX INFO: renamed from: j1 */
    public final void m20486j1(Parcel parcel, int i10) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f54491f.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: s */
    public final Parcel m20487s() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f54492g);
        return parcelObtain;
    }
}
