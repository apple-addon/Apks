package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C17437h implements IInterface {

    /* JADX INFO: renamed from: f */
    public final IBinder f55552f;

    /* JADX INFO: renamed from: g */
    public final String f55553g;

    public C17437h(IBinder iBinder, String str) {
        this.f55552f = iBinder;
        this.f55553g = str;
    }

    /* JADX INFO: renamed from: A */
    public final Parcel m22063A(Parcel parcel, int i10) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f55552f.transact(i10, parcel, parcelObtain, 0);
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
    public final void m22064M3(Parcel parcel, int i10) throws RemoteException {
        try {
            this.f55552f.transact(i10, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f55552f;
    }

    /* JADX INFO: renamed from: j1 */
    public final void m22065j1(Parcel parcel, int i10) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f55552f.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: s */
    public final Parcel m22066s() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f55553g);
        return parcelObtain;
    }
}
