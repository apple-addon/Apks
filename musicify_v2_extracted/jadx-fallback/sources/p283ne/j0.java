package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 extends Ie.a implements p283ne.k0 {
    @Override // p283ne.k0
    public final int d() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.A()
            r1 = 2
            android.os.Parcel r2 = r2.s(r0, r1)
            int r0 = r2.readInt()
            r2.recycle()
            return r0
    }

    @Override // p283ne.k0
    public final p441ve.a f() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.A()
            r1 = 1
            android.os.Parcel r2 = r2.s(r0, r1)
            android.os.IBinder r0 = r2.readStrongBinder()
            ve.a r0 = p441ve.a.AbstractBinderC0855a.A(r0)
            r2.recycle()
            return r0
    }
}
