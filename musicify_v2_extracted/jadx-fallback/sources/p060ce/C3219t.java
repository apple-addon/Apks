package p060ce;

/* JADX INFO: renamed from: ce.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3219t extends com.google.android.gms.internal.cast.C4352a implements p060ce.InterfaceC3221v {
    @Override // p060ce.InterfaceC3221v
    public final void G1(p206je.C5155b r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.cast.C4369c0.b(r0, r2)
            r2 = 3
            r1.j1(r0, r2)
            return
    }

    @Override // p060ce.InterfaceC3221v
    public final void h1(p038be.C3115d r2, java.lang.String r3, java.lang.String r4, boolean r5) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.cast.C4369c0.b(r0, r2)
            r0.writeString(r3)
            r0.writeString(r4)
            r0.writeInt(r5)
            r2 = 4
            r1.j1(r0, r2)
            return
    }

    @Override // p060ce.InterfaceC3221v
    public final void m(int r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeInt(r2)
            r2 = 2
            r1.j1(r0, r2)
            return
    }

    @Override // p060ce.InterfaceC3221v
    public final void o3() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            int r1 = com.google.android.gms.internal.cast.C4369c0.f53090a
            r1 = 0
            r0.writeInt(r1)
            r1 = 1
            r2.j1(r0, r1)
            return
    }

    @Override // p060ce.InterfaceC3221v
    public final void q(int r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeInt(r2)
            r2 = 5
            r1.j1(r0, r2)
            return
    }

    @Override // p060ce.InterfaceC3221v
    public final void s2(boolean r3) throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            int r1 = com.google.android.gms.internal.cast.C4369c0.f53090a
            r0.writeInt(r3)
            r3 = 0
            r0.writeInt(r3)
            r3 = 6
            r2.j1(r0, r3)
            return
    }
}
