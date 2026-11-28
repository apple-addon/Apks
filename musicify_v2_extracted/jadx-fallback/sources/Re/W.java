package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W extends com.google.android.gms.internal.measurement.S implements Re.U {
    public W(android.os.IBinder r2) {
            r1 = this;
            java.lang.String r0 = "com.google.android.gms.measurement.internal.IMeasurementService"
            r1.<init>(r2, r0)
            return
    }

    @Override // Re.U
    public final void B0(long r2, java.lang.String r4, java.lang.String r5, java.lang.String r6) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeLong(r2)
            r0.writeString(r4)
            r0.writeString(r5)
            r0.writeString(r6)
            r2 = 10
            r1.j1(r0, r2)
            return
    }

    @Override // Re.U
    public final java.util.List<Re.O3> C(Re.k4 r2, android.os.Bundle r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            com.google.android.gms.internal.measurement.U.c(r0, r3)
            r2 = 24
            android.os.Parcel r1 = r1.A(r0, r2)
            android.os.Parcelable$Creator<Re.O3> r2 = Re.O3.CREATOR
            java.util.ArrayList r2 = r1.createTypedArrayList(r2)
            r1.recycle()
            return r2
    }

    @Override // Re.U
    /* JADX INFO: renamed from: C */
    public final void mo6C(Re.k4 r2, android.os.Bundle r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r3)
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r2 = 19
            r1.j1(r0, r2)
            return
    }

    @Override // Re.U
    public final void C2(Re.G r2, Re.k4 r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            com.google.android.gms.internal.measurement.U.c(r0, r3)
            r2 = 1
            r1.j1(r0, r2)
            return
    }

    @Override // Re.U
    public final java.util.List<Re.C1926i> E0(java.lang.String r2, java.lang.String r3, java.lang.String r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r2 = r1.s()
            r0 = 0
            r2.writeString(r0)
            r2.writeString(r3)
            r2.writeString(r4)
            r3 = 17
            android.os.Parcel r1 = r1.A(r2, r3)
            android.os.Parcelable$Creator<Re.i> r2 = Re.C1926i.CREATOR
            java.util.ArrayList r2 = r1.createTypedArrayList(r2)
            r1.recycle()
            return r2
    }

    @Override // Re.U
    public final java.util.List<Re.i4> E3(java.lang.String r2, java.lang.String r3, boolean r4, Re.k4 r5) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeString(r2)
            r0.writeString(r3)
            java.lang.ClassLoader r2 = com.google.android.gms.internal.measurement.U.f53608a
            r0.writeInt(r4)
            com.google.android.gms.internal.measurement.U.c(r0, r5)
            r2 = 14
            android.os.Parcel r1 = r1.A(r0, r2)
            android.os.Parcelable$Creator<Re.i4> r2 = Re.i4.CREATOR
            java.util.ArrayList r2 = r1.createTypedArrayList(r2)
            r1.recycle()
            return r2
    }

    @Override // Re.U
    public final void G3(Re.k4 r2, Re.U3 r3, Re.InterfaceC1887a0 r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            com.google.android.gms.internal.measurement.U.c(r0, r3)
            com.google.android.gms.internal.measurement.U.b(r0, r4)
            r2 = 29
            r1.j1(r0, r2)
            return
    }

    @Override // Re.U
    public final void J(Re.k4 r2, Re.C1916g r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            com.google.android.gms.internal.measurement.U.c(r0, r3)
            r2 = 30
            r1.j1(r0, r2)
            return
    }

    @Override // Re.U
    public final java.util.List<Re.C1926i> J3(java.lang.String r2, java.lang.String r3, Re.k4 r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeString(r2)
            r0.writeString(r3)
            com.google.android.gms.internal.measurement.U.c(r0, r4)
            r2 = 16
            android.os.Parcel r1 = r1.A(r0, r2)
            android.os.Parcelable$Creator<Re.i> r2 = Re.C1926i.CREATOR
            java.util.ArrayList r2 = r1.createTypedArrayList(r2)
            r1.recycle()
            return r2
    }

    @Override // Re.U
    public final void K2(Re.k4 r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r2 = 25
            r1.j1(r0, r2)
            return
    }

    @Override // Re.U
    public final void K3(Re.k4 r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r2 = 18
            r1.j1(r0, r2)
            return
    }

    @Override // Re.U
    public final Re.C1946m L0(Re.k4 r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r2 = 21
            android.os.Parcel r1 = r1.A(r0, r2)
            android.os.Parcelable$Creator<Re.m> r2 = Re.C1946m.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.measurement.U.a(r1, r2)
            Re.m r2 = (Re.C1946m) r2
            r1.recycle()
            return r2
    }

    @Override // Re.U
    public final void M0(Re.i4 r2, Re.k4 r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            com.google.android.gms.internal.measurement.U.c(r0, r3)
            r2 = 2
            r1.j1(r0, r2)
            return
    }

    @Override // Re.U
    public final void Q(Re.k4 r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r2 = 4
            r1.j1(r0, r2)
            return
    }

    @Override // Re.U
    public final void V2(Re.k4 r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r2 = 6
            r1.j1(r0, r2)
            return
    }

    @Override // Re.U
    public final java.util.List<Re.i4> b0(java.lang.String r2, java.lang.String r3, java.lang.String r4, boolean r5) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r2 = r1.s()
            r0 = 0
            r2.writeString(r0)
            r2.writeString(r3)
            r2.writeString(r4)
            java.lang.ClassLoader r3 = com.google.android.gms.internal.measurement.U.f53608a
            r2.writeInt(r5)
            r3 = 15
            android.os.Parcel r1 = r1.A(r2, r3)
            android.os.Parcelable$Creator<Re.i4> r2 = Re.i4.CREATOR
            java.util.ArrayList r2 = r1.createTypedArrayList(r2)
            r1.recycle()
            return r2
    }

    @Override // Re.U
    public final void k3(Re.k4 r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r2 = 26
            r1.j1(r0, r2)
            return
    }

    @Override // Re.U
    public final void l0(Re.k4 r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r2 = 27
            r1.j1(r0, r2)
            return
    }

    @Override // Re.U
    public final byte[] m3(Re.G r2, java.lang.String r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r0.writeString(r3)
            r2 = 9
            android.os.Parcel r1 = r1.A(r0, r2)
            byte[] r2 = r1.createByteArray()
            r1.recycle()
            return r2
    }

    @Override // Re.U
    public final void o2(Re.C1926i r2, Re.k4 r3) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            com.google.android.gms.internal.measurement.U.c(r0, r3)
            r2 = 12
            r1.j1(r0, r2)
            return
    }

    @Override // Re.U
    public final void r3(Re.k4 r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r2 = 20
            r1.j1(r0, r2)
            return
    }

    @Override // Re.U
    public final java.lang.String x0(Re.k4 r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            r2 = 11
            android.os.Parcel r1 = r1.A(r0, r2)
            java.lang.String r2 = r1.readString()
            r1.recycle()
            return r2
    }

    @Override // Re.U
    public final void y1(Re.k4 r2, android.os.Bundle r3, Re.V r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.measurement.U.c(r0, r2)
            com.google.android.gms.internal.measurement.U.c(r0, r3)
            com.google.android.gms.internal.measurement.U.b(r0, r4)
            r2 = 31
            r1.j1(r0, r2)
            return
    }
}
