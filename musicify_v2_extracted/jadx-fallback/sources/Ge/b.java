package Ge;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class b extends android.os.Binder implements android.os.IInterface {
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
            boolean r6 = super.onTransact(r3, r4, r5, r6)
            if (r6 == 0) goto L14
            return r1
        Ld:
            java.lang.String r6 = r2.getInterfaceDescriptor()
            r4.enforceInterface(r6)
        L14:
            Te.e r2 = (Te.e) r2
            switch(r3) {
                case 3: goto L6b;
                case 4: goto L5f;
                case 5: goto L19;
                case 6: goto L53;
                case 7: goto L3f;
                case 8: goto L27;
                case 9: goto L1b;
                default: goto L19;
            }
        L19:
            r2 = 0
            return r2
        L1b:
            android.os.Parcelable$Creator<Te.g> r2 = Te.g.CREATOR
            android.os.Parcelable r2 = Ge.c.a(r4, r2)
            Te.g r2 = (Te.g) r2
            Ge.c.b(r4)
            goto L7e
        L27:
            android.os.Parcelable$Creator<Te.k> r3 = Te.k.CREATOR
            android.os.Parcelable r3 = Ge.c.a(r4, r3)
            Te.k r3 = (Te.k) r3
            Ge.c.b(r4)
            le.O r2 = (p245le.O) r2
            le.N r4 = new le.N
            r4.<init>(r2, r3)
            Ge.f r2 = r2.f64368g
            r2.post(r4)
            goto L7e
        L3f:
            android.os.Parcelable$Creator<com.google.android.gms.common.api.Status> r2 = com.google.android.gms.common.api.Status.CREATOR
            android.os.Parcelable r2 = Ge.c.a(r4, r2)
            com.google.android.gms.common.api.Status r2 = (com.google.android.gms.common.api.Status) r2
            android.os.Parcelable$Creator<com.google.android.gms.auth.api.signin.GoogleSignInAccount> r2 = com.google.android.gms.auth.api.signin.GoogleSignInAccount.CREATOR
            android.os.Parcelable r2 = Ge.c.a(r4, r2)
            com.google.android.gms.auth.api.signin.GoogleSignInAccount r2 = (com.google.android.gms.auth.api.signin.GoogleSignInAccount) r2
            Ge.c.b(r4)
            goto L7e
        L53:
            android.os.Parcelable$Creator<com.google.android.gms.common.api.Status> r2 = com.google.android.gms.common.api.Status.CREATOR
            android.os.Parcelable r2 = Ge.c.a(r4, r2)
            com.google.android.gms.common.api.Status r2 = (com.google.android.gms.common.api.Status) r2
            Ge.c.b(r4)
            goto L7e
        L5f:
            android.os.Parcelable$Creator<com.google.android.gms.common.api.Status> r2 = com.google.android.gms.common.api.Status.CREATOR
            android.os.Parcelable r2 = Ge.c.a(r4, r2)
            com.google.android.gms.common.api.Status r2 = (com.google.android.gms.common.api.Status) r2
            Ge.c.b(r4)
            goto L7e
        L6b:
            android.os.Parcelable$Creator<je.b> r2 = p206je.C5155b.CREATOR
            android.os.Parcelable r2 = Ge.c.a(r4, r2)
            je.b r2 = (p206je.C5155b) r2
            android.os.Parcelable$Creator<Te.b> r2 = Te.b.CREATOR
            android.os.Parcelable r2 = Ge.c.a(r4, r2)
            Te.b r2 = (Te.b) r2
            Ge.c.b(r4)
        L7e:
            r5.writeNoException()
            return r1
    }
}
