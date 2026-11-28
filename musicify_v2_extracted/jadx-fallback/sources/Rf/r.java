package Rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class r extends android.os.Binder implements android.os.IInterface {
    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
            r0 = this;
            return r0
    }

    @Override // android.os.Binder
    public final boolean onTransact(int r3, android.os.Parcel r4, android.os.Parcel r5, int r6) throws android.os.RemoteException {
            r2 = this;
            r0 = 16777215(0xffffff, float:2.3509886E-38)
            r1 = 1
            if (r3 <= r0) goto Ld
            boolean r5 = super.onTransact(r3, r4, r5, r6)
            if (r5 == 0) goto L14
            return r1
        Ld:
            java.lang.String r5 = r2.getInterfaceDescriptor()
            r4.enforceInterface(r5)
        L14:
            Rf.z r2 = (Rf.z) r2
            r5 = 2
            if (r3 == r5) goto L61
            r5 = 3
            if (r3 == r5) goto L52
            r5 = 4
            if (r3 == r5) goto L3b
            r5 = 5
            if (r3 == r5) goto L24
            r2 = 0
            return r2
        L24:
            android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
            android.os.Parcelable r3 = Rf.t.a(r4)
            android.os.Bundle r3 = (android.os.Bundle) r3
            Rf.t.b(r4)
            Mf.l r2 = (Mf.l) r2
            Mf.p r3 = r2.f12505g
            Rf.d r3 = r3.f12515e
            Ve.l r2 = r2.f12504f
            r3.c(r2)
            return r1
        L3b:
            android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
            android.os.Parcelable r3 = Rf.t.a(r4)
            android.os.Bundle r3 = (android.os.Bundle) r3
            Rf.t.b(r4)
            Mf.l r2 = (Mf.l) r2
            Mf.p r3 = r2.f12505g
            Rf.d r3 = r3.f12515e
            Ve.l r2 = r2.f12504f
            r3.c(r2)
            return r1
        L52:
            android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
            android.os.Parcelable r3 = Rf.t.a(r4)
            android.os.Bundle r3 = (android.os.Bundle) r3
            Rf.t.b(r4)
            r2.k(r3)
            return r1
        L61:
            android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
            android.os.Parcelable r3 = Rf.t.a(r4)
            android.os.Bundle r3 = (android.os.Bundle) r3
            Rf.t.b(r4)
            r2.d3(r3)
            return r1
    }
}
