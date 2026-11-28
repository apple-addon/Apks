package p060ce;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends com.google.android.gms.internal.cast.C4352a implements p060ce.A {
    @Override // p060ce.A
    public final int S1(int r2, int r3, android.content.Intent r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.cast.C4369c0.b(r0, r4)
            r0.writeInt(r2)
            r0.writeInt(r3)
            r2 = 2
            android.os.Parcel r1 = r1.A(r0, r2)
            int r2 = r1.readInt()
            r1.recycle()
            return r2
    }

    @Override // p060ce.A
    public final void g() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 4
            r2.j1(r0, r1)
            return
    }

    @Override // p060ce.A
    public final android.os.IBinder n0(android.content.Intent r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.cast.C4369c0.b(r0, r2)
            r2 = 3
            android.os.Parcel r1 = r1.A(r0, r2)
            android.os.IBinder r2 = r1.readStrongBinder()
            r1.recycle()
            return r2
    }

    @Override // p060ce.A
    public final void y3() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 1
            r2.j1(r0, r1)
            return
    }
}
