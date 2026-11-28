package com.google.android.gms.internal.play_billing;

import android.os.Parcel;
import android.os.RemoteException;
import p868s6.BinderC23043M;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17452k extends C17437h implements InterfaceC17467n {
    @Override // com.google.android.gms.internal.play_billing.InterfaceC17467n
    /* JADX INFO: renamed from: W1 */
    public final void mo22088W1(String str, String str2, BinderC23043M binderC23043M) throws RemoteException {
        Parcel parcelM22066s = m22066s();
        parcelM22066s.writeString(str);
        parcelM22066s.writeString(str2);
        int i10 = C17447j.f55559a;
        parcelM22066s.writeStrongBinder(binderC23043M);
        m22064M3(parcelM22066s, 1);
    }
}
