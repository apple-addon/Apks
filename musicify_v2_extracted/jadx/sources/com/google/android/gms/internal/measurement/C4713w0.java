package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4713w0 extends S implements InterfaceC4699u0 {
    public C4713w0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4699u0
    public final int a() throws RemoteException {
        Parcel parcelA = A(s(), 2);
        int i10 = parcelA.readInt();
        parcelA.recycle();
        return i10;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4699u0
    public final void m1(long j10, Bundle bundle, String str, String str2) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(str);
        parcelS.writeString(str2);
        U.c(parcelS, bundle);
        parcelS.writeLong(j10);
        j1(parcelS, 1);
    }
}
