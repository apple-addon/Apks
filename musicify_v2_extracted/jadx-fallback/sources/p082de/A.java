package p082de;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A extends com.google.android.gms.internal.cast.C4352a implements p082de.J {
    @Override // p082de.J
    public final p441ve.a e() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 2
            android.os.Parcel r2 = r2.A(r0, r1)
            android.os.IBinder r0 = r2.readStrongBinder()
            ve.a r0 = p441ve.a.AbstractBinderC0855a.A(r0)
            r2.recycle()
            return r0
    }
}
