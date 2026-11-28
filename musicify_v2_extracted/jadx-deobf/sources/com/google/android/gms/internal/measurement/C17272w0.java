package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17272w0 extends C17055S implements InterfaceC17258u0 {
    public C17272w0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17258u0
    /* JADX INFO: renamed from: a */
    public final int mo20751a() throws RemoteException {
        Parcel parcelM21265A = m21265A(m21268s(), 2);
        int i10 = parcelM21265A.readInt();
        parcelM21265A.recycle();
        return i10;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17258u0
    /* JADX INFO: renamed from: m1 */
    public final void mo20752m1(long j10, Bundle bundle, String str, String str2) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        parcelM21268s.writeString(str);
        parcelM21268s.writeString(str2);
        C17069U.m21330c(parcelM21268s, bundle);
        parcelM21268s.writeLong(j10);
        m21267j1(parcelM21268s, 1);
    }
}
