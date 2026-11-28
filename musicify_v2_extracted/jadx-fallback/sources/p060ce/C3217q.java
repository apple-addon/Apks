package p060ce;

/* JADX INFO: renamed from: ce.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3217q extends com.google.android.gms.internal.cast.C4352a implements p060ce.InterfaceC3218s {
    @Override // p060ce.InterfaceC3218s
    public final android.os.Bundle d() throws android.os.RemoteException {
            r2 = this;
            android.os.Parcel r0 = r2.s()
            r1 = 1
            android.os.Parcel r2 = r2.A(r0, r1)
            android.os.Parcelable$Creator r0 = android.os.Bundle.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.cast.C4369c0.a(r2, r0)
            android.os.Bundle r0 = (android.os.Bundle) r0
            r2.recycle()
            return r0
    }

    @Override // p060ce.InterfaceC3218s
    public final p060ce.InterfaceC3223x g() throws android.os.RemoteException {
            r4 = this;
            android.os.Parcel r0 = r4.s()
            r1 = 6
            android.os.Parcel r4 = r4.A(r0, r1)
            android.os.IBinder r0 = r4.readStrongBinder()
            if (r0 != 0) goto L11
            r0 = 0
            goto L25
        L11:
            java.lang.String r1 = "com.google.android.gms.cast.framework.IDiscoveryManager"
            android.os.IInterface r2 = r0.queryLocalInterface(r1)
            boolean r3 = r2 instanceof p060ce.InterfaceC3223x
            if (r3 == 0) goto L1f
            r0 = r2
            ce.x r0 = (p060ce.InterfaceC3223x) r0
            goto L25
        L1f:
            ce.w r2 = new ce.w
            r2.<init>(r0, r1)
            r0 = r2
        L25:
            r4.recycle()
            return r0
    }

    @Override // p060ce.InterfaceC3218s
    public final p060ce.F h() throws android.os.RemoteException {
            r4 = this;
            android.os.Parcel r0 = r4.s()
            r1 = 5
            android.os.Parcel r4 = r4.A(r0, r1)
            android.os.IBinder r0 = r4.readStrongBinder()
            if (r0 != 0) goto L11
            r0 = 0
            goto L25
        L11:
            java.lang.String r1 = "com.google.android.gms.cast.framework.ISessionManager"
            android.os.IInterface r2 = r0.queryLocalInterface(r1)
            boolean r3 = r2 instanceof p060ce.F
            if (r3 == 0) goto L1f
            r0 = r2
            ce.F r0 = (p060ce.F) r0
            goto L25
        L1f:
            ce.E r2 = new ce.E
            r2.<init>(r0, r1)
            r0 = r2
        L25:
            r4.recycle()
            return r0
    }

    @Override // p060ce.InterfaceC3218s
    public final void v1(com.google.android.gms.internal.cast.F r2) throws android.os.RemoteException {
            r1 = this;
            android.os.Parcel r0 = r1.s()
            com.google.android.gms.internal.cast.C4369c0.c(r0, r2)
            r2 = 3
            r1.j1(r0, r2)
            return
    }
}
