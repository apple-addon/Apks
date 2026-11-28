package p060ce;

/* JADX INFO: renamed from: ce.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC3216p extends com.google.android.gms.internal.cast.I {
    @Override // com.google.android.gms.internal.cast.I
    public final boolean s(int r5, android.os.Parcel r6, android.os.Parcel r7) throws android.os.RemoteException {
            r4 = this;
            r0 = 1
            if (r5 == r0) goto La7
            r1 = 2
            if (r5 == r1) goto L61
            r1 = 3
            if (r5 == r1) goto L2d
            r1 = 4
            if (r5 == r1) goto L1b
            r4 = 5
            if (r5 == r4) goto L11
            r4 = 0
            return r4
        L11:
            r7.writeNoException()
            r4 = 12451000(0xbdfcb8, float:1.7447567E-38)
            r7.writeInt(r4)
            return r0
        L1b:
            int r5 = r6.readInt()
            com.google.android.gms.internal.cast.C4369c0.d(r6)
            ce.V r4 = (p060ce.V) r4
            ce.e r4 = r4.f37216f
            r4.p(r5)
            r7.writeNoException()
            return r0
        L2d:
            java.lang.String r5 = r6.readString()
            com.google.android.gms.internal.cast.C4369c0.d(r6)
            ce.V r4 = (p060ce.V) r4
            ce.e r4 = r4.f37216f
            be.Q r6 = r4.f37264i
            if (r6 == 0) goto L5d
            boolean r6 = r6.j()
            if (r6 == 0) goto L5d
            be.Q r4 = r4.f37264i
            r4.getClass()
            le.p$a r6 = p245le.AbstractC5411p.a()
            be.F r1 = new be.F
            r1.<init>(r4, r5)
            r6.f64446a = r1
            r5 = 8409(0x20d9, float:1.1784E-41)
            r6.f64449d = r5
            le.P r5 = r6.a()
            r4.d(r0, r5)
        L5d:
            r7.writeNoException()
            return r0
        L61:
            java.lang.String r5 = r6.readString()
            android.os.Parcelable$Creator<be.h> r1 = p038be.C3119h.CREATOR
            android.os.Parcelable r1 = com.google.android.gms.internal.cast.C4369c0.a(r6, r1)
            be.h r1 = (p038be.C3119h) r1
            com.google.android.gms.internal.cast.C4369c0.d(r6)
            ce.V r4 = (p060ce.V) r4
            ce.e r6 = r4.f37216f
            be.Q r2 = r6.f37264i
            if (r2 == 0) goto La3
            boolean r2 = r2.j()
            if (r2 == 0) goto La3
            be.Q r6 = r6.f37264i
            r6.getClass()
            le.p$a r2 = p245le.AbstractC5411p.a()
            be.D r3 = new be.D
            r3.<init>(r6, r5, r1)
            r2.f64446a = r3
            r5 = 8406(0x20d6, float:1.178E-41)
            r2.f64449d = r5
            le.P r5 = r2.a()
            Ve.F r5 = r6.d(r0, r5)
            Hi.K r6 = new Hi.K
            r1 = 1
            r6.<init>(r4, r1)
            r5.b(r6)
        La3:
            r7.writeNoException()
            return r0
        La7:
            java.lang.String r5 = r6.readString()
            java.lang.String r1 = r6.readString()
            com.google.android.gms.internal.cast.C4369c0.d(r6)
            ce.V r4 = (p060ce.V) r4
            ce.e r6 = r4.f37216f
            be.Q r2 = r6.f37264i
            if (r2 == 0) goto Le4
            boolean r2 = r2.j()
            if (r2 == 0) goto Le4
            be.Q r6 = r6.f37264i
            r6.getClass()
            le.p$a r2 = p245le.AbstractC5411p.a()
            be.E r3 = new be.E
            r3.<init>(r6, r5, r1)
            r2.f64446a = r3
            r5 = 8407(0x20d7, float:1.1781E-41)
            r2.f64449d = r5
            le.P r5 = r2.a()
            Ve.F r5 = r6.d(r0, r5)
            Y5.e r6 = new Y5.e
            r6.<init>(r4)
            r5.b(r6)
        Le4:
            r7.writeNoException()
            return r0
    }
}
