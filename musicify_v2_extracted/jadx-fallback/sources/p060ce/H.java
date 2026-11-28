package p060ce;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class H extends com.google.android.gms.internal.cast.I {
    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int r3, android.os.Parcel r4, android.os.Parcel r5) throws android.os.RemoteException {
            r2 = this;
            r0 = 1
            r1 = 0
            switch(r3) {
                case 1: goto La6;
                case 2: goto L90;
                case 3: goto L7a;
                case 4: goto L63;
                case 5: goto L54;
                case 6: goto L4a;
                case 7: goto L34;
                case 8: goto L1d;
                case 9: goto L6;
                default: goto L5;
            }
        L5:
            return r1
        L6:
            android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.cast.C4369c0.a(r4, r3)
            android.os.Bundle r3 = (android.os.Bundle) r3
            com.google.android.gms.internal.cast.C4369c0.d(r4)
            ce.J r2 = (p060ce.J) r2
            ce.i r2 = r2.f37203f
            r2.h(r3)
            r5.writeNoException()
            goto Lb5
        L1d:
            android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.cast.C4369c0.a(r4, r3)
            android.os.Bundle r3 = (android.os.Bundle) r3
            com.google.android.gms.internal.cast.C4369c0.d(r4)
            ce.J r2 = (p060ce.J) r2
            ce.i r2 = r2.f37203f
            r2.d(r3)
            r5.writeNoException()
            goto Lb5
        L34:
            android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.cast.C4369c0.a(r4, r3)
            android.os.Bundle r3 = (android.os.Bundle) r3
            com.google.android.gms.internal.cast.C4369c0.d(r4)
            ce.J r2 = (p060ce.J) r2
            ce.i r2 = r2.f37203f
            r2.e(r3)
            r5.writeNoException()
            goto Lb5
        L4a:
            r5.writeNoException()
            r2 = 12451000(0xbdfcb8, float:1.7447567E-38)
            r5.writeInt(r2)
            goto Lb5
        L54:
            ce.J r2 = (p060ce.J) r2
            ce.i r2 = r2.f37203f
            long r2 = r2.b()
            r5.writeNoException()
            r5.writeLong(r2)
            goto Lb5
        L63:
            int r3 = com.google.android.gms.internal.cast.C4369c0.f53090a
            int r3 = r4.readInt()
            if (r3 == 0) goto L6c
            r1 = r0
        L6c:
            com.google.android.gms.internal.cast.C4369c0.d(r4)
            ce.J r2 = (p060ce.J) r2
            ce.i r2 = r2.f37203f
            r2.a(r1)
            r5.writeNoException()
            goto Lb5
        L7a:
            android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.cast.C4369c0.a(r4, r3)
            android.os.Bundle r3 = (android.os.Bundle) r3
            com.google.android.gms.internal.cast.C4369c0.d(r4)
            ce.J r2 = (p060ce.J) r2
            ce.i r2 = r2.f37203f
            r2.f(r3)
            r5.writeNoException()
            goto Lb5
        L90:
            android.os.Parcelable$Creator r3 = android.os.Bundle.CREATOR
            android.os.Parcelable r3 = com.google.android.gms.internal.cast.C4369c0.a(r4, r3)
            android.os.Bundle r3 = (android.os.Bundle) r3
            com.google.android.gms.internal.cast.C4369c0.d(r4)
            ce.J r2 = (p060ce.J) r2
            ce.i r2 = r2.f37203f
            r2.g(r3)
            r5.writeNoException()
            goto Lb5
        La6:
            ce.J r2 = (p060ce.J) r2
            ve.b r3 = new ve.b
            ce.i r2 = r2.f37203f
            r3.<init>(r2)
            r5.writeNoException()
            com.google.android.gms.internal.cast.C4369c0.c(r5, r3)
        Lb5:
            return r0
    }
}
