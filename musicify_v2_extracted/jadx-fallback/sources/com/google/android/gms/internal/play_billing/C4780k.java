package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4780k extends com.google.android.gms.internal.play_billing.C4768h implements com.google.android.gms.internal.play_billing.InterfaceC4792n {
    @Override // com.google.android.gms.internal.play_billing.InterfaceC4792n
    public final void W1(java.lang.String r2, java.lang.String r3, p377s6.M r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeString(r2)
            r0.writeString(r3)
            int r2 = com.google.android.gms.internal.play_billing.C4776j.f54114a
            r0.writeStrongBinder(r4)
            r2 = 1
            r1.M3(r0, r2)
            return
    }
}
