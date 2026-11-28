package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K extends com.google.android.gms.internal.cast.C4352a implements com.google.android.gms.internal.cast.L {
    @Override // com.google.android.gms.internal.cast.L
    public final p104ee.g J0(p441ve.b r2, p441ve.b r3, p104ee.c r4, int r5, int r6) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.cast.C4369c0.c(r0, r2)
            com.google.android.gms.internal.cast.C4369c0.c(r0, r3)
            com.google.android.gms.internal.cast.C4369c0.c(r0, r4)
            r0.writeInt(r5)
            r0.writeInt(r6)
            r2 = 0
            r0.writeInt(r2)
            r2 = 2097152(0x200000, double:1.036131E-317)
            r0.writeLong(r2)
            r2 = 5
            r0.writeInt(r2)
            r2 = 333(0x14d, float:4.67E-43)
            r0.writeInt(r2)
            r2 = 10000(0x2710, float:1.4013E-41)
            r0.writeInt(r2)
            r2 = 7
            android.os.Parcel r1 = r1.A(r0, r2)
            android.os.IBinder r2 = r1.readStrongBinder()
            int r3 = p104ee.f.f57255f
            if (r2 != 0) goto L3a
            r2 = 0
            goto L4e
        L3a:
            java.lang.String r3 = "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask"
            android.os.IInterface r4 = r2.queryLocalInterface(r3)
            boolean r5 = r4 instanceof p104ee.g
            if (r5 == 0) goto L48
            r2 = r4
            ee.g r2 = (p104ee.g) r2
            goto L4e
        L48:
            ee.e r4 = new ee.e
            r4.<init>(r2, r3)
            r2 = r4
        L4e:
            r1.recycle()
            return r2
    }

    @Override // com.google.android.gms.internal.cast.L
    public final p060ce.D R(java.lang.String r2, java.lang.String r3, p060ce.J r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            r0.writeString(r2)
            r0.writeString(r3)
            com.google.android.gms.internal.cast.C4369c0.c(r0, r4)
            r2 = 2
            android.os.Parcel r1 = r1.A(r0, r2)
            android.os.IBinder r2 = r1.readStrongBinder()
            int r3 = p060ce.C.f37202f
            if (r2 != 0) goto L1c
            r2 = 0
            goto L30
        L1c:
            java.lang.String r3 = "com.google.android.gms.cast.framework.ISession"
            android.os.IInterface r4 = r2.queryLocalInterface(r3)
            boolean r0 = r4 instanceof p060ce.D
            if (r0 == 0) goto L2a
            r2 = r4
            ce.D r2 = (p060ce.D) r2
            goto L30
        L2a:
            ce.B r4 = new ce.B
            r4.<init>(r2, r3)
            r2 = r4
        L30:
            r1.recycle()
            return r2
    }

    @Override // com.google.android.gms.internal.cast.L
    public final p104ee.g R2(p441ve.b r2, p104ee.c r3, int r4, int r5) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.cast.C4369c0.c(r0, r2)
            com.google.android.gms.internal.cast.C4369c0.c(r0, r3)
            r0.writeInt(r4)
            r0.writeInt(r5)
            r2 = 0
            r0.writeInt(r2)
            r2 = 2097152(0x200000, double:1.036131E-317)
            r0.writeLong(r2)
            r2 = 5
            r0.writeInt(r2)
            r2 = 333(0x14d, float:4.67E-43)
            r0.writeInt(r2)
            r2 = 10000(0x2710, float:1.4013E-41)
            r0.writeInt(r2)
            r2 = 6
            android.os.Parcel r1 = r1.A(r0, r2)
            android.os.IBinder r2 = r1.readStrongBinder()
            int r3 = p104ee.f.f57255f
            if (r2 != 0) goto L37
            r2 = 0
            goto L4b
        L37:
            java.lang.String r3 = "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask"
            android.os.IInterface r4 = r2.queryLocalInterface(r3)
            boolean r5 = r4 instanceof p104ee.g
            if (r5 == 0) goto L45
            r2 = r4
            ee.g r2 = (p104ee.g) r2
            goto L4b
        L45:
            ee.e r4 = new ee.e
            r4.<init>(r2, r3)
            r2 = r4
        L4b:
            r1.recycle()
            return r2
    }

    @Override // com.google.android.gms.internal.cast.L
    public final p060ce.InterfaceC3218s U1(p441ve.b r2, p060ce.C3203c r3, com.google.android.gms.internal.cast.Z r4, java.util.HashMap r5) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.cast.C4369c0.c(r0, r2)
            com.google.android.gms.internal.cast.C4369c0.b(r0, r3)
            com.google.android.gms.internal.cast.C4369c0.c(r0, r4)
            r0.writeMap(r5)
            r2 = 1
            android.os.Parcel r1 = r1.A(r0, r2)
            android.os.IBinder r2 = r1.readStrongBinder()
            int r3 = p060ce.r.f37279f
            if (r2 != 0) goto L1f
            r2 = 0
            goto L33
        L1f:
            java.lang.String r3 = "com.google.android.gms.cast.framework.ICastContext"
            android.os.IInterface r4 = r2.queryLocalInterface(r3)
            boolean r5 = r4 instanceof p060ce.InterfaceC3218s
            if (r5 == 0) goto L2d
            r2 = r4
            ce.s r2 = (p060ce.InterfaceC3218s) r2
            goto L33
        L2d:
            ce.q r4 = new ce.q
            r4.<init>(r2, r3)
            r2 = r4
        L33:
            r1.recycle()
            return r2
    }

    @Override // com.google.android.gms.internal.cast.L
    public final p060ce.InterfaceC3221v Z1(p060ce.C3203c r2, p441ve.a r3, p060ce.V r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.cast.C4369c0.b(r0, r2)
            com.google.android.gms.internal.cast.C4369c0.c(r0, r3)
            com.google.android.gms.internal.cast.C4369c0.c(r0, r4)
            r2 = 3
            android.os.Parcel r1 = r1.A(r0, r2)
            android.os.IBinder r2 = r1.readStrongBinder()
            int r3 = p060ce.AbstractBinderC3220u.f37280f
            if (r2 != 0) goto L1c
            r2 = 0
            goto L30
        L1c:
            java.lang.String r3 = "com.google.android.gms.cast.framework.ICastSession"
            android.os.IInterface r4 = r2.queryLocalInterface(r3)
            boolean r0 = r4 instanceof p060ce.InterfaceC3221v
            if (r0 == 0) goto L2a
            r2 = r4
            ce.v r2 = (p060ce.InterfaceC3221v) r2
            goto L30
        L2a:
            ce.t r4 = new ce.t
            r4.<init>(r2, r3)
            r2 = r4
        L30:
            r1.recycle()
            return r2
    }

    @Override // com.google.android.gms.internal.cast.L
    public final int d() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 8
            android.os.Parcel r2 = r2.A(r0, r1)
            int r0 = r2.readInt()
            r2.recycle()
            return r0
    }

    @Override // com.google.android.gms.internal.cast.L
    public final p060ce.A h0(p441ve.b r2, p441ve.a r3, p441ve.a r4) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.cast.C4369c0.c(r0, r2)
            com.google.android.gms.internal.cast.C4369c0.c(r0, r3)
            com.google.android.gms.internal.cast.C4369c0.c(r0, r4)
            r2 = 5
            android.os.Parcel r1 = r1.A(r0, r2)
            android.os.IBinder r2 = r1.readStrongBinder()
            int r3 = p060ce.z.f37281f
            if (r2 != 0) goto L1c
            r2 = 0
            goto L30
        L1c:
            java.lang.String r3 = "com.google.android.gms.cast.framework.IReconnectionService"
            android.os.IInterface r4 = r2.queryLocalInterface(r3)
            boolean r0 = r4 instanceof p060ce.A
            if (r0 == 0) goto L2a
            r2 = r4
            ce.A r2 = (p060ce.A) r2
            goto L30
        L2a:
            ce.y r4 = new ce.y
            r4.<init>(r2, r3)
            r2 = r4
        L30:
            r1.recycle()
            return r2
    }
}
