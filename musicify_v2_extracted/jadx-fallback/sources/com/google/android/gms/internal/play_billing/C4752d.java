package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4752d extends com.google.android.gms.internal.play_billing.C4768h implements com.google.android.gms.internal.play_billing.InterfaceC4760f {
    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final void A3(android.os.Bundle r3, p377s6.V r4) throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            int r1 = com.google.android.gms.internal.play_billing.C4776j.f54114a
            r1 = 1
            r0.writeInt(r1)
            r1 = 0
            r3.writeToParcel(r0, r1)
            r0.writeStrongBinder(r4)
            r3 = 2001(0x7d1, float:2.804E-42)
            r2.M3(r0, r3)
            return
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final void G0(java.lang.String r3, android.os.Bundle r4, p377s6.E r5) throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 25
            r0.writeInt(r1)
            r0.writeString(r3)
            int r3 = com.google.android.gms.internal.play_billing.C4776j.f54114a
            r3 = 1
            r0.writeInt(r3)
            r3 = 0
            r4.writeToParcel(r0, r3)
            r0.writeStrongBinder(r5)
            r3 = 2101(0x835, float:2.944E-42)
            r2.M3(r0, r3)
            return
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final int K0(int r2, java.lang.String r3, java.lang.String r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeInt(r2)
            r0.writeString(r3)
            r0.writeString(r4)
            r2 = 1
            android.os.Parcel r1 = r1.A(r0, r2)
            int r2 = r1.readInt()
            r1.recycle()
            return r2
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final android.os.Bundle P(java.lang.String r3, java.lang.String r4, android.os.Bundle r5) throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 9
            r0.writeInt(r1)
            r0.writeString(r3)
            r0.writeString(r4)
            int r3 = com.google.android.gms.internal.play_billing.C4776j.f54114a
            r3 = 1
            r0.writeInt(r3)
            r3 = 0
            r5.writeToParcel(r0, r3)
            r3 = 902(0x386, float:1.264E-42)
            android.os.Parcel r2 = r2.A(r0, r3)
            android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.play_billing.C4776j.a(r2)
            android.os.Bundle r3 = (android.os.Bundle) r3
            r2.recycle()
            return r3
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final void T1(java.lang.String r3, android.os.Bundle r4, com.android.billingclient.api.g r5) throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 18
            r0.writeInt(r1)
            r0.writeString(r3)
            int r3 = com.google.android.gms.internal.play_billing.C4776j.f54114a
            r3 = 1
            r0.writeInt(r3)
            r3 = 0
            r4.writeToParcel(r0, r3)
            r0.writeStrongBinder(r5)
            r3 = 1301(0x515, float:1.823E-42)
            r2.j1(r0, r3)
            return
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final android.os.Bundle Y1(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, android.os.Bundle r6) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeInt(r2)
            r0.writeString(r3)
            r0.writeString(r4)
            r0.writeString(r5)
            r2 = 0
            r0.writeString(r2)
            int r2 = com.google.android.gms.internal.play_billing.C4776j.f54114a
            r2 = 1
            r0.writeInt(r2)
            r2 = 0
            r6.writeToParcel(r0, r2)
            r2 = 8
            android.os.Parcel r1 = r1.A(r0, r2)
            android.os.Parcelable$Creator r2 = android.os.Bundle.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.play_billing.C4776j.a(r1)
            android.os.Bundle r2 = (android.os.Bundle) r2
            r1.recycle()
            return r2
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final void d2(java.lang.String r3, android.os.Bundle r4, p377s6.F r5) throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 12
            r0.writeInt(r1)
            r0.writeString(r3)
            int r3 = com.google.android.gms.internal.play_billing.C4776j.f54114a
            r3 = 1
            r0.writeInt(r3)
            r3 = 0
            r4.writeToParcel(r0, r3)
            r0.writeStrongBinder(r5)
            r3 = 1201(0x4b1, float:1.683E-42)
            r2.j1(r0, r3)
            return
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final android.os.Bundle e2(java.lang.String r3, java.lang.String r4, java.lang.String r5) throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 3
            r0.writeInt(r1)
            r0.writeString(r3)
            r0.writeString(r4)
            r0.writeString(r5)
            r3 = 4
            android.os.Parcel r2 = r2.A(r0, r3)
            android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.play_billing.C4776j.a(r2)
            android.os.Bundle r3 = (android.os.Bundle) r3
            r2.recycle()
            return r3
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final int k0(int r2, android.os.Bundle r3, java.lang.String r4, java.lang.String r5) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeInt(r2)
            r0.writeString(r4)
            r0.writeString(r5)
            int r2 = com.google.android.gms.internal.play_billing.C4776j.f54114a
            r2 = 1
            r0.writeInt(r2)
            r2 = 0
            r3.writeToParcel(r0, r2)
            r2 = 10
            android.os.Parcel r1 = r1.A(r0, r2)
            int r2 = r1.readInt()
            r1.recycle()
            return r2
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final android.os.Bundle w1(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, android.os.Bundle r6) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeInt(r2)
            r0.writeString(r3)
            r0.writeString(r4)
            r0.writeString(r5)
            int r2 = com.google.android.gms.internal.play_billing.C4776j.f54114a
            r2 = 1
            r0.writeInt(r2)
            r2 = 0
            r6.writeToParcel(r0, r2)
            r2 = 11
            android.os.Parcel r1 = r1.A(r0, r2)
            android.os.Parcelable$Creator r2 = android.os.Bundle.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.play_billing.C4776j.a(r1)
            android.os.Bundle r2 = (android.os.Bundle) r2
            r1.recycle()
            return r2
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final android.os.Bundle w3(java.lang.String r3, java.lang.String r4, java.lang.String r5) throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 3
            r0.writeInt(r1)
            r0.writeString(r3)
            r0.writeString(r4)
            r0.writeString(r5)
            r3 = 0
            r0.writeString(r3)
            android.os.Parcel r2 = r2.A(r0, r1)
            android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.play_billing.C4776j.a(r2)
            android.os.Bundle r3 = (android.os.Bundle) r3
            r2.recycle()
            return r3
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4760f
    public final android.os.Bundle x3(int r2, java.lang.String r3, java.lang.String r4, android.os.Bundle r5, android.os.Bundle r6) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeInt(r2)
            r0.writeString(r3)
            r0.writeString(r4)
            int r2 = com.google.android.gms.internal.play_billing.C4776j.f54114a
            r2 = 1
            r0.writeInt(r2)
            r3 = 0
            r5.writeToParcel(r0, r3)
            r0.writeInt(r2)
            r6.writeToParcel(r0, r3)
            r2 = 901(0x385, float:1.263E-42)
            android.os.Parcel r1 = r1.A(r0, r2)
            android.os.Parcelable$Creator r2 = android.os.Bundle.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.play_billing.C4776j.a(r1)
            android.os.Bundle r2 = (android.os.Bundle) r2
            r1.recycle()
            return r2
    }
}
