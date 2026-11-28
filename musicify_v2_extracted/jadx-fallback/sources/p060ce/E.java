package p060ce;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends com.google.android.gms.internal.cast.C4352a implements p060ce.F {
    @Override // p060ce.F
    public final void T0(p060ce.K r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.cast.C4369c0.c(r0, r2)
            r2 = 2
            r1.j1(r0, r2)
            return
    }

    @Override // p060ce.F
    public final p441ve.a d() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 1
            android.os.Parcel r2 = r2.A(r0, r1)
            android.os.IBinder r0 = r2.readStrongBinder()
            ve.a r0 = p441ve.a.AbstractBinderC0855a.A(r0)
            r2.recycle()
            return r0
    }

    @Override // p060ce.F
    public final void g1(p060ce.K r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.cast.C4369c0.c(r0, r2)
            r2 = 3
            r1.j1(r0, r2)
            return
    }

    @Override // p060ce.F
    public final p441ve.a n() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 7
            android.os.Parcel r2 = r2.A(r0, r1)
            android.os.IBinder r0 = r2.readStrongBinder()
            ve.a r0 = p441ve.a.AbstractBinderC0855a.A(r0)
            r2.recycle()
            return r0
    }

    @Override // p060ce.F
    public final void u3(boolean r3) throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            int r1 = com.google.android.gms.internal.cast.C4369c0.f53090a
            r1 = 1
            r0.writeInt(r1)
            r0.writeInt(r3)
            r3 = 6
            r2.j1(r0, r3)
            return
    }
}
