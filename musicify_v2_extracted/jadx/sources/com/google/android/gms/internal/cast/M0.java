package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class M0 extends I implements N0 {
    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        switch (i10) {
            case 2:
                Status status = (Status) C4369c0.a(parcel, Status.CREATOR);
                K0 k10 = (K0) C4369c0.a(parcel, K0.CREATOR);
                C4369c0.d(parcel);
                Q0(status, k10);
                return true;
            case 3:
                C4369c0.d(parcel);
                throw new IllegalStateException("Not implemented.");
            case 4:
                C4369c0.d(parcel);
                throw new IllegalStateException("Not implemented.");
            case 5:
                Status status2 = (Status) C4369c0.a(parcel, Status.CREATOR);
                C4369c0.d(parcel);
                a2(status2);
                return true;
            case 6:
                parcel.createStringArrayList();
                C4369c0.d(parcel);
                throw new IllegalStateException("Not implemented.");
            case 7:
                C4369c0.d(parcel);
                throw new IllegalStateException("Not implemented.");
            case 8:
                parcel.readInt();
                C4369c0.d(parcel);
                throw new IllegalStateException("Not implemented.");
            case 9:
                C4369c0.d(parcel);
                throw new IllegalStateException("Not implemented");
            case 10:
                C4369c0.d(parcel);
                throw new IllegalStateException("Not implemented");
            case 11:
                C4369c0.d(parcel);
                throw new IllegalStateException("Not implemented.");
            case 12:
                C4369c0.d(parcel);
                throw new IllegalStateException("Not implemented.");
            case 13:
                C4369c0.d(parcel);
                throw new IllegalStateException("Not implemented.");
            case 14:
                C4369c0.d(parcel);
                throw new IllegalStateException("Not implemented.");
            case 15:
                C4369c0.d(parcel);
                throw new IllegalStateException("Not implemented.");
            default:
                return false;
        }
    }
}
