package p460we;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends Ie.a {
    public final p441ve.a M3(p441ve.b r2, java.lang.String r3, int r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.A()
            Ie.j.b(r0, r2)
            r0.writeString(r3)
            r0.writeInt(r4)
            r2 = 4
            android.os.Parcel r1 = r1.s(r0, r2)
            android.os.IBinder r2 = r1.readStrongBinder()
            ve.a r2 = p441ve.a.AbstractBinderC0855a.A(r2)
            r1.recycle()
            return r2
    }

    public final p441ve.a N3(p441ve.b r2, java.lang.String r3, boolean r4, long r5) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.A()
            Ie.j.b(r0, r2)
            r0.writeString(r3)
            r0.writeInt(r4)
            r0.writeLong(r5)
            r2 = 7
            android.os.Parcel r1 = r1.s(r0, r2)
            android.os.IBinder r2 = r1.readStrongBinder()
            ve.a r2 = p441ve.a.AbstractBinderC0855a.A(r2)
            r1.recycle()
            return r2
    }

    public final p441ve.a O3(p441ve.b r2, java.lang.String r3, int r4, p441ve.b r5) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.A()
            Ie.j.b(r0, r2)
            r0.writeString(r3)
            r0.writeInt(r4)
            Ie.j.b(r0, r5)
            r2 = 8
            android.os.Parcel r1 = r1.s(r0, r2)
            android.os.IBinder r2 = r1.readStrongBinder()
            ve.a r2 = p441ve.a.AbstractBinderC0855a.A(r2)
            r1.recycle()
            return r2
    }

    public final p441ve.a j1(p441ve.b r2, java.lang.String r3, int r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.A()
            Ie.j.b(r0, r2)
            r0.writeString(r3)
            r0.writeInt(r4)
            r2 = 2
            android.os.Parcel r1 = r1.s(r0, r2)
            android.os.IBinder r2 = r1.readStrongBinder()
            ve.a r2 = p441ve.a.AbstractBinderC0855a.A(r2)
            r1.recycle()
            return r2
    }
}
