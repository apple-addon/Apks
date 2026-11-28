package com.google.android.gms.internal.play_billing;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4780k extends C4768h implements InterfaceC4792n {
    @Override // com.google.android.gms.internal.play_billing.InterfaceC4792n
    public final void W1(String str, String str2, p377s6.M m10) throws RemoteException {
        Parcel parcelS = s();
        parcelS.writeString(str);
        parcelS.writeString(str2);
        int i10 = C4776j.f54114a;
        parcelS.writeStrongBinder(m10);
        M3(parcelS, 1);
    }
}
