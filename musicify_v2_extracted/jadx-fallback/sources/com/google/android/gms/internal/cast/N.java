package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N extends com.google.android.gms.internal.cast.C4352a implements com.google.android.gms.internal.cast.O {
    @Override // com.google.android.gms.internal.cast.O
    public final void D0(java.lang.String r2, android.os.Bundle r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeString(r2)
            com.google.android.gms.internal.cast.C4369c0.b(r0, r3)
            r2 = 1
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.cast.O
    public final void I(java.lang.String r2, android.os.Bundle r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeString(r2)
            com.google.android.gms.internal.cast.C4369c0.b(r0, r3)
            r2 = 4
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.cast.O
    public final void L2(int r2, android.os.Bundle r3, java.lang.String r4, java.lang.String r5) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeString(r4)
            r0.writeString(r5)
            com.google.android.gms.internal.cast.C4369c0.b(r0, r3)
            r0.writeInt(r2)
            r2 = 10
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.cast.O
    public final void V1(java.lang.String r2, java.lang.String r3, android.os.Bundle r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeString(r2)
            r0.writeString(r3)
            com.google.android.gms.internal.cast.C4369c0.b(r0, r4)
            r2 = 9
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.cast.O
    public final int d() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 7
            android.os.Parcel r2 = r2.A(r0, r1)
            int r0 = r2.readInt()
            r2.recycle()
            return r0
    }

    @Override // com.google.android.gms.internal.cast.O
    public final void g0(java.lang.String r2, android.os.Bundle r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeString(r2)
            com.google.android.gms.internal.cast.C4369c0.b(r0, r3)
            r2 = 3
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.cast.O
    public final void i2(java.lang.String r2, java.lang.String r3, android.os.Bundle r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeString(r2)
            r0.writeString(r3)
            com.google.android.gms.internal.cast.C4369c0.b(r0, r4)
            r2 = 8
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.cast.O
    public final void s0(java.lang.String r2, android.os.Bundle r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeString(r2)
            com.google.android.gms.internal.cast.C4369c0.b(r0, r3)
            r2 = 2
            r1.j1(r0, r2)
            return
    }

    @Override // com.google.android.gms.internal.cast.O
    public final void s1(java.lang.String r2, int r3, android.os.Bundle r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeString(r2)
            com.google.android.gms.internal.cast.C4369c0.b(r0, r4)
            r0.writeInt(r3)
            r2 = 6
            r1.j1(r0, r2)
            return
    }
}
