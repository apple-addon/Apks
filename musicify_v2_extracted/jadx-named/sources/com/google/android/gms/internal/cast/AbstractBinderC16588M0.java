package com.google.android.gms.internal.cast;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC16588M0 extends BinderC16555I implements InterfaceC16596N0 {
    @Override // com.google.android.gms.internal.cast.BinderC16555I
    /* JADX INFO: renamed from: s */
    public final boolean mo14776s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        switch (i10) {
            case 2:
                Status status = (Status) C16717c0.m20494a(parcel, Status.CREATOR);
                C16572K0 c16572k0 = (C16572K0) C16717c0.m20494a(parcel, C16572K0.CREATOR);
                C16717c0.m20497d(parcel);
                mo20366Q0(status, c16572k0);
                return true;
            case 3:
                C16717c0.m20497d(parcel);
                throw new IllegalStateException("Not implemented.");
            case 4:
                C16717c0.m20497d(parcel);
                throw new IllegalStateException("Not implemented.");
            case 5:
                Status status2 = (Status) C16717c0.m20494a(parcel, Status.CREATOR);
                C16717c0.m20497d(parcel);
                mo20446a2(status2);
                return true;
            case 6:
                parcel.createStringArrayList();
                C16717c0.m20497d(parcel);
                throw new IllegalStateException("Not implemented.");
            case 7:
                C16717c0.m20497d(parcel);
                throw new IllegalStateException("Not implemented.");
            case 8:
                parcel.readInt();
                C16717c0.m20497d(parcel);
                throw new IllegalStateException("Not implemented.");
            case 9:
                C16717c0.m20497d(parcel);
                throw new IllegalStateException("Not implemented");
            case 10:
                C16717c0.m20497d(parcel);
                throw new IllegalStateException("Not implemented");
            case 11:
                C16717c0.m20497d(parcel);
                throw new IllegalStateException("Not implemented.");
            case 12:
                C16717c0.m20497d(parcel);
                throw new IllegalStateException("Not implemented.");
            case 13:
                C16717c0.m20497d(parcel);
                throw new IllegalStateException("Not implemented.");
            case 14:
                C16717c0.m20497d(parcel);
                throw new IllegalStateException("Not implemented.");
            case 15:
                C16717c0.m20497d(parcel);
                throw new IllegalStateException("Not implemented.");
            default:
                return false;
        }
    }
}
