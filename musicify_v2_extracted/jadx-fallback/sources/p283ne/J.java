package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J extends Ie.a implements p283ne.L {
    @Override // p283ne.L
    public final p206je.C F0(p206je.A r3) throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.A()
            int r1 = Ie.j.f7628a
            r1 = 1
            r0.writeInt(r1)
            r1 = 0
            r3.writeToParcel(r0, r1)
            r3 = 6
            android.os.Parcel r2 = r2.s(r0, r3)
            android.os.Parcelable$Creator<je.C> r3 = p206je.C.CREATOR
            android.os.Parcelable r3 = Ie.j.a(r2, r3)
            je.C r3 = (p206je.C) r3
            r2.recycle()
            return r3
    }

    @Override // p283ne.L
    public final boolean h() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.A()
            r1 = 7
            android.os.Parcel r2 = r2.s(r0, r1)
            int r0 = Ie.j.f7628a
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

    @Override // p283ne.L
    public final boolean h3(p206je.E r4, p441ve.b r5) throws android.os.RemoteException {
            r3 = this;
            android.os.Parcel r0 = r3.A()
            int r1 = Ie.j.f7628a
            r1 = 1
            r0.writeInt(r1)
            r2 = 0
            r4.writeToParcel(r0, r2)
            Ie.j.b(r0, r5)
            r4 = 5
            android.os.Parcel r3 = r3.s(r0, r4)
            int r4 = r3.readInt()
            if (r4 == 0) goto L1d
            goto L1e
        L1d:
            r1 = r2
        L1e:
            r3.recycle()
            return r1
    }
}
