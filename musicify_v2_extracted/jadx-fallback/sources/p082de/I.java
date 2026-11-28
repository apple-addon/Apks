package p082de;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class I extends com.google.android.gms.internal.cast.I implements p082de.J {
    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int r4, android.os.Parcel r5, android.os.Parcel r6) throws android.os.RemoteException {
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 == r1) goto L55
            r2 = 2
            if (r4 == r2) goto L48
            r2 = 3
            if (r4 == r2) goto L3e
            r2 = 4
            if (r4 == r2) goto Le
            return r0
        Le:
            android.os.Parcelable$Creator<be.k> r4 = p038be.C3122k.CREATOR
            android.os.Parcelable r4 = com.google.android.gms.internal.cast.C4369c0.a(r5, r4)
            be.k r4 = (p038be.C3122k) r4
            android.os.Parcelable$Creator<de.b> r2 = p082de.C4923b.CREATOR
            android.os.Parcelable r2 = com.google.android.gms.internal.cast.C4369c0.a(r5, r2)
            de.b r2 = (p082de.C4923b) r2
            com.google.android.gms.internal.cast.C4369c0.d(r5)
            de.N r3 = (p082de.N) r3
            de.c r3 = r3.f56758f
            r3.getClass()
            int r3 = r2.f56776a
            me.a r3 = p082de.C4924c.a(r4)
            r6.writeNoException()
            if (r3 != 0) goto L37
            r6.writeInt(r0)
            return r1
        L37:
            r6.writeInt(r1)
            r3.writeToParcel(r6, r1)
            return r1
        L3e:
            r6.writeNoException()
            r3 = 12451000(0xbdfcb8, float:1.7447567E-38)
            r6.writeInt(r3)
            return r1
        L48:
            de.N r3 = (p082de.N) r3
            ve.a r3 = r3.e()
            r6.writeNoException()
            com.google.android.gms.internal.cast.C4369c0.c(r6, r3)
            return r1
        L55:
            android.os.Parcelable$Creator<be.k> r4 = p038be.C3122k.CREATOR
            android.os.Parcelable r4 = com.google.android.gms.internal.cast.C4369c0.a(r5, r4)
            be.k r4 = (p038be.C3122k) r4
            r5.readInt()
            com.google.android.gms.internal.cast.C4369c0.d(r5)
            de.N r3 = (p082de.N) r3
            de.c r3 = r3.f56758f
            r3.getClass()
            me.a r3 = p082de.C4924c.a(r4)
            r6.writeNoException()
            if (r3 != 0) goto L77
            r6.writeInt(r0)
            return r1
        L77:
            r6.writeInt(r1)
            r3.writeToParcel(r6, r1)
            return r1
    }
}
