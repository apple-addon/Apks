package p060ce;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B extends com.google.android.gms.internal.cast.C4352a implements p060ce.D {
    @Override // p060ce.D
    public final void E() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 2153(0x869, float:3.017E-42)
            r0.writeInt(r1)
            r1 = 15
            r2.j1(r0, r1)
            return
    }

    @Override // p060ce.D
    public final int d() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 17
            android.os.Parcel r2 = r2.A(r0, r1)
            int r0 = r2.readInt()
            r2.recycle()
            return r0
    }

    @Override // p060ce.D
    public final p441ve.a e() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 1
            android.os.Parcel r2 = r2.A(r0, r1)
            android.os.IBinder r0 = r2.readStrongBinder()
            ve.a r0 = p441ve.a.AbstractBinderC0855a.A(r0)
            r2.recycle()
            return r0
    }

    @Override // p060ce.D
    public final boolean i() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 5
            android.os.Parcel r2 = r2.A(r0, r1)
            int r0 = com.google.android.gms.internal.cast.C4369c0.f53090a
            int r0 = r2.readInt()
            if (r0 == 0) goto L13
            r0 = 1
            goto L14
        L13:
            r0 = 0
        L14:
            r2.recycle()
            return r0
    }

    @Override // p060ce.D
    public final void i3(int r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeInt(r2)
            r2 = 13
            r1.j1(r0, r2)
            return
    }

    @Override // p060ce.D
    public final boolean l() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 9
            android.os.Parcel r2 = r2.A(r0, r1)
            int r0 = com.google.android.gms.internal.cast.C4369c0.f53090a
            int r0 = r2.readInt()
            if (r0 == 0) goto L14
            r0 = 1
            goto L15
        L14:
            r0 = 0
        L15:
            r2.recycle()
            return r0
    }

    @Override // p060ce.D
    public final void x() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 2151(0x867, float:3.014E-42)
            r0.writeInt(r1)
            r1 = 12
            r2.j1(r0, r1)
            return
    }

    @Override // p060ce.D
    public final int z() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 18
            android.os.Parcel r2 = r2.A(r0, r1)
            int r0 = r2.readInt()
            r2.recycle()
            return r0
    }
}
